package model;

public class Game {

    private int id;
    private String title;
    private String genre;
    private int progress;

    public Game(int id, String title, String genre, int progress) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.progress = progress;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public int getProgress() {
        return progress;
    }

    public void setProgress(int progress) {
        this.progress = progress;
    }
}