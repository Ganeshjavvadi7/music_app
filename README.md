
# Music App (Backend) - Spring Boot (Gradle) + MySQL + In-memory Auth

## Features
- User management: register, login (basic in-memory auth for demo), view profile
- Song management: add (admin only), list, search (title, artist, genre)
- Playlist management: create playlists, add/remove songs, view user playlists
- Playback simulation: play, pause, resume, stop; view current playing song per user

## Tech
- Java 11+
- Spring Boot 2.7.x
- Gradle
- MySQL (default credentials: root/root) - change in `application.properties`

## Run
1. Ensure MySQL is running and accessible at `jdbc:mysql://localhost:3306/`
2. Edit `src/main/resources/application.properties` with your DB creds if needed
3. From project root:
   ```
   ./gradlew bootRun
   ```
4. API runs at `http://localhost:8080`

## Notes
- Authentication is configured as **in-memory** with two users:
  - admin / password (ROLE_ADMIN)
  - user / password (ROLE_USER)
- For a production-ready app, swap to JWT or DB-backed users.
