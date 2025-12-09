package Interfaces;

public interface MusicPlayer {
    void playMusic();
    void pauseMusic();

    static void prevSong(){
        System.out.println("<-- switched to prev song");
    }
    default void nextSong(){
        System.out.println("switched to next song -->");
    }

}
