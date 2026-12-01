package com.ahe.android.hybridengine.animation;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f4963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f4964b = new e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f4965c = new f();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List<String> f4966d = Arrays.asList("width", "height", "margin-left", "margin-right", "margin-top", "margin-bottom", "padding-left", "padding-right", "padding-top", "padding-bottom");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Handler f4967e = new Handler(Looper.getMainLooper());

    public static final class a implements s0 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.animation.s0
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-710278207")) {
                iSurgeon.surgeon$dispatch("-710278207", new Object[]{this, view, str, obj, jSONObject});
            } else if (obj instanceof Integer) {
                g.a(new com.ahe.android.hybridengine.animation.f(view, ((Integer) obj).intValue()));
            }
        }
    }

    public static final class b implements s0 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.animation.s0
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "602003406")) {
                iSurgeon.surgeon$dispatch("602003406", new Object[]{this, view, str, obj, jSONObject});
            } else if (obj instanceof Integer) {
                g.a(new com.ahe.android.hybridengine.animation.h(view, ((Integer) obj).intValue()));
            }
        }
    }

    public static final class c implements s0 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.animation.s0
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1456152065")) {
                iSurgeon.surgeon$dispatch("-1456152065", new Object[]{this, view, str, obj, jSONObject});
            } else if (obj instanceof Double) {
                g.a(new com.ahe.android.hybridengine.animation.i(view, ((Double) obj).doubleValue()));
            }
        }
    }

    public static final class d implements s0 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.animation.s0
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1841518848")) {
                iSurgeon.surgeon$dispatch("-1841518848", new Object[]{this, view, str, obj, jSONObject});
            } else if (obj instanceof Double) {
                g.a(new com.ahe.android.hybridengine.animation.j(view, ((Double) obj).doubleValue()));
            }
        }
    }

    public static final class e implements s0 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f4968a;

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:13:0x0042  */
        @Override // com.ahe.android.hybridengine.animation.s0
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull JSONObject jSONObject) {
            byte b10 = 4;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "492527549")) {
                iSurgeon.surgeon$dispatch("492527549", new Object[]{this, view, str, obj, jSONObject});
                return;
            }
            if (!(obj instanceof Double) || TextUtils.isEmpty(this.f4968a)) {
                return;
            }
            int iDoubleValue = (int) ((Double) obj).doubleValue();
            String str2 = this.f4968a;
            str2.getClass();
            switch (str2.hashCode()) {
                case -1502084711:
                    if (!str2.equals("padding-top")) {
                        b10 = -1;
                    } else {
                        b10 = 0;
                    }
                    break;
                case -1221029593:
                    if (!str2.equals("height")) {
                        b10 = -1;
                    } else {
                        b10 = 1;
                    }
                    break;
                case -887955139:
                    if (!str2.equals("margin-right")) {
                        b10 = -1;
                    } else {
                        b10 = 2;
                    }
                    break;
                case -396426912:
                    if (!str2.equals("padding-right")) {
                        b10 = -1;
                    } else {
                        b10 = 3;
                    }
                    break;
                case 113126854:
                    if (!str2.equals("width")) {
                        b10 = -1;
                    }
                    break;
                case 143541095:
                    if (!str2.equals("padding-bottom")) {
                        b10 = -1;
                    } else {
                        b10 = 5;
                    }
                    break;
                case 679766083:
                    if (!str2.equals("padding-left")) {
                        b10 = -1;
                    } else {
                        b10 = 6;
                    }
                    break;
                case 941004998:
                    if (!str2.equals("margin-left")) {
                        b10 = -1;
                    } else {
                        b10 = 7;
                    }
                    break;
                case 1970025654:
                    if (!str2.equals("margin-top")) {
                        b10 = -1;
                    } else {
                        b10 = 8;
                    }
                    break;
                case 2086035242:
                    if (!str2.equals("margin-bottom")) {
                        b10 = -1;
                    } else {
                        b10 = 9;
                    }
                    break;
                default:
                    b10 = -1;
                    break;
            }
            switch (b10) {
                case 0:
                    g.a(new t(view, iDoubleValue));
                    break;
                case 1:
                    g.a(new com.ahe.android.hybridengine.animation.m(view, iDoubleValue));
                    break;
                case 2:
                    g.a(new com.ahe.android.hybridengine.animation.o(view, iDoubleValue));
                    break;
                case 3:
                    g.a(new s(view, iDoubleValue));
                    break;
                case 4:
                    g.a(new com.ahe.android.hybridengine.animation.l(view, iDoubleValue));
                    break;
                case 5:
                    g.a(new com.ahe.android.hybridengine.animation.k(view, iDoubleValue));
                    break;
                case 6:
                    g.a(new r(view, iDoubleValue));
                    break;
                case 7:
                    g.a(new com.ahe.android.hybridengine.animation.n(view, iDoubleValue));
                    break;
                case 8:
                    g.a(new com.ahe.android.hybridengine.animation.p(view, iDoubleValue));
                    break;
                case 9:
                    g.a(new com.ahe.android.hybridengine.animation.q(view, iDoubleValue));
                    break;
            }
            this.f4968a = null;
        }

        public final void b(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2025017625")) {
                iSurgeon.surgeon$dispatch("2025017625", new Object[]{this, str});
            } else {
                this.f4968a = str;
            }
        }
    }

    public static final class f implements s0 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.animation.s0
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "133604954")) {
                iSurgeon.surgeon$dispatch("133604954", new Object[]{this, view, str, obj, jSONObject});
            }
        }
    }

    /* JADX INFO: renamed from: com.ahe.android.hybridengine.animation.g$g, reason: collision with other inner class name */
    public static final class C0052g implements s0 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.animation.s0
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1648823670")) {
                iSurgeon.surgeon$dispatch("1648823670", new Object[]{this, view, str, obj, jSONObject});
            } else if (obj instanceof Double) {
                g.a(new u(view, (float) ((Double) obj).doubleValue()));
            }
        }
    }

    public static final class h implements s0 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.animation.s0
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-641599762")) {
                iSurgeon.surgeon$dispatch("-641599762", new Object[]{this, view, str, obj, jSONObject});
            } else if (obj instanceof Double) {
                g.a(new v(jSONObject, view, obj));
            }
        }
    }

    public static final class i implements s0 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.animation.s0
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1266351560")) {
                iSurgeon.surgeon$dispatch("1266351560", new Object[]{this, view, str, obj, jSONObject});
            } else if (obj instanceof Double) {
                g.a(new w(jSONObject, view, obj));
            }
        }
    }

    public static final class j implements s0 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.animation.s0
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "880984777")) {
                iSurgeon.surgeon$dispatch("880984777", new Object[]{this, view, str, obj, jSONObject});
            } else if (obj instanceof Double) {
                g.a(new x(jSONObject, view, obj));
            }
        }
    }

    public static final class k implements s0 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.animation.s0
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2017626955")) {
                iSurgeon.surgeon$dispatch("-2017626955", new Object[]{this, view, str, obj, jSONObject});
            } else {
                g.a(new y(jSONObject, view, obj));
            }
        }
    }

    public static final class l implements s0 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.animation.s0
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1559181537")) {
                iSurgeon.surgeon$dispatch("1559181537", new Object[]{this, view, str, obj, jSONObject});
            } else if (obj instanceof Double) {
                g.a(new z(jSONObject, view, obj));
            }
        }
    }

    public static final class m implements s0 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.animation.s0
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1173814754")) {
                iSurgeon.surgeon$dispatch("1173814754", new Object[]{this, view, str, obj, jSONObject});
            } else if (obj instanceof Double) {
                g.a(new a0(jSONObject, view, obj));
            }
        }
    }

    public static final class n implements s0 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.animation.s0
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2003600711")) {
                iSurgeon.surgeon$dispatch("-2003600711", new Object[]{this, view, str, obj, jSONObject});
                return;
            }
            if (obj instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) obj;
                if (arrayList.size() >= 2 && (arrayList.get(0) instanceof Double) && (arrayList.get(1) instanceof Double)) {
                    g.a(new b0(view, ((Double) arrayList.get(0)).doubleValue(), ((Double) arrayList.get(1)).doubleValue()));
                }
            }
        }
    }

    public static final class o implements s0 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.animation.s0
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1993995101")) {
                iSurgeon.surgeon$dispatch("1993995101", new Object[]{this, view, str, obj, jSONObject});
            } else if (obj instanceof Double) {
                g.a(new c0(view, ((Double) obj).doubleValue()));
            }
        }
    }

    public static final class p implements s0 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.animation.s0
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1608628318")) {
                iSurgeon.surgeon$dispatch("1608628318", new Object[]{this, view, str, obj, jSONObject});
            } else if (obj instanceof Double) {
                g.a(new d0(view, ((Double) obj).doubleValue()));
            }
        }
    }

    public static class q implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<Runnable> f4969a;

        public q(@NonNull Runnable runnable) {
            this.f4969a = new WeakReference<>(runnable);
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-466743292")) {
                iSurgeon.surgeon$dispatch("-466743292", new Object[]{this});
                return;
            }
            Runnable runnable = this.f4969a.get();
            if (runnable != null) {
                try {
                    runnable.run();
                } catch (Throwable unused) {
                }
            }
        }
    }

    static {
        HashMap map = new HashMap();
        f4963a = map;
        map.put("opacity", new C0052g());
        map.put("transform.translate", new n());
        map.put("transform.translateX", new o());
        map.put("transform.translateY", new p());
        map.put("transform.scale", new k());
        map.put("transform.scaleX", new l());
        map.put("transform.scaleY", new m());
        map.put("transform.rotate", new h());
        map.put("transform.rotateZ", new h());
        map.put("transform.rotateX", new i());
        map.put("transform.rotateY", new j());
        map.put("backgroundColor", new a());
        map.put(Constants.DefType.DEF_TYPE_COLOR, new b());
        map.put("scroll.contentOffsetX", new c());
        map.put("scroll.contentOffsetY", new d());
    }

    public static void a(Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-256111604")) {
            iSurgeon.surgeon$dispatch("-256111604", new Object[]{runnable});
        } else if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            f4967e.post(new q(runnable));
        }
    }

    public static int b(JSONObject jSONObject) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-390456924")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-390456924", new Object[]{jSONObject, "perspective"})).intValue();
        }
        if (jSONObject != null && !TextUtils.isEmpty("perspective") && (obj = jSONObject.get("perspective")) != null) {
            try {
                if (obj instanceof String) {
                    return Integer.parseInt((String) obj);
                }
                if (obj instanceof Integer) {
                    return ((Integer) obj).intValue();
                }
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    @NonNull
    public static s0 c(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1127982266")) {
            return (s0) iSurgeon.surgeon$dispatch("1127982266", new Object[]{str});
        }
        s0 s0Var = (s0) f4963a.get(str);
        if (s0Var != null) {
            return s0Var;
        }
        if (!f4966d.contains(str)) {
            return f4965c;
        }
        e eVar = f4964b;
        eVar.b(str);
        return eVar;
    }

    @Nullable
    public static String d(@NonNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-741364485")) {
            return (String) iSurgeon.surgeon$dispatch("-741364485", new Object[]{jSONObject, "transformOrigin"});
        }
        Object obj = jSONObject.get("transformOrigin");
        if (obj == null) {
            return null;
        }
        return obj instanceof String ? (String) obj : obj.toString();
    }

    public static int e(int i10, @NonNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1436531318") ? ((Integer) iSurgeon.surgeon$dispatch("1436531318", new Object[]{context, Integer.valueOf(i10)})).intValue() : (int) (context.getApplicationContext().getResources().getDisplayMetrics().density * i10 * 5.0f);
    }

    @Nullable
    public static Pair f(@NonNull View view, @Nullable String str) {
        Pair pairE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-447487587")) {
            return (Pair) iSurgeon.surgeon$dispatch("-447487587", new Object[]{str, view});
        }
        if (TextUtils.isEmpty(str) || (pairE = x0.f5031a.e(view.getWidth(), view.getHeight(), str)) == null) {
            return null;
        }
        return pairE;
    }
}
