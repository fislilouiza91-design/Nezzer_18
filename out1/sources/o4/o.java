package o4;

import android.text.TextUtils;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.math.BigDecimal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a(Number number, Number number2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1022303897")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1022303897", new Object[]{number, number2})).booleanValue();
        }
        return number.doubleValue() == number2.doubleValue();
    }

    public static boolean b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-675224040")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-675224040", new Object[]{str})).booleanValue();
        }
        return (TextUtils.isEmpty(str) || str.indexOf(".") == -1) ? false : true;
    }

    public static boolean c(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1693463067")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1693463067", new Object[]{obj})).booleanValue();
        }
        return (obj instanceof Double) || (obj instanceof Float) || (obj instanceof BigDecimal);
    }

    public static boolean d(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "430404136")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("430404136", new Object[]{obj})).booleanValue();
        }
        if (obj == null) {
            return false;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof String) {
            String str = (String) obj;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-706136953")) {
                return ((Boolean) iSurgeon2.surgeon$dispatch("-706136953", new Object[]{str})).booleanValue();
            }
            return (str.equals("false") || str.equalsIgnoreCase(SplashScreen.track.spmD) || str.isEmpty()) ? false : true;
        }
        if (obj instanceof JSONArray) {
            return ((JSONArray) obj).size() > 0;
        }
        if (obj instanceof JSONObject) {
            return ((JSONObject) obj).size() > 0;
        }
        return ((obj instanceof Number) && ((Number) obj).intValue() == 0) ? false : true;
    }

    public static double e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1999282721")) {
            return ((Double) iSurgeon.surgeon$dispatch("1999282721", new Object[]{str})).doubleValue();
        }
        try {
            return Double.parseDouble(str);
        } catch (Throwable unused) {
            return 0.0d;
        }
    }

    public static int f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "433932318")) {
            return ((Integer) iSurgeon.surgeon$dispatch("433932318", new Object[]{str})).intValue();
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public static long g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "137614748")) {
            return ((Long) iSurgeon.surgeon$dispatch("137614748", new Object[]{str})).longValue();
        }
        try {
            return Long.parseLong(str);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static Number h(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "123807127")) {
            return (Number) iSurgeon.surgeon$dispatch("123807127", new Object[]{obj});
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            return b(str) ? Double.valueOf(e(str)) : Long.valueOf(g(str));
        }
        if (c(obj)) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        if ((obj instanceof Integer) || (obj instanceof Long)) {
            return Long.valueOf(((Number) obj).longValue());
        }
        return 0L;
    }
}
