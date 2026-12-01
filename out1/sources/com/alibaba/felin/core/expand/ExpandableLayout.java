package com.alibaba.felin.core.expand;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ExpandableLayout extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f9534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Boolean f9535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f9536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public FrameLayout f9537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Animation f9538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Animation.AnimationListener f9539f;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ExpandableLayout.this.f9534a = Boolean.FALSE;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ExpandableLayout.this.f9534a = Boolean.FALSE;
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RelativeLayout.LayoutParams f9542a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ RelativeLayout.LayoutParams f9543b;

        public class a extends Animation {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f9545a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f9546b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ int f9547c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ int f9548d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ int f9549e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ int f9550f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ int f9551g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final /* synthetic */ int f9552h;

            public a(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                this.f9545a = i10;
                this.f9546b = i11;
                this.f9547c = i12;
                this.f9548d = i13;
                this.f9549e = i14;
                this.f9550f = i15;
                this.f9551g = i16;
                this.f9552h = i17;
            }

            @Override // android.view.animation.Animation
            public final void applyTransformation(float f10, Transformation transformation) {
                c cVar = c.this;
                if (f10 == 1.0f) {
                    ExpandableLayout.this.f9535b = Boolean.TRUE;
                }
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ExpandableLayout.this.f9537d.getLayoutParams();
                int i10 = this.f9545a;
                if (f10 != 1.0f) {
                    int i11 = this.f9546b;
                    i10 = (int) (((i10 - i11) * f10) + i11);
                }
                layoutParams.height = i10;
                int i12 = this.f9547c;
                if (f10 != 1.0f) {
                    int i13 = this.f9548d;
                    i12 = (int) (((i12 - i13) * f10) + i13);
                }
                layoutParams.width = i12;
                int i14 = this.f9549e;
                if (f10 != 1.0f) {
                    int i15 = this.f9550f;
                    i14 = (int) (((i14 - i15) * f10) + i15);
                }
                layoutParams.leftMargin = i14;
                int i16 = this.f9551g;
                if (f10 != 1.0f) {
                    int i17 = this.f9552h;
                    i16 = (int) (((i16 - i17) * f10) + i17);
                }
                layoutParams.topMargin = i16;
                ExpandableLayout.this.f9537d.requestLayout();
            }

            @Override // android.view.animation.Animation
            public final boolean willChangeBounds() {
                return true;
            }
        }

        public c(RelativeLayout.LayoutParams layoutParams, RelativeLayout.LayoutParams layoutParams2) {
            this.f9542a = layoutParams;
            this.f9543b = layoutParams2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            RelativeLayout.LayoutParams layoutParams = this.f9542a;
            int i10 = layoutParams.height;
            int i11 = layoutParams.width;
            int i12 = layoutParams.leftMargin;
            int i13 = layoutParams.topMargin;
            RelativeLayout.LayoutParams layoutParams2 = this.f9543b;
            a aVar = new a(i10, layoutParams2.height, i11, layoutParams2.width, i12, layoutParams2.leftMargin, i13, layoutParams2.topMargin);
            ExpandableLayout expandableLayout = ExpandableLayout.this;
            expandableLayout.f9538e = aVar;
            if (expandableLayout.f9539f != null) {
                expandableLayout.f9538e.setAnimationListener(expandableLayout.f9539f);
            }
            expandableLayout.f9538e.setDuration(300L);
            expandableLayout.f9537d.startAnimation(expandableLayout.f9538e);
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RelativeLayout.LayoutParams f9554a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ RelativeLayout.LayoutParams f9555b;

        public class a extends Animation {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f9557a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f9558b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ int f9559c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ int f9560d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ int f9561e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ int f9562f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ int f9563g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final /* synthetic */ int f9564h;

            public a(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                this.f9557a = i10;
                this.f9558b = i11;
                this.f9559c = i12;
                this.f9560d = i13;
                this.f9561e = i14;
                this.f9562f = i15;
                this.f9563g = i16;
                this.f9564h = i17;
            }

            @Override // android.view.animation.Animation
            public final void applyTransformation(float f10, Transformation transformation) {
                d dVar = d.this;
                if (f10 == 1.0f) {
                    ExpandableLayout.this.f9535b = Boolean.TRUE;
                }
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ExpandableLayout.this.f9537d.getLayoutParams();
                int i10 = this.f9557a;
                if (f10 != 1.0f) {
                    int i11 = this.f9558b;
                    i10 = (int) (((i10 - i11) * f10) + i11);
                }
                layoutParams.height = i10;
                int i12 = this.f9559c;
                if (f10 != 1.0f) {
                    int i13 = this.f9560d;
                    i12 = (int) (((i12 - i13) * f10) + i13);
                }
                layoutParams.width = i12;
                int i14 = this.f9561e;
                if (f10 != 1.0f) {
                    int i15 = this.f9562f;
                    i14 = (int) (((i14 - i15) * f10) + i15);
                }
                layoutParams.leftMargin = i14;
                int i16 = this.f9563g;
                if (f10 != 1.0f) {
                    int i17 = this.f9564h;
                    i16 = (int) (((i16 - i17) * f10) + i17);
                }
                layoutParams.topMargin = i16;
                ExpandableLayout.this.f9537d.requestLayout();
            }

            @Override // android.view.animation.Animation
            public final boolean willChangeBounds() {
                return true;
            }
        }

        public d(RelativeLayout.LayoutParams layoutParams, RelativeLayout.LayoutParams layoutParams2) {
            this.f9554a = layoutParams;
            this.f9555b = layoutParams2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            RelativeLayout.LayoutParams layoutParams = this.f9554a;
            int i10 = layoutParams.height;
            int i11 = layoutParams.width;
            int i12 = layoutParams.leftMargin;
            int i13 = layoutParams.topMargin;
            RelativeLayout.LayoutParams layoutParams2 = this.f9555b;
            a aVar = new a(i10, layoutParams2.height, i11, layoutParams2.width, i12, layoutParams2.leftMargin, i13, layoutParams2.topMargin);
            ExpandableLayout expandableLayout = ExpandableLayout.this;
            expandableLayout.f9538e = aVar;
            if (expandableLayout.f9539f != null) {
                expandableLayout.f9538e.setAnimationListener(expandableLayout.f9539f);
            }
            expandableLayout.f9538e.setDuration(300L);
            expandableLayout.f9537d.startAnimation(expandableLayout.f9538e);
        }
    }

    public ExpandableLayout(Context context) {
        super(context);
        Boolean bool = Boolean.FALSE;
        this.f9534a = bool;
        this.f9535b = bool;
    }

    public final void a(Context context, AttributeSet attributeSet) {
        View viewInflate = View.inflate(context, 2131559147, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.C0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        this.f9537d = (FrameLayout) viewInflate.findViewById(2131368359);
        if (resourceId == -1) {
            throw new IllegalArgumentException("HeaderLayout and ContentLayout cannot be null!");
        }
        if (isInEditMode()) {
            return;
        }
        this.f9536c = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(1, getContext().getResources().getInteger(R.integer.config_shortAnimTime)));
        View viewInflate2 = View.inflate(context, resourceId, null);
        viewInflate2.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.f9537d.addView(viewInflate2);
        this.f9537d.setVisibility(0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public FrameLayout getContentLayout() {
        return this.f9537d;
    }

    public void hide() {
        if (this.f9534a.booleanValue()) {
            return;
        }
        FrameLayout frameLayout = this.f9537d;
        ti.b bVar = new ti.b(this, frameLayout, frameLayout.getMeasuredHeight());
        this.f9538e = bVar;
        bVar.setDuration(this.f9536c.intValue());
        frameLayout.startAnimation(this.f9538e);
        this.f9534a = Boolean.TRUE;
        new Handler().postDelayed(new b(), this.f9536c.intValue());
    }

    public Boolean isOpened() {
        return this.f9535b;
    }

    public void resetLayout(RelativeLayout.LayoutParams layoutParams) {
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f9537d.getLayoutParams();
        int i10 = layoutParams2.height;
        int i11 = layoutParams.height;
        if (i10 != i11 || layoutParams2.width != layoutParams.width || layoutParams2.leftMargin != layoutParams.leftMargin || layoutParams2.topMargin != layoutParams.topMargin) {
            layoutParams2.height = i11;
            layoutParams2.width = layoutParams.width;
            layoutParams2.leftMargin = layoutParams.leftMargin;
            layoutParams2.topMargin = layoutParams.topMargin;
            this.f9537d.requestLayout();
        }
        String str = Build.BRAND;
        if (str == null || !"vivo".endsWith(str.toLowerCase()) || Build.VERSION.SDK_INT < 26) {
            return;
        }
        this.f9537d.forceLayout();
        this.f9537d.requestLayout();
    }

    @Override // android.view.ViewGroup
    public void setLayoutAnimationListener(Animation.AnimationListener animationListener) {
        this.f9539f = animationListener;
    }

    public void show() {
        if (this.f9534a.booleanValue()) {
            return;
        }
        FrameLayout frameLayout = this.f9537d;
        frameLayout.measure(-1, -2);
        int measuredHeight = frameLayout.getMeasuredHeight();
        frameLayout.getLayoutParams().height = 0;
        frameLayout.setVisibility(0);
        ti.a aVar = new ti.a(this, frameLayout, measuredHeight);
        this.f9538e = aVar;
        aVar.setDuration(this.f9536c.intValue());
        frameLayout.startAnimation(this.f9538e);
        this.f9534a = Boolean.TRUE;
        new Handler().postDelayed(new a(), this.f9536c.intValue());
    }

    public ExpandableLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Boolean bool = Boolean.FALSE;
        this.f9534a = bool;
        this.f9535b = bool;
        a(context, attributeSet);
    }

    public ExpandableLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Boolean bool = Boolean.FALSE;
        this.f9534a = bool;
        this.f9535b = bool;
        a(context, attributeSet);
    }

    public void hide(RelativeLayout.LayoutParams layoutParams) {
        new Handler().postDelayed(new d(layoutParams, (RelativeLayout.LayoutParams) this.f9537d.getLayoutParams()), 50L);
    }

    public void show(RelativeLayout.LayoutParams layoutParams) {
        new Handler().postDelayed(new c(layoutParams, (RelativeLayout.LayoutParams) this.f9537d.getLayoutParams()), 50L);
    }
}
