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
    public final int f11887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f11889c;
    float controlX1;
    float controlX2;
    float controlY1;
    float controlY2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f11890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f11891e;
    float endX1;
    float endX2;
    float endY1;
    float endY2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f11892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f11893g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f11894h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f11895i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f11896j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ViewPager f11897k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11898l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11899m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11900n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f11901o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f11902p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float[] f11903q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float[] f11904r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f11905s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f11906t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float[] f11907u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f11908v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f11909w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Paint f11910x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Paint f11911y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Paint f11912z;

    public class a extends DataSetObserver {
        public a() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            MaterialPagerIndicator materialPagerIndicator = MaterialPagerIndicator.this;
            if (materialPagerIndicator.f11897k.getAdapter().getCount() > 0) {
                materialPagerIndicator.setPageCount(materialPagerIndicator.f11897k.getAdapter().getCount());
            }
        }
    }

    public class b extends g {
        @Override // com.alibaba.felin.core.pager.MaterialPagerIndicator.g
        public final boolean a(float f12) {
            return f12 < this.f11927a;
        }
    }

    public class c extends e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MaterialPagerIndicator f11914c;

        public class a implements ValueAnimator.AnimatorUpdateListener {
            public a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                c cVar = c.this;
                cVar.f11914c.f11905s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                MaterialPagerIndicator materialPagerIndicator = cVar.f11914c;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                ViewCompat.d.k(materialPagerIndicator);
                for (d dVar : cVar.f11914c.G) {
                    dVar.a(cVar.f11914c.f11905s);
                }
            }
        }

        public class b implements ValueAnimator.AnimatorUpdateListener {
            public b() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                c cVar = c.this;
                cVar.f11914c.f11906t = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                MaterialPagerIndicator materialPagerIndicator = cVar.f11914c;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                ViewCompat.d.k(materialPagerIndicator);
                for (d dVar : cVar.f11914c.G) {
                    dVar.a(cVar.f11914c.f11906t);
                }
            }
        }

        /* JADX INFO: renamed from: com.alibaba.felin.core.pager.MaterialPagerIndicator$c$c, reason: collision with other inner class name */
        public class C0127c extends AnimatorListenerAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int[] f11917a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ float f11918b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ float f11919c;

            public C0127c(int[] iArr, float f12, float f13) {
                this.f11917a = iArr;
                this.f11918b = f12;
                this.f11919c = f13;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                c cVar = c.this;
                cVar.f11914c.f11905s = -1.0f;
                cVar.f11914c.f11906t = -1.0f;
                MaterialPagerIndicator materialPagerIndicator = cVar.f11914c;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                ViewCompat.d.k(materialPagerIndicator);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                c cVar = c.this;
                cVar.f11914c.getClass();
                MaterialPagerIndicator.access$1500(cVar.f11914c);
                for (int i12 : this.f11917a) {
                    MaterialPagerIndicator.access$1600(cVar.f11914c, i12, 1.0E-5f);
                }
                cVar.f11914c.f11905s = this.f11918b;
                cVar.f11914c.f11906t = this.f11919c;
                MaterialPagerIndicator materialPagerIndicator = cVar.f11914c;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                ViewCompat.d.k(materialPagerIndicator);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(MaterialPagerIndicator materialPagerIndicator, int i12, int i13, int i14, g gVar) {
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
            this.f11914c = materialPagerIndicator;
            setDuration(materialPagerIndicator.f11892f);
            setInterpolator(materialPagerIndicator.H);
            if (i13 > i12) {
                fMin = Math.min(materialPagerIndicator.f11903q[i12], materialPagerIndicator.f11901o);
                f12 = materialPagerIndicator.f11890d;
            } else {
                fMin = materialPagerIndicator.f11903q[i13];
                f12 = materialPagerIndicator.f11890d;
            }
            float f18 = fMin - f12;
            if (i13 > i12) {
                f13 = materialPagerIndicator.f11903q[i13];
                f14 = materialPagerIndicator.f11890d;
            } else {
                f13 = materialPagerIndicator.f11903q[i13];
                f14 = materialPagerIndicator.f11890d;
            }
            float f19 = f13 - f14;
            if (i13 > i12) {
                fMax = materialPagerIndicator.f11903q[i13];
                f15 = materialPagerIndicator.f11890d;
            } else {
                fMax = Math.max(materialPagerIndicator.f11903q[i12], materialPagerIndicator.f11901o);
                f15 = materialPagerIndicator.f11890d;
            }
            float f22 = f15 + fMax;
            if (i13 > i12) {
                f16 = materialPagerIndicator.f11903q[i13];
                f17 = materialPagerIndicator.f11890d;
            } else {
                f16 = materialPagerIndicator.f11903q[i13];
                f17 = materialPagerIndicator.f11890d;
            }
            float f23 = f17 + f16;
            materialPagerIndicator.G = new d[i14];
            int[] iArr = new int[i14];
            if (f18 != f19) {
                setFloatValues(f18, f19);
                while (i17 < i14) {
                    if (materialPagerIndicator.f11903q != null && materialPagerIndicator.f11903q.length > 0 && materialPagerIndicator.f11903q.length > (i16 = i12 + i17)) {
                        materialPagerIndicator.G[i17] = materialPagerIndicator.new d(i16, new f(materialPagerIndicator.f11903q[i16]));
                        iArr[i17] = i16;
                    }
                    i17++;
                }
                addUpdateListener(new a());
            } else {
                setFloatValues(f22, f23);
                while (i17 < i14) {
                    if (materialPagerIndicator.f11903q != null && materialPagerIndicator.f11903q.length > 0 && materialPagerIndicator.f11903q.length > (i15 = i12 - i17)) {
                        materialPagerIndicator.G[i17] = materialPagerIndicator.new d(i15, new b(materialPagerIndicator.f11903q[i15]));
                        iArr[i17] = i15;
                    }
                    i17++;
                }
                addUpdateListener(new b());
            }
            addListener(new C0127c(iArr, f18, f22));
        }
    }

    public class d extends e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11921c;

        public class a implements ValueAnimator.AnimatorUpdateListener {
            public a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                d dVar = d.this;
                MaterialPagerIndicator.access$1600(MaterialPagerIndicator.this, dVar.f11921c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        }

        public class b extends AnimatorListenerAdapter {
            public b() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                d dVar = d.this;
                MaterialPagerIndicator.access$1600(MaterialPagerIndicator.this, dVar.f11921c, 0.0f);
                MaterialPagerIndicator materialPagerIndicator = MaterialPagerIndicator.this;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                ViewCompat.d.k(materialPagerIndicator);
            }
        }

        public d(int i12, g gVar) {
            super(gVar);
            setFloatValues(1.0E-5f, 1.0f);
            this.f11921c = i12;
            setDuration(MaterialPagerIndicator.this.f11892f);
            setInterpolator(MaterialPagerIndicator.this.H);
            addUpdateListener(new a());
            addListener(new b());
        }
    }

    public abstract class e extends ValueAnimator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f11925a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g f11926b;

        public e(g gVar) {
            this.f11926b = gVar;
        }

        public final void a(float f12) {
            if (this.f11925a || !this.f11926b.a(f12)) {
                return;
            }
            start();
            this.f11925a = true;
        }
    }

    public class f extends g {
        @Override // com.alibaba.felin.core.pager.MaterialPagerIndicator.g
        public final boolean a(float f12) {
            return f12 > this.f11927a;
        }
    }

    public abstract class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f11927a;

        public g(float f12) {
            this.f11927a = f12;
        }

        public abstract boolean a(float f12);
    }

    public MaterialPagerIndicator(Context context) {
        this(context, null, 0);
    }

    public static void access$1500(MaterialPagerIndicator materialPagerIndicator) {
        Arrays.fill(materialPagerIndicator.f11904r, 0.0f);
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        ViewCompat.d.k(materialPagerIndicator);
    }

    public static void access$1600(MaterialPagerIndicator materialPagerIndicator, int i12, float f12) {
        float[] fArr = materialPagerIndicator.f11907u;
        if (fArr == null || fArr.length <= 0 || i12 >= fArr.length) {
            return;
        }
        fArr[i12] = f12;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        ViewCompat.d.k(materialPagerIndicator);
    }

    private int getDesiredHeight() {
        return getPaddingBottom() + getPaddingTop() + this.f11887a;
    }

    private int getDesiredWidth() {
        return getPaddingRight() + getPaddingLeft() + getRequiredWidth();
    }

    private int getRequiredWidth() {
        int i12 = this.f11898l;
        return ((i12 - 1) * this.f11888b) + (this.f11887a * i12);
    }

    private Path getRetreatingJoinPath() {
        Path path = this.B;
        path.rewind();
        RectF rectF = this.E;
        rectF.set(this.f11905s, this.f11893g, this.f11906t, this.f11895i);
        float f12 = this.f11890d;
        path.addRoundRect(rectF, f12, f12, Path.Direction.CW);
        return path;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPageCount(int i12) {
        if (i12 <= 0) {
            return;
        }
        this.f11898l = i12;
        b();
        requestLayout();
    }

    private void setSelectedPage(int i12) {
        int i13;
        int i14 = 0;
        int i15 = this.f11899m;
        if (i12 != i15) {
            this.f11909w = true;
            this.f11900n = i15;
            this.f11899m = i12;
            int iAbs = Math.abs(i12 - i15);
            if (iAbs > 1) {
                if (i12 > this.f11900n) {
                    for (int i16 = 0; i16 < iAbs; i16++) {
                        int i17 = this.f11900n + i16;
                        float[] fArr = this.f11904r;
                        if (fArr != null && i17 < fArr.length) {
                            fArr[i17] = 1.0f;
                            WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                            ViewCompat.d.k(this);
                        }
                    }
                } else {
                    for (int i18 = -1; i18 > (-iAbs); i18--) {
                        int i19 = this.f11900n + i18;
                        float[] fArr2 = this.f11904r;
                        if (fArr2 != null && i19 < fArr2.length) {
                            fArr2[i19] = 1.0f;
                            WeakHashMap<View, d1> weakHashMap2 = ViewCompat.f2417a;
                            ViewCompat.d.k(this);
                        }
                    }
                }
            }
            float[] fArr3 = this.f11903q;
            if (fArr3 != null && fArr3.length > 0 && i12 < fArr3.length && (i13 = this.f11900n) < fArr3.length) {
                float f12 = fArr3[i12];
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f11901o, f12);
                c cVar = new c(this, i13, i12, iAbs, i12 > i13 ? new f(f12 - ((f12 - this.f11901o) * 0.25f)) : new b(androidx.appcompat.graphics.drawable.a.a(this.f11901o, f12, 0.25f, f12)));
                this.F = cVar;
                cVar.addListener(new com.alibaba.felin.core.pager.b(this, i14));
                valueAnimatorOfFloat.addUpdateListener(new com.alibaba.felin.core.pager.c(this));
                valueAnimatorOfFloat.addListener(new com.alibaba.felin.core.pager.d(this));
                boolean z12 = this.f11902p;
                long j12 = this.f11889c;
                valueAnimatorOfFloat.setStartDelay(z12 ? j12 / 4 : 0L);
                valueAnimatorOfFloat.setDuration((j12 * 3) / 4);
                valueAnimatorOfFloat.setInterpolator(this.H);
                valueAnimatorOfFloat.start();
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
        Path path;
        Path path2 = this.B;
        path2.rewind();
        float f23 = this.f11890d;
        if ((f14 == 0.0f || f14 == -1.0f) && f15 == 0.0f && (i12 != this.f11899m || !this.f11902p)) {
            path2.addCircle(this.f11903q[i12], this.f11894h, f23, Path.Direction.CW);
        }
        int i13 = this.f11888b;
        RectF rectF2 = this.E;
        if (f14 <= 0.0f || f14 > 0.5f || this.f11905s != -1.0f) {
            rectF = rectF2;
            f16 = f12;
            f17 = 90.0f;
            f18 = -1.0f;
            f19 = 0.5f;
        } else {
            Path path3 = this.C;
            path3.rewind();
            path3.moveTo(f12, this.f11895i);
            f18 = -1.0f;
            rectF2.set(f12 - f23, this.f11893g, f12 + f23, this.f11895i);
            path3.arcTo(rectF2, 90.0f, 180.0f, true);
            float f24 = (i13 * f14) + f12 + f23;
            this.endX1 = f24;
            float f25 = this.f11894h;
            this.endY1 = f25;
            float f26 = this.f11891e;
            float f27 = f12 + f26;
            this.controlX1 = f27;
            float f28 = this.f11893g;
            this.controlY1 = f28;
            this.controlX2 = f24;
            f19 = 0.5f;
            float f29 = f25 - f26;
            this.controlY2 = f29;
            path3.cubicTo(f27, f28, f24, f29, f24, f25);
            this.endX2 = f12;
            float f32 = this.f11895i;
            this.endY2 = f32;
            float f33 = this.endX1;
            this.controlX1 = f33;
            float f34 = this.endY1 + f26;
            this.controlY1 = f34;
            float f35 = f12 + f26;
            this.controlX2 = f35;
            this.controlY2 = f32;
            rectF = rectF2;
            f17 = 90.0f;
            path3.cubicTo(f33, f34, f35, f32, f12, f32);
            int i14 = Build.VERSION.SDK_INT;
            if (i14 < 24) {
                path2.op(path3, Path.Op.UNION);
            } else {
                path2.addPath(path3);
            }
            Path path4 = this.D;
            path4.rewind();
            path4.moveTo(f13, this.f11895i);
            rectF.set(f13 - f23, this.f11893g, f13 + f23, this.f11895i);
            path4.arcTo(rectF, 90.0f, -180.0f, true);
            float f36 = (f13 - f23) - (i13 * f14);
            this.endX1 = f36;
            float f37 = this.f11894h;
            this.endY1 = f37;
            float f38 = f13 - f26;
            this.controlX1 = f38;
            float f39 = this.f11893g;
            this.controlY1 = f39;
            this.controlX2 = f36;
            float f40 = f37 - f26;
            this.controlY2 = f40;
            path4.cubicTo(f38, f39, f36, f40, f36, f37);
            this.endX2 = f13;
            float f42 = this.f11895i;
            this.endY2 = f42;
            float f43 = this.endX1;
            this.controlX1 = f43;
            float f44 = this.endY1 + f26;
            this.controlY1 = f44;
            float f45 = f13 - f26;
            this.controlX2 = f45;
            this.controlY2 = f42;
            f16 = f12;
            path4.cubicTo(f43, f44, f45, f42, f13, f42);
            if (i14 < 24) {
                path2.op(path4, Path.Op.UNION);
            } else {
                path2.addPath(path4);
            }
        }
        if (f14 <= f19 || f14 >= 1.0f || this.f11905s != f18) {
            f22 = f16;
            path = path2;
        } else {
            float f46 = (f14 - 0.2f) * 1.25f;
            path2.moveTo(f16, this.f11895i);
            rectF.set(f16 - f23, this.f11893g, f16 + f23, this.f11895i);
            path2.arcTo(rectF, f17, 180.0f, true);
            float f47 = f16 + f23 + (i13 / 2);
            this.endX1 = f47;
            float f48 = this.f11894h - (f46 * f23);
            this.endY1 = f48;
            float f49 = f47 - (f46 * f23);
            this.controlX1 = f49;
            float f51 = this.f11893g;
            this.controlY1 = f51;
            float f52 = 1.0f - f46;
            float f53 = f47 - (f52 * f23);
            this.controlX2 = f53;
            this.controlY2 = f48;
            path = path2;
            path.cubicTo(f49, f51, f53, f48, f47, f48);
            this.endX2 = f13;
            float f54 = this.f11893g;
            this.endY2 = f54;
            float f55 = this.endX1;
            float f56 = (f52 * f23) + f55;
            this.controlX1 = f56;
            float f57 = this.endY1;
            this.controlY1 = f57;
            float f58 = f55 + (f46 * f23);
            this.controlX2 = f58;
            this.controlY2 = f54;
            path.cubicTo(f56, f57, f58, f54, f13, f54);
            rectF.set(f13 - f23, this.f11893g, f13 + f23, this.f11895i);
            path.arcTo(rectF, 270.0f, 180.0f, true);
            float f59 = (f46 * f23) + this.f11894h;
            this.endY1 = f59;
            float f60 = this.endX1;
            float f62 = (f46 * f23) + f60;
            this.controlX1 = f62;
            float f63 = this.f11895i;
            this.controlY1 = f63;
            float f64 = (f52 * f23) + f60;
            this.controlX2 = f64;
            this.controlY2 = f59;
            path.cubicTo(f62, f63, f64, f59, f60, f59);
            this.endX2 = f16;
            float f65 = this.f11895i;
            this.endY2 = f65;
            float f66 = this.endX1;
            float f67 = f66 - (f52 * f23);
            this.controlX1 = f67;
            float f68 = this.endY1;
            this.controlY1 = f68;
            float f69 = f66 - (f46 * f23);
            this.controlX2 = f69;
            this.controlY2 = f65;
            f22 = f16;
            path.cubicTo(f67, f68, f69, f65, f22, f65);
        }
        if (f14 == 1.0f && this.f11905s == f18) {
            rectF.set(f22 - f23, this.f11893g, f13 + f23, this.f11895i);
            path.addRoundRect(rectF, f23, f23, Path.Direction.CW);
        }
        if (f15 > 1.0E-5f) {
            path.addCircle(f22, this.f11894h, f15 * f23, Path.Direction.CW);
        }
        return path;
    }

    public final void b() {
        float[] fArr = new float[this.f11898l - 1];
        this.f11904r = fArr;
        Arrays.fill(fArr, 0.0f);
        float[] fArr2 = new float[this.f11898l];
        this.f11907u = fArr2;
        Arrays.fill(fArr2, 0.0f);
        this.f11905s = -1.0f;
        this.f11906t = -1.0f;
        this.f11902p = true;
    }

    public final void c() {
        int i12;
        ViewPager viewPager = this.f11897k;
        if (viewPager != null) {
            this.f11899m = viewPager.getCurrentItem();
        } else {
            this.f11899m = 0;
        }
        float[] fArr = this.f11903q;
        if (fArr == null || fArr.length <= 0 || (i12 = this.f11899m) >= fArr.length) {
            return;
        }
        this.f11901o = fArr[i12];
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        int i12;
        if (this.f11897k == null || this.f11898l <= 0 || (fArr = this.f11903q) == null || fArr.length <= 0 || (fArr2 = this.f11904r) == null || fArr2.length <= 0 || (fArr3 = this.f11907u) == null || fArr3.length <= 0) {
            return;
        }
        Path path = this.A;
        path.rewind();
        int i13 = 0;
        while (true) {
            int i14 = this.f11898l;
            if (i13 >= i14) {
                break;
            }
            int i15 = i14 - 1;
            int i16 = i13 == i15 ? i13 : i13 + 1;
            if (Build.VERSION.SDK_INT < 24) {
                float[] fArr4 = this.f11903q;
                path.op(a(i13, fArr4[i13], fArr4[i16], i13 != i15 ? this.f11904r[i13] : -1.0f, this.f11907u[i13]), Path.Op.UNION);
                i12 = i13;
            } else {
                int i17 = i13;
                float[] fArr5 = this.f11903q;
                i12 = i17;
                path.addPath(a(i12, fArr5[i17], fArr5[i16], i17 != i15 ? this.f11904r[i17] : -1.0f, this.f11907u[i17]));
            }
            i13 = i12 + 1;
        }
        if (this.f11905s != -1.0f) {
            Path retreatingJoinPath = getRetreatingJoinPath();
            if (Build.VERSION.SDK_INT < 24) {
                path.op(retreatingJoinPath, Path.Op.UNION);
            } else {
                path.addPath(retreatingJoinPath);
            }
        }
        int i18 = this.f11898l;
        if (i18 >= 0 && i18 <= 20) {
            canvas.drawPath(path, this.f11910x);
        }
        boolean z12 = this.f11896j;
        float f12 = this.f11890d;
        if (z12) {
            for (int i19 = 0; i19 < this.f11898l; i19++) {
                float[] fArr6 = this.f11903q;
                if (fArr6 != null && fArr6.length > 0 && fArr6.length > i19) {
                    canvas.drawCircle(fArr6[i19], this.f11894h, f12, this.f11912z);
                }
            }
        }
        canvas.drawCircle(this.f11901o, this.f11894h, f12, this.f11911y);
    }

    @Override // android.view.View
    public void onMeasure(int i12, int i13) {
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
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = desiredWidth - getPaddingRight();
        getPaddingBottom();
        float requiredWidth = (((paddingRight - paddingLeft) - getRequiredWidth()) / 2) + paddingLeft;
        float f12 = this.f11890d;
        float f13 = requiredWidth + f12;
        this.f11903q = new float[this.f11898l];
        int i14 = 0;
        while (true) {
            int i15 = this.f11898l;
            int i16 = this.f11887a;
            if (i14 >= i15) {
                float f14 = paddingTop;
                this.f11893g = f14;
                this.f11894h = f14 + f12;
                this.f11895i = paddingTop + i16;
                c();
                return;
            }
            this.f11903q[i14] = ((i16 + this.f11888b) * i14) + f13;
            i14++;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.h
    public void onPageScrollStateChanged(int i12) {
        ViewPager.h hVar = this.I;
        if (hVar != null) {
            hVar.onPageScrollStateChanged(i12);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.h
    public void onPageScrolled(int i12, float f12, int i13) {
        int iMin;
        float f13;
        if (this.f11897k instanceof LoopViewPager) {
            i12 = LoopViewPager.toRealPosition(i12, this.f11898l);
        }
        if (this.f11908v) {
            int i14 = this.f11909w ? this.f11900n : this.f11899m;
            if (i14 != i12) {
                f13 = 1.0f - f12;
                iMin = f13 == 1.0f ? Math.min(i14, i12) : i12;
            } else {
                iMin = i12;
                f13 = f12;
            }
            float[] fArr = this.f11904r;
            if (fArr != null && iMin < fArr.length) {
                fArr[iMin] = f13;
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                ViewCompat.d.k(this);
            }
        }
        ViewPager.h hVar = this.I;
        if (hVar != null) {
            hVar.onPageScrolled(i12, f12, i13);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.h
    public void onPageSelected(int i12) {
        if (this.f11897k instanceof LoopViewPager) {
            i12 = LoopViewPager.toRealPosition(i12, this.f11898l);
        }
        if (this.f11908v) {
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
        this.f11908v = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f11908v = false;
    }

    public void setOnPageChangeListener(ViewPager.h hVar) {
        this.I = hVar;
    }

    public void setViewPager(ViewPager viewPager) {
        if (viewPager == null || viewPager.getAdapter() == null) {
            return;
        }
        this.f11897k = viewPager;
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

    public MaterialPagerIndicator(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        int i13 = (int) context.getResources().getDisplayMetrics().density;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.aliexpress.app.d.f25055m2, i12, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, i13 * 8);
        this.f11887a = dimensionPixelSize;
        float f12 = dimensionPixelSize / 2;
        this.f11890d = f12;
        this.f11891e = f12 / 2.0f;
        this.f11888b = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, i13 * 12);
        long integer = typedArrayObtainStyledAttributes.getInteger(0, 400);
        this.f11889c = integer;
        this.f11892f = integer / 2;
        int color = typedArrayObtainStyledAttributes.getColor(5, -2130706433);
        int color2 = typedArrayObtainStyledAttributes.getColor(1, -1);
        this.f11896j = typedArrayObtainStyledAttributes.getBoolean(4, false);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint(1);
        this.f11910x = paint;
        paint.setColor(color);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint(1);
        this.f11911y = paint2;
        paint2.setColor(color2);
        paint2.setAntiAlias(true);
        this.H = new h2.b();
        Paint paint3 = new Paint(1);
        this.f11912z = paint3;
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
