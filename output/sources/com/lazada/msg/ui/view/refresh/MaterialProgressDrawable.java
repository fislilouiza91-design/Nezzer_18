package com.lazada.msg.ui.view.refresh;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class MaterialProgressDrawable extends Drawable implements Animatable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final LinearInterpolator f48510l = new LinearInterpolator();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final b f48511m = new b();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final d f48512n = new d();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final AccelerateDecelerateInterpolator f48513o = new AccelerateDecelerateInterpolator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f48514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<Animation> f48515b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f48516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f48517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Resources f48518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SwipyRefreshLayout f48519f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.lazada.msg.ui.view.refresh.c f48520g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f48521h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f48522i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public double f48523j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.lazada.msg.ui.view.refresh.a f48524k;

    @Retention(RetentionPolicy.CLASS)
    public @interface ProgressDrawableSize {
    }

    public class a implements Drawable.Callback {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void invalidateDrawable(Drawable drawable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1203979851")) {
                iSurgeon.surgeon$dispatch("-1203979851", new Object[]{this, drawable});
            } else {
                MaterialProgressDrawable.this.invalidateSelf();
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1424144499")) {
                iSurgeon.surgeon$dispatch("-1424144499", new Object[]{this, drawable, runnable, Long.valueOf(j12)});
            } else {
                MaterialProgressDrawable.this.scheduleSelf(runnable, j12);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1600174238")) {
                iSurgeon.surgeon$dispatch("1600174238", new Object[]{this, drawable, runnable});
            } else {
                MaterialProgressDrawable.this.unscheduleSelf(runnable);
            }
        }
    }

    public static class b extends AccelerateDecelerateInterpolator {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.view.animation.AccelerateDecelerateInterpolator, android.animation.TimeInterpolator
        public final float getInterpolation(float f12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1971817488") ? ((Float) iSurgeon.surgeon$dispatch("-1971817488", new Object[]{this, Float.valueOf(f12)})).floatValue() : super.getInterpolation(Math.max(0.0f, (f12 - 0.5f) * 2.0f));
        }
    }

    public static class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final RectF f48526a = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Paint f48527b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Paint f48528c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final a f48529d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f48530e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f48531f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f48532g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f48533h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f48534i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int[] f48535j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f48536k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f48537l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f48538m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f48539n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f48540o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public Path f48541p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public float f48542q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public double f48543r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f48544s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f48545t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f48546u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final Paint f48547v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f48548w;

        public c(a aVar) {
            Paint paint = new Paint();
            this.f48527b = paint;
            Paint paint2 = new Paint();
            this.f48528c = paint2;
            this.f48530e = 0.0f;
            this.f48531f = 0.0f;
            this.f48532g = 0.0f;
            this.f48533h = 5.0f;
            this.f48534i = 2.5f;
            this.f48547v = new Paint();
            this.f48529d = aVar;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
        }

        public final void A() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1205325720")) {
                iSurgeon.surgeon$dispatch("1205325720", new Object[]{this});
                return;
            }
            this.f48537l = this.f48530e;
            this.f48538m = this.f48531f;
            this.f48539n = this.f48532g;
        }

        public final void a(Canvas canvas, Rect rect) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "499744489")) {
                iSurgeon.surgeon$dispatch("499744489", new Object[]{this, canvas, rect});
                return;
            }
            RectF rectF = this.f48526a;
            rectF.set(rect);
            float f12 = this.f48534i;
            rectF.inset(f12, f12);
            float f13 = this.f48530e;
            float f14 = this.f48532g;
            float f15 = (f13 + f14) * 360.0f;
            float f16 = ((this.f48531f + f14) * 360.0f) - f15;
            Paint paint = this.f48527b;
            paint.setColor(this.f48535j[this.f48536k]);
            canvas.drawArc(rectF, f15, f16, false, paint);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "626519489")) {
                iSurgeon2.surgeon$dispatch("626519489", new Object[]{this, canvas, Float.valueOf(f15), Float.valueOf(f16), rect});
            } else if (this.f48540o) {
                Path path = this.f48541p;
                if (path == null) {
                    Path path2 = new Path();
                    this.f48541p = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float f17 = (((int) this.f48534i) / 2) * this.f48542q;
                float fCos = (float) ((Math.cos(0.0d) * this.f48543r) + ((double) rect.exactCenterX()));
                float fSin = (float) ((Math.sin(0.0d) * this.f48543r) + ((double) rect.exactCenterY()));
                this.f48541p.moveTo(0.0f, 0.0f);
                this.f48541p.lineTo(this.f48544s * this.f48542q, 0.0f);
                Path path3 = this.f48541p;
                float f18 = this.f48544s;
                float f19 = this.f48542q;
                path3.lineTo((f18 * f19) / 2.0f, this.f48545t * f19);
                this.f48541p.offset(fCos - f17, fSin);
                this.f48541p.close();
                Paint paint2 = this.f48528c;
                paint2.setColor(this.f48535j[this.f48536k]);
                canvas.rotate((f15 + f16) - 5.0f, rect.exactCenterX(), rect.exactCenterY());
                canvas.drawPath(this.f48541p, paint2);
            }
            if (this.f48546u < 255) {
                Paint paint3 = this.f48547v;
                paint3.setColor(this.f48548w);
                paint3.setAlpha(CommonSearchBar.STROKE_ALPHA_OPAQUE - this.f48546u);
                canvas.drawCircle(rect.exactCenterX(), rect.exactCenterY(), rect.width() / 2, paint3);
            }
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-103989660") ? ((Integer) iSurgeon.surgeon$dispatch("-103989660", new Object[]{this})).intValue() : this.f48546u;
        }

        public final double c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-923031966") ? ((Double) iSurgeon.surgeon$dispatch("-923031966", new Object[]{this})).doubleValue() : this.f48543r;
        }

        public final float d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-716183230") ? ((Float) iSurgeon.surgeon$dispatch("-716183230", new Object[]{this})).floatValue() : this.f48531f;
        }

        public final float e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1303332517") ? ((Float) iSurgeon.surgeon$dispatch("-1303332517", new Object[]{this})).floatValue() : this.f48530e;
        }

        public final float f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "711203746") ? ((Float) iSurgeon.surgeon$dispatch("711203746", new Object[]{this})).floatValue() : this.f48538m;
        }

        public final float g() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1698396819") ? ((Float) iSurgeon.surgeon$dispatch("-1698396819", new Object[]{this})).floatValue() : this.f48539n;
        }

        public final float h() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "320983995") ? ((Float) iSurgeon.surgeon$dispatch("320983995", new Object[]{this})).floatValue() : this.f48537l;
        }

        public final float i() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1733029841") ? ((Float) iSurgeon.surgeon$dispatch("1733029841", new Object[]{this})).floatValue() : this.f48533h;
        }

        public final void j() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1586932036")) {
                iSurgeon.surgeon$dispatch("1586932036", new Object[]{this});
            } else {
                this.f48536k = (this.f48536k + 1) % this.f48535j.length;
            }
        }

        public final void k() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "777799570")) {
                iSurgeon.surgeon$dispatch("777799570", new Object[]{this});
            } else {
                this.f48529d.invalidateDrawable(null);
            }
        }

        public final void l() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1468416250")) {
                iSurgeon.surgeon$dispatch("-1468416250", new Object[]{this});
                return;
            }
            this.f48537l = 0.0f;
            this.f48538m = 0.0f;
            this.f48539n = 0.0f;
            y(0.0f);
            u(0.0f);
            w(0.0f);
        }

        public final void m(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1674656986")) {
                iSurgeon.surgeon$dispatch("-1674656986", new Object[]{this, Integer.valueOf(i12)});
            } else {
                this.f48546u = i12;
            }
        }

        public final void n(float f12, float f13) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-199408539")) {
                iSurgeon.surgeon$dispatch("-199408539", new Object[]{this, Float.valueOf(f12), Float.valueOf(f13)});
            } else {
                this.f48544s = (int) f12;
                this.f48545t = (int) f13;
            }
        }

        public final void o(float f12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1151821102")) {
                iSurgeon.surgeon$dispatch("-1151821102", new Object[]{this, Float.valueOf(f12)});
            } else if (f12 != this.f48542q) {
                this.f48542q = f12;
                k();
            }
        }

        public final void p(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1430682781")) {
                iSurgeon.surgeon$dispatch("1430682781", new Object[]{this, Integer.valueOf(i12)});
            } else {
                this.f48548w = i12;
            }
        }

        public final void q(double d12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-92922538")) {
                iSurgeon.surgeon$dispatch("-92922538", new Object[]{this, Double.valueOf(d12)});
            } else {
                this.f48543r = d12;
            }
        }

        public final void r(ColorFilter colorFilter) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "348720344")) {
                iSurgeon.surgeon$dispatch("348720344", new Object[]{this, colorFilter});
            } else {
                this.f48527b.setColorFilter(colorFilter);
                k();
            }
        }

        public final void s() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-4248701")) {
                iSurgeon.surgeon$dispatch("-4248701", new Object[]{this, 0});
            } else {
                this.f48536k = 0;
            }
        }

        public final void t(@NonNull int[] iArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-640567827")) {
                iSurgeon.surgeon$dispatch("-640567827", new Object[]{this, iArr});
            } else {
                this.f48535j = iArr;
                s();
            }
        }

        public final void u(float f12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1796414498")) {
                iSurgeon.surgeon$dispatch("1796414498", new Object[]{this, Float.valueOf(f12)});
            } else {
                this.f48531f = f12;
                k();
            }
        }

        public final void v(int i12, int i13) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-876870279")) {
                iSurgeon.surgeon$dispatch("-876870279", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
                return;
            }
            float fMin = Math.min(i12, i13);
            double d12 = this.f48543r;
            this.f48534i = (float) ((d12 <= 0.0d || fMin < 0.0f) ? Math.ceil(this.f48533h / 2.0f) : ((double) (fMin / 2.0f)) - d12);
        }

        public final void w(float f12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1824230769")) {
                iSurgeon.surgeon$dispatch("-1824230769", new Object[]{this, Float.valueOf(f12)});
            } else {
                this.f48532g = f12;
                k();
            }
        }

        public final void x(boolean z12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1707469989")) {
                iSurgeon.surgeon$dispatch("1707469989", new Object[]{this, Boolean.valueOf(z12)});
            } else if (this.f48540o != z12) {
                this.f48540o = z12;
                k();
            }
        }

        public final void y(float f12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "714949161")) {
                iSurgeon.surgeon$dispatch("714949161", new Object[]{this, Float.valueOf(f12)});
            } else {
                this.f48530e = f12;
                k();
            }
        }

        public final void z(float f12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1190589069")) {
                iSurgeon.surgeon$dispatch("-1190589069", new Object[]{this, Float.valueOf(f12)});
                return;
            }
            this.f48533h = f12;
            this.f48527b.setStrokeWidth(f12);
            k();
        }
    }

    public static class d extends AccelerateDecelerateInterpolator {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.view.animation.AccelerateDecelerateInterpolator, android.animation.TimeInterpolator
        public final float getInterpolation(float f12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1381274679") ? ((Float) iSurgeon.surgeon$dispatch("-1381274679", new Object[]{this, Float.valueOf(f12)})).floatValue() : super.getInterpolation(Math.min(1.0f, f12 * 2.0f));
        }
    }

    public MaterialProgressDrawable(Context context, SwipyRefreshLayout swipyRefreshLayout) {
        a aVar = new a();
        this.f48519f = swipyRefreshLayout;
        this.f48518e = context.getResources();
        c cVar = new c(aVar);
        this.f48516c = cVar;
        cVar.t(new int[]{-16777216});
        e(1);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2109271476")) {
            iSurgeon.surgeon$dispatch("-2109271476", new Object[]{this});
            return;
        }
        com.lazada.msg.ui.view.refresh.a aVar2 = new com.lazada.msg.ui.view.refresh.a(cVar);
        aVar2.setInterpolator(f48513o);
        aVar2.setDuration(666L);
        aVar2.setAnimationListener(new com.lazada.msg.ui.view.refresh.b(this, cVar));
        com.lazada.msg.ui.view.refresh.c cVar2 = new com.lazada.msg.ui.view.refresh.c(this, cVar);
        cVar2.setRepeatCount(-1);
        cVar2.setRepeatMode(1);
        cVar2.setInterpolator(f48510l);
        cVar2.setDuration(1333L);
        cVar2.setAnimationListener(new com.lazada.msg.ui.view.refresh.d(this, cVar));
        this.f48524k = aVar2;
        this.f48520g = cVar2;
    }

    private float getRotation() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1552419317") ? ((Float) iSurgeon.surgeon$dispatch("-1552419317", new Object[]{this})).floatValue() : this.f48517d;
    }

    public final void a(double d12, double d13, double d14, double d15, float f12, float f13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1080843554")) {
            iSurgeon.surgeon$dispatch("1080843554", new Object[]{this, Double.valueOf(d12), Double.valueOf(d13), Double.valueOf(d14), Double.valueOf(d15), Float.valueOf(f12), Float.valueOf(f13)});
            return;
        }
        float f14 = this.f48518e.getDisplayMetrics().density;
        double d16 = f14;
        this.f48522i = d12 * d16;
        this.f48523j = d13 * d16;
        c cVar = this.f48516c;
        cVar.z(((float) d15) * f14);
        cVar.q(d14 * d16);
        cVar.s();
        cVar.n(f12 * f14, f13 * f14);
        cVar.v((int) this.f48522i, (int) this.f48523j);
    }

    public final void c(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "933241490")) {
            iSurgeon.surgeon$dispatch("933241490", new Object[]{this, Float.valueOf(0.0f), Float.valueOf(f12)});
            return;
        }
        c cVar = this.f48516c;
        cVar.y(0.0f);
        cVar.u(f12);
    }

    public final void d(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1623787599")) {
            iSurgeon.surgeon$dispatch("-1623787599", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f48516c.x(z12);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-846986130")) {
            iSurgeon.surgeon$dispatch("-846986130", new Object[]{this, canvas});
            return;
        }
        Rect bounds = getBounds();
        int iSave = canvas.save();
        canvas.rotate(this.f48517d, bounds.exactCenterX(), bounds.exactCenterY());
        this.f48516c.a(canvas, bounds);
        canvas.restoreToCount(iSave);
    }

    public final void e(@ProgressDrawableSize int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1837485597")) {
            iSurgeon.surgeon$dispatch("1837485597", new Object[]{this, Integer.valueOf(i12)});
        } else if (i12 == 0) {
            a(56.0d, 56.0d, 12.5d, 3.0d, 12.0f, 6.0f);
        } else {
            a(40.0d, 40.0d, 8.75d, 2.5d, 10.0f, 5.0f);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1464339686") ? ((Integer) iSurgeon.surgeon$dispatch("1464339686", new Object[]{this})).intValue() : this.f48516c.b();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-701673992") ? ((Integer) iSurgeon.surgeon$dispatch("-701673992", new Object[]{this})).intValue() : (int) this.f48523j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-249354261") ? ((Integer) iSurgeon.surgeon$dispatch("-249354261", new Object[]{this})).intValue() : (int) this.f48522i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1171731481")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1171731481", new Object[]{this})).intValue();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-633163586")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-633163586", new Object[]{this})).booleanValue();
        }
        ArrayList<Animation> arrayList = this.f48515b;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            Animation animation = arrayList.get(i12);
            if (animation.hasStarted() && !animation.hasEnded()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-301087516")) {
            iSurgeon.surgeon$dispatch("-301087516", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f48516c.m(i12);
        }
    }

    public void setArrowScale(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1242890284")) {
            iSurgeon.surgeon$dispatch("-1242890284", new Object[]{this, Float.valueOf(f12)});
        } else {
            this.f48516c.o(f12);
        }
    }

    public void setBackgroundColor(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2099975973")) {
            iSurgeon.surgeon$dispatch("-2099975973", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f48516c.p(i12);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-995212710")) {
            iSurgeon.surgeon$dispatch("-995212710", new Object[]{this, colorFilter});
        } else {
            this.f48516c.r(colorFilter);
        }
    }

    public void setColorSchemeColors(int... iArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2116860019")) {
            iSurgeon.surgeon$dispatch("2116860019", new Object[]{this, iArr});
            return;
        }
        c cVar = this.f48516c;
        cVar.t(iArr);
        cVar.s();
    }

    public void setProgressRotation(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "532300510")) {
            iSurgeon.surgeon$dispatch("532300510", new Object[]{this, Float.valueOf(f12)});
        } else {
            this.f48516c.w(f12);
        }
    }

    public void setRotation(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "30421009")) {
            iSurgeon.surgeon$dispatch("30421009", new Object[]{this, Float.valueOf(f12)});
        } else {
            this.f48517d = f12;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        com.lazada.msg.ui.view.refresh.c cVar = this.f48520g;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-871842963")) {
            iSurgeon.surgeon$dispatch("-871842963", new Object[]{this});
            return;
        }
        this.f48514a = false;
        cVar.reset();
        c cVar2 = this.f48516c;
        cVar2.A();
        float fD = cVar2.d();
        float fE = cVar2.e();
        SwipyRefreshLayout swipyRefreshLayout = this.f48519f;
        if (fD != fE) {
            swipyRefreshLayout.startAnimation(this.f48524k);
            return;
        }
        cVar2.s();
        cVar2.l();
        swipyRefreshLayout.startAnimation(cVar);
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1816442535")) {
            iSurgeon.surgeon$dispatch("-1816442535", new Object[]{this});
            return;
        }
        this.f48514a = true;
        this.f48519f.clearAnimation();
        setRotation(0.0f);
        c cVar = this.f48516c;
        cVar.x(false);
        cVar.s();
        cVar.l();
    }
}
