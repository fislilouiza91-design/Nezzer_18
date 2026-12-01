package com.alibaba.global.payment.ui.edge;

import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.d1;
import androidx.core.view.g0;
import androidx.core.view.h1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.module.payment.PayWebViewActivity;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.i;
import kv1.l;
import lk.c;
import lk.d;
import lk.e;
import lk.f;
import lk.h;
import lk.j;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@JvmName(name = "EdgeToEdge")
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f11230a = Color.argb(230, 255, 255, 255);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f11231b = Color.argb(128, 27, 27, 27);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Set<View> f11232c;

    static {
        Set<View> setNewSetFromMap = Collections.newSetFromMap(new WeakHashMap());
        i.e(setNewSetFromMap, "newSetFromMap(WeakHashMap())");
        f11232c = setNewSetFromMap;
    }

    public static WindowInsetsCompat a(j jVar, j jVar2, View view, WindowInsetsCompat windowInsetsCompat) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-599156858")) {
            return (WindowInsetsCompat) iSurgeon.surgeon$dispatch("-599156858", new Object[]{jVar, jVar2, view, windowInsetsCompat});
        }
        i.f(view, "<anonymous parameter 0>");
        o1.b bVarF = windowInsetsCompat.f1911a.f(7);
        i.e(bVarF, "insets.getInsets(WindowI…Compat.Type.systemBars())");
        jVar.e(2, bVarF).d();
        jVar2.e(8, bVarF).d();
        return windowInsetsCompat;
    }

    public static WindowInsetsCompat b(j jVar, View view, WindowInsetsCompat windowInsetsCompat) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1134104480")) {
            return (WindowInsetsCompat) iSurgeon.surgeon$dispatch("1134104480", new Object[]{jVar, view, windowInsetsCompat});
        }
        i.f(view, "<anonymous parameter 0>");
        o1.b bVarF = windowInsetsCompat.f1911a.f(7);
        i.e(bVarF, "insets.getInsets(WindowI…Compat.Type.systemBars())");
        jVar.e(8, bVarF).d();
        return windowInsetsCompat;
    }

    public static WindowInsetsCompat c(j jVar, View view, WindowInsetsCompat windowInsetsCompat) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1786506159")) {
            return (WindowInsetsCompat) iSurgeon.surgeon$dispatch("-1786506159", new Object[]{jVar, view, windowInsetsCompat});
        }
        i.f(view, "<anonymous parameter 0>");
        o1.b bVarF = windowInsetsCompat.f1911a.f(7);
        i.e(bVarF, "insets.getInsets(WindowI…Compat.Type.systemBars())");
        jVar.e(2, bVarF).d();
        return windowInsetsCompat;
    }

    public static final void d(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1133056421")) {
            iSurgeon.surgeon$dispatch("-1133056421", new Object[]{view});
            return;
        }
        i.f(view, "<this>");
        if (f11232c.add(view)) {
            final j jVar = new j(view);
            g0 g0Var = new g0() { // from class: lk.b
                @Override // androidx.core.view.g0
                public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                    return com.alibaba.global.payment.ui.edge.a.b(jVar, view2, windowInsetsCompat);
                }
            };
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            ViewCompat.i.u(view, g0Var);
        }
    }

    public static final void e(@NotNull View view, @NotNull View view2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1330151813")) {
            iSurgeon.surgeon$dispatch("1330151813", new Object[]{view, view2});
        } else if (f11232c.add(view)) {
            lk.a aVar = new lk.a(new j(view), new j(view2));
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            ViewCompat.i.u(view, aVar);
        }
    }

    public static final void f(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-220477973")) {
            iSurgeon.surgeon$dispatch("-220477973", new Object[]{view});
        } else if (f11232c.add(view)) {
            com.aliexpress.sky.user.ui.newloginandregister.view.a aVar = new com.aliexpress.sky.user.ui.newloginandregister.view.a(new j(view));
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            ViewCompat.i.u(view, aVar);
        }
    }

    @JvmOverloads
    public static final void g(@NotNull PayWebViewActivity payWebViewActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-535980637")) {
            iSurgeon.surgeon$dispatch("-535980637", new Object[]{payWebViewActivity});
        } else {
            h(payWebViewActivity);
        }
    }

    public static void h(AEBasicActivity aEBasicActivity) {
        b bVarA = b.a.a(0, 0);
        b bVarA2 = b.a.a(f11230a, f11231b);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1068537661")) {
            iSurgeon.surgeon$dispatch("-1068537661", new Object[]{aEBasicActivity, bVarA, bVarA2});
            return;
        }
        i.f(bVarA, "statusBarStyle");
        i.f(bVarA2, "navigationBarStyle");
        Window window = aEBasicActivity.getWindow();
        if (window == null) {
            return;
        }
        View decorView = window.getDecorView();
        i.e(decorView, "window.decorView");
        l<Resources, Boolean> lVarB = bVarA.b();
        Resources resources = decorView.getResources();
        i.e(resources, "view.resources");
        boolean zBooleanValue = ((Boolean) lVarB.invoke(resources)).booleanValue();
        l<Resources, Boolean> lVarB2 = bVarA2.b();
        Resources resources2 = decorView.getResources();
        i.e(resources2, "view.resources");
        boolean zBooleanValue2 = ((Boolean) lVarB2.invoke(resources2)).booleanValue();
        h1.a(window, false);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            lk.i.f14628a.a(window);
        } else if (i10 >= 28) {
            f.f14626a.a(window);
        }
        if (i10 >= 29) {
            h.f14627a.a(bVarA, bVarA2, window, decorView, zBooleanValue, zBooleanValue2);
            return;
        }
        if (i10 >= 26) {
            e.f14625a.a(bVarA, bVarA2, window, decorView, zBooleanValue, zBooleanValue2);
        } else if (i10 >= 23) {
            d.f14624a.a(bVarA, bVarA2, window, decorView, zBooleanValue);
        } else {
            c.f14623a.a(window);
        }
    }
}
