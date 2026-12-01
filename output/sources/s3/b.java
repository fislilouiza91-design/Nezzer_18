package s3;

import android.text.TextUtils;
import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-298625619")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-298625619", new Object[]{str})).booleanValue();
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        char[] charArray = str.toCharArray();
        if (charArray.length <= 0 || charArray.length > 255) {
            return false;
        }
        boolean z12 = false;
        for (char c12 : charArray) {
            if ((c12 >= 'A' && c12 <= 'Z') || ((c12 >= 'a' && c12 <= 'z') || c12 == '*')) {
                z12 = true;
            } else if ((c12 < '0' || c12 > '9') && c12 != '.' && c12 != '-' && c12 != '/') {
                return false;
            }
        }
        return z12;
    }

    public static String b(Map<String, String> map, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-538129835")) {
            return (String) iSurgeon.surgeon$dispatch("-538129835", new Object[]{map, str});
        }
        if (map == null || map.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(64);
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey() != null) {
                    sb2.append(URLEncoder.encode(entry.getKey(), str));
                    sb2.append("=");
                    sb2.append(URLEncoder.encode(e(entry.getValue()), str).replace("+", "%20"));
                    sb2.append(ContainerUtils.FIELD_DELIMITER);
                }
            }
            sb2.deleteCharAt(sb2.length() - 1);
        } catch (UnsupportedEncodingException e12) {
            ALog.d("Request", "format params failed", null, e12, new Object[0]);
        }
        return sb2.toString();
    }

    public static boolean c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1126428933")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1126428933", new Object[]{str})).booleanValue();
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        char[] charArray = str.toCharArray();
        if (charArray.length < 7 || charArray.length > 15) {
            return false;
        }
        int i12 = 0;
        int i13 = 0;
        for (char c12 : charArray) {
            if (c12 >= '0' && c12 <= '9') {
                i13 = ((i13 * 10) + c12) - 48;
                if (i13 > 255) {
                    return false;
                }
            } else {
                if (c12 != '.' || (i12 = i12 + 1) > 3) {
                    return false;
                }
                i13 = 0;
            }
        }
        return true;
    }

    public static boolean d(String str) {
        int i12;
        boolean z12;
        int i13;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1782334969")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1782334969", new Object[]{str})).booleanValue();
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        char[] charArray = str.toCharArray();
        if (charArray.length < 2) {
            return false;
        }
        if (charArray[0] != ':') {
            i12 = 0;
            z12 = false;
            i13 = 0;
        } else {
            if (charArray[1] != ':') {
                return false;
            }
            i12 = 1;
            z12 = false;
            i13 = 1;
        }
        int i14 = 0;
        boolean z13 = true;
        while (i12 < charArray.length) {
            char c12 = charArray[i12];
            int iDigit = Character.digit(c12, 16);
            if (iDigit != -1) {
                i14 = (i14 << 4) + iDigit;
                if (i14 > 65535) {
                    return false;
                }
                z13 = false;
            } else {
                if (c12 != ':' || (i13 = i13 + 1) > 7) {
                    return false;
                }
                if (!z13) {
                    i14 = 0;
                    z13 = true;
                } else {
                    if (z12) {
                        return false;
                    }
                    z12 = true;
                }
            }
            i12++;
        }
        return z12 || i13 >= 7;
    }

    public static String e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1065475877")) {
            return (String) iSurgeon.surgeon$dispatch("-1065475877", new Object[]{str});
        }
        return str == null ? "" : str;
    }

    public static String f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1092044989")) {
            return (String) iSurgeon.surgeon$dispatch("1092044989", new Object[]{str});
        }
        StringBuilder sb2 = new StringBuilder(str);
        sb2.reverse();
        return sb2.toString().replace('-', ':').replace('*', ':');
    }
}
