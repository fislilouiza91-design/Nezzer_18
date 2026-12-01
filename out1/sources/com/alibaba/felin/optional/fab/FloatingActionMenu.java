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
    public final AnimatorSet f10620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AnimatorSet f10621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AnimatorSet f10622c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f10623c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FloatingActionButton f10625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f10627g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f10628h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10629i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f10630j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f10631k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Handler f10632l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f10633m;
    GestureDetector mGestureDetector;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f10634n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f10635o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f10636p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f10637q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f10638r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ColorStateList f10639s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float f10640t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f10641u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f10642v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f10643w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f10644x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f10645y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final boolean f10646z;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f10647a;

        public a(boolean z10) {
            this.f10647a = z10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            FloatingActionMenu.this.b(this.f10647a);
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f10649a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f10650b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f10651c;

        public b(int i10, int i11, int i12) {
            this.f10649a = i10;
            this.f10650b = i11;
            this.f10651c = i12;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            FloatingActionMenu.this.setBackgroundColor(Color.argb(((Integer) valueAnimator.getAnimatedValue()).intValue(), this.f10649a, this.f10650b, this.f10651c));
        }
    }

    public class c implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f10653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f10654b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f10655c;

        public c(int i10, int i11, int i12) {
            this.f10653a = i10;
            this.f10654b = i11;
            this.f10655c = i12;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            FloatingActionMenu.this.setBackgroundColor(Color.argb(((Integer) valueAnimator.getAnimatedValue()).intValue(), this.f10653a, this.f10654b, this.f10655c));
        }
    }

    public class d extends GestureDetector.SimpleOnGestureListener {
        public d() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            FloatingActionMenu floatingActionMenu = FloatingActionMenu.this;
            return floatingActionMenu.f10623c0 && floatingActionMenu.isOpened();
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
        public final /* synthetic */ FloatingActionButton f10658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f10659b;

        public e(FloatingActionButton floatingActionButton, boolean z10) {
            this.f10658a = floatingActionButton;
            this.f10659b = z10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            FloatingActionMenu floatingActionMenu = FloatingActionMenu.this;
            if (floatingActionMenu.isOpened()) {
                return;
            }
            FloatingActionButton floatingActionButton = floatingActionMenu.f10625e;
            boolean z10 = this.f10659b;
            FloatingActionButton floatingActionButton2 = this.f10658a;
            if (floatingActionButton2 != floatingActionButton) {
                floatingActionButton2.show(z10);
            }
            Label label = (Label) floatingActionButton2.getTag(2131363344);
            if (label == null || !label.isHandleVisibilityChanges()) {
                return;
            }
            label.show(z10);
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FloatingActionMenu floatingActionMenu = FloatingActionMenu.this;
            floatingActionMenu.f10630j = true;
            FloatingActionMenu.access$400(floatingActionMenu);
        }
    }

    public class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ FloatingActionButton f10662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f10663b;

        public g(FloatingActionButton floatingActionButton, boolean z10) {
            this.f10662a = floatingActionButton;
            this.f10663b = z10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            FloatingActionMenu floatingActionMenu = FloatingActionMenu.this;
            if (floatingActionMenu.isOpened()) {
                FloatingActionButton floatingActionButton = floatingActionMenu.f10625e;
                boolean z10 = this.f10663b;
                FloatingActionButton floatingActionButton2 = this.f10662a;
                if (floatingActionButton2 != floatingActionButton) {
                    floatingActionButton2.hide(z10);
                }
                Label label = (Label) floatingActionButton2.getTag(2131363344);
                if (label == null || !label.isHandleVisibilityChanges()) {
                    return;
                }
                label.hide(z10);
            }
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FloatingActionMenu floatingActionMenu = FloatingActionMenu.this;
            floatingActionMenu.f10630j = false;
            FloatingActionMenu.access$400(floatingActionMenu);
        }
    }

    public class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f10666a;

        public i(boolean z10) {
            this.f10666a = z10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z10 = this.f10666a;
            FloatingActionMenu floatingActionMenu = FloatingActionMenu.this;
            if (z10) {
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
        int i10 = this.N;
        if (i10 == 1) {
            label.setEllipsize(TextUtils.TruncateAt.START);
            return;
        }
        if (i10 == 2) {
            label.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        } else if (i10 == 3) {
            label.setEllipsize(TextUtils.TruncateAt.END);
        } else {
            if (i10 != 4) {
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
        label.setShowAnimation(AnimationUtils.loadAnimation(getContext(), this.f10633m));
        label.setHideAnimation(AnimationUtils.loadAnimation(getContext(), this.f10634n));
        if (this.Q > 0) {
            label.setTextAppearance(getContext(), this.Q);
            label.setShowShadow(false);
            label.setUsingStyle(true);
        } else {
            label.setColors(this.f10643w, this.f10644x, this.f10645y);
            label.setShowShadow(this.f10642v);
            label.setCornerRadius(this.f10641u);
            if (this.N > 0) {
                setLabelEllipsize(label);
            }
            label.setMaxLines(this.O);
            label.updateBackground();
            label.setTextSize(0, this.f10640t);
            label.setTextColor(this.f10639s);
            int iAbs = this.f10638r;
            int iAbs2 = this.f10635o;
            if (this.f10642v) {
                iAbs += Math.abs(floatingActionButton.getShadowXOffset()) + floatingActionButton.getShadowRadius();
                iAbs2 += Math.abs(floatingActionButton.getShadowYOffset()) + floatingActionButton.getShadowRadius();
            }
            label.setPadding(iAbs, iAbs2, this.f10638r, this.f10635o);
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
        addView(floatingActionButton, this.f10629i - 2);
        this.f10629i++;
        a(floatingActionButton);
    }

    public final void b(boolean z10) {
        if (isMenuButtonHidden()) {
            return;
        }
        this.f10625e.hide(z10);
        if (z10) {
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

    public void close(boolean z10) {
        if (!isOpened()) {
            return;
        }
        if (this.T0 != 0) {
            this.S0.start();
        }
        if (this.R) {
            AnimatorSet animatorSet = this.f10622c;
            if (animatorSet != null) {
                animatorSet.start();
            } else {
                this.f10621b.start();
                this.f10620a.cancel();
            }
        }
        int i10 = 0;
        this.f10631k = false;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int childCount = getChildCount();
            Handler handler = this.f10632l;
            if (i10 >= childCount) {
                handler.postDelayed(new h(), (i11 + 1) * this.I);
                return;
            }
            View childAt = getChildAt(i10);
            if ((childAt instanceof FloatingActionButton) && childAt.getVisibility() != 8) {
                i11++;
                handler.postDelayed(new g((FloatingActionButton) childAt, z10), i12);
                i12 += this.I;
            }
            i10++;
        }
    }

    public int getAnimationDelayPerItem() {
        return this.I;
    }

    public AnimatorSet getIconToggleAnimatorSet() {
        return this.f10622c;
    }

    public ImageView getImageToggle() {
        return this.S;
    }

    public FloatingActionButton getMenuButton() {
        return this.f10625e;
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

    public void hideMenu(boolean z10) {
        if (isMenuHidden() || this.W) {
            return;
        }
        this.W = true;
        if (isOpened()) {
            close(z10);
            this.f10632l.postDelayed(new i(z10), this.I * this.f10629i);
        } else {
            if (z10) {
                startAnimation(this.V);
            }
            setVisibility(4);
            this.W = false;
        }
    }

    public void hideMenuButton(boolean z10) {
        if (isMenuButtonHidden() || this.W) {
            return;
        }
        this.W = true;
        if (!isOpened()) {
            b(z10);
        } else {
            close(z10);
            this.f10632l.postDelayed(new a(z10), this.I * this.f10629i);
        }
    }

    public boolean isAnimated() {
        return this.L;
    }

    public boolean isIconAnimated() {
        return this.R;
    }

    public boolean isMenuButtonHidden() {
        return this.f10625e.isHidden();
    }

    public boolean isMenuHidden() {
        return getVisibility() == 4;
    }

    public boolean isOpened() {
        return this.f10630j;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        bringChildToFront(this.f10625e);
        bringChildToFront(this.S);
        this.f10629i = getChildCount();
        for (int i10 = 0; i10 < this.f10629i; i10++) {
            if (getChildAt(i10) != this.S) {
                FloatingActionButton floatingActionButton = (FloatingActionButton) getChildAt(i10);
                if (floatingActionButton.getTag(2131363344) == null) {
                    a(floatingActionButton);
                    FloatingActionButton floatingActionButton2 = this.f10625e;
                    if (floatingActionButton == floatingActionButton2) {
                        floatingActionButton2.setOnClickListener(new com.alibaba.felin.optional.fab.b(this));
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int paddingRight = this.U0 == 0 ? ((i12 - i10) - (this.f10626f / 2)) - getPaddingRight() : getPaddingLeft() + (this.f10626f / 2);
        boolean z11 = this.C0 == 0;
        int measuredHeight = z11 ? ((i13 - i11) - this.f10625e.getMeasuredHeight()) - getPaddingBottom() : getPaddingTop();
        int measuredWidth = paddingRight - (this.f10625e.getMeasuredWidth() / 2);
        FloatingActionButton floatingActionButton = this.f10625e;
        floatingActionButton.layout(measuredWidth, measuredHeight, floatingActionButton.getMeasuredWidth() + measuredWidth, this.f10625e.getMeasuredHeight() + measuredHeight);
        int measuredWidth2 = paddingRight - (this.S.getMeasuredWidth() / 2);
        int measuredHeight2 = ((this.f10625e.getMeasuredHeight() / 2) + measuredHeight) - (this.S.getMeasuredHeight() / 2);
        ImageView imageView = this.S;
        imageView.layout(measuredWidth2, measuredHeight2, imageView.getMeasuredWidth() + measuredWidth2, this.S.getMeasuredHeight() + measuredHeight2);
        if (z11) {
            measuredHeight = this.f10624d + this.f10625e.getMeasuredHeight() + measuredHeight;
        }
        for (int i14 = this.f10629i - 1; i14 >= 0; i14--) {
            View childAt = getChildAt(i14);
            if (childAt != this.S) {
                FloatingActionButton floatingActionButton2 = (FloatingActionButton) childAt;
                if (floatingActionButton2.getVisibility() != 8) {
                    int measuredWidth3 = paddingRight - (floatingActionButton2.getMeasuredWidth() / 2);
                    if (z11) {
                        measuredHeight = (measuredHeight - floatingActionButton2.getMeasuredHeight()) - this.f10624d;
                    }
                    if (floatingActionButton2 != this.f10625e) {
                        floatingActionButton2.layout(measuredWidth3, measuredHeight, floatingActionButton2.getMeasuredWidth() + measuredWidth3, floatingActionButton2.getMeasuredHeight() + measuredHeight);
                        if (!this.f10631k) {
                            floatingActionButton2.hide(false);
                        }
                    }
                    View view = (View) floatingActionButton2.getTag(2131363344);
                    if (view != null) {
                        int measuredWidth4 = ((this.X0 ? this.f10626f : floatingActionButton2.getMeasuredWidth()) / 2) + this.f10627g;
                        int i15 = this.U0;
                        int i16 = i15 == 0 ? paddingRight - measuredWidth4 : measuredWidth4 + paddingRight;
                        int measuredWidth5 = i15 == 0 ? i16 - view.getMeasuredWidth() : view.getMeasuredWidth() + i16;
                        int i17 = this.U0;
                        int i18 = i17 == 0 ? measuredWidth5 : i16;
                        if (i17 != 0) {
                            i16 = measuredWidth5;
                        }
                        int measuredHeight3 = ((floatingActionButton2.getMeasuredHeight() - view.getMeasuredHeight()) / 2) + (measuredHeight - this.f10628h);
                        view.layout(i18, measuredHeight3, i16, view.getMeasuredHeight() + measuredHeight3);
                        if (!this.f10631k) {
                            view.setVisibility(4);
                        }
                    }
                    measuredHeight = z11 ? measuredHeight - this.f10624d : this.f10624d + childAt.getMeasuredHeight() + measuredHeight;
                }
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int i12 = 0;
        this.f10626f = 0;
        measureChildWithMargins(this.S, i10, 0, i11, 0);
        for (int i13 = 0; i13 < this.f10629i; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8 && childAt != this.S) {
                measureChildWithMargins(childAt, i10, 0, i11, 0);
                this.f10626f = Math.max(this.f10626f, childAt.getMeasuredWidth());
            }
        }
        int iMax = 0;
        int i14 = 0;
        while (true) {
            if (i12 >= this.f10629i) {
                break;
            }
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && childAt2 != this.S) {
                int measuredWidth = childAt2.getMeasuredWidth();
                int measuredHeight = childAt2.getMeasuredHeight() + i14;
                Label label = (Label) childAt2.getTag(2131363344);
                if (label != null) {
                    int measuredWidth2 = (this.f10626f - childAt2.getMeasuredWidth()) / (this.X0 ? 1 : 2);
                    measureChildWithMargins(label, i10, label.calculateShadowWidth() + childAt2.getMeasuredWidth() + this.f10627g + measuredWidth2, i11, 0);
                    iMax = Math.max(iMax, label.getMeasuredWidth() + measuredWidth + measuredWidth2);
                }
                i14 = measuredHeight;
            }
            i12++;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft() + Math.max(this.f10626f, iMax + this.f10627g);
        double paddingBottom = getPaddingBottom() + getPaddingTop() + ((this.f10629i - 1) * this.f10624d) + i14;
        int defaultSize = (int) ((0.03d * paddingBottom) + paddingBottom);
        if (getLayoutParams().width == -1) {
            paddingRight = View.getDefaultSize(getSuggestedMinimumWidth(), i10);
        }
        if (getLayoutParams().height == -1) {
            defaultSize = View.getDefaultSize(getSuggestedMinimumHeight(), i11);
        }
        setMeasuredDimension(paddingRight, defaultSize);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f10623c0 ? this.mGestureDetector.onTouchEvent(motionEvent) : super.onTouchEvent(motionEvent);
    }

    public void open(boolean z10) {
        if (isOpened()) {
            return;
        }
        if (this.T0 != 0) {
            this.R0.start();
        }
        if (this.R) {
            AnimatorSet animatorSet = this.f10622c;
            if (animatorSet != null) {
                animatorSet.start();
            } else {
                this.f10621b.cancel();
                this.f10620a.start();
            }
        }
        this.f10631k = true;
        int childCount = getChildCount() - 1;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            Handler handler = this.f10632l;
            if (childCount < 0) {
                handler.postDelayed(new f(), (i10 + 1) * this.I);
                return;
            }
            View childAt = getChildAt(childCount);
            if ((childAt instanceof FloatingActionButton) && childAt.getVisibility() != 8) {
                i10++;
                handler.postDelayed(new e((FloatingActionButton) childAt, z10), i11);
                i11 += this.I;
            }
            childCount--;
        }
    }

    public void removeAllMenuButtons() {
        close(true);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt != this.f10625e && childAt != this.S && (childAt instanceof FloatingActionButton)) {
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
        this.f10629i--;
    }

    public void setAnimated(boolean z10) {
        this.L = z10;
        this.f10620a.setDuration(z10 ? 300L : 0L);
        this.f10621b.setDuration(z10 ? 300L : 0L);
    }

    public void setAnimationDelayPerItem(int i10) {
        this.I = i10;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        super.setBackgroundColor(i10);
        this.T0 = i10;
        c();
    }

    public void setClosedOnTouchOutside(boolean z10) {
        this.f10623c0 = z10;
    }

    public void setIconAnimated(boolean z10) {
        this.R = z10;
    }

    public void setIconAnimationCloseInterpolator(Interpolator interpolator) {
        this.f10621b.setInterpolator(interpolator);
    }

    public void setIconAnimationInterpolator(Interpolator interpolator) {
        this.f10620a.setInterpolator(interpolator);
        this.f10621b.setInterpolator(interpolator);
    }

    public void setIconAnimationOpenInterpolator(Interpolator interpolator) {
        this.f10620a.setInterpolator(interpolator);
    }

    public void setIconToggleAnimatorSet(AnimatorSet animatorSet) {
        this.f10622c = animatorSet;
    }

    public void setMenuButtonColorNormal(int i10) {
        this.E = i10;
        this.f10625e.setColorNormal(i10);
    }

    public void setMenuButtonColorNormalResId(int i10) {
        this.E = getResources().getColor(i10);
        this.f10625e.setColorNormalResId(i10);
    }

    public void setMenuButtonColorPressed(int i10) {
        this.F = i10;
        this.f10625e.setColorPressed(i10);
    }

    public void setMenuButtonColorPressedResId(int i10) {
        this.F = getResources().getColor(i10);
        this.f10625e.setColorPressedResId(i10);
    }

    public void setMenuButtonColorRipple(int i10) {
        this.G = i10;
        this.f10625e.setColorRipple(i10);
    }

    public void setMenuButtonColorRippleResId(int i10) {
        this.G = getResources().getColor(i10);
        this.f10625e.setColorRippleResId(i10);
    }

    public void setMenuButtonHideAnimation(Animation animation) {
        this.V = animation;
        this.f10625e.setHideAnimation(animation);
    }

    public void setMenuButtonLabelText(String str) {
        this.f10625e.setLabelText(str);
    }

    public void setMenuButtonShowAnimation(Animation animation) {
        this.T = animation;
        this.f10625e.setShowAnimation(animation);
    }

    public void setOnMenuButtonClickListener(View.OnClickListener onClickListener) {
        this.f10625e.setOnClickListener(onClickListener);
    }

    public void setOnMenuToggleListener(j jVar) {
    }

    public void showMenu(boolean z10) {
        if (isMenuHidden()) {
            if (z10) {
                startAnimation(this.T);
            }
            setVisibility(0);
        }
    }

    public void showMenuButton(boolean z10) {
        if (isMenuButtonHidden() && isMenuButtonHidden()) {
            this.f10625e.show(z10);
            if (z10) {
                this.S.startAnimation(this.T);
            }
            this.S.setVisibility(0);
        }
    }

    public void toggle(boolean z10) {
        if (isOpened()) {
            close(z10);
        } else {
            open(z10);
        }
    }

    public void toggleMenu(boolean z10) {
        if (isMenuHidden()) {
            showMenu(z10);
        } else {
            hideMenu(z10);
        }
    }

    public void toggleMenuButton(boolean z10) {
        if (isMenuButtonHidden()) {
            showMenuButton(z10);
        } else {
            hideMenuButton(z10);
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
    public FloatingActionMenu(Context context, AttributeSet attributeSet, int i10) {
        float f10;
        super(context, attributeSet, i10);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f10620a = animatorSet;
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f10621b = animatorSet2;
        this.f10624d = com.alibaba.felin.optional.fab.d.a(0.0f, getContext());
        this.f10627g = com.alibaba.felin.optional.fab.d.a(0.0f, getContext());
        this.f10628h = com.alibaba.felin.optional.fab.d.a(0.0f, getContext());
        this.f10632l = new Handler();
        this.f10635o = com.alibaba.felin.optional.fab.d.a(4.0f, getContext());
        this.f10636p = com.alibaba.felin.optional.fab.d.a(8.0f, getContext());
        this.f10637q = com.alibaba.felin.optional.fab.d.a(4.0f, getContext());
        this.f10638r = com.alibaba.felin.optional.fab.d.a(8.0f, getContext());
        this.f10641u = com.alibaba.felin.optional.fab.d.a(3.0f, getContext());
        this.B = 4.0f;
        this.C = 1.0f;
        this.D = 3.0f;
        this.L = true;
        this.R = true;
        this.mGestureDetector = new GestureDetector(getContext(), new d());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.g1, 0, 0);
        this.f10624d = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, this.f10624d);
        this.f10627g = typedArrayObtainStyledAttributes.getDimensionPixelSize(18, this.f10627g);
        int i11 = typedArrayObtainStyledAttributes.getInt(25, 0);
        this.U0 = i11;
        this.f10633m = typedArrayObtainStyledAttributes.getResourceId(26, i11 == 0 ? 2130772052 : 2130772051);
        this.f10634n = typedArrayObtainStyledAttributes.getResourceId(17, this.U0 == 0 ? 2130772054 : 2130772053);
        this.f10635o = typedArrayObtainStyledAttributes.getDimensionPixelSize(24, this.f10635o);
        this.f10636p = typedArrayObtainStyledAttributes.getDimensionPixelSize(23, this.f10636p);
        this.f10637q = typedArrayObtainStyledAttributes.getDimensionPixelSize(21, this.f10637q);
        this.f10638r = typedArrayObtainStyledAttributes.getDimensionPixelSize(22, this.f10638r);
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(30);
        this.f10639s = colorStateList;
        if (colorStateList == null) {
            this.f10639s = ColorStateList.valueOf(-1);
        }
        this.f10640t = typedArrayObtainStyledAttributes.getDimension(31, getResources().getDimension(2131165960));
        this.f10641u = typedArrayObtainStyledAttributes.getDimensionPixelSize(15, this.f10641u);
        this.f10642v = typedArrayObtainStyledAttributes.getBoolean(27, true);
        this.f10643w = typedArrayObtainStyledAttributes.getColor(12, -13421773);
        this.f10644x = typedArrayObtainStyledAttributes.getColor(13, -12303292);
        this.f10645y = typedArrayObtainStyledAttributes.getColor(14, 1728053247);
        this.f10646z = typedArrayObtainStyledAttributes.getBoolean(37, true);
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
            this.f10635o = dimensionPixelSize;
            this.f10636p = dimensionPixelSize;
            this.f10637q = dimensionPixelSize;
            this.f10638r = dimensionPixelSize;
        }
        this.J = new OvershootInterpolator();
        this.K = new AnticipateInterpolator();
        this.V0 = new ContextThemeWrapper(getContext(), this.Q);
        c();
        FloatingActionButton floatingActionButton = new FloatingActionButton(getContext());
        this.f10625e = floatingActionButton;
        boolean z10 = this.f10646z;
        floatingActionButton.mShowShadow = z10;
        if (z10) {
            floatingActionButton.mShadowRadius = com.alibaba.felin.optional.fab.d.a(this.B, getContext());
            this.f10625e.mShadowXOffset = com.alibaba.felin.optional.fab.d.a(this.C, getContext());
            this.f10625e.mShadowYOffset = com.alibaba.felin.optional.fab.d.a(this.D, getContext());
        }
        this.f10625e.setColors(this.E, this.F, this.G);
        FloatingActionButton floatingActionButton2 = this.f10625e;
        floatingActionButton2.mShadowColor = this.A;
        floatingActionButton2.mFabSize = this.P;
        floatingActionButton2.updateBackground();
        this.f10625e.setLabelText(this.W0);
        ImageView imageView = new ImageView(getContext());
        this.S = imageView;
        imageView.setImageDrawable(this.H);
        addView(this.f10625e, super.generateDefaultLayoutParams());
        addView(this.S);
        float f11 = 135.0f;
        if (this.C0 == 0) {
            int i12 = this.U0;
            f10 = i12 == 0 ? -135.0f : 135.0f;
            if (i12 == 0) {
                f11 = -135.0f;
            }
        } else {
            int i13 = this.U0;
            f10 = i13 == 0 ? 135.0f : -135.0f;
            if (i13 != 0) {
                f11 = -135.0f;
            }
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.S, "rotation", f10, 0.0f);
        animatorSet.play(ObjectAnimator.ofFloat(this.S, "rotation", 0.0f, f11));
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

    public void addMenuButton(FloatingActionButton floatingActionButton, int i10) {
        int i11 = this.f10629i - 2;
        if (i10 < 0) {
            i10 = 0;
        } else if (i10 > i11) {
            i10 = i11;
        }
        addView(floatingActionButton, i10);
        this.f10629i++;
        a(floatingActionButton);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.MarginLayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }
}
