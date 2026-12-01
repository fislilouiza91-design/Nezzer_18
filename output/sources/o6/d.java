package o6;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.j;
import com.ahe.android.hybridengine.widget.AHETextViewWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.uc.webview.export.extension.UCCore;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f63965a = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f63967c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f63971g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f63972h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f63966b = AHEWidgetNode.AHEMeasureSpec.c(8388607, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f63968d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static float f63969e = -1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ConcurrentHashMap f63970f = new ConcurrentHashMap();

    public static void a(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-527021576")) {
            iSurgeon.surgeon$dispatch("-527021576", new Object[]{Integer.valueOf(i12)});
        } else {
            if (f63971g) {
                return;
            }
            f63972h = i12;
            f63971g = true;
        }
    }

    public static int b(float f12, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-371151659") ? ((Integer) iSurgeon.surgeon$dispatch("-371151659", new Object[]{context, Float.valueOf(f12)})).intValue() : Math.round(k(context) * (f12 / 375.0f));
    }

    public static int c(Context context, float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-316031695")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-316031695", new Object[]{context, Float.valueOf(f12)})).intValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        return Math.round(f12 * (InstrumentAPI.support(iSurgeon2, "-1844331627") ? ((Float) iSurgeon2.surgeon$dispatch("-1844331627", new Object[]{context})).floatValue() : h(context, false)));
    }

    public static void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "432729168")) {
            iSurgeon.surgeon$dispatch("432729168", new Object[]{Boolean.FALSE});
            return;
        }
        int i12 = f63968d;
        if (AHEngine.p() == null || i12 == l(AHEngine.p(), true)) {
            return;
        }
        g(true);
        h(AHEngine.p(), true);
        f63970f.clear();
        AHETextViewWidgetNode.clearStaticField();
    }

    public static int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-249180581") ? ((Integer) iSurgeon.surgeon$dispatch("-249180581", new Object[0])).intValue() : f63966b;
    }

    public static int f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-822661422") ? ((Integer) iSurgeon.surgeon$dispatch("-822661422", new Object[0])).intValue() : g(false);
    }

    public static int g(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "267345864")) {
            return ((Integer) iSurgeon.surgeon$dispatch("267345864", new Object[]{Boolean.valueOf(z12)})).intValue();
        }
        if ((f63967c == 0 || z12) && AHEngine.p() != null) {
            f63967c = AHEWidgetNode.AHEMeasureSpec.c(k(AHEngine.p()), UCCore.VERIFY_POLICY_QUICK);
        }
        return f63967c;
    }

    public static float h(Context context, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1339659329")) {
            return ((Float) iSurgeon.surgeon$dispatch("-1339659329", new Object[]{context, Boolean.valueOf(z12)})).floatValue();
        }
        if (f63969e < 0.0f || z12) {
            f63969e = context.getResources().getDisplayMetrics().density;
        }
        return f63969e;
    }

    public static int i(Context context, int i12, String str) {
        int iO;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-849515045")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-849515045", new Object[]{context, str, Integer.valueOf(i12)})).intValue();
        }
        if (TextUtils.isEmpty(str)) {
            if (AHEngine.y()) {
                b5.a.b("AEHybridX", "size属性为空字符串");
            }
            return i12;
        }
        ConcurrentHashMap concurrentHashMap = f63970f;
        if (concurrentHashMap.containsKey(str)) {
            return ((Integer) concurrentHashMap.get(str)).intValue();
        }
        try {
            if (str.contains("np")) {
                iO = c(context, Float.parseFloat(str.replace("np", "")));
            } else if (str.contains("ap")) {
                iO = b(Float.parseFloat(str.replace("ap", "")), context);
            } else {
                iO = str.contains("rpx") ? o(Float.parseFloat(str.replace("rpx", "")), context) : b(Float.parseFloat(str), context);
            }
            i12 = iO;
            concurrentHashMap.put(str, Integer.valueOf(i12));
            return i12;
        } catch (NumberFormatException unused) {
            if (AHEngine.y()) {
                b5.a.r("AEHybridX", str, "写法错误，解析出错");
            }
            return i12;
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
    public static int l(Context context, boolean z12) {
        int i12;
        ?? A;
        ?? r6;
        int iIntValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1868849616")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1868849616", new Object[]{context, Boolean.valueOf(z12)})).intValue();
        }
        if (j.m() != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-612533017")) {
                iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("-612533017", new Object[]{context})).intValue();
            } else if (f63965a >= 0 || j.m() == null) {
                r6 = f63965a;
            } else {
                A = j.m().a(context);
                f63965a = A;
            }
            if (1 == r6) {
                r6 = A;
                r6 = iIntValue;
                return j.m().b(context, z12);
            }
        }
        r6 = A;
        r6 = iIntValue;
        if (f63968d < 0 || z12) {
            if (context != null && context.getResources() != null) {
                Configuration configuration = context.getResources().getConfiguration();
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                if (displayMetrics != null) {
                    if (!f63971g || (i12 = f63972h) == 3) {
                        if ((configuration == null || configuration.orientation != 1) && configuration != null && configuration.orientation == 2) {
                            f63968d = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
                        } else {
                            f63968d = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
                        }
                    } else if (i12 == 1) {
                        f63968d = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
                    } else if (i12 == 2) {
                        f63968d = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
                    }
                }
            }
            return 0;
        }
        return f63968d;
    }

    public static int m(float f12, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "779219431") ? ((Integer) iSurgeon.surgeon$dispatch("779219431", new Object[]{context, Float.valueOf(f12)})).intValue() : Math.round((f12 * 375.0f) / k(context));
    }

    public static float n(float f12, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1496316298") ? ((Float) iSurgeon.surgeon$dispatch("-1496316298", new Object[]{context, Float.valueOf(f12)})).floatValue() : f12 / context.getResources().getDisplayMetrics().scaledDensity;
    }

    public static int o(float f12, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "664827552") ? ((Integer) iSurgeon.surgeon$dispatch("664827552", new Object[]{context, Float.valueOf(f12)})).intValue() : Math.round(k(context) * (f12 / 750.0f));
    }
}
