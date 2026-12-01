package com.lazada.msg.ui.view.refresh;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import androidx.core.view.ViewCompat;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SwipyRefreshLayout extends ViewGroup {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int DEFAULT = 1;
    public static final int[] E = {R.attr.enabled};
    public static final int LARGE = 0;
    public static final String TAG = "SwipyRefreshLayout";
    public int A;
    public final a B;
    public final e C;
    public final f D;
    public View a;
    public SwipyRefreshLayoutDirection b;
    public boolean c;
    public h d;
    public boolean e;
    public final int f;
    public float g;
    public final int h;
    public int i;
    public boolean j;
    public float k;
    public float l;
    public float m;
    protected int mFrom;
    protected int mOriginalOffsetTop;
    public boolean n;
    public int o;
    public final DecelerateInterpolator p;
    public final CircleImageView q;
    public int r;
    public final MaterialProgressDrawable s;
    public com.lazada.msg.ui.view.refresh.e t;
    public b u;
    public Animation v;
    public Animation w;
    public final float x;
    public boolean y;
    public int z;

    public class a implements Animation.AnimationListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1269199469")) {
                iSurgeon.surgeon$dispatch("-1269199469", new Object[]{this, animation});
                return;
            }
            SwipyRefreshLayout swipyRefreshLayout = SwipyRefreshLayout.this;
            if (swipyRefreshLayout.e) {
                swipyRefreshLayout.s.setAlpha(255);
                swipyRefreshLayout.s.start();
                if (swipyRefreshLayout.y && swipyRefreshLayout.d != null) {
                    swipyRefreshLayout.d.a(swipyRefreshLayout.b);
                }
            } else {
                swipyRefreshLayout.s.stop();
                swipyRefreshLayout.q.setVisibility(8);
                swipyRefreshLayout.setColorViewAlpha(255);
                if (SwipyRefreshLayout.access$700(swipyRefreshLayout)) {
                    swipyRefreshLayout.setAnimationProgress(BitmapDescriptorFactory.HUE_RED);
                } else {
                    swipyRefreshLayout.h(swipyRefreshLayout.mOriginalOffsetTop - swipyRefreshLayout.i, true);
                }
            }
            swipyRefreshLayout.i = swipyRefreshLayout.q.getTop();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1658086657")) {
                iSurgeon.surgeon$dispatch("1658086657", new Object[]{this, animation});
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1434777556")) {
                iSurgeon.surgeon$dispatch("-1434777556", new Object[]{this, animation});
            }
        }
    }

    public class b extends Animation {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f, Transformation transformation) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1976028849")) {
                iSurgeon.surgeon$dispatch("-1976028849", new Object[]{this, Float.valueOf(f), transformation});
            } else {
                SwipyRefreshLayout.this.setAnimationProgress(1.0f - f);
            }
        }
    }

    public class c extends Animation {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;

        public c(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f, Transformation transformation) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-671635120")) {
                iSurgeon.surgeon$dispatch("-671635120", new Object[]{this, Float.valueOf(f), transformation});
                return;
            }
            MaterialProgressDrawable materialProgressDrawable = SwipyRefreshLayout.this.s;
            int i = this.a;
            materialProgressDrawable.setAlpha((int) (((this.b - i) * f) + i));
        }
    }

    public class d implements Animation.AnimationListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "482838543")) {
                iSurgeon.surgeon$dispatch("482838543", new Object[]{this, animation});
                return;
            }
            SwipyRefreshLayout swipyRefreshLayout = SwipyRefreshLayout.this;
            if (SwipyRefreshLayout.access$700(swipyRefreshLayout)) {
                return;
            }
            swipyRefreshLayout.j(null);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-115046139")) {
                iSurgeon.surgeon$dispatch("-115046139", new Object[]{this, animation});
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1353428056")) {
                iSurgeon.surgeon$dispatch("-1353428056", new Object[]{this, animation});
            }
        }
    }

    public class e extends Animation {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public e() {
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f, Transformation transformation) {
            float fAbs;
            int measuredHeight;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1937152338")) {
                iSurgeon.surgeon$dispatch("1937152338", new Object[]{this, Float.valueOf(f), transformation});
                return;
            }
            SwipyRefreshLayout swipyRefreshLayout = SwipyRefreshLayout.this;
            if (!SwipyRefreshLayout.access$1200(swipyRefreshLayout)) {
                if (g.a[swipyRefreshLayout.b.ordinal()] != 1) {
                    fAbs = swipyRefreshLayout.x - Math.abs(swipyRefreshLayout.mOriginalOffsetTop);
                } else {
                    measuredHeight = swipyRefreshLayout.getMeasuredHeight() - ((int) swipyRefreshLayout.x);
                }
                int i = swipyRefreshLayout.mFrom;
                swipyRefreshLayout.h((i + ((int) ((measuredHeight - i) * f))) - swipyRefreshLayout.q.getTop(), false);
            }
            fAbs = swipyRefreshLayout.x;
            measuredHeight = (int) fAbs;
            int i2 = swipyRefreshLayout.mFrom;
            swipyRefreshLayout.h((i2 + ((int) ((measuredHeight - i2) * f))) - swipyRefreshLayout.q.getTop(), false);
        }
    }

    public class f extends Animation {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public f() {
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f, Transformation transformation) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1053421229")) {
                iSurgeon.surgeon$dispatch("-1053421229", new Object[]{this, Float.valueOf(f), transformation});
            } else {
                SwipyRefreshLayout.access$1400(SwipyRefreshLayout.this, f);
            }
        }
    }

    public static /* synthetic */ class g {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SwipyRefreshLayoutDirection.values().length];
            a = iArr;
            try {
                iArr[SwipyRefreshLayoutDirection.BOTTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[SwipyRefreshLayoutDirection.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public interface h {
        void a(SwipyRefreshLayoutDirection swipyRefreshLayoutDirection);
    }

    public SwipyRefreshLayout(Context context) {
        this(context, null);
    }

    public static /* synthetic */ boolean access$1200(SwipyRefreshLayout swipyRefreshLayout) {
        swipyRefreshLayout.getClass();
        return false;
    }

    public static void access$1400(SwipyRefreshLayout swipyRefreshLayout, float f2) {
        swipyRefreshLayout.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1480619518")) {
            iSurgeon.surgeon$dispatch("-1480619518", new Object[]{swipyRefreshLayout, Float.valueOf(f2)});
        } else {
            int i = swipyRefreshLayout.mFrom;
            swipyRefreshLayout.h((i + ((int) ((swipyRefreshLayout.mOriginalOffsetTop - i) * f2))) - swipyRefreshLayout.q.getTop(), false);
        }
    }

    public static /* synthetic */ float access$1500(SwipyRefreshLayout swipyRefreshLayout) {
        swipyRefreshLayout.getClass();
        return BitmapDescriptorFactory.HUE_RED;
    }

    public static /* synthetic */ boolean access$700(SwipyRefreshLayout swipyRefreshLayout) {
        swipyRefreshLayout.getClass();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAnimationProgress(float f2) {
        CircleImageView circleImageView = this.q;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1860624999")) {
            iSurgeon.surgeon$dispatch("-1860624999", new Object[]{this, Float.valueOf(f2)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1250568890") ? ((Boolean) iSurgeon2.surgeon$dispatch("-1250568890", new Object[]{this})).booleanValue() : false) {
            setColorViewAlpha((int) (f2 * 255.0f));
            return;
        }
        WeakHashMap weakHashMap = ViewCompat.a;
        circleImageView.setScaleX(f2);
        circleImageView.setScaleY(f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setColorViewAlpha(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "495194247")) {
            iSurgeon.surgeon$dispatch("495194247", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.q.getBackground().setAlpha(i);
            this.s.setAlpha(i);
        }
    }

    private void setRawDirection(SwipyRefreshLayoutDirection swipyRefreshLayoutDirection) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1171076773")) {
            iSurgeon.surgeon$dispatch("-1171076773", new Object[]{this, swipyRefreshLayoutDirection});
            return;
        }
        if (this.b == swipyRefreshLayoutDirection) {
            return;
        }
        this.b = swipyRefreshLayoutDirection;
        if (g.a[swipyRefreshLayoutDirection.ordinal()] != 1) {
            int i = -this.q.getMeasuredHeight();
            this.mOriginalOffsetTop = i;
            this.i = i;
        } else {
            int measuredHeight = getMeasuredHeight();
            this.mOriginalOffsetTop = measuredHeight;
            this.i = measuredHeight;
        }
    }

    public final void a(int i, d dVar) {
        CircleImageView circleImageView = this.q;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-340129163")) {
            iSurgeon.surgeon$dispatch("-340129163", new Object[]{this, Integer.valueOf(i), dVar});
            return;
        }
        this.mFrom = i;
        f fVar = this.D;
        fVar.reset();
        fVar.setDuration(200L);
        fVar.setInterpolator(this.p);
        circleImageView.setAnimationListener(dVar);
        circleImageView.clearAnimation();
        circleImageView.startAnimation(fVar);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-588796377")) {
            iSurgeon.surgeon$dispatch("-588796377", new Object[]{this});
            return;
        }
        if (this.a == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (!childAt.equals(this.q)) {
                    this.a = childAt;
                    break;
                }
            }
        }
        if (this.g != -1.0f || getParent() == null || ((View) getParent()).getHeight() <= 0) {
            return;
        }
        this.g = (int) Math.min(((View) getParent()).getHeight() * 0.2f, getResources().getDisplayMetrics().density * 40.0f);
    }

    public final float c(MotionEvent motionEvent, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2016303348")) {
            return ((Float) iSurgeon.surgeon$dispatch("2016303348", new Object[]{this, motionEvent, Integer.valueOf(i)})).floatValue();
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i);
        if (iFindPointerIndex < 0) {
            return -1.0f;
        }
        return motionEvent.getX(iFindPointerIndex);
    }

    public boolean canChildScrollDown() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1932752895")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1932752895", new Object[]{this})).booleanValue();
        }
        View view = this.a;
        WeakHashMap weakHashMap = ViewCompat.a;
        return view.canScrollVertically(1);
    }

    public boolean canChildScrollUp() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "236656998")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("236656998", new Object[]{this})).booleanValue();
        }
        View view = this.a;
        WeakHashMap weakHashMap = ViewCompat.a;
        return view.canScrollVertically(-1);
    }

    public final float d(MotionEvent motionEvent, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1927864011")) {
            return ((Float) iSurgeon.surgeon$dispatch("-1927864011", new Object[]{this, motionEvent, Integer.valueOf(i)})).floatValue();
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i);
        if (iFindPointerIndex < 0) {
            return -1.0f;
        }
        return motionEvent.getY(iFindPointerIndex);
    }

    public final boolean e(Animation animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1492261045")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1492261045", new Object[]{this, animation})).booleanValue();
        }
        return (animation == null || !animation.hasStarted() || animation.hasEnded()) ? false : true;
    }

    public final void f(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1537086072")) {
            iSurgeon.surgeon$dispatch("-1537086072", new Object[]{this, motionEvent});
            return;
        }
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.o) {
            this.o = motionEvent.getPointerId(actionIndex != 0 ? 0 : 1);
        }
    }

    public final void g(boolean z, boolean z2) {
        CircleImageView circleImageView = this.q;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2118039819")) {
            iSurgeon.surgeon$dispatch("2118039819", new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2)});
            return;
        }
        if (this.e != z) {
            this.y = z2;
            b();
            this.e = z;
            a aVar = this.B;
            if (!z) {
                j(aVar);
                return;
            }
            int i = this.i;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "435630717")) {
                iSurgeon2.surgeon$dispatch("435630717", new Object[]{this, Integer.valueOf(i), aVar});
                return;
            }
            this.mFrom = i;
            e eVar = this.C;
            eVar.reset();
            eVar.setDuration(200L);
            eVar.setInterpolator(this.p);
            if (aVar != null) {
                circleImageView.setAnimationListener(aVar);
            }
            circleImageView.clearAnimation();
            circleImageView.startAnimation(eVar);
        }
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-970141901")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-970141901", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).intValue();
        }
        int i3 = this.r;
        if (i3 < 0) {
            return i2;
        }
        if (i2 == i - 1) {
            return i3;
        }
        return i2 >= i3 ? i2 + 1 : i2;
    }

    public CircleImageView getCircleView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "220836997") ? (CircleImageView) iSurgeon.surgeon$dispatch("220836997", new Object[]{this}) : this.q;
    }

    public SwipyRefreshLayoutDirection getDirection() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-219780407")) {
            return (SwipyRefreshLayoutDirection) iSurgeon.surgeon$dispatch("-219780407", new Object[]{this});
        }
        return this.c ? SwipyRefreshLayoutDirection.BOTH : this.b;
    }

    public final void h(int i, boolean z) {
        CircleImageView circleImageView = this.q;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-422825806")) {
            iSurgeon.surgeon$dispatch("-422825806", new Object[]{this, Integer.valueOf(i), Boolean.valueOf(z)});
            return;
        }
        circleImageView.bringToFront();
        circleImageView.offsetTopAndBottom(i);
        this.i = circleImageView.getTop();
    }

    public final Animation i(int i, int i2) {
        CircleImageView circleImageView = this.q;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1397756118")) {
            return (Animation) iSurgeon.surgeon$dispatch("-1397756118", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        }
        c cVar = new c(i, i2);
        cVar.setDuration(300L);
        circleImageView.setAnimationListener(null);
        circleImageView.clearAnimation();
        circleImageView.startAnimation(cVar);
        return cVar;
    }

    public boolean isRefreshing() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-101496215") ? ((Boolean) iSurgeon.surgeon$dispatch("-101496215", new Object[]{this})).booleanValue() : this.e;
    }

    public final void j(Animation.AnimationListener animationListener) {
        CircleImageView circleImageView = this.q;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1686704922")) {
            iSurgeon.surgeon$dispatch("-1686704922", new Object[]{this, animationListener});
            return;
        }
        b bVar = new b();
        this.u = bVar;
        bVar.setDuration(150L);
        circleImageView.setAnimationListener(animationListener);
        circleImageView.clearAnimation();
        circleImageView.startAnimation(this.u);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0073  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-414784177")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-414784177", new Object[]{this, motionEvent})).booleanValue();
        }
        b();
        int actionMasked = motionEvent.getActionMasked();
        int[] iArr = g.a;
        if (iArr[this.b.ordinal()] == 1 ? !(!isEnabled() || ((!this.c && canChildScrollDown()) || this.e)) : !(!isEnabled() || ((!this.c && canChildScrollUp()) || this.e))) {
            if (actionMasked != 0) {
                if (actionMasked == 1) {
                    this.n = false;
                    this.o = -1;
                } else if (actionMasked != 2) {
                    if (actionMasked == 3) {
                        this.n = false;
                        this.o = -1;
                    } else if (actionMasked == 6) {
                        f(motionEvent);
                    }
                }
                return this.n;
            }
            h(this.mOriginalOffsetTop - this.q.getTop(), true);
            int pointerId = motionEvent.getPointerId(0);
            this.o = pointerId;
            this.n = false;
            float fD = d(motionEvent, pointerId);
            if (fD != -1.0f) {
                this.l = fD;
                this.m = c(motionEvent, this.o);
            }
            int i = this.o;
            if (i != -1) {
                float fD2 = d(motionEvent, i);
                if (fD2 != -1.0f) {
                    if (this.c) {
                        float f2 = this.l;
                        if (fD2 > f2) {
                            setRawDirection(SwipyRefreshLayoutDirection.TOP);
                        } else if (fD2 < f2) {
                            setRawDirection(SwipyRefreshLayoutDirection.BOTTOM);
                        }
                        if ((this.b == SwipyRefreshLayoutDirection.BOTTOM && canChildScrollDown()) || (this.b == SwipyRefreshLayoutDirection.TOP && canChildScrollUp())) {
                            this.l = fD2;
                            return false;
                        }
                    }
                    float f3 = iArr[this.b.ordinal()] != 1 ? fD2 - this.l : this.l - fD2;
                    if (Math.abs(f3) > Math.abs(this.m - c(motionEvent, this.o))) {
                        float f4 = this.f;
                        if (f3 > f4 && !this.n) {
                            if (iArr[this.b.ordinal()] != 1) {
                                this.k = this.l + f4;
                            } else {
                                this.k = this.l - f4;
                            }
                            this.n = true;
                            this.s.setAlpha(76);
                        }
                    }
                    return this.n;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        CircleImageView circleImageView = this.q;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "556969927")) {
            iSurgeon.surgeon$dispatch("556969927", new Object[]{this, Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.a == null) {
            b();
        }
        View view = this.a;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = circleImageView.getMeasuredWidth();
        int measuredHeight2 = circleImageView.getMeasuredHeight();
        int i5 = measuredWidth / 2;
        int i6 = measuredWidth2 / 2;
        int i7 = this.i;
        circleImageView.layout(i5 - i6, i7, i5 + i6, measuredHeight2 + i7);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        CircleImageView circleImageView = this.q;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1642929877")) {
            iSurgeon.surgeon$dispatch("1642929877", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        super.onMeasure(i, i2);
        if (this.a == null) {
            b();
        }
        View view = this.a;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        circleImageView.measure(View.MeasureSpec.makeMeasureSpec(this.z, 1073741824), View.MeasureSpec.makeMeasureSpec(this.A, 1073741824));
        if (!this.j) {
            this.j = true;
            if (g.a[this.b.ordinal()] != 1) {
                int i3 = -circleImageView.getMeasuredHeight();
                this.mOriginalOffsetTop = i3;
                this.i = i3;
            } else {
                int measuredHeight = getMeasuredHeight();
                this.mOriginalOffsetTop = measuredHeight;
                this.i = measuredHeight;
            }
        }
        this.r = -1;
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            if (getChildAt(i4) == circleImageView) {
                this.r = i4;
                return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:82:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b6 A[Catch: Exception -> 0x0048, TryCatch #0 {Exception -> 0x0048, blocks: (B:6:0x0026, B:8:0x0036, B:10:0x003c, B:12:0x0042, B:35:0x0071, B:37:0x0075, B:40:0x0084, B:43:0x008e, B:45:0x009c, B:47:0x00a7, B:49:0x00ab, B:52:0x00b8, B:54:0x0107, B:56:0x0116, B:58:0x011c, B:59:0x011f, B:61:0x012d, B:63:0x0135, B:65:0x013d, B:67:0x0147, B:68:0x014f, B:69:0x0159, B:78:0x0199, B:70:0x016d, B:72:0x0175, B:74:0x017d, B:76:0x0187, B:77:0x018f, B:55:0x010f, B:46:0x00a2, B:80:0x01b0, B:83:0x01b6, B:85:0x01c8, B:87:0x01d3, B:89:0x01db, B:91:0x01f1, B:90:0x01df, B:86:0x01ce, B:93:0x01f4, B:17:0x004b, B:19:0x0051, B:21:0x0057), top: B:98:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01c8 A[Catch: Exception -> 0x0048, TryCatch #0 {Exception -> 0x0048, blocks: (B:6:0x0026, B:8:0x0036, B:10:0x003c, B:12:0x0042, B:35:0x0071, B:37:0x0075, B:40:0x0084, B:43:0x008e, B:45:0x009c, B:47:0x00a7, B:49:0x00ab, B:52:0x00b8, B:54:0x0107, B:56:0x0116, B:58:0x011c, B:59:0x011f, B:61:0x012d, B:63:0x0135, B:65:0x013d, B:67:0x0147, B:68:0x014f, B:69:0x0159, B:78:0x0199, B:70:0x016d, B:72:0x0175, B:74:0x017d, B:76:0x0187, B:77:0x018f, B:55:0x010f, B:46:0x00a2, B:80:0x01b0, B:83:0x01b6, B:85:0x01c8, B:87:0x01d3, B:89:0x01db, B:91:0x01f1, B:90:0x01df, B:86:0x01ce, B:93:0x01f4, B:17:0x004b, B:19:0x0051, B:21:0x0057), top: B:98:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01ce A[Catch: Exception -> 0x0048, TryCatch #0 {Exception -> 0x0048, blocks: (B:6:0x0026, B:8:0x0036, B:10:0x003c, B:12:0x0042, B:35:0x0071, B:37:0x0075, B:40:0x0084, B:43:0x008e, B:45:0x009c, B:47:0x00a7, B:49:0x00ab, B:52:0x00b8, B:54:0x0107, B:56:0x0116, B:58:0x011c, B:59:0x011f, B:61:0x012d, B:63:0x0135, B:65:0x013d, B:67:0x0147, B:68:0x014f, B:69:0x0159, B:78:0x0199, B:70:0x016d, B:72:0x0175, B:74:0x017d, B:76:0x0187, B:77:0x018f, B:55:0x010f, B:46:0x00a2, B:80:0x01b0, B:83:0x01b6, B:85:0x01c8, B:87:0x01d3, B:89:0x01db, B:91:0x01f1, B:90:0x01df, B:86:0x01ce, B:93:0x01f4, B:17:0x004b, B:19:0x0051, B:21:0x0057), top: B:98:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01db A[Catch: Exception -> 0x0048, TryCatch #0 {Exception -> 0x0048, blocks: (B:6:0x0026, B:8:0x0036, B:10:0x003c, B:12:0x0042, B:35:0x0071, B:37:0x0075, B:40:0x0084, B:43:0x008e, B:45:0x009c, B:47:0x00a7, B:49:0x00ab, B:52:0x00b8, B:54:0x0107, B:56:0x0116, B:58:0x011c, B:59:0x011f, B:61:0x012d, B:63:0x0135, B:65:0x013d, B:67:0x0147, B:68:0x014f, B:69:0x0159, B:78:0x0199, B:70:0x016d, B:72:0x0175, B:74:0x017d, B:76:0x0187, B:77:0x018f, B:55:0x010f, B:46:0x00a2, B:80:0x01b0, B:83:0x01b6, B:85:0x01c8, B:87:0x01d3, B:89:0x01db, B:91:0x01f1, B:90:0x01df, B:86:0x01ce, B:93:0x01f4, B:17:0x004b, B:19:0x0051, B:21:0x0057), top: B:98:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01df A[Catch: Exception -> 0x0048, TryCatch #0 {Exception -> 0x0048, blocks: (B:6:0x0026, B:8:0x0036, B:10:0x003c, B:12:0x0042, B:35:0x0071, B:37:0x0075, B:40:0x0084, B:43:0x008e, B:45:0x009c, B:47:0x00a7, B:49:0x00ab, B:52:0x00b8, B:54:0x0107, B:56:0x0116, B:58:0x011c, B:59:0x011f, B:61:0x012d, B:63:0x0135, B:65:0x013d, B:67:0x0147, B:68:0x014f, B:69:0x0159, B:78:0x0199, B:70:0x016d, B:72:0x0175, B:74:0x017d, B:76:0x0187, B:77:0x018f, B:55:0x010f, B:46:0x00a2, B:80:0x01b0, B:83:0x01b6, B:85:0x01c8, B:87:0x01d3, B:89:0x01db, B:91:0x01f1, B:90:0x01df, B:86:0x01ce, B:93:0x01f4, B:17:0x004b, B:19:0x0051, B:21:0x0057), top: B:98:0x0026 }] */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        float y;
        float f2;
        CircleImageView circleImageView = this.q;
        MaterialProgressDrawable materialProgressDrawable = this.s;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "167727861")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("167727861", new Object[]{this, motionEvent})).booleanValue();
        }
        try {
            int actionMasked = motionEvent.getActionMasked();
            int[] iArr = g.a;
            if (iArr[this.b.ordinal()] == 1 ? !(!isEnabled() || canChildScrollDown() || this.e) : !(!isEnabled() || canChildScrollUp() || this.e)) {
                if (actionMasked == 0) {
                    this.o = motionEvent.getPointerId(0);
                    this.n = false;
                    return true;
                }
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            if (actionMasked == 5) {
                                this.o = motionEvent.getPointerId(motionEvent.getActionIndex());
                                return true;
                            }
                            if (actionMasked == 6) {
                                f(motionEvent);
                                return true;
                            }
                        }
                        i = this.o;
                        if (i == -1) {
                            y = motionEvent.getY(motionEvent.findPointerIndex(i));
                            if (iArr[this.b.ordinal()] != 1) {
                                f2 = (y - this.k) * 0.5f;
                            } else {
                                f2 = (this.k - y) * 0.5f;
                            }
                            this.n = false;
                            if (f2 > this.g) {
                                g(true, true);
                            } else {
                                this.e = false;
                                materialProgressDrawable.c(BitmapDescriptorFactory.HUE_RED);
                                a(this.i, new d());
                                materialProgressDrawable.d(false);
                            }
                            this.o = -1;
                            return false;
                        }
                    } else {
                        int iFindPointerIndex = motionEvent.findPointerIndex(this.o);
                        if (iFindPointerIndex >= 0) {
                            float y2 = motionEvent.getY(iFindPointerIndex);
                            float f3 = iArr[this.b.ordinal()] != 1 ? (y2 - this.k) * 0.5f : (this.k - y2) * 0.5f;
                            if (this.n) {
                                materialProgressDrawable.d(true);
                                float f4 = f3 / this.g;
                                if (f4 >= BitmapDescriptorFactory.HUE_RED) {
                                    float fMin = Math.min(1.0f, Math.abs(f4));
                                    float fMax = (((float) Math.max(((double) fMin) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
                                    float fAbs = Math.abs(f3) - this.g;
                                    float f5 = this.x;
                                    double dMax = Math.max(BitmapDescriptorFactory.HUE_RED, Math.min(fAbs, f5 * 2.0f) / f5) / 4.0f;
                                    float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
                                    float f6 = f5 * fPow * 2.0f;
                                    int i2 = this.b == SwipyRefreshLayoutDirection.TOP ? this.mOriginalOffsetTop + ((int) ((f5 * fMin) + f6)) : this.mOriginalOffsetTop - ((int) ((f5 * fMin) + f6));
                                    if (circleImageView.getVisibility() != 0) {
                                        circleImageView.setVisibility(0);
                                    }
                                    WeakHashMap weakHashMap = ViewCompat.a;
                                    circleImageView.setScaleX(1.0f);
                                    circleImageView.setScaleY(1.0f);
                                    if (f3 < this.g) {
                                        if (materialProgressDrawable.getAlpha() > 76 && !e(this.v)) {
                                            ISurgeon iSurgeon2 = $surgeonFlag;
                                            if (InstrumentAPI.support(iSurgeon2, "-781038907")) {
                                                iSurgeon2.surgeon$dispatch("-781038907", new Object[]{this});
                                            } else {
                                                this.v = i(materialProgressDrawable.getAlpha(), 76);
                                            }
                                        }
                                        materialProgressDrawable.c(Math.min(0.8f, fMax * 0.8f));
                                        materialProgressDrawable.setArrowScale(Math.min(1.0f, fMax));
                                    } else if (materialProgressDrawable.getAlpha() < 255 && !e(this.w)) {
                                        ISurgeon iSurgeon3 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon3, "-631470777")) {
                                            iSurgeon3.surgeon$dispatch("-631470777", new Object[]{this});
                                        } else {
                                            this.w = i(materialProgressDrawable.getAlpha(), 255);
                                        }
                                    }
                                    materialProgressDrawable.setProgressRotation(((fPow * 2.0f) + ((fMax * 0.4f) - 0.25f)) * 0.5f);
                                    h(i2 - this.i, true);
                                    return true;
                                }
                            }
                        }
                    }
                    return true;
                }
                i = this.o;
                if (i == -1) {
                    y = motionEvent.getY(motionEvent.findPointerIndex(i));
                    if (iArr[this.b.ordinal()] != 1) {
                        f2 = (y - this.k) * 0.5f;
                    } else {
                        f2 = (this.k - y) * 0.5f;
                    }
                    this.n = false;
                    if (f2 > this.g) {
                        g(true, true);
                    } else {
                        this.e = false;
                        materialProgressDrawable.c(BitmapDescriptorFactory.HUE_RED);
                        a(this.i, new d());
                        materialProgressDrawable.d(false);
                    }
                    this.o = -1;
                    return false;
                }
            }
            return false;
        } catch (Exception e2) {
            e2.toString();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2111044689")) {
            iSurgeon.surgeon$dispatch("2111044689", new Object[]{this, Boolean.valueOf(z)});
        }
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2111200222")) {
            iSurgeon.surgeon$dispatch("2111200222", new Object[]{this, iArr});
        } else {
            setColorSchemeResources(iArr);
        }
    }

    public void setColorSchemeColors(int... iArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "44076046")) {
            iSurgeon.surgeon$dispatch("44076046", new Object[]{this, iArr});
        } else {
            b();
            this.s.setColorSchemeColors(iArr);
        }
    }

    public void setColorSchemeResources(int... iArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1810022947")) {
            iSurgeon.surgeon$dispatch("1810022947", new Object[]{this, iArr});
            return;
        }
        Resources resources = getResources();
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = resources.getColor(iArr[i]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDirection(SwipyRefreshLayoutDirection swipyRefreshLayoutDirection) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-747968775")) {
            iSurgeon.surgeon$dispatch("-747968775", new Object[]{this, swipyRefreshLayoutDirection});
            return;
        }
        if (swipyRefreshLayoutDirection == SwipyRefreshLayoutDirection.BOTH) {
            this.c = true;
        } else {
            this.c = false;
            this.b = swipyRefreshLayoutDirection;
        }
        if (g.a[this.b.ordinal()] != 1) {
            int i = -this.q.getMeasuredHeight();
            this.mOriginalOffsetTop = i;
            this.i = i;
        } else {
            int measuredHeight = getMeasuredHeight();
            this.mOriginalOffsetTop = measuredHeight;
            this.i = measuredHeight;
        }
    }

    public void setDistanceToTriggerSync(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1229071218")) {
            iSurgeon.surgeon$dispatch("-1229071218", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.g = i;
        }
    }

    public void setOnRefreshListener(h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-267051107")) {
            iSurgeon.surgeon$dispatch("-267051107", new Object[]{this, hVar});
        } else {
            this.d = hVar;
        }
    }

    public void setProgressBackgroundColor(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "815446707")) {
            iSurgeon.surgeon$dispatch("815446707", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.q.setBackgroundColor(i);
            this.s.setBackgroundColor(getResources().getColor(i));
        }
    }

    public void setRefreshing(boolean z) {
        CircleImageView circleImageView = this.q;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "761059049")) {
            iSurgeon.surgeon$dispatch("761059049", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (!z || this.e == z) {
            g(z, false);
            return;
        }
        this.e = z;
        int i = g.a[this.b.ordinal()];
        float f2 = this.x;
        h((i != 1 ? (int) (f2 - Math.abs(this.mOriginalOffsetTop)) : getMeasuredHeight() - ((int) f2)) - this.i, true);
        this.y = false;
        a aVar = this.B;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1341211807")) {
            iSurgeon2.surgeon$dispatch("1341211807", new Object[]{this, aVar});
            return;
        }
        circleImageView.setVisibility(0);
        this.s.setAlpha(255);
        com.lazada.msg.ui.view.refresh.e eVar = new com.lazada.msg.ui.view.refresh.e(this);
        this.t = eVar;
        eVar.setDuration(this.h);
        if (aVar != null) {
            circleImageView.setAnimationListener(aVar);
        }
        circleImageView.clearAnimation();
        circleImageView.startAnimation(this.t);
    }

    public void setSize(int i) {
        MaterialProgressDrawable materialProgressDrawable = this.s;
        CircleImageView circleImageView = this.q;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2047350066")) {
            iSurgeon.surgeon$dispatch("2047350066", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        if (i == 0 || i == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i == 0) {
                int i2 = (int) (displayMetrics.density * 56.0f);
                this.z = i2;
                this.A = i2;
            } else {
                int i3 = (int) (displayMetrics.density * 40.0f);
                this.z = i3;
                this.A = i3;
            }
            circleImageView.setImageDrawable(null);
            materialProgressDrawable.e(i);
            circleImageView.setImageDrawable(materialProgressDrawable);
        }
    }

    public SwipyRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = false;
        this.g = -1.0f;
        this.j = false;
        this.o = -1;
        this.r = -1;
        this.B = new a();
        this.C = new e();
        this.D = new f();
        this.f = ViewConfiguration.get(context).getScaledTouchSlop();
        this.h = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.p = new DecelerateInterpolator(2.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, E);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.A3);
        SwipyRefreshLayoutDirection fromInt = SwipyRefreshLayoutDirection.getFromInt(typedArrayObtainStyledAttributes2.getInt(0, 0));
        if (fromInt != SwipyRefreshLayoutDirection.BOTH) {
            this.b = fromInt;
            this.c = false;
        } else {
            this.b = SwipyRefreshLayoutDirection.TOP;
            this.c = true;
        }
        typedArrayObtainStyledAttributes2.recycle();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int i = (int) (displayMetrics.density * 40.0f);
        this.z = i;
        this.A = i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1491351832")) {
            iSurgeon.surgeon$dispatch("-1491351832", new Object[]{this});
        } else {
            this.q = new CircleImageView(getContext(), -328966, 20.0f);
            MaterialProgressDrawable materialProgressDrawable = new MaterialProgressDrawable(getContext(), this);
            this.s = materialProgressDrawable;
            materialProgressDrawable.setBackgroundColor(-328966);
            this.q.setImageDrawable(this.s);
            this.q.setVisibility(8);
            addView(this.q);
        }
        ViewCompat.s(this);
        this.x = displayMetrics.density * 64.0f;
    }
}
