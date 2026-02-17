package com.example;

public class MediaPlayerPausedState implements MediaPlayerState {
    @Override
    public void pressButton(MediaPlayer player) {
        player.play();
        player.setState(new MediaPlayerPlayState());
    }
}
