import java.util.HashMap;
import java.util.Map;
import java.util.SimpleTimeZone;

public class Rq {

    private String input;
    Map<String, String> paramMap = new HashMap<>();

    public Rq(String input) {
        this. input = input;

        // 목록?keywordType-content&keyword=과거
        String[] inputTokens = input.split("\\?"); // ["목록", "keywordType=content&keyword=과거"];

        String params = inputTokens[1]; //"keywordType=content&keyword=과거&page=1"
        String[] paramBits = params.split("&"); //["keywordType=content", "keyword=과거", "page=1"]

        for (String param : paramBits) {
            String[] keyValue = param.split("=");
            paramMap.put(keyValue[0], keyValue[1]);
        }
    }

    public String getActionName() {
        // 문자열 쪼개기 -> split

        String[] tokens = input.split("\\?");// ? 기호를 기준으로 잘라줌
        return tokens[0];
    }

    public String getParam(String key, String defaultValue) {
        return paramMap.get(key);
    }
}

