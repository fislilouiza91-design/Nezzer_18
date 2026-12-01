package com.aliexpress.android.aesearch.recommend.module.jarvis;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean a;

    public static void a(View view, ViewGroup viewGroup, float f, d dVar, JarvisOverlayRenderer$closeWithFlipOrRemove$1 jarvisOverlayRenderer$closeWithFlipOrRemove$1) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1540447223")) {
            iSurgeon.surgeon$dispatch("1540447223", new Object[]{view, viewGroup, Float.valueOf(f), dVar, jarvisOverlayRenderer$closeWithFlipOrRemove$1});
            return;
        }
        i.f(dVar, "this$0");
        view.setVisibility(8);
        viewGroup.setRotationY(-f);
        viewGroup.animate().rotationY(CommonSearchBar.STYLE_ALPHA_TRANSPARENT).setDuration(300L).setInterpolator(new LinearInterpolator()).withEndAction(new c(dVar, jarvisOverlayRenderer$closeWithFlipOrRemove$1, i)).start();
    }

    public static void b(d dVar, kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2061568770")) {
            iSurgeon.surgeon$dispatch("-2061568770", new Object[]{dVar, aVar});
        } else {
            dVar.a = false;
            aVar.invoke();
        }
    }

    public static void c(View view, View view2, float f, d dVar, kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-743444478")) {
            iSurgeon.surgeon$dispatch("-743444478", new Object[]{view, view2, Float.valueOf(f), dVar, aVar});
            return;
        }
        i.f(view2, "$cardView");
        view.setVisibility(0);
        view2.setRotationY(-f);
        view2.animate().rotationY(CommonSearchBar.STYLE_ALPHA_TRANSPARENT).setDuration(300L).setInterpolator(new LinearInterpolator()).withEndAction(new androidx.fragment.app.i(dVar, aVar, 1)).start();
    }

    public static void d(d dVar, JarvisOverlayRenderer$closeWithFlipOrRemove$1 jarvisOverlayRenderer$closeWithFlipOrRemove$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-872571023")) {
            iSurgeon.surgeon$dispatch("-872571023", new Object[]{dVar, jarvisOverlayRenderer$closeWithFlipOrRemove$1});
            return;
        }
        i.f(dVar, "this$0");
        dVar.a = false;
        jarvisOverlayRenderer$closeWithFlipOrRemove$1.invoke();
    }

    public static void f(final d dVar, final View view, final View view2, boolean z) {
        final JarvisFlipAnimator$showWithFlip$1 jarvisFlipAnimator$showWithFlip$1 = new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.recommend.module.jarvis.JarvisFlipAnimator$showWithFlip$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m419invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1351187057")) {
                    iSurgeon.surgeon$dispatch("1351187057", new Object[]{this});
                }
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m419invoke();
                return l.a;
            }
        };
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1965371149")) {
            iSurgeon.surgeon$dispatch("1965371149", new Object[]{dVar, view, view2, Boolean.valueOf(z), jarvisFlipAnimator$showWithFlip$1});
            return;
        }
        i.f(view, "cardView");
        i.f(jarvisFlipAnimator$showWithFlip$1, "onComplete");
        if (dVar.a) {
            return;
        }
        dVar.a = true;
        view.setCameraDistance(com.alibaba.felin.core.popup.a.c(view).density * 8000.0f);
        final float f = z ? -90.0f : 90.0f;
        view2.setVisibility(8);
        view.animate().rotationY(f).setDuration(300L).setInterpolator(new LinearInterpolator()).withEndAction(new Runnable() { // from class: com.aliexpress.android.aesearch.recommend.module.jarvis.a
            @Override // java.lang.Runnable
            public final void run() {
                d.c(view2, view, f, dVar, jarvisFlipAnimator$showWithFlip$1);
            }
        }).start();
    }

    public final void e(@NotNull final ViewGroup viewGroup, @NotNull final View view, boolean z, @NotNull final JarvisOverlayRenderer$closeWithFlipOrRemove$1 jarvisOverlayRenderer$closeWithFlipOrRemove$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2043304890")) {
            iSurgeon.surgeon$dispatch("2043304890", new Object[]{this, viewGroup, view, Boolean.valueOf(z), jarvisOverlayRenderer$closeWithFlipOrRemove$1});
        } else {
            if (this.a) {
                return;
            }
            this.a = true;
            viewGroup.setCameraDistance(viewGroup.getContext().getResources().getDisplayMetrics().density * 8000.0f);
            final float f = z ? -90.0f : 90.0f;
            viewGroup.animate().rotationY(f).setDuration(300L).setInterpolator(new LinearInterpolator()).withEndAction(new Runnable() { // from class: com.aliexpress.android.aesearch.recommend.module.jarvis.b
                @Override // java.lang.Runnable
                public final void run() {
                    d.a(view, viewGroup, f, this, jarvisOverlayRenderer$closeWithFlipOrRemove$1);
                }
            }).start();
        }
    }
}
