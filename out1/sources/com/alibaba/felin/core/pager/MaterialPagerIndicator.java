package com.alibaba.felin.core.pager;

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
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class MaterialPagerIndicator extends View implements ViewPager.h, View.OnAttachStateChangeListener {
    public static final String TAG = "MaterialPagerIndicator";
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
    public final int f9778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9780c;
    float controlX1;
    float controlX2;
    float controlY1;
    float controlY2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f9781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f9782e;
    float endX1;
    float endX2;
    float endY1;
    float endY2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f9783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9784g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9785h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9786i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f9787j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ViewPager f9788k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9789l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9790m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f9791n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f9792o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f9793p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float[] f9794q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float[] f9795r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f9796s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f9797t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float[] f9798u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f9799v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f9800w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Paint f9801x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Paint f9802y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Paint f9803z;

    public class a extends DataSetObserver {
        public a() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            MaterialPagerIndicator materialPagerIndicator = MaterialPagerIndicator.this;
            if (materialPagerIndicator.f9788k.getAdapter().getCount() > 0) {
                materialPagerIndicator.setPageCount(materialPagerIndicator.f9788k.getAdapter().getCount());
            }
        }
    }

    public class b extends g {
        @Override // com.alibaba.felin.core.pager.MaterialPagerIndicator.g
        public final boolean a(float f10) {
            return f10 < this.f9818a;
        }
    }

    public class c extends e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MaterialPagerIndicator f9805c;

        public class a implements ValueAnimator.AnimatorUpdateListener {
            public a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                c cVar = c.this;
                cVar.f9805c.f9796s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                MaterialPagerIndicator materialPagerIndicator = cVar.f9805c;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                ViewCompat.d.k(materialPagerIndicator);
                for (d dVar : cVar.f9805c.G) {
                    dVar.a(cVar.f9805c.f9796s);
                }
            }
        }

        public class b implements ValueAnimator.AnimatorUpdateListener {
            public b() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                c cVar = c.this;
                cVar.f9805c.f9797t = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                MaterialPagerIndicator materialPagerIndicator = cVar.f9805c;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                ViewCompat.d.k(materialPagerIndicator);
                for (d dVar : cVar.f9805c.G) {
                    dVar.a(cVar.f9805c.f9797t);
                }
            }
        }

        /* JADX INFO: renamed from: com.alibaba.felin.core.pager.MaterialPagerIndicator$c$c, reason: collision with other inner class name */
        public class C0087c extends AnimatorListenerAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int[] f9808a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ float f9809b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ float f9810c;

            public C0087c(int[] iArr, float f10, float f11) {
                this.f9808a = iArr;
                this.f9809b = f10;
                this.f9810c = f11;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                c cVar = c.this;
                cVar.f9805c.f9796s = -1.0f;
                cVar.f9805c.f9797t = -1.0f;
                MaterialPagerIndicator materialPagerIndicator = cVar.f9805c;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                ViewCompat.d.k(materialPagerIndicator);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                c cVar = c.this;
                cVar.f9805c.getClass();
                MaterialPagerIndicator.access$1500(cVar.f9805c);
                for (int i10 : this.f9808a) {
                    MaterialPagerIndicator.access$1600(cVar.f9805c, i10, 1.0E-5f);
                }
                cVar.f9805c.f9796s = this.f9809b;
                cVar.f9805c.f9797t = this.f9810c;
                MaterialPagerIndicator materialPagerIndicator = cVar.f9805c;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                ViewCompat.d.k(materialPagerIndicator);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(MaterialPagerIndicator materialPagerIndicator, int i10, int i11, int i12, g gVar) {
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
            this.f9805c = materialPagerIndicator;
            setDuration(materialPagerIndicator.f9783f);
            setInterpolator(materialPagerIndicator.H);
            if (i11 > i10) {
                fMin = Math.min(materialPagerIndicator.f9794q[i10], materialPagerIndicator.f9792o);
                f10 = materialPagerIndicator.f9781d;
            } else {
                fMin = materialPagerIndicator.f9794q[i11];
                f10 = materialPagerIndicator.f9781d;
            }
            float f16 = fMin - f10;
            if (i11 > i10) {
                f11 = materialPagerIndicator.f9794q[i11];
                f12 = materialPagerIndicator.f9781d;
            } else {
                f11 = materialPagerIndicator.f9794q[i11];
                f12 = materialPagerIndicator.f9781d;
            }
            float f17 = f11 - f12;
            if (i11 > i10) {
                fMax = materialPagerIndicator.f9794q[i11];
                f13 = materialPagerIndicator.f9781d;
            } else {
                fMax = Math.max(materialPagerIndicator.f9794q[i10], materialPagerIndicator.f9792o);
                f13 = materialPagerIndicator.f9781d;
            }
            float f18 = f13 + fMax;
            if (i11 > i10) {
                f14 = materialPagerIndicator.f9794q[i11];
                f15 = materialPagerIndicator.f9781d;
            } else {
                f14 = materialPagerIndicator.f9794q[i11];
                f15 = materialPagerIndicator.f9781d;
            }
            float f19 = f15 + f14;
            materialPagerIndicator.G = new d[i12];
            int[] iArr = new int[i12];
            if (f16 != f17) {
                setFloatValues(f16, f17);
                while (i15 < i12) {
                    if (materialPagerIndicator.f9794q != null && materialPagerIndicator.f9794q.length > 0 && materialPagerIndicator.f9794q.length > (i14 = i10 + i15)) {
                        materialPagerIndicator.G[i15] = materialPagerIndicator.new d(i14, new f(materialPagerIndicator.f9794q[i14]));
                        iArr[i15] = i14;
                    }
                    i15++;
                }
                addUpdateListener(new a());
            } else {
                setFloatValues(f18, f19);
                while (i15 < i12) {
                    if (materialPagerIndicator.f9794q != null && materialPagerIndicator.f9794q.length > 0 && materialPagerIndicator.f9794q.length > (i13 = i10 - i15)) {
                        materialPagerIndicator.G[i15] = materialPagerIndicator.new d(i13, new b(materialPagerIndicator.f9794q[i13]));
                        iArr[i15] = i13;
                    }
                    i15++;
                }
                addUpdateListener(new b());
            }
            addListener(new C0087c(iArr, f16, f18));
        }
    }

    public class d extends e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f9812c;

        public class a implements ValueAnimator.AnimatorUpdateListener {
            public a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                d dVar = d.this;
                MaterialPagerIndicator.access$1600(MaterialPagerIndicator.this, dVar.f9812c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        }

        public class b extends AnimatorListenerAdapter {
            public b() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                d dVar = d.this;
                MaterialPagerIndicator.access$1600(MaterialPagerIndicator.this, dVar.f9812c, 0.0f);
                MaterialPagerIndicator materialPagerIndicator = MaterialPagerIndicator.this;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                ViewCompat.d.k(materialPagerIndicator);
            }
        }

        public d(int i10, g gVar) {
            super(gVar);
            setFloatValues(1.0E-5f, 1.0f);
            this.f9812c = i10;
            setDuration(MaterialPagerIndicator.this.f9783f);
            setInterpolator(MaterialPagerIndicator.this.H);
            addUpdateListener(new a());
            addListener(new b());
        }
    }

    public abstract class e extends ValueAnimator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f9816a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g f9817b;

        public e(g gVar) {
            this.f9817b = gVar;
        }

        public final void a(float f10) {
            if (this.f9816a || !this.f9817b.a(f10)) {
                return;
            }
            start();
            this.f9816a = true;
        }
    }

    public class f extends g {
        @Override // com.alibaba.felin.core.pager.MaterialPagerIndicator.g
        public final boolean a(float f10) {
            return f10 > this.f9818a;
        }
    }

    public abstract class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f9818a;

        public g(float f10) {
            this.f9818a = f10;
        }

        public abstract boolean a(float f10);
    }

    public MaterialPagerIndicator(Context context) {
        this(context, null, 0);
    }

    public static void access$1500(MaterialPagerIndicator materialPagerIndicator) {
        Arrays.fill(materialPagerIndicator.f9795r, 0.0f);
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        ViewCompat.d.k(materialPagerIndicator);
    }

    public static void access$1600(MaterialPagerIndicator materialPagerIndicator, int i10, float f10) {
        float[] fArr = materialPagerIndicator.f9798u;
        if (fArr == null || fArr.length <= 0 || i10 >= fArr.length) {
            return;
        }
        fArr[i10] = f10;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        ViewCompat.d.k(materialPagerIndicator);
    }

    private int getDesiredHeight() {
        return getPaddingBottom() + getPaddingTop() + this.f9778a;
    }

    private int getDesiredWidth() {
        return getPaddingRight() + getPaddingLeft() + getRequiredWidth();
    }

    private int getRequiredWidth() {
        int i10 = this.f9789l;
        return ((i10 - 1) * this.f9779b) + (this.f9778a * i10);
    }

    private Path getRetreatingJoinPath() {
        Path path = this.B;
        path.rewind();
        RectF rectF = this.E;
        rectF.set(this.f9796s, this.f9784g, this.f9797t, this.f9786i);
        float f10 = this.f9781d;
        path.addRoundRect(rectF, f10, f10, Path.Direction.CW);
        return path;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPageCount(int i10) {
        if (i10 <= 0) {
            return;
        }
        this.f9789l = i10;
        b();
        requestLayout();
    }

    private void setSelectedPage(int i10) {
        int i11;
        int i12 = 0;
        int i13 = this.f9790m;
        if (i10 != i13) {
            this.f9800w = true;
            this.f9791n = i13;
            this.f9790m = i10;
            int iAbs = Math.abs(i10 - i13);
            if (iAbs > 1) {
                if (i10 > this.f9791n) {
                    for (int i14 = 0; i14 < iAbs; i14++) {
                        int i15 = this.f9791n + i14;
                        float[] fArr = this.f9795r;
                        if (fArr != null && i15 < fArr.length) {
                            fArr[i15] = 1.0f;
                            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                            ViewCompat.d.k(this);
                        }
                    }
                } else {
                    for (int i16 = -1; i16 > (-iAbs); i16--) {
                        int i17 = this.f9791n + i16;
                        float[] fArr2 = this.f9795r;
                        if (fArr2 != null && i17 < fArr2.length) {
                            fArr2[i17] = 1.0f;
                            WeakHashMap<View, d1> weakHashMap2 = ViewCompat.f1889a;
                            ViewCompat.d.k(this);
                        }
                    }
                }
            }
            float[] fArr3 = this.f9794q;
            if (fArr3 != null && fArr3.length > 0 && i10 < fArr3.length && (i11 = this.f9791n) < fArr3.length) {
                float f10 = fArr3[i10];
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f9792o, f10);
                c cVar = new c(this, i11, i10, iAbs, i10 > i11 ? new f(f10 - ((f10 - this.f9792o) * 0.25f)) : new b(androidx.appcompat.graphics.drawable.a.a(this.f9792o, f10, 0.25f, f10)));
                this.F = cVar;
                cVar.addListener(new com.alibaba.felin.core.pager.b(this, i12));
                valueAnimatorOfFloat.addUpdateListener(new com.alibaba.felin.core.pager.c(this));
                valueAnimatorOfFloat.addListener(new com.alibaba.felin.core.pager.d(this));
                boolean z10 = this.f9793p;
                long j10 = this.f9780c;
                valueAnimatorOfFloat.setStartDelay(z10 ? j10 / 4 : 0L);
                valueAnimatorOfFloat.setDuration((j10 * 3) / 4);
                valueAnimatorOfFloat.setInterpolator(this.H);
                valueAnimatorOfFloat.start();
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
        Path path;
        Path path2 = this.B;
        path2.rewind();
        float f19 = this.f9781d;
        if ((f12 == 0.0f || f12 == -1.0f) && f13 == 0.0f && (i10 != this.f9790m || !this.f9793p)) {
            path2.addCircle(this.f9794q[i10], this.f9785h, f19, Path.Direction.CW);
        }
        int i11 = this.f9779b;
        RectF rectF2 = this.E;
        if (f12 <= 0.0f || f12 > 0.5f || this.f9796s != -1.0f) {
            rectF = rectF2;
            f14 = f10;
            f15 = 90.0f;
            f16 = -1.0f;
            f17 = 0.5f;
        } else {
            Path path3 = this.C;
            path3.rewind();
            path3.moveTo(f10, this.f9786i);
            f16 = -1.0f;
            rectF2.set(f10 - f19, this.f9784g, f10 + f19, this.f9786i);
            path3.arcTo(rectF2, 90.0f, 180.0f, true);
            float f20 = (i11 * f12) + f10 + f19;
            this.endX1 = f20;
            float f21 = this.f9785h;
            this.endY1 = f21;
            float f22 = this.f9782e;
            float f23 = f10 + f22;
            this.controlX1 = f23;
            float f24 = this.f9784g;
            this.controlY1 = f24;
            this.controlX2 = f20;
            f17 = 0.5f;
            float f25 = f21 - f22;
            this.controlY2 = f25;
            path3.cubicTo(f23, f24, f20, f25, f20, f21);
            this.endX2 = f10;
            float f26 = this.f9786i;
            this.endY2 = f26;
            float f27 = this.endX1;
            this.controlX1 = f27;
            float f28 = this.endY1 + f22;
            this.controlY1 = f28;
            float f29 = f10 + f22;
            this.controlX2 = f29;
            this.controlY2 = f26;
            rectF = rectF2;
            f15 = 90.0f;
            path3.cubicTo(f27, f28, f29, f26, f10, f26);
            int i12 = Build.VERSION.SDK_INT;
            if (i12 < 24) {
                path2.op(path3, Path.Op.UNION);
            } else {
                path2.addPath(path3);
            }
            Path path4 = this.D;
            path4.rewind();
            path4.moveTo(f11, this.f9786i);
            rectF.set(f11 - f19, this.f9784g, f11 + f19, this.f9786i);
            path4.arcTo(rectF, 90.0f, -180.0f, true);
            float f30 = (f11 - f19) - (i11 * f12);
            this.endX1 = f30;
            float f31 = this.f9785h;
            this.endY1 = f31;
            float f32 = f11 - f22;
            this.controlX1 = f32;
            float f33 = this.f9784g;
            this.controlY1 = f33;
            this.controlX2 = f30;
            float f34 = f31 - f22;
            this.controlY2 = f34;
            path4.cubicTo(f32, f33, f30, f34, f30, f31);
            this.endX2 = f11;
            float f35 = this.f9786i;
            this.endY2 = f35;
            float f36 = this.endX1;
            this.controlX1 = f36;
            float f37 = this.endY1 + f22;
            this.controlY1 = f37;
            float f38 = f11 - f22;
            this.controlX2 = f38;
            this.controlY2 = f35;
            f14 = f10;
            path4.cubicTo(f36, f37, f38, f35, f11, f35);
            if (i12 < 24) {
                path2.op(path4, Path.Op.UNION);
            } else {
                path2.addPath(path4);
            }
        }
        if (f12 <= f17 || f12 >= 1.0f || this.f9796s != f16) {
            f18 = f14;
            path = path2;
        } else {
            float f39 = (f12 - 0.2f) * 1.25f;
            path2.moveTo(f14, this.f9786i);
            rectF.set(f14 - f19, this.f9784g, f14 + f19, this.f9786i);
            path2.arcTo(rectF, f15, 180.0f, true);
            float f40 = f14 + f19 + (i11 / 2);
            this.endX1 = f40;
            float f41 = this.f9785h - (f39 * f19);
            this.endY1 = f41;
            float f42 = f40 - (f39 * f19);
            this.controlX1 = f42;
            float f43 = this.f9784g;
            this.controlY1 = f43;
            float f44 = 1.0f - f39;
            float f45 = f40 - (f44 * f19);
            this.controlX2 = f45;
            this.controlY2 = f41;
            path = path2;
            path.cubicTo(f42, f43, f45, f41, f40, f41);
            this.endX2 = f11;
            float f46 = this.f9784g;
            this.endY2 = f46;
            float f47 = this.endX1;
            float f48 = (f44 * f19) + f47;
            this.controlX1 = f48;
            float f49 = this.endY1;
            this.controlY1 = f49;
            float f50 = f47 + (f39 * f19);
            this.controlX2 = f50;
            this.controlY2 = f46;
            path.cubicTo(f48, f49, f50, f46, f11, f46);
            rectF.set(f11 - f19, this.f9784g, f11 + f19, this.f9786i);
            path.arcTo(rectF, 270.0f, 180.0f, true);
            float f51 = (f39 * f19) + this.f9785h;
            this.endY1 = f51;
            float f52 = this.endX1;
            float f53 = (f39 * f19) + f52;
            this.controlX1 = f53;
            float f54 = this.f9786i;
            this.controlY1 = f54;
            float f55 = (f44 * f19) + f52;
            this.controlX2 = f55;
            this.controlY2 = f51;
            path.cubicTo(f53, f54, f55, f51, f52, f51);
            this.endX2 = f14;
            float f56 = this.f9786i;
            this.endY2 = f56;
            float f57 = this.endX1;
            float f58 = f57 - (f44 * f19);
            this.controlX1 = f58;
            float f59 = this.endY1;
            this.controlY1 = f59;
            float f60 = f57 - (f39 * f19);
            this.controlX2 = f60;
            this.controlY2 = f56;
            f18 = f14;
            path.cubicTo(f58, f59, f60, f56, f18, f56);
        }
        if (f12 == 1.0f && this.f9796s == f16) {
            rectF.set(f18 - f19, this.f9784g, f11 + f19, this.f9786i);
            path.addRoundRect(rectF, f19, f19, Path.Direction.CW);
        }
        if (f13 > 1.0E-5f) {
            path.addCircle(f18, this.f9785h, f13 * f19, Path.Direction.CW);
        }
        return path;
    }

    public final void b() {
        float[] fArr = new float[this.f9789l - 1];
        this.f9795r = fArr;
        Arrays.fill(fArr, 0.0f);
        float[] fArr2 = new float[this.f9789l];
        this.f9798u = fArr2;
        Arrays.fill(fArr2, 0.0f);
        this.f9796s = -1.0f;
        this.f9797t = -1.0f;
        this.f9793p = true;
    }

    public final void c() {
        int i10;
        ViewPager viewPager = this.f9788k;
        if (viewPager != null) {
            this.f9790m = viewPager.getCurrentItem();
        } else {
            this.f9790m = 0;
        }
        float[] fArr = this.f9794q;
        if (fArr == null || fArr.length <= 0 || (i10 = this.f9790m) >= fArr.length) {
            return;
        }
        this.f9792o = fArr[i10];
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        int i10;
        if (this.f9788k == null || this.f9789l <= 0 || (fArr = this.f9794q) == null || fArr.length <= 0 || (fArr2 = this.f9795r) == null || fArr2.length <= 0 || (fArr3 = this.f9798u) == null || fArr3.length <= 0) {
            return;
        }
        Path path = this.A;
        path.rewind();
        int i11 = 0;
        while (true) {
            int i12 = this.f9789l;
            if (i11 >= i12) {
                break;
            }
            int i13 = i12 - 1;
            int i14 = i11 == i13 ? i11 : i11 + 1;
            if (Build.VERSION.SDK_INT < 24) {
                float[] fArr4 = this.f9794q;
                path.op(a(i11, fArr4[i11], fArr4[i14], i11 != i13 ? this.f9795r[i11] : -1.0f, this.f9798u[i11]), Path.Op.UNION);
                i10 = i11;
            } else {
                int i15 = i11;
                float[] fArr5 = this.f9794q;
                i10 = i15;
                path.addPath(a(i10, fArr5[i15], fArr5[i14], i15 != i13 ? this.f9795r[i15] : -1.0f, this.f9798u[i15]));
            }
            i11 = i10 + 1;
        }
        if (this.f9796s != -1.0f) {
            Path retreatingJoinPath = getRetreatingJoinPath();
            if (Build.VERSION.SDK_INT < 24) {
                path.op(retreatingJoinPath, Path.Op.UNION);
            } else {
                path.addPath(retreatingJoinPath);
            }
        }
        int i16 = this.f9789l;
        if (i16 >= 0 && i16 <= 20) {
            canvas.drawPath(path, this.f9801x);
        }
        boolean z10 = this.f9787j;
        float f10 = this.f9781d;
        if (z10) {
            for (int i17 = 0; i17 < this.f9789l; i17++) {
                float[] fArr6 = this.f9794q;
                if (fArr6 != null && fArr6.length > 0 && fArr6.length > i17) {
                    canvas.drawCircle(fArr6[i17], this.f9785h, f10, this.f9803z);
                }
            }
        }
        canvas.drawCircle(this.f9792o, this.f9785h, f10, this.f9802y);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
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
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = desiredWidth - getPaddingRight();
        getPaddingBottom();
        float requiredWidth = (((paddingRight - paddingLeft) - getRequiredWidth()) / 2) + paddingLeft;
        float f10 = this.f9781d;
        float f11 = requiredWidth + f10;
        this.f9794q = new float[this.f9789l];
        int i12 = 0;
        while (true) {
            int i13 = this.f9789l;
            int i14 = this.f9778a;
            if (i12 >= i13) {
                float f12 = paddingTop;
                this.f9784g = f12;
                this.f9785h = f12 + f10;
                this.f9786i = paddingTop + i14;
                c();
                return;
            }
            this.f9794q[i12] = ((i14 + this.f9779b) * i12) + f11;
            i12++;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.h
    public void onPageScrollStateChanged(int i10) {
        ViewPager.h hVar = this.I;
        if (hVar != null) {
            hVar.onPageScrollStateChanged(i10);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.h
    public void onPageScrolled(int i10, float f10, int i11) {
        int iMin;
        float f11;
        if (this.f9788k instanceof LoopViewPager) {
            i10 = LoopViewPager.toRealPosition(i10, this.f9789l);
        }
        if (this.f9799v) {
            int i12 = this.f9800w ? this.f9791n : this.f9790m;
            if (i12 != i10) {
                f11 = 1.0f - f10;
                iMin = f11 == 1.0f ? Math.min(i12, i10) : i10;
            } else {
                iMin = i10;
                f11 = f10;
            }
            float[] fArr = this.f9795r;
            if (fArr != null && iMin < fArr.length) {
                fArr[iMin] = f11;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                ViewCompat.d.k(this);
            }
        }
        ViewPager.h hVar = this.I;
        if (hVar != null) {
            hVar.onPageScrolled(i10, f10, i11);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.h
    public void onPageSelected(int i10) {
        if (this.f9788k instanceof LoopViewPager) {
            i10 = LoopViewPager.toRealPosition(i10, this.f9789l);
        }
        if (this.f9799v) {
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
        this.f9799v = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f9799v = false;
    }

    public void setOnPageChangeListener(ViewPager.h hVar) {
        this.I = hVar;
    }

    public void setViewPager(ViewPager viewPager) {
        if (viewPager == null || viewPager.getAdapter() == null) {
            return;
        }
        this.f9788k = viewPager;
        viewPager.addOnPageChangeListener(this);
        if (viewPager.getAdapter().getCount() > 0) {
            setPageCount(viewPager.getAdapter().getCount());
        }
        viewPager.getAdapter().registerDataSetObserver(new a());
        c();
    }

    public MaterialPagerIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaterialPagerIndicator(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        int i11 = (int) context.getResources().getDisplayMetrics().density;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.aliexpress.app.d.m2, i10, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, i11 * 8);
        this.f9778a = dimensionPixelSize;
        float f10 = dimensionPixelSize / 2;
        this.f9781d = f10;
        this.f9782e = f10 / 2.0f;
        this.f9779b = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, i11 * 12);
        long integer = typedArrayObtainStyledAttributes.getInteger(0, 400);
        this.f9780c = integer;
        this.f9783f = integer / 2;
        int color = typedArrayObtainStyledAttributes.getColor(5, -2130706433);
        int color2 = typedArrayObtainStyledAttributes.getColor(1, -1);
        this.f9787j = typedArrayObtainStyledAttributes.getBoolean(4, false);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint(1);
        this.f9801x = paint;
        paint.setColor(color);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint(1);
        this.f9802y = paint2;
        paint2.setColor(color2);
        paint2.setAntiAlias(true);
        this.H = new h2.b();
        Paint paint3 = new Paint(1);
        this.f9803z = paint3;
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
