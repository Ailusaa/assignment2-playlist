# Assignment 2: Playlist

## 1. What the program does
This program models the core of a music streaming application using object-oriented programming in Java. An `Artist` object is immutable and stores validated information about the performer (name, genre, and debut year). A `Song` belongs to one `Artist`, tracks its duration, and counts plays and likes with a strict rule of at most one like per play. A `Playlist` manages an ordered, fixed-capacity array of songs, supporting adding without duplicates, removing without gaps, reordering (`moveUp`), and sharing the exact same `Song` object across multiple playlists.

![Class Diagram](docs/Сlasses.png)

## 2. How to compile and run
From the root directory of the repository :

```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

### Main output
![Main Output](docs/screenshots/main.png)

### LabTests output
![LabTests Output](docs/screenshots/LabTests.png)

## 3. Design questions
* **Why may `getArtist()` return the object itself, while `getSongs()` must return a new array?**
  `Artist` is immutable (`final` fields and no setters), so returning the reference directly is safe—external code cannot change the artist's state. By contrast, a Java array is always mutable. Returning the internal `songs` array would let external code overwrite elements (for example, setting `songs[0] = null`) and break the playlist's encapsulation. Returning a new array protects the playlist's internal structure.
* **Why is the link between `Playlist` and `Song` an aggregation?**
  A song exists independently of any playlist. If a playlist is removed or cleared, the `Song` objects still exist and can even be part of other playlists at the same time.
* **One bug I met and how I fixed it:**
  When calculating `likeRate()`, integer division (`likes / plays`) initially truncated the result to `0.0` instead of a decimal fraction. I fixed this by casting to double: `(double) likes / plays`.

## 4. AI use
I used Gemini to review the validation rules, check the array-shifting logic in `remove()`, and help structure this README.
