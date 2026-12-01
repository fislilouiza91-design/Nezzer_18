package ph;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Deprecated
public final class m {
    public static String a(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        boolean z10 = true;
        for (String str : map.keySet()) {
            String strB = b(map.get(str));
            String strB2 = b(str);
            if (strB != null && strB2 != null) {
                if (z10) {
                    stringBuffer.append(strB2 + "=" + strB);
                    z10 = false;
                } else {
                    stringBuffer.append(",");
                    stringBuffer.append(strB2 + "=" + strB);
                }
            }
        }
        return stringBuffer.toString();
    }

    public static String b(Object obj) {
        if (obj == null) {
            return CodeInputView.EMPTY_TEXT;
        }
        if (obj instanceof String) {
            return ((String) obj).toString();
        }
        if (obj instanceof Integer) {
            return CodeInputView.EMPTY_TEXT + ((Integer) obj).intValue();
        }
        if (obj instanceof Long) {
            return CodeInputView.EMPTY_TEXT + ((Long) obj).longValue();
        }
        if (obj instanceof Double) {
            return CodeInputView.EMPTY_TEXT + ((Double) obj).doubleValue();
        }
        if (obj instanceof Float) {
            return CodeInputView.EMPTY_TEXT + ((Float) obj).floatValue();
        }
        if (obj instanceof Short) {
            return CodeInputView.EMPTY_TEXT + ((int) ((Short) obj).shortValue());
        }
        if (obj instanceof Byte) {
            return CodeInputView.EMPTY_TEXT + ((int) ((Byte) obj).byteValue());
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).toString();
        }
        return obj instanceof Character ? ((Character) obj).toString() : obj.toString();
    }

    public static int c(String str) {
        if (str.length() <= 0) {
            return 0;
        }
        int i10 = 0;
        for (char c10 : str.toCharArray()) {
            i10 = (i10 * 31) + c10;
        }
        return i10;
    }

    public static boolean d(String str) {
        int length;
        if (str != null && (length = str.length()) != 0) {
            for (int i10 = 0; i10 < length; i10++) {
                if (!Character.isWhitespace(str.charAt(i10))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean e(String str) {
        return str == null || str.length() == 0;
    }

    public static HashMap f(String str) {
        HashMap map = new HashMap();
        StringTokenizer stringTokenizer = new StringTokenizer(str, "^");
        while (stringTokenizer.hasMoreTokens()) {
            StringTokenizer stringTokenizer2 = new StringTokenizer(stringTokenizer.nextToken(), "'");
            map.put(stringTokenizer2.nextToken(), stringTokenizer2.hasMoreTokens() ? stringTokenizer2.nextToken() : null);
        }
        return map;
    }
}
