package com.vandan.lab4.ex3;

// ─────────────────────────────────────────────
// Abstract base class
// ─────────────────────────────────────────────
abstract class Item {

    private int id;
    private String title;
    private int noOfCopies;

    Item() {}

    Item(int id, String title, int noOfCopies) {
        this.id = id;
        this.title = title;
        this.noOfCopies = noOfCopies;
    }

    public int getId()                       { return id; }
    public String getTitle()                 { return title; }
    public int getNoOfCopies()               { return noOfCopies; }

    public void setId(int id)                { this.id = id; }
    public void setTitle(String title)       { this.title = title; }
    public void setNoOfCopies(int n)         { this.noOfCopies = n; }

    @Override
    public String toString() {
        return String.format("ID: %d | Title: \"%s\" | Copies: %d", id, title, noOfCopies);
    }
}

// ─────────────────────────────────────────────
// Written items
// ─────────────────────────────────────────────
abstract class WrittenItem extends Item {

    private String author;

    WrittenItem() {}

    WrittenItem(int id, String title, int noOfCopies, String author) {
        super(id, title, noOfCopies);
        this.author = author;
    }

    public String getAuthor()          { return author; }
    public void setAuthor(String a)    { this.author = a; }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Author: %s", author);
    }
}

class Book extends WrittenItem {

    private String genre;

    Book() {}

    Book(int id, String title, int noOfCopies, String author, String genre) {
        super(id, title, noOfCopies, author);
        this.genre = genre;
    }

    public String getGenre()          { return genre; }
    public void setGenre(String g)    { this.genre = g; }

    @Override
    public String toString() {
        return "[Book]         " + super.toString() + String.format(" | Genre: %s", genre);
    }
}

class JournalPaper extends WrittenItem {

    private int yearPublished;

    JournalPaper() {}

    JournalPaper(int id, String title, int noOfCopies, String author, int yearPublished) {
        super(id, title, noOfCopies, author);
        this.yearPublished = yearPublished;
    }

    public int getYearPublished()          { return yearPublished; }
    public void setYearPublished(int y)    { this.yearPublished = y; }

    @Override
    public String toString() {
        return "[JournalPaper] " + super.toString() + String.format(" | Year: %d", yearPublished);
    }
}

// ─────────────────────────────────────────────
// Media items
// ─────────────────────────────────────────────
abstract class MediaItem extends Item {

    private int runtimeMinutes;

    MediaItem() {}

    MediaItem(int id, String title, int noOfCopies, int runtimeMinutes) {
        super(id, title, noOfCopies);
        this.runtimeMinutes = runtimeMinutes;
    }

    public int getRuntimeMinutes()       { return runtimeMinutes; }
    public void setRuntimeMinutes(int r) { this.runtimeMinutes = r; }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Runtime: %d min", runtimeMinutes);
    }
}

class Video extends MediaItem {

    private String director;
    private String genre;
    private int yearReleased;

    Video() {}

    Video(int id, String title, int noOfCopies, int runtimeMinutes,
          String director, String genre, int yearReleased) {
        super(id, title, noOfCopies, runtimeMinutes);
        this.director = director;
        this.genre = genre;
        this.yearReleased = yearReleased;
    }

    public String getDirector()           { return director; }
    public String getGenre()              { return genre; }
    public int getYearReleased()          { return yearReleased; }

    public void setDirector(String d)     { this.director = d; }
    public void setGenre(String g)        { this.genre = g; }
    public void setYearReleased(int y)    { this.yearReleased = y; }

    @Override
    public String toString() {
        return "[Video]        " + super.toString()
             + String.format(" | Director: %s | Genre: %s | Year: %d",
               director, genre, yearReleased);
    }
}

class CD extends MediaItem {

    private String artist;
    private String genre;

    CD() {}

    CD(int id, String title, int noOfCopies, int runtimeMinutes,
       String artist, String genre) {
        super(id, title, noOfCopies, runtimeMinutes);
        this.artist = artist;
        this.genre = genre;
    }

    public String getArtist()          { return artist; }
    public String getGenre()           { return genre; }

    public void setArtist(String a)    { this.artist = a; }
    public void setGenre(String g)     { this.genre = g; }

    @Override
    public String toString() {
        return "[CD]           " + super.toString()
             + String.format(" | Artist: %s | Genre: %s", artist, genre);
    }
}

// ─────────────────────────────────────────────
// Demo
// ─────────────────────────────────────────────
public class Exercise3 {
    public static void main(String[] args) {

        Item[] library = {
            new Book(1, "Clean Code", 5, "Robert C. Martin", "Programming"),
            new JournalPaper(2, "Attention Is All You Need", 3, "Vaswani et al.", 2017),
            new Video(3, "Inception", 4, 148, "Christopher Nolan", "Sci-Fi", 2010),
            new CD(4, "Dark Side of the Moon", 6, 43, "Pink Floyd", "Rock")
        };

        System.out.println("=== Library Inventory ===\n");
        for (Item item : library) {
            System.out.println(item);
        }
    }
}