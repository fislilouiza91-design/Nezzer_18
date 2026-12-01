package com.aliexpress.adc.utils;

import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import androidx.core.view.g2;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.WeakHashMap;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    public static WindowInsetsCompat a(boolean z, int i, int i2, View view, WindowInsetsCompat windowInsetsCompat) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1619471503")) {
            return (WindowInsetsCompat) iSurgeon.surgeon$dispatch("1619471503", new Object[]{Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2), view, windowInsetsCompat});
        }
        kotlin.jvm.internal.i.f(view, "v");
        WindowInsetsCompat.k kVar = windowInsetsCompat.a;
        view.setPadding(view.getPaddingLeft(), z ? i + kVar.f(1).b : view.getPaddingTop(), view.getPaddingRight(), i2 + kVar.f(2).d);
        return windowInsetsCompat;
    }

    public final void b(@Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1288321102")) {
            iSurgeon.surgeon$dispatch("1288321102", new Object[]{this, view});
        } else {
            d(view, false);
        }
    }

    public final void c(@Nullable Window window) {
        g2.d bVar;
        g2.d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-656587544")) {
            iSurgeon.surgeon$dispatch("-656587544", new Object[]{this, window});
            return;
        }
        if (window == null || Build.VERSION.SDK_INT < 35) {
            return;
        }
        try {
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
            dVar.b(!dh0.f.d());
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void d(@Nullable View view, final boolean z) {
        final int iIntValue;
        final int iIntValue2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "654594486")) {
            iSurgeon.surgeon$dispatch("654594486", new Object[]{this, view, Boolean.valueOf(z)});
            return;
        }
        if (view == null || Build.VERSION.SDK_INT < 35) {
            return;
        }
        try {
            Object tag = view.getTag(-1047791860);
            Integer num = tag instanceof Integer ? (Integer) tag : null;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                int paddingTop = view.getPaddingTop();
                view.setTag(-1047791860, Integer.valueOf(paddingTop));
                iIntValue = paddingTop;
            }
            Object tag2 = view.getTag(539915540);
            Integer num2 = tag2 instanceof Integer ? (Integer) tag2 : null;
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            } else {
                int paddingBottom = view.getPaddingBottom();
                view.setTag(539915540, Integer.valueOf(paddingBottom));
                iIntValue2 = paddingBottom;
            }
            g0 g0Var = new g0() { // from class: com.aliexpress.adc.utils.b
                public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                    return c.a(z, iIntValue, iIntValue2, view2, windowInsetsCompat);
                }
            };
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.i.u(view, g0Var);
            ViewCompat.h.c(view);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void e(@Nullable Window window) {
        int i;
        g2.d bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1498400067")) {
            iSurgeon.surgeon$dispatch("1498400067", new Object[]{this, window});
            return;
        }
        if (window == null || (i = Build.VERSION.SDK_INT) < 35) {
            return;
        }
        try {
            View decorView = window.getDecorView();
            if (i >= 30) {
                bVar = new g2.d(window);
            } else if (i >= 26) {
                bVar = new g2.c(window, decorView);
            } else {
                bVar = i >= 23 ? new g2.b(window, decorView) : new g2.a(window, decorView);
            }
            bVar.a(true);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
