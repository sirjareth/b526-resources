# Recording Studio JDBC Activity: Albums and Songs CRUD

## Objectives

- Continue the existing JDBC console application in `com.joysistvi.recordingapp.main.Main`.
- Implement CRUD, search, archive, and restore methods for the `albums` and `songs` tables.
- Use the existing `connect()` method and follow the JDBC patterns already used for the `artists` table.
- Test methods by calling them inside `main(String[] args)` with sample arguments. Do not add a `Scanner` or menu loop for this activity.

## Setup

1. Open `src/main/java/com/joysistvi/recordingapp/main/Main.java`.
2. Continue using the existing `Main` class and its working database connection to `recording_studio_db`.
3. Keep the new methods inside `Main.java`. Do not create separate DAO, service, or model classes for this activity.
4. Make sure the `albums` and `songs` tables have already been created. Both tables need an `is_archived` column. If `albums` does not have one yet, run this once in MySQL:
   ```sql
   ALTER TABLE albums ADD COLUMN is_archived TINYINT(1) NOT NULL DEFAULT 0;
   ```

> **Note:** The `artists` CRUD methods are your reference. Do not recreate the artist methods for this activity.

## Table Fields

Use these existing columns:

### `albums`

- `id`
- `name`
- `year`
- `artist_id`
- `is_archived` (defaults to `0` when an album is created)

### `songs`

- `id`
- `title`
- `genre`
- `length`
- `album_id`
- `is_archived` (defaults to `0` when a song is created)

## JDBC Requirements

- Use `Statement` and `ResultSet` for list queries that do not need user-supplied values.
- Use `PreparedStatement` with `?` placeholders for all `INSERT`, `UPDATE`, and `DELETE` queries.
- Use try-with-resources to close each `Connection`, `Statement` or `PreparedStatement`, and `ResultSet`.
- Check the number of rows returned by `executeUpdate()` to determine whether an insert, update, or delete succeeded.
- Catch `SQLException` and display a useful error message.
- After a successful create, update, delete, archive, or restore, call the matching view method to refresh the displayed records.

## Part 1: Albums — CRUD, Search, Archive, and Restore

Add these methods inside `Main`.

### 1. Read all albums

Create:

```java
static void viewAllAlbums()
```

- Select the album ID, name, year, and related artist name.
- Join `albums.artist_id` to `artists.id`.
- Display the results in a readable table.
- If there are no rows, display a helpful message.

Suggested query:

```sql
SELECT albums.id, albums.name, albums.year, artists.name AS artist_name
FROM albums
JOIN artists ON albums.artist_id = artists.id
WHERE albums.is_archived = 0
```

`AS` creates a result-column alias for this query; it does not rename the database column. Here, `artists.name AS artist_name` gives the joined artist name a clear label. Read it in Java with `resultSet.getString("artist_name")`. Both joined tables have a `name` column, so the alias tells the program which name to read.

### 2. Create an album

Create:

```java
static void createAlbum(String name, int year, int artistId)
```

- Insert `name`, `year`, and `artist_id` using a `PreparedStatement`.
- Let MySQL generate the `id` and use the default `is_archived = 0` value.
- Check the affected row count, display a success or failure message, and refresh the album list.

### 3. Update an album

Create:

```java
static void updateAlbum(int id, String name, int year, int artistId)
```

Use a parameterized query equivalent to:

```sql
UPDATE albums SET name = ?, year = ?, artist_id = ? WHERE id = ?
```

- Bind all values in the correct order.
- If no row is updated, explain that the album ID was not found.
- Refresh the album list after a successful update.

### 4. Delete an album

Create:

```java
static void deleteAlbum(int id)
```

Use a parameterized query equivalent to:

```sql
DELETE FROM albums WHERE id = ?
```

- Check whether a row was deleted and refresh the album list after success.
- Handle SQL errors. For example, deletion may be restricted while songs still reference the album.
### 5. Search albums

Create `static void searchAlbums(String keyword)`. Use a `PreparedStatement` with `albums.name LIKE ?` and `albums.is_archived = 0` to search active albums by partial name. Bind the value as `"%" + keyword + "%"`, display matching albums with their artist names, and show a helpful message when there are no matches.

### 6. View archived albums

Create `static void viewArchivedAlbums()`. Display albums where `is_archived = 1`, including their IDs so they can be restored.

### 7. Archive an album

Create `static void archiveAlbum(int id)`. Use a parameterized `UPDATE` to set `is_archived = 1` for the selected album. Check the affected row count and refresh the active album list after success.

### 8. Restore an album

Create `static void restoreAlbum(int id)`. Use a parameterized `UPDATE` to set `is_archived = 0`. Check the affected row count and refresh the active album list after success.

## Part 2: Songs — CRUD, Search, Archive, and Restore

Add these methods inside the same `Main` class.

### 1. Read all songs

Create:

```java
static void viewAllSongs()
```

- Select the song ID, title, genre, length, archive status, and related album name.
- Join `songs.album_id` to `albums.id`.
- Display the results in a readable table.
- If there are no rows, display a helpful message.

Suggested query:

```sql
SELECT songs.id, songs.title, songs.genre, songs.length,
       songs.is_archived, albums.name AS album_name
FROM songs
JOIN albums ON songs.album_id = albums.id
WHERE songs.is_archived = 0
```

In this query, `albums.name AS album_name` also creates a result-column alias. Read the joined album name in Java with `resultSet.getString("album_name")`. The name is only an alias in the query result; the table column is still called `name`.

### 2. Create a song

Create:

```java
static void createSong(String title, String genre, String length, int albumId)
```

- Insert `title`, `genre`, `length`, and `album_id` using a `PreparedStatement`.
- Do not provide `is_archived`; let its database default value (`0`) apply.
- Check the affected row count, display a success or failure message, and refresh the song list.
- The selected `albumId` must refer to an existing album.

### 3. Update a song

Create:

```java
static void updateSong(int id, String title, String genre, String length, int albumId)
```

Use a parameterized query equivalent to:

```sql
UPDATE songs
SET title = ?, genre = ?, length = ?, album_id = ?
WHERE id = ?
```

- Bind all values in the correct order.
- If no row is updated, explain that the song ID was not found.
- Refresh the song list after a successful update.

### 4. Delete a song

Create:

```java
static void deleteSong(int id)
```

Use a parameterized query equivalent to:

```sql
DELETE FROM songs WHERE id = ?
```

- Check whether a row was deleted.
- Display a useful success or not-found message and refresh the song list after success.
### 5. Search songs

Create `static void searchSongs(String keyword)`. Use a `PreparedStatement` with `songs.title LIKE ?` and `songs.is_archived = 0` to search active songs by partial title. Bind the value as `"%" + keyword + "%"`, display matching songs with their album names, and show a helpful message when there are no matches.

### 6. View archived songs

Create `static void viewArchivedSongs()`. Display songs where `is_archived = 1`, including their IDs so they can be restored.

### 7. Archive a song

Create `static void archiveSong(int id)`. Use a parameterized `UPDATE` to set `is_archived = 1` for the selected song. Check the affected row count and refresh the active song list after success.

### 8. Restore a song

Create `static void restoreSong(int id)`. Use a parameterized `UPDATE` to set `is_archived = 0`. Check the affected row count and refresh the active song list after success.

## Part 3: Test the Methods

Call the methods from `main(String[] args)` using sample values. Uncomment and test one operation at a time, then comment it again when finished.

```java
public static void main(String[] args) {
    viewAllAlbums();
    viewAllSongs();
    viewArchivedAlbums();
    viewArchivedSongs();

    // Examples: replace IDs with values from your own database.
    // searchAlbums("Ben");
    // searchSongs("Harana");
    // archiveAlbum(6);
    // restoreAlbum(6);
    // archiveSong(21);
    // restoreSong(21);
    // createAlbum("Test Album", 2026, 1);
    // updateAlbum(6, "Updated Album", 2026, 1);
    // createSong("Test Song", "Pop", "3:45", 6);
    // updateSong(21, "Updated Song", "Pop", "3:50", 6);
    // deleteSong(21);
    // deleteAlbum(6);
}
```

> **Foreign key reminder:** A song belongs to an album. If songs still refer to an album, the database may prevent deleting that album. Delete or update the related songs first, then delete the album. Use IDs that exist in your database; the sample IDs above may be different.

## Submission

1. Push your completed project to your GitHub repository:

   ```bash
   git add .
   git commit -m "Complete album and song database methods"
   git push
   ```

2. In CodeGo, submit the URL of your main GitHub repository (for example, `https://github.com/username/repository-name`). Submit the repository URL, not a link to an individual Java file.
3. Make sure the repository contains your completed `Main.java` with album and song CRUD, search, archive, and restore methods, plus the test calls you used in `main()`.

## Optional Stretch Goal

Add `viewAlbumById(int id)` and `viewSongById(int id)` methods using `PreparedStatement` to retrieve one record by ID.








