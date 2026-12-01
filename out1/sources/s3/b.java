package s3;

import android.text.TextUtils;
import anet.channel.util.ALog;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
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
        boolean z10 = false;
        for (char c10 : charArray) {
            if ((c10 >= 'A' && c10 <= 'Z') || ((c10 >= 'a' && c10 <= 'z') || c10 == '*')) {
                z10 = true;
            } else if ((c10 < '0' || c10 > '9') && c10 != '.' && c10 != '-' && c10 != '/') {
                return false;
            }
        }
        return z10;
    }

    public static String b(Map<String, String> map, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-538129835")) {
            return (String) iSurgeon.surgeon$dispatch("-538129835", new Object[]{map, str});
        }
        if (map == null || map.isEmpty()) {
            return CodeInputView.EMPTY_TEXT;
        }
        StringBuilder sb2 = new StringBuilder(64);
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey() != null) {
                    sb2.append(URLEncoder.encode(entry.getKey(), str));
                    sb2.append("=");
                    sb2.append(URLEncoder.encode(e(entry.getValue()), str).replace("+", "%20"));
                    sb2.append("&");
                }
            }
            sb2.deleteCharAt(sb2.length() - 1);
        } catch (UnsupportedEncodingException e10) {
            ALog.d("Request", "format params failed", null, e10, new Object[0]);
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
        int i10 = 0;
        int i11 = 0;
        for (char c10 : charArray) {
            if (c10 >= '0' && c10 <= '9') {
                i11 = ((i11 * 10) + c10) - 48;
                if (i11 > 255) {
                    return false;
                }
            } else {
                if (c10 != '.' || (i10 = i10 + 1) > 3) {
                    return false;
                }
                i11 = 0;
            }
        }
        return true;
    }

    public static boolean d(String str) {
        int i10;
        boolean z10;
        int i11;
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
            i10 = 0;
            z10 = false;
            i11 = 0;
        } else {
            if (charArray[1] != ':') {
                return false;
            }
            i10 = 1;
            z10 = false;
            i11 = 1;
        }
        int i12 = 0;
        boolean z11 = true;
        while (i10 < charArray.length) {
            char c10 = charArray[i10];
            int iDigit = Character.digit(c10, 16);
            if (iDigit != -1) {
                i12 = (i12 << 4) + iDigit;
                if (i12 > 65535) {
                    return false;
                }
                z11 = false;
            } else {
                if (c10 != ':' || (i11 = i11 + 1) > 7) {
                    return false;
                }
                if (!z11) {
                    i12 = 0;
                    z11 = true;
                } else {
                    if (z10) {
                        return false;
                    }
                    z10 = true;
                }
            }
            i10++;
        }
        return z10 || i11 >= 7;
    }

    public static String e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1065475877")) {
            return (String) iSurgeon.surgeon$dispatch("-1065475877", new Object[]{str});
        }
        return str == null ? CodeInputView.EMPTY_TEXT : str;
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
