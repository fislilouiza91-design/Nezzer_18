package com.alibaba.felin.optional.bottomsheet;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Property;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import com.alibaba.fastjson.parser.JSONToken;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class BottomSheetLayout extends FrameLayout {
    public static final a G = new a(Float.class, "sheetTranslation");
    public int A;
    public int B;
    public float C;
    public float D;
    public float E;
    public State F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Runnable f10416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f10417b;
    public boolean bottomSheetOwnsTouch;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public State f10418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DecelerateInterpolator f10420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10421f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f10422g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public VelocityTracker f10423h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f10424i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f10425j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public hj.c f10426k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public hj.c f10427l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public hj.b f10428m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f10429n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f10430o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Animator f10431p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public f f10432q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public View f10433r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f10434s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f10435t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f10436u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f10437v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f10438w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f10439x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f10440y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f10441z;

    public enum State {
        HIDDEN,
        PREPARING,
        PEEKED,
        EXPANDED
    }

    public static class a extends Property<BottomSheetLayout, Float> {
        @Override // android.util.Property
        public final Float get(BottomSheetLayout bottomSheetLayout) {
            return Float.valueOf(bottomSheetLayout.f10422g);
        }

        @Override // android.util.Property
        public final void set(BottomSheetLayout bottomSheetLayout, Float f10) {
            bottomSheetLayout.setSheetTranslation(f10.floatValue());
        }
    }

    public class b extends g {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(@NonNull Animator animator) {
            if (this.f10451a) {
                return;
            }
            BottomSheetLayout.this.f10431p = null;
        }
    }

    public class c extends g {
        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(@NonNull Animator animator) {
            if (this.f10451a) {
                return;
            }
            BottomSheetLayout.this.f10431p = null;
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f10444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ hj.c f10445b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ hj.b f10446c;

        public d(View view, hj.c cVar, hj.b bVar) {
            this.f10444a = view;
            this.f10445b = cVar;
            this.f10446c = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            BottomSheetLayout.this.showWithSheetView(this.f10444a, this.f10445b, this.f10446c);
        }
    }

    public class e implements ViewTreeObserver.OnPreDrawListener {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                e eVar = e.this;
                if (BottomSheetLayout.this.getSheetView() != null) {
                    BottomSheetLayout.this.peekSheet();
                }
            }
        }

        public e() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            BottomSheetLayout bottomSheetLayout = BottomSheetLayout.this;
            bottomSheetLayout.getViewTreeObserver().removeOnPreDrawListener(this);
            bottomSheetLayout.post(new a());
            return true;
        }
    }

    public class f implements View.OnLayoutChangeListener {
        public f() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            int measuredHeight = view.getMeasuredHeight();
            BottomSheetLayout bottomSheetLayout = BottomSheetLayout.this;
            if (bottomSheetLayout.f10418c != State.HIDDEN && measuredHeight < bottomSheetLayout.f10435t) {
                bottomSheetLayout.setSheetTranslation(measuredHeight);
            }
            bottomSheetLayout.f10435t = measuredHeight;
            if (bottomSheetLayout.f10438w > 0 && bottomSheetLayout.f10438w != bottomSheetLayout.getHeight()) {
                if (bottomSheetLayout.f10418c == State.PEEKED) {
                    bottomSheetLayout.f10435t = (int) bottomSheetLayout.getPeekSheetTranslation();
                }
                bottomSheetLayout.setSheetTranslation(bottomSheetLayout.f10435t);
            }
            bottomSheetLayout.f10438w = bottomSheetLayout.getHeight();
        }
    }

    public class g extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f10451a;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f10451a = true;
        }
    }

    public class h extends hj.a {
    }

    public interface i {
    }

    public BottomSheetLayout(Context context) {
        super(context);
        this.f10417b = new Rect();
        this.f10418c = State.HIDDEN;
        this.f10419d = false;
        this.f10420e = new DecelerateInterpolator(1.6f);
        this.f10426k = new h();
        this.f10429n = true;
        this.f10430o = true;
        this.f10434s = true;
        this.f10439x = 0;
        this.f10440y = getResources().getBoolean(2131034116);
        this.f10441z = getResources().getDimensionPixelSize(2131165390);
        this.A = 0;
        this.B = 0;
        c();
    }

    public static boolean a(View view, float f10, float f11) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                View childAt = viewGroup.getChildAt(i10);
                int left = childAt.getLeft();
                int top = childAt.getTop();
                int right = childAt.getRight();
                int bottom = childAt.getBottom();
                float f12 = left;
                if (f10 > f12 && f10 < right) {
                    float f13 = top;
                    if (f11 > f13 && f11 < bottom && a(childAt, f10 - f12, f11 - f13)) {
                        return true;
                    }
                }
            }
        }
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        return view.canScrollVertically(-1);
    }

    private float getDefaultPeekTranslation() {
        if (getSheetView() == null || getSheetView().getHeight() == getHeight()) {
            return getHeight() * (this.f10440y ? 0.8f : 0.6f);
        }
        return getSheetView().getHeight();
    }

    public static boolean isTablet(Context context) {
        return context.getResources().getBoolean(2131034116);
    }

    public static int predictedDefaultWidth(Context context) {
        return isTablet(context) ? context.getResources().getDimensionPixelSize(2131165390) : context.getResources().getDisplayMetrics().widthPixels;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSheetLayerTypeIfEnabled(int i10) {
        if (this.f10430o) {
            View sheetView = getSheetView();
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            sheetView.setLayerType(i10, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSheetTranslation(float f10) {
        float f11;
        this.f10422g = f10;
        this.f10417b.set(0, 0, getWidth(), (int) (((double) getHeight()) - Math.ceil(f10)));
        View sheetView = getSheetView();
        float height = getHeight() - f10;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        sheetView.setTranslationY(height);
        if (this.f10427l != null || this.f10426k != null) {
            getMaxSheetTranslation();
            getPeekSheetTranslation();
            getContentView();
        }
        if (this.f10429n) {
            if (this.f10427l == null && this.f10426k == null) {
                f11 = 0.0f;
            } else {
                float maxSheetTranslation = getMaxSheetTranslation();
                getPeekSheetTranslation();
                getContentView();
                f11 = (f10 / maxSheetTranslation) * 0.7f;
            }
            this.f10433r.setAlpha(f11);
            this.f10433r.setVisibility(f11 <= 0.0f ? 4 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(State state) {
        this.f10418c = state;
    }

    @Override // android.view.ViewGroup
    public void addView(@NonNull View view) {
        if (getChildCount() > 0) {
            throw new IllegalArgumentException("You may not declare more then one child of bottom sheet. The sheet view must be added dynamically with showWithSheetView()");
        }
        setContentView(view);
    }

    public final void b(d dVar) {
        if (this.f10418c == State.HIDDEN) {
            this.f10416a = null;
            return;
        }
        this.f10416a = dVar;
        View sheetView = getSheetView();
        sheetView.removeOnLayoutChangeListener(this.f10432q);
        Animator animator = this.f10431p;
        if (animator != null) {
            animator.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, G, 0.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(this.f10420e);
        objectAnimatorOfFloat.addListener(new com.alibaba.felin.optional.bottomsheet.a(this, sheetView));
        objectAnimatorOfFloat.start();
        this.f10431p = objectAnimatorOfFloat;
        this.A = 0;
        this.B = this.f10439x;
    }

    public final void c() {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f10424i = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f10425j = viewConfiguration.getScaledTouchSlop();
        View view = new View(getContext());
        this.f10433r = view;
        view.setBackgroundColor(-16777216);
        this.f10433r.setAlpha(0.0f);
        this.f10433r.setVisibility(4);
        this.f10437v = 0.0f;
        setFocusableInTouchMode(true);
        Point point = new Point();
        ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getSize(point);
        int i10 = point.x;
        this.f10439x = i10;
        this.B = i10;
        if (this.f10441z == 0 && this.f10440y) {
            this.f10441z = (i10 * 2) / 3;
        }
    }

    public void dismissSheet() {
        b(null);
    }

    public void expandSheet() {
        Animator animator = this.f10431p;
        if (animator != null) {
            animator.cancel();
        }
        setSheetLayerTypeIfEnabled(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, G, Math.min(getHeight(), getSheetView().getHeight()));
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(this.f10420e);
        objectAnimatorOfFloat.addListener(new b());
        objectAnimatorOfFloat.start();
        this.f10431p = objectAnimatorOfFloat;
        setState(State.EXPANDED);
    }

    public View getContentView() {
        if (getChildCount() > 0) {
            return getChildAt(0);
        }
        return null;
    }

    public boolean getInterceptContentTouch() {
        return this.f10434s;
    }

    public float getMaxSheetTranslation() {
        return (getSheetView() == null || getSheetView().getHeight() == getHeight()) ? getHeight() - getPaddingTop() : getSheetView().getHeight();
    }

    public boolean getPeekOnDismiss() {
        return this.f10419d;
    }

    public float getPeekSheetTranslation() {
        float f10 = this.f10437v;
        return f10 == 0.0f ? getDefaultPeekTranslation() : f10;
    }

    public View getSheetView() {
        if (getChildCount() > 2) {
            return getChildAt(2);
        }
        return null;
    }

    public State getState() {
        return this.f10418c;
    }

    public boolean isSheetShowing() {
        return this.f10418c != State.HIDDEN;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f10423h = VelocityTracker.obtain();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f10423h.clear();
        Animator animator = this.f10431p;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0046  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@NonNull MotionEvent motionEvent) {
        boolean z10 = motionEvent.getActionMasked() == 0;
        if (z10) {
            this.f10436u = false;
        }
        if (this.f10434s) {
            this.f10436u = !z10 && isSheetShowing();
        } else {
            if (motionEvent.getY() > getHeight() - this.f10422g) {
                float x10 = motionEvent.getX();
                if (!this.f10440y || (x10 >= this.A && x10 <= this.B)) {
                    this.f10436u = !z10 && isSheetShowing();
                }
            }
            this.f10436u = false;
        }
        return this.f10436u;
    }

    @Override // android.view.View
    public boolean onKeyPreIme(int i10, @NonNull KeyEvent keyEvent) {
        if (i10 == 4 && isSheetShowing()) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                if (keyDispatcherState != null) {
                    keyDispatcherState.startTracking(keyEvent, this);
                }
                return true;
            }
            if (keyEvent.getAction() == 1) {
                KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                if (keyDispatcherState2 != null) {
                    keyDispatcherState2.handleUpEvent(keyEvent);
                }
                if (isSheetShowing() && keyEvent.isTracking() && !keyEvent.isCanceled()) {
                    if (this.f10418c == State.EXPANDED && this.f10419d) {
                        peekSheet();
                    } else {
                        dismissSheet();
                    }
                    return true;
                }
            }
        }
        return super.onKeyPreIme(i10, keyEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.f10417b.set(0, 0, getWidth(), (int) (((double) getHeight()) - Math.ceil(this.f10422g)));
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
    }

    /* JADX WARN: Code duplicated, block: B:91:0x01d8  */
    @Override // android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        boolean z10 = false;
        if (!isSheetShowing() || this.f10431p != null) {
            return false;
        }
        if (!this.f10436u) {
            return onInterceptTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            this.bottomSheetOwnsTouch = false;
            this.f10421f = false;
            this.C = motionEvent.getY();
            this.D = motionEvent.getX();
            this.E = this.f10422g;
            this.F = this.f10418c;
            this.f10423h.clear();
        }
        this.f10423h.addMovement(motionEvent);
        float maxSheetTranslation = getMaxSheetTranslation();
        float peekSheetTranslation = getPeekSheetTranslation();
        float y10 = this.C - motionEvent.getY();
        float x10 = this.D - motionEvent.getX();
        float x11 = 0.0f;
        if (!this.bottomSheetOwnsTouch && !this.f10421f) {
            this.bottomSheetOwnsTouch = Math.abs(y10) > this.f10425j;
            this.f10421f = Math.abs(x10) > this.f10425j;
            if (this.bottomSheetOwnsTouch) {
                if (this.f10418c == State.PEEKED) {
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.offsetLocation(0.0f, this.f10422g - getHeight());
                    motionEventObtain.setAction(3);
                    getSheetView().dispatchTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                this.f10421f = false;
                this.C = motionEvent.getY();
                this.D = motionEvent.getX();
                y10 = 0.0f;
            }
        }
        float fMin = this.E + y10;
        if (!this.bottomSheetOwnsTouch) {
            if (motionEvent.getY() >= getHeight() - this.f10422g) {
                float x12 = motionEvent.getX();
                if (this.f10440y && (x12 < this.A || x12 > this.B)) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            if (motionEvent.getAction() == 1 && z10 && this.f10434s) {
                dismissSheet();
                return true;
            }
            if (this.f10440y) {
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                x11 = getX() - this.A;
            }
            motionEvent.offsetLocation(x11, this.f10422g - getHeight());
            getSheetView().dispatchTouchEvent(motionEvent);
            return true;
        }
        boolean z11 = y10 < 0.0f;
        boolean zA = a(getSheetView(), motionEvent.getX(), (this.f10422g - getHeight()) + motionEvent.getY());
        State state = this.f10418c;
        State state2 = State.EXPANDED;
        if (state == state2 && z11 && !zA) {
            this.C = motionEvent.getY();
            this.E = this.f10422g;
            this.f10423h.clear();
            setState(State.PEEKED);
            setSheetLayerTypeIfEnabled(2);
            fMin = this.f10422g;
            MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
            motionEventObtain2.setAction(3);
            getSheetView().dispatchTouchEvent(motionEventObtain2);
            motionEventObtain2.recycle();
        }
        if (this.f10418c == State.PEEKED && fMin > maxSheetTranslation) {
            setSheetTranslation(maxSheetTranslation);
            fMin = Math.min(maxSheetTranslation, fMin);
            MotionEvent motionEventObtain3 = MotionEvent.obtain(motionEvent);
            motionEventObtain3.setAction(0);
            getSheetView().dispatchTouchEvent(motionEventObtain3);
            motionEventObtain3.recycle();
            setState(state2);
            setSheetLayerTypeIfEnabled(0);
        }
        if (this.f10418c == state2) {
            motionEvent.offsetLocation(0.0f, this.f10422g - getHeight());
            getSheetView().dispatchTouchEvent(motionEvent);
            return true;
        }
        if (fMin < peekSheetTranslation) {
            fMin = peekSheetTranslation - ((peekSheetTranslation - fMin) / 4.0f);
        }
        setSheetTranslation(fMin);
        if (motionEvent.getAction() == 3) {
            if (this.F == state2) {
                expandSheet();
            } else {
                peekSheet();
            }
        }
        if (motionEvent.getAction() == 1) {
            if (fMin < peekSheetTranslation) {
                dismissSheet();
                return true;
            }
            this.f10423h.computeCurrentVelocity(1000);
            float yVelocity = this.f10423h.getYVelocity();
            if (Math.abs(yVelocity) < this.f10424i) {
                if (this.f10422g > getHeight() / 2) {
                    expandSheet();
                    return true;
                }
                peekSheet();
                return true;
            }
            if (yVelocity < 0.0f) {
                expandSheet();
                return true;
            }
            peekSheet();
        }
        return true;
    }

    public void peekSheet() {
        Animator animator = this.f10431p;
        if (animator != null) {
            animator.cancel();
        }
        setSheetLayerTypeIfEnabled(2);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, G, getPeekSheetTranslation());
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(this.f10420e);
        objectAnimatorOfFloat.addListener(new c());
        objectAnimatorOfFloat.start();
        this.f10431p = objectAnimatorOfFloat;
        setState(State.PEEKED);
    }

    public void resetLayout() {
        this.f10440y = isTablet(getContext());
        this.f10441z = getResources().getDimensionPixelSize(2131165390);
        if (getSheetView() == null) {
            return;
        }
        Point point = new Point();
        ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getSize(point);
        int i10 = point.x;
        this.f10439x = i10;
        int i11 = point.y;
        this.B = i10;
        if (this.f10441z == 0 && this.f10440y) {
            this.f10441z = (i10 * 2) / 3;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getSheetView().getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(this.f10440y ? -2 : -1, -2, 1);
        }
        boolean z10 = this.f10440y;
        int i12 = z10 ? -2 : -1;
        layoutParams.width = i12;
        layoutParams.height = -2;
        if (z10 && i12 == -2) {
            if (layoutParams.gravity == -1) {
                layoutParams.gravity = 1;
            }
            int i13 = this.f10441z;
            layoutParams.width = i13;
            int i14 = this.f10439x;
            int i15 = (i14 - i13) / 2;
            this.A = i15;
            this.B = i14 - i15;
        }
        int i16 = (int) (i11 * (z10 ? 0.8f : 0.6f));
        setPeekSheetTranslation(i16);
        getSheetView().forceLayout();
        getSheetView().setMinimumHeight(i16);
    }

    public void setContentView(View view) {
        super.addView(view, -1, generateDefaultLayoutParams());
        super.addView(this.f10433r, -1, generateDefaultLayoutParams());
    }

    public void setDefaultViewTransformer(hj.c cVar) {
        this.f10426k = cVar;
    }

    public void setInterceptContentTouch(boolean z10) {
        this.f10434s = z10;
    }

    public void setOnSheetStateChangeListener(i iVar) {
    }

    public void setPeekOnDismiss(boolean z10) {
        this.f10419d = z10;
    }

    public void setPeekSheetTranslation(float f10) {
        this.f10437v = f10;
    }

    public void setShouldDimContentView(boolean z10) {
        this.f10429n = z10;
    }

    public void setUseHardwareLayerWhileAnimating(boolean z10) {
        this.f10430o = z10;
    }

    public boolean shouldDimContentView() {
        return this.f10429n;
    }

    public void showWithSheetView(View view) {
        showWithSheetView(view, null);
    }

    public void showWithSheetView(View view, hj.c cVar) {
        showWithSheetView(view, cVar, null);
    }

    public void showWithSheetView(View view, hj.c cVar, hj.b bVar) {
        if (this.f10418c != State.HIDDEN) {
            b(new d(view, cVar, bVar));
            return;
        }
        setState(State.PREPARING);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(this.f10440y ? -2 : -1, -2, 1);
        }
        if (this.f10440y && layoutParams.width == -2) {
            if (layoutParams.gravity == -1) {
                layoutParams.gravity = 1;
            }
            int i10 = this.f10441z;
            layoutParams.width = i10;
            int i11 = this.f10439x;
            int i12 = (i11 - i10) / 2;
            this.A = i12;
            this.B = i11 - i12;
        }
        super.addView(view, -1, layoutParams);
        this.f10422g = 0.0f;
        this.f10417b.set(0, 0, getWidth(), getHeight());
        View sheetView = getSheetView();
        float height = getHeight();
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        sheetView.setTranslationY(height);
        this.f10433r.setAlpha(0.0f);
        this.f10433r.setVisibility(4);
        this.f10427l = cVar;
        this.f10428m = bVar;
        getViewTreeObserver().addOnPreDrawListener(new e());
        this.f10435t = view.getMeasuredHeight();
        f fVar = new f();
        this.f10432q = fVar;
        view.addOnLayoutChangeListener(fVar);
    }

    @Override // android.view.ViewGroup
    public void addView(@NonNull View view, int i10) {
        addView(view);
    }

    @Override // android.view.ViewGroup
    public void addView(@NonNull View view, int i10, @NonNull ViewGroup.LayoutParams layoutParams) {
        addView(view);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(@NonNull View view, @NonNull ViewGroup.LayoutParams layoutParams) {
        addView(view);
    }

    @Override // android.view.ViewGroup
    public void addView(@NonNull View view, int i10, int i11) {
        addView(view);
    }

    public BottomSheetLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BottomSheetLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10417b = new Rect();
        this.f10418c = State.HIDDEN;
        this.f10419d = false;
        this.f10420e = new DecelerateInterpolator(1.6f);
        this.f10426k = new h();
        this.f10429n = true;
        this.f10430o = true;
        this.f10434s = true;
        this.f10439x = 0;
        this.f10440y = getResources().getBoolean(2131034116);
        this.f10441z = getResources().getDimensionPixelSize(2131165390);
        this.A = 0;
        this.B = 0;
        c();
    }

    @TargetApi(JSONToken.SET)
    public BottomSheetLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f10417b = new Rect();
        this.f10418c = State.HIDDEN;
        this.f10419d = false;
        this.f10420e = new DecelerateInterpolator(1.6f);
        this.f10426k = new h();
        this.f10429n = true;
        this.f10430o = true;
        this.f10434s = true;
        this.f10439x = 0;
        this.f10440y = getResources().getBoolean(2131034116);
        this.f10441z = getResources().getDimensionPixelSize(2131165390);
        this.A = 0;
        this.B = 0;
        c();
    }
}
