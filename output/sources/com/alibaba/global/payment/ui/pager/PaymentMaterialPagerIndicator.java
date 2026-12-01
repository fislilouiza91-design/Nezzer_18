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
    public final int f13398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f13400c;
    float controlX1;
    float controlX2;
    float controlY1;
    float controlY2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f13401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f13402e;
    float endX1;
    float endX2;
    float endY1;
    float endY2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f13403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f13404g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f13405h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f13406i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f13407j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ViewPager f13408k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f13409l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f13410m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f13411n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f13412o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f13413p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float[] f13414q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float[] f13415r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f13416s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f13417t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float[] f13418u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f13419v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f13420w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Paint f13421x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Paint f13422y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Paint f13423z;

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
            if (paymentMaterialPagerIndicator.f13408k.getAdapter().getCount() > 0) {
                paymentMaterialPagerIndicator.setPageCount(paymentMaterialPagerIndicator.f13408k.getAdapter().getCount());
            }
        }
    }

    public class b extends g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.ui.pager.PaymentMaterialPagerIndicator.g
        public final boolean a(float f12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "354182041")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("354182041", new Object[]{this, Float.valueOf(f12)})).booleanValue();
            }
            return f12 < this.f13438a;
        }
    }

    public class c extends e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ PaymentMaterialPagerIndicator f13425c;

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
                cVar.f13425c.f13416s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                PaymentMaterialPagerIndicator paymentMaterialPagerIndicator = cVar.f13425c;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                ViewCompat.d.k(paymentMaterialPagerIndicator);
                for (d dVar : cVar.f13425c.G) {
                    dVar.a(cVar.f13425c.f13416s);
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
                cVar.f13425c.f13417t = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                PaymentMaterialPagerIndicator paymentMaterialPagerIndicator = cVar.f13425c;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                ViewCompat.d.k(paymentMaterialPagerIndicator);
                for (d dVar : cVar.f13425c.G) {
                    dVar.a(cVar.f13425c.f13417t);
                }
            }
        }

        /* JADX INFO: renamed from: com.alibaba.global.payment.ui.pager.PaymentMaterialPagerIndicator$c$c, reason: collision with other inner class name */
        public class C0134c extends AnimatorListenerAdapter {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int[] f13428a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ float f13429b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ float f13430c;

            public C0134c(int[] iArr, float f12, float f13) {
                this.f13428a = iArr;
                this.f13429b = f12;
                this.f13430c = f13;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1891107287")) {
                    iSurgeon.surgeon$dispatch("-1891107287", new Object[]{this, animator});
                    return;
                }
                c cVar = c.this;
                cVar.f13425c.f13416s = -1.0f;
                cVar.f13425c.f13417t = -1.0f;
                PaymentMaterialPagerIndicator paymentMaterialPagerIndicator = cVar.f13425c;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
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
                PaymentMaterialPagerIndicator.access$1400(cVar.f13425c);
                PaymentMaterialPagerIndicator.access$1500(cVar.f13425c);
                for (int i12 : this.f13428a) {
                    PaymentMaterialPagerIndicator.access$1600(cVar.f13425c, i12, 1.0E-5f);
                }
                cVar.f13425c.f13416s = this.f13429b;
                cVar.f13425c.f13417t = this.f13430c;
                PaymentMaterialPagerIndicator paymentMaterialPagerIndicator = cVar.f13425c;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                ViewCompat.d.k(paymentMaterialPagerIndicator);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(PaymentMaterialPagerIndicator paymentMaterialPagerIndicator, int i12, int i13, int i14, g gVar) {
            float fMin;
            float f12;
            float f13;
            float f14;
            float fMax;
            float f15;
            float f16;
            float f17;
            int i15;
            int i16;
            super(gVar);
            int i17 = 0;
            this.f13425c = paymentMaterialPagerIndicator;
            setDuration(paymentMaterialPagerIndicator.f13403f);
            setInterpolator(paymentMaterialPagerIndicator.H);
            if (i13 > i12) {
                fMin = Math.min(paymentMaterialPagerIndicator.f13414q[i12], paymentMaterialPagerIndicator.f13412o);
                f12 = paymentMaterialPagerIndicator.f13401d;
            } else {
                fMin = paymentMaterialPagerIndicator.f13414q[i13];
                f12 = paymentMaterialPagerIndicator.f13401d;
            }
            float f18 = fMin - f12;
            if (i13 > i12) {
                f13 = paymentMaterialPagerIndicator.f13414q[i13];
                f14 = paymentMaterialPagerIndicator.f13401d;
            } else {
                f13 = paymentMaterialPagerIndicator.f13414q[i13];
                f14 = paymentMaterialPagerIndicator.f13401d;
            }
            float f19 = f13 - f14;
            if (i13 > i12) {
                fMax = paymentMaterialPagerIndicator.f13414q[i13];
                f15 = paymentMaterialPagerIndicator.f13401d;
            } else {
                fMax = Math.max(paymentMaterialPagerIndicator.f13414q[i12], paymentMaterialPagerIndicator.f13412o);
                f15 = paymentMaterialPagerIndicator.f13401d;
            }
            float f22 = f15 + fMax;
            if (i13 > i12) {
                f16 = paymentMaterialPagerIndicator.f13414q[i13];
                f17 = paymentMaterialPagerIndicator.f13401d;
            } else {
                f16 = paymentMaterialPagerIndicator.f13414q[i13];
                f17 = paymentMaterialPagerIndicator.f13401d;
            }
            float f23 = f17 + f16;
            paymentMaterialPagerIndicator.G = new d[i14];
            int[] iArr = new int[i14];
            if (f18 != f19) {
                setFloatValues(f18, f19);
                while (i17 < i14) {
                    if (paymentMaterialPagerIndicator.f13414q != null && paymentMaterialPagerIndicator.f13414q.length > 0 && paymentMaterialPagerIndicator.f13414q.length > (i16 = i12 + i17)) {
                        paymentMaterialPagerIndicator.G[i17] = paymentMaterialPagerIndicator.new d(i16, new f(paymentMaterialPagerIndicator.f13414q[i16]));
                        iArr[i17] = i16;
                    }
                    i17++;
                }
                addUpdateListener(new a());
            } else {
                setFloatValues(f22, f23);
                while (i17 < i14) {
                    if (paymentMaterialPagerIndicator.f13414q != null && paymentMaterialPagerIndicator.f13414q.length > 0 && paymentMaterialPagerIndicator.f13414q.length > (i15 = i12 - i17)) {
                        paymentMaterialPagerIndicator.G[i17] = paymentMaterialPagerIndicator.new d(i15, new b(paymentMaterialPagerIndicator.f13414q[i15]));
                        iArr[i17] = i15;
                    }
                    i17++;
                }
                addUpdateListener(new b());
            }
            addListener(new C0134c(iArr, f18, f22));
        }
    }

    public class d extends e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f13432c;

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
                    PaymentMaterialPagerIndicator.access$1600(PaymentMaterialPagerIndicator.this, dVar.f13432c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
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
                PaymentMaterialPagerIndicator.access$1600(PaymentMaterialPagerIndicator.this, dVar.f13432c, 0.0f);
                PaymentMaterialPagerIndicator paymentMaterialPagerIndicator = PaymentMaterialPagerIndicator.this;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                ViewCompat.d.k(paymentMaterialPagerIndicator);
            }
        }

        public d(int i12, g gVar) {
            super(gVar);
            setFloatValues(1.0E-5f, 1.0f);
            this.f13432c = i12;
            setDuration(PaymentMaterialPagerIndicator.this.f13403f);
            setInterpolator(PaymentMaterialPagerIndicator.this.H);
            addUpdateListener(new a());
            addListener(new b());
        }
    }

    public abstract class e extends ValueAnimator {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f13436a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g f13437b;

        public e(g gVar) {
            this.f13437b = gVar;
        }

        public final void a(float f12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1182340550")) {
                iSurgeon.surgeon$dispatch("-1182340550", new Object[]{this, Float.valueOf(f12)});
            } else {
                if (this.f13436a || !this.f13437b.a(f12)) {
                    return;
                }
                start();
                this.f13436a = true;
            }
        }
    }

    public class f extends g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.ui.pager.PaymentMaterialPagerIndicator.g
        public final boolean a(float f12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1226380772")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1226380772", new Object[]{this, Float.valueOf(f12)})).booleanValue();
            }
            return f12 > this.f13438a;
        }
    }

    public abstract class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f13438a;

        public g(float f12) {
            this.f13438a = f12;
        }

        public abstract boolean a(float f12);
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
        Arrays.fill(paymentMaterialPagerIndicator.f13415r, 0.0f);
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        ViewCompat.d.k(paymentMaterialPagerIndicator);
    }

    public static void access$1600(PaymentMaterialPagerIndicator paymentMaterialPagerIndicator, int i12, float f12) {
        paymentMaterialPagerIndicator.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-415012221")) {
            iSurgeon.surgeon$dispatch("-415012221", new Object[]{paymentMaterialPagerIndicator, Integer.valueOf(i12), Float.valueOf(f12)});
            return;
        }
        float[] fArr = paymentMaterialPagerIndicator.f13418u;
        if (fArr == null || fArr.length <= 0 || i12 >= fArr.length) {
            return;
        }
        fArr[i12] = f12;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        ViewCompat.d.k(paymentMaterialPagerIndicator);
    }

    private int getDesiredHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "631036900") ? ((Integer) iSurgeon.surgeon$dispatch("631036900", new Object[]{this})).intValue() : getPaddingBottom() + getPaddingTop() + this.f13398a;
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
        int i12 = this.f13409l;
        return ((i12 - 1) * this.f13399b) + (this.f13398a * i12);
    }

    private Path getRetreatingJoinPath() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2055057610")) {
            return (Path) iSurgeon.surgeon$dispatch("-2055057610", new Object[]{this});
        }
        Path path = this.B;
        path.rewind();
        RectF rectF = this.E;
        rectF.set(this.f13416s, this.f13404g, this.f13417t, this.f13406i);
        float f12 = this.f13401d;
        path.addRoundRect(rectF, f12, f12, Path.Direction.CW);
        return path;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPageCount(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2088549637")) {
            iSurgeon.surgeon$dispatch("2088549637", new Object[]{this, Integer.valueOf(i12)});
        } else {
            if (i12 <= 0) {
                return;
            }
            this.f13409l = i12;
            b();
            requestLayout();
        }
    }

    private void setSelectedPage(int i12) {
        int i13;
        ValueAnimator valueAnimator;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1591038593")) {
            iSurgeon.surgeon$dispatch("1591038593", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        int i14 = this.f13410m;
        if (i12 != i14) {
            this.f13420w = true;
            this.f13411n = i14;
            this.f13410m = i12;
            int iAbs = Math.abs(i12 - i14);
            if (iAbs > 1) {
                if (i12 > this.f13411n) {
                    for (int i15 = 0; i15 < iAbs; i15++) {
                        d(1.0f, this.f13411n + i15);
                    }
                } else {
                    for (int i16 = -1; i16 > (-iAbs); i16--) {
                        d(1.0f, this.f13411n + i16);
                    }
                }
            }
            float[] fArr = this.f13414q;
            if (fArr != null && fArr.length > 0 && i12 < fArr.length && (i13 = this.f13411n) < fArr.length) {
                float f12 = fArr[i12];
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2116213900")) {
                    valueAnimator = (ValueAnimator) iSurgeon2.surgeon$dispatch("-2116213900", new Object[]{this, Float.valueOf(f12), Integer.valueOf(i13), Integer.valueOf(i12), Integer.valueOf(iAbs)});
                } else {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f13412o, f12);
                    c cVar = new c(this, i13, i12, iAbs, i12 > i13 ? new f(f12 - ((f12 - this.f13412o) * 0.25f)) : new b(androidx.appcompat.graphics.drawable.a.a(this.f13412o, f12, 0.25f, f12)));
                    this.F = cVar;
                    cVar.addListener(new com.alibaba.global.payment.ui.pager.b(this));
                    valueAnimatorOfFloat.addUpdateListener(new com.alibaba.global.payment.ui.pager.c(this));
                    valueAnimatorOfFloat.addListener(new com.alibaba.global.payment.ui.pager.d(this));
                    boolean z12 = this.f13413p;
                    long j12 = this.f13400c;
                    valueAnimatorOfFloat.setStartDelay(z12 ? j12 / 4 : 0L);
                    valueAnimatorOfFloat.setDuration((j12 * 3) / 4);
                    valueAnimatorOfFloat.setInterpolator(this.H);
                    valueAnimator = valueAnimatorOfFloat;
                }
                valueAnimator.start();
            }
        }
    }

    public final Path a(int i12, float f12, float f13, float f14, float f15) {
        RectF rectF;
        float f16;
        float f17;
        float f18;
        float f19;
        float f22;
        float f23;
        Path path;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2044125068")) {
            return (Path) iSurgeon.surgeon$dispatch("2044125068", new Object[]{this, Integer.valueOf(i12), Float.valueOf(f12), Float.valueOf(f13), Float.valueOf(f14), Float.valueOf(f15)});
        }
        Path path2 = this.B;
        path2.rewind();
        float f24 = this.f13401d;
        if ((f14 == 0.0f || f14 == -1.0f) && f15 == 0.0f && (i12 != this.f13410m || !this.f13413p)) {
            path2.addCircle(this.f13414q[i12], this.f13405h, f24, Path.Direction.CW);
        }
        int i13 = this.f13399b;
        RectF rectF2 = this.E;
        if (f14 <= 0.0f || f14 > 0.5f || this.f13416s != -1.0f) {
            rectF = rectF2;
            f16 = f12;
            f17 = f13;
            f18 = 0.5f;
            f19 = 90.0f;
            f22 = -1.0f;
        } else {
            Path path3 = this.C;
            path3.rewind();
            path3.moveTo(f12, this.f13406i);
            f22 = -1.0f;
            rectF2.set(f12 - f24, this.f13404g, f12 + f24, this.f13406i);
            path3.arcTo(rectF2, 90.0f, 180.0f, true);
            float f25 = (i13 * f14) + f12 + f24;
            this.endX1 = f25;
            float f26 = this.f13405h;
            this.endY1 = f26;
            float f27 = this.f13402e;
            float f28 = f12 + f27;
            this.controlX1 = f28;
            float f29 = this.f13404g;
            this.controlY1 = f29;
            this.controlX2 = f25;
            float f32 = f26 - f27;
            this.controlY2 = f32;
            path3.cubicTo(f28, f29, f25, f32, f25, f26);
            this.endX2 = f12;
            float f33 = this.f13406i;
            this.endY2 = f33;
            float f34 = this.endX1;
            this.controlX1 = f34;
            float f35 = this.endY1 + f27;
            this.controlY1 = f35;
            float f36 = f12 + f27;
            this.controlX2 = f36;
            this.controlY2 = f33;
            rectF = rectF2;
            f18 = 0.5f;
            f19 = 90.0f;
            path3.cubicTo(f34, f35, f36, f33, f12, f33);
            int i14 = Build.VERSION.SDK_INT;
            if (i14 < 24) {
                path2.op(path3, Path.Op.UNION);
            } else {
                path2.addPath(path3);
            }
            Path path4 = this.D;
            path4.rewind();
            path4.moveTo(f13, this.f13406i);
            rectF.set(f13 - f24, this.f13404g, f13 + f24, this.f13406i);
            path4.arcTo(rectF, 90.0f, -180.0f, true);
            float f37 = (f13 - f24) - (i13 * f14);
            this.endX1 = f37;
            float f38 = this.f13405h;
            this.endY1 = f38;
            float f39 = f13 - f27;
            this.controlX1 = f39;
            float f40 = this.f13404g;
            this.controlY1 = f40;
            this.controlX2 = f37;
            float f42 = f38 - f27;
            this.controlY2 = f42;
            path4.cubicTo(f39, f40, f37, f42, f37, f38);
            this.endX2 = f13;
            float f43 = this.f13406i;
            this.endY2 = f43;
            float f44 = this.endX1;
            this.controlX1 = f44;
            float f45 = this.endY1 + f27;
            this.controlY1 = f45;
            float f46 = f13 - f27;
            this.controlX2 = f46;
            this.controlY2 = f43;
            f16 = f12;
            path4.cubicTo(f44, f45, f46, f43, f13, f43);
            f17 = f13;
            if (i14 < 24) {
                path2.op(path4, Path.Op.UNION);
            } else {
                path2.addPath(path4);
            }
        }
        if (f14 <= f18 || f14 >= 1.0f || this.f13416s != f22) {
            f23 = f16;
            path = path2;
        } else {
            float f47 = (f14 - 0.2f) * 1.25f;
            path2.moveTo(f16, this.f13406i);
            rectF.set(f16 - f24, this.f13404g, f16 + f24, this.f13406i);
            path2.arcTo(rectF, f19, 180.0f, true);
            float f48 = f16 + f24 + (i13 / 2);
            this.endX1 = f48;
            float f49 = this.f13405h - (f47 * f24);
            this.endY1 = f49;
            float f51 = f48 - (f47 * f24);
            this.controlX1 = f51;
            float f52 = this.f13404g;
            this.controlY1 = f52;
            float f53 = 1.0f - f47;
            float f54 = f48 - (f53 * f24);
            this.controlX2 = f54;
            this.controlY2 = f49;
            path2.cubicTo(f51, f52, f54, f49, f48, f49);
            this.endX2 = f17;
            float f55 = this.f13404g;
            this.endY2 = f55;
            float f56 = this.endX1;
            float f57 = (f53 * f24) + f56;
            this.controlX1 = f57;
            float f58 = this.endY1;
            this.controlY1 = f58;
            float f59 = (f47 * f24) + f56;
            this.controlX2 = f59;
            this.controlY2 = f55;
            path = path2;
            path.cubicTo(f57, f58, f59, f55, f13, f55);
            rectF.set(f13 - f24, this.f13404g, f13 + f24, this.f13406i);
            path.arcTo(rectF, 270.0f, 180.0f, true);
            float f60 = (f47 * f24) + this.f13405h;
            this.endY1 = f60;
            float f62 = this.endX1;
            float f63 = (f47 * f24) + f62;
            this.controlX1 = f63;
            float f64 = this.f13406i;
            this.controlY1 = f64;
            float f65 = (f53 * f24) + f62;
            this.controlX2 = f65;
            this.controlY2 = f60;
            path.cubicTo(f63, f64, f65, f60, f62, f60);
            this.endX2 = f16;
            float f66 = this.f13406i;
            this.endY2 = f66;
            float f67 = this.endX1;
            float f68 = f67 - (f53 * f24);
            this.controlX1 = f68;
            float f69 = this.endY1;
            this.controlY1 = f69;
            float f72 = f67 - (f47 * f24);
            this.controlX2 = f72;
            this.controlY2 = f66;
            f23 = f16;
            path.cubicTo(f68, f69, f72, f66, f23, f66);
        }
        if (f14 == 1.0f && this.f13416s == f22) {
            rectF.set(f23 - f24, this.f13404g, f13 + f24, this.f13406i);
            path.addRoundRect(rectF, f24, f24, Path.Direction.CW);
        }
        if (f15 > 1.0E-5f) {
            path.addCircle(f23, this.f13405h, f15 * f24, Path.Direction.CW);
        }
        return path;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1372908038")) {
            iSurgeon.surgeon$dispatch("-1372908038", new Object[]{this});
            return;
        }
        float[] fArr = new float[this.f13409l - 1];
        this.f13415r = fArr;
        Arrays.fill(fArr, 0.0f);
        float[] fArr2 = new float[this.f13409l];
        this.f13418u = fArr2;
        Arrays.fill(fArr2, 0.0f);
        this.f13416s = -1.0f;
        this.f13417t = -1.0f;
        this.f13413p = true;
    }

    public final void c() {
        int i12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1980934211")) {
            iSurgeon.surgeon$dispatch("1980934211", new Object[]{this});
            return;
        }
        ViewPager viewPager = this.f13408k;
        if (viewPager != null) {
            this.f13410m = viewPager.getCurrentItem();
        } else {
            this.f13410m = 0;
        }
        float[] fArr = this.f13414q;
        if (fArr == null || fArr.length <= 0 || (i12 = this.f13410m) >= fArr.length) {
            return;
        }
        this.f13412o = fArr[i12];
    }

    public final void d(float f12, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1946052609")) {
            iSurgeon.surgeon$dispatch("1946052609", new Object[]{this, Integer.valueOf(i12), Float.valueOf(f12)});
            return;
        }
        float[] fArr = this.f13415r;
        if (fArr != null && i12 < fArr.length) {
            fArr[i12] = f12;
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
            ViewCompat.d.k(this);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        PaymentMaterialPagerIndicator paymentMaterialPagerIndicator;
        int i12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "659333356")) {
            iSurgeon.surgeon$dispatch("659333356", new Object[]{this, canvas});
            return;
        }
        if (this.f13408k == null || this.f13409l <= 0 || (fArr = this.f13414q) == null || fArr.length <= 0 || (fArr2 = this.f13415r) == null || fArr2.length <= 0 || (fArr3 = this.f13418u) == null || fArr3.length <= 0) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-710898879");
        float f12 = this.f13401d;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-710898879", new Object[]{this, canvas});
            paymentMaterialPagerIndicator = this;
        } else {
            Path path = this.A;
            path.rewind();
            int i13 = 0;
            while (true) {
                int i14 = this.f13409l;
                if (i13 >= i14) {
                    break;
                }
                int i15 = i14 - 1;
                int i16 = i13 == i15 ? i13 : i13 + 1;
                if (Build.VERSION.SDK_INT < 24) {
                    float[] fArr4 = this.f13414q;
                    path.op(a(i13, fArr4[i13], fArr4[i16], i13 == i15 ? -1.0f : this.f13415r[i13], this.f13418u[i13]), Path.Op.UNION);
                    i12 = i13;
                } else {
                    int i17 = i16;
                    float[] fArr5 = this.f13414q;
                    i12 = i13;
                    path.addPath(a(i13, fArr5[i13], fArr5[i17], i13 == i15 ? -1.0f : this.f13415r[i13], this.f13418u[i13]));
                }
                i13 = i12 + 1;
            }
            paymentMaterialPagerIndicator = this;
            if (paymentMaterialPagerIndicator.f13416s != -1.0f) {
                Path retreatingJoinPath = getRetreatingJoinPath();
                if (Build.VERSION.SDK_INT < 24) {
                    path.op(retreatingJoinPath, Path.Op.UNION);
                } else {
                    path.addPath(retreatingJoinPath);
                }
            }
            int i18 = paymentMaterialPagerIndicator.f13409l;
            if (i18 >= 0 && i18 <= 20) {
                canvas.drawPath(path, paymentMaterialPagerIndicator.f13421x);
            }
            if (paymentMaterialPagerIndicator.f13407j) {
                for (int i19 = 0; i19 < paymentMaterialPagerIndicator.f13409l; i19++) {
                    float[] fArr6 = paymentMaterialPagerIndicator.f13414q;
                    if (fArr6 != null && fArr6.length > 0 && fArr6.length > i19) {
                        canvas.drawCircle(fArr6[i19], paymentMaterialPagerIndicator.f13405h, f12, paymentMaterialPagerIndicator.f13423z);
                    }
                }
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-2038345624")) {
            iSurgeon3.surgeon$dispatch("-2038345624", new Object[]{paymentMaterialPagerIndicator, canvas});
        } else {
            canvas.drawCircle(paymentMaterialPagerIndicator.f13412o, paymentMaterialPagerIndicator.f13405h, f12, paymentMaterialPagerIndicator.f13422y);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i12, int i13) {
        int i14 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-449070577")) {
            iSurgeon.surgeon$dispatch("-449070577", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        int desiredHeight = getDesiredHeight();
        int mode = View.MeasureSpec.getMode(i13);
        if (mode == Integer.MIN_VALUE) {
            desiredHeight = Math.min(desiredHeight, View.MeasureSpec.getSize(i13));
        } else if (mode == 1073741824) {
            desiredHeight = View.MeasureSpec.getSize(i13);
        }
        int desiredWidth = getDesiredWidth();
        int mode2 = View.MeasureSpec.getMode(i12);
        if (mode2 == Integer.MIN_VALUE) {
            desiredWidth = Math.min(desiredWidth, View.MeasureSpec.getSize(i12));
        } else if (mode2 == 1073741824) {
            desiredWidth = View.MeasureSpec.getSize(i12);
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
        float f12 = this.f13401d;
        float f13 = requiredWidth + f12;
        this.f13414q = new float[this.f13409l];
        while (true) {
            int i15 = this.f13409l;
            int i16 = this.f13398a;
            if (i14 >= i15) {
                float f14 = paddingTop;
                this.f13404g = f14;
                this.f13405h = f14 + f12;
                this.f13406i = paddingTop + i16;
                c();
                return;
            }
            this.f13414q[i14] = ((i16 + this.f13399b) * i14) + f13;
            i14++;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.h
    public void onPageScrollStateChanged(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1965395973")) {
            iSurgeon.surgeon$dispatch("1965395973", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        ViewPager.h hVar = this.I;
        if (hVar != null) {
            hVar.onPageScrollStateChanged(i12);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.h
    public void onPageScrolled(int i12, float f12, int i13) {
        int iMin;
        float f13;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2138763684")) {
            iSurgeon.surgeon$dispatch("2138763684", new Object[]{this, Integer.valueOf(i12), Float.valueOf(f12), Integer.valueOf(i13)});
            return;
        }
        if (this.f13408k instanceof PaymentLoopPaymentViewPager) {
            i12 = PaymentLoopPaymentViewPager.toRealPosition(i12, this.f13409l);
        }
        if (this.f13419v) {
            int i14 = this.f13420w ? this.f13411n : this.f13410m;
            if (i14 != i12) {
                f13 = 1.0f - f12;
                iMin = f13 == 1.0f ? Math.min(i14, i12) : i12;
            } else {
                iMin = i12;
                f13 = f12;
            }
            d(f13, iMin);
        }
        ViewPager.h hVar = this.I;
        if (hVar != null) {
            hVar.onPageScrolled(i12, f12, i13);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.h
    public void onPageSelected(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-824983152")) {
            iSurgeon.surgeon$dispatch("-824983152", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        if (this.f13408k instanceof PaymentLoopPaymentViewPager) {
            i12 = PaymentLoopPaymentViewPager.toRealPosition(i12, this.f13409l);
        }
        if (this.f13419v) {
            setSelectedPage(i12);
        } else {
            c();
        }
        ViewPager.h hVar = this.I;
        if (hVar != null) {
            hVar.onPageSelected(i12);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1499625175")) {
            iSurgeon.surgeon$dispatch("-1499625175", new Object[]{this, view});
        } else {
            this.f13419v = true;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2092722022")) {
            iSurgeon.surgeon$dispatch("2092722022", new Object[]{this, view});
        } else {
            this.f13419v = false;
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
        this.f13408k = viewPager;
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

    public PaymentMaterialPagerIndicator(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        int i13 = (int) context.getResources().getDisplayMetrics().density;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.aliexpress.app.d.M2, i12, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, i13 * 8);
        this.f13398a = dimensionPixelSize;
        float f12 = dimensionPixelSize / 2;
        this.f13401d = f12;
        this.f13402e = f12 / 2.0f;
        this.f13399b = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, i13 * 12);
        long integer = typedArrayObtainStyledAttributes.getInteger(0, 400);
        this.f13400c = integer;
        this.f13403f = integer / 2;
        int color = typedArrayObtainStyledAttributes.getColor(5, -2130706433);
        int color2 = typedArrayObtainStyledAttributes.getColor(1, -1);
        this.f13407j = typedArrayObtainStyledAttributes.getBoolean(4, false);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint(1);
        this.f13421x = paint;
        paint.setColor(color);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint(1);
        this.f13422y = paint2;
        paint2.setColor(color2);
        paint2.setAntiAlias(true);
        this.H = new h2.b();
        Paint paint3 = new Paint(1);
        this.f13423z = paint3;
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
