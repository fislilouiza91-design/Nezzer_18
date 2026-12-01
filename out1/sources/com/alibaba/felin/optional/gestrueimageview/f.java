package com.alibaba.felin.optional.gestrueimageview;

import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements View.OnTouchListener {
    public final float A;
    public boolean B;
    public boolean C;
    public boolean D;
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public final d I;
    public final com.alibaba.felin.optional.gestrueimageview.c J;
    public final h K;
    public final GestureDetector L;
    public final GestureDetector M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GestureImageView f10705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View.OnClickListener f10706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PointF f10707c = new PointF();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PointF f10708d = new PointF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PointF f10709e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final PointF f10710f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g f10711g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final g f10712h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f10713i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f10714j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f10715k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f10716l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f10717m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f10718n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f10719o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f10720p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f10721q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f10722r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f10723s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f10724t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f10725u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f10726v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f10727w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f10728x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final float f10729y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final float f10730z;

    public class a {
        public a() {
        }
    }

    public class b {
        public b() {
        }
    }

    public class c extends GestureDetector.SimpleOnGestureListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ GestureImageView f10733a;

        public c(GestureImageView gestureImageView) {
            this.f10733a = gestureImageView;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTap(MotionEvent motionEvent) {
            float f10;
            float fMin;
            float f11;
            f fVar = f.this;
            fVar.f10714j = true;
            h hVar = fVar.K;
            hVar.f10739a = true;
            hVar.f10749k = 0L;
            GestureImageView gestureImageView = fVar.f10705a;
            if (gestureImageView.isLandscape()) {
                if (gestureImageView.getDeviceOrientation() != 1) {
                    int scaledWidth = gestureImageView.getScaledWidth();
                    int i10 = fVar.f10727w;
                    if (scaledWidth == i10) {
                        f11 = fVar.f10718n * 2.0f;
                        hVar.f10740b = motionEvent.getX();
                        hVar.f10741c = motionEvent.getY();
                        f10 = f11;
                    } else if (scaledWidth < i10) {
                        f10 = fVar.f10725u / fVar.f10718n;
                        hVar.f10740b = gestureImageView.getCenterX();
                        hVar.f10741c = motionEvent.getY();
                    } else {
                        fMin = fVar.f10725u / fVar.f10718n;
                        hVar.f10740b = gestureImageView.getCenterX();
                        hVar.f10741c = gestureImageView.getCenterY();
                        f10 = fMin;
                    }
                } else if (gestureImageView.getScaledHeight() < fVar.f10728x) {
                    f10 = fVar.f10726v / fVar.f10718n;
                    hVar.f10740b = motionEvent.getX();
                    hVar.f10741c = gestureImageView.getCenterY();
                } else {
                    f10 = fVar.f10725u / fVar.f10718n;
                    hVar.f10740b = gestureImageView.getCenterX();
                    hVar.f10741c = gestureImageView.getCenterY();
                }
            } else if (gestureImageView.getDeviceOrientation() == 1) {
                if (gestureImageView.getScaledHeight() <= fVar.f10728x) {
                    f11 = fVar.f10718n * 2.0f;
                    hVar.f10740b = motionEvent.getX();
                    hVar.f10741c = motionEvent.getY();
                    f10 = f11;
                } else {
                    fMin = Math.min(fVar.f10726v, fVar.f10725u) / fVar.f10718n;
                    hVar.f10740b = gestureImageView.getCenterX();
                    hVar.f10741c = gestureImageView.getCenterY();
                    f10 = fMin;
                }
            } else if (gestureImageView.getScaledWidth() < fVar.f10727w) {
                f10 = fVar.f10725u / fVar.f10718n;
                hVar.f10740b = gestureImageView.getCenterX();
                hVar.f10741c = motionEvent.getY();
            } else {
                f10 = fVar.f10726v / fVar.f10718n;
                hVar.f10740b = gestureImageView.getCenterX();
                hVar.f10741c = gestureImageView.getCenterY();
            }
            hVar.f10742d = f10;
            gestureImageView.animationStart(hVar);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            View.OnClickListener onClickListener;
            f fVar = f.this;
            if (fVar.f10714j || (onClickListener = fVar.f10706b) == null) {
                return false;
            }
            onClickListener.onClick(this.f10733a);
            return true;
        }
    }

    public f(GestureImageView gestureImageView, int i10, int i11) {
        PointF pointF = new PointF();
        this.f10709e = pointF;
        this.f10710f = new PointF();
        this.f10711g = new g();
        this.f10712h = new g();
        this.f10713i = false;
        this.f10714j = false;
        this.f10715k = false;
        this.f10717m = 1.0f;
        this.f10718n = 1.0f;
        this.f10719o = 0.0f;
        this.f10720p = 0.0f;
        this.f10721q = 0.0f;
        this.f10722r = 0.0f;
        this.f10723s = 5.0f;
        this.f10724t = 0.25f;
        this.f10725u = 1.0f;
        this.f10726v = 1.0f;
        this.f10727w = 0;
        this.f10728x = 0;
        this.A = 0.0f;
        this.B = false;
        this.C = false;
        this.D = false;
        this.f10705a = gestureImageView;
        this.E = i10;
        this.F = i11;
        float f10 = i10;
        this.f10729y = f10 / 2.0f;
        float f11 = i11;
        this.f10730z = f11 / 2.0f;
        this.G = gestureImageView.getImageWidth();
        this.H = gestureImageView.getImageHeight();
        float scale = gestureImageView.getScale();
        this.A = scale;
        this.f10718n = scale;
        this.f10717m = scale;
        this.f10721q = f10;
        this.f10722r = f11;
        this.f10719o = 0.0f;
        this.f10720p = 0.0f;
        pointF.x = gestureImageView.getImageX();
        pointF.y = gestureImageView.getImageY();
        d dVar = new d();
        this.I = dVar;
        com.alibaba.felin.optional.gestrueimageview.c cVar = new com.alibaba.felin.optional.gestrueimageview.c();
        this.J = cVar;
        h hVar = new h();
        hVar.f10739a = true;
        hVar.f10749k = 0L;
        this.K = hVar;
        cVar.f10702c = new a();
        hVar.f10742d = 2.0f;
        hVar.f10750l = new b();
        this.L = new GestureDetector(gestureImageView.getContext(), new c(gestureImageView));
        this.M = new GestureDetector(gestureImageView.getContext(), dVar);
        b();
    }

    public final void a() {
        PointF pointF = this.f10709e;
        float f10 = pointF.x;
        float f11 = this.f10719o;
        if (f10 < f11) {
            pointF.x = f11;
        } else {
            float f12 = this.f10721q;
            if (f10 > f12) {
                pointF.x = f12;
            }
        }
        float f13 = pointF.y;
        float f14 = this.f10720p;
        if (f13 < f14) {
            pointF.y = f14;
            return;
        }
        float f15 = this.f10722r;
        if (f13 > f15) {
            pointF.y = f15;
        }
    }

    public final void b() {
        int iRound = Math.round(this.G * this.f10718n);
        int iRound2 = Math.round(this.H * this.f10718n);
        int i10 = this.E;
        boolean z10 = iRound > i10;
        this.B = z10;
        int i11 = this.F;
        boolean z11 = iRound2 > i11;
        this.C = z11;
        if (z10) {
            float f10 = (iRound - i10) / 2.0f;
            float f11 = this.f10729y;
            this.f10719o = f11 - f10;
            this.f10721q = f11 + f10;
        }
        if (z11) {
            float f12 = (iRound2 - i11) / 2.0f;
            float f13 = this.f10730z;
            this.f10720p = f13 - f12;
            this.f10722r = f13 + f12;
        }
    }

    public final void c() {
        this.f10705a.getGestureImageViewListener();
    }

    public final boolean d(float f10, float f11) {
        PointF pointF = this.f10707c;
        pointF.x = f10;
        pointF.y = f11;
        PointF pointF2 = this.f10708d;
        float f12 = f10 - pointF2.x;
        float f13 = f11 - pointF2.y;
        if (f12 == 0.0f && f13 == 0.0f) {
            return false;
        }
        boolean z10 = this.B;
        PointF pointF3 = this.f10709e;
        if (z10) {
            pointF3.x += f12;
        }
        if (this.C) {
            pointF3.y += f13;
        }
        a();
        pointF2.x = pointF.x;
        pointF2.y = pointF.y;
        if (!this.B && !this.C) {
            return false;
        }
        this.f10705a.setPosition(pointF3.x, pointF3.y);
        c();
        return true;
    }

    public final void e(float f10, float f11, float f12) {
        this.f10718n = f10;
        float f13 = this.f10723s;
        PointF pointF = this.f10709e;
        if (f10 > f13) {
            this.f10718n = f13;
        } else {
            float f14 = this.f10724t;
            if (f10 < f14) {
                this.f10718n = f14;
            } else {
                pointF.x = f11;
                pointF.y = f12;
            }
        }
        b();
        float f15 = this.f10718n;
        GestureImageView gestureImageView = this.f10705a;
        gestureImageView.setScale(f15);
        gestureImageView.setPosition(pointF.x, pointF.y);
        c();
        gestureImageView.redraw();
    }

    public final void f() {
        this.D = false;
        this.f10716l = 0.0f;
        this.f10717m = this.f10718n;
        boolean z10 = this.B;
        PointF pointF = this.f10709e;
        if (!z10) {
            pointF.x = this.f10729y;
        }
        if (!this.C) {
            pointF.y = this.f10730z;
        }
        a();
        if (!this.B && !this.C) {
            this.f10718n = Math.min(this.f10725u, this.f10726v);
            this.f10717m = Math.min(this.f10725u, this.f10726v);
        }
        float f10 = this.f10718n;
        GestureImageView gestureImageView = this.f10705a;
        gestureImageView.setScale(f10);
        gestureImageView.setPosition(pointF.x, pointF.y);
        c();
        gestureImageView.redraw();
    }

    public final void g(float f10) {
        this.f10714j = true;
        h hVar = this.K;
        hVar.f10739a = true;
        hVar.f10749k = 0L;
        float f11 = f10 / this.f10718n;
        GestureImageView gestureImageView = this.f10705a;
        hVar.f10740b = gestureImageView.getCenterX();
        hVar.f10741c = gestureImageView.getCenterY();
        hVar.f10742d = f11;
        gestureImageView.animationStart(hVar);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f10714j && !this.L.onTouchEvent(motionEvent)) {
            int pointerCount = motionEvent.getPointerCount();
            GestureImageView gestureImageView = this.f10705a;
            if (pointerCount == 1 && this.M.onTouchEvent(motionEvent)) {
                d dVar = this.I;
                float f10 = dVar.f10703a;
                com.alibaba.felin.optional.gestrueimageview.c cVar = this.J;
                cVar.f10700a = f10;
                cVar.f10701b = dVar.f10704b;
                gestureImageView.animationStart(cVar);
            }
            if (motionEvent.getAction() == 1) {
                f();
                this.f10715k = this.f10717m != this.A;
                return true;
            }
            int action = motionEvent.getAction();
            PointF pointF = this.f10708d;
            if (action == 0) {
                gestureImageView.animationStop();
                pointF.x = motionEvent.getX();
                pointF.y = motionEvent.getY();
                c();
                this.f10713i = true;
                return true;
            }
            if (motionEvent.getAction() == 2) {
                int pointerCount2 = motionEvent.getPointerCount();
                PointF pointF2 = this.f10709e;
                if (pointerCount2 > 1) {
                    this.D = true;
                    float f11 = this.f10716l;
                    g gVar = this.f10711g;
                    if (f11 <= 0.0f) {
                        float x10 = motionEvent.getX(0) - motionEvent.getX(1);
                        float y10 = motionEvent.getY(0) - motionEvent.getY(1);
                        this.f10716l = (float) Math.sqrt((y10 * y10) + (x10 * x10));
                        PointF pointF3 = this.f10710f;
                        float x11 = motionEvent.getX(0);
                        float y11 = motionEvent.getY(0);
                        float x12 = motionEvent.getX(1);
                        float y12 = motionEvent.getY(1);
                        float f12 = (x11 + x12) / 2.0f;
                        pointF3.x = f12;
                        float f13 = (y11 + y12) / 2.0f;
                        pointF3.y = f13;
                        PointF pointF4 = gVar.f10737c;
                        pointF4.x = f12;
                        pointF4.y = f13;
                        PointF pointF5 = gVar.f10738d;
                        pointF5.x = pointF2.x;
                        pointF5.y = pointF2.y;
                        gVar.a();
                        PointF pointF6 = gVar.f10737c;
                        gVar.f10735a = (float) Math.atan2(pointF5.y - pointF6.y, pointF5.x - pointF6.x);
                        gVar.f10736b /= this.f10717m;
                        return true;
                    }
                    g gVar2 = this.f10712h;
                    PointF pointF7 = gVar2.f10737c;
                    pointF7.x = motionEvent.getX(0);
                    pointF7.y = motionEvent.getY(0);
                    PointF pointF8 = gVar2.f10738d;
                    pointF8.x = motionEvent.getX(1);
                    pointF8.y = motionEvent.getY(1);
                    gVar2.a();
                    float f14 = gVar2.f10736b;
                    float f15 = this.f10716l;
                    if (f15 != f14) {
                        float f16 = (f14 / f15) * this.f10717m;
                        if (f16 <= this.f10723s) {
                            gVar.f10736b *= f16;
                            PointF pointF9 = gVar.f10738d;
                            double dCos = Math.cos(gVar.f10735a) * ((double) gVar.f10736b);
                            PointF pointF10 = gVar.f10737c;
                            pointF9.x = (float) (dCos + ((double) pointF10.x));
                            pointF9.y = (float) ((Math.sin(gVar.f10735a) * ((double) gVar.f10736b)) + ((double) pointF10.y));
                            gVar.f10736b /= f16;
                            PointF pointF11 = gVar.f10738d;
                            e(f16, pointF11.x, pointF11.y);
                            return true;
                        }
                    }
                } else {
                    if (!this.f10713i) {
                        this.f10713i = true;
                        pointF.x = motionEvent.getX();
                        pointF.y = motionEvent.getY();
                        pointF2.x = gestureImageView.getImageX();
                        pointF2.y = gestureImageView.getImageY();
                        return true;
                    }
                    if (!this.D && d(motionEvent.getX(), motionEvent.getY())) {
                        gestureImageView.redraw();
                    }
                }
            }
        }
        return true;
    }
}
