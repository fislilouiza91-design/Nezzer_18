package cn;

import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    public static final HashMap b;
    public final Map[] a;

    static {
        HashMap map = new HashMap();
        b = map;
        map.put("ar", "ISO-8859-6");
        map.put("be", "ISO-8859-5");
        map.put("bg", "ISO-8859-5");
        map.put("ca", "ISO-8859-1");
        map.put("cs", "ISO-8859-2");
        map.put("da", "ISO-8859-1");
        map.put("de", "ISO-8859-1");
        map.put("el", "ISO-8859-7");
        map.put("en", "ISO-8859-1");
        map.put("es", "ISO-8859-1");
        map.put("et", "ISO-8859-1");
        map.put("fi", "ISO-8859-1");
        map.put("fr", "ISO-8859-1");
        map.put("hr", "ISO-8859-2");
        map.put("hu", "ISO-8859-2");
        map.put("is", "ISO-8859-1");
        map.put("it", "ISO-8859-1");
        map.put("iw", "ISO-8859-8");
        map.put("ja", "Shift_JIS");
        map.put("ko", "EUC-KR");
        map.put("lt", "ISO-8859-2");
        map.put("lv", "ISO-8859-2");
        map.put("mk", "ISO-8859-5");
        map.put("nl", "ISO-8859-1");
        map.put("no", "ISO-8859-1");
        map.put("pl", "ISO-8859-2");
        map.put("pt", "ISO-8859-1");
        map.put("ro", "ISO-8859-2");
        map.put("ru", "ISO-8859-5");
        map.put("sh", "ISO-8859-5");
        map.put("sk", "ISO-8859-2");
        map.put("sl", "ISO-8859-2");
        map.put("sq", "ISO-8859-2");
        map.put("sr", "ISO-8859-5");
        map.put("sv", "ISO-8859-1");
        map.put("tr", "ISO-8859-9");
        map.put("uk", "ISO-8859-5");
        map.put("zh", "GB18030");
        map.put("zh_TW", "Big5");
    }

    public a() {
        Map[] mapArr = new Map[6];
        this.a = mapArr;
        try {
            String property = System.getProperty("user.home");
            if (property != null) {
                FileInputStream fileInputStream = new FileInputStream(new File(property + File.separator + "charset.properties"));
                Properties properties = new Properties();
                properties.load(fileInputStream);
                mapArr[2] = new HashMap(properties);
            }
        } catch (Exception unused) {
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(System.getProperty("java.home"));
            String str = File.separator;
            sb.append(str);
            sb.append("lib");
            sb.append(str);
            sb.append("charset.properties");
            String string = sb.toString();
            Map[] mapArr2 = this.a;
            FileInputStream fileInputStream2 = new FileInputStream(new File(string));
            Properties properties2 = new Properties();
            properties2.load(fileInputStream2);
            mapArr2[3] = new HashMap(properties2);
        } catch (Exception unused2) {
        }
        Map[] mapArr3 = this.a;
        InputStream resourceAsStream = a.class.getResourceAsStream("/META-INF/charset.properties");
        HashMap map = null;
        if (resourceAsStream != null) {
            try {
                Properties properties3 = new Properties();
                properties3.load(resourceAsStream);
                map = new HashMap(properties3);
            } catch (IOException unused3) {
            }
        }
        mapArr3[4] = map;
        Map[] mapArr4 = this.a;
        mapArr4[5] = b;
        mapArr4[0] = new Hashtable();
    }

    public final String a(String str) {
        String str2;
        if (str != null && str.length() > 0) {
            int i = 0;
            while (true) {
                Map[] mapArr = this.a;
                if (i >= mapArr.length) {
                    mapArr[0].put(str, InitSecurityBridge.BLANK_STRING);
                    break;
                }
                Map map = mapArr[i];
                if (map != null && (str2 = (String) map.get(str)) != null) {
                    if (i > 0) {
                        mapArr[0].put(str, str2);
                    }
                    return str2;
                }
                i++;
            }
        }
        return InitSecurityBridge.BLANK_STRING;
    }

    public final String b(String[] strArr, StringBuffer stringBuffer, int i) {
        String str;
        int i2 = i - 1;
        if (i2 < 0 || (str = strArr[i2]) == null || str.length() <= 0) {
            return InitSecurityBridge.BLANK_STRING;
        }
        stringBuffer.insert(0, strArr[i2]);
        int length = stringBuffer.length();
        for (int i3 = i2; i3 > 0; i3--) {
            if (i3 == i2 || i3 <= 1) {
                stringBuffer.insert(0, '_');
                length++;
            }
            String strB = b(strArr, stringBuffer, i3);
            if (strB.length() > 0) {
                return strB;
            }
            stringBuffer.delete(0, stringBuffer.length() - length);
        }
        return a(stringBuffer.toString());
    }
}
