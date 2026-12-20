# Session 3 Activity: Playlist Entity and Dashboard Wiring

## Objective

Add the **Playlist entity only** to your existing Recording Studio application. Build its model, repository, service, and CLI view, then connect Playlist Management to the existing dashboard.

Artist, Album, Song, and User management are already part of the project. Keep those features working; do not rebuild their entities or management menus for this activity.

## Project Structure

Add the Playlist files beside the existing entity files:

```text
src/main/java/com/joysistvi/recordingapp/model/Playlist.java
src/main/java/com/joysistvi/recordingapp/repository/PlaylistRepository.java
src/main/java/com/joysistvi/recordingapp/repository/PlaylistRepositoryImpl.java
src/main/java/com/joysistvi/recordingapp/service/PlaylistService.java
src/main/java/com/joysistvi/recordingapp/service/PlaylistServiceImpl.java
src/main/java/com/joysistvi/recordingapp/cliview/PlaylistView.java
```

Use the existing package names and follow the patterns in the other entity modules.

## Task 1: Create the Playlist Model

Create `Playlist.java` in `com.joysistvi.recordingapp.model`.

- Declare these private fields:
  - `int id` — the playlist's ID.
  - `String name` — the playlist name.
  - `int userId` — the ID of the user who owns the playlist; this maps to the `user_id` database column.
  - `boolean archived` — whether the playlist is archived; this maps to the `is_archived` database column.
- You may also add `String username` if your repository query joins the `users` table and your view displays the owner's username. This field is for display and does not replace `userId`.
- Add constructors, getters, and setters.

## Task 2: Add the Playlist Repository

Create `PlaylistRepository` and `PlaylistRepositoryImpl` in `com.joysistvi.recordingapp.repository`.

Implement these repository operations using `DbConnection` and `PreparedStatement`:

- `findAllActive()` — return active playlists (`is_archived = 0`).
- `findAllArchived()` — return archived playlists (`is_archived = 1`).
- `save(Playlist playlist)` — insert a playlist.
- `update(Playlist playlist)` — update a playlist's name or owner.
- `deleteById(int id)` — permanently delete a playlist by ID.
- `archiveById(int id)` — set `is_archived` to `1`.
- `restoreById(int id)` — set `is_archived` to `0`.
- `searchByName(String keyword)` — search active playlists by name.

Use `try-with-resources` for connections, statements, and result sets. Handle `SQLException` and return the appropriate model, list, or success value. Check your actual table and column names before writing SQL.

## Task 3: Add the Playlist Service

Create `PlaylistService` and `PlaylistServiceImpl` in `com.joysistvi.recordingapp.service`.

Implement these service methods:

- `getAllActivePlaylists()`
- `getAllArchivedPlaylists()`
- `createPlaylist(String name, int userId)`
- `updatePlaylist(int id, String name, int userId)`
- `deletePlaylist(int id)`
- `archivePlaylist(int id)`
- `restorePlaylist(int id)`
- `searchPlaylists(String keyword)`

The service should delegate database work to `PlaylistRepository`. Reject blank playlist names or search terms and non-positive IDs before calling the repository.

## Task 4: Add the Playlist CLI View

Create `PlaylistView` in the existing `com.joysistvi.recordingapp.cliview` package. Inject `PlaylistService` and the shared `Scanner` through its constructor.

Implement a `handleMenu()` loop with options to:

1. View active playlists
2. Create a playlist
3. Update a playlist
4. Search playlists
5. Archive a playlist
6. Restore a playlist
7. Permanently delete a playlist
0. Go back to the dashboard

Show archived playlists before asking which playlist to restore. If there are no archived playlists, display a helpful message and return to the menu. Handle invalid numeric input without crashing.

## Task 5: Wire Playlist Management into `App.java`

Wire the Playlist classes using the same dependency order as the existing features:

```text
DbConnection -> PlaylistRepository -> PlaylistService -> PlaylistView
```

Add Playlist Management to the existing dashboard. Keep each menu number connected to the matching view:

```java
private void dashboard() {
    while (true) {
        System.out.println("\n1. Song Management");
        System.out.println("2. Artist Management");
        System.out.println("3. Album Management");
        System.out.println("4. Playlist Management");
        System.out.println("5. Users Management");
        System.out.println("0. Back");

        int choice = promptForInt("Choice: ");
        switch (choice) {
            case 1 -> songView.handleMenu();
            case 2 -> artistView.handleMenu();
            case 3 -> albumView.handleMenu();
            case 4 -> playlistView.handleMenu();
            case 5 -> userView.handleMenu();
            case 0 -> {
                return;
            }
            default -> System.out.println("Invalid choice. Please try again.");
        }
    }
}
```

Choosing `0` in the Playlist menu should return to the dashboard. Do not add Playlist menu routing to authentication or unrelated entity classes.

## Database Note

Use the existing `playlists` table and its user relationship. If the table does not have an `is_archived` column, add it once in phpMyAdmin as practiced in class. Do not run `ALTER TABLE` whenever the application starts.

Playlist-to-song junction table operations are outside this activity; they will be handled in the discussion.

## Verification Checklist

- [ ] The Playlist files are in the existing `recordingapp` package structure.
- [ ] The repository uses prepared statements and closes JDBC resources.
- [ ] Active and archived playlists are listed separately.
- [ ] Create, update, search, archive, restore, and permanent delete use the Playlist service and repository.
- [ ] Invalid names, search terms, IDs, and menu input are handled without crashing.
- [ ] Dashboard option `4` opens Playlist Management; option `5` still opens User Management.
- [ ] Choosing `0` in Playlist Management returns to the dashboard.
- [ ] Existing Artist, Album, Song, and User features remain intact.

## Submission

Commit and push your project changes to your public GitHub repository. Submit the repository link on CodeGo.
