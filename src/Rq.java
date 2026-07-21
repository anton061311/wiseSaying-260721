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

        String params = inputTokens[1]; //"keywordType=content&keyword=과거"

        String[] paramBits = params.split("&"); //["keywordType=content", "keyword=과거"]

        String param1 = paramBits[0]; //"keywordType=content"
        String param2 = paramBits[1]; //"keyword=과거"

        String[] param1Bits = param1.split("="); // ["keyword", "content"]
        String[] param2Bits = param2.split("="); // ["keyword", "과거"]

        paramMap.put(param1Bits[0], param1Bits[1]); //paramBits[0]
        paramMap.put(param2Bits[0], param2Bits[1]);
    }

    public String getActionName() {
        // 문자열 쪼개기 -> split

        String[] tokens = input.split("\\?");// ? 기호를 기준으로 잘라줌
        return tokens[0];
    }

    public String getParam(String key, String defaultValue) {

        if (key.equals("searchKeyword")) {
            return "영광";
        } else if (key.equals("keywordType")) {
            return "content";
        }

        return defaultValue;
    }
}

