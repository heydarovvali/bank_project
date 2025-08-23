package proxy_pattern_example;

public class YoutubeVideo {
    private String name;

    public YoutubeVideo(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "YoutubeVideo{" +
                "name='" + name + '\'' +
                '}';
    }
}
