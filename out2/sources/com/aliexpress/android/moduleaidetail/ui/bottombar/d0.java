package com.aliexpress.android.moduleaidetail.ui.bottombar;

import android.view.ViewPropertyAnimator;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.legacy.detailbase.ui.view.EndPointProgressBar;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d0 implements EndPointProgressBar.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ EndPointProgressBar a;
    public final /* synthetic */ AppCompatTextView b;
    public final /* synthetic */ RemoteImageView c;

    public d0(EndPointProgressBar endPointProgressBar, AppCompatTextView appCompatTextView, RemoteImageView remoteImageView) {
        this.a = endPointProgressBar;
        this.b = appCompatTextView;
        this.c = remoteImageView;
    }

    @Override // com.aliexpress.android.moduleaidetail.legacy.detailbase.ui.view.EndPointProgressBar.a
    public final void a(@NotNull EndPointProgressBar endPointProgressBar, int i, float f, float f2) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorTranslationX;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorTranslationX2;
        ViewPropertyAnimator duration2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1433071824")) {
            iSurgeon.surgeon$dispatch("-1433071824", new Object[]{this, endPointProgressBar, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)});
            return;
        }
        kotlin.jvm.internal.i.f(endPointProgressBar, "progressBar");
        EndPointProgressBar endPointProgressBar2 = this.a;
        if (endPointProgressBar2 != null) {
            boolean zP = com.aliexpress.service.utils.a.p(endPointProgressBar.getContext());
            RemoteImageView remoteImageView = this.c;
            AppCompatTextView appCompatTextView = this.b;
            if (zP) {
                int i2 = com.aliexpress.service.utils.a.i(endPointProgressBar.getContext()) - com.aliexpress.service.utils.a.a(endPointProgressBar2.getContext(), 12.0f);
                float fA = com.aliexpress.service.utils.a.a(endPointProgressBar2.getContext(), 6.0f) + f;
                int[] iArr = new int[2];
                if (appCompatTextView != null) {
                    appCompatTextView.getLocationOnScreen(iArr);
                }
                float fA2 = com.aliexpress.service.utils.a.a(endPointProgressBar2.getContext(), 38.0f) + iArr[0] + (appCompatTextView != null ? appCompatTextView.getWidth() : 0);
                if (fA <= fA2) {
                    f = fA2;
                } else if (i != 0) {
                    f = fA;
                }
                float f3 = f - i2;
                if (remoteImageView == null || (viewPropertyAnimatorAnimate2 = remoteImageView.animate()) == null || (viewPropertyAnimatorTranslationX2 = viewPropertyAnimatorAnimate2.translationX(f3)) == null || (duration2 = viewPropertyAnimatorTranslationX2.setDuration(80L)) == null) {
                    return;
                }
                duration2.start();
                return;
            }
            int iA = com.aliexpress.service.utils.a.a(endPointProgressBar2.getContext(), 12.0f);
            float fA3 = f - com.aliexpress.service.utils.a.a(endPointProgressBar2.getContext(), 6.0f);
            int[] iArr2 = new int[2];
            if (appCompatTextView != null) {
                appCompatTextView.getLocationOnScreen(iArr2);
            }
            float fA4 = iArr2[0] - com.aliexpress.service.utils.a.a(endPointProgressBar2.getContext(), 38.0f);
            if (fA3 >= fA4) {
                f = fA4;
            } else if (i != 0) {
                f = fA3;
            }
            float f4 = f - iA;
            if (remoteImageView == null || (viewPropertyAnimatorAnimate = remoteImageView.animate()) == null || (viewPropertyAnimatorTranslationX = viewPropertyAnimatorAnimate.translationX(f4)) == null || (duration = viewPropertyAnimatorTranslationX.setDuration(80L)) == null) {
                return;
            }
            duration.start();
        }
    }
}
