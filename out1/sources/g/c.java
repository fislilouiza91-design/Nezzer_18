package g;

import android.content.Context;
import android.os.Build;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alipay.alipaysecuritysdk.apdid.bridge.JNIBridge;
import d.d;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static TreeMap f13415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f13416b = {"AD1", "AD2", "AD3", "AD8", "AD9", "AD10", "AD11", "AD12", "AD14", "AD15", "AD16", "AD18", "AD20", "AD23", "AD24", "AD27", "AD28", "AD29", "AD30", "AD31", "AD34", "AA1", "AA2", "AA3", "AA4", "AC4", "AC10", "AE1", "AE2", "AE3", "AE4", "AE5", "AE6", "AE7", "AE8", "AE9", "AE10", "AE11", "AE12", "AE13", "AE14", "AE15"};

    public static synchronized String a(Context context, Map<String, String> map) {
        StringBuffer stringBuffer;
        try {
            if (f13415a == null) {
                b(context, map);
            }
            TreeMap treeMap = new TreeMap();
            String[] strArr = f13416b;
            int i10 = 0;
            for (int i11 = 0; i11 < 42; i11++) {
                String str = strArr[i11];
                if (f13415a.containsKey(str)) {
                    treeMap.put(str, f13415a.get(str));
                }
            }
            stringBuffer = new StringBuffer();
            ArrayList arrayList = new ArrayList(treeMap.keySet());
            Collections.sort(arrayList);
            while (i10 < arrayList.size()) {
                String str2 = (String) arrayList.get(i10);
                String str3 = (String) treeMap.get(str2);
                if (str3 == null) {
                    str3 = CodeInputView.EMPTY_TEXT;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i10 == 0 ? CodeInputView.EMPTY_TEXT : "&");
                sb2.append(str2);
                sb2.append("=");
                sb2.append(str3);
                stringBuffer.append(sb2.toString());
                i10++;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return d.B(stringBuffer.toString());
    }

    public static synchronized void b(Context context, Map<String, String> map) {
        HashMap map2;
        HashMap map3;
        HashMap map4;
        String str;
        try {
            TreeMap treeMap = new TreeMap();
            f13415a = treeMap;
            synchronized (a.class) {
                map2 = new HashMap(10);
                String strH = d.h("tid", map);
                String strH2 = d.h("utdid", map);
                String strH3 = d.h("userId", map);
                String strH4 = d.h("appName", map);
                String strH5 = d.h("appKeyClient", map);
                String strH6 = d.h("tmxSessionId", map);
                String strH7 = d.h("sessionId", map);
                String strH8 = d.h("encodeUmid", map);
                String strH9 = d.h("forceReport", map);
                String strA = k.c.a(context);
                map2.put("AC1", strH);
                map2.put("AC2", strH2);
                map2.put("AC3", CodeInputView.EMPTY_TEXT);
                map2.put("AC4", strA);
                map2.put("AC5", strH3);
                map2.put("AC6", strH6);
                map2.put("AC7", e.b.a(context));
                map2.put("AC8", strH4);
                map2.put("AC9", strH5);
                map2.put("AC10", strH7);
                map2.put("AC13", strH9);
                map2.put("AC14", strH8);
            }
            treeMap.putAll(map2);
            TreeMap treeMap2 = f13415a;
            synchronized (b.class) {
                map3 = new HashMap(18);
                map3.put("AE1", "android");
                map3.put("AE2", m.b.c() ? "1" : SplashScreen.track.spmD);
                map3.put("AE3", m.b.b(context) ? "1" : SplashScreen.track.spmD);
                map3.put("AE4", Build.BOARD);
                map3.put("AE5", Build.BRAND);
                map3.put("AE6", Build.DEVICE);
                map3.put("AE7", Build.DISPLAY);
                map3.put("AE8", Build.VERSION.INCREMENTAL);
                map3.put("AE9", Build.MANUFACTURER);
                map3.put("AE10", Build.MODEL);
                map3.put("AE11", Build.PRODUCT);
                map3.put("AE12", Build.VERSION.RELEASE);
                map3.put("AE13", Build.VERSION.SDK);
                map3.put("AE14", Build.TAGS);
                map3.put("AE15", m.b.a("ro.kernel.qemu", SplashScreen.track.spmD));
                map3.put("AE20", JNIBridge.getNativeProp(context, "AE20", (String) null));
                String str2 = CodeInputView.EMPTY_TEXT;
                try {
                    FileReader fileReader = new FileReader("/proc/cpuinfo");
                    BufferedReader bufferedReader = new BufferedReader(fileReader);
                    String[] strArrSplit = bufferedReader.readLine().split(":\\s+", 2);
                    if (strArrSplit.length > 1) {
                        str2 = strArrSplit[1];
                    }
                    fileReader.close();
                    bufferedReader.close();
                } catch (Throwable th2) {
                    o.b.e("SEC_SDK-tool", th2);
                }
                map3.put("AE21", str2);
            }
            treeMap2.putAll(map3);
            f13415a.putAll(d.t(context));
            TreeMap treeMap3 = f13415a;
            synchronized (d.class) {
                String strH10 = d.h("appchannel", map);
                map4 = new HashMap(5);
                map4.put("AA1", context.getPackageName());
                try {
                    str = context.getPackageManager().getPackageInfo(context.getPackageName(), 16).versionName;
                } catch (Exception e10) {
                    o.b.e("SEC_SDK-tool", e10);
                    str = "0.0.0";
                }
                map4.put("AA2", str);
                map4.put("AA3", "APPSecuritySDK-" + c.a.a().locale.getName());
                map4.put("AA4", "P5.0.6.20260512");
                map4.put("AA6", strH10);
                map4.put("AA13", JNIBridge.getNativeProp(context, "AA13", (String) null));
            }
            treeMap3.putAll(map4);
        } catch (Throwable th3) {
            throw th3;
        }
    }
}
