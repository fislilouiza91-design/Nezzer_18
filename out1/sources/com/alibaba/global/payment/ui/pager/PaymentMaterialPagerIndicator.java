package com.alibaba.global.payment.ui.pager;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PaymentMaterialPagerIndicator extends View implements ViewPager.h, View.OnAttachStateChangeListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String TAG = "PaymentMaterialPagerIndicator";
    public final Path A;
    public final Path B;
    public final Path C;
    public final Path D;
    public final RectF E;
    public c F;
    public d[] G;
    public final h2.b H;
    public ViewPager.h I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f11289c;
    float controlX1;
    float controlX2;
    float controlY1;
    float controlY2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f11290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f11291e;
    float endX1;
    float endX2;
    float endY1;
    float endY2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f11292f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f11293g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f11294h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f11295i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f11296j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ViewPager f11297k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11298l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11299m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11300n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f11301o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f11302p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float[] f11303q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float[] f11304r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f11305s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f11306t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float[] f11307u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f11308v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f11309w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Paint f11310x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Paint f11311y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Paint f11312z;

    public class a extends DataSetObserver {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-890358746")) {
                iSurgeon.surgeon$dispatch("-890358746", new Object[]{this});
                return;
            }
            PaymentMaterialPagerIndicator paymentMaterialPagerIndicator = PaymentMaterialPagerIndicator.this;
            if (paymentMaterialPagerIndicator.f11297k.getAdapter().getCount() > 0) {
                paymentMaterialPagerIndicator.setPageCount(paymentMaterialPagerIndicator.f11297k.getAdapter().getCount());
            }
        }
    }

    public class b extends g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.ui.pager.PaymentMaterialPagerIndicator.g
        public final boolean a(float f10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "354182041")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("354182041", new Object[]{this, Float.valueOf(f10)})).booleanValue();
            }
            return f10 < this.f11327a;
        }
    }

    public class c extends e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ PaymentMaterialPagerIndicator f11314c;

        public class a implements ValueAnimator.AnimatorUpdateListener {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1202990020")) {
                    iSurgeon.surgeon$dispatch("-1202990020", new Object[]{this, valueAnimator});
                    return;
                }
                c cVar = c.this;
                cVar.f11314c.f11305s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                PaymentMaterialPagerIndicator paymentMaterialPagerIndicator = cVar.f11314c;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                ViewCompat.d.k(paymentMaterialPagerIndicator);
                for (d dVar : cVar.f11314c.G) {
                    dVar.a(cVar.f11314c.f11305s);
                }
            }
        }

        public class b implements ValueAnimator.AnimatorUpdateListener {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public b() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1182652645")) {
                    iSurgeon.surgeon$dispatch("-1182652645", new Object[]{this, valueAnimator});
                    return;
                }
                c cVar = c.this;
                cVar.f11314c.f11306t = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                PaymentMaterialPagerIndicator paymentMaterialPagerIndicator = cVar.f11314c;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                ViewCompat.d.k(paymentMaterialPagerIndicator);
                for (d dVar : cVar.f11314c.G) {
                    dVar.a(cVar.f11314c.f11306t);
                }
            }
        }

        /* JADX INFO: renamed from: com.alibaba.global.payment.ui.pager.PaymentMaterialPagerIndicator$c$c, reason: collision with other inner class name */
        public class C0094c extends AnimatorListenerAdapter {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int[] f11317a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ float f11318b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ float f11319c;

            public C0094c(int[] iArr, float f10, float f11) {
                this.f11317a = iArr;
                this.f11318b = f10;
                this.f11319c = f11;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1891107287")) {
                    iSurgeon.surgeon$dispatch("-1891107287", new Object[]{this, animator});
                    return;
                }
                c cVar = c.this;
                cVar.f11314c.f11305s = -1.0f;
                cVar.f11314c.f11306t = -1.0f;
                PaymentMaterialPagerIndicator paymentMaterialPagerIndicator = cVar.f11314c;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                ViewCompat.d.k(paymentMaterialPagerIndicator);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-2027338430")) {
                    iSurgeon.surgeon$dispatch("-2027338430", new Object[]{this, animator});
                    return;
                }
                c cVar = c.this;
                PaymentMaterialPagerIndicator.access$1400(cVar.f11314c);
                PaymentMaterialPagerIndicator.access$1500(cVar.f11314c);
                for (int i10 : this.f11317a) {
                    PaymentMaterialPagerIndicator.access$1600(cVar.f11314c, i10, 1.0E-5f);
                }
                cVar.f11314c.f11305s = this.f11318b;
                cVar.f11314c.f11306t = this.f11319c;
                PaymentMaterialPagerIndicator paymentMaterialPagerIndicator = cVar.f11314c;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                ViewCompat.d.k(paymentMaterialPagerIndicator);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(PaymentMaterialPagerIndicator paymentMaterialPagerIndicator, int i10, int i11, int i12, g gVar) {
            float fMin;
            float f10;
            float f11;
            float f12;
            float fMax;
            float f13;
            float f14;
            float f15;
            int i13;
            int i14;
            super(gVar);
            int i15 = 0;
            this.f11314c = paymentMaterialPagerIndicator;
            setDuration(paymentMaterialPagerIndicator.f11292f);
            setInterpolator(paymentMaterialPagerIndicator.H);
            if (i11 > i10) {
                fMin = Math.min(paymentMaterialPagerIndicator.f11303q[i10], paymentMaterialPagerIndicator.f11301o);
                f10 = paymentMaterialPagerIndicator.f11290d;
            } else {
                fMin = paymentMaterialPagerIndicator.f11303q[i11];
                f10 = paymentMaterialPagerIndicator.f11290d;
            }
            float f16 = fMin - f10;
            if (i11 > i10) {
                f11 = paymentMaterialPagerIndicator.f11303q[i11];
                f12 = paymentMaterialPagerIndicator.f11290d;
            } else {
                f11 = paymentMaterialPagerIndicator.f11303q[i11];
                f12 = paymentMaterialPagerIndicator.f11290d;
            }
            float f17 = f11 - f12;
            if (i11 > i10) {
                fMax = paymentMaterialPagerIndicator.f11303q[i11];
                f13 = paymentMaterialPagerIndicator.f11290d;
            } else {
                fMax = Math.max(paymentMaterialPagerIndicator.f11303q[i10], paymentMaterialPagerIndicator.f11301o);
                f13 = paymentMaterialPagerIndicator.f11290d;
            }
            float f18 = f13 + fMax;
            if (i11 > i10) {
                f14 = paymentMaterialPagerIndicator.f11303q[i11];
                f15 = paymentMaterialPagerIndicator.f11290d;
            } else {
                f14 = paymentMaterialPagerIndicator.f11303q[i11];
                f15 = paymentMaterialPagerIndicator.f11290d;
            }
            float f19 = f15 + f14;
            paymentMaterialPagerIndicator.G = new d[i12];
            int[] iArr = new int[i12];
            if (f16 != f17) {
                setFloatValues(f16, f17);
                while (i15 < i12) {
                    if (paymentMaterialPagerIndicator.f11303q != null && paymentMaterialPagerIndicator.f11303q.length > 0 && paymentMaterialPagerIndicator.f11303q.length > (i14 = i10 + i15)) {
                        paymentMaterialPagerIndicator.G[i15] = paymentMaterialPagerIndicator.new d(i14, new f(paymentMaterialPagerIndicator.f11303q[i14]));
                        iArr[i15] = i14;
                    }
                    i15++;
                }
                addUpdateListener(new a());
            } else {
                setFloatValues(f18, f19);
                while (i15 < i12) {
                    if (paymentMaterialPagerIndicator.f11303q != null && paymentMaterialPagerIndicator.f11303q.length > 0 && paymentMaterialPagerIndicator.f11303q.length > (i13 = i10 - i15)) {
                        paymentMaterialPagerIndicator.G[i15] = paymentMaterialPagerIndicator.new d(i13, new b(paymentMaterialPagerIndicator.f11303q[i13]));
                        iArr[i15] = i13;
                    }
                    i15++;
                }
                addUpdateListener(new b());
            }
            addListener(new C0094c(iArr, f16, f18));
        }
    }

    public class d extends e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11321c;

        public class a implements ValueAnimator.AnimatorUpdateListener {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-268808608")) {
                    iSurgeon.surgeon$dispatch("-268808608", new Object[]{this, valueAnimator});
                } else {
                    d dVar = d.this;
                    PaymentMaterialPagerIndicator.access$1600(PaymentMaterialPagerIndicator.this, dVar.f11321c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            }
        }

        public class b extends AnimatorListenerAdapter {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public b() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-414565778")) {
                    iSurgeon.surgeon$dispatch("-414565778", new Object[]{this, animator});
                    return;
                }
                d dVar = d.this;
                PaymentMaterialPagerIndicator.access$1600(PaymentMaterialPagerIndicator.this, dVar.f11321c, 0.0f);
                PaymentMaterialPagerIndicator paymentMaterialPagerIndicator = PaymentMaterialPagerIndicator.this;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                ViewCompat.d.k(paymentMaterialPagerIndicator);
            }
        }

        public d(int i10, g gVar) {
            super(gVar);
            setFloatValues(1.0E-5f, 1.0f);
            this.f11321c = i10;
            setDuration(PaymentMaterialPagerIndicator.this.f11292f);
            setInterpolator(PaymentMaterialPagerIndicator.this.H);
            addUpdateListener(new a());
            addListener(new b());
        }
    }

    public abstract class e extends ValueAnimator {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f11325a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g f11326b;

        public e(g gVar) {
            this.f11326b = gVar;
        }

        public final void a(float f10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1182340550")) {
                iSurgeon.surgeon$dispatch("-1182340550", new Object[]{this, Float.valueOf(f10)});
            } else {
                if (this.f11325a || !this.f11326b.a(f10)) {
                    return;
                }
                start();
                this.f11325a = true;
            }
        }
    }

    public class f extends g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.ui.pager.PaymentMaterialPagerIndicator.g
        public final boolean a(float f10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1226380772")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1226380772", new Object[]{this, Float.valueOf(f10)})).booleanValue();
            }
            return f10 > this.f11327a;
        }
    }

    public abstract class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f11327a;

        public g(float f10) {
            this.f11327a = f10;
        }

        public abstract boolean a(float f10);
    }

    public PaymentMaterialPagerIndicator(Context context) {
        this(context, null, 0);
    }

    public static void access$1400(PaymentMaterialPagerIndicator paymentMaterialPagerIndicator) {
        paymentMaterialPagerIndicator.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "690312897")) {
            iSurgeon.surgeon$dispatch("690312897", new Object[]{paymentMaterialPagerIndicator});
        }
    }

    public static void access$1500(PaymentMaterialPagerIndicator paymentMaterialPagerIndicator) {
        paymentMaterialPagerIndicator.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1370210936")) {
            iSurgeon.surgeon$dispatch("-1370210936", new Object[]{paymentMaterialPagerIndicator});
            return;
        }
        Arrays.fill(paymentMaterialPagerIndicator.f11304r, 0.0f);
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        ViewCompat.d.k(paymentMaterialPagerIndicator);
    }

    public static void access$1600(PaymentMaterialPagerIndicator paymentMaterialPagerIndicator, int i10, float f10) {
        paymentMaterialPagerIndicator.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-415012221")) {
            iSurgeon.surgeon$dispatch("-415012221", new Object[]{paymentMaterialPagerIndicator, Integer.valueOf(i10), Float.valueOf(f10)});
            return;
        }
        float[] fArr = paymentMaterialPagerIndicator.f11307u;
        if (fArr == null || fArr.length <= 0 || i10 >= fArr.length) {
            return;
        }
        fArr[i10] = f10;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        ViewCompat.d.k(paymentMaterialPagerIndicator);
    }

    private int getDesiredHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "631036900") ? ((Integer) iSurgeon.surgeon$dispatch("631036900", new Object[]{this})).intValue() : getPaddingBottom() + getPaddingTop() + this.f11287a;
    }

    private int getDesiredWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2010393727") ? ((Integer) iSurgeon.surgeon$dispatch("2010393727", new Object[]{this})).intValue() : getPaddingRight() + getPaddingLeft() + getRequiredWidth();
    }

    private int getRequiredWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1453836002")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1453836002", new Object[]{this})).intValue();
        }
        int i10 = this.f11298l;
        return ((i10 - 1) * this.f11288b) + (this.f11287a * i10);
    }

    private Path getRetreatingJoinPath() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2055057610")) {
            return (Path) iSurgeon.surgeon$dispatch("-2055057610", new Object[]{this});
        }
        Path path = this.B;
        path.rewind();
        RectF rectF = this.E;
        rectF.set(this.f11305s, this.f11293g, this.f11306t, this.f11295i);
        float f10 = this.f11290d;
        path.addRoundRect(rectF, f10, f10, Path.Direction.CW);
        return path;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPageCount(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2088549637")) {
            iSurgeon.surgeon$dispatch("2088549637", new Object[]{this, Integer.valueOf(i10)});
        } else {
            if (i10 <= 0) {
                return;
            }
            this.f11298l = i10;
            b();
            requestLayout();
        }
    }

    private void setSelectedPage(int i10) {
        int i11;
        ValueAnimator valueAnimator;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1591038593")) {
            iSurgeon.surgeon$dispatch("1591038593", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        int i12 = this.f11299m;
        if (i10 != i12) {
            this.f11309w = true;
            this.f11300n = i12;
            this.f11299m = i10;
            int iAbs = Math.abs(i10 - i12);
            if (iAbs > 1) {
                if (i10 > this.f11300n) {
                    for (int i13 = 0; i13 < iAbs; i13++) {
                        d(1.0f, this.f11300n + i13);
                    }
                } else {
                    for (int i14 = -1; i14 > (-iAbs); i14--) {
                        d(1.0f, this.f11300n + i14);
                    }
                }
            }
            float[] fArr = this.f11303q;
            if (fArr != null && fArr.length > 0 && i10 < fArr.length && (i11 = this.f11300n) < fArr.length) {
                float f10 = fArr[i10];
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2116213900")) {
                    valueAnimator = (ValueAnimator) iSurgeon2.surgeon$dispatch("-2116213900", new Object[]{this, Float.valueOf(f10), Integer.valueOf(i11), Integer.valueOf(i10), Integer.valueOf(iAbs)});
                } else {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f11301o, f10);
                    c cVar = new c(this, i11, i10, iAbs, i10 > i11 ? new f(f10 - ((f10 - this.f11301o) * 0.25f)) : new b(androidx.appcompat.graphics.drawable.a.a(this.f11301o, f10, 0.25f, f10)));
                    this.F = cVar;
                    cVar.addListener(new com.alibaba.global.payment.ui.pager.b(this));
                    valueAnimatorOfFloat.addUpdateListener(new com.alibaba.global.payment.ui.pager.c(this));
                    valueAnimatorOfFloat.addListener(new com.alibaba.global.payment.ui.pager.d(this));
                    boolean z10 = this.f11302p;
                    long j10 = this.f11289c;
                    valueAnimatorOfFloat.setStartDelay(z10 ? j10 / 4 : 0L);
                    valueAnimatorOfFloat.setDuration((j10 * 3) / 4);
                    valueAnimatorOfFloat.setInterpolator(this.H);
                    valueAnimator = valueAnimatorOfFloat;
                }
                valueAnimator.start();
            }
        }
    }

    public final Path a(int i10, float f10, float f11, float f12, float f13) {
        RectF rectF;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        Path path;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2044125068")) {
            return (Path) iSurgeon.surgeon$dispatch("2044125068", new Object[]{this, Integer.valueOf(i10), Float.valueOf(f10), Float.valueOf(f11), Float.valueOf(f12), Float.valueOf(f13)});
        }
        Path path2 = this.B;
        path2.rewind();
        float f20 = this.f11290d;
        if ((f12 == 0.0f || f12 == -1.0f) && f13 == 0.0f && (i10 != this.f11299m || !this.f11302p)) {
            path2.addCircle(this.f11303q[i10], this.f11294h, f20, Path.Direction.CW);
        }
        int i11 = this.f11288b;
        RectF rectF2 = this.E;
        if (f12 <= 0.0f || f12 > 0.5f || this.f11305s != -1.0f) {
            rectF = rectF2;
            f14 = f10;
            f15 = f11;
            f16 = 0.5f;
            f17 = 90.0f;
            f18 = -1.0f;
        } else {
            Path path3 = this.C;
            path3.rewind();
            path3.moveTo(f10, this.f11295i);
            f18 = -1.0f;
            rectF2.set(f10 - f20, this.f11293g, f10 + f20, this.f11295i);
            path3.arcTo(rectF2, 90.0f, 180.0f, true);
            float f21 = (i11 * f12) + f10 + f20;
            this.endX1 = f21;
            float f22 = this.f11294h;
            this.endY1 = f22;
            float f23 = this.f11291e;
            float f24 = f10 + f23;
            this.controlX1 = f24;
            float f25 = this.f11293g;
            this.controlY1 = f25;
            this.controlX2 = f21;
            float f26 = f22 - f23;
            this.controlY2 = f26;
            path3.cubicTo(f24, f25, f21, f26, f21, f22);
            this.endX2 = f10;
            float f27 = this.f11295i;
            this.endY2 = f27;
            float f28 = this.endX1;
            this.controlX1 = f28;
            float f29 = this.endY1 + f23;
            this.controlY1 = f29;
            float f30 = f10 + f23;
            this.controlX2 = f30;
            this.controlY2 = f27;
            rectF = rectF2;
            f16 = 0.5f;
            f17 = 90.0f;
            path3.cubicTo(f28, f29, f30, f27, f10, f27);
            int i12 = Build.VERSION.SDK_INT;
            if (i12 < 24) {
                path2.op(path3, Path.Op.UNION);
            } else {
                path2.addPath(path3);
            }
            Path path4 = this.D;
            path4.rewind();
            path4.moveTo(f11, this.f11295i);
            rectF.set(f11 - f20, this.f11293g, f11 + f20, this.f11295i);
            path4.arcTo(rectF, 90.0f, -180.0f, true);
            float f31 = (f11 - f20) - (i11 * f12);
            this.endX1 = f31;
            float f32 = this.f11294h;
            this.endY1 = f32;
            float f33 = f11 - f23;
            this.controlX1 = f33;
            float f34 = this.f11293g;
            this.controlY1 = f34;
            this.controlX2 = f31;
            float f35 = f32 - f23;
            this.controlY2 = f35;
            path4.cubicTo(f33, f34, f31, f35, f31, f32);
            this.endX2 = f11;
            float f36 = this.f11295i;
            this.endY2 = f36;
            float f37 = this.endX1;
            this.controlX1 = f37;
            float f38 = this.endY1 + f23;
            this.controlY1 = f38;
            float f39 = f11 - f23;
            this.controlX2 = f39;
            this.controlY2 = f36;
            f14 = f10;
            path4.cubicTo(f37, f38, f39, f36, f11, f36);
            f15 = f11;
            if (i12 < 24) {
                path2.op(path4, Path.Op.UNION);
            } else {
                path2.addPath(path4);
            }
        }
        if (f12 <= f16 || f12 >= 1.0f || this.f11305s != f18) {
            f19 = f14;
            path = path2;
        } else {
            float f40 = (f12 - 0.2f) * 1.25f;
            path2.moveTo(f14, this.f11295i);
            rectF.set(f14 - f20, this.f11293g, f14 + f20, this.f11295i);
            path2.arcTo(rectF, f17, 180.0f, true);
            float f41 = f14 + f20 + (i11 / 2);
            this.endX1 = f41;
            float f42 = this.f11294h - (f40 * f20);
            this.endY1 = f42;
            float f43 = f41 - (f40 * f20);
            this.controlX1 = f43;
            float f44 = this.f11293g;
            this.controlY1 = f44;
            float f45 = 1.0f - f40;
            float f46 = f41 - (f45 * f20);
            this.controlX2 = f46;
            this.controlY2 = f42;
            path2.cubicTo(f43, f44, f46, f42, f41, f42);
            this.endX2 = f15;
            float f47 = this.f11293g;
            this.endY2 = f47;
            float f48 = this.endX1;
            float f49 = (f45 * f20) + f48;
            this.controlX1 = f49;
            float f50 = this.endY1;
            this.controlY1 = f50;
            float f51 = (f40 * f20) + f48;
            this.controlX2 = f51;
            this.controlY2 = f47;
            path = path2;
            path.cubicTo(f49, f50, f51, f47, f11, f47);
            rectF.set(f11 - f20, this.f11293g, f11 + f20, this.f11295i);
            path.arcTo(rectF, 270.0f, 180.0f, true);
            float f52 = (f40 * f20) + this.f11294h;
            this.endY1 = f52;
            float f53 = this.endX1;
            float f54 = (f40 * f20) + f53;
            this.controlX1 = f54;
            float f55 = this.f11295i;
            this.controlY1 = f55;
            float f56 = (f45 * f20) + f53;
            this.controlX2 = f56;
            this.controlY2 = f52;
            path.cubicTo(f54, f55, f56, f52, f53, f52);
            this.endX2 = f14;
            float f57 = this.f11295i;
            this.endY2 = f57;
            float f58 = this.endX1;
            float f59 = f58 - (f45 * f20);
            this.controlX1 = f59;
            float f60 = this.endY1;
            this.controlY1 = f60;
            float f61 = f58 - (f40 * f20);
            this.controlX2 = f61;
            this.controlY2 = f57;
            f19 = f14;
            path.cubicTo(f59, f60, f61, f57, f19, f57);
        }
        if (f12 == 1.0f && this.f11305s == f18) {
            rectF.set(f19 - f20, this.f11293g, f11 + f20, this.f11295i);
            path.addRoundRect(rectF, f20, f20, Path.Direction.CW);
        }
        if (f13 > 1.0E-5f) {
            path.addCircle(f19, this.f11294h, f13 * f20, Path.Direction.CW);
        }
        return path;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1372908038")) {
            iSurgeon.surgeon$dispatch("-1372908038", new Object[]{this});
            return;
        }
        float[] fArr = new float[this.f11298l - 1];
        this.f11304r = fArr;
        Arrays.fill(fArr, 0.0f);
        float[] fArr2 = new float[this.f11298l];
        this.f11307u = fArr2;
        Arrays.fill(fArr2, 0.0f);
        this.f11305s = -1.0f;
        this.f11306t = -1.0f;
        this.f11302p = true;
    }

    public final void c() {
        int i10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1980934211")) {
            iSurgeon.surgeon$dispatch("1980934211", new Object[]{this});
            return;
        }
        ViewPager viewPager = this.f11297k;
        if (viewPager != null) {
            this.f11299m = viewPager.getCurrentItem();
        } else {
            this.f11299m = 0;
        }
        float[] fArr = this.f11303q;
        if (fArr == null || fArr.length <= 0 || (i10 = this.f11299m) >= fArr.length) {
            return;
        }
        this.f11301o = fArr[i10];
    }

    public final void d(float f10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1946052609")) {
            iSurgeon.surgeon$dispatch("1946052609", new Object[]{this, Integer.valueOf(i10), Float.valueOf(f10)});
            return;
        }
        float[] fArr = this.f11304r;
        if (fArr != null && i10 < fArr.length) {
            fArr[i10] = f10;
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            ViewCompat.d.k(this);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        PaymentMaterialPagerIndicator paymentMaterialPagerIndicator;
        int i10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "659333356")) {
            iSurgeon.surgeon$dispatch("659333356", new Object[]{this, canvas});
            return;
        }
        if (this.f11297k == null || this.f11298l <= 0 || (fArr = this.f11303q) == null || fArr.length <= 0 || (fArr2 = this.f11304r) == null || fArr2.length <= 0 || (fArr3 = this.f11307u) == null || fArr3.length <= 0) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-710898879");
        float f10 = this.f11290d;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-710898879", new Object[]{this, canvas});
            paymentMaterialPagerIndicator = this;
        } else {
            Path path = this.A;
            path.rewind();
            int i11 = 0;
            while (true) {
                int i12 = this.f11298l;
                if (i11 >= i12) {
                    break;
                }
                int i13 = i12 - 1;
                int i14 = i11 == i13 ? i11 : i11 + 1;
                if (Build.VERSION.SDK_INT < 24) {
                    float[] fArr4 = this.f11303q;
                    path.op(a(i11, fArr4[i11], fArr4[i14], i11 == i13 ? -1.0f : this.f11304r[i11], this.f11307u[i11]), Path.Op.UNION);
                    i10 = i11;
                } else {
                    int i15 = i14;
                    float[] fArr5 = this.f11303q;
                    i10 = i11;
                    path.addPath(a(i11, fArr5[i11], fArr5[i15], i11 == i13 ? -1.0f : this.f11304r[i11], this.f11307u[i11]));
                }
                i11 = i10 + 1;
            }
            paymentMaterialPagerIndicator = this;
            if (paymentMaterialPagerIndicator.f11305s != -1.0f) {
                Path retreatingJoinPath = getRetreatingJoinPath();
                if (Build.VERSION.SDK_INT < 24) {
                    path.op(retreatingJoinPath, Path.Op.UNION);
                } else {
                    path.addPath(retreatingJoinPath);
                }
            }
            int i16 = paymentMaterialPagerIndicator.f11298l;
            if (i16 >= 0 && i16 <= 20) {
                canvas.drawPath(path, paymentMaterialPagerIndicator.f11310x);
            }
            if (paymentMaterialPagerIndicator.f11296j) {
                for (int i17 = 0; i17 < paymentMaterialPagerIndicator.f11298l; i17++) {
                    float[] fArr6 = paymentMaterialPagerIndicator.f11303q;
                    if (fArr6 != null && fArr6.length > 0 && fArr6.length > i17) {
                        canvas.drawCircle(fArr6[i17], paymentMaterialPagerIndicator.f11294h, f10, paymentMaterialPagerIndicator.f11312z);
                    }
                }
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-2038345624")) {
            iSurgeon3.surgeon$dispatch("-2038345624", new Object[]{paymentMaterialPagerIndicator, canvas});
        } else {
            canvas.drawCircle(paymentMaterialPagerIndicator.f11301o, paymentMaterialPagerIndicator.f11294h, f10, paymentMaterialPagerIndicator.f11311y);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-449070577")) {
            iSurgeon.surgeon$dispatch("-449070577", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        int desiredHeight = getDesiredHeight();
        int mode = View.MeasureSpec.getMode(i11);
        if (mode == Integer.MIN_VALUE) {
            desiredHeight = Math.min(desiredHeight, View.MeasureSpec.getSize(i11));
        } else if (mode == 1073741824) {
            desiredHeight = View.MeasureSpec.getSize(i11);
        }
        int desiredWidth = getDesiredWidth();
        int mode2 = View.MeasureSpec.getMode(i10);
        if (mode2 == Integer.MIN_VALUE) {
            desiredWidth = Math.min(desiredWidth, View.MeasureSpec.getSize(i10));
        } else if (mode2 == 1073741824) {
            desiredWidth = View.MeasureSpec.getSize(i10);
        }
        setMeasuredDimension(desiredWidth, desiredHeight);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1895742361")) {
            iSurgeon2.surgeon$dispatch("-1895742361", new Object[]{this, Integer.valueOf(desiredWidth), Integer.valueOf(desiredHeight)});
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = desiredWidth - getPaddingRight();
        getPaddingBottom();
        float requiredWidth = (((paddingRight - paddingLeft) - getRequiredWidth()) / 2) + paddingLeft;
        float f10 = this.f11290d;
        float f11 = requiredWidth + f10;
        this.f11303q = new float[this.f11298l];
        while (true) {
            int i13 = this.f11298l;
            int i14 = this.f11287a;
            if (i12 >= i13) {
                float f12 = paddingTop;
                this.f11293g = f12;
                this.f11294h = f12 + f10;
                this.f11295i = paddingTop + i14;
                c();
                return;
            }
            this.f11303q[i12] = ((i14 + this.f11288b) * i12) + f11;
            i12++;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.h
    public void onPageScrollStateChanged(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1965395973")) {
            iSurgeon.surgeon$dispatch("1965395973", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        ViewPager.h hVar = this.I;
        if (hVar != null) {
            hVar.onPageScrollStateChanged(i10);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.h
    public void onPageScrolled(int i10, float f10, int i11) {
        int iMin;
        float f11;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2138763684")) {
            iSurgeon.surgeon$dispatch("2138763684", new Object[]{this, Integer.valueOf(i10), Float.valueOf(f10), Integer.valueOf(i11)});
            return;
        }
        if (this.f11297k instanceof PaymentLoopPaymentViewPager) {
            i10 = PaymentLoopPaymentViewPager.toRealPosition(i10, this.f11298l);
        }
        if (this.f11308v) {
            int i12 = this.f11309w ? this.f11300n : this.f11299m;
            if (i12 != i10) {
                f11 = 1.0f - f10;
                iMin = f11 == 1.0f ? Math.min(i12, i10) : i10;
            } else {
                iMin = i10;
                f11 = f10;
            }
            d(f11, iMin);
        }
        ViewPager.h hVar = this.I;
        if (hVar != null) {
            hVar.onPageScrolled(i10, f10, i11);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.h
    public void onPageSelected(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-824983152")) {
            iSurgeon.surgeon$dispatch("-824983152", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        if (this.f11297k instanceof PaymentLoopPaymentViewPager) {
            i10 = PaymentLoopPaymentViewPager.toRealPosition(i10, this.f11298l);
        }
        if (this.f11308v) {
            setSelectedPage(i10);
        } else {
            c();
        }
        ViewPager.h hVar = this.I;
        if (hVar != null) {
            hVar.onPageSelected(i10);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1499625175")) {
            iSurgeon.surgeon$dispatch("-1499625175", new Object[]{this, view});
        } else {
            this.f11308v = true;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2092722022")) {
            iSurgeon.surgeon$dispatch("2092722022", new Object[]{this, view});
        } else {
            this.f11308v = false;
        }
    }

    public void setOnPageChangeListener(ViewPager.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1490707229")) {
            iSurgeon.surgeon$dispatch("1490707229", new Object[]{this, hVar});
        } else {
            this.I = hVar;
        }
    }

    public void setViewPager(ViewPager viewPager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1227238615")) {
            iSurgeon.surgeon$dispatch("1227238615", new Object[]{this, viewPager});
            return;
        }
        if (viewPager == null || viewPager.getAdapter() == null) {
            return;
        }
        this.f11297k = viewPager;
        viewPager.addOnPageChangeListener(this);
        if (viewPager.getAdapter().getCount() > 0) {
            setPageCount(viewPager.getAdapter().getCount());
        }
        viewPager.getAdapter().registerDataSetObserver(new a());
        c();
    }

    public PaymentMaterialPagerIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PaymentMaterialPagerIndicator(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        int i11 = (int) context.getResources().getDisplayMetrics().density;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.aliexpress.app.d.M2, i10, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, i11 * 8);
        this.f11287a = dimensionPixelSize;
        float f10 = dimensionPixelSize / 2;
        this.f11290d = f10;
        this.f11291e = f10 / 2.0f;
        this.f11288b = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, i11 * 12);
        long integer = typedArrayObtainStyledAttributes.getInteger(0, 400);
        this.f11289c = integer;
        this.f11292f = integer / 2;
        int color = typedArrayObtainStyledAttributes.getColor(5, -2130706433);
        int color2 = typedArrayObtainStyledAttributes.getColor(1, -1);
        this.f11296j = typedArrayObtainStyledAttributes.getBoolean(4, false);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint(1);
        this.f11310x = paint;
        paint.setColor(color);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint(1);
        this.f11311y = paint2;
        paint2.setColor(color2);
        paint2.setAntiAlias(true);
        this.H = new h2.b();
        Paint paint3 = new Paint(1);
        this.f11312z = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setColor(-8355712);
        paint3.setStrokeWidth(2.0f);
        paint3.setAntiAlias(true);
        this.A = new Path();
        this.B = new Path();
        this.C = new Path();
        this.D = new Path();
        this.E = new RectF();
        addOnAttachStateChangeListener(this);
    }
}
