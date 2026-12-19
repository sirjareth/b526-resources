# S21 Activity: Albums and Songs in a 3-Tier Architecture

## Objective

Continue the existing Recording Studio project. The Artist feature already demonstrates the project’s 3-tier structure. Use it as your reference while adding Album and Song features across the model, repository, service, and CLI view layers.

## Starting Point

- Begin with the provided `b526-csp1-template` project.
- Review the working Artist files before writing the Album and Song features.
- Keep the established base package: `com.joysistvi.recordingapp`.
- Do not recreate or replace the Artist feature. Do not add User or BCrypt features in this activity.
- Keep responsibilities in their existing layers: `model`, `repository`, `service`, and `cliview`.

## Setup

1. Open the existing project in your IDE.
2. Locate the starter files under:

   ```text
   src/main/java/com/joysistvi/recordingapp/
   ```

3. Add new files in the matching packages:

   ```text
   src/main/java/com/joysistvi/recordingapp/model/Album.java
   src/main/java/com/joysistvi/recordingapp/model/Song.java

   src/main/java/com/joysistvi/recordingapp/repository/AlbumRepository.java
   src/main/java/com/joysistvi/recordingapp/repository/AlbumRepositoryImpl.java
   src/main/java/com/joysistvi/recordingapp/repository/SongRepository.java
   src/main/java/com/joysistvi/recordingapp/repository/SongRepositoryImpl.java

   src/main/java/com/joysistvi/recordingapp/service/AlbumService.java
   src/main/java/com/joysistvi/recordingapp/service/AlbumServiceImpl.java
   src/main/java/com/joysistvi/recordingapp/service/SongService.java
   src/main/java/com/joysistvi/recordingapp/service/SongServiceImpl.java

   src/main/java/com/joysistvi/recordingapp/cliview/AlbumView.java
   src/main/java/com/joysistvi/recordingapp/cliview/SongView.java
   ```

4. Update the existing `App.java` to connect the Artist, Album, and Song views through the main menu.
5. Follow the same constructor-injection pattern used by Artist. Reuse the provided `DbConnection` and the single `Scanner` created in `App`.

> **Package note:** These files belong to the existing `com.joysistvi.recordingapp` architecture. Do not put them in a new `com.joysistvi.s21.activity` package.

## Database Fields

Use the project’s existing MySQL database, `studio_db`.

### `albums`

- `id`
- `name`
- `year`
- `artist_id`
- `is_archived`

### `songs`

- `id`
- `title`
- `genre`
- `length`
- `album_id`
- `is_archived`

The Artist feature uses the `is_archived` column for soft deletion. Before testing this activity, use phpMyAdmin to add an `is_archived` column to the `albums` and `songs` tables if either table does not have one yet. Set its default value to `0`, as taught in class.

## Part 1: Album Model

Create `Album` in `com.joysistvi.recordingapp.model`.

Include fields for:

- `id`
- `name`
- `year`
- `artistId`
- `artistName` for displaying the joined artist name
- `archived` for the `is_archived` value

Use private fields, constructors needed for creating and retrieving albums, and getters and setters. Follow the style of the existing `Artist` model.

## Part 2: Album Repository

Create the `AlbumRepository` interface and `AlbumRepositoryImpl` in `com.joysistvi.recordingapp.repository`.

Implement these methods:

- `findAllActive()`
- `findAllArchived()`
- `save(Album album)`
- `update(Album album)`
- `deleteById(int id)`
- `archiveById(int id)`
- `restoreById(int id)`
- `searchByName(String keyword)`
- `findById(int id)`

Requirements:

- Inject and use `DbConnection`, like `ArtistRepositoryImpl`.
- Use `PreparedStatement` for SQL operations and bind user-supplied values with `?` placeholders.
- Use `try-with-resources` for connections, statements, and result sets.
- For album lists and searches, join `albums.artist_id` to `artists.id` so each returned `Album` includes its artist name.
- Active records have `is_archived = 0`; archived records have `is_archived = 1`.
- Use `executeQuery()` for reads and `executeUpdate()` for inserts, updates, archives, restores, and deletes.
- Return whether a write operation succeeded by checking the affected row count.
- Catch `SQLException` in the repository and report a useful error, following the Artist repository pattern.

## Part 3: Album Service

Create `AlbumService` and `AlbumServiceImpl` in `com.joysistvi.recordingapp.service`.

Implement these methods:

- `getAllActiveAlbums()`
- `getAllArchivedAlbums()`
- `getAlbumById(int id)`
- `createAlbum(String name, int year, int artistId)`
- `updateAlbum(int id, String name, int year, int artistId)`
- `deleteAlbum(int id)`
- `archiveAlbum(int id)`
- `restoreAlbum(int id)`
- `searchAlbums(String keyword)`

Requirements:

- Inject `AlbumRepository` through the constructor.
- Keep input validation in the service layer, not in `App`, the view, or repository.
- Reject blank album names or search keywords, non-positive IDs, and years outside `1900`–`2100`.
- Require `artistId` to be positive. Use the existing Artist feature/database relationship to ensure the selected artist exists.
- For invalid input, display a clear validation message and do not call the repository write method.

## Part 4: Album CLI View

Create `AlbumView` in `com.joysistvi.recordingapp.cliview`.

Implement these methods:

- `handleMenu()`
- `displayAllAlbums()`
- `displayArchivedAlbums()`
- `promptCreateAlbum()`
- `promptUpdateAlbum()`
- `promptDeleteAlbum()`
- `promptArchiveAlbum()`
- `promptRestoreAlbum()`
- `promptSearchAlbums()`

Requirements:

- Inject `AlbumService` and the shared `Scanner` through the constructor.
- Provide menu options for viewing active albums, creating, updating, searching, archiving, restoring, deleting, and returning to the main menu.
- Display the active album list before asking which album to update, archive, or delete.
- Display archived albums before asking which album to restore. If there are no archived albums, explain that and return without asking for an ID.
- Show the album’s artist name in the album table.
- Keep keyboard input and display code in this view; do not write SQL here.

## Part 5: Song Model

Create `Song` in `com.joysistvi.recordingapp.model`.

Include fields for:

- `id`
- `title`
- `genre`
- `length` (store values such as `3:45` as a `String`)
- `albumId`
- `albumName` for displaying the joined album name
- `archived` for the `is_archived` value

Use private fields, constructors needed for creating and retrieving songs, and getters and setters. Follow the style of the existing `Artist` model.

## Part 6: Song Repository

Create the `SongRepository` interface and `SongRepositoryImpl` in `com.joysistvi.recordingapp.repository`.

Implement these methods:

- `findAllActive()`
- `findAllArchived()`
- `save(Song song)`
- `update(Song song)`
- `deleteById(int id)`
- `archiveById(int id)`
- `restoreById(int id)`
- `searchByTitle(String keyword)`
- `findById(int id)`

Requirements:

- Inject and use `DbConnection` as in `ArtistRepositoryImpl`.
- Use `PreparedStatement`, `?` placeholders for supplied values, and try-with-resources.
- For song lists and searches, join `songs.album_id` to `albums.id` so each returned `Song` includes its album name.
- Filter active and archived records using `songs.is_archived = 0` and `songs.is_archived = 1` respectively.
- Use `executeQuery()` for reads and `executeUpdate()` for writes, then check the affected row count.
- Catch `SQLException` in the repository and report a useful error.

## Part 7: Song Service

Create `SongService` and `SongServiceImpl` in `com.joysistvi.recordingapp.service`.

Implement these methods:

- `getAllActiveSongs()`
- `getAllArchivedSongs()`
- `getSongById(int id)`
- `createSong(String title, String genre, String length, int albumId)`
- `updateSong(int id, String title, String genre, String length, int albumId)`
- `deleteSong(int id)`
- `archiveSong(int id)`
- `restoreSong(int id)`
- `searchSongs(String keyword)`

Requirements:

- Inject `SongRepository` through the constructor.
- Validate non-blank title, genre, length, and search keyword, plus positive song and album IDs.
- Keep validation in the service layer. Invalid input should display a clear validation message and stop before a repository write.
- The selected `albumId` must refer to an existing album.

## Part 8: Song CLI View

Create `SongView` in `com.joysistvi.recordingapp.cliview`.

Implement these methods:

- `handleMenu()`
- `displayAllSongs()`
- `displayArchivedSongs()`
- `promptCreateSong()`
- `promptUpdateSong()`
- `promptDeleteSong()`
- `promptArchiveSong()`
- `promptRestoreSong()`
- `promptSearchSongs()`

Requirements:

- Inject `SongService` and the shared `Scanner` through the constructor.
- Provide menu options for viewing active songs, creating, updating, searching, archiving, restoring, deleting, and returning to the main menu.
- Display active songs before asking which song to update, archive, or delete.
- Display archived songs before asking which song to restore. If there are no archived songs, explain that and return without asking for an ID.
- Show each song’s related album name in the table.
- Keep SQL and business validation out of the view.

## Part 9: Wire the Views in `App.java`

Update the existing `App.java` in `com.joysistvi.recordingapp`:

- Reuse one `Scanner` and one `DbConnection`.
- Create each repository, service, and view using constructor injection.
- Keep the existing Artist menu available.
- Add a top-level menu that opens Artist, Album, or Song management and exits the application.
- `App` should only create dependencies and navigate between views. Do not put SQL queries, validation rules, or data-entry prompts in `App`.

Wire each feature bottom-up:

```text
DbConnection -> Repository -> Service -> CLI View -> App
```

Calls should flow from the user-facing layer down to the database:

```text
App -> CLI View -> Service -> Repository -> Database
```

## Part 10: Test the Application

- Run the application and verify that the Artist menu still works.
- Test Album and Song active/archived lists, create, update, search, archive, restore, and delete operations using records in your database.
- Try invalid names, keywords, years, and IDs to confirm the service rejects them before writing to the database.
- Verify that album rows display artist names and song rows display album names.
- Verify that an archived record disappears from the active list, appears in the archived list, and returns to the active list after restore.

## Submission

1. Save all Java files in the existing package structure.
2. Push your work to your GitHub repository using `git add`, `git commit`, and `git push`.
3. Submit the main GitHub repository URL through CodeGo.