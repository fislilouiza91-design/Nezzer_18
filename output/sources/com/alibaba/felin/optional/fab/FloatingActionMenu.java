package com.alibaba.felin.optional.fab;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FloatingActionMenu extends ViewGroup {
    public final int A;
    public final float B;
    public final float C;
    public final int C0;
    public final float D;
    public int E;
    public int F;
    public int G;
    public final Drawable H;
    public int I;
    public final OvershootInterpolator J;
    public final AnticipateInterpolator K;
    public boolean L;
    public final boolean M;
    public final int N;
    public final int O;
    public final int P;
    public final int Q;
    public boolean R;
    public ValueAnimator R0;
    public final ImageView S;
    public ValueAnimator S0;
    public Animation T;
    public int T0;
    public final int U0;
    public Animation V;
    public final ContextThemeWrapper V0;
    public boolean W;
    public final String W0;
    public final boolean X0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AnimatorSet f12729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AnimatorSet f12730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AnimatorSet f12731c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f12732c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FloatingActionButton f12734e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12735f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f12736g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f12737h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12738i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f12739j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f12740k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Handler f12741l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f12742m;
    GestureDetector mGestureDetector;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f12743n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f12744o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f12745p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f12746q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f12747r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ColorStateList f12748s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float f12749t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f12750u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f12751v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f12752w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f12753x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f12754y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final boolean f12755z;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f12756a;

        public a(boolean z12) {
            this.f12756a = z12;
        }

        @Override // java.lang.Runnable
        public final void run() {
            FloatingActionMenu.this.b(this.f12756a);
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f12758a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f12759b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f12760c;

        public b(int i12, int i13, int i14) {
            this.f12758a = i12;
            this.f12759b = i13;
            this.f12760c = i14;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            FloatingActionMenu.this.setBackgroundColor(Color.argb(((Integer) valueAnimator.getAnimatedValue()).intValue(), this.f12758a, this.f12759b, this.f12760c));
        }
    }

    public class c implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f12762a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f12763b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f12764c;

        public c(int i12, int i13, int i14) {
            this.f12762a = i12;
            this.f12763b = i13;
            this.f12764c = i14;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            FloatingActionMenu.this.setBackgroundColor(Color.argb(((Integer) valueAnimator.getAnimatedValue()).intValue(), this.f12762a, this.f12763b, this.f12764c));
        }
    }

    public class d extends GestureDetector.SimpleOnGestureListener {
        public d() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            FloatingActionMenu floatingActionMenu = FloatingActionMenu.this;
            return floatingActionMenu.f12732c0 && floatingActionMenu.isOpened();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            FloatingActionMenu floatingActionMenu = FloatingActionMenu.this;
            floatingActionMenu.close(floatingActionMenu.L);
            return true;
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ FloatingActionButton f12767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f12768b;

        public e(FloatingActionButton floatingActionButton, boolean z12) {
            this.f12767a = floatingActionButton;
            this.f12768b = z12;
        }

        @Override // java.lang.Runnable
        public final void run() {
            FloatingActionMenu floatingActionMenu = FloatingActionMenu.this;
            if (floatingActionMenu.isOpened()) {
                return;
            }
            FloatingActionButton floatingActionButton = floatingActionMenu.f12734e;
            boolean z12 = this.f12768b;
            FloatingActionButton floatingActionButton2 = this.f12767a;
            if (floatingActionButton2 != floatingActionButton) {
                floatingActionButton2.show(z12);
            }
            Label label = (Label) floatingActionButton2.getTag(2131363344);
            if (label == null || !label.isHandleVisibilityChanges()) {
                return;
            }
            label.show(z12);
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FloatingActionMenu floatingActionMenu = FloatingActionMenu.this;
            floatingActionMenu.f12739j = true;
            FloatingActionMenu.access$400(floatingActionMenu);
        }
    }

    public class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ FloatingActionButton f12771a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f12772b;

        public g(FloatingActionButton floatingActionButton, boolean z12) {
            this.f12771a = floatingActionButton;
            this.f12772b = z12;
        }

        @Override // java.lang.Runnable
        public final void run() {
            FloatingActionMenu floatingActionMenu = FloatingActionMenu.this;
            if (floatingActionMenu.isOpened()) {
                FloatingActionButton floatingActionButton = floatingActionMenu.f12734e;
                boolean z12 = this.f12772b;
                FloatingActionButton floatingActionButton2 = this.f12771a;
                if (floatingActionButton2 != floatingActionButton) {
                    floatingActionButton2.hide(z12);
                }
                Label label = (Label) floatingActionButton2.getTag(2131363344);
                if (label == null || !label.isHandleVisibilityChanges()) {
                    return;
                }
                label.hide(z12);
            }
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FloatingActionMenu floatingActionMenu = FloatingActionMenu.this;
            floatingActionMenu.f12739j = false;
            FloatingActionMenu.access$400(floatingActionMenu);
        }
    }

    public class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f12775a;

        public i(boolean z12) {
            this.f12775a = z12;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z12 = this.f12775a;
            FloatingActionMenu floatingActionMenu = FloatingActionMenu.this;
            if (z12) {
                floatingActionMenu.startAnimation(floatingActionMenu.V);
            }
            floatingActionMenu.setVisibility(4);
            floatingActionMenu.W = false;
        }
    }

    public interface j {
    }

    public FloatingActionMenu(Context context) {
        this(context, null);
    }

    public static /* synthetic */ j access$400(FloatingActionMenu floatingActionMenu) {
        floatingActionMenu.getClass();
        return null;
    }

    private void setLabelEllipsize(Label label) {
        int i12 = this.N;
        if (i12 == 1) {
            label.setEllipsize(TextUtils.TruncateAt.START);
            return;
        }
        if (i12 == 2) {
            label.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        } else if (i12 == 3) {
            label.setEllipsize(TextUtils.TruncateAt.END);
        } else {
            if (i12 != 4) {
                return;
            }
            label.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        }
    }

    public final void a(FloatingActionButton floatingActionButton) {
        String labelText = floatingActionButton.getLabelText();
        if (TextUtils.isEmpty(labelText)) {
            return;
        }
        Label label = new Label(this.V0);
        label.setClickable(true);
        label.setFab(floatingActionButton);
        label.setShowAnimation(AnimationUtils.loadAnimation(getContext(), this.f12742m));
        label.setHideAnimation(AnimationUtils.loadAnimation(getContext(), this.f12743n));
        if (this.Q > 0) {
            label.setTextAppearance(getContext(), this.Q);
            label.setShowShadow(false);
            label.setUsingStyle(true);
        } else {
            label.setColors(this.f12752w, this.f12753x, this.f12754y);
            label.setShowShadow(this.f12751v);
            label.setCornerRadius(this.f12750u);
            if (this.N > 0) {
                setLabelEllipsize(label);
            }
            label.setMaxLines(this.O);
            label.updateBackground();
            label.setTextSize(0, this.f12749t);
            label.setTextColor(this.f12748s);
            int iAbs = this.f12747r;
            int iAbs2 = this.f12744o;
            if (this.f12751v) {
                iAbs += Math.abs(floatingActionButton.getShadowXOffset()) + floatingActionButton.getShadowRadius();
                iAbs2 += Math.abs(floatingActionButton.getShadowYOffset()) + floatingActionButton.getShadowRadius();
            }
            label.setPadding(iAbs, iAbs2, this.f12747r, this.f12744o);
            if (this.O < 0 || this.M) {
                label.setSingleLine(this.M);
            }
        }
        label.setText(labelText);
        label.setOnClickListener(floatingActionButton.getOnClickListener());
        addView(label);
        floatingActionButton.setTag(2131363344, label);
    }

    public void addMenuButton(FloatingActionButton floatingActionButton) {
        addView(floatingActionButton, this.f12738i - 2);
        this.f12738i++;
        a(floatingActionButton);
    }

    public final void b(boolean z12) {
        if (isMenuButtonHidden()) {
            return;
        }
        this.f12734e.hide(z12);
        if (z12) {
            this.S.startAnimation(this.V);
        }
        this.S.setVisibility(4);
        this.W = false;
    }

    public final void c() {
        int iAlpha = Color.alpha(this.T0);
        int iRed = Color.red(this.T0);
        int iGreen = Color.green(this.T0);
        int iBlue = Color.blue(this.T0);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, iAlpha);
        this.R0 = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(300L);
        this.R0.addUpdateListener(new b(iRed, iGreen, iBlue));
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(iAlpha, 0);
        this.S0 = valueAnimatorOfInt2;
        valueAnimatorOfInt2.setDuration(300L);
        this.S0.addUpdateListener(new c(iRed, iGreen, iBlue));
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams;
    }

    public void close(boolean z12) {
        if (!isOpened()) {
            return;
        }
        if (this.T0 != 0) {
            this.S0.start();
        }
        if (this.R) {
            AnimatorSet animatorSet = this.f12731c;
            if (animatorSet != null) {
                animatorSet.start();
            } else {
                this.f12730b.start();
                this.f12729a.cancel();
            }
        }
        int i12 = 0;
        this.f12740k = false;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            int childCount = getChildCount();
            Handler handler = this.f12741l;
            if (i12 >= childCount) {
                handler.postDelayed(new h(), (i13 + 1) * this.I);
                return;
            }
            View childAt = getChildAt(i12);
            if ((childAt instanceof FloatingActionButton) && childAt.getVisibility() != 8) {
                i13++;
                handler.postDelayed(new g((FloatingActionButton) childAt, z12), i14);
                i14 += this.I;
            }
            i12++;
        }
    }

    public int getAnimationDelayPerItem() {
        return this.I;
    }

    public AnimatorSet getIconToggleAnimatorSet() {
        return this.f12731c;
    }

    public ImageView getImageToggle() {
        return this.S;
    }

    public FloatingActionButton getMenuButton() {
        return this.f12734e;
    }

    public int getMenuButtonColorNormal() {
        return this.E;
    }

    public int getMenuButtonColorPressed() {
        return this.F;
    }

    public int getMenuButtonColorRipple() {
        return this.G;
    }

    public String getMenuButtonLabelText() {
        return this.W0;
    }

    public ImageView getMenuIconView() {
        return this.S;
    }

    public void hideMenu(boolean z12) {
        if (isMenuHidden() || this.W) {
            return;
        }
        this.W = true;
        if (isOpened()) {
            close(z12);
            this.f12741l.postDelayed(new i(z12), this.I * this.f12738i);
        } else {
            if (z12) {
                startAnimation(this.V);
            }
            setVisibility(4);
            this.W = false;
        }
    }

    public void hideMenuButton(boolean z12) {
        if (isMenuButtonHidden() || this.W) {
            return;
        }
        this.W = true;
        if (!isOpened()) {
            b(z12);
        } else {
            close(z12);
            this.f12741l.postDelayed(new a(z12), this.I * this.f12738i);
        }
    }

    public boolean isAnimated() {
        return this.L;
    }

    public boolean isIconAnimated() {
        return this.R;
    }

    public boolean isMenuButtonHidden() {
        return this.f12734e.isHidden();
    }

    public boolean isMenuHidden() {
        return getVisibility() == 4;
    }

    public boolean isOpened() {
        return this.f12739j;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        bringChildToFront(this.f12734e);
        bringChildToFront(this.S);
        this.f12738i = getChildCount();
        for (int i12 = 0; i12 < this.f12738i; i12++) {
            if (getChildAt(i12) != this.S) {
                FloatingActionButton floatingActionButton = (FloatingActionButton) getChildAt(i12);
                if (floatingActionButton.getTag(2131363344) == null) {
                    a(floatingActionButton);
                    FloatingActionButton floatingActionButton2 = this.f12734e;
                    if (floatingActionButton == floatingActionButton2) {
                        floatingActionButton2.setOnClickListener(new com.alibaba.felin.optional.fab.b(this));
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        int paddingRight = this.U0 == 0 ? ((i14 - i12) - (this.f12735f / 2)) - getPaddingRight() : getPaddingLeft() + (this.f12735f / 2);
        boolean z13 = this.C0 == 0;
        int measuredHeight = z13 ? ((i15 - i13) - this.f12734e.getMeasuredHeight()) - getPaddingBottom() : getPaddingTop();
        int measuredWidth = paddingRight - (this.f12734e.getMeasuredWidth() / 2);
        FloatingActionButton floatingActionButton = this.f12734e;
        floatingActionButton.layout(measuredWidth, measuredHeight, floatingActionButton.getMeasuredWidth() + measuredWidth, this.f12734e.getMeasuredHeight() + measuredHeight);
        int measuredWidth2 = paddingRight - (this.S.getMeasuredWidth() / 2);
        int measuredHeight2 = ((this.f12734e.getMeasuredHeight() / 2) + measuredHeight) - (this.S.getMeasuredHeight() / 2);
        ImageView imageView = this.S;
        imageView.layout(measuredWidth2, measuredHeight2, imageView.getMeasuredWidth() + measuredWidth2, this.S.getMeasuredHeight() + measuredHeight2);
        if (z13) {
            measuredHeight = this.f12733d + this.f12734e.getMeasuredHeight() + measuredHeight;
        }
        for (int i16 = this.f12738i - 1; i16 >= 0; i16--) {
            View childAt = getChildAt(i16);
            if (childAt != this.S) {
                FloatingActionButton floatingActionButton2 = (FloatingActionButton) childAt;
                if (floatingActionButton2.getVisibility() != 8) {
                    int measuredWidth3 = paddingRight - (floatingActionButton2.getMeasuredWidth() / 2);
                    if (z13) {
                        measuredHeight = (measuredHeight - floatingActionButton2.getMeasuredHeight()) - this.f12733d;
                    }
                    if (floatingActionButton2 != this.f12734e) {
                        floatingActionButton2.layout(measuredWidth3, measuredHeight, floatingActionButton2.getMeasuredWidth() + measuredWidth3, floatingActionButton2.getMeasuredHeight() + measuredHeight);
                        if (!this.f12740k) {
                            floatingActionButton2.hide(false);
                        }
                    }
                    View view = (View) floatingActionButton2.getTag(2131363344);
                    if (view != null) {
                        int measuredWidth4 = ((this.X0 ? this.f12735f : floatingActionButton2.getMeasuredWidth()) / 2) + this.f12736g;
                        int i17 = this.U0;
                        int i18 = i17 == 0 ? paddingRight - measuredWidth4 : measuredWidth4 + paddingRight;
                        int measuredWidth5 = i17 == 0 ? i18 - view.getMeasuredWidth() : view.getMeasuredWidth() + i18;
                        int i19 = this.U0;
                        int i22 = i19 == 0 ? measuredWidth5 : i18;
                        if (i19 != 0) {
                            i18 = measuredWidth5;
                        }
                        int measuredHeight3 = ((floatingActionButton2.getMeasuredHeight() - view.getMeasuredHeight()) / 2) + (measuredHeight - this.f12737h);
                        view.layout(i22, measuredHeight3, i18, view.getMeasuredHeight() + measuredHeight3);
                        if (!this.f12740k) {
                            view.setVisibility(4);
                        }
                    }
                    measuredHeight = z13 ? measuredHeight - this.f12733d : this.f12733d + childAt.getMeasuredHeight() + measuredHeight;
                }
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i12, int i13) {
        int i14 = 0;
        this.f12735f = 0;
        measureChildWithMargins(this.S, i12, 0, i13, 0);
        for (int i15 = 0; i15 < this.f12738i; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8 && childAt != this.S) {
                measureChildWithMargins(childAt, i12, 0, i13, 0);
                this.f12735f = Math.max(this.f12735f, childAt.getMeasuredWidth());
            }
        }
        int iMax = 0;
        int i16 = 0;
        while (true) {
            if (i14 >= this.f12738i) {
                break;
            }
            View childAt2 = getChildAt(i14);
            if (childAt2.getVisibility() != 8 && childAt2 != this.S) {
                int measuredWidth = childAt2.getMeasuredWidth();
                int measuredHeight = childAt2.getMeasuredHeight() + i16;
                Label label = (Label) childAt2.getTag(2131363344);
                if (label != null) {
                    int measuredWidth2 = (this.f12735f - childAt2.getMeasuredWidth()) / (this.X0 ? 1 : 2);
                    measureChildWithMargins(label, i12, label.calculateShadowWidth() + childAt2.getMeasuredWidth() + this.f12736g + measuredWidth2, i13, 0);
                    iMax = Math.max(iMax, label.getMeasuredWidth() + measuredWidth + measuredWidth2);
                }
                i16 = measuredHeight;
            }
            i14++;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft() + Math.max(this.f12735f, iMax + this.f12736g);
        double paddingBottom = getPaddingBottom() + getPaddingTop() + ((this.f12738i - 1) * this.f12733d) + i16;
        int defaultSize = (int) ((0.03d * paddingBottom) + paddingBottom);
        if (getLayoutParams().width == -1) {
            paddingRight = View.getDefaultSize(getSuggestedMinimumWidth(), i12);
        }
        if (getLayoutParams().height == -1) {
            defaultSize = View.getDefaultSize(getSuggestedMinimumHeight(), i13);
        }
        setMeasuredDimension(paddingRight, defaultSize);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f12732c0 ? this.mGestureDetector.onTouchEvent(motionEvent) : super.onTouchEvent(motionEvent);
    }

    public void open(boolean z12) {
        if (isOpened()) {
            return;
        }
        if (this.T0 != 0) {
            this.R0.start();
        }
        if (this.R) {
            AnimatorSet animatorSet = this.f12731c;
            if (animatorSet != null) {
                animatorSet.start();
            } else {
                this.f12730b.cancel();
                this.f12729a.start();
            }
        }
        this.f12740k = true;
        int childCount = getChildCount() - 1;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            Handler handler = this.f12741l;
            if (childCount < 0) {
                handler.postDelayed(new f(), (i12 + 1) * this.I);
                return;
            }
            View childAt = getChildAt(childCount);
            if ((childAt instanceof FloatingActionButton) && childAt.getVisibility() != 8) {
                i12++;
                handler.postDelayed(new e((FloatingActionButton) childAt, z12), i13);
                i13 += this.I;
            }
            childCount--;
        }
    }

    public void removeAllMenuButtons() {
        close(true);
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            if (childAt != this.f12734e && childAt != this.S && (childAt instanceof FloatingActionButton)) {
                arrayList.add((FloatingActionButton) childAt);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            removeMenuButton((FloatingActionButton) it.next());
        }
    }

    public void removeMenuButton(FloatingActionButton floatingActionButton) {
        removeView(floatingActionButton.getLabelView());
        removeView(floatingActionButton);
        this.f12738i--;
    }

    public void setAnimated(boolean z12) {
        this.L = z12;
        this.f12729a.setDuration(z12 ? 300L : 0L);
        this.f12730b.setDuration(z12 ? 300L : 0L);
    }

    public void setAnimationDelayPerItem(int i12) {
        this.I = i12;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i12) {
        super.setBackgroundColor(i12);
        this.T0 = i12;
        c();
    }

    public void setClosedOnTouchOutside(boolean z12) {
        this.f12732c0 = z12;
    }

    public void setIconAnimated(boolean z12) {
        this.R = z12;
    }

    public void setIconAnimationCloseInterpolator(Interpolator interpolator) {
        this.f12730b.setInterpolator(interpolator);
    }

    public void setIconAnimationInterpolator(Interpolator interpolator) {
        this.f12729a.setInterpolator(interpolator);
        this.f12730b.setInterpolator(interpolator);
    }

    public void setIconAnimationOpenInterpolator(Interpolator interpolator) {
        this.f12729a.setInterpolator(interpolator);
    }

    public void setIconToggleAnimatorSet(AnimatorSet animatorSet) {
        this.f12731c = animatorSet;
    }

    public void setMenuButtonColorNormal(int i12) {
        this.E = i12;
        this.f12734e.setColorNormal(i12);
    }

    public void setMenuButtonColorNormalResId(int i12) {
        this.E = getResources().getColor(i12);
        this.f12734e.setColorNormalResId(i12);
    }

    public void setMenuButtonColorPressed(int i12) {
        this.F = i12;
        this.f12734e.setColorPressed(i12);
    }

    public void setMenuButtonColorPressedResId(int i12) {
        this.F = getResources().getColor(i12);
        this.f12734e.setColorPressedResId(i12);
    }

    public void setMenuButtonColorRipple(int i12) {
        this.G = i12;
        this.f12734e.setColorRipple(i12);
    }

    public void setMenuButtonColorRippleResId(int i12) {
        this.G = getResources().getColor(i12);
        this.f12734e.setColorRippleResId(i12);
    }

    public void setMenuButtonHideAnimation(Animation animation) {
        this.V = animation;
        this.f12734e.setHideAnimation(animation);
    }

    public void setMenuButtonLabelText(String str) {
        this.f12734e.setLabelText(str);
    }

    public void setMenuButtonShowAnimation(Animation animation) {
        this.T = animation;
        this.f12734e.setShowAnimation(animation);
    }

    public void setOnMenuButtonClickListener(View.OnClickListener onClickListener) {
        this.f12734e.setOnClickListener(onClickListener);
    }

    public void setOnMenuToggleListener(j jVar) {
    }

    public void showMenu(boolean z12) {
        if (isMenuHidden()) {
            if (z12) {
                startAnimation(this.T);
            }
            setVisibility(0);
        }
    }

    public void showMenuButton(boolean z12) {
        if (isMenuButtonHidden() && isMenuButtonHidden()) {
            this.f12734e.show(z12);
            if (z12) {
                this.S.startAnimation(this.T);
            }
            this.S.setVisibility(0);
        }
    }

    public void toggle(boolean z12) {
        if (isOpened()) {
            close(z12);
        } else {
            open(z12);
        }
    }

    public void toggleMenu(boolean z12) {
        if (isMenuHidden()) {
            showMenu(z12);
        } else {
            hideMenu(z12);
        }
    }

    public void toggleMenuButton(boolean z12) {
        if (isMenuButtonHidden()) {
            showMenuButton(z12);
        } else {
            hideMenuButton(z12);
        }
    }

    public FloatingActionMenu(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.MarginLayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-2, -2);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x02bf A[PHI: r7
      0x02bf: PHI (r7v7 float) = (r7v3 float), (r7v9 float) binds: [B:37:0x02cb, B:31:0x02bd] A[DONT_GENERATE, DONT_INLINE]] */
    public FloatingActionMenu(Context context, AttributeSet attributeSet, int i12) {
        float f12;
        super(context, attributeSet, i12);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f12729a = animatorSet;
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f12730b = animatorSet2;
        this.f12733d = com.alibaba.felin.optional.fab.d.a(0.0f, getContext());
        this.f12736g = com.alibaba.felin.optional.fab.d.a(0.0f, getContext());
        this.f12737h = com.alibaba.felin.optional.fab.d.a(0.0f, getContext());
        this.f12741l = new Handler();
        this.f12744o = com.alibaba.felin.optional.fab.d.a(4.0f, getContext());
        this.f12745p = com.alibaba.felin.optional.fab.d.a(8.0f, getContext());
        this.f12746q = com.alibaba.felin.optional.fab.d.a(4.0f, getContext());
        this.f12747r = com.alibaba.felin.optional.fab.d.a(8.0f, getContext());
        this.f12750u = com.alibaba.felin.optional.fab.d.a(3.0f, getContext());
        this.B = 4.0f;
        this.C = 1.0f;
        this.D = 3.0f;
        this.L = true;
        this.R = true;
        this.mGestureDetector = new GestureDetector(getContext(), new d());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.f25022g1, 0, 0);
        this.f12733d = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, this.f12733d);
        this.f12736g = typedArrayObtainStyledAttributes.getDimensionPixelSize(18, this.f12736g);
        int i13 = typedArrayObtainStyledAttributes.getInt(25, 0);
        this.U0 = i13;
        this.f12742m = typedArrayObtainStyledAttributes.getResourceId(26, i13 == 0 ? 2130772052 : 2130772051);
        this.f12743n = typedArrayObtainStyledAttributes.getResourceId(17, this.U0 == 0 ? 2130772054 : 2130772053);
        this.f12744o = typedArrayObtainStyledAttributes.getDimensionPixelSize(24, this.f12744o);
        this.f12745p = typedArrayObtainStyledAttributes.getDimensionPixelSize(23, this.f12745p);
        this.f12746q = typedArrayObtainStyledAttributes.getDimensionPixelSize(21, this.f12746q);
        this.f12747r = typedArrayObtainStyledAttributes.getDimensionPixelSize(22, this.f12747r);
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(30);
        this.f12748s = colorStateList;
        if (colorStateList == null) {
            this.f12748s = ColorStateList.valueOf(-1);
        }
        this.f12749t = typedArrayObtainStyledAttributes.getDimension(31, getResources().getDimension(2131165960));
        this.f12750u = typedArrayObtainStyledAttributes.getDimensionPixelSize(15, this.f12750u);
        this.f12751v = typedArrayObtainStyledAttributes.getBoolean(27, true);
        this.f12752w = typedArrayObtainStyledAttributes.getColor(12, -13421773);
        this.f12753x = typedArrayObtainStyledAttributes.getColor(13, -12303292);
        this.f12754y = typedArrayObtainStyledAttributes.getColor(14, 1728053247);
        this.f12755z = typedArrayObtainStyledAttributes.getBoolean(37, true);
        this.A = typedArrayObtainStyledAttributes.getColor(33, 1711276032);
        this.B = typedArrayObtainStyledAttributes.getDimension(34, this.B);
        this.C = typedArrayObtainStyledAttributes.getDimension(35, this.C);
        this.D = typedArrayObtainStyledAttributes.getDimension(36, this.D);
        this.E = typedArrayObtainStyledAttributes.getColor(4, -2473162);
        this.F = typedArrayObtainStyledAttributes.getColor(5, -1617853);
        this.G = typedArrayObtainStyledAttributes.getColor(6, -1711276033);
        this.I = typedArrayObtainStyledAttributes.getInt(0, 50);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(11);
        this.H = drawable;
        if (drawable == null) {
            this.H = getResources().getDrawable(2131231903);
        }
        this.M = typedArrayObtainStyledAttributes.getBoolean(28, false);
        this.N = typedArrayObtainStyledAttributes.getInt(16, 0);
        this.O = typedArrayObtainStyledAttributes.getInt(19, -1);
        this.P = typedArrayObtainStyledAttributes.getInt(10, 0);
        this.Q = typedArrayObtainStyledAttributes.getResourceId(29, 0);
        this.C0 = typedArrayObtainStyledAttributes.getInt(32, 0);
        this.T0 = typedArrayObtainStyledAttributes.getColor(1, 0);
        if (typedArrayObtainStyledAttributes.hasValue(8)) {
            this.X0 = true;
            this.W0 = typedArrayObtainStyledAttributes.getString(8);
        }
        if (typedArrayObtainStyledAttributes.hasValue(20)) {
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(20, 0);
            this.f12744o = dimensionPixelSize;
            this.f12745p = dimensionPixelSize;
            this.f12746q = dimensionPixelSize;
            this.f12747r = dimensionPixelSize;
        }
        this.J = new OvershootInterpolator();
        this.K = new AnticipateInterpolator();
        this.V0 = new ContextThemeWrapper(getContext(), this.Q);
        c();
        FloatingActionButton floatingActionButton = new FloatingActionButton(getContext());
        this.f12734e = floatingActionButton;
        boolean z12 = this.f12755z;
        floatingActionButton.mShowShadow = z12;
        if (z12) {
            floatingActionButton.mShadowRadius = com.alibaba.felin.optional.fab.d.a(this.B, getContext());
            this.f12734e.mShadowXOffset = com.alibaba.felin.optional.fab.d.a(this.C, getContext());
            this.f12734e.mShadowYOffset = com.alibaba.felin.optional.fab.d.a(this.D, getContext());
        }
        this.f12734e.setColors(this.E, this.F, this.G);
        FloatingActionButton floatingActionButton2 = this.f12734e;
        floatingActionButton2.mShadowColor = this.A;
        floatingActionButton2.mFabSize = this.P;
        floatingActionButton2.updateBackground();
        this.f12734e.setLabelText(this.W0);
        ImageView imageView = new ImageView(getContext());
        this.S = imageView;
        imageView.setImageDrawable(this.H);
        addView(this.f12734e, super.generateDefaultLayoutParams());
        addView(this.S);
        float f13 = 135.0f;
        if (this.C0 == 0) {
            int i14 = this.U0;
            f12 = i14 == 0 ? -135.0f : 135.0f;
            if (i14 == 0) {
                f13 = -135.0f;
            }
        } else {
            int i15 = this.U0;
            f12 = i15 == 0 ? 135.0f : -135.0f;
            if (i15 != 0) {
                f13 = -135.0f;
            }
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.S, "rotation", f12, 0.0f);
        animatorSet.play(ObjectAnimator.ofFloat(this.S, "rotation", 0.0f, f13));
        animatorSet2.play(objectAnimatorOfFloat);
        animatorSet.setInterpolator(this.J);
        animatorSet2.setInterpolator(this.K);
        animatorSet.setDuration(300L);
        animatorSet2.setDuration(300L);
        setMenuButtonShowAnimation(AnimationUtils.loadAnimation(getContext(), typedArrayObtainStyledAttributes.getResourceId(9, 2130772050)));
        setMenuButtonHideAnimation(AnimationUtils.loadAnimation(getContext(), typedArrayObtainStyledAttributes.getResourceId(7, 2130772049)));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.MarginLayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public void addMenuButton(FloatingActionButton floatingActionButton, int i12) {
        int i13 = this.f12738i - 2;
        if (i12 < 0) {
            i12 = 0;
        } else if (i12 > i13) {
            i12 = i13;
        }
        addView(floatingActionButton, i12);
        this.f12738i++;
        a(floatingActionButton);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.MarginLayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }
}
