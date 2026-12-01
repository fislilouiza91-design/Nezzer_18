package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.os.o;
import androidx.core.os.p;
import androidx.core.os.q;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import com.google.android.gms.internal.fido.d0;
import com.google.android.material.internal.n;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class CollapsingToolbarLayout extends FrameLayout {
    public static final int TITLE_COLLAPSE_MODE_FADE = 1;
    public static final int TITLE_COLLAPSE_MODE_SCALE = 0;
    public boolean a;
    public final int b;

    @Nullable
    public ViewGroup c;

    @NonNull
    final com.google.android.material.internal.a collapsingTextHelper;
    int currentOffset;

    @Nullable
    public View d;
    public View e;

    @NonNull
    final ij1.a elevationOverlayProvider;
    public int f;
    public int g;
    public int h;
    public int i;
    public final Rect j;
    public boolean k;
    public boolean l;

    @Nullable
    WindowInsetsCompat lastInsets;

    @Nullable
    public Drawable m;
    public int n;
    public boolean o;
    public ValueAnimator p;
    public long q;
    public int r;
    public b s;

    @Nullable
    Drawable statusBarScrim;
    public int t;
    public int u;
    public boolean v;
    public int w;
    public boolean x;

    public static class LayoutParams extends FrameLayout.LayoutParams {
        public int a;
        public float b;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.a = 0;
            this.b = 0.5f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.a0);
            this.a = typedArrayObtainStyledAttributes.getInt(0, 0);
            this.b = typedArrayObtainStyledAttributes.getFloat(1, 0.5f);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public @interface TitleCollapseMode {
    }

    public class a implements g0 {
        public a() {
        }

        public final WindowInsetsCompat onApplyWindowInsets(View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
            return CollapsingToolbarLayout.this.onWindowInsetChanged(windowInsetsCompat);
        }
    }

    public class b implements AppBarLayout.c {
        public b() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.b
        public final void a(AppBarLayout appBarLayout, int i) {
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            collapsingToolbarLayout.currentOffset = i;
            WindowInsetsCompat windowInsetsCompat = collapsingToolbarLayout.lastInsets;
            int iD = windowInsetsCompat != null ? windowInsetsCompat.d() : 0;
            int childCount = collapsingToolbarLayout.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = collapsingToolbarLayout.getChildAt(i2);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                g viewOffsetHelper = CollapsingToolbarLayout.getViewOffsetHelper(childAt);
                int i3 = layoutParams.a;
                if (i3 == 1) {
                    viewOffsetHelper.b(d0.a(-i, 0, collapsingToolbarLayout.getMaxOffsetForPinChild(childAt)));
                } else if (i3 == 2) {
                    viewOffsetHelper.b(Math.round((-i) * layoutParams.b));
                }
            }
            collapsingToolbarLayout.updateScrimVisibility();
            if (collapsingToolbarLayout.statusBarScrim != null && iD > 0) {
                WeakHashMap weakHashMap = ViewCompat.a;
                ViewCompat.d.k(collapsingToolbarLayout);
            }
            int height = collapsingToolbarLayout.getHeight();
            WeakHashMap weakHashMap2 = ViewCompat.a;
            int iD2 = (height - ViewCompat.d.d(collapsingToolbarLayout)) - iD;
            int scrimVisibleHeightTrigger = height - collapsingToolbarLayout.getScrimVisibleHeightTrigger();
            com.google.android.material.internal.a aVar = collapsingToolbarLayout.collapsingTextHelper;
            float f = iD2;
            float fMin = Math.min(1.0f, scrimVisibleHeightTrigger / f);
            aVar.e = fMin;
            aVar.f = androidx.appcompat.graphics.drawable.a.a(1.0f, fMin, 0.5f, fMin);
            com.google.android.material.internal.a aVar2 = collapsingToolbarLayout.collapsingTextHelper;
            aVar2.g = collapsingToolbarLayout.currentOffset + iD2;
            aVar2.n(Math.abs(i) / f);
        }
    }

    public CollapsingToolbarLayout(@NonNull Context context) {
        this(context, null);
    }

    @NonNull
    public static g getViewOffsetHelper(@NonNull View view) {
        g gVar = (g) view.getTag(2131368400);
        if (gVar != null) {
            return gVar;
        }
        g gVar2 = new g(view);
        view.setTag(2131368400, gVar2);
        return gVar2;
    }

    public final void a() {
        View view;
        if (this.a) {
            ViewGroup viewGroup = null;
            this.c = null;
            this.d = null;
            int i = this.b;
            if (i != -1) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(i);
                this.c = viewGroup2;
                if (viewGroup2 != null) {
                    ViewParent parent = viewGroup2.getParent();
                    while (true) {
                        if (parent == this) {
                            view = viewGroup2;
                            break;
                        } else {
                            if (parent == null) {
                                break;
                            }
                            if (parent instanceof View) {
                                view = (View) parent;
                            }
                            parent = parent.getParent();
                            view = view;
                        }
                    }
                    this.d = view;
                }
            }
            if (this.c == null) {
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = getChildAt(i2);
                    if ((childAt instanceof Toolbar) || (childAt instanceof android.widget.Toolbar)) {
                        viewGroup = (ViewGroup) childAt;
                        break;
                    }
                }
                this.c = viewGroup;
            }
            b();
            this.a = false;
        }
    }

    public final void b() {
        View view;
        if (!this.k && (view = this.e) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.e);
            }
        }
        if (!this.k || this.c == null) {
            return;
        }
        if (this.e == null) {
            this.e = new View(getContext());
        }
        if (this.e.getParent() == null) {
            this.c.addView(this.e, -1, -1);
        }
    }

    public final void c(int i, int i2, int i3, int i4, boolean z) {
        View view;
        int iA;
        int iB;
        int iA2;
        if (!this.k || (view = this.e) == null) {
            return;
        }
        WeakHashMap weakHashMap = ViewCompat.a;
        int iA3 = 0;
        boolean z2 = ViewCompat.g.b(view) && this.e.getVisibility() == 0;
        this.l = z2;
        if (z2 || z) {
            boolean z3 = ViewCompat.e.d(this) == 1;
            View view2 = this.d;
            if (view2 == null) {
                view2 = this.c;
            }
            int maxOffsetForPinChild = getMaxOffsetForPinChild(view2);
            View view3 = this.e;
            Rect rect = this.j;
            com.google.android.material.internal.b.a(this, view3, rect);
            Toolbar toolbar = this.c;
            if (toolbar instanceof Toolbar) {
                Toolbar toolbar2 = toolbar;
                iA3 = toolbar2.getTitleMarginStart();
                iB = toolbar2.getTitleMarginEnd();
                iA2 = toolbar2.getTitleMarginTop();
                iA = toolbar2.getTitleMarginBottom();
            } else if (Build.VERSION.SDK_INT < 24 || !(toolbar instanceof android.widget.Toolbar)) {
                iA = 0;
                iB = 0;
                iA2 = 0;
            } else {
                android.widget.Toolbar toolbar3 = (android.widget.Toolbar) toolbar;
                iA3 = com.aliexpress.framework.pojo.a.a(toolbar3);
                iB = o.b(toolbar3);
                iA2 = p.a(toolbar3);
                iA = q.a(toolbar3);
            }
            com.google.android.material.internal.a aVar = this.collapsingTextHelper;
            int i5 = rect.left + (z3 ? iB : iA3);
            int i6 = rect.top + maxOffsetForPinChild + iA2;
            int i7 = rect.right;
            if (!z3) {
                iA3 = iB;
            }
            int i8 = i7 - iA3;
            int i9 = (rect.bottom + maxOffsetForPinChild) - iA;
            Rect rect2 = aVar.i;
            if (rect2.left != i5 || rect2.top != i6 || rect2.right != i8 || rect2.bottom != i9) {
                rect2.set(i5, i6, i8, i9);
                aVar.J = true;
                aVar.h();
            }
            com.google.android.material.internal.a aVar2 = this.collapsingTextHelper;
            int i10 = z3 ? this.h : this.f;
            int i11 = rect.top + this.g;
            int i12 = (i3 - i) - (z3 ? this.f : this.h);
            int i13 = (i4 - i2) - this.i;
            Rect rect3 = aVar2.h;
            if (rect3.left != i10 || rect3.top != i11 || rect3.right != i12 || rect3.bottom != i13) {
                rect3.set(i10, i11, i12, i13);
                aVar2.J = true;
                aVar2.h();
            }
            this.collapsingTextHelper.i(z);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public final void d() {
        CharSequence title;
        if (this.c != null && this.k && TextUtils.isEmpty(this.collapsingTextHelper.B)) {
            Toolbar toolbar = this.c;
            if (toolbar instanceof Toolbar) {
                title = toolbar.getTitle();
            } else {
                title = toolbar instanceof android.widget.Toolbar ? ((android.widget.Toolbar) toolbar).getTitle() : null;
            }
            setTitle(title);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        a();
        if (this.c == null && (drawable = this.m) != null && this.n > 0) {
            drawable.mutate().setAlpha(this.n);
            this.m.draw(canvas);
        }
        if (this.k && this.l) {
            if (this.c == null || this.m == null || this.n <= 0 || this.t != 1) {
                this.collapsingTextHelper.e(canvas);
            } else {
                com.google.android.material.internal.a aVar = this.collapsingTextHelper;
                if (aVar.c < aVar.f) {
                    int iSave = canvas.save();
                    canvas.clipRect(this.m.getBounds(), Region.Op.DIFFERENCE);
                    this.collapsingTextHelper.e(canvas);
                    canvas.restoreToCount(iSave);
                } else {
                    this.collapsingTextHelper.e(canvas);
                }
            }
        }
        if (this.statusBarScrim == null || this.n <= 0) {
            return;
        }
        WindowInsetsCompat windowInsetsCompat = this.lastInsets;
        int iD = windowInsetsCompat != null ? windowInsetsCompat.d() : 0;
        if (iD > 0) {
            this.statusBarScrim.setBounds(0, -this.currentOffset, getWidth(), iD - this.currentOffset);
            this.statusBarScrim.mutate().setAlpha(this.n);
            this.statusBarScrim.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        View view2;
        Drawable drawable = this.m;
        if (drawable == null || this.n <= 0 || ((view2 = this.d) == null || view2 == this ? view != this.c : view != view2)) {
            z = false;
        } else {
            int width = getWidth();
            int height = getHeight();
            if (this.t == 1 && view != null && this.k) {
                height = view.getBottom();
            }
            drawable.setBounds(0, 0, width, height);
            this.m.mutate().setAlpha(this.n);
            this.m.draw(canvas);
            z = true;
        }
        return super.drawChild(canvas, view, j) || z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        ColorStateList colorStateList;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.statusBarScrim;
        boolean z = false;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.m;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        com.google.android.material.internal.a aVar = this.collapsingTextHelper;
        if (aVar != null) {
            aVar.I = drawableState;
            ColorStateList colorStateList2 = aVar.p;
            if ((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = aVar.o) != null && colorStateList.isStateful())) {
                aVar.i(false);
                z = true;
            }
            state |= z;
        }
        if (state) {
            invalidate();
        }
    }

    public int getCollapsedTitleGravity() {
        return this.collapsingTextHelper.l;
    }

    @NonNull
    public Typeface getCollapsedTitleTypeface() {
        Typeface typeface = this.collapsingTextHelper.w;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    @Nullable
    public Drawable getContentScrim() {
        return this.m;
    }

    public int getExpandedTitleGravity() {
        return this.collapsingTextHelper.k;
    }

    public int getExpandedTitleMarginBottom() {
        return this.i;
    }

    public int getExpandedTitleMarginEnd() {
        return this.h;
    }

    public int getExpandedTitleMarginStart() {
        return this.f;
    }

    public int getExpandedTitleMarginTop() {
        return this.g;
    }

    @NonNull
    public Typeface getExpandedTitleTypeface() {
        Typeface typeface = this.collapsingTextHelper.x;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int getHyphenationFrequency() {
        return this.collapsingTextHelper.g0;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int getLineCount() {
        StaticLayout staticLayout = this.collapsingTextHelper.Y;
        if (staticLayout != null) {
            return staticLayout.getLineCount();
        }
        return 0;
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public float getLineSpacingAdd() {
        return this.collapsingTextHelper.Y.getSpacingAdd();
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public float getLineSpacingMultiplier() {
        return this.collapsingTextHelper.Y.getSpacingMultiplier();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int getMaxLines() {
        return this.collapsingTextHelper.d0;
    }

    public final int getMaxOffsetForPinChild(@NonNull View view) {
        return ((getHeight() - getViewOffsetHelper(view).b) - view.getHeight()) - ((FrameLayout.LayoutParams) ((LayoutParams) view.getLayoutParams())).bottomMargin;
    }

    public int getScrimAlpha() {
        return this.n;
    }

    public long getScrimAnimationDuration() {
        return this.q;
    }

    public int getScrimVisibleHeightTrigger() {
        int i = this.r;
        if (i >= 0) {
            return i + this.u + this.w;
        }
        WindowInsetsCompat windowInsetsCompat = this.lastInsets;
        int iD = windowInsetsCompat != null ? windowInsetsCompat.d() : 0;
        WeakHashMap weakHashMap = ViewCompat.a;
        int iD2 = ViewCompat.d.d(this);
        return iD2 > 0 ? Math.min((iD2 * 2) + iD, getHeight()) : getHeight() / 3;
    }

    @Nullable
    public Drawable getStatusBarScrim() {
        return this.statusBarScrim;
    }

    @Nullable
    public CharSequence getTitle() {
        if (this.k) {
            return this.collapsingTextHelper.B;
        }
        return null;
    }

    public int getTitleCollapseMode() {
        return this.t;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean isExtraMultilineHeightEnabled() {
        return this.x;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean isForceApplySystemWindowInsetTop() {
        return this.v;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean isRtlTextDirectionHeuristicsEnabled() {
        return this.collapsingTextHelper.E;
    }

    public boolean isTitleEnabled() {
        return this.k;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            if (this.t == 1) {
                appBarLayout.setLiftOnScroll(false);
            }
            WeakHashMap weakHashMap = ViewCompat.a;
            setFitsSystemWindows(ViewCompat.d.b(appBarLayout));
            if (this.s == null) {
                this.s = new b();
            }
            appBarLayout.addOnOffsetChangedListener((AppBarLayout.c) this.s);
            ViewCompat.h.c(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ViewParent parent = getParent();
        b bVar = this.s;
        if (bVar != null && (parent instanceof AppBarLayout)) {
            ((AppBarLayout) parent).removeOnOffsetChangedListener((AppBarLayout.c) bVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        WindowInsetsCompat windowInsetsCompat = this.lastInsets;
        if (windowInsetsCompat != null) {
            int iD = windowInsetsCompat.d();
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                WeakHashMap weakHashMap = ViewCompat.a;
                if (!ViewCompat.d.b(childAt) && childAt.getTop() < iD) {
                    ViewCompat.j(iD, childAt);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            g viewOffsetHelper = getViewOffsetHelper(getChildAt(i6));
            View view = viewOffsetHelper.a;
            viewOffsetHelper.b = view.getTop();
            viewOffsetHelper.c = view.getLeft();
        }
        c(i, i2, i3, i4, false);
        d();
        updateScrimVisibility();
        int childCount3 = getChildCount();
        for (int i7 = 0; i7 < childCount3; i7++) {
            getViewOffsetHelper(getChildAt(i7)).a();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        CollapsingToolbarLayout collapsingToolbarLayout;
        int measuredHeight;
        int measuredHeight2;
        a();
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        WindowInsetsCompat windowInsetsCompat = this.lastInsets;
        int iD = windowInsetsCompat != null ? windowInsetsCompat.d() : 0;
        if ((mode == 0 || this.v) && iD > 0) {
            this.u = iD;
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + iD, 1073741824));
        }
        if (!this.x || this.collapsingTextHelper.d0 <= 1) {
            collapsingToolbarLayout = this;
        } else {
            d();
            collapsingToolbarLayout = this;
            collapsingToolbarLayout.c(0, 0, getMeasuredWidth(), getMeasuredHeight(), true);
            StaticLayout staticLayout = collapsingToolbarLayout.collapsingTextHelper.Y;
            int lineCount = staticLayout != null ? staticLayout.getLineCount() : 0;
            if (lineCount > 1) {
                com.google.android.material.internal.a aVar = collapsingToolbarLayout.collapsingTextHelper;
                TextPaint textPaint = aVar.L;
                textPaint.setTextSize(aVar.m);
                textPaint.setTypeface(aVar.x);
                textPaint.setLetterSpacing(aVar.X);
                collapsingToolbarLayout.w = (lineCount - 1) * Math.round(textPaint.descent() + (-textPaint.ascent()));
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + collapsingToolbarLayout.w, 1073741824));
            }
        }
        ViewGroup viewGroup = collapsingToolbarLayout.c;
        if (viewGroup != null) {
            View view = collapsingToolbarLayout.d;
            if (view == null || view == collapsingToolbarLayout) {
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    measuredHeight = viewGroup.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                } else {
                    measuredHeight = viewGroup.getMeasuredHeight();
                }
                setMinimumHeight(measuredHeight);
                return;
            }
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                measuredHeight2 = view.getMeasuredHeight() + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
            } else {
                measuredHeight2 = view.getMeasuredHeight();
            }
            setMinimumHeight(measuredHeight2);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Drawable drawable = this.m;
        if (drawable != null) {
            ViewGroup viewGroup = this.c;
            if (this.t == 1 && viewGroup != null && this.k) {
                i2 = viewGroup.getBottom();
            }
            drawable.setBounds(0, 0, i, i2);
        }
    }

    public WindowInsetsCompat onWindowInsetChanged(@NonNull WindowInsetsCompat windowInsetsCompat) {
        WeakHashMap weakHashMap = ViewCompat.a;
        WindowInsetsCompat windowInsetsCompat2 = ViewCompat.d.b(this) ? windowInsetsCompat : null;
        if (!androidx.core.util.b.a(this.lastInsets, windowInsetsCompat2)) {
            this.lastInsets = windowInsetsCompat2;
            requestLayout();
        }
        return windowInsetsCompat.a.c();
    }

    public void setCollapsedTitleGravity(int i) {
        this.collapsingTextHelper.l(i);
    }

    public void setCollapsedTitleTextAppearance(@StyleRes int i) {
        this.collapsingTextHelper.j(i);
    }

    public void setCollapsedTitleTextColor(@ColorInt int i) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapsedTitleTypeface(@Nullable Typeface typeface) {
        com.google.android.material.internal.a aVar = this.collapsingTextHelper;
        lj1.a aVar2 = aVar.A;
        if (aVar2 != null) {
            aVar2.c = true;
        }
        if (aVar.w != typeface) {
            aVar.w = typeface;
            aVar.i(false);
        }
    }

    public void setContentScrim(@Nullable Drawable drawable) {
        Drawable drawable2 = this.m;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.m = drawableMutate;
            if (drawableMutate != null) {
                int width = getWidth();
                int height = getHeight();
                ViewGroup viewGroup = this.c;
                if (this.t == 1 && viewGroup != null && this.k) {
                    height = viewGroup.getBottom();
                }
                drawableMutate.setBounds(0, 0, width, height);
                this.m.setCallback(this);
                this.m.setAlpha(this.n);
            }
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.d.k(this);
        }
    }

    public void setContentScrimColor(@ColorInt int i) {
        setContentScrim(new ColorDrawable(i));
    }

    public void setContentScrimResource(@DrawableRes int i) {
        setContentScrim(ContextCompat.c.b(getContext(), i));
    }

    public void setExpandedTitleColor(@ColorInt int i) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setExpandedTitleGravity(int i) {
        com.google.android.material.internal.a aVar = this.collapsingTextHelper;
        if (aVar.k != i) {
            aVar.k = i;
            aVar.i(false);
        }
    }

    public void setExpandedTitleMargin(int i, int i2, int i3, int i4) {
        this.f = i;
        this.g = i2;
        this.h = i3;
        this.i = i4;
        requestLayout();
    }

    public void setExpandedTitleMarginBottom(int i) {
        this.i = i;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i) {
        this.h = i;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i) {
        this.f = i;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i) {
        this.g = i;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(@StyleRes int i) {
        this.collapsingTextHelper.m(i);
    }

    public void setExpandedTitleTextColor(@NonNull ColorStateList colorStateList) {
        com.google.android.material.internal.a aVar = this.collapsingTextHelper;
        if (aVar.o != colorStateList) {
            aVar.o = colorStateList;
            aVar.i(false);
        }
    }

    public void setExpandedTitleTypeface(@Nullable Typeface typeface) {
        com.google.android.material.internal.a aVar = this.collapsingTextHelper;
        lj1.a aVar2 = aVar.z;
        if (aVar2 != null) {
            aVar2.c = true;
        }
        if (aVar.x != typeface) {
            aVar.x = typeface;
            aVar.i(false);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setExtraMultilineHeightEnabled(boolean z) {
        this.x = z;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setForceApplySystemWindowInsetTop(boolean z) {
        this.v = z;
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setHyphenationFrequency(int i) {
        this.collapsingTextHelper.g0 = i;
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setLineSpacingAdd(float f) {
        this.collapsingTextHelper.e0 = f;
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setLineSpacingMultiplier(@FloatRange(from = 0.0d) float f) {
        this.collapsingTextHelper.f0 = f;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setMaxLines(int i) {
        com.google.android.material.internal.a aVar = this.collapsingTextHelper;
        if (i != aVar.d0) {
            aVar.d0 = i;
            Bitmap bitmap = aVar.F;
            if (bitmap != null) {
                bitmap.recycle();
                aVar.F = null;
            }
            aVar.i(false);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setRtlTextDirectionHeuristicsEnabled(boolean z) {
        this.collapsingTextHelper.E = z;
    }

    public void setScrimAlpha(int i) {
        ViewGroup viewGroup;
        if (i != this.n) {
            if (this.m != null && (viewGroup = this.c) != null) {
                WeakHashMap weakHashMap = ViewCompat.a;
                ViewCompat.d.k(viewGroup);
            }
            this.n = i;
            WeakHashMap weakHashMap2 = ViewCompat.a;
            ViewCompat.d.k(this);
        }
    }

    public void setScrimAnimationDuration(@IntRange(from = RemoteMessageConst.DEFAULT_SEND_TIME) long j) {
        this.q = j;
    }

    public void setScrimVisibleHeightTrigger(@IntRange(from = RemoteMessageConst.DEFAULT_SEND_TIME) int i) {
        if (this.r != i) {
            this.r = i;
            updateScrimVisibility();
        }
    }

    public void setScrimsShown(boolean z) {
        WeakHashMap weakHashMap = ViewCompat.a;
        setScrimsShown(z, ViewCompat.g.c(this) && !isInEditMode());
    }

    public void setStatusBarScrim(@Nullable Drawable drawable) {
        Drawable drawable2 = this.statusBarScrim;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.statusBarScrim = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.statusBarScrim.setState(getDrawableState());
                }
                Drawable drawable3 = this.statusBarScrim;
                WeakHashMap weakHashMap = ViewCompat.a;
                p1.a.c(drawable3, ViewCompat.e.d(this));
                this.statusBarScrim.setVisible(getVisibility() == 0, false);
                this.statusBarScrim.setCallback(this);
                this.statusBarScrim.setAlpha(this.n);
            }
            WeakHashMap weakHashMap2 = ViewCompat.a;
            ViewCompat.d.k(this);
        }
    }

    public void setStatusBarScrimColor(@ColorInt int i) {
        setStatusBarScrim(new ColorDrawable(i));
    }

    public void setStatusBarScrimResource(@DrawableRes int i) {
        setStatusBarScrim(ContextCompat.c.b(getContext(), i));
    }

    public void setTitle(@Nullable CharSequence charSequence) {
        com.google.android.material.internal.a aVar = this.collapsingTextHelper;
        if (charSequence == null || !TextUtils.equals(aVar.B, charSequence)) {
            aVar.B = charSequence;
            aVar.C = null;
            Bitmap bitmap = aVar.F;
            if (bitmap != null) {
                bitmap.recycle();
                aVar.F = null;
            }
            aVar.i(false);
        }
        setContentDescription(getTitle());
    }

    public void setTitleCollapseMode(int i) {
        this.t = i;
        boolean z = i == 1;
        this.collapsingTextHelper.d = z;
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            if (this.t == 1) {
                appBarLayout.setLiftOnScroll(false);
            }
        }
        if (z && this.m == null) {
            float dimension = getResources().getDimension(2131165531);
            ij1.a aVar = this.elevationOverlayProvider;
            setContentScrimColor(aVar.a(dimension, aVar.c));
        }
    }

    public void setTitleEnabled(boolean z) {
        if (z != this.k) {
            this.k = z;
            setContentDescription(getTitle());
            b();
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.statusBarScrim;
        if (drawable != null && drawable.isVisible() != z) {
            this.statusBarScrim.setVisible(z, false);
        }
        Drawable drawable2 = this.m;
        if (drawable2 == null || drawable2.isVisible() == z) {
            return;
        }
        this.m.setVisible(z, false);
    }

    public final void updateScrimVisibility() {
        if (this.m == null && this.statusBarScrim == null) {
            return;
        }
        setScrimsShown(getHeight() + this.currentOffset < getScrimVisibleHeightTrigger());
    }

    @Override // android.view.View
    public boolean verifyDrawable(@NonNull Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.m || drawable == this.statusBarScrim;
    }

    public CollapsingToolbarLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 2130968939);
    }

    public void setCollapsedTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.collapsingTextHelper.k(colorStateList);
    }

    public CollapsingToolbarLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        int i2;
        super(qj1.a.a(context, attributeSet, i, 2131952860), attributeSet, i);
        this.a = true;
        this.j = new Rect();
        this.r = -1;
        this.u = 0;
        this.w = 0;
        Context context2 = getContext();
        com.google.android.material.internal.a aVar = new com.google.android.material.internal.a(this);
        this.collapsingTextHelper = aVar;
        aVar.N = aj1.a.e;
        aVar.i(false);
        aVar.E = false;
        this.elevationOverlayProvider = new ij1.a(context2);
        int[] iArr = com.aliexpress.app.d.Z;
        n.a(context2, attributeSet, i, 2131952860);
        n.b(context2, attributeSet, iArr, i, 2131952860, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i, 2131952860);
        int i3 = typedArrayObtainStyledAttributes.getInt(3, 8388691);
        if (aVar.k != i3) {
            aVar.k = i3;
            aVar.i(false);
        }
        aVar.l(typedArrayObtainStyledAttributes.getInt(0, 8388627));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        this.i = dimensionPixelSize;
        this.h = dimensionPixelSize;
        this.g = dimensionPixelSize;
        this.f = dimensionPixelSize;
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.h = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(8)) {
            this.g = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            this.i = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
        }
        this.k = typedArrayObtainStyledAttributes.getBoolean(18, true);
        setTitle(typedArrayObtainStyledAttributes.getText(16));
        aVar.m(2131952522);
        aVar.j(2131952496);
        if (typedArrayObtainStyledAttributes.hasValue(9)) {
            aVar.m(typedArrayObtainStyledAttributes.getResourceId(9, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            aVar.j(typedArrayObtainStyledAttributes.getResourceId(1, 0));
        }
        this.r = typedArrayObtainStyledAttributes.getDimensionPixelSize(14, -1);
        if (typedArrayObtainStyledAttributes.hasValue(12) && (i2 = typedArrayObtainStyledAttributes.getInt(12, 1)) != aVar.d0) {
            aVar.d0 = i2;
            Bitmap bitmap = aVar.F;
            if (bitmap != null) {
                bitmap.recycle();
                aVar.F = null;
            }
            aVar.i(false);
        }
        this.q = typedArrayObtainStyledAttributes.getInt(13, 600);
        setContentScrim(typedArrayObtainStyledAttributes.getDrawable(2));
        setStatusBarScrim(typedArrayObtainStyledAttributes.getDrawable(15));
        setTitleCollapseMode(typedArrayObtainStyledAttributes.getInt(17, 0));
        this.b = typedArrayObtainStyledAttributes.getResourceId(19, -1);
        this.v = typedArrayObtainStyledAttributes.getBoolean(11, false);
        this.x = typedArrayObtainStyledAttributes.getBoolean(10, false);
        typedArrayObtainStyledAttributes.recycle();
        setWillNotDraw(false);
        a aVar2 = new a();
        WeakHashMap weakHashMap = ViewCompat.a;
        ViewCompat.i.u(this, aVar2);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        LayoutParams layoutParams = new LayoutParams(-1, -1);
        layoutParams.a = 0;
        layoutParams.b = 0.5f;
        return layoutParams;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        LayoutParams layoutParams2 = new LayoutParams(layoutParams);
        layoutParams2.a = 0;
        layoutParams2.b = 0.5f;
        return layoutParams2;
    }

    public void setScrimsShown(boolean z, boolean z2) {
        if (this.o != z) {
            if (z2) {
                int i = z ? 255 : 0;
                a();
                ValueAnimator valueAnimator = this.p;
                if (valueAnimator == null) {
                    ValueAnimator valueAnimator2 = new ValueAnimator();
                    this.p = valueAnimator2;
                    valueAnimator2.setDuration(this.q);
                    this.p.setInterpolator(i > this.n ? aj1.a.c : aj1.a.d);
                    this.p.addUpdateListener(new f(this));
                } else if (valueAnimator.isRunning()) {
                    this.p.cancel();
                }
                this.p.setIntValues(this.n, i);
                this.p.start();
            } else {
                setScrimAlpha(z ? 255 : 0);
            }
            this.o = z;
        }
    }
}
