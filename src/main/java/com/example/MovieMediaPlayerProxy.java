package com.example;

public class MovieMediaPlayerProxy implements MediaPlayer {

    private MediaPlayer mediaPlayer;

    public MovieMediaPlayerProxy() {
    }

    @Override
    public void playMedia() {
        if (mediaPlayer == null) {
            mediaPlayer = new MovieMediaPlayer();
        }
        mediaPlayer.playMedia();
    }
}
