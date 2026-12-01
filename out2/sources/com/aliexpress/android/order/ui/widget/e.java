package com.aliexpress.android.order.ui.widget;

import android.os.Build;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.WeakHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final e a = new e();

    public static WindowInsetsCompat a(int i, int i2, View view, WindowInsetsCompat windowInsetsCompat) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "905600541")) {
            return (WindowInsetsCompat) iSurgeon.surgeon$dispatch("905600541", new Object[]{Integer.valueOf(i), Integer.valueOf(i2), view, windowInsetsCompat});
        }
        kotlin.jvm.internal.i.f(view, "v");
        WindowInsetsCompat.k kVar = windowInsetsCompat.a;
        int i3 = kVar.f(7).b;
        int i4 = kVar.f(2).d;
        int i5 = kVar.f(8).d;
        if (i5 > i4) {
            i4 = i5;
        }
        view.setPadding(view.getPaddingLeft(), i + i3, view.getPaddingRight(), i2 + i4);
        return windowInsetsCompat;
    }

    public static WindowInsetsCompat b(int i, View view, WindowInsetsCompat windowInsetsCompat) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "57214358")) {
            return (WindowInsetsCompat) iSurgeon.surgeon$dispatch("57214358", new Object[]{Integer.valueOf(i), view, windowInsetsCompat});
        }
        kotlin.jvm.internal.i.f(view, "v");
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i + windowInsetsCompat.a.f(2).d);
        return windowInsetsCompat;
    }

    public static WindowInsetsCompat c(Toolbar toolbar, int i, View view, WindowInsetsCompat windowInsetsCompat) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1051031820")) {
            return (WindowInsetsCompat) iSurgeon.surgeon$dispatch("-1051031820", new Object[]{toolbar, Integer.valueOf(i), view, windowInsetsCompat});
        }
        kotlin.jvm.internal.i.f(view, "<anonymous parameter 0>");
        toolbar.setPadding(toolbar.getPaddingLeft(), i + windowInsetsCompat.a.f(7).b, toolbar.getPaddingRight(), toolbar.getPaddingBottom());
        return windowInsetsCompat;
    }

    public final void d(@Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "218954355")) {
            iSurgeon.surgeon$dispatch("218954355", new Object[]{this, view});
            return;
        }
        if (g() && view != null) {
            final int paddingBottom = view.getPaddingBottom();
            g0 g0Var = new g0() { // from class: com.aliexpress.android.order.ui.widget.d
                public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                    return e.b(paddingBottom, view2, windowInsetsCompat);
                }
            };
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.i.u(view, g0Var);
            ViewCompat.h.c(view);
        }
    }

    public final void e(@Nullable View view, final int i, @Nullable final Toolbar toolbar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "84205849")) {
            iSurgeon.surgeon$dispatch("84205849", new Object[]{this, view, Integer.valueOf(i), toolbar});
        } else {
            if (!g() || view == null) {
                return;
            }
            g0 g0Var = new g0() { // from class: com.aliexpress.android.order.ui.widget.c
                public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                    return e.c(toolbar, i, view2, windowInsetsCompat);
                }
            };
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.i.u(view, g0Var);
        }
    }

    public final void f(@Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "220077573")) {
            iSurgeon.surgeon$dispatch("220077573", new Object[]{this, view});
            return;
        }
        if (g()) {
            final int paddingTop = view.getPaddingTop();
            final int paddingBottom = view.getPaddingBottom();
            g0 g0Var = new g0() { // from class: com.aliexpress.android.order.ui.widget.b
                public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                    return e.a(paddingTop, paddingBottom, view2, windowInsetsCompat);
                }
            };
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.i.u(view, g0Var);
        }
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1100807004")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1100807004", new Object[]{this})).booleanValue();
        }
        return Build.VERSION.SDK_INT >= 35;
    }
}
