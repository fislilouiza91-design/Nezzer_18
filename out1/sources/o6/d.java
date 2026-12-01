package o6;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.j;
import com.ahe.android.hybridengine.widget.AHETextViewWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f15037a = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f15039c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f15043g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f15044h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f15038b = AHEWidgetNode.AHEMeasureSpec.c(8388607, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f15040d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static float f15041e = -1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ConcurrentHashMap f15042f = new ConcurrentHashMap();

    public static void a(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-527021576")) {
            iSurgeon.surgeon$dispatch("-527021576", new Object[]{Integer.valueOf(i10)});
        } else {
            if (f15043g) {
                return;
            }
            f15044h = i10;
            f15043g = true;
        }
    }

    public static int b(float f10, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-371151659") ? ((Integer) iSurgeon.surgeon$dispatch("-371151659", new Object[]{context, Float.valueOf(f10)})).intValue() : Math.round(k(context) * (f10 / 375.0f));
    }

    public static int c(Context context, float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-316031695")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-316031695", new Object[]{context, Float.valueOf(f10)})).intValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        return Math.round(f10 * (InstrumentAPI.support(iSurgeon2, "-1844331627") ? ((Float) iSurgeon2.surgeon$dispatch("-1844331627", new Object[]{context})).floatValue() : h(context, false)));
    }

    public static void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "432729168")) {
            iSurgeon.surgeon$dispatch("432729168", new Object[]{Boolean.FALSE});
            return;
        }
        int i10 = f15040d;
        if (AHEngine.p() == null || i10 == l(AHEngine.p(), true)) {
            return;
        }
        g(true);
        h(AHEngine.p(), true);
        f15042f.clear();
        AHETextViewWidgetNode.clearStaticField();
    }

    public static int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-249180581") ? ((Integer) iSurgeon.surgeon$dispatch("-249180581", new Object[0])).intValue() : f15038b;
    }

    public static int f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-822661422") ? ((Integer) iSurgeon.surgeon$dispatch("-822661422", new Object[0])).intValue() : g(false);
    }

    public static int g(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "267345864")) {
            return ((Integer) iSurgeon.surgeon$dispatch("267345864", new Object[]{Boolean.valueOf(z10)})).intValue();
        }
        if ((f15039c == 0 || z10) && AHEngine.p() != null) {
            f15039c = AHEWidgetNode.AHEMeasureSpec.c(k(AHEngine.p()), 1073741824);
        }
        return f15039c;
    }

    public static float h(Context context, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1339659329")) {
            return ((Float) iSurgeon.surgeon$dispatch("-1339659329", new Object[]{context, Boolean.valueOf(z10)})).floatValue();
        }
        if (f15041e < 0.0f || z10) {
            f15041e = context.getResources().getDisplayMetrics().density;
        }
        return f15041e;
    }

    public static int i(Context context, int i10, String str) {
        int iO;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-849515045")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-849515045", new Object[]{context, str, Integer.valueOf(i10)})).intValue();
        }
        if (TextUtils.isEmpty(str)) {
            if (AHEngine.y()) {
                b5.a.b("AEHybridX", "size属性为空字符串");
            }
            return i10;
        }
        ConcurrentHashMap concurrentHashMap = f15042f;
        if (concurrentHashMap.containsKey(str)) {
            return ((Integer) concurrentHashMap.get(str)).intValue();
        }
        try {
            if (str.contains("np")) {
                iO = c(context, Float.parseFloat(str.replace("np", CodeInputView.EMPTY_TEXT)));
            } else if (str.contains("ap")) {
                iO = b(Float.parseFloat(str.replace("ap", CodeInputView.EMPTY_TEXT)), context);
            } else {
                iO = str.contains("rpx") ? o(Float.parseFloat(str.replace("rpx", CodeInputView.EMPTY_TEXT)), context) : b(Float.parseFloat(str), context);
            }
            i10 = iO;
            concurrentHashMap.put(str, Integer.valueOf(i10));
            return i10;
        } catch (NumberFormatException unused) {
            if (AHEngine.y()) {
                b5.a.r("AEHybridX", str, "写法错误，解析出错");
            }
            return i10;
        }
    }

    public static int j(Context context) {
        DisplayMetrics displayMetrics;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "733149583")) {
            return ((Integer) iSurgeon.surgeon$dispatch("733149583", new Object[]{context})).intValue();
        }
        if (context == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null) {
            return 0;
        }
        return displayMetrics.heightPixels;
    }

    public static int k(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1307212950") ? ((Integer) iSurgeon.surgeon$dispatch("-1307212950", new Object[]{context})).intValue() : l(context, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v9, types: [boolean, int] */
    public static int l(Context context, boolean z10) {
        int i10;
        ?? A;
        ?? r6;
        int iIntValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1868849616")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1868849616", new Object[]{context, Boolean.valueOf(z10)})).intValue();
        }
        if (j.m() != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-612533017")) {
                iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("-612533017", new Object[]{context})).intValue();
            } else if (f15037a >= 0 || j.m() == null) {
                r6 = f15037a;
            } else {
                A = j.m().a(context);
                f15037a = A;
            }
            if (1 == r6) {
                r6 = A;
                r6 = iIntValue;
                return j.m().b(context, z10);
            }
        }
        r6 = A;
        r6 = iIntValue;
        if (f15040d < 0 || z10) {
            if (context != null && context.getResources() != null) {
                Configuration configuration = context.getResources().getConfiguration();
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                if (displayMetrics != null) {
                    if (!f15043g || (i10 = f15044h) == 3) {
                        if ((configuration == null || configuration.orientation != 1) && configuration != null && configuration.orientation == 2) {
                            f15040d = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
                        } else {
                            f15040d = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
                        }
                    } else if (i10 == 1) {
                        f15040d = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
                    } else if (i10 == 2) {
                        f15040d = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
                    }
                }
            }
            return 0;
        }
        return f15040d;
    }

    public static int m(float f10, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "779219431") ? ((Integer) iSurgeon.surgeon$dispatch("779219431", new Object[]{context, Float.valueOf(f10)})).intValue() : Math.round((f10 * 375.0f) / k(context));
    }

    public static float n(float f10, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1496316298") ? ((Float) iSurgeon.surgeon$dispatch("-1496316298", new Object[]{context, Float.valueOf(f10)})).floatValue() : f10 / context.getResources().getDisplayMetrics().scaledDensity;
    }

    public static int o(float f10, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "664827552") ? ((Integer) iSurgeon.surgeon$dispatch("664827552", new Object[]{context, Float.valueOf(f10)})).intValue() : Math.round(k(context) * (f10 / 750.0f));
    }
}
