# ResumeCraft – Spring Boot Resume Builder

Spring Boot 3.3 · Java 21 · Spring Security + Google OAuth2 (OIDC) · Spring Data JPA / Hibernate · MySQL · Thymeleaf (no React).

## Run locally
1. Install JDK 21 and MySQL (running on `localhost:3306`).
2. In Google Cloud Console → APIs & Services → Credentials → your OAuth client, add this
   **Authorized redirect URI**: `http://localhost:8080/login/oauth2/code/google`
3. Check `src/main/resources/application.properties` (DB user/password are read from env vars first, with local defaults).
4. `mvn spring-boot:run`  →  open http://localhost:8080

The database `resumebuilder` and all tables are created automatically.

## Import into Spring Tools (Eclipse)
`File → Import → Maven → Existing Maven Projects →` select this folder → Finish.
Run `ResumeBuilderApplication` as *Spring Boot App*.

## Environment variables (use these in production)
| Variable | Purpose |
|---|---|
| `DB_URL` | JDBC URL |
| `DB_USERNAME` / `DB_PASSWORD` | MySQL credentials |
| `GOOGLE_CLIENT_ID` / `GOOGLE_CLIENT_SECRET` | OAuth2 credentials |
| `PORT` | HTTP port (default 8080) |
| `SPRING_PROFILES_ACTIVE=prod` | caching on, secure cookies |

## Deploy
* **Jar:** `mvn clean package` → `java -jar target/resume-builder-1.0.0.jar`
* **Docker:** `docker build -t resumecraft .` then `docker run -p 8080:8080 -e DB_URL=... -e DB_USERNAME=... -e DB_PASSWORD=... -e GOOGLE_CLIENT_ID=... -e GOOGLE_CLIENT_SECRET=... resumecraft`
* After deploying, add `https://YOUR-DOMAIN/login/oauth2/code/google` as an authorized redirect URI in Google Cloud Console.
* Before pushing to Git, delete the default password / client secret from `application.properties` and rely on env vars.

## Package layout
`config` (security) · `controller` · `dto` · `entity` · `exception` · `repository` · `security` · `service` · `util`
