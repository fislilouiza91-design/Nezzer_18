package ti;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.alibaba.felin.core.expand.ExpandableLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends Animation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f16178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f16179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ExpandableLayout f16180c;

    public a(ExpandableLayout expandableLayout, View view, int i10) {
        this.f16180c = expandableLayout;
        this.f16178a = view;
        this.f16179b = i10;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f10, Transformation transformation) {
        if (f10 == 1.0f) {
            this.f16180c.f9535b = Boolean.TRUE;
        }
        View view = this.f16178a;
        view.getLayoutParams().height = f10 == 1.0f ? -2 : (int) (this.f16179b * f10);
        view.requestLayout();
    }

    @Override // android.view.animation.Animation
    public final boolean willChangeBounds() {
        return true;
    }
}
