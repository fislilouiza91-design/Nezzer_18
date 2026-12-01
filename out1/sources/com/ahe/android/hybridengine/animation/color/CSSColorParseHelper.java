package com.ahe.android.hybridengine.animation.color;

import android.graphics.Color;
import androidx.annotation.ColorInt;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.aliexpress.aeui.iconfont.AEFontType;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.ranges.h;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.i;
import kotlin.text.j;
import kotlin.text.k;
import kotlin.text.t;
import kotlin.text.w;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class CSSColorParseHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final CSSColorParseHelper f4943a = new CSSColorParseHelper();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final e f4944b = f.b(new a<Regex>() { // from class: com.ahe.android.hybridengine.animation.color.CSSColorParseHelper$RGBA_REGEX$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Regex invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1572403308") ? (Regex) iSurgeon.surgeon$dispatch("-1572403308", new Object[]{this}) : new Regex("^rgba?\\((\\d{1,3}%?)\\s*[, ]\\s*(\\d{1,3}%?)\\s*[, ]\\s*(\\d{1,3}%?)[, ]?\\s*(\\d|(?:\\d?\\.\\d+))?\\)$", RegexOption.IGNORE_CASE);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final HashMap f4945c;

    static {
        HashMap map = new HashMap();
        androidx.recyclerview.widget.a.b(-984833, -332841, "aliceblue", "antiquewhite", map);
        androidx.recyclerview.widget.a.b(-16711681, -8388652, "aqua", "aquamarine", map);
        androidx.recyclerview.widget.a.b(-983041, -657956, "azure", "beige", map);
        androidx.recyclerview.widget.a.b(-6972, -16777216, "bisque", AEFontType.FONT_FAMILY_BLACK, map);
        androidx.recyclerview.widget.a.b(-5171, -16776961, "blanchedalmond", "blue", map);
        androidx.recyclerview.widget.a.b(-7722014, -5952982, "blueviolet", "brown", map);
        androidx.recyclerview.widget.a.b(-2180985, -10510688, "burlywood", "cadetblue", map);
        androidx.recyclerview.widget.a.b(-8388864, -2987746, "chartreuse", "chocolate", map);
        androidx.recyclerview.widget.a.b(-32944, -10185235, "coral", "cornflowerblue", map);
        androidx.recyclerview.widget.a.b(-1828, -2354116, "cornsilk", "crimson", map);
        androidx.recyclerview.widget.a.b(-16711681, -16777077, "cyan", "darkblue", map);
        androidx.recyclerview.widget.a.b(-16741493, -4684277, "darkcyan", "darkgoldenrod", map);
        androidx.recyclerview.widget.a.b(-5658199, -16751616, "darkgray", "darkgreen", map);
        androidx.recyclerview.widget.a.b(-4343957, -7667573, "darkkhaki", "darkmagenta", map);
        androidx.recyclerview.widget.a.b(-11179217, -29696, "darkolivegreen", "darkorange", map);
        androidx.recyclerview.widget.a.b(-6737204, -7667712, "darkorchid", "darkred", map);
        androidx.recyclerview.widget.a.b(-1468806, -7357297, "darksalmon", "darkseagreen", map);
        androidx.recyclerview.widget.a.b(-12042869, -13676721, "darkslateblue", "darkslategray", map);
        androidx.recyclerview.widget.a.b(-13676721, -16724271, "darkslategrey", "darkturquoise", map);
        androidx.recyclerview.widget.a.b(-7077677, -60269, "darkviolet", "deeppink", map);
        androidx.recyclerview.widget.a.b(-16728065, -9868951, "deepskyblue", "dimgray", map);
        androidx.recyclerview.widget.a.b(-9868951, -14774017, "dimgrey", "dodgerblue", map);
        androidx.recyclerview.widget.a.b(-5103070, -1296, "firebrick", "floralwhite", map);
        androidx.recyclerview.widget.a.b(-14513374, -65281, "forestgreen", "fuchsia", map);
        androidx.recyclerview.widget.a.b(-2302756, -460545, "gainsboro", "ghostwhite", map);
        androidx.recyclerview.widget.a.b(-10496, -2448096, "gold", "goldenrod", map);
        androidx.recyclerview.widget.a.b(-8355712, -8355712, "gray", "grey", map);
        androidx.recyclerview.widget.a.b(-16744448, -5374161, "green", "greenyellow", map);
        androidx.recyclerview.widget.a.b(-983056, -38476, "honeydew", "hotpink", map);
        androidx.recyclerview.widget.a.b(-3318692, -11861886, "indianred", "indigo", map);
        androidx.recyclerview.widget.a.b(-16, -989556, "ivory", "khaki", map);
        androidx.recyclerview.widget.a.b(-1644806, -3851, "lavender", "lavenderblush", map);
        androidx.recyclerview.widget.a.b(-8586240, -1331, "lawngreen", "lemonchiffon", map);
        androidx.recyclerview.widget.a.b(-5383962, -1015680, "lightblue", "lightcoral", map);
        androidx.recyclerview.widget.a.b(-2031617, -329006, "lightcyan", "lightgoldenrodyellow", map);
        androidx.recyclerview.widget.a.b(-2894893, -2894893, "lightgray", "lightgrey", map);
        androidx.recyclerview.widget.a.b(-7278960, -18751, "lightgreen", "lightpink", map);
        androidx.recyclerview.widget.a.b(-24454, -14634326, "lightsalmon", "lightseagreen", map);
        androidx.recyclerview.widget.a.b(-7876870, -8943463, "lightskyblue", "lightslategray", map);
        androidx.recyclerview.widget.a.b(-8943463, -5192482, "lightslategrey", "lightsteelblue", map);
        androidx.recyclerview.widget.a.b(-32, -16711936, "lightyellow", "lime", map);
        androidx.recyclerview.widget.a.b(-13447886, -331546, "limegreen", "linen", map);
        androidx.recyclerview.widget.a.b(-65281, -8388608, "magenta", "maroon", map);
        androidx.recyclerview.widget.a.b(-10039894, -16777011, "mediumaquamarine", "mediumblue", map);
        androidx.recyclerview.widget.a.b(-4565549, -7114533, "mediumorchid", "mediumpurple", map);
        androidx.recyclerview.widget.a.b(-12799119, -8689426, "mediumseagreen", "mediumslateblue", map);
        androidx.recyclerview.widget.a.b(-16713062, -12004916, "mediumspringgreen", "mediumturquoise", map);
        androidx.recyclerview.widget.a.b(-3730043, -15132304, "mediumvioletred", "midnightblue", map);
        androidx.recyclerview.widget.a.b(-655366, -6943, "mintcream", "mistyrose", map);
        androidx.recyclerview.widget.a.b(-6987, -8531, "moccasin", "navajowhite", map);
        androidx.recyclerview.widget.a.b(-16777088, -133658, "navy", "oldlace", map);
        androidx.recyclerview.widget.a.b(-8355840, -9728477, "olive", "olivedrab", map);
        androidx.recyclerview.widget.a.b(-23296, -47872, "orange", "orangered", map);
        androidx.recyclerview.widget.a.b(-2461482, -1120086, "orchid", "palegoldenrod", map);
        androidx.recyclerview.widget.a.b(-6751336, -5247250, "palegreen", "paleturquoise", map);
        androidx.recyclerview.widget.a.b(-2396013, -4139, "palevioletred", "papayawhip", map);
        androidx.recyclerview.widget.a.b(-9543, -3308225, "peachpuff", "peru", map);
        androidx.recyclerview.widget.a.b(-16181, -2252579, "pink", "plum", map);
        androidx.recyclerview.widget.a.b(-5185306, -8388480, "powderblue", "purple", map);
        androidx.recyclerview.widget.a.b(-10079335, -65536, "rebeccapurple", "red", map);
        androidx.recyclerview.widget.a.b(-4419697, -12490271, "rosybrown", "royalblue", map);
        androidx.recyclerview.widget.a.b(-7650029, -360334, "saddlebrown", "salmon", map);
        androidx.recyclerview.widget.a.b(-744352, -13726889, "sandybrown", "seagreen", map);
        androidx.recyclerview.widget.a.b(-2578, -6270419, "seashell", "sienna", map);
        androidx.recyclerview.widget.a.b(-4144960, -7876885, "silver", "skyblue", map);
        androidx.recyclerview.widget.a.b(-9807155, -9404272, "slateblue", "slategray", map);
        androidx.recyclerview.widget.a.b(-9404272, -1286, "slategrey", "snow", map);
        androidx.recyclerview.widget.a.b(-16711809, -12156236, "springgreen", "steelblue", map);
        androidx.recyclerview.widget.a.b(-2968436, -16744320, "tan", "teal", map);
        androidx.recyclerview.widget.a.b(-2572328, -40121, "thistle", "tomato", map);
        androidx.recyclerview.widget.a.b(-12525360, -1146130, "turquoise", "violet", map);
        androidx.recyclerview.widget.a.b(-663885, -1, "wheat", "white", map);
        androidx.recyclerview.widget.a.b(-657931, -256, "whitesmoke", "yellow", map);
        androidx.recyclerview.widget.a.b(-6632142, 0, "yellowgreen", "transparent", map);
        f4945c = map;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0075 A[PHI: r0
      0x0075: PHI (r0v3 double) = (r0v1 double), (r0v2 double) binds: [B:23:0x0073, B:26:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    public static final int a(j jVar, String str, int i10) {
        k.b bVarD;
        i iVarC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-382867369")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-382867369", new Object[]{jVar, str, Integer.valueOf(i10)})).intValue();
        }
        String str2 = null;
        if (jVar != null && (bVarD = jVar.d()) != null && (iVarC = bVarD.c(i10)) != null) {
            str2 = iVarC.a;
        }
        if (str2 == null) {
            throw new IllegalArgumentException(kotlin.jvm.internal.i.l(str, "Expected rgb or rgba notation, got "));
        }
        boolean zX = w.x(str2, '%');
        CSSColorParseHelper cSSColorParseHelper = f4943a;
        if (!zX) {
            return cSSColorParseHelper.c(Integer.parseInt(str2));
        }
        double dDoubleValue = Double.parseDouble(w.T('%', str2, str2)) / 100.0d;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "422249739")) {
            dDoubleValue = ((Double) iSurgeon2.surgeon$dispatch("422249739", new Object[]{cSSColorParseHelper, Double.valueOf(dDoubleValue)})).doubleValue();
        } else {
            double d10 = 0.0d;
            if (dDoubleValue < 0.0d) {
                dDoubleValue = d10;
            } else {
                d10 = 1.0d;
                if (dDoubleValue > 1.0d) {
                    dDoubleValue = d10;
                }
            }
        }
        return (int) (dDoubleValue * 255.0d);
    }

    public final boolean b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-147254908")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-147254908", new Object[]{this, str})).booleanValue();
        }
        return (str == null || str.length() == 0 || (!t.t(str, "rgb", false) && !t.t(str, Constants.Prefix.COLOR_PREFIX, false) && !f4945c.containsKey(str))) ? false : true;
    }

    public final int c(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1269997898") ? ((Integer) iSurgeon.surgeon$dispatch("1269997898", new Object[]{this, Integer.valueOf(i10)})).intValue() : h.b(i10, 0, 255);
    }

    @ColorInt
    public final int d(@NotNull String str) throws IllegalArgumentException {
        int color;
        k.b bVarD;
        i iVarC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-136724551")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-136724551", new Object[]{this, str})).intValue();
        }
        kotlin.jvm.internal.i.f(str, "v");
        HashMap map = f4945c;
        if (map.containsKey(str)) {
            Object obj = map.get(str);
            kotlin.jvm.internal.i.c(obj);
            return ((Number) obj).intValue();
        }
        h4.a aVar = h4.a.f13648a;
        Object objA = aVar.a(str);
        if (objA != null && (objA instanceof Integer)) {
            return ((Number) objA).intValue();
        }
        if (t.t(str, "rgb", false)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "2102682345")) {
                color = ((Integer) iSurgeon2.surgeon$dispatch("2102682345", new Object[]{this, str})).intValue();
            } else {
                ISurgeon iSurgeon3 = $surgeonFlag;
                j jVarFind$default = Regex.find$default(InstrumentAPI.support(iSurgeon3, "1674087722") ? (Regex) iSurgeon3.surgeon$dispatch("1674087722", new Object[]{this}) : (Regex) f4944b.getValue(), str, 0, 2, (Object) null);
                int iA = a(jVarFind$default, str, 1);
                int iA2 = a(jVarFind$default, str, 2);
                int iA3 = a(jVarFind$default, str, 3);
                double d10 = 1.0d;
                if (jVarFind$default != null && (bVarD = jVarFind$default.d()) != null && (iVarC = bVarD.c(4)) != null) {
                    d10 = Double.parseDouble(iVarC.a);
                }
                int i10 = (int) (d10 * ((double) 255));
                ISurgeon iSurgeon4 = $surgeonFlag;
                color = Color.argb(InstrumentAPI.support(iSurgeon4, "1148593755") ? ((Integer) iSurgeon4.surgeon$dispatch("1148593755", new Object[]{this, Integer.valueOf(i10)})).intValue() : c(i10), iA, iA2, iA3);
            }
        } else {
            if (!t.t(str, Constants.Prefix.COLOR_PREFIX, false)) {
                throw new IllegalArgumentException(kotlin.jvm.internal.i.l(str, "Only hexadecimal, rgb, and rgba notations are accepted, got "));
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "1732470613")) {
                color = ((Integer) iSurgeon5.surgeon$dispatch("1732470613", new Object[]{this, str})).intValue();
            } else {
                int length = str.length();
                if (length == 4) {
                    color = Color.parseColor(Constants.Prefix.COLOR_PREFIX + t.o(2, String.valueOf(str.charAt(1))) + t.o(2, String.valueOf(str.charAt(2))) + t.o(2, String.valueOf(str.charAt(3))));
                } else if (length == 7) {
                    color = Color.parseColor(str);
                } else {
                    if (length != 9) {
                        throw new IllegalArgumentException(kotlin.jvm.internal.i.l(str, "Illegal length for hex format "));
                    }
                    String strSubstring = str.substring(7, 9);
                    kotlin.jvm.internal.i.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    String str2 = String.valueOf('#') + strSubstring;
                    String strSubstring2 = str.substring(1, 7);
                    kotlin.jvm.internal.i.e(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    color = Color.parseColor(kotlin.jvm.internal.i.l(strSubstring2, str2));
                }
            }
        }
        aVar.b(Integer.valueOf(color), str);
        return color;
    }

    @ColorInt
    public final int e(@Nullable String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "275392426")) {
            return ((Integer) iSurgeon.surgeon$dispatch("275392426", new Object[]{this, str, -1})).intValue();
        }
        if (str == null || str.length() == 0) {
            return -1;
        }
        HashMap map = f4945c;
        if (map.containsKey(str)) {
            Object obj2 = map.get(str);
            kotlin.jvm.internal.i.c(obj2);
            return ((Number) obj2).intValue();
        }
        try {
            obj = Result.constructor-impl(Integer.valueOf(f4943a.d(str)));
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            kotlin.jvm.internal.i.l(th3, "color parse error ");
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Integer num = (Integer) obj;
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }
}
