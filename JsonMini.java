import java.util.HashMap;
import java.util.Map;

public class JsonMini {
    public static Map<String, String> parseObject(String json) {
        Map<String, String> map = new HashMap<>();
        if (json == null) return map;
        String s = json.trim();
        if (s.startsWith("{") && s.endsWith("}")) {
            s = s.substring(1, s.length() - 1).trim();
        }
        int i = 0;
        StringBuilder token = new StringBuilder();
        boolean inString = false;
        while (i < s.length()) {
            char c = s.charAt(i);
            if (c == '"') {
                inString = !inString;
                token.append(c);
            } else if (c == ',' && !inString) {
                putPair(map, token.toString().trim());
                token.setLength(0);
            } else {
                token.append(c);
            }
            i++;
        }
        if (token.length() > 0) {
            putPair(map, token.toString().trim());
        }
        return map;
    }

    private static void putPair(Map<String, String> map, String pair) {
        if (pair.isEmpty()) return;
        int colon = pair.indexOf(':');
        if (colon <= 0) return;
        String rawKey = pair.substring(0, colon).trim();
        String rawVal = pair.substring(colon + 1).trim();
        String key = trimQuotes(rawKey);
        String val = trimQuotes(rawVal);
        map.put(key, val);
    }

    private static String trimQuotes(String s) {
        s = s.trim();
        if (s.startsWith("\"") && s.endsWith("\"")) {
            return s.substring(1, s.length() - 1);
        }
        return s;
    }
}



