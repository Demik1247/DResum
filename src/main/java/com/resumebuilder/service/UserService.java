package com.resumebuilder.service;

import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.resumebuilder.entity.User;
import com.resumebuilder.repository.UserRepository;

@Service
@Transactional
public class UserService {

	private final UserRepository userRepository;

	public UserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	/** Creates the user on first Google login, otherwise refreshes their profile data. */
	public User saveOrUpdate(String googleId, String email, String name, String picture) {
		User user = userRepository.findByEmail(email).orElseGet(User::new);
		user.setEmail(email);
		user.setGoogleId(googleId);
		user.setName(name);
		user.setPictureUrl(picture);
		return userRepository.save(user);
	}

	public User getCurrentUser(OidcUser principal) {
		return userRepository.findByEmail(principal.getEmail()).orElseGet(
				() -> saveOrUpdate(principal.getSubject(), principal.getEmail(), principal.getFullName(),
						principal.getPicture()));
	}
}
