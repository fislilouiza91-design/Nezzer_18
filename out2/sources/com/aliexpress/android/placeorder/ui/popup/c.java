package com.aliexpress.android.placeorder.ui.popup;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g2;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.WeakHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final class a implements View.OnAttachStateChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1563396609")) {
                iSurgeon.surgeon$dispatch("-1563396609", new Object[]{this, view});
                return;
            }
            kotlin.jvm.internal.i.f(view, "v");
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.h.c(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "937916092")) {
                iSurgeon.surgeon$dispatch("937916092", new Object[]{this, view});
            } else {
                kotlin.jvm.internal.i.f(view, "v");
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static WindowInsetsCompat a(View view, View view2, WindowInsetsCompat windowInsetsCompat) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-635152802")) {
            return (WindowInsetsCompat) iSurgeon.surgeon$dispatch("-635152802", new Object[]{view, view2, windowInsetsCompat});
        }
        kotlin.jvm.internal.i.f(view, "$sheetContent");
        kotlin.jvm.internal.i.f(view2, "container");
        WindowInsetsCompat.k kVar = windowInsetsCompat.a;
        int i = kVar.f(8).d;
        int i2 = kVar.f(2).d;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1971520269")) {
            iSurgeon2.surgeon$dispatch("1971520269", new Object[]{view2, Integer.valueOf(i)});
        } else {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i) {
                marginLayoutParams.bottomMargin = i;
                view2.setLayoutParams(marginLayoutParams);
            }
        }
        if (i > 0) {
            i2 = 0;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1800861048")) {
            iSurgeon3.surgeon$dispatch("1800861048", new Object[]{view, Integer.valueOf(i2)});
            return windowInsetsCompat;
        }
        if (view.getPaddingBottom() == i2) {
            return windowInsetsCompat;
        }
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i2);
        return windowInsetsCompat;
    }

    public static final void b(@NotNull View view, @NotNull View view2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "705166840")) {
            iSurgeon.surgeon$dispatch("705166840", new Object[]{view, view2});
            return;
        }
        kotlin.jvm.internal.i.f(view, "sheetContainer");
        kotlin.jvm.internal.i.f(view2, "sheetContent");
        if (Build.VERSION.SDK_INT < 35) {
            return;
        }
        b bVar = new b(view2);
        WeakHashMap weakHashMap = ViewCompat.a;
        ViewCompat.i.u(view, bVar);
        view.addOnAttachStateChangeListener(new a());
        if (view.isAttachedToWindow()) {
            ViewCompat.h.c(view);
        }
    }

    public static final void c(@Nullable Window window) {
        g2.d bVar;
        g2.d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "669583560")) {
            iSurgeon.surgeon$dispatch("669583560", new Object[]{window});
            return;
        }
        if (Build.VERSION.SDK_INT >= 35 && window != null) {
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
            dVar.a(true);
        }
    }
}
