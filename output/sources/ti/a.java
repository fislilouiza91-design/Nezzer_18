package ti;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.alibaba.felin.core.expand.ExpandableLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends Animation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f69320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f69321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ExpandableLayout f69322c;

    public a(ExpandableLayout expandableLayout, View view, int i12) {
        this.f69322c = expandableLayout;
        this.f69320a = view;
        this.f69321b = i12;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f12, Transformation transformation) {
        if (f12 == 1.0f) {
            this.f69322c.f11644b = Boolean.TRUE;
        }
        View view = this.f69320a;
        view.getLayoutParams().height = f12 == 1.0f ? -2 : (int) (this.f69321b * f12);
        view.requestLayout();
    }

    @Override // android.view.animation.Animation
    public final boolean willChangeBounds() {
        return true;
    }
}
