package proxy_pattern_example;

public class Main {
    public static void main(String[] args) {
        IYoutube youtube = new IYoutubeProxy();
        youtube.download("Singleton pattern");
        youtube.download("Builder pattern");
        youtube.download("Factory pattern");
        youtube.download("Singleton pattern");
        youtube.download("Builder pattern");
        youtube.download("Factory pattern");
    }
}
