package proxy_pattern_example;

import java.util.HashMap;
import java.util.Map;

public class IYoutubeProxy implements IYoutube {

    private IYoutube youtube = new IYoutubeImpl();

    static Map<String,YoutubeVideo> map = new HashMap<>();

    @Override
    public YoutubeVideo download(String name) {
        if (!map.containsKey(name)) {
            map.put(name,youtube.download(name));
        }
        return new YoutubeVideo(name);
    }
}
