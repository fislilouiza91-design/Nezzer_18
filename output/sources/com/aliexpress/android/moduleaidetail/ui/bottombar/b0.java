package com.aliexpress.android.moduleaidetail.ui.bottombar;

import android.animation.ValueAnimator;
import android.view.View;
import com.aliexpress.android.moduleaidetail.legacy.detailbase.ui.view.EndPointProgressBar;
import com.aliexpress.sky.user.widgets.SkyEditText;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b0 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f21118b;

    public /* synthetic */ b0(View view, int i12) {
        this.f21117a = i12;
        this.f21118b = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f21117a) {
            case 0:
                c0.b((EndPointProgressBar) this.f21118b, valueAnimator);
                break;
            default:
                SkyEditText.a((SkyEditText) this.f21118b, valueAnimator);
                break;
        }
    }
}
