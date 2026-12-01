package wv;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.appBar.types.AtmosphereMode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.i;
import kotlin.text.c;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import vv.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean a(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2082394017")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2082394017", new Object[]{this, obj})).booleanValue();
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof String) {
            return t.m((String) obj, "true", true);
        }
        return false;
    }

    public final Integer b(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "693973566")) {
            return (Integer) iSurgeon.surgeon$dispatch("693973566", new Object[]{this, obj});
        }
        String str = obj instanceof String ? (String) obj : null;
        if (str != null && str.length() != 0 && str.charAt(0) == '#') {
            String strSubstring = str.substring(1);
            i.e(strSubstring, "this as java.lang.String).substring(startIndex)");
            int length = strSubstring.length();
            if (length == 6) {
                strSubstring = "FF".concat(strSubstring);
            } else if (length == 8) {
            }
            try {
                c.a(16);
                return Integer.valueOf((int) Long.parseLong(strSubstring, 16));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    @NotNull
    public final vv.b c(@NotNull Map<String, ? extends Object> map) {
        Pair pair;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1929146083")) {
            return (vv.b) iSurgeon.surgeon$dispatch("1929146083", new Object[]{this, map});
        }
        i.f(map, "atmosphere");
        Object obj = map.get("ae_home_config");
        Map linkedHashMap = obj instanceof Map ? (Map) obj : null;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
        }
        boolean zA = a(linkedHashMap.get("isMotionDarkMode"));
        Integer numB = b(linkedHashMap.get("bgColor"));
        Integer numB2 = b(linkedHashMap.get("toolbarColor"));
        Integer numB3 = b(linkedHashMap.get("venueBgColor"));
        Integer numB4 = b(linkedHashMap.get("topBackgroundColor"));
        boolean zA2 = a(linkedHashMap.get("isEnableTranslateMotion"));
        Object obj2 = linkedHashMap.get("motionTopImage");
        String str = obj2 instanceof String ? (String) obj2 : null;
        if (str == null || w.E(str)) {
            str = null;
        }
        Object obj3 = linkedHashMap.get("topImage");
        String str2 = obj3 instanceof String ? (String) obj3 : null;
        if (str2 == null || w.E(str2)) {
            str2 = null;
        }
        if (numB3 != null) {
            pair = new Pair(AtmosphereMode.VENUE, (Object) null);
        } else if (!zA2 || str == null) {
            pair = str2 != null ? new Pair(AtmosphereMode.STATIC, str2) : new Pair(AtmosphereMode.FALLBACK, (Object) null);
        } else {
            pair = new Pair(AtmosphereMode.MOTION, str);
        }
        return new vv.b((AtmosphereMode) pair.component1(), (String) pair.component2(), new e(numB, numB2, zA, numB3), numB4);
    }
}
