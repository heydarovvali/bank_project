package proxy_pattern_example;

public class IYoutubeImpl implements IYoutube {
    @Override
    public YoutubeVideo download(String name) {
        System.out.println("Connecting to youtube");
        System.out.println("downloading a video "+ name);
        System.out.println("video downloaded");
        return new YoutubeVideo(name);
    }
}
