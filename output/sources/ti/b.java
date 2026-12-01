package ti;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.alibaba.felin.core.expand.ExpandableLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends Animation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f69323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f69324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ExpandableLayout f69325c;

    public b(ExpandableLayout expandableLayout, View view, int i12) {
        this.f69325c = expandableLayout;
        this.f69323a = view;
        this.f69324b = i12;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f12, Transformation transformation) {
        View view = this.f69323a;
        if (f12 == 1.0f) {
            view.setVisibility(8);
            this.f69325c.f11644b = Boolean.FALSE;
        } else {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int i12 = this.f69324b;
            layoutParams.height = i12 - ((int) (i12 * f12));
            view.requestLayout();
        }
    }

    @Override // android.view.animation.Animation
    public final boolean willChangeBounds() {
        return true;
    }
}
