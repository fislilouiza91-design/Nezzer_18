package com.google.android.material.snackbar;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.j;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.u1;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.measurement.internal.r8;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.internal.n;
import com.google.android.material.internal.s;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {

    @NonNull
    public final ViewGroup a;
    public final Context b;

    @NonNull
    public final SnackbarBaseLayout c;

    @NonNull
    public final SnackbarContentLayout d;
    public int e;

    @Nullable
    public final Rect g;
    public int h;
    public int i;
    public int j;
    public int k;

    @Nullable
    public final AccessibilityManager l;
    public static final int[] o = {2130970267};

    @NonNull
    public static final Handler n = new Handler(Looper.getMainLooper(), new a());

    @RequiresApi(29)
    public final b f = new b();

    @NonNull
    public final c m = new c();

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public @interface AnimationMode {
    }

    public static class Behavior extends SwipeDismissBehavior<View> {

        @NonNull
        public final d i;

        public Behavior() {
            d dVar = new d();
            this.f = Math.min(Math.max(BitmapDescriptorFactory.HUE_RED, 0.1f), 1.0f);
            this.g = Math.min(Math.max(BitmapDescriptorFactory.HUE_RED, 0.6f), 1.0f);
            this.d = 0;
            this.i = dVar;
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public final boolean g(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull MotionEvent motionEvent) {
            d dVar = this.i;
            dVar.getClass();
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    i.b().e(dVar.a);
                }
            } else if (coordinatorLayout.isPointInChildBounds(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                i.b().d(dVar.a);
            }
            return super.g(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public final boolean y(View view) {
            this.i.getClass();
            return view instanceof SnackbarBaseLayout;
        }
    }

    @IntRange(from = 1)
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public @interface Duration {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static class SnackbarBaseLayout extends FrameLayout {
        public static final a h = new a();
        public f a;
        public e b;
        public int c;
        public final float d;
        public final float e;
        public ColorStateList f;
        public PorterDuff.Mode g;

        public static class a implements View.OnTouchListener {
            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        public SnackbarBaseLayout(@NonNull Context context) {
            this(context, null);
        }

        public float getActionTextColorAlpha() {
            return this.e;
        }

        public int getAnimationMode() {
            return this.c;
        }

        public float getBackgroundOverlayColorAlpha() {
            return this.d;
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onAttachedToWindow() {
            super.onAttachedToWindow();
            e eVar = this.b;
            if (eVar != null) {
                com.google.android.material.snackbar.f fVar = (com.google.android.material.snackbar.f) eVar;
                if (Build.VERSION.SDK_INT >= 29) {
                    BaseTransientBottomBar baseTransientBottomBar = fVar.a;
                    WindowInsets windowInsetsC = f6.h.c(baseTransientBottomBar.c);
                    if (windowInsetsC != null) {
                        baseTransientBottomBar.k = j.a(u1.a(windowInsetsC));
                        baseTransientBottomBar.f();
                    }
                }
            }
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.h.c(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onDetachedFromWindow() {
            boolean z;
            super.onDetachedFromWindow();
            e eVar = this.b;
            if (eVar != null) {
                com.google.android.material.snackbar.f fVar = (com.google.android.material.snackbar.f) eVar;
                BaseTransientBottomBar baseTransientBottomBar = fVar.a;
                i iVarB = i.b();
                c cVar = baseTransientBottomBar.m;
                synchronized (iVarB.a) {
                    z = true;
                    if (!iVarB.c(cVar)) {
                        i.c cVar2 = iVarB.d;
                        if (!(cVar2 != null && cVar2.a.get() == cVar)) {
                            z = false;
                        }
                    }
                }
                if (z) {
                    BaseTransientBottomBar.n.post(new r8(fVar, 1));
                }
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            f fVar = this.a;
            if (fVar != null) {
                BaseTransientBottomBar baseTransientBottomBar = ((g) fVar).a;
                baseTransientBottomBar.c.setOnLayoutChangeListener(null);
                baseTransientBottomBar.e();
            }
        }

        public void setAnimationMode(int i) {
            this.c = i;
        }

        @Override // android.view.View
        public void setBackground(@Nullable Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(@Nullable Drawable drawable) {
            if (drawable != null && this.f != null) {
                drawable = p1.a.d(drawable.mutate());
                p1.a.b.h(drawable, this.f);
                p1.a.b.i(drawable, this.g);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
            this.f = colorStateList;
            if (getBackground() != null) {
                Drawable drawableD = p1.a.d(getBackground().mutate());
                p1.a.b.h(drawableD, colorStateList);
                p1.a.b.i(drawableD, this.g);
                if (drawableD != getBackground()) {
                    super.setBackgroundDrawable(drawableD);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
            this.g = mode;
            if (getBackground() != null) {
                Drawable drawableD = p1.a.d(getBackground().mutate());
                p1.a.b.i(drawableD, mode);
                if (drawableD != getBackground()) {
                    super.setBackgroundDrawable(drawableD);
                }
            }
        }

        public void setOnAttachStateChangeListener(e eVar) {
            this.b = eVar;
        }

        @Override // android.view.View
        public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : h);
            super.setOnClickListener(onClickListener);
        }

        public void setOnLayoutChangeListener(f fVar) {
            this.a = fVar;
        }

        public SnackbarBaseLayout(@NonNull Context context, AttributeSet attributeSet) {
            Drawable drawableD;
            super(qj1.a.a(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.s3);
            if (typedArrayObtainStyledAttributes.hasValue(6)) {
                float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
                WeakHashMap weakHashMap = ViewCompat.a;
                ViewCompat.i.s(this, dimensionPixelSize);
            }
            this.c = typedArrayObtainStyledAttributes.getInt(2, 0);
            this.d = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
            setBackgroundTintList(lj1.c.a(context2, typedArrayObtainStyledAttributes, 4));
            setBackgroundTintMode(s.e(typedArrayObtainStyledAttributes.getInt(5, -1), PorterDuff.Mode.SRC_IN));
            this.e = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
            typedArrayObtainStyledAttributes.recycle();
            setOnTouchListener(h);
            setFocusable(true);
            if (getBackground() == null) {
                float dimension = getResources().getDimension(2131166214);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(dimension);
                gradientDrawable.setColor(fj1.a.e(getBackgroundOverlayColorAlpha(), fj1.a.b(2130968962, this), fj1.a.b(2130968954, this)));
                if (this.f != null) {
                    drawableD = p1.a.d(gradientDrawable);
                    p1.a.b.h(drawableD, this.f);
                } else {
                    drawableD = p1.a.d(gradientDrawable);
                }
                WeakHashMap weakHashMap2 = ViewCompat.a;
                ViewCompat.d.q(this, drawableD);
            }
        }
    }

    public static class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(@NonNull Message message) {
            List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
            int i = message.what;
            if (i == 0) {
                BaseTransientBottomBar baseTransientBottomBar = (BaseTransientBottomBar) message.obj;
                baseTransientBottomBar.getClass();
                com.google.android.material.snackbar.f fVar = new com.google.android.material.snackbar.f(baseTransientBottomBar);
                SnackbarBaseLayout snackbarBaseLayout = baseTransientBottomBar.c;
                snackbarBaseLayout.setOnAttachStateChangeListener(fVar);
                if (snackbarBaseLayout.getParent() == null) {
                    CoordinatorLayout.d layoutParams = snackbarBaseLayout.getLayoutParams();
                    if (layoutParams instanceof CoordinatorLayout.d) {
                        CoordinatorLayout.d dVar = layoutParams;
                        Behavior behavior = new Behavior();
                        d dVar2 = behavior.i;
                        dVar2.getClass();
                        dVar2.a = baseTransientBottomBar.m;
                        behavior.b = new h(baseTransientBottomBar);
                        dVar.b(behavior);
                        dVar.g = 80;
                    }
                    baseTransientBottomBar.f();
                    snackbarBaseLayout.setVisibility(4);
                    baseTransientBottomBar.a.addView(snackbarBaseLayout);
                }
                WeakHashMap weakHashMap = ViewCompat.a;
                if (ViewCompat.g.c(snackbarBaseLayout)) {
                    baseTransientBottomBar.e();
                    return true;
                }
                snackbarBaseLayout.setOnLayoutChangeListener(new g(baseTransientBottomBar));
                return true;
            }
            if (i != 1) {
                return false;
            }
            BaseTransientBottomBar baseTransientBottomBar2 = (BaseTransientBottomBar) message.obj;
            int i2 = message.arg1;
            AccessibilityManager accessibilityManager = baseTransientBottomBar2.l;
            if (accessibilityManager == null || ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) != null && enabledAccessibilityServiceList.isEmpty())) {
                SnackbarBaseLayout snackbarBaseLayout2 = baseTransientBottomBar2.c;
                if (snackbarBaseLayout2.getVisibility() == 0) {
                    if (snackbarBaseLayout2.getAnimationMode() == 1) {
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, BitmapDescriptorFactory.HUE_RED);
                        valueAnimatorOfFloat.setInterpolator(aj1.a.a);
                        valueAnimatorOfFloat.addUpdateListener(new com.google.android.material.snackbar.b(baseTransientBottomBar2));
                        valueAnimatorOfFloat.setDuration(75L);
                        valueAnimatorOfFloat.addListener(new pj1.b(baseTransientBottomBar2, i2));
                        valueAnimatorOfFloat.start();
                        return true;
                    }
                    ValueAnimator valueAnimator = new ValueAnimator();
                    int height = snackbarBaseLayout2.getHeight();
                    ViewGroup.LayoutParams layoutParams2 = snackbarBaseLayout2.getLayoutParams();
                    if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                        height += ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                    }
                    valueAnimator.setIntValues(0, height);
                    valueAnimator.setInterpolator(aj1.a.b);
                    valueAnimator.setDuration(250L);
                    valueAnimator.addListener(new pj1.d(baseTransientBottomBar2, i2));
                    valueAnimator.addUpdateListener(new com.google.android.material.snackbar.e(baseTransientBottomBar2));
                    valueAnimator.start();
                    return true;
                }
            }
            baseTransientBottomBar2.c();
            return true;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Context context;
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            if (baseTransientBottomBar.c == null || (context = baseTransientBottomBar.b) == null) {
                return;
            }
            WindowManager windowManager = (WindowManager) context.getSystemService(AKPopConfig.ATTACH_MODE_WINDOW);
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
            int i = displayMetrics.heightPixels;
            int[] iArr = new int[2];
            SnackbarBaseLayout snackbarBaseLayout = baseTransientBottomBar.c;
            snackbarBaseLayout.getLocationOnScreen(iArr);
            int height = (i - (snackbarBaseLayout.getHeight() + iArr[1])) + ((int) baseTransientBottomBar.c.getTranslationY());
            if (height >= baseTransientBottomBar.k) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = baseTransientBottomBar.c.getLayoutParams();
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                Handler handler = BaseTransientBottomBar.n;
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = (baseTransientBottomBar.k - height) + marginLayoutParams.bottomMargin;
            baseTransientBottomBar.c.requestLayout();
        }
    }

    public class c implements i.b {
        public c() {
        }

        @Override // com.google.android.material.snackbar.i.b
        public final void a(int i) {
            Handler handler = BaseTransientBottomBar.n;
            handler.sendMessage(handler.obtainMessage(1, i, 0, BaseTransientBottomBar.this));
        }

        @Override // com.google.android.material.snackbar.i.b
        public final void show() {
            Handler handler = BaseTransientBottomBar.n;
            handler.sendMessage(handler.obtainMessage(0, BaseTransientBottomBar.this));
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static class d {
        public c a;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public interface e {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public interface f {
    }

    public BaseTransientBottomBar(@NonNull Context context, @NonNull ViewGroup viewGroup, @NonNull SnackbarContentLayout snackbarContentLayout, @NonNull SnackbarContentLayout snackbarContentLayout2) {
        if (snackbarContentLayout == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        }
        if (snackbarContentLayout2 == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
        this.a = viewGroup;
        this.d = snackbarContentLayout2;
        this.b = context;
        n.c(context, n.a, "Theme.AppCompat");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(o);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        SnackbarBaseLayout snackbarBaseLayout = (SnackbarBaseLayout) layoutInflaterFrom.inflate(resourceId != -1 ? 2131560161 : 2131559058, viewGroup, false);
        this.c = snackbarBaseLayout;
        snackbarContentLayout.updateActionTextColorAlphaIfNeeded(snackbarBaseLayout.getActionTextColorAlpha());
        snackbarBaseLayout.addView(snackbarContentLayout);
        ViewGroup.LayoutParams layoutParams = snackbarBaseLayout.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            this.g = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }
        WeakHashMap weakHashMap = ViewCompat.a;
        ViewCompat.g.f(snackbarBaseLayout, 1);
        ViewCompat.d.s(snackbarBaseLayout, 1);
        snackbarBaseLayout.setFitsSystemWindows(true);
        ViewCompat.i.u(snackbarBaseLayout, new pj1.e(this));
        ViewCompat.p(snackbarBaseLayout, new pj1.f(this));
        this.l = (AccessibilityManager) context.getSystemService("accessibility");
    }

    public void a() {
        b(3);
    }

    public final void b(int i) {
        i iVarB = i.b();
        c cVar = this.m;
        synchronized (iVarB.a) {
            try {
                if (iVarB.c(cVar)) {
                    iVarB.a(iVarB.c, i);
                } else {
                    i.c cVar2 = iVarB.d;
                    if (cVar2 != null && cVar2.a.get() == cVar) {
                        iVarB.a(iVarB.d, i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        i iVarB = i.b();
        c cVar = this.m;
        synchronized (iVarB.a) {
            try {
                if (iVarB.c(cVar)) {
                    iVarB.c = null;
                    i.c cVar2 = iVarB.d;
                    if (cVar2 != null && cVar2 != null) {
                        iVarB.c = cVar2;
                        iVarB.d = null;
                        i.b bVar = cVar2.a.get();
                        if (bVar != null) {
                            bVar.show();
                        } else {
                            iVarB.c = null;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ViewParent parent = this.c.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.c);
        }
    }

    public final void d() {
        i iVarB = i.b();
        c cVar = this.m;
        synchronized (iVarB.a) {
            try {
                if (iVarB.c(cVar)) {
                    iVarB.f(iVarB.c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        boolean z = true;
        AccessibilityManager accessibilityManager = this.l;
        if (accessibilityManager != null && ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) == null || !enabledAccessibilityServiceList.isEmpty())) {
            z = false;
        }
        SnackbarBaseLayout snackbarBaseLayout = this.c;
        if (z) {
            snackbarBaseLayout.post(new com.google.android.material.snackbar.a(this));
            return;
        }
        if (snackbarBaseLayout.getParent() != null) {
            snackbarBaseLayout.setVisibility(0);
        }
        d();
    }

    public final void f() {
        Rect rect;
        SnackbarBaseLayout snackbarBaseLayout = this.c;
        ViewGroup.LayoutParams layoutParams = snackbarBaseLayout.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (rect = this.g) == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = rect.bottom + this.h;
        marginLayoutParams.leftMargin = rect.left + this.i;
        marginLayoutParams.rightMargin = rect.right + this.j;
        snackbarBaseLayout.requestLayout();
        if (Build.VERSION.SDK_INT < 29 || this.k <= 0) {
            return;
        }
        CoordinatorLayout.d layoutParams2 = snackbarBaseLayout.getLayoutParams();
        if ((layoutParams2 instanceof CoordinatorLayout.d) && (layoutParams2.a instanceof SwipeDismissBehavior)) {
            b bVar = this.f;
            snackbarBaseLayout.removeCallbacks(bVar);
            snackbarBaseLayout.post(bVar);
        }
    }
}
