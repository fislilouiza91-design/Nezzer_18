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
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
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
    public Runnable f12525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f12526b;
    public boolean bottomSheetOwnsTouch;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public State f12527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f12528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DecelerateInterpolator f12529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12530f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f12531g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public VelocityTracker f12532h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f12533i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f12534j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public hj.c f12535k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public hj.c f12536l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public hj.b f12537m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f12538n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f12539o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Animator f12540p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public f f12541q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public View f12542r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f12543s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f12544t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f12545u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f12546v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f12547w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f12548x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f12549y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f12550z;

    public enum State {
        HIDDEN,
        PREPARING,
        PEEKED,
        EXPANDED
    }

    public static class a extends Property<BottomSheetLayout, Float> {
        @Override // android.util.Property
        public final Float get(BottomSheetLayout bottomSheetLayout) {
            return Float.valueOf(bottomSheetLayout.f12531g);
        }

        @Override // android.util.Property
        public final void set(BottomSheetLayout bottomSheetLayout, Float f12) {
            bottomSheetLayout.setSheetTranslation(f12.floatValue());
        }
    }

    public class b extends g {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(@NonNull Animator animator) {
            if (this.f12560a) {
                return;
            }
            BottomSheetLayout.this.f12540p = null;
        }
    }

    public class c extends g {
        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(@NonNull Animator animator) {
            if (this.f12560a) {
                return;
            }
            BottomSheetLayout.this.f12540p = null;
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f12553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ hj.c f12554b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ hj.b f12555c;

        public d(View view, hj.c cVar, hj.b bVar) {
            this.f12553a = view;
            this.f12554b = cVar;
            this.f12555c = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            BottomSheetLayout.this.showWithSheetView(this.f12553a, this.f12554b, this.f12555c);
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
        public final void onLayoutChange(View view, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
            int measuredHeight = view.getMeasuredHeight();
            BottomSheetLayout bottomSheetLayout = BottomSheetLayout.this;
            if (bottomSheetLayout.f12527c != State.HIDDEN && measuredHeight < bottomSheetLayout.f12544t) {
                bottomSheetLayout.setSheetTranslation(measuredHeight);
            }
            bottomSheetLayout.f12544t = measuredHeight;
            if (bottomSheetLayout.f12547w > 0 && bottomSheetLayout.f12547w != bottomSheetLayout.getHeight()) {
                if (bottomSheetLayout.f12527c == State.PEEKED) {
                    bottomSheetLayout.f12544t = (int) bottomSheetLayout.getPeekSheetTranslation();
                }
                bottomSheetLayout.setSheetTranslation(bottomSheetLayout.f12544t);
            }
            bottomSheetLayout.f12547w = bottomSheetLayout.getHeight();
        }
    }

    public class g extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f12560a;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f12560a = true;
        }
    }

    public class h extends hj.a {
    }

    public interface i {
    }

    public BottomSheetLayout(Context context) {
        super(context);
        this.f12526b = new Rect();
        this.f12527c = State.HIDDEN;
        this.f12528d = false;
        this.f12529e = new DecelerateInterpolator(1.6f);
        this.f12535k = new h();
        this.f12538n = true;
        this.f12539o = true;
        this.f12543s = true;
        this.f12548x = 0;
        this.f12549y = getResources().getBoolean(2131034116);
        this.f12550z = getResources().getDimensionPixelSize(2131165390);
        this.A = 0;
        this.B = 0;
        c();
    }

    public static boolean a(View view, float f12, float f13) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i12 = 0; i12 < viewGroup.getChildCount(); i12++) {
                View childAt = viewGroup.getChildAt(i12);
                int left = childAt.getLeft();
                int top = childAt.getTop();
                int right = childAt.getRight();
                int bottom = childAt.getBottom();
                float f14 = left;
                if (f12 > f14 && f12 < right) {
                    float f15 = top;
                    if (f13 > f15 && f13 < bottom && a(childAt, f12 - f14, f13 - f15)) {
                        return true;
                    }
                }
            }
        }
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        return view.canScrollVertically(-1);
    }

    private float getDefaultPeekTranslation() {
        if (getSheetView() == null || getSheetView().getHeight() == getHeight()) {
            return getHeight() * (this.f12549y ? 0.8f : 0.6f);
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
    public void setSheetLayerTypeIfEnabled(int i12) {
        if (this.f12539o) {
            View sheetView = getSheetView();
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
            sheetView.setLayerType(i12, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSheetTranslation(float f12) {
        float f13;
        this.f12531g = f12;
        this.f12526b.set(0, 0, getWidth(), (int) (((double) getHeight()) - Math.ceil(f12)));
        View sheetView = getSheetView();
        float height = getHeight() - f12;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        sheetView.setTranslationY(height);
        if (this.f12536l != null || this.f12535k != null) {
            getMaxSheetTranslation();
            getPeekSheetTranslation();
            getContentView();
        }
        if (this.f12538n) {
            if (this.f12536l == null && this.f12535k == null) {
                f13 = 0.0f;
            } else {
                float maxSheetTranslation = getMaxSheetTranslation();
                getPeekSheetTranslation();
                getContentView();
                f13 = (f12 / maxSheetTranslation) * 0.7f;
            }
            this.f12542r.setAlpha(f13);
            this.f12542r.setVisibility(f13 <= 0.0f ? 4 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(State state) {
        this.f12527c = state;
    }

    @Override // android.view.ViewGroup
    public void addView(@NonNull View view) {
        if (getChildCount() > 0) {
            throw new IllegalArgumentException("You may not declare more then one child of bottom sheet. The sheet view must be added dynamically with showWithSheetView()");
        }
        setContentView(view);
    }

    public final void b(d dVar) {
        if (this.f12527c == State.HIDDEN) {
            this.f12525a = null;
            return;
        }
        this.f12525a = dVar;
        View sheetView = getSheetView();
        sheetView.removeOnLayoutChangeListener(this.f12541q);
        Animator animator = this.f12540p;
        if (animator != null) {
            animator.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, G, 0.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(this.f12529e);
        objectAnimatorOfFloat.addListener(new com.alibaba.felin.optional.bottomsheet.a(this, sheetView));
        objectAnimatorOfFloat.start();
        this.f12540p = objectAnimatorOfFloat;
        this.A = 0;
        this.B = this.f12548x;
    }

    public final void c() {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f12533i = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f12534j = viewConfiguration.getScaledTouchSlop();
        View view = new View(getContext());
        this.f12542r = view;
        view.setBackgroundColor(-16777216);
        this.f12542r.setAlpha(0.0f);
        this.f12542r.setVisibility(4);
        this.f12546v = 0.0f;
        setFocusableInTouchMode(true);
        Point point = new Point();
        ((WindowManager) getContext().getSystemService(AKPopConfig.ATTACH_MODE_WINDOW)).getDefaultDisplay().getSize(point);
        int i12 = point.x;
        this.f12548x = i12;
        this.B = i12;
        if (this.f12550z == 0 && this.f12549y) {
            this.f12550z = (i12 * 2) / 3;
        }
    }

    public void dismissSheet() {
        b(null);
    }

    public void expandSheet() {
        Animator animator = this.f12540p;
        if (animator != null) {
            animator.cancel();
        }
        setSheetLayerTypeIfEnabled(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, G, Math.min(getHeight(), getSheetView().getHeight()));
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(this.f12529e);
        objectAnimatorOfFloat.addListener(new b());
        objectAnimatorOfFloat.start();
        this.f12540p = objectAnimatorOfFloat;
        setState(State.EXPANDED);
    }

    public View getContentView() {
        if (getChildCount() > 0) {
            return getChildAt(0);
        }
        return null;
    }

    public boolean getInterceptContentTouch() {
        return this.f12543s;
    }

    public float getMaxSheetTranslation() {
        return (getSheetView() == null || getSheetView().getHeight() == getHeight()) ? getHeight() - getPaddingTop() : getSheetView().getHeight();
    }

    public boolean getPeekOnDismiss() {
        return this.f12528d;
    }

    public float getPeekSheetTranslation() {
        float f12 = this.f12546v;
        return f12 == 0.0f ? getDefaultPeekTranslation() : f12;
    }

    public View getSheetView() {
        if (getChildCount() > 2) {
            return getChildAt(2);
        }
        return null;
    }

    public State getState() {
        return this.f12527c;
    }

    public boolean isSheetShowing() {
        return this.f12527c != State.HIDDEN;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f12532h = VelocityTracker.obtain();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f12532h.clear();
        Animator animator = this.f12540p;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0046  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@NonNull MotionEvent motionEvent) {
        boolean z12 = motionEvent.getActionMasked() == 0;
        if (z12) {
            this.f12545u = false;
        }
        if (this.f12543s) {
            this.f12545u = !z12 && isSheetShowing();
        } else {
            if (motionEvent.getY() > getHeight() - this.f12531g) {
                float x12 = motionEvent.getX();
                if (!this.f12549y || (x12 >= this.A && x12 <= this.B)) {
                    this.f12545u = !z12 && isSheetShowing();
                }
            }
            this.f12545u = false;
        }
        return this.f12545u;
    }

    @Override // android.view.View
    public boolean onKeyPreIme(int i12, @NonNull KeyEvent keyEvent) {
        if (i12 == 4 && isSheetShowing()) {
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
                    if (this.f12527c == State.EXPANDED && this.f12528d) {
                        peekSheet();
                    } else {
                        dismissSheet();
                    }
                    return true;
                }
            }
        }
        return super.onKeyPreIme(i12, keyEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        super.onLayout(z12, i12, i13, i14, i15);
        this.f12526b.set(0, 0, getWidth(), (int) (((double) getHeight()) - Math.ceil(this.f12531g)));
    }

    @Override // android.view.View
    public void onSizeChanged(int i12, int i13, int i14, int i15) {
        super.onSizeChanged(i12, i13, i14, i15);
    }

    /* JADX WARN: Code duplicated, block: B:91:0x01d8  */
    @Override // android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        boolean z12 = false;
        if (!isSheetShowing() || this.f12540p != null) {
            return false;
        }
        if (!this.f12545u) {
            return onInterceptTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            this.bottomSheetOwnsTouch = false;
            this.f12530f = false;
            this.C = motionEvent.getY();
            this.D = motionEvent.getX();
            this.E = this.f12531g;
            this.F = this.f12527c;
            this.f12532h.clear();
        }
        this.f12532h.addMovement(motionEvent);
        float maxSheetTranslation = getMaxSheetTranslation();
        float peekSheetTranslation = getPeekSheetTranslation();
        float y12 = this.C - motionEvent.getY();
        float x12 = this.D - motionEvent.getX();
        float x13 = 0.0f;
        if (!this.bottomSheetOwnsTouch && !this.f12530f) {
            this.bottomSheetOwnsTouch = Math.abs(y12) > this.f12534j;
            this.f12530f = Math.abs(x12) > this.f12534j;
            if (this.bottomSheetOwnsTouch) {
                if (this.f12527c == State.PEEKED) {
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.offsetLocation(0.0f, this.f12531g - getHeight());
                    motionEventObtain.setAction(3);
                    getSheetView().dispatchTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                this.f12530f = false;
                this.C = motionEvent.getY();
                this.D = motionEvent.getX();
                y12 = 0.0f;
            }
        }
        float fMin = this.E + y12;
        if (!this.bottomSheetOwnsTouch) {
            if (motionEvent.getY() >= getHeight() - this.f12531g) {
                float x14 = motionEvent.getX();
                if (this.f12549y && (x14 < this.A || x14 > this.B)) {
                    z12 = true;
                }
            } else {
                z12 = true;
            }
            if (motionEvent.getAction() == 1 && z12 && this.f12543s) {
                dismissSheet();
                return true;
            }
            if (this.f12549y) {
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                x13 = getX() - this.A;
            }
            motionEvent.offsetLocation(x13, this.f12531g - getHeight());
            getSheetView().dispatchTouchEvent(motionEvent);
            return true;
        }
        boolean z13 = y12 < 0.0f;
        boolean zA = a(getSheetView(), motionEvent.getX(), (this.f12531g - getHeight()) + motionEvent.getY());
        State state = this.f12527c;
        State state2 = State.EXPANDED;
        if (state == state2 && z13 && !zA) {
            this.C = motionEvent.getY();
            this.E = this.f12531g;
            this.f12532h.clear();
            setState(State.PEEKED);
            setSheetLayerTypeIfEnabled(2);
            fMin = this.f12531g;
            MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
            motionEventObtain2.setAction(3);
            getSheetView().dispatchTouchEvent(motionEventObtain2);
            motionEventObtain2.recycle();
        }
        if (this.f12527c == State.PEEKED && fMin > maxSheetTranslation) {
            setSheetTranslation(maxSheetTranslation);
            fMin = Math.min(maxSheetTranslation, fMin);
            MotionEvent motionEventObtain3 = MotionEvent.obtain(motionEvent);
            motionEventObtain3.setAction(0);
            getSheetView().dispatchTouchEvent(motionEventObtain3);
            motionEventObtain3.recycle();
            setState(state2);
            setSheetLayerTypeIfEnabled(0);
        }
        if (this.f12527c == state2) {
            motionEvent.offsetLocation(0.0f, this.f12531g - getHeight());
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
            this.f12532h.computeCurrentVelocity(1000);
            float yVelocity = this.f12532h.getYVelocity();
            if (Math.abs(yVelocity) < this.f12533i) {
                if (this.f12531g > getHeight() / 2) {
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
        Animator animator = this.f12540p;
        if (animator != null) {
            animator.cancel();
        }
        setSheetLayerTypeIfEnabled(2);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, G, getPeekSheetTranslation());
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(this.f12529e);
        objectAnimatorOfFloat.addListener(new c());
        objectAnimatorOfFloat.start();
        this.f12540p = objectAnimatorOfFloat;
        setState(State.PEEKED);
    }

    public void resetLayout() {
        this.f12549y = isTablet(getContext());
        this.f12550z = getResources().getDimensionPixelSize(2131165390);
        if (getSheetView() == null) {
            return;
        }
        Point point = new Point();
        ((WindowManager) getContext().getSystemService(AKPopConfig.ATTACH_MODE_WINDOW)).getDefaultDisplay().getSize(point);
        int i12 = point.x;
        this.f12548x = i12;
        int i13 = point.y;
        this.B = i12;
        if (this.f12550z == 0 && this.f12549y) {
            this.f12550z = (i12 * 2) / 3;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getSheetView().getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(this.f12549y ? -2 : -1, -2, 1);
        }
        boolean z12 = this.f12549y;
        int i14 = z12 ? -2 : -1;
        layoutParams.width = i14;
        layoutParams.height = -2;
        if (z12 && i14 == -2) {
            if (layoutParams.gravity == -1) {
                layoutParams.gravity = 1;
            }
            int i15 = this.f12550z;
            layoutParams.width = i15;
            int i16 = this.f12548x;
            int i17 = (i16 - i15) / 2;
            this.A = i17;
            this.B = i16 - i17;
        }
        int i18 = (int) (i13 * (z12 ? 0.8f : 0.6f));
        setPeekSheetTranslation(i18);
        getSheetView().forceLayout();
        getSheetView().setMinimumHeight(i18);
    }

    public void setContentView(View view) {
        super.addView(view, -1, generateDefaultLayoutParams());
        super.addView(this.f12542r, -1, generateDefaultLayoutParams());
    }

    public void setDefaultViewTransformer(hj.c cVar) {
        this.f12535k = cVar;
    }

    public void setInterceptContentTouch(boolean z12) {
        this.f12543s = z12;
    }

    public void setOnSheetStateChangeListener(i iVar) {
    }

    public void setPeekOnDismiss(boolean z12) {
        this.f12528d = z12;
    }

    public void setPeekSheetTranslation(float f12) {
        this.f12546v = f12;
    }

    public void setShouldDimContentView(boolean z12) {
        this.f12538n = z12;
    }

    public void setUseHardwareLayerWhileAnimating(boolean z12) {
        this.f12539o = z12;
    }

    public boolean shouldDimContentView() {
        return this.f12538n;
    }

    public void showWithSheetView(View view) {
        showWithSheetView(view, null);
    }

    public void showWithSheetView(View view, hj.c cVar) {
        showWithSheetView(view, cVar, null);
    }

    public void showWithSheetView(View view, hj.c cVar, hj.b bVar) {
        if (this.f12527c != State.HIDDEN) {
            b(new d(view, cVar, bVar));
            return;
        }
        setState(State.PREPARING);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(this.f12549y ? -2 : -1, -2, 1);
        }
        if (this.f12549y && layoutParams.width == -2) {
            if (layoutParams.gravity == -1) {
                layoutParams.gravity = 1;
            }
            int i12 = this.f12550z;
            layoutParams.width = i12;
            int i13 = this.f12548x;
            int i14 = (i13 - i12) / 2;
            this.A = i14;
            this.B = i13 - i14;
        }
        super.addView(view, -1, layoutParams);
        this.f12531g = 0.0f;
        this.f12526b.set(0, 0, getWidth(), getHeight());
        View sheetView = getSheetView();
        float height = getHeight();
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        sheetView.setTranslationY(height);
        this.f12542r.setAlpha(0.0f);
        this.f12542r.setVisibility(4);
        this.f12536l = cVar;
        this.f12537m = bVar;
        getViewTreeObserver().addOnPreDrawListener(new e());
        this.f12544t = view.getMeasuredHeight();
        f fVar = new f();
        this.f12541q = fVar;
        view.addOnLayoutChangeListener(fVar);
    }

    @Override // android.view.ViewGroup
    public void addView(@NonNull View view, int i12) {
        addView(view);
    }

    @Override // android.view.ViewGroup
    public void addView(@NonNull View view, int i12, @NonNull ViewGroup.LayoutParams layoutParams) {
        addView(view);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(@NonNull View view, @NonNull ViewGroup.LayoutParams layoutParams) {
        addView(view);
    }

    @Override // android.view.ViewGroup
    public void addView(@NonNull View view, int i12, int i13) {
        addView(view);
    }

    public BottomSheetLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BottomSheetLayout(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f12526b = new Rect();
        this.f12527c = State.HIDDEN;
        this.f12528d = false;
        this.f12529e = new DecelerateInterpolator(1.6f);
        this.f12535k = new h();
        this.f12538n = true;
        this.f12539o = true;
        this.f12543s = true;
        this.f12548x = 0;
        this.f12549y = getResources().getBoolean(2131034116);
        this.f12550z = getResources().getDimensionPixelSize(2131165390);
        this.A = 0;
        this.B = 0;
        c();
    }

    @TargetApi(21)
    public BottomSheetLayout(Context context, AttributeSet attributeSet, int i12, int i13) {
        super(context, attributeSet, i12, i13);
        this.f12526b = new Rect();
        this.f12527c = State.HIDDEN;
        this.f12528d = false;
        this.f12529e = new DecelerateInterpolator(1.6f);
        this.f12535k = new h();
        this.f12538n = true;
        this.f12539o = true;
        this.f12543s = true;
        this.f12548x = 0;
        this.f12549y = getResources().getBoolean(2131034116);
        this.f12550z = getResources().getDimensionPixelSize(2131165390);
        this.A = 0;
        this.B = 0;
        c();
    }
}
