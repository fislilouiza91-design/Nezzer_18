package ti;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.alibaba.felin.core.expand.ExpandableLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends Animation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f16181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f16182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ExpandableLayout f16183c;

    public b(ExpandableLayout expandableLayout, View view, int i10) {
        this.f16183c = expandableLayout;
        this.f16181a = view;
        this.f16182b = i10;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f10, Transformation transformation) {
        View view = this.f16181a;
        if (f10 == 1.0f) {
            view.setVisibility(8);
            this.f16183c.f9535b = Boolean.FALSE;
        } else {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int i10 = this.f16182b;
            layoutParams.height = i10 - ((int) (i10 * f10));
            view.requestLayout();
        }
    }

    @Override // android.view.animation.Animation
    public final boolean willChangeBounds() {
        return true;
    }
}
