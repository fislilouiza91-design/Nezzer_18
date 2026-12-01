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
    public final GestureImageView f12814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View.OnClickListener f12815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PointF f12816c = new PointF();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PointF f12817d = new PointF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PointF f12818e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final PointF f12819f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g f12820g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final g f12821h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f12822i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f12823j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f12824k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f12825l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f12826m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f12827n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f12828o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f12829p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f12830q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f12831r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f12832s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f12833t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f12834u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f12835v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f12836w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f12837x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final float f12838y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final float f12839z;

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
        public final /* synthetic */ GestureImageView f12842a;

        public c(GestureImageView gestureImageView) {
            this.f12842a = gestureImageView;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTap(MotionEvent motionEvent) {
            float f12;
            float fMin;
            float f13;
            f fVar = f.this;
            fVar.f12823j = true;
            h hVar = fVar.K;
            hVar.f12848a = true;
            hVar.f12858k = 0L;
            GestureImageView gestureImageView = fVar.f12814a;
            if (gestureImageView.isLandscape()) {
                if (gestureImageView.getDeviceOrientation() != 1) {
                    int scaledWidth = gestureImageView.getScaledWidth();
                    int i12 = fVar.f12836w;
                    if (scaledWidth == i12) {
                        f13 = fVar.f12827n * 2.0f;
                        hVar.f12849b = motionEvent.getX();
                        hVar.f12850c = motionEvent.getY();
                        f12 = f13;
                    } else if (scaledWidth < i12) {
                        f12 = fVar.f12834u / fVar.f12827n;
                        hVar.f12849b = gestureImageView.getCenterX();
                        hVar.f12850c = motionEvent.getY();
                    } else {
                        fMin = fVar.f12834u / fVar.f12827n;
                        hVar.f12849b = gestureImageView.getCenterX();
                        hVar.f12850c = gestureImageView.getCenterY();
                        f12 = fMin;
                    }
                } else if (gestureImageView.getScaledHeight() < fVar.f12837x) {
                    f12 = fVar.f12835v / fVar.f12827n;
                    hVar.f12849b = motionEvent.getX();
                    hVar.f12850c = gestureImageView.getCenterY();
                } else {
                    f12 = fVar.f12834u / fVar.f12827n;
                    hVar.f12849b = gestureImageView.getCenterX();
                    hVar.f12850c = gestureImageView.getCenterY();
                }
            } else if (gestureImageView.getDeviceOrientation() == 1) {
                if (gestureImageView.getScaledHeight() <= fVar.f12837x) {
                    f13 = fVar.f12827n * 2.0f;
                    hVar.f12849b = motionEvent.getX();
                    hVar.f12850c = motionEvent.getY();
                    f12 = f13;
                } else {
                    fMin = Math.min(fVar.f12835v, fVar.f12834u) / fVar.f12827n;
                    hVar.f12849b = gestureImageView.getCenterX();
                    hVar.f12850c = gestureImageView.getCenterY();
                    f12 = fMin;
                }
            } else if (gestureImageView.getScaledWidth() < fVar.f12836w) {
                f12 = fVar.f12834u / fVar.f12827n;
                hVar.f12849b = gestureImageView.getCenterX();
                hVar.f12850c = motionEvent.getY();
            } else {
                f12 = fVar.f12835v / fVar.f12827n;
                hVar.f12849b = gestureImageView.getCenterX();
                hVar.f12850c = gestureImageView.getCenterY();
            }
            hVar.f12851d = f12;
            gestureImageView.animationStart(hVar);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            View.OnClickListener onClickListener;
            f fVar = f.this;
            if (fVar.f12823j || (onClickListener = fVar.f12815b) == null) {
                return false;
            }
            onClickListener.onClick(this.f12842a);
            return true;
        }
    }

    public f(GestureImageView gestureImageView, int i12, int i13) {
        PointF pointF = new PointF();
        this.f12818e = pointF;
        this.f12819f = new PointF();
        this.f12820g = new g();
        this.f12821h = new g();
        this.f12822i = false;
        this.f12823j = false;
        this.f12824k = false;
        this.f12826m = 1.0f;
        this.f12827n = 1.0f;
        this.f12828o = 0.0f;
        this.f12829p = 0.0f;
        this.f12830q = 0.0f;
        this.f12831r = 0.0f;
        this.f12832s = 5.0f;
        this.f12833t = 0.25f;
        this.f12834u = 1.0f;
        this.f12835v = 1.0f;
        this.f12836w = 0;
        this.f12837x = 0;
        this.A = 0.0f;
        this.B = false;
        this.C = false;
        this.D = false;
        this.f12814a = gestureImageView;
        this.E = i12;
        this.F = i13;
        float f12 = i12;
        this.f12838y = f12 / 2.0f;
        float f13 = i13;
        this.f12839z = f13 / 2.0f;
        this.G = gestureImageView.getImageWidth();
        this.H = gestureImageView.getImageHeight();
        float scale = gestureImageView.getScale();
        this.A = scale;
        this.f12827n = scale;
        this.f12826m = scale;
        this.f12830q = f12;
        this.f12831r = f13;
        this.f12828o = 0.0f;
        this.f12829p = 0.0f;
        pointF.x = gestureImageView.getImageX();
        pointF.y = gestureImageView.getImageY();
        d dVar = new d();
        this.I = dVar;
        com.alibaba.felin.optional.gestrueimageview.c cVar = new com.alibaba.felin.optional.gestrueimageview.c();
        this.J = cVar;
        h hVar = new h();
        hVar.f12848a = true;
        hVar.f12858k = 0L;
        this.K = hVar;
        cVar.f12811c = new a();
        hVar.f12851d = 2.0f;
        hVar.f12859l = new b();
        this.L = new GestureDetector(gestureImageView.getContext(), new c(gestureImageView));
        this.M = new GestureDetector(gestureImageView.getContext(), dVar);
        b();
    }

    public final void a() {
        PointF pointF = this.f12818e;
        float f12 = pointF.x;
        float f13 = this.f12828o;
        if (f12 < f13) {
            pointF.x = f13;
        } else {
            float f14 = this.f12830q;
            if (f12 > f14) {
                pointF.x = f14;
            }
        }
        float f15 = pointF.y;
        float f16 = this.f12829p;
        if (f15 < f16) {
            pointF.y = f16;
            return;
        }
        float f17 = this.f12831r;
        if (f15 > f17) {
            pointF.y = f17;
        }
    }

    public final void b() {
        int iRound = Math.round(this.G * this.f12827n);
        int iRound2 = Math.round(this.H * this.f12827n);
        int i12 = this.E;
        boolean z12 = iRound > i12;
        this.B = z12;
        int i13 = this.F;
        boolean z13 = iRound2 > i13;
        this.C = z13;
        if (z12) {
            float f12 = (iRound - i12) / 2.0f;
            float f13 = this.f12838y;
            this.f12828o = f13 - f12;
            this.f12830q = f13 + f12;
        }
        if (z13) {
            float f14 = (iRound2 - i13) / 2.0f;
            float f15 = this.f12839z;
            this.f12829p = f15 - f14;
            this.f12831r = f15 + f14;
        }
    }

    public final void c() {
        this.f12814a.getGestureImageViewListener();
    }

    public final boolean d(float f12, float f13) {
        PointF pointF = this.f12816c;
        pointF.x = f12;
        pointF.y = f13;
        PointF pointF2 = this.f12817d;
        float f14 = f12 - pointF2.x;
        float f15 = f13 - pointF2.y;
        if (f14 == 0.0f && f15 == 0.0f) {
            return false;
        }
        boolean z12 = this.B;
        PointF pointF3 = this.f12818e;
        if (z12) {
            pointF3.x += f14;
        }
        if (this.C) {
            pointF3.y += f15;
        }
        a();
        pointF2.x = pointF.x;
        pointF2.y = pointF.y;
        if (!this.B && !this.C) {
            return false;
        }
        this.f12814a.setPosition(pointF3.x, pointF3.y);
        c();
        return true;
    }

    public final void e(float f12, float f13, float f14) {
        this.f12827n = f12;
        float f15 = this.f12832s;
        PointF pointF = this.f12818e;
        if (f12 > f15) {
            this.f12827n = f15;
        } else {
            float f16 = this.f12833t;
            if (f12 < f16) {
                this.f12827n = f16;
            } else {
                pointF.x = f13;
                pointF.y = f14;
            }
        }
        b();
        float f17 = this.f12827n;
        GestureImageView gestureImageView = this.f12814a;
        gestureImageView.setScale(f17);
        gestureImageView.setPosition(pointF.x, pointF.y);
        c();
        gestureImageView.redraw();
    }

    public final void f() {
        this.D = false;
        this.f12825l = 0.0f;
        this.f12826m = this.f12827n;
        boolean z12 = this.B;
        PointF pointF = this.f12818e;
        if (!z12) {
            pointF.x = this.f12838y;
        }
        if (!this.C) {
            pointF.y = this.f12839z;
        }
        a();
        if (!this.B && !this.C) {
            this.f12827n = Math.min(this.f12834u, this.f12835v);
            this.f12826m = Math.min(this.f12834u, this.f12835v);
        }
        float f12 = this.f12827n;
        GestureImageView gestureImageView = this.f12814a;
        gestureImageView.setScale(f12);
        gestureImageView.setPosition(pointF.x, pointF.y);
        c();
        gestureImageView.redraw();
    }

    public final void g(float f12) {
        this.f12823j = true;
        h hVar = this.K;
        hVar.f12848a = true;
        hVar.f12858k = 0L;
        float f13 = f12 / this.f12827n;
        GestureImageView gestureImageView = this.f12814a;
        hVar.f12849b = gestureImageView.getCenterX();
        hVar.f12850c = gestureImageView.getCenterY();
        hVar.f12851d = f13;
        gestureImageView.animationStart(hVar);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f12823j && !this.L.onTouchEvent(motionEvent)) {
            int pointerCount = motionEvent.getPointerCount();
            GestureImageView gestureImageView = this.f12814a;
            if (pointerCount == 1 && this.M.onTouchEvent(motionEvent)) {
                d dVar = this.I;
                float f12 = dVar.f12812a;
                com.alibaba.felin.optional.gestrueimageview.c cVar = this.J;
                cVar.f12809a = f12;
                cVar.f12810b = dVar.f12813b;
                gestureImageView.animationStart(cVar);
            }
            if (motionEvent.getAction() == 1) {
                f();
                this.f12824k = this.f12826m != this.A;
                return true;
            }
            int action = motionEvent.getAction();
            PointF pointF = this.f12817d;
            if (action == 0) {
                gestureImageView.animationStop();
                pointF.x = motionEvent.getX();
                pointF.y = motionEvent.getY();
                c();
                this.f12822i = true;
                return true;
            }
            if (motionEvent.getAction() == 2) {
                int pointerCount2 = motionEvent.getPointerCount();
                PointF pointF2 = this.f12818e;
                if (pointerCount2 > 1) {
                    this.D = true;
                    float f13 = this.f12825l;
                    g gVar = this.f12820g;
                    if (f13 <= 0.0f) {
                        float x12 = motionEvent.getX(0) - motionEvent.getX(1);
                        float y12 = motionEvent.getY(0) - motionEvent.getY(1);
                        this.f12825l = (float) Math.sqrt((y12 * y12) + (x12 * x12));
                        PointF pointF3 = this.f12819f;
                        float x13 = motionEvent.getX(0);
                        float y13 = motionEvent.getY(0);
                        float x14 = motionEvent.getX(1);
                        float y14 = motionEvent.getY(1);
                        float f14 = (x13 + x14) / 2.0f;
                        pointF3.x = f14;
                        float f15 = (y13 + y14) / 2.0f;
                        pointF3.y = f15;
                        PointF pointF4 = gVar.f12846c;
                        pointF4.x = f14;
                        pointF4.y = f15;
                        PointF pointF5 = gVar.f12847d;
                        pointF5.x = pointF2.x;
                        pointF5.y = pointF2.y;
                        gVar.a();
                        PointF pointF6 = gVar.f12846c;
                        gVar.f12844a = (float) Math.atan2(pointF5.y - pointF6.y, pointF5.x - pointF6.x);
                        gVar.f12845b /= this.f12826m;
                        return true;
                    }
                    g gVar2 = this.f12821h;
                    PointF pointF7 = gVar2.f12846c;
                    pointF7.x = motionEvent.getX(0);
                    pointF7.y = motionEvent.getY(0);
                    PointF pointF8 = gVar2.f12847d;
                    pointF8.x = motionEvent.getX(1);
                    pointF8.y = motionEvent.getY(1);
                    gVar2.a();
                    float f16 = gVar2.f12845b;
                    float f17 = this.f12825l;
                    if (f17 != f16) {
                        float f18 = (f16 / f17) * this.f12826m;
                        if (f18 <= this.f12832s) {
                            gVar.f12845b *= f18;
                            PointF pointF9 = gVar.f12847d;
                            double dCos = Math.cos(gVar.f12844a) * ((double) gVar.f12845b);
                            PointF pointF10 = gVar.f12846c;
                            pointF9.x = (float) (dCos + ((double) pointF10.x));
                            pointF9.y = (float) ((Math.sin(gVar.f12844a) * ((double) gVar.f12845b)) + ((double) pointF10.y));
                            gVar.f12845b /= f18;
                            PointF pointF11 = gVar.f12847d;
                            e(f18, pointF11.x, pointF11.y);
                            return true;
                        }
                    }
                } else {
                    if (!this.f12822i) {
                        this.f12822i = true;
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
