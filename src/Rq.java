import java.util.HashMap;
import java.util.Map;

public class Rq {

    String actionName;
    Map<String, String> paramMap = new HashMap<>();

    public Rq(String cmd) {
        String[] cmdBits = cmd.split("\\?");
        actionName = cmdBits[0];
        String params = cmdBits.length > 1 ? cmdBits[1] : "";

        if(params.equals("")) {
            return;
        }

        String[] paramBits = params.split("&");

        for (String param : paramBits) {
            String[] keyValue = param.split("=");

            if(keyValue.length < 2) {
                continue;
            }

            paramMap.put(keyValue[0], keyValue[1]);
        }

    }

    public String getActionName() {
        return actionName;
    }

    public String getParam(String key, String defaultValue) {
        return paramMap.getOrDefault(key, defaultValue);
    }

    public int getParamAsInt(String key, int defaultValue) {

        String rst = getParam(key, "");

        try {
            return Integer.parseInt(rst);
        } catch (NumberFormatException e) {
            System.out.println("잘못된 입력값을 넣어서 기본값으로 반환됩니다.");
            return defaultValue;
        }
    }
}