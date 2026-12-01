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
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ExpandableLayout extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f11643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Boolean f11644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f11645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public FrameLayout f11646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Animation f11647e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Animation.AnimationListener f11648f;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ExpandableLayout.this.f11643a = Boolean.FALSE;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ExpandableLayout.this.f11643a = Boolean.FALSE;
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RelativeLayout.LayoutParams f11651a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ RelativeLayout.LayoutParams f11652b;

        public class a extends Animation {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f11654a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f11655b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ int f11656c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ int f11657d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ int f11658e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ int f11659f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ int f11660g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final /* synthetic */ int f11661h;

            public a(int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
                this.f11654a = i12;
                this.f11655b = i13;
                this.f11656c = i14;
                this.f11657d = i15;
                this.f11658e = i16;
                this.f11659f = i17;
                this.f11660g = i18;
                this.f11661h = i19;
            }

            @Override // android.view.animation.Animation
            public final void applyTransformation(float f12, Transformation transformation) {
                c cVar = c.this;
                if (f12 == 1.0f) {
                    ExpandableLayout.this.f11644b = Boolean.TRUE;
                }
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ExpandableLayout.this.f11646d.getLayoutParams();
                int i12 = this.f11654a;
                if (f12 != 1.0f) {
                    int i13 = this.f11655b;
                    i12 = (int) (((i12 - i13) * f12) + i13);
                }
                layoutParams.height = i12;
                int i14 = this.f11656c;
                if (f12 != 1.0f) {
                    int i15 = this.f11657d;
                    i14 = (int) (((i14 - i15) * f12) + i15);
                }
                layoutParams.width = i14;
                int i16 = this.f11658e;
                if (f12 != 1.0f) {
                    int i17 = this.f11659f;
                    i16 = (int) (((i16 - i17) * f12) + i17);
                }
                layoutParams.leftMargin = i16;
                int i18 = this.f11660g;
                if (f12 != 1.0f) {
                    int i19 = this.f11661h;
                    i18 = (int) (((i18 - i19) * f12) + i19);
                }
                layoutParams.topMargin = i18;
                ExpandableLayout.this.f11646d.requestLayout();
            }

            @Override // android.view.animation.Animation
            public final boolean willChangeBounds() {
                return true;
            }
        }

        public c(RelativeLayout.LayoutParams layoutParams, RelativeLayout.LayoutParams layoutParams2) {
            this.f11651a = layoutParams;
            this.f11652b = layoutParams2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            RelativeLayout.LayoutParams layoutParams = this.f11651a;
            int i12 = layoutParams.height;
            int i13 = layoutParams.width;
            int i14 = layoutParams.leftMargin;
            int i15 = layoutParams.topMargin;
            RelativeLayout.LayoutParams layoutParams2 = this.f11652b;
            a aVar = new a(i12, layoutParams2.height, i13, layoutParams2.width, i14, layoutParams2.leftMargin, i15, layoutParams2.topMargin);
            ExpandableLayout expandableLayout = ExpandableLayout.this;
            expandableLayout.f11647e = aVar;
            if (expandableLayout.f11648f != null) {
                expandableLayout.f11647e.setAnimationListener(expandableLayout.f11648f);
            }
            expandableLayout.f11647e.setDuration(300L);
            expandableLayout.f11646d.startAnimation(expandableLayout.f11647e);
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RelativeLayout.LayoutParams f11663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ RelativeLayout.LayoutParams f11664b;

        public class a extends Animation {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f11666a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f11667b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ int f11668c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ int f11669d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ int f11670e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ int f11671f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ int f11672g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final /* synthetic */ int f11673h;

            public a(int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
                this.f11666a = i12;
                this.f11667b = i13;
                this.f11668c = i14;
                this.f11669d = i15;
                this.f11670e = i16;
                this.f11671f = i17;
                this.f11672g = i18;
                this.f11673h = i19;
            }

            @Override // android.view.animation.Animation
            public final void applyTransformation(float f12, Transformation transformation) {
                d dVar = d.this;
                if (f12 == 1.0f) {
                    ExpandableLayout.this.f11644b = Boolean.TRUE;
                }
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ExpandableLayout.this.f11646d.getLayoutParams();
                int i12 = this.f11666a;
                if (f12 != 1.0f) {
                    int i13 = this.f11667b;
                    i12 = (int) (((i12 - i13) * f12) + i13);
                }
                layoutParams.height = i12;
                int i14 = this.f11668c;
                if (f12 != 1.0f) {
                    int i15 = this.f11669d;
                    i14 = (int) (((i14 - i15) * f12) + i15);
                }
                layoutParams.width = i14;
                int i16 = this.f11670e;
                if (f12 != 1.0f) {
                    int i17 = this.f11671f;
                    i16 = (int) (((i16 - i17) * f12) + i17);
                }
                layoutParams.leftMargin = i16;
                int i18 = this.f11672g;
                if (f12 != 1.0f) {
                    int i19 = this.f11673h;
                    i18 = (int) (((i18 - i19) * f12) + i19);
                }
                layoutParams.topMargin = i18;
                ExpandableLayout.this.f11646d.requestLayout();
            }

            @Override // android.view.animation.Animation
            public final boolean willChangeBounds() {
                return true;
            }
        }

        public d(RelativeLayout.LayoutParams layoutParams, RelativeLayout.LayoutParams layoutParams2) {
            this.f11663a = layoutParams;
            this.f11664b = layoutParams2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            RelativeLayout.LayoutParams layoutParams = this.f11663a;
            int i12 = layoutParams.height;
            int i13 = layoutParams.width;
            int i14 = layoutParams.leftMargin;
            int i15 = layoutParams.topMargin;
            RelativeLayout.LayoutParams layoutParams2 = this.f11664b;
            a aVar = new a(i12, layoutParams2.height, i13, layoutParams2.width, i14, layoutParams2.leftMargin, i15, layoutParams2.topMargin);
            ExpandableLayout expandableLayout = ExpandableLayout.this;
            expandableLayout.f11647e = aVar;
            if (expandableLayout.f11648f != null) {
                expandableLayout.f11647e.setAnimationListener(expandableLayout.f11648f);
            }
            expandableLayout.f11647e.setDuration(300L);
            expandableLayout.f11646d.startAnimation(expandableLayout.f11647e);
        }
    }

    public ExpandableLayout(Context context) {
        super(context);
        Boolean bool = Boolean.FALSE;
        this.f11643a = bool;
        this.f11644b = bool;
    }

    public final void a(Context context, AttributeSet attributeSet) {
        View viewInflate = View.inflate(context, 2131559147, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.C0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        this.f11646d = (FrameLayout) viewInflate.findViewById(2131368359);
        if (resourceId == -1) {
            throw new IllegalArgumentException("HeaderLayout and ContentLayout cannot be null!");
        }
        if (isInEditMode()) {
            return;
        }
        this.f11645c = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(1, getContext().getResources().getInteger(R.integer.config_shortAnimTime)));
        View viewInflate2 = View.inflate(context, resourceId, null);
        viewInflate2.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.f11646d.addView(viewInflate2);
        this.f11646d.setVisibility(0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public FrameLayout getContentLayout() {
        return this.f11646d;
    }

    public void hide() {
        if (this.f11643a.booleanValue()) {
            return;
        }
        FrameLayout frameLayout = this.f11646d;
        ti.b bVar = new ti.b(this, frameLayout, frameLayout.getMeasuredHeight());
        this.f11647e = bVar;
        bVar.setDuration(this.f11645c.intValue());
        frameLayout.startAnimation(this.f11647e);
        this.f11643a = Boolean.TRUE;
        new Handler().postDelayed(new b(), this.f11645c.intValue());
    }

    public Boolean isOpened() {
        return this.f11644b;
    }

    public void resetLayout(RelativeLayout.LayoutParams layoutParams) {
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f11646d.getLayoutParams();
        int i12 = layoutParams2.height;
        int i13 = layoutParams.height;
        if (i12 != i13 || layoutParams2.width != layoutParams.width || layoutParams2.leftMargin != layoutParams.leftMargin || layoutParams2.topMargin != layoutParams.topMargin) {
            layoutParams2.height = i13;
            layoutParams2.width = layoutParams.width;
            layoutParams2.leftMargin = layoutParams.leftMargin;
            layoutParams2.topMargin = layoutParams.topMargin;
            this.f11646d.requestLayout();
        }
        String str = Build.BRAND;
        if (str == null || !AgooConstants.MESSAGE_SYSTEM_SOURCE_VIVO.endsWith(str.toLowerCase()) || Build.VERSION.SDK_INT < 26) {
            return;
        }
        this.f11646d.forceLayout();
        this.f11646d.requestLayout();
    }

    @Override // android.view.ViewGroup
    public void setLayoutAnimationListener(Animation.AnimationListener animationListener) {
        this.f11648f = animationListener;
    }

    public void show() {
        if (this.f11643a.booleanValue()) {
            return;
        }
        FrameLayout frameLayout = this.f11646d;
        frameLayout.measure(-1, -2);
        int measuredHeight = frameLayout.getMeasuredHeight();
        frameLayout.getLayoutParams().height = 0;
        frameLayout.setVisibility(0);
        ti.a aVar = new ti.a(this, frameLayout, measuredHeight);
        this.f11647e = aVar;
        aVar.setDuration(this.f11645c.intValue());
        frameLayout.startAnimation(this.f11647e);
        this.f11643a = Boolean.TRUE;
        new Handler().postDelayed(new a(), this.f11645c.intValue());
    }

    public ExpandableLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Boolean bool = Boolean.FALSE;
        this.f11643a = bool;
        this.f11644b = bool;
        a(context, attributeSet);
    }

    public ExpandableLayout(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        Boolean bool = Boolean.FALSE;
        this.f11643a = bool;
        this.f11644b = bool;
        a(context, attributeSet);
    }

    public void hide(RelativeLayout.LayoutParams layoutParams) {
        new Handler().postDelayed(new d(layoutParams, (RelativeLayout.LayoutParams) this.f11646d.getLayoutParams()), 50L);
    }

    public void show(RelativeLayout.LayoutParams layoutParams) {
        new Handler().postDelayed(new c(layoutParams, (RelativeLayout.LayoutParams) this.f11646d.getLayoutParams()), 50L);
    }
}
