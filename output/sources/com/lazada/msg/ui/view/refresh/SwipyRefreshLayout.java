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
import androidx.core.view.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.uc.webview.export.extension.UCCore;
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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f48549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SwipyRefreshLayoutDirection f48550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f48551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f48552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f48553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f48554f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f48555g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f48556h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f48557i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f48558j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f48559k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f48560l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f48561m;
    protected int mFrom;
    protected int mOriginalOffsetTop;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f48562n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f48563o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final DecelerateInterpolator f48564p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final CircleImageView f48565q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f48566r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final MaterialProgressDrawable f48567s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public com.lazada.msg.ui.view.refresh.e f48568t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public b f48569u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Animation f48570v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Animation f48571w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final float f48572x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f48573y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f48574z;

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
            if (swipyRefreshLayout.f48553e) {
                swipyRefreshLayout.f48567s.setAlpha(CommonSearchBar.STROKE_ALPHA_OPAQUE);
                swipyRefreshLayout.f48567s.start();
                if (swipyRefreshLayout.f48573y && swipyRefreshLayout.f48552d != null) {
                    swipyRefreshLayout.f48552d.a(swipyRefreshLayout.f48550b);
                }
            } else {
                swipyRefreshLayout.f48567s.stop();
                swipyRefreshLayout.f48565q.setVisibility(8);
                swipyRefreshLayout.setColorViewAlpha(CommonSearchBar.STROKE_ALPHA_OPAQUE);
                if (SwipyRefreshLayout.access$700(swipyRefreshLayout)) {
                    swipyRefreshLayout.setAnimationProgress(0.0f);
                } else {
                    swipyRefreshLayout.h(swipyRefreshLayout.mOriginalOffsetTop - swipyRefreshLayout.f48557i, true);
                }
            }
            swipyRefreshLayout.f48557i = swipyRefreshLayout.f48565q.getTop();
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
        public final void applyTransformation(float f12, Transformation transformation) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1976028849")) {
                iSurgeon.surgeon$dispatch("-1976028849", new Object[]{this, Float.valueOf(f12), transformation});
            } else {
                SwipyRefreshLayout.this.setAnimationProgress(1.0f - f12);
            }
        }
    }

    public class c extends Animation {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f48577a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f48578b;

        public c(int i12, int i13) {
            this.f48577a = i12;
            this.f48578b = i13;
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f12, Transformation transformation) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-671635120")) {
                iSurgeon.surgeon$dispatch("-671635120", new Object[]{this, Float.valueOf(f12), transformation});
                return;
            }
            MaterialProgressDrawable materialProgressDrawable = SwipyRefreshLayout.this.f48567s;
            int i12 = this.f48577a;
            materialProgressDrawable.setAlpha((int) (((this.f48578b - i12) * f12) + i12));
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
        public final void applyTransformation(float f12, Transformation transformation) {
            float fAbs;
            int measuredHeight;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1937152338")) {
                iSurgeon.surgeon$dispatch("1937152338", new Object[]{this, Float.valueOf(f12), transformation});
                return;
            }
            SwipyRefreshLayout swipyRefreshLayout = SwipyRefreshLayout.this;
            if (!SwipyRefreshLayout.access$1200(swipyRefreshLayout)) {
                if (g.f48583a[swipyRefreshLayout.f48550b.ordinal()] != 1) {
                    fAbs = swipyRefreshLayout.f48572x - Math.abs(swipyRefreshLayout.mOriginalOffsetTop);
                } else {
                    measuredHeight = swipyRefreshLayout.getMeasuredHeight() - ((int) swipyRefreshLayout.f48572x);
                }
                int i12 = swipyRefreshLayout.mFrom;
                swipyRefreshLayout.h((i12 + ((int) ((measuredHeight - i12) * f12))) - swipyRefreshLayout.f48565q.getTop(), false);
            }
            fAbs = swipyRefreshLayout.f48572x;
            measuredHeight = (int) fAbs;
            int i13 = swipyRefreshLayout.mFrom;
            swipyRefreshLayout.h((i13 + ((int) ((measuredHeight - i13) * f12))) - swipyRefreshLayout.f48565q.getTop(), false);
        }
    }

    public class f extends Animation {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public f() {
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f12, Transformation transformation) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1053421229")) {
                iSurgeon.surgeon$dispatch("-1053421229", new Object[]{this, Float.valueOf(f12), transformation});
            } else {
                SwipyRefreshLayout.access$1400(SwipyRefreshLayout.this, f12);
            }
        }
    }

    public static /* synthetic */ class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f48583a;

        static {
            int[] iArr = new int[SwipyRefreshLayoutDirection.values().length];
            f48583a = iArr;
            try {
                iArr[SwipyRefreshLayoutDirection.BOTTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f48583a[SwipyRefreshLayoutDirection.TOP.ordinal()] = 2;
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

    public static void access$1400(SwipyRefreshLayout swipyRefreshLayout, float f12) {
        swipyRefreshLayout.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1480619518")) {
            iSurgeon.surgeon$dispatch("-1480619518", new Object[]{swipyRefreshLayout, Float.valueOf(f12)});
        } else {
            int i12 = swipyRefreshLayout.mFrom;
            swipyRefreshLayout.h((i12 + ((int) ((swipyRefreshLayout.mOriginalOffsetTop - i12) * f12))) - swipyRefreshLayout.f48565q.getTop(), false);
        }
    }

    public static /* synthetic */ float access$1500(SwipyRefreshLayout swipyRefreshLayout) {
        swipyRefreshLayout.getClass();
        return 0.0f;
    }

    public static /* synthetic */ boolean access$700(SwipyRefreshLayout swipyRefreshLayout) {
        swipyRefreshLayout.getClass();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAnimationProgress(float f12) {
        CircleImageView circleImageView = this.f48565q;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1860624999")) {
            iSurgeon.surgeon$dispatch("-1860624999", new Object[]{this, Float.valueOf(f12)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1250568890") ? ((Boolean) iSurgeon2.surgeon$dispatch("-1250568890", new Object[]{this})).booleanValue() : false) {
            setColorViewAlpha((int) (f12 * 255.0f));
            return;
        }
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        circleImageView.setScaleX(f12);
        circleImageView.setScaleY(f12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setColorViewAlpha(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "495194247")) {
            iSurgeon.surgeon$dispatch("495194247", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f48565q.getBackground().setAlpha(i12);
            this.f48567s.setAlpha(i12);
        }
    }

    private void setRawDirection(SwipyRefreshLayoutDirection swipyRefreshLayoutDirection) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1171076773")) {
            iSurgeon.surgeon$dispatch("-1171076773", new Object[]{this, swipyRefreshLayoutDirection});
            return;
        }
        if (this.f48550b == swipyRefreshLayoutDirection) {
            return;
        }
        this.f48550b = swipyRefreshLayoutDirection;
        if (g.f48583a[swipyRefreshLayoutDirection.ordinal()] != 1) {
            int i12 = -this.f48565q.getMeasuredHeight();
            this.mOriginalOffsetTop = i12;
            this.f48557i = i12;
        } else {
            int measuredHeight = getMeasuredHeight();
            this.mOriginalOffsetTop = measuredHeight;
            this.f48557i = measuredHeight;
        }
    }

    public final void a(int i12, d dVar) {
        CircleImageView circleImageView = this.f48565q;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-340129163")) {
            iSurgeon.surgeon$dispatch("-340129163", new Object[]{this, Integer.valueOf(i12), dVar});
            return;
        }
        this.mFrom = i12;
        f fVar = this.D;
        fVar.reset();
        fVar.setDuration(200L);
        fVar.setInterpolator(this.f48564p);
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
        if (this.f48549a == null) {
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                View childAt = getChildAt(i12);
                if (!childAt.equals(this.f48565q)) {
                    this.f48549a = childAt;
                    break;
                }
            }
        }
        if (this.f48555g != -1.0f || getParent() == null || ((View) getParent()).getHeight() <= 0) {
            return;
        }
        this.f48555g = (int) Math.min(((View) getParent()).getHeight() * 0.2f, getResources().getDisplayMetrics().density * 40.0f);
    }

    public final float c(MotionEvent motionEvent, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2016303348")) {
            return ((Float) iSurgeon.surgeon$dispatch("2016303348", new Object[]{this, motionEvent, Integer.valueOf(i12)})).floatValue();
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i12);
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
        View view = this.f48549a;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        return view.canScrollVertically(1);
    }

    public boolean canChildScrollUp() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "236656998")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("236656998", new Object[]{this})).booleanValue();
        }
        View view = this.f48549a;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        return view.canScrollVertically(-1);
    }

    public final float d(MotionEvent motionEvent, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1927864011")) {
            return ((Float) iSurgeon.surgeon$dispatch("-1927864011", new Object[]{this, motionEvent, Integer.valueOf(i12)})).floatValue();
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i12);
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
        if (motionEvent.getPointerId(actionIndex) == this.f48563o) {
            this.f48563o = motionEvent.getPointerId(actionIndex != 0 ? 0 : 1);
        }
    }

    public final void g(boolean z12, boolean z13) {
        CircleImageView circleImageView = this.f48565q;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2118039819")) {
            iSurgeon.surgeon$dispatch("2118039819", new Object[]{this, Boolean.valueOf(z12), Boolean.valueOf(z13)});
            return;
        }
        if (this.f48553e != z12) {
            this.f48573y = z13;
            b();
            this.f48553e = z12;
            a aVar = this.B;
            if (!z12) {
                j(aVar);
                return;
            }
            int i12 = this.f48557i;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "435630717")) {
                iSurgeon2.surgeon$dispatch("435630717", new Object[]{this, Integer.valueOf(i12), aVar});
                return;
            }
            this.mFrom = i12;
            e eVar = this.C;
            eVar.reset();
            eVar.setDuration(200L);
            eVar.setInterpolator(this.f48564p);
            if (aVar != null) {
                circleImageView.setAnimationListener(aVar);
            }
            circleImageView.clearAnimation();
            circleImageView.startAnimation(eVar);
        }
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-970141901")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-970141901", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)})).intValue();
        }
        int i14 = this.f48566r;
        if (i14 < 0) {
            return i13;
        }
        if (i13 == i12 - 1) {
            return i14;
        }
        return i13 >= i14 ? i13 + 1 : i13;
    }

    public CircleImageView getCircleView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "220836997") ? (CircleImageView) iSurgeon.surgeon$dispatch("220836997", new Object[]{this}) : this.f48565q;
    }

    public SwipyRefreshLayoutDirection getDirection() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-219780407")) {
            return (SwipyRefreshLayoutDirection) iSurgeon.surgeon$dispatch("-219780407", new Object[]{this});
        }
        return this.f48551c ? SwipyRefreshLayoutDirection.BOTH : this.f48550b;
    }

    public final void h(int i12, boolean z12) {
        CircleImageView circleImageView = this.f48565q;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-422825806")) {
            iSurgeon.surgeon$dispatch("-422825806", new Object[]{this, Integer.valueOf(i12), Boolean.valueOf(z12)});
            return;
        }
        circleImageView.bringToFront();
        circleImageView.offsetTopAndBottom(i12);
        this.f48557i = circleImageView.getTop();
    }

    public final Animation i(int i12, int i13) {
        CircleImageView circleImageView = this.f48565q;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1397756118")) {
            return (Animation) iSurgeon.surgeon$dispatch("-1397756118", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
        }
        c cVar = new c(i12, i13);
        cVar.setDuration(300L);
        circleImageView.setAnimationListener(null);
        circleImageView.clearAnimation();
        circleImageView.startAnimation(cVar);
        return cVar;
    }

    public boolean isRefreshing() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-101496215") ? ((Boolean) iSurgeon.surgeon$dispatch("-101496215", new Object[]{this})).booleanValue() : this.f48553e;
    }

    public final void j(Animation.AnimationListener animationListener) {
        CircleImageView circleImageView = this.f48565q;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1686704922")) {
            iSurgeon.surgeon$dispatch("-1686704922", new Object[]{this, animationListener});
            return;
        }
        b bVar = new b();
        this.f48569u = bVar;
        bVar.setDuration(150L);
        circleImageView.setAnimationListener(animationListener);
        circleImageView.clearAnimation();
        circleImageView.startAnimation(this.f48569u);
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
        int[] iArr = g.f48583a;
        if (iArr[this.f48550b.ordinal()] == 1 ? !(!isEnabled() || ((!this.f48551c && canChildScrollDown()) || this.f48553e)) : !(!isEnabled() || ((!this.f48551c && canChildScrollUp()) || this.f48553e))) {
            if (actionMasked != 0) {
                if (actionMasked == 1) {
                    this.f48562n = false;
                    this.f48563o = -1;
                } else if (actionMasked != 2) {
                    if (actionMasked == 3) {
                        this.f48562n = false;
                        this.f48563o = -1;
                    } else if (actionMasked == 6) {
                        f(motionEvent);
                    }
                }
                return this.f48562n;
            }
            h(this.mOriginalOffsetTop - this.f48565q.getTop(), true);
            int pointerId = motionEvent.getPointerId(0);
            this.f48563o = pointerId;
            this.f48562n = false;
            float fD = d(motionEvent, pointerId);
            if (fD != -1.0f) {
                this.f48560l = fD;
                this.f48561m = c(motionEvent, this.f48563o);
            }
            int i12 = this.f48563o;
            if (i12 != -1) {
                float fD2 = d(motionEvent, i12);
                if (fD2 != -1.0f) {
                    if (this.f48551c) {
                        float f12 = this.f48560l;
                        if (fD2 > f12) {
                            setRawDirection(SwipyRefreshLayoutDirection.TOP);
                        } else if (fD2 < f12) {
                            setRawDirection(SwipyRefreshLayoutDirection.BOTTOM);
                        }
                        if ((this.f48550b == SwipyRefreshLayoutDirection.BOTTOM && canChildScrollDown()) || (this.f48550b == SwipyRefreshLayoutDirection.TOP && canChildScrollUp())) {
                            this.f48560l = fD2;
                            return false;
                        }
                    }
                    float f13 = iArr[this.f48550b.ordinal()] != 1 ? fD2 - this.f48560l : this.f48560l - fD2;
                    if (Math.abs(f13) > Math.abs(this.f48561m - c(motionEvent, this.f48563o))) {
                        float f14 = this.f48554f;
                        if (f13 > f14 && !this.f48562n) {
                            if (iArr[this.f48550b.ordinal()] != 1) {
                                this.f48559k = this.f48560l + f14;
                            } else {
                                this.f48559k = this.f48560l - f14;
                            }
                            this.f48562n = true;
                            this.f48567s.setAlpha(76);
                        }
                    }
                    return this.f48562n;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        CircleImageView circleImageView = this.f48565q;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "556969927")) {
            iSurgeon.surgeon$dispatch("556969927", new Object[]{this, Boolean.valueOf(z12), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.f48549a == null) {
            b();
        }
        View view = this.f48549a;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = circleImageView.getMeasuredWidth();
        int measuredHeight2 = circleImageView.getMeasuredHeight();
        int i16 = measuredWidth / 2;
        int i17 = measuredWidth2 / 2;
        int i18 = this.f48557i;
        circleImageView.layout(i16 - i17, i18, i16 + i17, measuredHeight2 + i18);
    }

    @Override // android.view.View
    public void onMeasure(int i12, int i13) {
        CircleImageView circleImageView = this.f48565q;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1642929877")) {
            iSurgeon.surgeon$dispatch("1642929877", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        super.onMeasure(i12, i13);
        if (this.f48549a == null) {
            b();
        }
        View view = this.f48549a;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), UCCore.VERIFY_POLICY_QUICK), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), UCCore.VERIFY_POLICY_QUICK));
        circleImageView.measure(View.MeasureSpec.makeMeasureSpec(this.f48574z, UCCore.VERIFY_POLICY_QUICK), View.MeasureSpec.makeMeasureSpec(this.A, UCCore.VERIFY_POLICY_QUICK));
        if (!this.f48558j) {
            this.f48558j = true;
            if (g.f48583a[this.f48550b.ordinal()] != 1) {
                int i14 = -circleImageView.getMeasuredHeight();
                this.mOriginalOffsetTop = i14;
                this.f48557i = i14;
            } else {
                int measuredHeight = getMeasuredHeight();
                this.mOriginalOffsetTop = measuredHeight;
                this.f48557i = measuredHeight;
            }
        }
        this.f48566r = -1;
        for (int i15 = 0; i15 < getChildCount(); i15++) {
            if (getChildAt(i15) == circleImageView) {
                this.f48566r = i15;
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
        int i12;
        float y12;
        float f12;
        CircleImageView circleImageView = this.f48565q;
        MaterialProgressDrawable materialProgressDrawable = this.f48567s;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "167727861")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("167727861", new Object[]{this, motionEvent})).booleanValue();
        }
        try {
            int actionMasked = motionEvent.getActionMasked();
            int[] iArr = g.f48583a;
            if (iArr[this.f48550b.ordinal()] == 1 ? !(!isEnabled() || canChildScrollDown() || this.f48553e) : !(!isEnabled() || canChildScrollUp() || this.f48553e)) {
                if (actionMasked == 0) {
                    this.f48563o = motionEvent.getPointerId(0);
                    this.f48562n = false;
                    return true;
                }
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            if (actionMasked == 5) {
                                this.f48563o = motionEvent.getPointerId(motionEvent.getActionIndex());
                                return true;
                            }
                            if (actionMasked == 6) {
                                f(motionEvent);
                                return true;
                            }
                        }
                        i12 = this.f48563o;
                        if (i12 == -1) {
                            y12 = motionEvent.getY(motionEvent.findPointerIndex(i12));
                            if (iArr[this.f48550b.ordinal()] != 1) {
                                f12 = (y12 - this.f48559k) * 0.5f;
                            } else {
                                f12 = (this.f48559k - y12) * 0.5f;
                            }
                            this.f48562n = false;
                            if (f12 > this.f48555g) {
                                g(true, true);
                            } else {
                                this.f48553e = false;
                                materialProgressDrawable.c(0.0f);
                                a(this.f48557i, new d());
                                materialProgressDrawable.d(false);
                            }
                            this.f48563o = -1;
                            return false;
                        }
                    } else {
                        int iFindPointerIndex = motionEvent.findPointerIndex(this.f48563o);
                        if (iFindPointerIndex >= 0) {
                            float y13 = motionEvent.getY(iFindPointerIndex);
                            float f13 = iArr[this.f48550b.ordinal()] != 1 ? (y13 - this.f48559k) * 0.5f : (this.f48559k - y13) * 0.5f;
                            if (this.f48562n) {
                                materialProgressDrawable.d(true);
                                float f14 = f13 / this.f48555g;
                                if (f14 >= 0.0f) {
                                    float fMin = Math.min(1.0f, Math.abs(f14));
                                    float fMax = (((float) Math.max(((double) fMin) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
                                    float fAbs = Math.abs(f13) - this.f48555g;
                                    float f15 = this.f48572x;
                                    double dMax = Math.max(0.0f, Math.min(fAbs, f15 * 2.0f) / f15) / 4.0f;
                                    float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
                                    float f16 = f15 * fPow * 2.0f;
                                    int i13 = this.f48550b == SwipyRefreshLayoutDirection.TOP ? this.mOriginalOffsetTop + ((int) ((f15 * fMin) + f16)) : this.mOriginalOffsetTop - ((int) ((f15 * fMin) + f16));
                                    if (circleImageView.getVisibility() != 0) {
                                        circleImageView.setVisibility(0);
                                    }
                                    WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                                    circleImageView.setScaleX(1.0f);
                                    circleImageView.setScaleY(1.0f);
                                    if (f13 < this.f48555g) {
                                        if (materialProgressDrawable.getAlpha() > 76 && !e(this.f48570v)) {
                                            ISurgeon iSurgeon2 = $surgeonFlag;
                                            if (InstrumentAPI.support(iSurgeon2, "-781038907")) {
                                                iSurgeon2.surgeon$dispatch("-781038907", new Object[]{this});
                                            } else {
                                                this.f48570v = i(materialProgressDrawable.getAlpha(), 76);
                                            }
                                        }
                                        materialProgressDrawable.c(Math.min(0.8f, fMax * 0.8f));
                                        materialProgressDrawable.setArrowScale(Math.min(1.0f, fMax));
                                    } else if (materialProgressDrawable.getAlpha() < 255 && !e(this.f48571w)) {
                                        ISurgeon iSurgeon3 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon3, "-631470777")) {
                                            iSurgeon3.surgeon$dispatch("-631470777", new Object[]{this});
                                        } else {
                                            this.f48571w = i(materialProgressDrawable.getAlpha(), CommonSearchBar.STROKE_ALPHA_OPAQUE);
                                        }
                                    }
                                    materialProgressDrawable.setProgressRotation(((fPow * 2.0f) + ((fMax * 0.4f) - 0.25f)) * 0.5f);
                                    h(i13 - this.f48557i, true);
                                    return true;
                                }
                            }
                        }
                    }
                    return true;
                }
                i12 = this.f48563o;
                if (i12 == -1) {
                    y12 = motionEvent.getY(motionEvent.findPointerIndex(i12));
                    if (iArr[this.f48550b.ordinal()] != 1) {
                        f12 = (y12 - this.f48559k) * 0.5f;
                    } else {
                        f12 = (this.f48559k - y12) * 0.5f;
                    }
                    this.f48562n = false;
                    if (f12 > this.f48555g) {
                        g(true, true);
                    } else {
                        this.f48553e = false;
                        materialProgressDrawable.c(0.0f);
                        a(this.f48557i, new d());
                        materialProgressDrawable.d(false);
                    }
                    this.f48563o = -1;
                    return false;
                }
            }
            return false;
        } catch (Exception e12) {
            e12.toString();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2111044689")) {
            iSurgeon.surgeon$dispatch("2111044689", new Object[]{this, Boolean.valueOf(z12)});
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
            this.f48567s.setColorSchemeColors(iArr);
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
        for (int i12 = 0; i12 < iArr.length; i12++) {
            iArr2[i12] = resources.getColor(iArr[i12]);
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
            this.f48551c = true;
        } else {
            this.f48551c = false;
            this.f48550b = swipyRefreshLayoutDirection;
        }
        if (g.f48583a[this.f48550b.ordinal()] != 1) {
            int i12 = -this.f48565q.getMeasuredHeight();
            this.mOriginalOffsetTop = i12;
            this.f48557i = i12;
        } else {
            int measuredHeight = getMeasuredHeight();
            this.mOriginalOffsetTop = measuredHeight;
            this.f48557i = measuredHeight;
        }
    }

    public void setDistanceToTriggerSync(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1229071218")) {
            iSurgeon.surgeon$dispatch("-1229071218", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f48555g = i12;
        }
    }

    public void setOnRefreshListener(h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-267051107")) {
            iSurgeon.surgeon$dispatch("-267051107", new Object[]{this, hVar});
        } else {
            this.f48552d = hVar;
        }
    }

    public void setProgressBackgroundColor(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "815446707")) {
            iSurgeon.surgeon$dispatch("815446707", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f48565q.setBackgroundColor(i12);
            this.f48567s.setBackgroundColor(getResources().getColor(i12));
        }
    }

    public void setRefreshing(boolean z12) {
        CircleImageView circleImageView = this.f48565q;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "761059049")) {
            iSurgeon.surgeon$dispatch("761059049", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        if (!z12 || this.f48553e == z12) {
            g(z12, false);
            return;
        }
        this.f48553e = z12;
        int i12 = g.f48583a[this.f48550b.ordinal()];
        float f12 = this.f48572x;
        h((i12 != 1 ? (int) (f12 - Math.abs(this.mOriginalOffsetTop)) : getMeasuredHeight() - ((int) f12)) - this.f48557i, true);
        this.f48573y = false;
        a aVar = this.B;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1341211807")) {
            iSurgeon2.surgeon$dispatch("1341211807", new Object[]{this, aVar});
            return;
        }
        circleImageView.setVisibility(0);
        this.f48567s.setAlpha(CommonSearchBar.STROKE_ALPHA_OPAQUE);
        com.lazada.msg.ui.view.refresh.e eVar = new com.lazada.msg.ui.view.refresh.e(this);
        this.f48568t = eVar;
        eVar.setDuration(this.f48556h);
        if (aVar != null) {
            circleImageView.setAnimationListener(aVar);
        }
        circleImageView.clearAnimation();
        circleImageView.startAnimation(this.f48568t);
    }

    public void setSize(int i12) {
        MaterialProgressDrawable materialProgressDrawable = this.f48567s;
        CircleImageView circleImageView = this.f48565q;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2047350066")) {
            iSurgeon.surgeon$dispatch("2047350066", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        if (i12 == 0 || i12 == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i12 == 0) {
                int i13 = (int) (displayMetrics.density * 56.0f);
                this.f48574z = i13;
                this.A = i13;
            } else {
                int i14 = (int) (displayMetrics.density * 40.0f);
                this.f48574z = i14;
                this.A = i14;
            }
            circleImageView.setImageDrawable(null);
            materialProgressDrawable.e(i12);
            circleImageView.setImageDrawable(materialProgressDrawable);
        }
    }

    public SwipyRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f48553e = false;
        this.f48555g = -1.0f;
        this.f48558j = false;
        this.f48563o = -1;
        this.f48566r = -1;
        this.B = new a();
        this.C = new e();
        this.D = new f();
        this.f48554f = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f48556h = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.f48564p = new DecelerateInterpolator(2.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, E);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.A3);
        SwipyRefreshLayoutDirection fromInt = SwipyRefreshLayoutDirection.getFromInt(typedArrayObtainStyledAttributes2.getInt(0, 0));
        if (fromInt != SwipyRefreshLayoutDirection.BOTH) {
            this.f48550b = fromInt;
            this.f48551c = false;
        } else {
            this.f48550b = SwipyRefreshLayoutDirection.TOP;
            this.f48551c = true;
        }
        typedArrayObtainStyledAttributes2.recycle();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int i12 = (int) (displayMetrics.density * 40.0f);
        this.f48574z = i12;
        this.A = i12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1491351832")) {
            iSurgeon.surgeon$dispatch("-1491351832", new Object[]{this});
        } else {
            this.f48565q = new CircleImageView(getContext(), -328966, 20.0f);
            MaterialProgressDrawable materialProgressDrawable = new MaterialProgressDrawable(getContext(), this);
            this.f48567s = materialProgressDrawable;
            materialProgressDrawable.setBackgroundColor(-328966);
            this.f48565q.setImageDrawable(this.f48567s);
            this.f48565q.setVisibility(8);
            addView(this.f48565q);
        }
        ViewCompat.s(this);
        this.f48572x = displayMetrics.density * 64.0f;
    }
}
