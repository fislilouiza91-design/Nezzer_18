package androidx.percentlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Deprecated
public class PercentFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f3201a;

    @Deprecated
    public static class LayoutParams extends FrameLayout.LayoutParams implements a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public a.C0026a f3202a;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3202a = a.b(context, attributeSet);
        }

        @Override // androidx.percentlayout.widget.a.b
        public final a.C0026a a() {
            if (this.f3202a == null) {
                this.f3202a = new a.C0026a();
            }
            return this.f3202a;
        }

        @Override // android.view.ViewGroup.LayoutParams
        public final void setBaseAttributes(TypedArray typedArray, int i10, int i11) {
            ((ViewGroup.LayoutParams) this).width = typedArray.getLayoutDimension(i10, 0);
            ((ViewGroup.LayoutParams) this).height = typedArray.getLayoutDimension(i11, 0);
        }
    }

    public PercentFrameLayout(Context context) {
        super(context);
        this.f3201a = new a(this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.f3201a.d();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        a aVar = this.f3201a;
        aVar.a(i10, i11);
        super.onMeasure(i10, i11);
        if (aVar.c()) {
            super.onMeasure(i10, i11);
        }
    }

    public PercentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3201a = new a(this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public PercentFrameLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f3201a = new a(this);
    }
}
