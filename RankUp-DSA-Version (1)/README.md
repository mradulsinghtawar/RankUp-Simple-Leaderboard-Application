# RankUp – DSA Edition

A beginner-friendly leaderboard using Java 17, Spring Boot, Thymeleaf, Spring Data JPA and a local H2 database.

## Run in Spring Tool Suite

1. Extract the ZIP.
2. In STS, choose **File → Import → Maven → Existing Maven Projects**.
3. Select the extracted `rankup-dsa` folder and finish.
4. Open `src/main/java/com/rankup/RankUpApplication.java`.
5. Right-click → **Run As → Spring Boot App**.
6. Open http://localhost:8080

You can also run `mvn spring-boot:run` from a terminal in the project folder.

## Features

- Add players and starting points.
- Show the top 10 players.
- Update a player's points.
- Automatically recalculate ranks after each update.
- Delete players.
- Keep data in a local H2 file database between restarts.

## Where DSA is used

### 1. PriorityQueue (max-heap)
`LeaderboardService.getTopPlayers()` puts players into a PriorityQueue ordered by highest points. Calling `poll()` repeatedly returns the highest-scoring player first.

- Add all N players: O(N log N) in this simple implementation.
- Read the top K players after building the heap: O(K log N).
- This version builds the heap from all database records each time the page is loaded. It is simple and easy to understand, not an always-running in-memory leaderboard.

### 2. HashMap
`LeaderboardService.findPlayerById()` builds a HashMap keyed by player ID and uses it to find a player. HashMap lookup is O(1) on average after the map has been built. Building this map from all database rows takes O(N).

### 3. ArrayList
The top players are returned in an ArrayList so Thymeleaf can display them in rank order.

## Database

H2 console: http://localhost:8080/h2-console

JDBC URL: `jdbc:h2:file:./data/rankupdb`
Username: `sa`
Password: leave blank

If you already ran an earlier RankUp version with the same database URL, the existing player records should be reused.
