package com.lazada.msg.ui.view.guide;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.core.view.ViewCompat;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nStep.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Step.kt\ncom/lazada/msg/ui/view/guide/Step\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,234:1\n260#2:235\n*S KotlinDebug\n*F\n+ 1 Step.kt\ncom/lazada/msg/ui/view/guide/Step\n*L\n173#1:235\n*E\n"})
public final class c implements ViewTreeObserver.OnScrollChangedListener, View.OnAttachStateChangeListener, View.OnLayoutChangeListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmField
    @NotNull
    public final View a;

    @NotNull
    public final WeakReference<a> g;

    @NotNull
    public final ArrayList<WeakReference<View>> b = new ArrayList<>();

    @JvmField
    @NotNull
    public final Path c = new Path();

    @NotNull
    public final int[] d = new int[2];

    @NotNull
    public final int[] e = new int[2];
    public boolean f = true;

    @JvmField
    @NotNull
    public final Rect h = new Rect();

    public interface a {
        void postReLayoutStep(@NotNull c cVar);

        void reLayoutStep(@NotNull c cVar);
    }

    public c(@NotNull View view, @NotNull GuideLayout guideLayout) {
        this.a = view;
        this.g = new WeakReference<>(guideLayout);
    }

    public final void a(@NotNull View view) {
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-774298195")) {
            iSurgeon.surgeon$dispatch("-774298195", new Object[]{this, view});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-472758806");
        WeakReference<a> weakReference = this.g;
        ArrayList<WeakReference<View>> arrayList = this.b;
        if (!zSupport) {
            Iterator<WeakReference<View>> it = arrayList.iterator();
            i.e(it, "mBindViews.iterator()");
            boolean z = false;
            while (true) {
                if (!it.hasNext()) {
                    if (!z) {
                        break;
                    }
                    this.f = true;
                    a aVar = weakReference.get();
                    if (aVar == null) {
                        break;
                    }
                    aVar.reLayoutStep(this);
                    break;
                }
                View view2 = it.next().get();
                if (view2 == null) {
                    it.remove();
                    z = true;
                } else if (view2.equals(view)) {
                    zBooleanValue = true;
                    break;
                }
            }
        } else {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-472758806", new Object[]{this, view})).booleanValue();
        }
        if (zBooleanValue) {
            return;
        }
        view.addOnAttachStateChangeListener(this);
        if (view.isAttachedToWindow()) {
            view.getViewTreeObserver().addOnScrollChangedListener(this);
        }
        view.addOnLayoutChangeListener(this);
        arrayList.add(new WeakReference<>(view));
        this.f = true;
        a aVar2 = weakReference.get();
        if (aVar2 != null) {
            aVar2.postReLayoutStep(this);
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-824598749")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-824598749", new Object[]{this, Boolean.TRUE})).getClass();
        } else {
            this.f = true;
            c();
        }
    }

    public final boolean c() {
        View rootView;
        int i = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-667615738")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-667615738", new Object[]{this})).booleanValue();
        }
        if (!this.f) {
            return false;
        }
        Iterator<WeakReference<View>> it = this.b.iterator();
        i.e(it, "mBindViews.iterator()");
        Path path = this.c;
        path.reset();
        Rect rect = this.h;
        rect.setEmpty();
        while (it.hasNext()) {
            View view = it.next().get();
            if (view == null) {
                it.remove();
            } else if (view.getVisibility() == 0 && view.isAttachedToWindow()) {
                ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
                i.d(layoutParams, "null cannot be cast to non-null type com.lazada.msg.ui.view.guide.GuideLayout.LayoutParams");
                GuideLayout.LayoutParams layoutParams2 = (GuideLayout.LayoutParams) layoutParams;
                WeakHashMap weakHashMap = ViewCompat.a;
                boolean z = ViewCompat.e.d(view) == 1;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "916364964")) {
                    Object[] objArr = new Object[i];
                    objArr[0] = this;
                    objArr[1] = view;
                    rootView = (View) iSurgeon2.surgeon$dispatch("916364964", objArr);
                } else {
                    rootView = view.getRootView();
                    ViewGroup.LayoutParams layoutParams3 = rootView.getLayoutParams();
                    if (!(layoutParams3 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams3).type != i) {
                        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                            if (context instanceof Activity) {
                                rootView = ((Activity) context).getWindow().getDecorView();
                                i.e(rootView, "context.window.decorView");
                                break;
                            }
                        }
                    }
                }
                int[] iArr = this.e;
                rootView.getLocationOnScreen(iArr);
                int[] iArr2 = this.d;
                view.getLocationOnScreen(iArr2);
                int i2 = iArr2[0] - iArr[0];
                iArr2[0] = i2;
                int i3 = iArr2[1] - iArr[1];
                iArr2[1] = i3;
                int i4 = layoutParams2.d;
                int i5 = layoutParams2.f;
                int i6 = i2 - (z ? i5 : i4);
                int i7 = i3 - layoutParams2.e;
                int width = view.getWidth() + i2;
                if (!z) {
                    i4 = i5;
                }
                int i8 = width + i4;
                int height = view.getHeight() + iArr2[1] + layoutParams2.g;
                rect.union(i6, i7, i8, height);
                int i9 = layoutParams2.h;
                if (i9 > 0) {
                    float f = height;
                    float f2 = i9;
                    path.addRoundRect(i6, i7, i8, f, f2, f2, Path.Direction.CW);
                } else {
                    path.addRect(i6, i7, i8, height, Path.Direction.CW);
                }
                i = 2;
            }
        }
        this.f = false;
        return true;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1021410670")) {
            iSurgeon.surgeon$dispatch("1021410670", new Object[]{this});
            return;
        }
        Iterator<WeakReference<View>> it = this.b.iterator();
        i.e(it, "mBindViews.iterator()");
        while (it.hasNext()) {
            View view = it.next().get();
            if (view == null) {
                it.remove();
            } else {
                view.removeOnAttachStateChangeListener(this);
                view.removeOnLayoutChangeListener(this);
                view.getViewTreeObserver().removeOnScrollChangedListener(this);
                it.remove();
            }
        }
        this.f = true;
        this.g.clear();
    }

    public final void e(@NotNull View view) {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-641610154")) {
            iSurgeon.surgeon$dispatch("-641610154", new Object[]{this, view});
            return;
        }
        Iterator<WeakReference<View>> it = this.b.iterator();
        i.e(it, "mBindViews.iterator()");
        while (it.hasNext()) {
            View view2 = it.next().get();
            if (view2 == null) {
                it.remove();
                z = true;
            } else if (view2.equals(view)) {
                view2.removeOnAttachStateChangeListener(this);
                view2.removeOnLayoutChangeListener(this);
                view2.getViewTreeObserver().removeOnScrollChangedListener(this);
                it.remove();
                z = true;
                break;
            }
        }
        if (z) {
            this.f = true;
            a aVar = this.g.get();
            if (aVar != null) {
                aVar.reLayoutStep(this);
            }
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(@Nullable View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1619111831")) {
            iSurgeon.surgeon$dispatch("-1619111831", new Object[]{this, view, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8)});
            return;
        }
        this.f = true;
        a aVar = this.g.get();
        if (aVar != null) {
            aVar.postReLayoutStep(this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1001078816")) {
            iSurgeon.surgeon$dispatch("1001078816", new Object[]{this});
            return;
        }
        this.f = true;
        a aVar = this.g.get();
        if (aVar != null) {
            aVar.reLayoutStep(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1385206723")) {
            iSurgeon.surgeon$dispatch("1385206723", new Object[]{this, view});
            return;
        }
        i.f(view, "v");
        view.getViewTreeObserver().addOnScrollChangedListener(this);
        this.f = true;
        a aVar = this.g.get();
        if (aVar != null) {
            aVar.postReLayoutStep(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-132697216")) {
            iSurgeon.surgeon$dispatch("-132697216", new Object[]{this, view});
            return;
        }
        i.f(view, "v");
        view.getViewTreeObserver().removeOnScrollChangedListener(this);
        this.f = true;
        a aVar = this.g.get();
        if (aVar != null) {
            aVar.reLayoutStep(this);
        }
    }
}
