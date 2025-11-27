# My Personal Project
## 1. What Will My Application Do?

I want to develop an application where you can create reviews for albums, songs or other music projects. In particular my application will have the following functions:
- Create entries for albums or songs and enter descriptive information about said album/song like name, artist, release date, genre, etc.
- Log scores and reviews for album/song entries.
- Update scores and reviews for existing album/song entries.
- Delete existing song/album entries.
- View all albums/song entries and their scores and reviews (if they are reviewed).
- Filter collection depending on genre, artist, or, score.
- See statistics on reviews, like number of reviews and average score given.


## Who Will Use It?

I believe anyone who enjoys music can use it. Obviously more hardcore music enjoyers would find it useful to be able to save and view muisc they've listened to and reviewed. Maybe someone who enjoys a certain genre of music or music from an artist would like to log and track the music retaining to those fields.

## Why Am I Interested In This Project?

I enjoy listening to music and in particular I am trying to get into and enjoy as much genres of music as I can. Having an application like this means I can organize, log, and view all the music I have/will listened to, reviewed, and scored. Additionally, I have many friends who also share this field of interest and with this I have an app where I can show them music I have reviewed.

## User Stories:
- As a user, I want to be able to add an album or song to my collection with its name and artist.
- As a user, I want to be able to add a score and review to an album or song.
- As a user, I want to be able to view all albums or songs in my collection.
- As a user, I want to be able to view an album or song along with its score and review.
- As a user, I want to able to save my music collection to file if I want to.
- As a user, I want to able to load my music collection from file if I want to.

## Instructions for End User

- You can add multiple songs/albums to the collection by clicking the `Add Song`/`Add Album` button.
- You can add multiple songs to an existing album by clicking the `Add Song To Album` button, selecting an existing song and then the album.
- You can view the panel that displays the songs that have already been added to an album by either double clicking the album, or clicking the `View Songs In Album` button and then choosing the album.
- You can locate my visual component by adding new songs/albums (`Add Song`/`Add Album`), and/or saving/loading (`Save`/`Load`) your collection.
- You can save the state of my application by clicking the `Save` button.
- You can reload the state of my application by clicking the `Load` button.


## Phase 4: Task 2
-------------------------------
Wed Nov 26 16:20:59 PST 2025
Entry Added: [Song] One More Time by Daft Punk
-------------------------------
Wed Nov 26 16:21:12 PST 2025
Entry Added: [Song] Rock With You by Michael Jackson
-------------------------------
Wed Nov 26 16:21:24 PST 2025
Entry Added: [Album] Lonerism by Tame Impala
-------------------------------
Wed Nov 26 16:21:40 PST 2025
Entry Added: [Album] Parachutes by Coldplay
-------------------------------
Wed Nov 26 16:21:49 PST 2025
Entry Added: [Song] Shiver by Coldplay
-------------------------------
Wed Nov 26 16:21:55 PST 2025
Song Added To Album: [Song] Shiver by Coldplay added to [Album] Parachutes by Coldplay
-------------------------------
Wed Nov 26 16:22:09 PST 2025
Entry Added: [Song] Lost In Yesterday by Tame Impala
-------------------------------
Wed Nov 26 16:22:17 PST 2025
Song Added To Album: [Song] Lost In Yesterday by Tame Impala added to [Album] Lonerism by Tame Impala
-------------------------------

## Phase 4: Task 3
If I had more time, I would probably refactor the design to extract the data management logic from the ui classes (MusicReviewApp and MusicReviewAppGUI) into a separate MusicDataManager class or something of that sort. Currently, there is a lot of code duplication between the console and GUI applications with both classes independently maintaining MusicCollection fields, instantiating JsonWriter/JsonReader, and handling the logic for saving and loading data. By moving this state and behavior into a dedicated manager class, I would better adhere to the single responsibility principle. This would ensure the GUI class focuses solely on display and event handling, while the new manager class handles the business logic, making the application easier to test and reducing the risk of inconsistencies between the two interfaces.

Additionally, I would refactor the MusicCollection class to remove the reliance on `instanceof` checks found in methods like getSongs() and getAlbums(). The current implementation iterates through the generic musicEntries list and manually checks the type of each object to filter them. This violates the open-closed Principle. So, if I wanted to add a new media type in the future like a podcast, I would be forced to modify the MusicCollection code to recognize it. A refactoring might involve maintaining separate internal lists for specific types upon insertion to make the system more extensible.

An example of text with **bold** and *italic* fonts.  
