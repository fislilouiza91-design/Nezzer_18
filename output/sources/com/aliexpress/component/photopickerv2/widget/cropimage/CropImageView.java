package com.aliexpress.component.photopickerv2.widget.cropimage;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.OverScroller;
import android.widget.Scroller;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SuppressLint({"AppCompatCustomView"})
public class CropImageView extends ImageView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public static int f26825e1;
    public float A;
    public int B;
    public int C;
    public Paint C0;
    public RectF D;
    public final RectF E;
    public final RectF F;
    public final RectF G;
    public final RectF H;
    public final PointF I;
    public final PointF J;
    public final PointF K;
    public Paint L;
    public final j M;
    public RectF N;
    public Runnable O;
    public View.OnLongClickListener P;
    public boolean Q;
    public Bitmap R;
    public Paint R0;
    public Info S;
    public Paint S0;
    public int T;
    public final Rect T0;
    public final Path U0;
    public int V;
    public boolean V0;
    public int W;
    public boolean W0;
    public boolean X0;
    public boolean Y0;
    public final c Z0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26826a;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public final d f26827a1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26828b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public final e f26829b1;
    float baseScale;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f26830c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f26831c0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public final f f26832c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f26833d;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public ValueAnimator f26834d1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f26835e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Matrix f26836f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Matrix f26837g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Matrix f26838h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Matrix f26839i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.aliexpress.component.photopickerv2.widget.cropimage.c f26840j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public GestureDetector f26841k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ScaleGestureDetector f26842l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View.OnClickListener f26843m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ImageView.ScaleType f26844n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f26845o;
    k onImageLoadListener;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f26846p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f26847q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f26848r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f26849s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f26850t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f26851u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f26852v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f26853w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f26854x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f26855y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f26856z;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26857a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f26857a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26857a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26857a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f26857a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f26857a[ImageView.ScaleType.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f26857a[ImageView.ScaleType.FIT_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f26857a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "360393085")) {
                iSurgeon.surgeon$dispatch("360393085", new Object[]{this});
            } else {
                CropImageView.access$000(CropImageView.this);
            }
        }
    }

    public class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        public final void a(float f12, float f13, float f14) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2001276871")) {
                iSurgeon.surgeon$dispatch("-2001276871", new Object[]{this, Float.valueOf(f12), Float.valueOf(f13), Float.valueOf(f14)});
                return;
            }
            CropImageView cropImageView = CropImageView.this;
            cropImageView.f26855y += f12;
            if (cropImageView.f26852v) {
                cropImageView.f26856z += f12;
                cropImageView.f26837g.postRotate(f12, f13, f14);
            } else if (Math.abs(cropImageView.f26855y) >= cropImageView.f26826a) {
                cropImageView.f26852v = true;
                cropImageView.f26855y = 0.0f;
            }
        }
    }

    public class d implements ScaleGestureDetector.OnScaleGestureListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1262044855")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1262044855", new Object[]{this, scaleGestureDetector})).booleanValue();
            }
            float scaleFactor = scaleGestureDetector.getScaleFactor();
            if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                return false;
            }
            CropImageView cropImageView = CropImageView.this;
            if (cropImageView.A > cropImageView.f26830c) {
                return true;
            }
            cropImageView.A *= scaleFactor;
            cropImageView.J.set(scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
            cropImageView.f26837g.postScale(scaleFactor, scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
            cropImageView.c();
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1870243436")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1870243436", new Object[]{this, scaleGestureDetector})).booleanValue();
            }
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-668664126")) {
                iSurgeon.surgeon$dispatch("-668664126", new Object[]{this, scaleGestureDetector});
            }
        }
    }

    public class e implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-767003008")) {
                iSurgeon.surgeon$dispatch("-767003008", new Object[]{this});
                return;
            }
            CropImageView cropImageView = CropImageView.this;
            if (cropImageView.f26843m != null) {
                cropImageView.f26843m.onClick(cropImageView);
            }
        }
    }

    public class f extends GestureDetector.SimpleOnGestureListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public f() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTap(MotionEvent motionEvent) {
            float f12;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1911304690")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1911304690", new Object[]{this, motionEvent})).booleanValue();
            }
            CropImageView cropImageView = CropImageView.this;
            cropImageView.M.c();
            float fWidth = (cropImageView.F.width() / 2.0f) + cropImageView.F.left;
            float fHeight = (cropImageView.F.height() / 2.0f) + cropImageView.F.top;
            cropImageView.J.set(fWidth, fHeight);
            cropImageView.K.set(fWidth, fHeight);
            cropImageView.B = 0;
            cropImageView.C = 0;
            float f13 = 1.0f;
            if (cropImageView.A > 1.0f) {
                f12 = cropImageView.A;
            } else {
                float f14 = cropImageView.A;
                f13 = cropImageView.f26830c;
                cropImageView.J.set(motionEvent.getX(), motionEvent.getY());
                f12 = f14;
            }
            cropImageView.f26839i.reset();
            cropImageView.f26839i.postTranslate(-cropImageView.E.left, -cropImageView.E.top);
            cropImageView.f26839i.postTranslate(cropImageView.K.x, cropImageView.K.y);
            cropImageView.f26839i.postTranslate((-cropImageView.E.width()) / 2.0f, (-cropImageView.E.height()) / 2.0f);
            cropImageView.f26839i.postRotate(cropImageView.f26856z, cropImageView.K.x, cropImageView.K.y);
            cropImageView.f26839i.postScale(f13, f13, cropImageView.J.x, cropImageView.J.y);
            cropImageView.f26839i.postTranslate(cropImageView.B, cropImageView.C);
            cropImageView.f26839i.mapRect(cropImageView.G, cropImageView.E);
            cropImageView.b(cropImageView.G);
            cropImageView.f26851u = true ^ cropImageView.f26851u;
            cropImageView.M.g(f12, f13);
            cropImageView.M.b();
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "69865654")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("69865654", new Object[]{this, motionEvent})).booleanValue();
            }
            CropImageView cropImageView = CropImageView.this;
            cropImageView.f26848r = false;
            cropImageView.f26845o = false;
            cropImageView.f26852v = false;
            cropImageView.removeCallbacks(cropImageView.f26829b1);
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f12, float f13) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1712685891")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1712685891", new Object[]{this, motionEvent, motionEvent2, Float.valueOf(f12), Float.valueOf(f13)})).booleanValue();
            }
            CropImageView cropImageView = CropImageView.this;
            if (cropImageView.f26845o || ((!cropImageView.f26853w && !cropImageView.f26854x) || cropImageView.M.f26870a)) {
                return false;
            }
            float f14 = (((float) Math.round(cropImageView.F.left)) >= cropImageView.D.left || ((float) Math.round(cropImageView.F.right)) <= cropImageView.D.right) ? 0.0f : f12;
            float f15 = (((float) Math.round(cropImageView.F.top)) >= cropImageView.D.top || ((float) Math.round(cropImageView.F.bottom)) <= cropImageView.D.bottom) ? 0.0f : f13;
            if (cropImageView.f26852v || cropImageView.f26856z % 90.0f != 0.0f) {
                float f16 = ((int) (cropImageView.f26856z / 90.0f)) * 90;
                float f17 = cropImageView.f26856z % 90.0f;
                if (f17 > 45.0f) {
                    f16 += 90.0f;
                } else if (f17 < -45.0f) {
                    f16 -= 90.0f;
                }
                cropImageView.M.e((int) cropImageView.f26856z, (int) f16);
                cropImageView.f26856z = f16;
            }
            cropImageView.M.d(f14, f15);
            return super.onFling(motionEvent, motionEvent2, f12, f13);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1961510663")) {
                iSurgeon.surgeon$dispatch("-1961510663", new Object[]{this, motionEvent});
                return;
            }
            CropImageView cropImageView = CropImageView.this;
            if (cropImageView.P != null) {
                cropImageView.P.onLongClick(cropImageView);
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f12, float f13) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1919924160")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1919924160", new Object[]{this, motionEvent, motionEvent2, Float.valueOf(f12), Float.valueOf(f13)})).booleanValue();
            }
            CropImageView cropImageView = CropImageView.this;
            if (cropImageView.M.f26870a) {
                cropImageView.M.c();
            }
            if (cropImageView.canScrollHorizontallySelf(f12)) {
                if (f12 < 0.0f && cropImageView.F.left - f12 > cropImageView.D.left) {
                    f12 = cropImageView.F.left;
                }
                if (f12 > 0.0f && cropImageView.F.right - f12 < cropImageView.D.right) {
                    f12 = cropImageView.F.right - cropImageView.D.right;
                }
                cropImageView.f26837g.postTranslate(-f12, 0.0f);
                cropImageView.B = (int) (cropImageView.B - f12);
            } else if (cropImageView.f26853w || cropImageView.f26845o || cropImageView.f26848r || !cropImageView.Y0) {
                CropImageView.access$2200(cropImageView);
                if (!cropImageView.f26845o || !cropImageView.Y0) {
                    if (f12 < 0.0f && cropImageView.F.left - f12 > cropImageView.H.left) {
                        f12 = CropImageView.access$2400(cropImageView, cropImageView.F.left - cropImageView.H.left, f12);
                    }
                    if (f12 > 0.0f && cropImageView.F.right - f12 < cropImageView.H.right) {
                        f12 = CropImageView.access$2400(cropImageView, cropImageView.F.right - cropImageView.H.right, f12);
                    }
                }
                cropImageView.B = (int) (cropImageView.B - f12);
                cropImageView.f26837g.postTranslate(-f12, 0.0f);
                cropImageView.f26848r = true;
            }
            if (cropImageView.canScrollVerticallySelf(f13)) {
                if (f13 < 0.0f && cropImageView.F.top - f13 > cropImageView.D.top) {
                    f13 = cropImageView.F.top;
                }
                if (f13 > 0.0f && cropImageView.F.bottom - f13 < cropImageView.D.bottom) {
                    f13 = cropImageView.F.bottom - cropImageView.D.bottom;
                }
                cropImageView.f26837g.postTranslate(0.0f, -f13);
                cropImageView.C = (int) (cropImageView.C - f13);
            } else if (cropImageView.f26854x || cropImageView.f26848r || cropImageView.f26845o || !cropImageView.Y0) {
                CropImageView.access$2200(cropImageView);
                if (!cropImageView.f26845o || !cropImageView.Y0) {
                    if (f13 < 0.0f && cropImageView.F.top - f13 > cropImageView.H.top) {
                        f13 = CropImageView.access$2600(cropImageView, cropImageView.F.top - cropImageView.H.top, f13);
                    }
                    if (f13 > 0.0f && cropImageView.F.bottom - f13 < cropImageView.H.bottom) {
                        f13 = CropImageView.access$2600(cropImageView, cropImageView.F.bottom - cropImageView.H.bottom, f13);
                    }
                }
                cropImageView.f26837g.postTranslate(0.0f, -f13);
                cropImageView.C = (int) (cropImageView.C - f13);
                cropImageView.f26848r = true;
            }
            cropImageView.c();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "226973390")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("226973390", new Object[]{this, motionEvent})).booleanValue();
            }
            CropImageView cropImageView = CropImageView.this;
            cropImageView.postDelayed(cropImageView.f26829b1, 250L);
            return false;
        }
    }

    public class g implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public g() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-86944638")) {
                iSurgeon.surgeon$dispatch("-86944638", new Object[]{this});
                return;
            }
            CropImageView cropImageView = CropImageView.this;
            cropImageView.setShowImageRectLine(false);
            cropImageView.Q = false;
            cropImageView.invalidate();
        }
    }

    public class h implements ValueAnimator.AnimatorUpdateListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f26864a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f26865b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f26866c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f26867d;

        public h(int i12, int i13, int i14, int i15) {
            this.f26864a = i12;
            this.f26865b = i13;
            this.f26866c = i14;
            this.f26867d = i15;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-681409518")) {
                iSurgeon.surgeon$dispatch("-681409518", new Object[]{this, valueAnimator});
                return;
            }
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            CropImageView cropImageView = CropImageView.this;
            ViewGroup.LayoutParams layoutParams = cropImageView.getLayoutParams();
            int i12 = this.f26864a;
            int i13 = this.f26865b;
            layoutParams.width = (int) (((i12 - i13) * fFloatValue) + i13);
            int i14 = this.f26866c;
            int i15 = this.f26867d;
            layoutParams.height = (int) (((i14 - i15) * fFloatValue) + i15);
            cropImageView.setLayoutParams(layoutParams);
            cropImageView.setImageDrawable(cropImageView.getDrawable());
        }
    }

    public class i implements Interpolator {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public DecelerateInterpolator f26869a;

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "96738322")) {
                return ((Float) iSurgeon.surgeon$dispatch("96738322", new Object[]{this, Float.valueOf(f12)})).floatValue();
            }
            DecelerateInterpolator decelerateInterpolator = this.f26869a;
            return decelerateInterpolator != null ? decelerateInterpolator.getInterpolation(f12) : f12;
        }
    }

    public class j implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f26870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final OverScroller f26871b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final OverScroller f26872c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Scroller f26873d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Scroller f26874e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Scroller f26875f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f26876g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f26877h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f26878i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f26879j;

        public j() {
            new RectF();
            i iVar = new i();
            iVar.f26869a = new DecelerateInterpolator();
            Context context = CropImageView.this.getContext();
            this.f26871b = new OverScroller(context, iVar);
            this.f26873d = new Scroller(context, iVar);
            this.f26872c = new OverScroller(context, iVar);
            this.f26874e = new Scroller(context, iVar);
            this.f26875f = new Scroller(context, iVar);
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "684172676")) {
                iSurgeon.surgeon$dispatch("684172676", new Object[]{this});
                return;
            }
            CropImageView cropImageView = CropImageView.this;
            cropImageView.f26837g.reset();
            cropImageView.f26837g.postTranslate(-cropImageView.E.left, -cropImageView.E.top);
            cropImageView.f26837g.postTranslate(cropImageView.K.x, cropImageView.K.y);
            cropImageView.f26837g.postTranslate((-cropImageView.E.width()) / 2.0f, (-cropImageView.E.height()) / 2.0f);
            cropImageView.f26837g.postRotate(cropImageView.f26856z, cropImageView.K.x, cropImageView.K.y);
            cropImageView.f26837g.postScale(cropImageView.A, cropImageView.A, cropImageView.J.x, cropImageView.J.y);
            cropImageView.f26837g.postTranslate(cropImageView.B, cropImageView.C);
            cropImageView.c();
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-999034911")) {
                iSurgeon.surgeon$dispatch("-999034911", new Object[]{this});
                return;
            }
            this.f26870a = true;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1970017746")) {
                iSurgeon2.surgeon$dispatch("-1970017746", new Object[]{this});
            } else if (this.f26870a) {
                CropImageView.this.post(this);
            }
        }

        public final void c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "396211813")) {
                iSurgeon.surgeon$dispatch("396211813", new Object[]{this});
                return;
            }
            CropImageView.this.removeCallbacks(this);
            this.f26871b.abortAnimation();
            this.f26873d.abortAnimation();
            this.f26872c.abortAnimation();
            this.f26875f.abortAnimation();
            this.f26870a = false;
        }

        public final void d(float f12, float f13) {
            int i12;
            int i13;
            int i14;
            int i15;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-135754419")) {
                iSurgeon.surgeon$dispatch("-135754419", new Object[]{this, Float.valueOf(f12), Float.valueOf(f13)});
                return;
            }
            this.f26876g = f12 < 0.0f ? Integer.MAX_VALUE : 0;
            CropImageView cropImageView = CropImageView.this;
            RectF rectF = cropImageView.F;
            int iAbs = (int) (f12 > 0.0f ? Math.abs(rectF.left) : rectF.right - cropImageView.D.right);
            if (f12 < 0.0f) {
                iAbs = Integer.MAX_VALUE - iAbs;
            }
            int i16 = f12 < 0.0f ? iAbs : 0;
            int i17 = f12 < 0.0f ? Integer.MAX_VALUE : iAbs;
            if (f12 < 0.0f) {
                iAbs = Integer.MAX_VALUE - i16;
            }
            this.f26877h = f13 < 0.0f ? Integer.MAX_VALUE : 0;
            RectF rectF2 = cropImageView.F;
            int iAbs2 = (int) (f13 > 0.0f ? Math.abs(rectF2.top - cropImageView.D.top) : rectF2.bottom - cropImageView.D.bottom);
            if (f13 < 0.0f) {
                iAbs2 = Integer.MAX_VALUE - iAbs2;
            }
            int i18 = f13 < 0.0f ? iAbs2 : 0;
            int i19 = f13 < 0.0f ? Integer.MAX_VALUE : iAbs2;
            if (f13 < 0.0f) {
                iAbs2 = Integer.MAX_VALUE - i18;
            }
            if (f12 == 0.0f) {
                i12 = 0;
                i13 = 0;
            } else {
                i12 = i16;
                i13 = i17;
            }
            if (f13 == 0.0f) {
                i14 = 0;
                i15 = 0;
            } else {
                i14 = i18;
                i15 = i19;
            }
            this.f26872c.fling(this.f26876g, this.f26877h, (int) f12, (int) f13, i12, i13, i14, i15, Math.abs(iAbs) < cropImageView.f26833d * 2 ? 0 : cropImageView.f26833d, Math.abs(iAbs2) < cropImageView.f26833d * 2 ? 0 : cropImageView.f26833d);
        }

        public final void e(int i12, int i13) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "191036838")) {
                iSurgeon.surgeon$dispatch("191036838", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            } else {
                this.f26875f.startScroll(i12, 0, i13 - i12, 0, CropImageView.this.f26828b);
            }
        }

        public final void f(int i12, int i13, int i14) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1627204125")) {
                iSurgeon.surgeon$dispatch("1627204125", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            } else {
                this.f26875f.startScroll(i12, 0, i13 - i12, 0, i14);
            }
        }

        public final void g(float f12, float f13) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2096879135")) {
                iSurgeon.surgeon$dispatch("2096879135", new Object[]{this, Float.valueOf(f12), Float.valueOf(f13)});
            } else {
                this.f26873d.startScroll((int) (f12 * 10000.0f), 0, (int) ((f13 - f12) * 10000.0f), 0, CropImageView.this.f26828b);
            }
        }

        public final void h(int i12, int i13, int i14, int i15) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "758754459")) {
                iSurgeon.surgeon$dispatch("758754459", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
                return;
            }
            this.f26878i = 0;
            this.f26879j = 0;
            this.f26871b.startScroll(i12, i13, i14, i15, CropImageView.this.f26828b);
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z12;
            boolean z13 = false;
            boolean z14 = true;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1647544472")) {
                iSurgeon.surgeon$dispatch("1647544472", new Object[]{this});
                return;
            }
            if (this.f26870a) {
                Scroller scroller = this.f26873d;
                boolean zComputeScrollOffset = scroller.computeScrollOffset();
                CropImageView cropImageView = CropImageView.this;
                if (zComputeScrollOffset) {
                    cropImageView.A = scroller.getCurrX() / 10000.0f;
                    z12 = false;
                } else {
                    z12 = true;
                }
                OverScroller overScroller = this.f26871b;
                if (overScroller.computeScrollOffset()) {
                    int currX = overScroller.getCurrX() - this.f26878i;
                    int currY = overScroller.getCurrY() - this.f26879j;
                    cropImageView.B += currX;
                    cropImageView.C += currY;
                    this.f26878i = overScroller.getCurrX();
                    this.f26879j = overScroller.getCurrY();
                    z12 = false;
                }
                OverScroller overScroller2 = this.f26872c;
                if (overScroller2.computeScrollOffset()) {
                    int currX2 = overScroller2.getCurrX() - this.f26876g;
                    int currY2 = overScroller2.getCurrY() - this.f26877h;
                    this.f26876g = overScroller2.getCurrX();
                    this.f26877h = overScroller2.getCurrY();
                    cropImageView.B += currX2;
                    cropImageView.C += currY2;
                    z12 = false;
                }
                Scroller scroller2 = this.f26875f;
                if (scroller2.computeScrollOffset()) {
                    cropImageView.f26856z = scroller2.getCurrX();
                    z12 = false;
                }
                Scroller scroller3 = this.f26874e;
                if (scroller3.computeScrollOffset() || cropImageView.N != null) {
                    scroller3.getCurrX();
                    scroller3.getCurrY();
                    Matrix unused = cropImageView.f26839i;
                    float f12 = cropImageView.F.left;
                    float f13 = cropImageView.F.right;
                    throw null;
                }
                if (z12) {
                    this.f26870a = false;
                    if (cropImageView.T > 0 && cropImageView.V > 0) {
                        return;
                    }
                    if (cropImageView.f26853w) {
                        if (cropImageView.F.left > 0.0f) {
                            cropImageView.B = (int) (cropImageView.B - cropImageView.D.left);
                        } else if (cropImageView.F.right < cropImageView.D.width()) {
                            cropImageView.B -= (int) (cropImageView.D.width() - cropImageView.F.right);
                        }
                        z13 = true;
                    }
                    if (!cropImageView.f26854x) {
                        z14 = z13;
                    } else if (cropImageView.F.top > 0.0f) {
                        cropImageView.C = (int) (cropImageView.C - cropImageView.D.top);
                    } else if (cropImageView.F.bottom < cropImageView.D.height()) {
                        cropImageView.C -= (int) (cropImageView.D.height() - cropImageView.F.bottom);
                    }
                    if (z14) {
                        a();
                    }
                    cropImageView.invalidate();
                } else {
                    a();
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1970017746")) {
                        iSurgeon2.surgeon$dispatch("-1970017746", new Object[]{this});
                    } else if (this.f26870a) {
                        cropImageView.post(this);
                    }
                }
                if (cropImageView.O != null) {
                    cropImageView.O.run();
                    cropImageView.O = null;
                }
            }
        }
    }

    public interface k {
    }

    public CropImageView(Context context) {
        super(context);
        this.f26833d = 0;
        this.f26835e = 0;
        this.f26836f = new Matrix();
        this.f26837g = new Matrix();
        this.f26838h = new Matrix();
        this.f26839i = new Matrix();
        this.f26844n = ImageView.ScaleType.CENTER_INSIDE;
        this.f26849s = false;
        this.f26850t = false;
        this.A = 1.0f;
        this.D = new RectF();
        this.E = new RectF();
        this.F = new RectF();
        this.G = new RectF();
        this.H = new RectF();
        this.I = new PointF();
        this.J = new PointF();
        this.K = new PointF();
        this.M = new j();
        this.Q = true;
        this.T = -1;
        this.V = -1;
        this.W = 0;
        this.f26831c0 = false;
        this.T0 = new Rect();
        this.U0 = new Path();
        this.V0 = false;
        this.W0 = true;
        this.X0 = false;
        this.Y0 = true;
        this.Z0 = new c();
        this.f26827a1 = new d();
        this.f26829b1 = new e();
        this.f26832c1 = new f();
        f();
    }

    public static void access$000(CropImageView cropImageView) {
        RectF rectF;
        cropImageView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1383291747")) {
            iSurgeon.surgeon$dispatch("-1383291747", new Object[]{cropImageView});
            return;
        }
        Info info = cropImageView.S;
        cropImageView.B = 0;
        cropImageView.C = 0;
        if (info == null || (rectF = info.mImgRect) == null) {
            return;
        }
        float fWidth = (rectF.width() / 2.0f) + rectF.left;
        RectF rectF2 = info.mImgRect;
        float fHeight = (rectF2.height() / 2.0f) + rectF2.top;
        PointF pointF = cropImageView.J;
        RectF rectF3 = cropImageView.F;
        pointF.set((rectF3.width() / 2.0f) + rectF3.left, (rectF3.height() / 2.0f) + rectF3.top);
        cropImageView.K.set(pointF);
        Matrix matrix = cropImageView.f26837g;
        matrix.postRotate(-cropImageView.f26856z, pointF.x, pointF.y);
        RectF rectF4 = cropImageView.E;
        matrix.mapRect(rectF3, rectF4);
        float fWidth2 = info.mImgRect.width() / rectF4.width();
        float fHeight2 = info.mImgRect.height() / rectF4.height();
        if (fWidth2 <= fHeight2) {
            fWidth2 = fHeight2;
        }
        matrix.postRotate(cropImageView.f26856z, pointF.x, pointF.y);
        matrix.mapRect(rectF3, rectF4);
        cropImageView.f26856z %= 360.0f;
        int i12 = (int) (fWidth - pointF.x);
        int i13 = (int) (fHeight - pointF.y);
        j jVar = cropImageView.M;
        jVar.h(0, 0, i12, i13);
        jVar.g(cropImageView.A, fWidth2);
        jVar.f((int) cropImageView.f26856z, (int) info.mDegrees, (cropImageView.f26828b * 2) / 3);
        jVar.b();
        cropImageView.S = null;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void access$2200(CropImageView cropImageView) {
        cropImageView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1274590863")) {
            iSurgeon.surgeon$dispatch("1274590863", new Object[]{cropImageView});
            return;
        }
        if (cropImageView.f26848r) {
            return;
        }
        RectF rectF = cropImageView.D;
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "850825838");
        RectF rectF2 = cropImageView.F;
        RectF rectF3 = cropImageView.H;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("850825838", new Object[]{cropImageView, rectF, rectF2, rectF3});
            return;
        }
        float f12 = rectF.left;
        float f13 = rectF2.left;
        if (f12 <= f13) {
            f12 = f13;
        }
        float f14 = rectF.right;
        float f15 = rectF2.right;
        if (f14 >= f15) {
            f14 = f15;
        }
        if (f12 > f14) {
            rectF3.set(0.0f, 0.0f, 0.0f, 0.0f);
            return;
        }
        float f16 = rectF.top;
        float f17 = rectF2.top;
        if (f16 <= f17) {
            f16 = f17;
        }
        float f18 = rectF.bottom;
        float f19 = rectF2.bottom;
        if (f18 >= f19) {
            f18 = f19;
        }
        if (f16 > f18) {
            rectF3.set(0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            rectF3.set(f12, f16, f14, f18);
        }
    }

    public static float access$2400(CropImageView cropImageView, float f12, float f13) {
        cropImageView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1945708784") ? ((Float) iSurgeon.surgeon$dispatch("-1945708784", new Object[]{cropImageView, Float.valueOf(f12), Float.valueOf(f13)})).floatValue() : (Math.abs(Math.abs(f12) - cropImageView.f26835e) / cropImageView.f26835e) * f13;
    }

    public static float access$2600(CropImageView cropImageView, float f12, float f13) {
        cropImageView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1917079633") ? ((Float) iSurgeon.surgeon$dispatch("-1917079633", new Object[]{cropImageView, Float.valueOf(f12), Float.valueOf(f13)})).floatValue() : (Math.abs(Math.abs(f12) - cropImageView.f26835e) / cropImageView.f26835e) * f13;
    }

    public static int d(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1523761161")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1523761161", new Object[]{drawable})).intValue();
        }
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicHeight <= 0) {
            intrinsicHeight = drawable.getMinimumHeight();
        }
        return intrinsicHeight <= 0 ? drawable.getBounds().height() : intrinsicHeight;
    }

    public static int e(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1792961108")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1792961108", new Object[]{drawable})).intValue();
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (intrinsicWidth <= 0) {
            intrinsicWidth = drawable.getMinimumWidth();
        }
        return intrinsicWidth <= 0 ? drawable.getBounds().width() : intrinsicWidth;
    }

    public final Bitmap a(Bitmap bitmap, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1652470503")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("1652470503", new Object[]{this, bitmap, Integer.valueOf(i12)});
        }
        int width = bitmap.getWidth();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        if (i12 != 0) {
            paint.setColor(i12);
        }
        float f12 = width / 2;
        canvas.drawCircle(f12, f12, f12, paint);
        if (i12 == 0) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        } else {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        }
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a6  */
    public final void b(RectF rectF) {
        float f12;
        float f13;
        float f14;
        int i12;
        float f15;
        float f16;
        boolean zBooleanValue;
        boolean zBooleanValue2 = true;
        int i13 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "416363412")) {
            iSurgeon.surgeon$dispatch("416363412", new Object[]{this, rectF});
            return;
        }
        int iWidth = (int) this.D.width();
        int iHeight = (int) this.D.height();
        if (rectF.width() <= iWidth) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1748509508")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1748509508", new Object[]{this, rectF})).booleanValue();
            } else {
                zBooleanValue = Math.abs(((float) Math.round(rectF.left)) - ((this.D.width() - rectF.width()) / 2.0f)) < 1.0f;
            }
            if (zBooleanValue) {
                i12 = 0;
            } else if (this.T <= 0 || this.V <= 0) {
                i12 = -((int) (((this.D.width() - rectF.width()) / 2.0f) - rectF.left));
            } else {
                f12 = rectF.left;
                f13 = this.D.left;
                f14 = f12 - f13;
                i12 = (int) f14;
            }
        } else {
            float f17 = rectF.left;
            RectF rectF2 = this.D;
            float f18 = rectF2.left;
            if (f17 > f18) {
                f14 = f17 - f18;
            } else {
                f12 = rectF.right;
                f13 = rectF2.right;
                if (f12 < f13) {
                    f14 = f12 - f13;
                } else {
                    i12 = 0;
                }
            }
            i12 = (int) f14;
        }
        if (rectF.height() <= iHeight) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1244573891")) {
                zBooleanValue2 = ((Boolean) iSurgeon3.surgeon$dispatch("1244573891", new Object[]{this, rectF})).booleanValue();
            } else if (Math.abs(Math.round(rectF.top) - ((this.D.height() - rectF.height()) / 2.0f)) >= 1.0f) {
                zBooleanValue2 = false;
            }
            if (!zBooleanValue2) {
                if (this.T <= 0 || this.V <= 0) {
                    i13 = -((int) (((this.D.height() - rectF.height()) / 2.0f) - rectF.top));
                } else {
                    f15 = rectF.top;
                    f16 = this.D.top;
                    i13 = (int) (f15 - f16);
                }
            }
        } else {
            float f19 = rectF.top;
            RectF rectF3 = this.D;
            float f22 = rectF3.top;
            if (f19 > f22) {
                i13 = (int) (f19 - f22);
            } else {
                f15 = rectF.bottom;
                f16 = rectF3.bottom;
                if (f15 < f16) {
                    i13 = (int) (f15 - f16);
                }
            }
        }
        if (i12 == 0 && i13 == 0) {
            return;
        }
        j jVar = this.M;
        if (!jVar.f26872c.isFinished()) {
            jVar.f26872c.abortAnimation();
        }
        jVar.h(this.B, this.C, -i12, -i13);
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-813381866")) {
            iSurgeon.surgeon$dispatch("-813381866", new Object[]{this});
            return;
        }
        Matrix matrix = this.f26836f;
        Matrix matrix2 = this.f26838h;
        matrix2.set(matrix);
        Matrix matrix3 = this.f26837g;
        matrix2.postConcat(matrix3);
        setImageMatrix(matrix2);
        RectF rectF = this.E;
        RectF rectF2 = this.F;
        matrix3.mapRect(rectF2, rectF);
        this.f26853w = rectF2.width() >= this.D.width();
        this.f26854x = rectF2.height() >= this.D.height();
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "597684058")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("597684058", new Object[]{this, Integer.valueOf(i12)})).booleanValue();
        }
        if (!this.f26849s) {
            return super.canScrollHorizontally(i12);
        }
        if (this.f26845o) {
            return true;
        }
        return canScrollHorizontallySelf(i12);
    }

    public boolean canScrollHorizontallySelf(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "404143491")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("404143491", new Object[]{this, Float.valueOf(f12)})).booleanValue();
        }
        RectF rectF = this.F;
        if (rectF.width() <= this.D.width()) {
            return false;
        }
        if (f12 >= 0.0f || Math.round(rectF.left) - f12 < this.D.left) {
            return f12 <= 0.0f || ((float) Math.round(rectF.right)) - f12 > this.D.right;
        }
        return false;
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "368137964")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("368137964", new Object[]{this, Integer.valueOf(i12)})).booleanValue();
        }
        if (!this.f26849s) {
            return super.canScrollVertically(i12);
        }
        if (this.f26845o) {
            return true;
        }
        return canScrollVerticallySelf(i12);
    }

    public boolean canScrollVerticallySelf(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "761662485")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("761662485", new Object[]{this, Float.valueOf(f12)})).booleanValue();
        }
        RectF rectF = this.F;
        if (rectF.height() <= this.D.height()) {
            return false;
        }
        if (f12 >= 0.0f || Math.round(rectF.top) - f12 < this.D.top) {
            return f12 <= 0.0f || ((float) Math.round(rectF.bottom)) - f12 > this.D.bottom;
        }
        return false;
    }

    public void changeSize(boolean z12, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1742519210")) {
            iSurgeon.surgeon$dispatch("-1742519210", new Object[]{this, Boolean.valueOf(z12), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        if (!z12) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.width = i12;
            layoutParams.height = i13;
            setLayoutParams(layoutParams);
            return;
        }
        int width = getWidth();
        int height = getHeight();
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.setInterpolator(new DecelerateInterpolator());
        duration.addUpdateListener(new h(i12, width, i13, height));
        duration.start();
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1265800365")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1265800365", new Object[]{this, motionEvent})).booleanValue();
        }
        if (!this.f26849s) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (motionEvent.getPointerCount() >= 2) {
            this.f26845o = true;
        }
        this.f26841k.onTouchEvent(motionEvent);
        if (this.f26850t) {
            this.f26840j.b(motionEvent);
        }
        this.f26842l.onTouchEvent(motionEvent);
        if (actionMasked == 0) {
            this.f26831c0 = true;
            invalidate();
            return true;
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1980321035")) {
            iSurgeon2.surgeon$dispatch("-1980321035", new Object[]{this});
        } else {
            j jVar = this.M;
            if (!jVar.f26870a) {
                if (this.f26852v || this.f26856z % 90.0f != 0.0f) {
                    float f12 = this.f26856z;
                    float f13 = ((int) (f12 / 90.0f)) * 90;
                    float f14 = f12 % 90.0f;
                    if (f14 > 45.0f) {
                        f13 += 90.0f;
                    } else if (f14 < -45.0f) {
                        f13 -= 90.0f;
                    }
                    jVar.e((int) f12, (int) f13);
                    this.f26856z = f13;
                }
                if (this.Y0) {
                    RectF rectF = this.F;
                    float fWidth = (rectF.width() / 2.0f) + (rectF.left * 1.0f);
                    float fHeight = (rectF.height() / 2.0f) + (rectF.top * 1.0f);
                    this.K.set(fWidth, fHeight);
                    float f15 = this.A;
                    if (f15 < 1.0f) {
                        jVar.g(f15, 1.0f);
                        this.A = 1.0f;
                    } else {
                        float f16 = this.f26830c;
                        if (f15 > f16) {
                            jVar.g(f15, f16);
                            this.A = this.f26830c;
                        }
                    }
                    PointF pointF = this.J;
                    pointF.set(fWidth, fHeight);
                    this.B = 0;
                    this.C = 0;
                    Matrix matrix = this.f26839i;
                    matrix.reset();
                    RectF rectF2 = this.E;
                    matrix.postTranslate(-rectF2.left, -rectF2.top);
                    matrix.postTranslate(fWidth - (rectF2.width() / 2.0f), fHeight - (rectF2.height() / 2.0f));
                    float f17 = this.A;
                    matrix.postScale(f17, f17, pointF.x, pointF.y);
                    matrix.postRotate(this.f26856z, fWidth, fHeight);
                    RectF rectF3 = this.G;
                    matrix.mapRect(rectF3, rectF2);
                    b(rectF3);
                    jVar.b();
                }
            }
        }
        this.f26831c0 = false;
        invalidate();
        return true;
    }

    public int dp(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-932525168") ? ((Integer) iSurgeon.surgeon$dispatch("-932525168", new Object[]{this, Float.valueOf(f12)})).intValue() : (int) (((double) (f12 * getContext().getResources().getDisplayMetrics().density)) + 0.5d);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1292992134")) {
            iSurgeon.surgeon$dispatch("-1292992134", new Object[]{this, canvas});
            return;
        }
        RectF rectF = this.N;
        if (rectF != null) {
            canvas.clipRect(rectF);
            this.N = null;
        }
        super.draw(canvas);
    }

    public void enable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2094448852")) {
            iSurgeon.surgeon$dispatch("-2094448852", new Object[]{this});
        } else {
            this.f26849s = true;
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1303181055")) {
            iSurgeon.surgeon$dispatch("1303181055", new Object[]{this});
            return;
        }
        super.setScaleType(ImageView.ScaleType.MATRIX);
        if (this.f26844n == null) {
            this.f26844n = ImageView.ScaleType.CENTER_CROP;
        }
        com.aliexpress.component.photopickerv2.widget.cropimage.c cVar = new com.aliexpress.component.photopickerv2.widget.cropimage.c();
        cVar.f26891a = this.Z0;
        this.f26840j = cVar;
        this.f26841k = new GestureDetector(getContext(), this.f26832c1);
        this.f26842l = new ScaleGestureDetector(getContext(), this.f26827a1);
        float f12 = getResources().getDisplayMetrics().density;
        this.f26833d = (int) (30.0f * f12);
        this.f26835e = (int) (f12 * 140.0f);
        this.f26826a = 35;
        this.f26828b = 340;
        this.f26830c = 2.5f;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-296100809")) {
            iSurgeon2.surgeon$dispatch("-296100809", new Object[]{this});
        } else {
            Paint paint = new Paint();
            this.L = paint;
            paint.setColor(-1);
            this.L.setAntiAlias(true);
            this.L.setStrokeWidth(dp(0.5f));
            this.L.setStyle(Paint.Style.FILL);
            Paint paint2 = new Paint();
            this.S0 = paint2;
            paint2.setColor(-1);
            this.S0.setAntiAlias(true);
            this.S0.setStrokeCap(Paint.Cap.ROUND);
            this.S0.setStrokeWidth(dp(4.0f));
            this.S0.setStyle(Paint.Style.STROKE);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1116011467")) {
            iSurgeon3.surgeon$dispatch("1116011467", new Object[]{this});
            return;
        }
        Paint paint3 = new Paint();
        this.C0 = paint3;
        paint3.setStrokeWidth(dp(2.0f));
        this.C0.setColor(-1);
        this.C0.setAntiAlias(true);
        this.C0.setStyle(Paint.Style.STROKE);
        this.C0.setDither(true);
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-900042439")) {
            iSurgeon4.surgeon$dispatch("-900042439", new Object[]{this});
            return;
        }
        Paint paint4 = new Paint();
        this.R0 = paint4;
        paint4.setColor(Color.parseColor("#a0000000"));
        this.R0.setAntiAlias(true);
        this.R0.setStyle(Paint.Style.FILL);
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "138092266")) {
            iSurgeon.surgeon$dispatch("138092266", new Object[]{this});
            return;
        }
        PointF pointF = this.I;
        this.f26837g.postScale(1.0f, 1.0f, pointF.x, pointF.y);
        c();
        i();
    }

    public Bitmap generateCropBitmap() {
        float f12;
        float f13;
        float f14;
        float f15;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1740291399")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("-1740291399", new Object[]{this});
        }
        if (this.R == null) {
            return null;
        }
        float fAbs = Math.abs(getTranslateX());
        float fAbs2 = Math.abs(getTranslateY());
        float f16 = this.A;
        float width = this.R.getWidth();
        float height = this.R.getHeight();
        float f17 = (width * 1.0f) / (height * 1.0f);
        float fWidth = this.D.width();
        float fHeight = this.D.height();
        float f18 = (fWidth * 1.0f) / (fHeight * 1.0f);
        if (f17 < f18) {
            f15 = width / f16;
            f14 = f15 / f18;
            float f19 = fWidth * f16 * 1.0f;
            f12 = (fAbs * width) / f19;
            f13 = (fAbs2 * width) / f19;
        } else {
            float f22 = height / f16;
            float f23 = fHeight * f16 * 1.0f;
            f12 = (fAbs * height) / f23;
            f13 = (fAbs2 * height) / f23;
            f14 = f22;
            f15 = f18 * f22;
        }
        if (f12 + f15 > width) {
            f12 = width - f15;
            if (f12 < 0.0f) {
                f12 = 0.0f;
            }
        }
        if (f13 + f14 > height) {
            f13 = height - f14;
            if (f13 < 0.0f) {
                f13 = 0.0f;
            }
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.R, (int) f12, (int) f13, (int) f15, (int) f14);
            return this.X0 ? a(bitmapCreateBitmap, 0) : bitmapCreateBitmap;
        } catch (Exception unused) {
            return generateCropBitmapFromView(-16777216);
        }
    }

    public Bitmap generateCropBitmapFromView(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1656135541")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("1656135541", new Object[]{this, Integer.valueOf(i12)});
        }
        ((Activity) getContext()).runOnUiThread(new g());
        Bitmap bitmapL = td0.e.l(this);
        try {
            RectF rectF = this.D;
            bitmapL = Bitmap.createBitmap(bitmapL, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) this.D.height());
            if (this.X0) {
                return a(bitmapL, i12);
            }
        } catch (Exception unused) {
        }
        return bitmapL;
    }

    public int getCropHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "869718817") ? ((Integer) iSurgeon.surgeon$dispatch("869718817", new Object[]{this})).intValue() : (int) this.D.height();
    }

    public int getCropWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "216977826") ? ((Integer) iSurgeon.surgeon$dispatch("216977826", new Object[]{this})).intValue() : (int) this.D.width();
    }

    public Info getInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1829305499") ? (Info) iSurgeon.surgeon$dispatch("-1829305499", new Object[]{this}) : new Info(this.F, this.D, this.f26856z, this.f26844n.name(), this.T, this.V, getTranslateX(), getTranslateY(), getScale());
    }

    public ImageView.ScaleType getNewScaleType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-605733937") ? (ImageView.ScaleType) iSurgeon.surgeon$dispatch("-605733937", new Object[]{this}) : this.f26844n;
    }

    public Bitmap getOriginalBitmap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1465237475") ? (Bitmap) iSurgeon.surgeon$dispatch("1465237475", new Object[]{this}) : this.R;
    }

    public float getScale() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-52784917")) {
            return ((Float) iSurgeon.surgeon$dispatch("-52784917", new Object[]{this})).floatValue();
        }
        float f12 = this.A;
        if (f12 <= 1.0f) {
            return 1.0f;
        }
        return f12;
    }

    public float getTranslateX() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "719496523") ? ((Float) iSurgeon.surgeon$dispatch("719496523", new Object[]{this})).floatValue() : this.F.left - this.D.left;
    }

    public float getTranslateY() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "719526314") ? ((Float) iSurgeon.surgeon$dispatch("719526314", new Object[]{this})).floatValue() : this.F.top - this.D.top;
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1286331845")) {
            iSurgeon.surgeon$dispatch("1286331845", new Object[]{this});
            return;
        }
        float fWidth = this.D.width();
        RectF rectF = this.F;
        float fWidth2 = fWidth / rectF.width();
        float fMin = Math.min(fWidth2, this.D.height() / rectF.height());
        this.A = fMin;
        PointF pointF = this.I;
        this.f26837g.postScale(fMin, fMin, pointF.x, pointF.y);
        c();
        i();
        if (fWidth2 > this.f26830c) {
            this.f26830c = fWidth2;
        }
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-674332581")) {
            iSurgeon.surgeon$dispatch("-674332581", new Object[]{this});
            return;
        }
        Drawable drawable = getDrawable();
        float fE = e(drawable);
        float fD = d(drawable);
        RectF rectF = this.E;
        rectF.set(0.0f, 0.0f, fE, fD);
        Matrix matrix = this.f26838h;
        Matrix matrix2 = this.f26836f;
        matrix2.set(matrix);
        matrix2.mapRect(rectF);
        this.A = 1.0f;
        this.B = 0;
        this.C = 0;
        this.f26837g.reset();
    }

    public void initBase() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-251398802")) {
            iSurgeon.surgeon$dispatch("-251398802", new Object[]{this});
        }
        if (this.f26846p && this.f26847q) {
            Matrix matrix = this.f26836f;
            matrix.reset();
            Matrix matrix2 = this.f26837g;
            matrix2.reset();
            this.f26851u = false;
            Drawable drawable = getDrawable();
            int width = getWidth();
            int height = getHeight();
            int iE = e(drawable);
            int iD = d(drawable);
            RectF rectF = this.E;
            float f12 = iE;
            float f13 = iD;
            rectF.set(0.0f, 0.0f, f12, f13);
            int i12 = (width - iE) / 2;
            int i13 = (height - iD) / 2;
            this.baseScale = Math.min(iE > width ? width / f12 : 1.0f, iD > height ? height / f13 : 1.0f);
            matrix.reset();
            matrix.postTranslate(i12, i13);
            float f14 = this.baseScale;
            PointF pointF = this.I;
            matrix.postScale(f14, f14, pointF.x, pointF.y);
            matrix.mapRect(rectF);
            PointF pointF2 = this.J;
            pointF2.set(pointF);
            this.K.set(pointF2);
            c();
            int i14 = a.f26857a[this.f26844n.ordinal()];
            RectF rectF2 = this.F;
            switch (i14) {
                case 1:
                    g();
                    break;
                case 2:
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (!InstrumentAPI.support(iSurgeon2, "952856506")) {
                        float fMax = Math.max(this.D.width() / rectF2.width(), this.D.height() / rectF2.height());
                        this.A = fMax;
                        matrix2.postScale(fMax, fMax, pointF.x, pointF.y);
                        c();
                        i();
                    } else {
                        iSurgeon2.surgeon$dispatch("952856506", new Object[]{this});
                    }
                    break;
                case 3:
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (!InstrumentAPI.support(iSurgeon3, "-657231474")) {
                        if (this.D.width() > rectF2.width()) {
                            g();
                        } else {
                            h();
                        }
                        float fWidth = this.D.width() / rectF2.width();
                        if (fWidth > this.f26830c) {
                            this.f26830c = fWidth;
                        }
                    } else {
                        iSurgeon3.surgeon$dispatch("-657231474", new Object[]{this});
                    }
                    break;
                case 4:
                    h();
                    break;
                case 5:
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (!InstrumentAPI.support(iSurgeon4, "-1945760658")) {
                        h();
                        float f15 = -rectF2.top;
                        matrix2.postTranslate(0.0f, f15);
                        c();
                        i();
                        this.C = (int) (this.C + f15);
                    } else {
                        iSurgeon4.surgeon$dispatch("-1945760658", new Object[]{this});
                    }
                    break;
                case 6:
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (!InstrumentAPI.support(iSurgeon5, "1379349525")) {
                        h();
                        float f16 = this.D.bottom - rectF2.bottom;
                        this.C = (int) (this.C + f16);
                        matrix2.postTranslate(0.0f, f16);
                        c();
                        i();
                    } else {
                        iSurgeon5.surgeon$dispatch("1379349525", new Object[]{this});
                    }
                    break;
                case 7:
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    if (!InstrumentAPI.support(iSurgeon6, "2001021497")) {
                        matrix2.postScale(this.D.width() / rectF2.width(), this.D.height() / rectF2.height(), pointF.x, pointF.y);
                        c();
                        i();
                    } else {
                        iSurgeon6.surgeon$dispatch("2001021497", new Object[]{this});
                    }
                    break;
            }
        }
    }

    public boolean isEditing() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "692490577") ? ((Boolean) iSurgeon.surgeon$dispatch("692490577", new Object[]{this})).booleanValue() : this.f26831c0;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0054  */
    /* JADX WARN: Code duplicated, block: B:21:0x006c  */
    public final void j(int i12, int i13) {
        int i14;
        float f12;
        float f13;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-863813989")) {
            iSurgeon.surgeon$dispatch("-863813989", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        float f14 = i12;
        float f15 = i13;
        int i15 = this.V;
        if (i15 == -1 || (i14 = this.T) == -1) {
            this.D.set(0.0f, 0.0f, f14, f15);
            initBase();
            return;
        }
        float f16 = (i14 * 1.0f) / i15;
        float f17 = (f14 * 1.0f) / f15;
        if (i13 > i12) {
            int i16 = this.W;
            int i17 = i16 * 2;
            f12 = ((f15 - (((i12 - i17) * 1.0f) / f16)) * 1.0f) / 2.0f;
            if (f16 >= 1.0f) {
                f13 = i16;
                f14 -= f13;
                f15 -= f12;
            } else if (f16 >= 1.0f) {
                f12 = 0.0f;
                f13 = 0.0f;
            } else if (f16 > f17) {
                f13 = i16;
                f14 -= f13;
                f15 -= f12;
            } else {
                f12 = i16;
                f15 -= f12;
                f13 = (f14 - ((i13 - i17) * f16)) / 2.0f;
                f14 -= f13;
            }
        } else {
            f12 = 0.0f;
            f13 = 0.0f;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-491159714")) {
            iSurgeon2.surgeon$dispatch("-491159714", new Object[]{this, Float.valueOf(f13), Float.valueOf(f12), Float.valueOf(f14), Float.valueOf(f15)});
            return;
        }
        RectF rectF = this.D;
        float f18 = rectF.left;
        float f19 = rectF.top;
        float f22 = f14;
        float f23 = rectF.right;
        float f24 = rectF.bottom;
        if (f23 == 0.0f || f24 == 0.0f || (f18 == f13 && f24 == f15 && f23 == f22 && f19 == f12)) {
            rectF.set(f13, f12, f22, f15);
            initBase();
            invalidate();
            return;
        }
        if (this.f26834d1 == null) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(400L);
            this.f26834d1 = duration;
            duration.setInterpolator(new DecelerateInterpolator());
        }
        this.f26834d1.removeAllUpdateListeners();
        this.f26834d1.removeAllListeners();
        this.f26834d1.addUpdateListener(new com.aliexpress.component.photopickerv2.widget.cropimage.a(this, f13, f18, f12, f19, f22, f23, f15, f24));
        this.f26834d1.addListener(new com.aliexpress.component.photopickerv2.widget.cropimage.b(this));
        this.f26834d1.start();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        int iWidth;
        int iHeight;
        int i12;
        int i13;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-690993671")) {
            iSurgeon.surgeon$dispatch("-690993671", new Object[]{this, canvas});
            return;
        }
        try {
            super.onDraw(canvas);
            if (this.f26831c0 && this.W0 && !this.X0) {
                if (this.V0) {
                    RectF rectF = this.F;
                    float f12 = rectF.left;
                    RectF rectF2 = this.D;
                    float f13 = rectF2.left;
                    int i14 = f12 > f13 ? (int) f12 : (int) f13;
                    float f14 = rectF.top;
                    float f15 = (int) f14;
                    float f16 = rectF2.top;
                    i12 = f15 > f16 ? (int) f14 : (int) f16;
                    float f17 = rectF.right;
                    float f18 = rectF2.right;
                    int i15 = f17 < f18 ? (int) f17 : (int) f18;
                    float f19 = rectF.bottom;
                    float f22 = rectF2.bottom;
                    iWidth = i15 - i14;
                    iHeight = (f19 < f22 ? (int) f19 : (int) f22) - i12;
                    i13 = i14;
                } else {
                    iWidth = (int) this.D.width();
                    iHeight = (int) this.D.height();
                    RectF rectF3 = this.D;
                    int i16 = (int) rectF3.left;
                    i12 = (int) rectF3.top;
                    i13 = i16;
                }
                int i17 = iHeight;
                int i18 = iWidth;
                float f23 = i13;
                float f24 = (i18 / 3.0f) + f23;
                float f25 = i12;
                float f26 = i12 + i17;
                canvas.drawLine(f24, f25, f24, f26, this.L);
                float f27 = ((i18 * 2) / 3.0f) + f23;
                canvas.drawLine(f27, f25, f27, f26, this.L);
                float f28 = (i17 / 3.0f) + f25;
                float f29 = i13 + i18;
                canvas.drawLine(f23, f28, f29, f28, this.L);
                float f32 = ((i17 * 2) / 3.0f) + f25;
                canvas.drawLine(f23, f32, f29, f32, this.L);
            }
            if (!this.Q || this.V <= 0 || this.T <= 0) {
                return;
            }
            Rect rect = this.T0;
            getDrawingRect(rect);
            Path path = this.U0;
            path.reset();
            if (this.X0) {
                RectF rectF4 = this.D;
                float fWidth = (rectF4.width() / 2.0f) + rectF4.left;
                RectF rectF5 = this.D;
                path.addCircle(fWidth, (rectF5.height() / 2.0f) + rectF5.top, this.D.width() / 2.0f, Path.Direction.CW);
                canvas2 = canvas;
            } else {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "144090470")) {
                    iSurgeon2.surgeon$dispatch("144090470", new Object[]{this, canvas});
                    canvas2 = canvas;
                } else {
                    int iDp = dp(30.0f);
                    RectF rectF6 = this.D;
                    float f33 = rectF6.left;
                    float fDp = rectF6.top + dp(1.0f);
                    float fWidth2 = this.D.width();
                    float fHeight = this.D.height() - dp(2.0f);
                    float f34 = iDp;
                    float f35 = f34 + f33;
                    canvas2 = canvas;
                    canvas2.drawLine(f33, fDp, f35, fDp, this.S0);
                    float f36 = fDp + f34;
                    canvas2.drawLine(f33, fDp, f33, f36, this.S0);
                    float f37 = fDp + fHeight;
                    float f38 = f37 - f34;
                    canvas2.drawLine(f33, f37, f33, f38, this.S0);
                    canvas2.drawLine(f33, f37, f35, f37, this.S0);
                    float f39 = f33 + fWidth2;
                    float f40 = f39 - f34;
                    canvas2.drawLine(f39, fDp, f40, fDp, this.S0);
                    canvas2.drawLine(f39, fDp, f39, f36, this.S0);
                    canvas2.drawLine(f39, f37, f40, f37, this.S0);
                    canvas2.drawLine(f39, f37, f39, f38, this.S0);
                }
                RectF rectF7 = this.D;
                this.U0.addRect(rectF7.left, rectF7.top, rectF7.right, rectF7.bottom, Path.Direction.CW);
            }
            canvas2.clipPath(path, Region.Op.DIFFERENCE);
            canvas2.drawRect(rect, this.R0);
            canvas2.drawPath(path, this.C0);
        } catch (Exception unused) {
            f26825e1 = (int) (((double) f26825e1) * 0.8d);
            setImageBitmap(this.R);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i12, int i13, int i14, int i15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-282680633")) {
            iSurgeon.surgeon$dispatch("-282680633", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
            return;
        }
        super.onSizeChanged(i12, i13, i14, i15);
        this.f26847q = true;
        this.I.set(i12 / 2.0f, i13 / 2.0f);
        j(i12, i13);
        setImageDrawable(getDrawable());
    }

    public void rotate(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1819613676")) {
            iSurgeon.surgeon$dispatch("1819613676", new Object[]{this, Float.valueOf(f12)});
            return;
        }
        this.f26856z += f12;
        RectF rectF = this.D;
        int iWidth = (int) ((rectF.width() / 2.0f) + rectF.left);
        RectF rectF2 = this.D;
        this.f26837g.postRotate(f12, iWidth, (int) ((rectF2.height() / 2.0f) + rectF2.top));
        c();
    }

    public void setBounceEnable(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "641989318")) {
            iSurgeon.surgeon$dispatch("641989318", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.Y0 = z12;
        }
    }

    public void setCanShowTouchLine(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2049569921")) {
            iSurgeon.surgeon$dispatch("2049569921", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.W0 = z12;
            invalidate();
        }
    }

    public void setCircle(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1395974165")) {
            iSurgeon.surgeon$dispatch("-1395974165", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.X0 = z12;
            invalidate();
        }
    }

    public void setCropMargin(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "732151464")) {
            iSurgeon.surgeon$dispatch("732151464", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.W = i12;
        }
    }

    public void setCropRatio(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "823356214")) {
            iSurgeon.surgeon$dispatch("823356214", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        this.T = i12;
        this.V = i13;
        ValueAnimator valueAnimator = this.f26834d1;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f26834d1.cancel();
        }
        if (i12 > 0 && i13 > 0) {
            this.f26844n = ImageView.ScaleType.CENTER_CROP;
            j(getWidth(), getHeight());
        } else {
            this.D.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f26844n = ImageView.ScaleType.CENTER_INSIDE;
            initBase();
            invalidate();
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1964797991")) {
            iSurgeon.surgeon$dispatch("1964797991", new Object[]{this, bitmap});
            return;
        }
        if (bitmap == null || bitmap.getWidth() == 0 || bitmap.getHeight() == 0) {
            return;
        }
        this.R = bitmap;
        if (f26825e1 == 0) {
            f26825e1 = Math.max(bitmap.getWidth(), bitmap.getHeight());
        }
        float width = ((bitmap.getWidth() * 1.0f) / bitmap.getHeight()) * 1.0f;
        int width2 = bitmap.getWidth();
        int i12 = f26825e1;
        if (width2 > i12) {
            bitmap = Bitmap.createScaledBitmap(bitmap, i12, (int) (i12 / width), false);
        }
        int height = bitmap.getHeight();
        int i13 = f26825e1;
        if (height > i13) {
            bitmap = Bitmap.createScaledBitmap(bitmap, (int) (i13 * width), i13, false);
        }
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1052988164")) {
            iSurgeon.surgeon$dispatch("-1052988164", new Object[]{this, drawable});
            return;
        }
        super.setImageDrawable(drawable);
        if (drawable == null) {
            this.f26846p = false;
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1482407464")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1482407464", new Object[]{this, drawable})).booleanValue();
        } else {
            zBooleanValue = (drawable.getIntrinsicHeight() > 0 && drawable.getIntrinsicWidth() > 0) || (drawable.getMinimumWidth() > 0 && drawable.getMinimumHeight() > 0) || (drawable.getBounds().width() > 0 && drawable.getBounds().height() > 0);
        }
        if (zBooleanValue) {
            this.f26846p = true;
            if (this.R == null) {
                if (drawable instanceof BitmapDrawable) {
                    this.R = ((BitmapDrawable) drawable).getBitmap();
                } else if (drawable instanceof AnimationDrawable) {
                    Drawable frame = ((AnimationDrawable) drawable).getFrame(0);
                    if (frame instanceof BitmapDrawable) {
                        this.R = ((BitmapDrawable) frame).getBitmap();
                    }
                }
            }
            Info info = this.S;
            if (info == null) {
                initBase();
                return;
            }
            this.f26844n = info.getScaleType();
            Info info2 = this.S;
            this.D = info2.mWidgetRect;
            this.T = (int) info2.mCropX;
            this.V = (int) info2.mCropY;
            initBase();
            post(new b());
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i12) {
        Drawable drawable;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1659264101")) {
            iSurgeon.surgeon$dispatch("-1659264101", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        try {
            drawable = getResources().getDrawable(i12);
        } catch (Exception unused) {
            drawable = null;
        }
        setImageDrawable(drawable);
    }

    public void setMaxScale(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1142962099")) {
            iSurgeon.surgeon$dispatch("-1142962099", new Object[]{this, Float.valueOf(f12)});
        } else {
            this.f26830c = f12;
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-418742523")) {
            iSurgeon.surgeon$dispatch("-418742523", new Object[]{this, onClickListener});
        } else {
            super.setOnClickListener(onClickListener);
            this.f26843m = onClickListener;
        }
    }

    public void setOnImageLoadListener(k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-406450753")) {
            iSurgeon.surgeon$dispatch("-406450753", new Object[]{this, kVar});
        }
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "742295685")) {
            iSurgeon.surgeon$dispatch("742295685", new Object[]{this, onLongClickListener});
        } else {
            this.P = onLongClickListener;
        }
    }

    public void setRestoreInfo(Info info) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-588952677")) {
            iSurgeon.surgeon$dispatch("-588952677", new Object[]{this, info});
        } else {
            this.S = info;
        }
    }

    public void setRotateEnable(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1012353575")) {
            iSurgeon.surgeon$dispatch("-1012353575", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f26850t = z12;
        }
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1103526329")) {
            iSurgeon.surgeon$dispatch("-1103526329", new Object[]{this, scaleType});
        } else {
            if (scaleType == ImageView.ScaleType.MATRIX || scaleType == this.f26844n) {
                return;
            }
            this.f26844n = scaleType;
            initBase();
        }
    }

    public void setShowCropRect(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "324204620")) {
            iSurgeon.surgeon$dispatch("324204620", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.Q = z12;
            invalidate();
        }
    }

    public void setShowImageRectLine(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1432867545")) {
            iSurgeon.surgeon$dispatch("1432867545", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.V0 = z12;
            invalidate();
        }
    }

    public CropImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26833d = 0;
        this.f26835e = 0;
        this.f26836f = new Matrix();
        this.f26837g = new Matrix();
        this.f26838h = new Matrix();
        this.f26839i = new Matrix();
        this.f26844n = ImageView.ScaleType.CENTER_INSIDE;
        this.f26849s = false;
        this.f26850t = false;
        this.A = 1.0f;
        this.D = new RectF();
        this.E = new RectF();
        this.F = new RectF();
        this.G = new RectF();
        this.H = new RectF();
        this.I = new PointF();
        this.J = new PointF();
        this.K = new PointF();
        this.M = new j();
        this.Q = true;
        this.T = -1;
        this.V = -1;
        this.W = 0;
        this.f26831c0 = false;
        this.T0 = new Rect();
        this.U0 = new Path();
        this.V0 = false;
        this.W0 = true;
        this.X0 = false;
        this.Y0 = true;
        this.Z0 = new c();
        this.f26827a1 = new d();
        this.f26829b1 = new e();
        this.f26832c1 = new f();
        f();
    }

    public CropImageView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f26833d = 0;
        this.f26835e = 0;
        this.f26836f = new Matrix();
        this.f26837g = new Matrix();
        this.f26838h = new Matrix();
        this.f26839i = new Matrix();
        this.f26844n = ImageView.ScaleType.CENTER_INSIDE;
        this.f26849s = false;
        this.f26850t = false;
        this.A = 1.0f;
        this.D = new RectF();
        this.E = new RectF();
        this.F = new RectF();
        this.G = new RectF();
        this.H = new RectF();
        this.I = new PointF();
        this.J = new PointF();
        this.K = new PointF();
        this.M = new j();
        this.Q = true;
        this.T = -1;
        this.V = -1;
        this.W = 0;
        this.f26831c0 = false;
        this.T0 = new Rect();
        this.U0 = new Path();
        this.V0 = false;
        this.W0 = true;
        this.X0 = false;
        this.Y0 = true;
        this.Z0 = new c();
        this.f26827a1 = new d();
        this.f26829b1 = new e();
        this.f26832c1 = new f();
        f();
    }
}
