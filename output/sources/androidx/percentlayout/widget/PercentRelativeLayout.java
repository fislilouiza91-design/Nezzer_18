package androidx.percentlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Deprecated
public class PercentRelativeLayout extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f3731a;

    @Deprecated
    public static class LayoutParams extends RelativeLayout.LayoutParams implements a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public a.C0035a f3732a;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3732a = a.b(context, attributeSet);
        }

        @Override // androidx.percentlayout.widget.a.b
        public final a.C0035a a() {
            if (this.f3732a == null) {
                this.f3732a = new a.C0035a();
            }
            return this.f3732a;
        }

        @Override // android.view.ViewGroup.LayoutParams
        public final void setBaseAttributes(TypedArray typedArray, int i12, int i13) {
            ((ViewGroup.LayoutParams) this).width = typedArray.getLayoutDimension(i12, 0);
            ((ViewGroup.LayoutParams) this).height = typedArray.getLayoutDimension(i13, 0);
        }
    }

    public PercentRelativeLayout(Context context) {
        super(context);
        this.f3731a = new a(this);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        super.onLayout(z12, i12, i13, i14, i15);
        this.f3731a.d();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i12, int i13) {
        a aVar = this.f3731a;
        aVar.a(i12, i13);
        super.onMeasure(i12, i13);
        if (aVar.c()) {
            super.onMeasure(i12, i13);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    public PercentRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3731a = new a(this);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public PercentRelativeLayout(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f3731a = new a(this);
    }
}
