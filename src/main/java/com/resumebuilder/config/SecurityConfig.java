package com.resumebuilder.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.oauth2.client.web.DefaultOAuth2AuthorizationRequestResolver;
import org.springframework.security.oauth2.client.web.OAuth2AuthorizationRequestResolver;
import org.springframework.security.web.SecurityFilterChain;

import com.resumebuilder.security.CustomOidcUserService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http, CustomOidcUserService oidcUserService,
			ClientRegistrationRepository clientRegistrationRepository) throws Exception {
		http
			.authorizeHttpRequests(auth -> auth
				.requestMatchers("/", "/login", "/error", "/css/**", "/js/**", "/images/**").permitAll()
				.anyRequest().authenticated())
			.oauth2Login(oauth -> oauth
				.loginPage("/login")
				.authorizationEndpoint(a -> a
					.authorizationRequestResolver(accountChooserResolver(clientRegistrationRepository)))
				.userInfoEndpoint(u -> u.oidcUserService(oidcUserService))
				.defaultSuccessUrl("/dashboard", true))
			.logout(logout -> logout
				.logoutSuccessUrl("/")
				.invalidateHttpSession(true)
				.deleteCookies("JSESSIONID"));
		return http.build();
	}

	/** Forces Google to show the "Choose an account" screen on every login. */
	private OAuth2AuthorizationRequestResolver accountChooserResolver(ClientRegistrationRepository repo) {
		DefaultOAuth2AuthorizationRequestResolver resolver = new DefaultOAuth2AuthorizationRequestResolver(repo,
				"/oauth2/authorization");
		resolver.setAuthorizationRequestCustomizer(
				customizer -> customizer.additionalParameters(params -> params.put("prompt", "select_account")));
		return resolver;
	}
}