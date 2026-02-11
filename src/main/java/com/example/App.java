package com.example;

public class App {

    private final static MovieMediaPlayerProxy mediaPlayerProxy = new MovieMediaPlayerProxy();

    public static void main(String[] args) {
        goToMovieLibrary();
        goToFavoriteMovies();
    }

    private static void goToMovieLibrary() {
        System.out.println("Loading movie library...");
        mediaPlayerProxy.playMedia();
    }

    private static void goToFavoriteMovies() {
        System.out.println("Loading favorite movies...");
        mediaPlayerProxy.playMedia();
    }

}
