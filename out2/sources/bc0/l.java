package bc0;

import android.content.Context;
import android.text.TextUtils;
import android.util.LruCache;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final LruCache<String, Integer> a = new LruCache<>(100);
    public static final HashMap<String, String> b;
    public static final HashMap<String, Integer> c;

    static {
        HashMap<String, String> map = new HashMap<>(10);
        b = map;
        c = new HashMap<>(10);
        map.put("e755", "icCameraFlip");
        map.put("e6ee", "icCameraSurface");
        map.put("e6ef", "icCameraLine");
        map.put("e707", "icWallet");
        map.put("e6e6", "icSearch");
        map.put("e756", "icImgSearchAB");
        map.put("&#xe756;", "icImgSearchAB");
        map.put("e752", "icImgSearch");
        map.put("&#xe752;", "icImgSearch");
    }

    public static String a(Context context, String str) {
        int iC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1212916918")) {
            return (String) iSurgeon.surgeon$dispatch("1212916918", new Object[]{context, str});
        }
        return (context == null || TextUtils.isEmpty(str) || (iC = c(context, str)) == 0) ? InitSecurityBridge.BLANK_STRING : context.getString(iC);
    }

    public static int b(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1983747964")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1983747964", new Object[]{context, str})).intValue();
        }
        if (!TextUtils.isEmpty(str)) {
            LruCache<String, Integer> lruCache = a;
            Integer numValueOf = lruCache.get(str);
            if (numValueOf == null) {
                try {
                    numValueOf = Integer.valueOf(context.getResources().getIdentifier(b.get(str), "string", context.getPackageName()));
                    lruCache.put(str, numValueOf);
                } catch (Exception unused) {
                }
            }
            return numValueOf.intValue();
        }
        return 0;
    }

    public static int c(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-65519194")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-65519194", new Object[]{context, str})).intValue();
        }
        if (context == null || TextUtils.isEmpty(str)) {
            return 0;
        }
        HashMap<String, Integer> map = c;
        Integer numValueOf = map.get(str);
        if (numValueOf == null) {
            try {
                numValueOf = Integer.valueOf(context.getResources().getIdentifier(str, "string", context.getPackageName()));
                map.put(str, numValueOf);
            } catch (Exception unused) {
                return 0;
            }
        }
        return numValueOf.intValue();
    }

    public static String d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1902231588")) {
            return (String) iSurgeon.surgeon$dispatch("1902231588", new Object[]{str});
        }
        if (TextUtils.isEmpty(str)) {
            return InitSecurityBridge.BLANK_STRING;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            sb.append(Integer.toHexString(str.charAt(i)));
        }
        return sb.toString();
    }
}
