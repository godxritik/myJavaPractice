package Interfaces;

public class Phone implements MusicPlayer,Camera{

    int photoCount = 0;
    int videoCount = 0;

    @Override
    public void clickPhoto(){
        System.out.println("smile please : photo clicked");
        photoCount++;
        System.out.println("total photos = " + photoCount);
    }

    @Override
    public void recordVideo() {
        System.out.println("smile please : video recorded");
        videoCount++;
        System.out.println("total videos = " + videoCount);
    }

    @Override
    public void playMusic() {
        System.out.println("playing music");

    }

    @Override
    public void pauseMusic() {
        System.out.println("music paused");

    }

    public static void main(String[] args) {
        Phone nokia = new Phone();
        nokia.playMusic();
        nokia.pauseMusic();
        nokia.recordVideo();
        nokia.clickPhoto();
        nokia.nextSong();
        MusicPlayer.prevSong();

    }
}
