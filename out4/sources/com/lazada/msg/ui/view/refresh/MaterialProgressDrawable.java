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
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class MaterialProgressDrawable extends Drawable implements Animatable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final LinearInterpolator l = new LinearInterpolator();
    public static final b m = new b();
    public static final d n = new d();
    public static final AccelerateDecelerateInterpolator o = new AccelerateDecelerateInterpolator();
    public boolean a;
    public final ArrayList<Animation> b = new ArrayList<>();
    public final c c;
    public float d;
    public final Resources e;
    public final SwipyRefreshLayout f;
    public final com.lazada.msg.ui.view.refresh.c g;
    public float h;
    public double i;
    public double j;
    public final com.lazada.msg.ui.view.refresh.a k;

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
        public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1424144499")) {
                iSurgeon.surgeon$dispatch("-1424144499", new Object[]{this, drawable, runnable, Long.valueOf(j)});
            } else {
                MaterialProgressDrawable.this.scheduleSelf(runnable, j);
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
        public final float getInterpolation(float f) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1971817488") ? ((Float) iSurgeon.surgeon$dispatch("-1971817488", new Object[]{this, Float.valueOf(f)})).floatValue() : super.getInterpolation(Math.max(BitmapDescriptorFactory.HUE_RED, (f - 0.5f) * 2.0f));
        }
    }

    public static class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final RectF a = new RectF();
        public final Paint b;
        public final Paint c;
        public final a d;
        public float e;
        public float f;
        public float g;
        public float h;
        public float i;
        public int[] j;
        public int k;
        public float l;
        public float m;
        public float n;
        public boolean o;
        public Path p;
        public float q;
        public double r;
        public int s;
        public int t;
        public int u;
        public final Paint v;
        public int w;

        public c(a aVar) {
            Paint paint = new Paint();
            this.b = paint;
            Paint paint2 = new Paint();
            this.c = paint2;
            this.e = BitmapDescriptorFactory.HUE_RED;
            this.f = BitmapDescriptorFactory.HUE_RED;
            this.g = BitmapDescriptorFactory.HUE_RED;
            this.h = 5.0f;
            this.i = 2.5f;
            this.v = new Paint();
            this.d = aVar;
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
            this.l = this.e;
            this.m = this.f;
            this.n = this.g;
        }

        public final void a(Canvas canvas, Rect rect) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "499744489")) {
                iSurgeon.surgeon$dispatch("499744489", new Object[]{this, canvas, rect});
                return;
            }
            RectF rectF = this.a;
            rectF.set(rect);
            float f = this.i;
            rectF.inset(f, f);
            float f2 = this.e;
            float f3 = this.g;
            float f4 = (f2 + f3) * 360.0f;
            float f5 = ((this.f + f3) * 360.0f) - f4;
            Paint paint = this.b;
            paint.setColor(this.j[this.k]);
            canvas.drawArc(rectF, f4, f5, false, paint);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "626519489")) {
                iSurgeon2.surgeon$dispatch("626519489", new Object[]{this, canvas, Float.valueOf(f4), Float.valueOf(f5), rect});
            } else if (this.o) {
                Path path = this.p;
                if (path == null) {
                    Path path2 = new Path();
                    this.p = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float f6 = (((int) this.i) / 2) * this.q;
                float fCos = (float) ((Math.cos(0.0d) * this.r) + ((double) rect.exactCenterX()));
                float fSin = (float) ((Math.sin(0.0d) * this.r) + ((double) rect.exactCenterY()));
                this.p.moveTo(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
                this.p.lineTo(this.s * this.q, BitmapDescriptorFactory.HUE_RED);
                Path path3 = this.p;
                float f7 = this.s;
                float f8 = this.q;
                path3.lineTo((f7 * f8) / 2.0f, this.t * f8);
                this.p.offset(fCos - f6, fSin);
                this.p.close();
                Paint paint2 = this.c;
                paint2.setColor(this.j[this.k]);
                canvas.rotate((f4 + f5) - 5.0f, rect.exactCenterX(), rect.exactCenterY());
                canvas.drawPath(this.p, paint2);
            }
            if (this.u < 255) {
                Paint paint3 = this.v;
                paint3.setColor(this.w);
                paint3.setAlpha(255 - this.u);
                canvas.drawCircle(rect.exactCenterX(), rect.exactCenterY(), rect.width() / 2, paint3);
            }
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-103989660") ? ((Integer) iSurgeon.surgeon$dispatch("-103989660", new Object[]{this})).intValue() : this.u;
        }

        public final double c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-923031966") ? ((Double) iSurgeon.surgeon$dispatch("-923031966", new Object[]{this})).doubleValue() : this.r;
        }

        public final float d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-716183230") ? ((Float) iSurgeon.surgeon$dispatch("-716183230", new Object[]{this})).floatValue() : this.f;
        }

        public final float e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1303332517") ? ((Float) iSurgeon.surgeon$dispatch("-1303332517", new Object[]{this})).floatValue() : this.e;
        }

        public final float f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "711203746") ? ((Float) iSurgeon.surgeon$dispatch("711203746", new Object[]{this})).floatValue() : this.m;
        }

        public final float g() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1698396819") ? ((Float) iSurgeon.surgeon$dispatch("-1698396819", new Object[]{this})).floatValue() : this.n;
        }

        public final float h() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "320983995") ? ((Float) iSurgeon.surgeon$dispatch("320983995", new Object[]{this})).floatValue() : this.l;
        }

        public final float i() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1733029841") ? ((Float) iSurgeon.surgeon$dispatch("1733029841", new Object[]{this})).floatValue() : this.h;
        }

        public final void j() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1586932036")) {
                iSurgeon.surgeon$dispatch("1586932036", new Object[]{this});
            } else {
                this.k = (this.k + 1) % this.j.length;
            }
        }

        public final void k() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "777799570")) {
                iSurgeon.surgeon$dispatch("777799570", new Object[]{this});
            } else {
                this.d.invalidateDrawable(null);
            }
        }

        public final void l() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1468416250")) {
                iSurgeon.surgeon$dispatch("-1468416250", new Object[]{this});
                return;
            }
            this.l = BitmapDescriptorFactory.HUE_RED;
            this.m = BitmapDescriptorFactory.HUE_RED;
            this.n = BitmapDescriptorFactory.HUE_RED;
            y(BitmapDescriptorFactory.HUE_RED);
            u(BitmapDescriptorFactory.HUE_RED);
            w(BitmapDescriptorFactory.HUE_RED);
        }

        public final void m(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1674656986")) {
                iSurgeon.surgeon$dispatch("-1674656986", new Object[]{this, Integer.valueOf(i)});
            } else {
                this.u = i;
            }
        }

        public final void n(float f, float f2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-199408539")) {
                iSurgeon.surgeon$dispatch("-199408539", new Object[]{this, Float.valueOf(f), Float.valueOf(f2)});
            } else {
                this.s = (int) f;
                this.t = (int) f2;
            }
        }

        public final void o(float f) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1151821102")) {
                iSurgeon.surgeon$dispatch("-1151821102", new Object[]{this, Float.valueOf(f)});
            } else if (f != this.q) {
                this.q = f;
                k();
            }
        }

        public final void p(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1430682781")) {
                iSurgeon.surgeon$dispatch("1430682781", new Object[]{this, Integer.valueOf(i)});
            } else {
                this.w = i;
            }
        }

        public final void q(double d) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-92922538")) {
                iSurgeon.surgeon$dispatch("-92922538", new Object[]{this, Double.valueOf(d)});
            } else {
                this.r = d;
            }
        }

        public final void r(ColorFilter colorFilter) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "348720344")) {
                iSurgeon.surgeon$dispatch("348720344", new Object[]{this, colorFilter});
            } else {
                this.b.setColorFilter(colorFilter);
                k();
            }
        }

        public final void s() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-4248701")) {
                iSurgeon.surgeon$dispatch("-4248701", new Object[]{this, 0});
            } else {
                this.k = 0;
            }
        }

        public final void t(@NonNull int[] iArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-640567827")) {
                iSurgeon.surgeon$dispatch("-640567827", new Object[]{this, iArr});
            } else {
                this.j = iArr;
                s();
            }
        }

        public final void u(float f) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1796414498")) {
                iSurgeon.surgeon$dispatch("1796414498", new Object[]{this, Float.valueOf(f)});
            } else {
                this.f = f;
                k();
            }
        }

        public final void v(int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-876870279")) {
                iSurgeon.surgeon$dispatch("-876870279", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
                return;
            }
            float fMin = Math.min(i, i2);
            double d = this.r;
            this.i = (float) ((d <= 0.0d || fMin < BitmapDescriptorFactory.HUE_RED) ? Math.ceil(this.h / 2.0f) : ((double) (fMin / 2.0f)) - d);
        }

        public final void w(float f) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1824230769")) {
                iSurgeon.surgeon$dispatch("-1824230769", new Object[]{this, Float.valueOf(f)});
            } else {
                this.g = f;
                k();
            }
        }

        public final void x(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1707469989")) {
                iSurgeon.surgeon$dispatch("1707469989", new Object[]{this, Boolean.valueOf(z)});
            } else if (this.o != z) {
                this.o = z;
                k();
            }
        }

        public final void y(float f) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "714949161")) {
                iSurgeon.surgeon$dispatch("714949161", new Object[]{this, Float.valueOf(f)});
            } else {
                this.e = f;
                k();
            }
        }

        public final void z(float f) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1190589069")) {
                iSurgeon.surgeon$dispatch("-1190589069", new Object[]{this, Float.valueOf(f)});
                return;
            }
            this.h = f;
            this.b.setStrokeWidth(f);
            k();
        }
    }

    public static class d extends AccelerateDecelerateInterpolator {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.view.animation.AccelerateDecelerateInterpolator, android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1381274679") ? ((Float) iSurgeon.surgeon$dispatch("-1381274679", new Object[]{this, Float.valueOf(f)})).floatValue() : super.getInterpolation(Math.min(1.0f, f * 2.0f));
        }
    }

    public MaterialProgressDrawable(Context context, SwipyRefreshLayout swipyRefreshLayout) {
        a aVar = new a();
        this.f = swipyRefreshLayout;
        this.e = context.getResources();
        c cVar = new c(aVar);
        this.c = cVar;
        cVar.t(new int[]{-16777216});
        e(1);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2109271476")) {
            iSurgeon.surgeon$dispatch("-2109271476", new Object[]{this});
            return;
        }
        com.lazada.msg.ui.view.refresh.a aVar2 = new com.lazada.msg.ui.view.refresh.a(cVar);
        aVar2.setInterpolator(o);
        aVar2.setDuration(666L);
        aVar2.setAnimationListener(new com.lazada.msg.ui.view.refresh.b(this, cVar));
        com.lazada.msg.ui.view.refresh.c cVar2 = new com.lazada.msg.ui.view.refresh.c(this, cVar);
        cVar2.setRepeatCount(-1);
        cVar2.setRepeatMode(1);
        cVar2.setInterpolator(l);
        cVar2.setDuration(1333L);
        cVar2.setAnimationListener(new com.lazada.msg.ui.view.refresh.d(this, cVar));
        this.k = aVar2;
        this.g = cVar2;
    }

    private float getRotation() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1552419317") ? ((Float) iSurgeon.surgeon$dispatch("-1552419317", new Object[]{this})).floatValue() : this.d;
    }

    public final void a(double d2, double d3, double d4, double d5, float f, float f2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1080843554")) {
            iSurgeon.surgeon$dispatch("1080843554", new Object[]{this, Double.valueOf(d2), Double.valueOf(d3), Double.valueOf(d4), Double.valueOf(d5), Float.valueOf(f), Float.valueOf(f2)});
            return;
        }
        float f3 = this.e.getDisplayMetrics().density;
        double d6 = f3;
        this.i = d2 * d6;
        this.j = d3 * d6;
        c cVar = this.c;
        cVar.z(((float) d5) * f3);
        cVar.q(d4 * d6);
        cVar.s();
        cVar.n(f * f3, f2 * f3);
        cVar.v((int) this.i, (int) this.j);
    }

    public final void c(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "933241490")) {
            iSurgeon.surgeon$dispatch("933241490", new Object[]{this, Float.valueOf(BitmapDescriptorFactory.HUE_RED), Float.valueOf(f)});
            return;
        }
        c cVar = this.c;
        cVar.y(BitmapDescriptorFactory.HUE_RED);
        cVar.u(f);
    }

    public final void d(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1623787599")) {
            iSurgeon.surgeon$dispatch("-1623787599", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.c.x(z);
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
        canvas.rotate(this.d, bounds.exactCenterX(), bounds.exactCenterY());
        this.c.a(canvas, bounds);
        canvas.restoreToCount(iSave);
    }

    public final void e(@ProgressDrawableSize int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1837485597")) {
            iSurgeon.surgeon$dispatch("1837485597", new Object[]{this, Integer.valueOf(i)});
        } else if (i == 0) {
            a(56.0d, 56.0d, 12.5d, 3.0d, 12.0f, 6.0f);
        } else {
            a(40.0d, 40.0d, 8.75d, 2.5d, 10.0f, 5.0f);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1464339686") ? ((Integer) iSurgeon.surgeon$dispatch("1464339686", new Object[]{this})).intValue() : this.c.b();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-701673992") ? ((Integer) iSurgeon.surgeon$dispatch("-701673992", new Object[]{this})).intValue() : (int) this.j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-249354261") ? ((Integer) iSurgeon.surgeon$dispatch("-249354261", new Object[]{this})).intValue() : (int) this.i;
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
        ArrayList<Animation> arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Animation animation = arrayList.get(i);
            if (animation.hasStarted() && !animation.hasEnded()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-301087516")) {
            iSurgeon.surgeon$dispatch("-301087516", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.c.m(i);
        }
    }

    public void setArrowScale(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1242890284")) {
            iSurgeon.surgeon$dispatch("-1242890284", new Object[]{this, Float.valueOf(f)});
        } else {
            this.c.o(f);
        }
    }

    public void setBackgroundColor(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2099975973")) {
            iSurgeon.surgeon$dispatch("-2099975973", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.c.p(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-995212710")) {
            iSurgeon.surgeon$dispatch("-995212710", new Object[]{this, colorFilter});
        } else {
            this.c.r(colorFilter);
        }
    }

    public void setColorSchemeColors(int... iArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2116860019")) {
            iSurgeon.surgeon$dispatch("2116860019", new Object[]{this, iArr});
            return;
        }
        c cVar = this.c;
        cVar.t(iArr);
        cVar.s();
    }

    public void setProgressRotation(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "532300510")) {
            iSurgeon.surgeon$dispatch("532300510", new Object[]{this, Float.valueOf(f)});
        } else {
            this.c.w(f);
        }
    }

    public void setRotation(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "30421009")) {
            iSurgeon.surgeon$dispatch("30421009", new Object[]{this, Float.valueOf(f)});
        } else {
            this.d = f;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        com.lazada.msg.ui.view.refresh.c cVar = this.g;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-871842963")) {
            iSurgeon.surgeon$dispatch("-871842963", new Object[]{this});
            return;
        }
        this.a = false;
        cVar.reset();
        c cVar2 = this.c;
        cVar2.A();
        float fD = cVar2.d();
        float fE = cVar2.e();
        SwipyRefreshLayout swipyRefreshLayout = this.f;
        if (fD != fE) {
            swipyRefreshLayout.startAnimation(this.k);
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
        this.a = true;
        this.f.clearAnimation();
        setRotation(BitmapDescriptorFactory.HUE_RED);
        c cVar = this.c;
        cVar.x(false);
        cVar.s();
        cVar.l();
    }
}
