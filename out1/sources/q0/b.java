package q0;

import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.taobao.statistic.TBS;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class b {
    public static final int EVENTID_DEV_STORAGE = 15307;
    public static final int EVENTID_ERROR = 15306;
    public static final int EVENTID_MONITOR = 15301;
    public static final int EVENTID_PA_APPS = 15305;
    public static final int EVENTID_PA_SAPP = 15303;
    public static final int EVENTID_PA_UCSDK = 15309;
    public static boolean OFF = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Method f15357a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f15358b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f15359c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f15360d = false;

    public static void commitEvent(int i10, String str, String str2, String str3) {
        if (f15357a == null || y.f.f16985a.f16989c == 0) {
            return;
        }
        try {
            if (c1.n.e()) {
                c1.n.a();
            }
            f15357a.invoke(null, Integer.valueOf(i10), str, str2, str3);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static void init() {
        if (f15360d) {
            return;
        }
        try {
            int i10 = TBS.Ext.a;
            Class cls = Integer.TYPE;
            f15357a = TBS.Ext.class.getDeclaredMethod("commitEvent", cls, Object.class, Object.class, Object.class);
            f15358b = TBS.Ext.class.getDeclaredMethod("commitEvent", String.class, cls, Object.class, Object.class, Object.class, String[].class);
            f15359c = TBS.Ext.class.getDeclaredMethod("commitEvent", cls, Object.class, Object.class, Object.class, String[].class);
            f15360d = true;
        } catch (ClassNotFoundException unused) {
            c1.n.a();
        } catch (NoSuchMethodException unused2) {
            c1.n.a();
        }
    }

    public static String toArgString(Map<String, Object> map) {
        if (map == null || map.isEmpty()) {
            return CodeInputView.EMPTY_TEXT;
        }
        StringBuilder sb2 = new StringBuilder(map.size() * 28);
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            if (!TextUtils.isEmpty(key)) {
                sb2.append(key);
                sb2.append("=");
                sb2.append(entry.getValue());
                sb2.append(",");
            }
        }
        return sb2.substring(0, sb2.length() - 1);
    }

    public static void commitEvent(String str, int i10, String str2, String str3, String str4, String str5) {
        if (f15358b == null || y.f.f16985a.f16989c == 0) {
            return;
        }
        try {
            if (c1.n.e()) {
                Objects.toString(TextUtils.concat(str5));
                c1.n.a();
            }
            f15358b.invoke(null, str, Integer.valueOf(i10), str2, str3, str4, new String[]{str5});
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static void commitEvent(int i10, String str, String str2, String str3, String[] strArr) {
        if (f15359c == null || y.f.f16985a.f16989c == 0) {
            return;
        }
        try {
            if (c1.n.e()) {
                Objects.toString(TextUtils.concat(strArr));
                c1.n.a();
            }
            f15359c.invoke(null, Integer.valueOf(i10), str, str2, str3, strArr);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
