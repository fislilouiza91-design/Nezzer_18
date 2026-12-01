package com.aliexpress.sky.user.util;

import aa0.u0;
import android.R;
import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import androidx.core.view.g2;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.SkyBaseTrackActivity;
import java.util.WeakHashMap;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class x {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final x a = new x();

    @NotNull
    public static final WeakHashMap<View, int[]> b = new WeakHashMap<>();

    public static void a(View view) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-884699502")) {
            iSurgeon.surgeon$dispatch("-884699502", new Object[]{view});
            return;
        }
        try {
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.h.c(view);
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            dm.j.a("SkyEdgeToEdgeHelper_requestApplyInsets_error", th2);
        }
    }

    public static WindowInsetsCompat b(boolean z, boolean z2, View view, WindowInsetsCompat windowInsetsCompat) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-396872333")) {
            return (WindowInsetsCompat) iSurgeon.surgeon$dispatch("-396872333", new Object[]{Boolean.valueOf(z), Boolean.valueOf(z2), view, windowInsetsCompat});
        }
        kotlin.jvm.internal.i.f(view, "v");
        try {
            int[] iArr = b.get(view);
            WindowInsetsCompat.k kVar = windowInsetsCompat.a;
            int i = z ? kVar.f(1).b : 0;
            int i2 = z2 ? kVar.f(2).d : 0;
            if (iArr != null) {
                view.setPadding(iArr[0], iArr[1] + i, iArr[2], iArr[3] + i2);
            } else {
                view.setPadding(view.getPaddingLeft(), i, view.getPaddingRight(), i2);
            }
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            dm.j.a("SkyEdgeToEdgeHelper_insetsListener_error", th2);
        }
        return windowInsetsCompat;
    }

    @JvmStatic
    public static final void c(@NotNull View view) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1086208572")) {
            iSurgeon.surgeon$dispatch("1086208572", new Object[]{view});
            return;
        }
        try {
            a.g(view, false, true);
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            dm.j.a("SkyEdgeToEdgeHelper_applyBottomInsets_view_error", th2);
        }
    }

    @JvmStatic
    public static final void d(@NotNull AppCompatActivity appCompatActivity) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1792863542")) {
            iSurgeon.surgeon$dispatch("1792863542", new Object[]{appCompatActivity, -1});
            return;
        }
        try {
            View viewFindViewById = appCompatActivity.findViewById(R.id.content);
            if (viewFindViewById == null) {
                return;
            }
            viewFindViewById.setBackgroundColor(-1);
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            dm.j.a("SkyEdgeToEdgeHelper_applyContentBackgroundColor_error", th2);
        }
    }

    @JvmStatic
    public static final void e(@NotNull AppCompatActivity appCompatActivity) {
        Object obj;
        g2.d bVar;
        g2.d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1251438019")) {
            iSurgeon.surgeon$dispatch("1251438019", new Object[]{appCompatActivity});
            return;
        }
        try {
            Window window = appCompatActivity.getWindow();
            if (window == null) {
                return;
            }
            com.aliexpress.service.utils.h.b(window);
            View decorView = window.getDecorView();
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                dVar = new g2.d(window);
            } else {
                if (i >= 26) {
                    bVar = new g2.c(window, decorView);
                } else {
                    bVar = i >= 23 ? new g2.b(window, decorView) : new g2.a(window, decorView);
                }
                dVar = bVar;
            }
            dVar.b(true);
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            dm.j.a("SkyEdgeToEdgeHelper_applyEdgeToEdge_error", th2);
        }
    }

    @JvmStatic
    public static final void f(@NotNull AppCompatActivity appCompatActivity) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "186717349")) {
            iSurgeon.surgeon$dispatch("186717349", new Object[]{appCompatActivity});
            return;
        }
        e(appCompatActivity);
        x xVar = a;
        try {
            View viewFindViewById = appCompatActivity.findViewById(R.id.content);
            if (viewFindViewById == null) {
                return;
            }
            xVar.g(viewFindViewById, true, true);
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            dm.j.a("SkyEdgeToEdgeHelper_applyFullEdgeToEdge_error", th2);
        }
    }

    @JvmStatic
    public static final void h(@NotNull SkyBaseTrackActivity skyBaseTrackActivity) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "424604538")) {
            iSurgeon.surgeon$dispatch("424604538", new Object[]{skyBaseTrackActivity});
            return;
        }
        x xVar = a;
        try {
            View viewFindViewById = skyBaseTrackActivity.findViewById(R.id.content);
            if (viewFindViewById == null) {
                return;
            }
            xVar.g(viewFindViewById, true, false);
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            dm.j.a("SkyEdgeToEdgeHelper_applyTopInsets_error", th2);
        }
    }

    @JvmStatic
    public static final void i(@NotNull FragmentActivity fragmentActivity, boolean z) {
        Object obj;
        g2.d bVar;
        g2.d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-796786582")) {
            iSurgeon.surgeon$dispatch("-796786582", new Object[]{fragmentActivity, Boolean.valueOf(z)});
            return;
        }
        kotlin.jvm.internal.i.f(fragmentActivity, "activity");
        try {
            Window window = fragmentActivity.getWindow();
            if (window == null) {
                return;
            }
            View decorView = window.getDecorView();
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                dVar = new g2.d(window);
            } else {
                if (i >= 26) {
                    bVar = new g2.c(window, decorView);
                } else {
                    bVar = i >= 23 ? new g2.b(window, decorView) : new g2.a(window, decorView);
                }
                dVar = bVar;
            }
            dVar.b(z);
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            dm.j.a("SkyEdgeToEdgeHelper_setLightStatusBar_error", th2);
        }
    }

    public final void g(View view, final boolean z, final boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "503967761")) {
            iSurgeon.surgeon$dispatch("503967761", new Object[]{this, view, Boolean.valueOf(z), Boolean.valueOf(z2)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-780957328")) {
            iSurgeon2.surgeon$dispatch("-780957328", new Object[]{this, view});
        } else {
            WeakHashMap<View, int[]> weakHashMap = b;
            if (!weakHashMap.containsKey(view)) {
                weakHashMap.put(view, new int[]{view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom()});
            }
        }
        g0 g0Var = new g0() { // from class: com.aliexpress.sky.user.util.w
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                return x.b(z, z2, view2, windowInsetsCompat);
            }
        };
        WeakHashMap weakHashMap2 = ViewCompat.a;
        ViewCompat.i.u(view, g0Var);
        view.post(new u0(view, 7));
    }
}
