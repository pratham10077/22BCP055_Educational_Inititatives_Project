package structural.adapter;

public class MediaAdapter implements MediaPlayer {

    private VideoPlayer videoPlayer;

    public MediaAdapter(String audioType) {
        if (audioType.equalsIgnoreCase("mp4")) {
            videoPlayer = new VideoPlayer();
        }
    }

    @Override
    public void play(String audioType, String fileName) {
        if (audioType.equalsIgnoreCase("mp4")) {
            videoPlayer.playVideo(fileName);
        } else {
            System.out.println("Invalid media format: " + audioType);
        }
    }
}
