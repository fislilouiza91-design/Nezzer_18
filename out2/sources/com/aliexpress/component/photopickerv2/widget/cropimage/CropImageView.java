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
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SuppressLint({"AppCompatCustomView"})
public class CropImageView extends ImageView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static int e1;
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
    public int a;
    public final d a1;
    public int b;
    public final e b1;
    float baseScale;
    public float c;
    public boolean c0;
    public final f c1;
    public int d;
    public ValueAnimator d1;
    public int e;
    public final Matrix f;
    public final Matrix g;
    public final Matrix h;
    public final Matrix i;
    public com.aliexpress.component.photopickerv2.widget.cropimage.c j;
    public GestureDetector k;
    public ScaleGestureDetector l;
    public View.OnClickListener m;
    public ImageView.ScaleType n;
    public boolean o;
    k onImageLoadListener;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public float y;
    public float z;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ImageView.ScaleType.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ImageView.ScaleType.FIT_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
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

        public final void a(float f, float f2, float f3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2001276871")) {
                iSurgeon.surgeon$dispatch("-2001276871", new Object[]{this, Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3)});
                return;
            }
            CropImageView cropImageView = CropImageView.this;
            cropImageView.y += f;
            if (cropImageView.v) {
                cropImageView.z += f;
                cropImageView.g.postRotate(f, f2, f3);
            } else if (Math.abs(cropImageView.y) >= cropImageView.a) {
                cropImageView.v = true;
                cropImageView.y = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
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
            if (cropImageView.A > cropImageView.c) {
                return true;
            }
            cropImageView.A *= scaleFactor;
            cropImageView.J.set(scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
            cropImageView.g.postScale(scaleFactor, scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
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
            if (cropImageView.m != null) {
                cropImageView.m.onClick(cropImageView);
            }
        }
    }

    public class f extends GestureDetector.SimpleOnGestureListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public f() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTap(MotionEvent motionEvent) {
            float f;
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
            float f2 = 1.0f;
            if (cropImageView.A > 1.0f) {
                f = cropImageView.A;
            } else {
                float f3 = cropImageView.A;
                f2 = cropImageView.c;
                cropImageView.J.set(motionEvent.getX(), motionEvent.getY());
                f = f3;
            }
            cropImageView.i.reset();
            cropImageView.i.postTranslate(-cropImageView.E.left, -cropImageView.E.top);
            cropImageView.i.postTranslate(cropImageView.K.x, cropImageView.K.y);
            cropImageView.i.postTranslate((-cropImageView.E.width()) / 2.0f, (-cropImageView.E.height()) / 2.0f);
            cropImageView.i.postRotate(cropImageView.z, cropImageView.K.x, cropImageView.K.y);
            cropImageView.i.postScale(f2, f2, cropImageView.J.x, cropImageView.J.y);
            cropImageView.i.postTranslate(cropImageView.B, cropImageView.C);
            cropImageView.i.mapRect(cropImageView.G, cropImageView.E);
            cropImageView.b(cropImageView.G);
            cropImageView.u = true ^ cropImageView.u;
            cropImageView.M.g(f, f2);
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
            cropImageView.r = false;
            cropImageView.o = false;
            cropImageView.v = false;
            cropImageView.removeCallbacks(cropImageView.b1);
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1712685891")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1712685891", new Object[]{this, motionEvent, motionEvent2, Float.valueOf(f), Float.valueOf(f2)})).booleanValue();
            }
            CropImageView cropImageView = CropImageView.this;
            if (cropImageView.o || ((!cropImageView.w && !cropImageView.x) || cropImageView.M.a)) {
                return false;
            }
            float f3 = (((float) Math.round(cropImageView.F.left)) >= cropImageView.D.left || ((float) Math.round(cropImageView.F.right)) <= cropImageView.D.right) ? CommonSearchBar.STYLE_ALPHA_TRANSPARENT : f;
            float f4 = (((float) Math.round(cropImageView.F.top)) >= cropImageView.D.top || ((float) Math.round(cropImageView.F.bottom)) <= cropImageView.D.bottom) ? CommonSearchBar.STYLE_ALPHA_TRANSPARENT : f2;
            if (cropImageView.v || cropImageView.z % 90.0f != CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                float f5 = ((int) (cropImageView.z / 90.0f)) * 90;
                float f6 = cropImageView.z % 90.0f;
                if (f6 > 45.0f) {
                    f5 += 90.0f;
                } else if (f6 < -45.0f) {
                    f5 -= 90.0f;
                }
                cropImageView.M.e((int) cropImageView.z, (int) f5);
                cropImageView.z = f5;
            }
            cropImageView.M.d(f3, f4);
            return super.onFling(motionEvent, motionEvent2, f, f2);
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
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1919924160")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1919924160", new Object[]{this, motionEvent, motionEvent2, Float.valueOf(f), Float.valueOf(f2)})).booleanValue();
            }
            CropImageView cropImageView = CropImageView.this;
            if (cropImageView.M.a) {
                cropImageView.M.c();
            }
            if (cropImageView.canScrollHorizontallySelf(f)) {
                if (f < CommonSearchBar.STYLE_ALPHA_TRANSPARENT && cropImageView.F.left - f > cropImageView.D.left) {
                    f = cropImageView.F.left;
                }
                if (f > CommonSearchBar.STYLE_ALPHA_TRANSPARENT && cropImageView.F.right - f < cropImageView.D.right) {
                    f = cropImageView.F.right - cropImageView.D.right;
                }
                cropImageView.g.postTranslate(-f, CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                cropImageView.B = (int) (cropImageView.B - f);
            } else if (cropImageView.w || cropImageView.o || cropImageView.r || !cropImageView.Y0) {
                CropImageView.access$2200(cropImageView);
                if (!cropImageView.o || !cropImageView.Y0) {
                    if (f < CommonSearchBar.STYLE_ALPHA_TRANSPARENT && cropImageView.F.left - f > cropImageView.H.left) {
                        f = CropImageView.access$2400(cropImageView, cropImageView.F.left - cropImageView.H.left, f);
                    }
                    if (f > CommonSearchBar.STYLE_ALPHA_TRANSPARENT && cropImageView.F.right - f < cropImageView.H.right) {
                        f = CropImageView.access$2400(cropImageView, cropImageView.F.right - cropImageView.H.right, f);
                    }
                }
                cropImageView.B = (int) (cropImageView.B - f);
                cropImageView.g.postTranslate(-f, CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                cropImageView.r = true;
            }
            if (cropImageView.canScrollVerticallySelf(f2)) {
                if (f2 < CommonSearchBar.STYLE_ALPHA_TRANSPARENT && cropImageView.F.top - f2 > cropImageView.D.top) {
                    f2 = cropImageView.F.top;
                }
                if (f2 > CommonSearchBar.STYLE_ALPHA_TRANSPARENT && cropImageView.F.bottom - f2 < cropImageView.D.bottom) {
                    f2 = cropImageView.F.bottom - cropImageView.D.bottom;
                }
                cropImageView.g.postTranslate(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, -f2);
                cropImageView.C = (int) (cropImageView.C - f2);
            } else if (cropImageView.x || cropImageView.r || cropImageView.o || !cropImageView.Y0) {
                CropImageView.access$2200(cropImageView);
                if (!cropImageView.o || !cropImageView.Y0) {
                    if (f2 < CommonSearchBar.STYLE_ALPHA_TRANSPARENT && cropImageView.F.top - f2 > cropImageView.H.top) {
                        f2 = CropImageView.access$2600(cropImageView, cropImageView.F.top - cropImageView.H.top, f2);
                    }
                    if (f2 > CommonSearchBar.STYLE_ALPHA_TRANSPARENT && cropImageView.F.bottom - f2 < cropImageView.H.bottom) {
                        f2 = CropImageView.access$2600(cropImageView, cropImageView.F.bottom - cropImageView.H.bottom, f2);
                    }
                }
                cropImageView.g.postTranslate(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, -f2);
                cropImageView.C = (int) (cropImageView.C - f2);
                cropImageView.r = true;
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
            cropImageView.postDelayed(cropImageView.b1, 250L);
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
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;

        public h(int i, int i2, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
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
            int i = this.a;
            int i2 = this.b;
            layoutParams.width = (int) (((i - i2) * fFloatValue) + i2);
            int i3 = this.c;
            int i4 = this.d;
            layoutParams.height = (int) (((i3 - i4) * fFloatValue) + i4);
            cropImageView.setLayoutParams(layoutParams);
            cropImageView.setImageDrawable(cropImageView.getDrawable());
        }
    }

    public class i implements Interpolator {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public DecelerateInterpolator a;

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "96738322")) {
                return ((Float) iSurgeon.surgeon$dispatch("96738322", new Object[]{this, Float.valueOf(f)})).floatValue();
            }
            DecelerateInterpolator decelerateInterpolator = this.a;
            return decelerateInterpolator != null ? decelerateInterpolator.getInterpolation(f) : f;
        }
    }

    public class j implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public boolean a;
        public final OverScroller b;
        public final OverScroller c;
        public final Scroller d;
        public final Scroller e;
        public final Scroller f;
        public int g;
        public int h;
        public int i;
        public int j;

        public j() {
            new RectF();
            i iVar = new i();
            iVar.a = new DecelerateInterpolator();
            Context context = CropImageView.this.getContext();
            this.b = new OverScroller(context, iVar);
            this.d = new Scroller(context, iVar);
            this.c = new OverScroller(context, iVar);
            this.e = new Scroller(context, iVar);
            this.f = new Scroller(context, iVar);
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "684172676")) {
                iSurgeon.surgeon$dispatch("684172676", new Object[]{this});
                return;
            }
            CropImageView cropImageView = CropImageView.this;
            cropImageView.g.reset();
            cropImageView.g.postTranslate(-cropImageView.E.left, -cropImageView.E.top);
            cropImageView.g.postTranslate(cropImageView.K.x, cropImageView.K.y);
            cropImageView.g.postTranslate((-cropImageView.E.width()) / 2.0f, (-cropImageView.E.height()) / 2.0f);
            cropImageView.g.postRotate(cropImageView.z, cropImageView.K.x, cropImageView.K.y);
            cropImageView.g.postScale(cropImageView.A, cropImageView.A, cropImageView.J.x, cropImageView.J.y);
            cropImageView.g.postTranslate(cropImageView.B, cropImageView.C);
            cropImageView.c();
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-999034911")) {
                iSurgeon.surgeon$dispatch("-999034911", new Object[]{this});
                return;
            }
            this.a = true;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1970017746")) {
                iSurgeon2.surgeon$dispatch("-1970017746", new Object[]{this});
            } else if (this.a) {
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
            this.b.abortAnimation();
            this.d.abortAnimation();
            this.c.abortAnimation();
            this.f.abortAnimation();
            this.a = false;
        }

        public final void d(float f, float f2) {
            int i;
            int i2;
            int i3;
            int i4;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-135754419")) {
                iSurgeon.surgeon$dispatch("-135754419", new Object[]{this, Float.valueOf(f), Float.valueOf(f2)});
                return;
            }
            this.g = f < CommonSearchBar.STYLE_ALPHA_TRANSPARENT ? Integer.MAX_VALUE : 0;
            CropImageView cropImageView = CropImageView.this;
            RectF rectF = cropImageView.F;
            int iAbs = (int) (f > CommonSearchBar.STYLE_ALPHA_TRANSPARENT ? Math.abs(rectF.left) : rectF.right - cropImageView.D.right);
            if (f < CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                iAbs = Integer.MAX_VALUE - iAbs;
            }
            int i5 = f < CommonSearchBar.STYLE_ALPHA_TRANSPARENT ? iAbs : 0;
            int i6 = f < CommonSearchBar.STYLE_ALPHA_TRANSPARENT ? Integer.MAX_VALUE : iAbs;
            if (f < CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                iAbs = Integer.MAX_VALUE - i5;
            }
            this.h = f2 < CommonSearchBar.STYLE_ALPHA_TRANSPARENT ? Integer.MAX_VALUE : 0;
            RectF rectF2 = cropImageView.F;
            int iAbs2 = (int) (f2 > CommonSearchBar.STYLE_ALPHA_TRANSPARENT ? Math.abs(rectF2.top - cropImageView.D.top) : rectF2.bottom - cropImageView.D.bottom);
            if (f2 < CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                iAbs2 = Integer.MAX_VALUE - iAbs2;
            }
            int i7 = f2 < CommonSearchBar.STYLE_ALPHA_TRANSPARENT ? iAbs2 : 0;
            int i8 = f2 < CommonSearchBar.STYLE_ALPHA_TRANSPARENT ? Integer.MAX_VALUE : iAbs2;
            if (f2 < CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                iAbs2 = Integer.MAX_VALUE - i7;
            }
            if (f == CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                i = 0;
                i2 = 0;
            } else {
                i = i5;
                i2 = i6;
            }
            if (f2 == CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                i3 = 0;
                i4 = 0;
            } else {
                i3 = i7;
                i4 = i8;
            }
            this.c.fling(this.g, this.h, (int) f, (int) f2, i, i2, i3, i4, Math.abs(iAbs) < cropImageView.d * 2 ? 0 : cropImageView.d, Math.abs(iAbs2) < cropImageView.d * 2 ? 0 : cropImageView.d);
        }

        public final void e(int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "191036838")) {
                iSurgeon.surgeon$dispatch("191036838", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            } else {
                this.f.startScroll(i, 0, i2 - i, 0, CropImageView.this.b);
            }
        }

        public final void f(int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1627204125")) {
                iSurgeon.surgeon$dispatch("1627204125", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            } else {
                this.f.startScroll(i, 0, i2 - i, 0, i3);
            }
        }

        public final void g(float f, float f2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2096879135")) {
                iSurgeon.surgeon$dispatch("2096879135", new Object[]{this, Float.valueOf(f), Float.valueOf(f2)});
            } else {
                this.d.startScroll((int) (f * 10000.0f), 0, (int) ((f2 - f) * 10000.0f), 0, CropImageView.this.b);
            }
        }

        public final void h(int i, int i2, int i3, int i4) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "758754459")) {
                iSurgeon.surgeon$dispatch("758754459", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
                return;
            }
            this.i = 0;
            this.j = 0;
            this.b.startScroll(i, i2, i3, i4, CropImageView.this.b);
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z;
            boolean z2 = false;
            boolean z3 = true;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1647544472")) {
                iSurgeon.surgeon$dispatch("1647544472", new Object[]{this});
                return;
            }
            if (this.a) {
                Scroller scroller = this.d;
                boolean zComputeScrollOffset = scroller.computeScrollOffset();
                CropImageView cropImageView = CropImageView.this;
                if (zComputeScrollOffset) {
                    cropImageView.A = scroller.getCurrX() / 10000.0f;
                    z = false;
                } else {
                    z = true;
                }
                OverScroller overScroller = this.b;
                if (overScroller.computeScrollOffset()) {
                    int currX = overScroller.getCurrX() - this.i;
                    int currY = overScroller.getCurrY() - this.j;
                    cropImageView.B += currX;
                    cropImageView.C += currY;
                    this.i = overScroller.getCurrX();
                    this.j = overScroller.getCurrY();
                    z = false;
                }
                OverScroller overScroller2 = this.c;
                if (overScroller2.computeScrollOffset()) {
                    int currX2 = overScroller2.getCurrX() - this.g;
                    int currY2 = overScroller2.getCurrY() - this.h;
                    this.g = overScroller2.getCurrX();
                    this.h = overScroller2.getCurrY();
                    cropImageView.B += currX2;
                    cropImageView.C += currY2;
                    z = false;
                }
                Scroller scroller2 = this.f;
                if (scroller2.computeScrollOffset()) {
                    cropImageView.z = scroller2.getCurrX();
                    z = false;
                }
                Scroller scroller3 = this.e;
                if (scroller3.computeScrollOffset() || cropImageView.N != null) {
                    scroller3.getCurrX();
                    scroller3.getCurrY();
                    Matrix unused = cropImageView.i;
                    float f = cropImageView.F.left;
                    float f2 = cropImageView.F.right;
                    throw null;
                }
                if (z) {
                    this.a = false;
                    if (cropImageView.T > 0 && cropImageView.V > 0) {
                        return;
                    }
                    if (cropImageView.w) {
                        if (cropImageView.F.left > CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                            cropImageView.B = (int) (cropImageView.B - cropImageView.D.left);
                        } else if (cropImageView.F.right < cropImageView.D.width()) {
                            cropImageView.B -= (int) (cropImageView.D.width() - cropImageView.F.right);
                        }
                        z2 = true;
                    }
                    if (!cropImageView.x) {
                        z3 = z2;
                    } else if (cropImageView.F.top > CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                        cropImageView.C = (int) (cropImageView.C - cropImageView.D.top);
                    } else if (cropImageView.F.bottom < cropImageView.D.height()) {
                        cropImageView.C -= (int) (cropImageView.D.height() - cropImageView.F.bottom);
                    }
                    if (z3) {
                        a();
                    }
                    cropImageView.invalidate();
                } else {
                    a();
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1970017746")) {
                        iSurgeon2.surgeon$dispatch("-1970017746", new Object[]{this});
                    } else if (this.a) {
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
        this.d = 0;
        this.e = 0;
        this.f = new Matrix();
        this.g = new Matrix();
        this.h = new Matrix();
        this.i = new Matrix();
        this.n = ImageView.ScaleType.CENTER_INSIDE;
        this.s = false;
        this.t = false;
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
        this.c0 = false;
        this.T0 = new Rect();
        this.U0 = new Path();
        this.V0 = false;
        this.W0 = true;
        this.X0 = false;
        this.Y0 = true;
        this.Z0 = new c();
        this.a1 = new d();
        this.b1 = new e();
        this.c1 = new f();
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
        Matrix matrix = cropImageView.g;
        matrix.postRotate(-cropImageView.z, pointF.x, pointF.y);
        RectF rectF4 = cropImageView.E;
        matrix.mapRect(rectF3, rectF4);
        float fWidth2 = info.mImgRect.width() / rectF4.width();
        float fHeight2 = info.mImgRect.height() / rectF4.height();
        if (fWidth2 <= fHeight2) {
            fWidth2 = fHeight2;
        }
        matrix.postRotate(cropImageView.z, pointF.x, pointF.y);
        matrix.mapRect(rectF3, rectF4);
        cropImageView.z %= 360.0f;
        int i2 = (int) (fWidth - pointF.x);
        int i3 = (int) (fHeight - pointF.y);
        j jVar = cropImageView.M;
        jVar.h(0, 0, i2, i3);
        jVar.g(cropImageView.A, fWidth2);
        jVar.f((int) cropImageView.z, (int) info.mDegrees, (cropImageView.b * 2) / 3);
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
        if (cropImageView.r) {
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
        float f2 = rectF.left;
        float f3 = rectF2.left;
        if (f2 <= f3) {
            f2 = f3;
        }
        float f4 = rectF.right;
        float f5 = rectF2.right;
        if (f4 >= f5) {
            f4 = f5;
        }
        if (f2 > f4) {
            rectF3.set(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
            return;
        }
        float f6 = rectF.top;
        float f7 = rectF2.top;
        if (f6 <= f7) {
            f6 = f7;
        }
        float f8 = rectF.bottom;
        float f9 = rectF2.bottom;
        if (f8 >= f9) {
            f8 = f9;
        }
        if (f6 > f8) {
            rectF3.set(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
        } else {
            rectF3.set(f2, f6, f4, f8);
        }
    }

    public static float access$2400(CropImageView cropImageView, float f2, float f3) {
        cropImageView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1945708784") ? ((Float) iSurgeon.surgeon$dispatch("-1945708784", new Object[]{cropImageView, Float.valueOf(f2), Float.valueOf(f3)})).floatValue() : (Math.abs(Math.abs(f2) - cropImageView.e) / cropImageView.e) * f3;
    }

    public static float access$2600(CropImageView cropImageView, float f2, float f3) {
        cropImageView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1917079633") ? ((Float) iSurgeon.surgeon$dispatch("-1917079633", new Object[]{cropImageView, Float.valueOf(f2), Float.valueOf(f3)})).floatValue() : (Math.abs(Math.abs(f2) - cropImageView.e) / cropImageView.e) * f3;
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

    public final Bitmap a(Bitmap bitmap, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1652470503")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("1652470503", new Object[]{this, bitmap, Integer.valueOf(i2)});
        }
        int width = bitmap.getWidth();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        if (i2 != 0) {
            paint.setColor(i2);
        }
        float f2 = width / 2;
        canvas.drawCircle(f2, f2, f2, paint);
        if (i2 == 0) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        } else {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        }
        canvas.drawBitmap(bitmap, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, paint);
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a6  */
    public final void b(RectF rectF) {
        float f2;
        float f3;
        float f4;
        int i2;
        float f5;
        float f6;
        boolean zBooleanValue;
        boolean zBooleanValue2 = true;
        int i3 = 0;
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
                i2 = 0;
            } else if (this.T <= 0 || this.V <= 0) {
                i2 = -((int) (((this.D.width() - rectF.width()) / 2.0f) - rectF.left));
            } else {
                f2 = rectF.left;
                f3 = this.D.left;
                f4 = f2 - f3;
                i2 = (int) f4;
            }
        } else {
            float f7 = rectF.left;
            RectF rectF2 = this.D;
            float f8 = rectF2.left;
            if (f7 > f8) {
                f4 = f7 - f8;
            } else {
                f2 = rectF.right;
                f3 = rectF2.right;
                if (f2 < f3) {
                    f4 = f2 - f3;
                } else {
                    i2 = 0;
                }
            }
            i2 = (int) f4;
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
                    i3 = -((int) (((this.D.height() - rectF.height()) / 2.0f) - rectF.top));
                } else {
                    f5 = rectF.top;
                    f6 = this.D.top;
                    i3 = (int) (f5 - f6);
                }
            }
        } else {
            float f9 = rectF.top;
            RectF rectF3 = this.D;
            float f11 = rectF3.top;
            if (f9 > f11) {
                i3 = (int) (f9 - f11);
            } else {
                f5 = rectF.bottom;
                f6 = rectF3.bottom;
                if (f5 < f6) {
                    i3 = (int) (f5 - f6);
                }
            }
        }
        if (i2 == 0 && i3 == 0) {
            return;
        }
        j jVar = this.M;
        if (!jVar.c.isFinished()) {
            jVar.c.abortAnimation();
        }
        jVar.h(this.B, this.C, -i2, -i3);
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-813381866")) {
            iSurgeon.surgeon$dispatch("-813381866", new Object[]{this});
            return;
        }
        Matrix matrix = this.f;
        Matrix matrix2 = this.h;
        matrix2.set(matrix);
        Matrix matrix3 = this.g;
        matrix2.postConcat(matrix3);
        setImageMatrix(matrix2);
        RectF rectF = this.E;
        RectF rectF2 = this.F;
        matrix3.mapRect(rectF2, rectF);
        this.w = rectF2.width() >= this.D.width();
        this.x = rectF2.height() >= this.D.height();
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "597684058")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("597684058", new Object[]{this, Integer.valueOf(i2)})).booleanValue();
        }
        if (!this.s) {
            return super.canScrollHorizontally(i2);
        }
        if (this.o) {
            return true;
        }
        return canScrollHorizontallySelf(i2);
    }

    public boolean canScrollHorizontallySelf(float f2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "404143491")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("404143491", new Object[]{this, Float.valueOf(f2)})).booleanValue();
        }
        RectF rectF = this.F;
        if (rectF.width() <= this.D.width()) {
            return false;
        }
        if (f2 >= CommonSearchBar.STYLE_ALPHA_TRANSPARENT || Math.round(rectF.left) - f2 < this.D.left) {
            return f2 <= CommonSearchBar.STYLE_ALPHA_TRANSPARENT || ((float) Math.round(rectF.right)) - f2 > this.D.right;
        }
        return false;
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "368137964")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("368137964", new Object[]{this, Integer.valueOf(i2)})).booleanValue();
        }
        if (!this.s) {
            return super.canScrollVertically(i2);
        }
        if (this.o) {
            return true;
        }
        return canScrollVerticallySelf(i2);
    }

    public boolean canScrollVerticallySelf(float f2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "761662485")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("761662485", new Object[]{this, Float.valueOf(f2)})).booleanValue();
        }
        RectF rectF = this.F;
        if (rectF.height() <= this.D.height()) {
            return false;
        }
        if (f2 >= CommonSearchBar.STYLE_ALPHA_TRANSPARENT || Math.round(rectF.top) - f2 < this.D.top) {
            return f2 <= CommonSearchBar.STYLE_ALPHA_TRANSPARENT || ((float) Math.round(rectF.bottom)) - f2 > this.D.bottom;
        }
        return false;
    }

    public void changeSize(boolean z, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1742519210")) {
            iSurgeon.surgeon$dispatch("-1742519210", new Object[]{this, Boolean.valueOf(z), Integer.valueOf(i2), Integer.valueOf(i3)});
            return;
        }
        if (!z) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.width = i2;
            layoutParams.height = i3;
            setLayoutParams(layoutParams);
            return;
        }
        int width = getWidth();
        int height = getHeight();
        ValueAnimator duration = ValueAnimator.ofFloat(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 1.0f).setDuration(200L);
        duration.setInterpolator(new DecelerateInterpolator());
        duration.addUpdateListener(new h(i2, width, i3, height));
        duration.start();
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1265800365")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1265800365", new Object[]{this, motionEvent})).booleanValue();
        }
        if (!this.s) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (motionEvent.getPointerCount() >= 2) {
            this.o = true;
        }
        this.k.onTouchEvent(motionEvent);
        if (this.t) {
            this.j.b(motionEvent);
        }
        this.l.onTouchEvent(motionEvent);
        if (actionMasked == 0) {
            this.c0 = true;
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
            if (!jVar.a) {
                if (this.v || this.z % 90.0f != CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                    float f2 = this.z;
                    float f3 = ((int) (f2 / 90.0f)) * 90;
                    float f4 = f2 % 90.0f;
                    if (f4 > 45.0f) {
                        f3 += 90.0f;
                    } else if (f4 < -45.0f) {
                        f3 -= 90.0f;
                    }
                    jVar.e((int) f2, (int) f3);
                    this.z = f3;
                }
                if (this.Y0) {
                    RectF rectF = this.F;
                    float fWidth = (rectF.width() / 2.0f) + (rectF.left * 1.0f);
                    float fHeight = (rectF.height() / 2.0f) + (rectF.top * 1.0f);
                    this.K.set(fWidth, fHeight);
                    float f5 = this.A;
                    if (f5 < 1.0f) {
                        jVar.g(f5, 1.0f);
                        this.A = 1.0f;
                    } else {
                        float f6 = this.c;
                        if (f5 > f6) {
                            jVar.g(f5, f6);
                            this.A = this.c;
                        }
                    }
                    PointF pointF = this.J;
                    pointF.set(fWidth, fHeight);
                    this.B = 0;
                    this.C = 0;
                    Matrix matrix = this.i;
                    matrix.reset();
                    RectF rectF2 = this.E;
                    matrix.postTranslate(-rectF2.left, -rectF2.top);
                    matrix.postTranslate(fWidth - (rectF2.width() / 2.0f), fHeight - (rectF2.height() / 2.0f));
                    float f7 = this.A;
                    matrix.postScale(f7, f7, pointF.x, pointF.y);
                    matrix.postRotate(this.z, fWidth, fHeight);
                    RectF rectF3 = this.G;
                    matrix.mapRect(rectF3, rectF2);
                    b(rectF3);
                    jVar.b();
                }
            }
        }
        this.c0 = false;
        invalidate();
        return true;
    }

    public int dp(float f2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-932525168") ? ((Integer) iSurgeon.surgeon$dispatch("-932525168", new Object[]{this, Float.valueOf(f2)})).intValue() : (int) (((double) (f2 * getContext().getResources().getDisplayMetrics().density)) + 0.5d);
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
            this.s = true;
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1303181055")) {
            iSurgeon.surgeon$dispatch("1303181055", new Object[]{this});
            return;
        }
        super.setScaleType(ImageView.ScaleType.MATRIX);
        if (this.n == null) {
            this.n = ImageView.ScaleType.CENTER_CROP;
        }
        com.aliexpress.component.photopickerv2.widget.cropimage.c cVar = new com.aliexpress.component.photopickerv2.widget.cropimage.c();
        cVar.a = this.Z0;
        this.j = cVar;
        this.k = new GestureDetector(getContext(), this.c1);
        this.l = new ScaleGestureDetector(getContext(), this.a1);
        float f2 = getResources().getDisplayMetrics().density;
        this.d = (int) (30.0f * f2);
        this.e = (int) (f2 * 140.0f);
        this.a = 35;
        this.b = 340;
        this.c = 2.5f;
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
        this.g.postScale(1.0f, 1.0f, pointF.x, pointF.y);
        c();
        i();
    }

    public Bitmap generateCropBitmap() {
        float f2;
        float f3;
        float f4;
        float f5;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1740291399")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("-1740291399", new Object[]{this});
        }
        if (this.R == null) {
            return null;
        }
        float fAbs = Math.abs(getTranslateX());
        float fAbs2 = Math.abs(getTranslateY());
        float f6 = this.A;
        float width = this.R.getWidth();
        float height = this.R.getHeight();
        float f7 = (width * 1.0f) / (height * 1.0f);
        float fWidth = this.D.width();
        float fHeight = this.D.height();
        float f8 = (fWidth * 1.0f) / (fHeight * 1.0f);
        if (f7 < f8) {
            f5 = width / f6;
            f4 = f5 / f8;
            float f9 = fWidth * f6 * 1.0f;
            f2 = (fAbs * width) / f9;
            f3 = (fAbs2 * width) / f9;
        } else {
            float f11 = height / f6;
            float f12 = fHeight * f6 * 1.0f;
            f2 = (fAbs * height) / f12;
            f3 = (fAbs2 * height) / f12;
            f4 = f11;
            f5 = f8 * f11;
        }
        if (f2 + f5 > width) {
            f2 = width - f5;
            if (f2 < CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                f2 = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
            }
        }
        if (f3 + f4 > height) {
            f3 = height - f4;
            if (f3 < CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                f3 = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
            }
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.R, (int) f2, (int) f3, (int) f5, (int) f4);
            return this.X0 ? a(bitmapCreateBitmap, 0) : bitmapCreateBitmap;
        } catch (Exception unused) {
            return generateCropBitmapFromView(AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR);
        }
    }

    public Bitmap generateCropBitmapFromView(int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1656135541")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("1656135541", new Object[]{this, Integer.valueOf(i2)});
        }
        ((Activity) getContext()).runOnUiThread(new g());
        Bitmap bitmapL = td0.e.l(this);
        try {
            RectF rectF = this.D;
            bitmapL = Bitmap.createBitmap(bitmapL, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) this.D.height());
            if (this.X0) {
                return a(bitmapL, i2);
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
        return InstrumentAPI.support(iSurgeon, "-1829305499") ? (Info) iSurgeon.surgeon$dispatch("-1829305499", new Object[]{this}) : new Info(this.F, this.D, this.z, this.n.name(), this.T, this.V, getTranslateX(), getTranslateY(), getScale());
    }

    public ImageView.ScaleType getNewScaleType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-605733937") ? (ImageView.ScaleType) iSurgeon.surgeon$dispatch("-605733937", new Object[]{this}) : this.n;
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
        float f2 = this.A;
        if (f2 <= 1.0f) {
            return 1.0f;
        }
        return f2;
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
        this.g.postScale(fMin, fMin, pointF.x, pointF.y);
        c();
        i();
        if (fWidth2 > this.c) {
            this.c = fWidth2;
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
        rectF.set(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, fE, fD);
        Matrix matrix = this.h;
        Matrix matrix2 = this.f;
        matrix2.set(matrix);
        matrix2.mapRect(rectF);
        this.A = 1.0f;
        this.B = 0;
        this.C = 0;
        this.g.reset();
    }

    public void initBase() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-251398802")) {
            iSurgeon.surgeon$dispatch("-251398802", new Object[]{this});
        }
        if (this.p && this.q) {
            Matrix matrix = this.f;
            matrix.reset();
            Matrix matrix2 = this.g;
            matrix2.reset();
            this.u = false;
            Drawable drawable = getDrawable();
            int width = getWidth();
            int height = getHeight();
            int iE = e(drawable);
            int iD = d(drawable);
            RectF rectF = this.E;
            float f2 = iE;
            float f3 = iD;
            rectF.set(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, f2, f3);
            int i2 = (width - iE) / 2;
            int i3 = (height - iD) / 2;
            this.baseScale = Math.min(iE > width ? width / f2 : 1.0f, iD > height ? height / f3 : 1.0f);
            matrix.reset();
            matrix.postTranslate(i2, i3);
            float f4 = this.baseScale;
            PointF pointF = this.I;
            matrix.postScale(f4, f4, pointF.x, pointF.y);
            matrix.mapRect(rectF);
            PointF pointF2 = this.J;
            pointF2.set(pointF);
            this.K.set(pointF2);
            c();
            int i4 = a.a[this.n.ordinal()];
            RectF rectF2 = this.F;
            switch (i4) {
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
                        if (fWidth > this.c) {
                            this.c = fWidth;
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
                        float f5 = -rectF2.top;
                        matrix2.postTranslate(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, f5);
                        c();
                        i();
                        this.C = (int) (this.C + f5);
                    } else {
                        iSurgeon4.surgeon$dispatch("-1945760658", new Object[]{this});
                    }
                    break;
                case 6:
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (!InstrumentAPI.support(iSurgeon5, "1379349525")) {
                        h();
                        float f6 = this.D.bottom - rectF2.bottom;
                        this.C = (int) (this.C + f6);
                        matrix2.postTranslate(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, f6);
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
        return InstrumentAPI.support(iSurgeon, "692490577") ? ((Boolean) iSurgeon.surgeon$dispatch("692490577", new Object[]{this})).booleanValue() : this.c0;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0054  */
    /* JADX WARN: Code duplicated, block: B:21:0x006c  */
    public final void j(int i2, int i3) {
        int i4;
        float f2;
        float f3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-863813989")) {
            iSurgeon.surgeon$dispatch("-863813989", new Object[]{this, Integer.valueOf(i2), Integer.valueOf(i3)});
            return;
        }
        float f4 = i2;
        float f5 = i3;
        int i5 = this.V;
        if (i5 == -1 || (i4 = this.T) == -1) {
            this.D.set(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, f4, f5);
            initBase();
            return;
        }
        float f6 = (i4 * 1.0f) / i5;
        float f7 = (f4 * 1.0f) / f5;
        if (i3 > i2) {
            int i6 = this.W;
            int i7 = i6 * 2;
            f2 = ((f5 - (((i2 - i7) * 1.0f) / f6)) * 1.0f) / 2.0f;
            if (f6 >= 1.0f) {
                f3 = i6;
                f4 -= f3;
                f5 -= f2;
            } else if (f6 >= 1.0f) {
                f2 = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
                f3 = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
            } else if (f6 > f7) {
                f3 = i6;
                f4 -= f3;
                f5 -= f2;
            } else {
                f2 = i6;
                f5 -= f2;
                f3 = (f4 - ((i3 - i7) * f6)) / 2.0f;
                f4 -= f3;
            }
        } else {
            f2 = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
            f3 = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-491159714")) {
            iSurgeon2.surgeon$dispatch("-491159714", new Object[]{this, Float.valueOf(f3), Float.valueOf(f2), Float.valueOf(f4), Float.valueOf(f5)});
            return;
        }
        RectF rectF = this.D;
        float f8 = rectF.left;
        float f9 = rectF.top;
        float f11 = f4;
        float f12 = rectF.right;
        float f13 = rectF.bottom;
        if (f12 == CommonSearchBar.STYLE_ALPHA_TRANSPARENT || f13 == CommonSearchBar.STYLE_ALPHA_TRANSPARENT || (f8 == f3 && f13 == f5 && f12 == f11 && f9 == f2)) {
            rectF.set(f3, f2, f11, f5);
            initBase();
            invalidate();
            return;
        }
        if (this.d1 == null) {
            ValueAnimator duration = ValueAnimator.ofFloat(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 1.0f).setDuration(400L);
            this.d1 = duration;
            duration.setInterpolator(new DecelerateInterpolator());
        }
        this.d1.removeAllUpdateListeners();
        this.d1.removeAllListeners();
        this.d1.addUpdateListener(new com.aliexpress.component.photopickerv2.widget.cropimage.a(this, f3, f8, f2, f9, f11, f12, f5, f13));
        this.d1.addListener(new com.aliexpress.component.photopickerv2.widget.cropimage.b(this));
        this.d1.start();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        int iWidth;
        int iHeight;
        int i2;
        int i3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-690993671")) {
            iSurgeon.surgeon$dispatch("-690993671", new Object[]{this, canvas});
            return;
        }
        try {
            super.onDraw(canvas);
            if (this.c0 && this.W0 && !this.X0) {
                if (this.V0) {
                    RectF rectF = this.F;
                    float f2 = rectF.left;
                    RectF rectF2 = this.D;
                    float f3 = rectF2.left;
                    int i4 = f2 > f3 ? (int) f2 : (int) f3;
                    float f4 = rectF.top;
                    float f5 = (int) f4;
                    float f6 = rectF2.top;
                    i2 = f5 > f6 ? (int) f4 : (int) f6;
                    float f7 = rectF.right;
                    float f8 = rectF2.right;
                    int i5 = f7 < f8 ? (int) f7 : (int) f8;
                    float f9 = rectF.bottom;
                    float f11 = rectF2.bottom;
                    iWidth = i5 - i4;
                    iHeight = (f9 < f11 ? (int) f9 : (int) f11) - i2;
                    i3 = i4;
                } else {
                    iWidth = (int) this.D.width();
                    iHeight = (int) this.D.height();
                    RectF rectF3 = this.D;
                    int i6 = (int) rectF3.left;
                    i2 = (int) rectF3.top;
                    i3 = i6;
                }
                int i7 = iHeight;
                int i8 = iWidth;
                float f12 = i3;
                float f13 = (i8 / 3.0f) + f12;
                float f14 = i2;
                float f15 = i2 + i7;
                canvas.drawLine(f13, f14, f13, f15, this.L);
                float f16 = ((i8 * 2) / 3.0f) + f12;
                canvas.drawLine(f16, f14, f16, f15, this.L);
                float f17 = (i7 / 3.0f) + f14;
                float f18 = i3 + i8;
                canvas.drawLine(f12, f17, f18, f17, this.L);
                float f19 = ((i7 * 2) / 3.0f) + f14;
                canvas.drawLine(f12, f19, f18, f19, this.L);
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
                    float f21 = rectF6.left;
                    float fDp = rectF6.top + dp(1.0f);
                    float fWidth2 = this.D.width();
                    float fHeight = this.D.height() - dp(2.0f);
                    float f22 = iDp;
                    float f23 = f22 + f21;
                    canvas2 = canvas;
                    canvas2.drawLine(f21, fDp, f23, fDp, this.S0);
                    float f24 = fDp + f22;
                    canvas2.drawLine(f21, fDp, f21, f24, this.S0);
                    float f25 = fDp + fHeight;
                    float f26 = f25 - f22;
                    canvas2.drawLine(f21, f25, f21, f26, this.S0);
                    canvas2.drawLine(f21, f25, f23, f25, this.S0);
                    float f27 = f21 + fWidth2;
                    float f28 = f27 - f22;
                    canvas2.drawLine(f27, fDp, f28, fDp, this.S0);
                    canvas2.drawLine(f27, fDp, f27, f24, this.S0);
                    canvas2.drawLine(f27, f25, f28, f25, this.S0);
                    canvas2.drawLine(f27, f25, f27, f26, this.S0);
                }
                RectF rectF7 = this.D;
                this.U0.addRect(rectF7.left, rectF7.top, rectF7.right, rectF7.bottom, Path.Direction.CW);
            }
            canvas2.clipPath(path, Region.Op.DIFFERENCE);
            canvas2.drawRect(rect, this.R0);
            canvas2.drawPath(path, this.C0);
        } catch (Exception unused) {
            e1 = (int) (((double) e1) * 0.8d);
            setImageBitmap(this.R);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-282680633")) {
            iSurgeon.surgeon$dispatch("-282680633", new Object[]{this, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)});
            return;
        }
        super.onSizeChanged(i2, i3, i4, i5);
        this.q = true;
        this.I.set(i2 / 2.0f, i3 / 2.0f);
        j(i2, i3);
        setImageDrawable(getDrawable());
    }

    public void rotate(float f2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1819613676")) {
            iSurgeon.surgeon$dispatch("1819613676", new Object[]{this, Float.valueOf(f2)});
            return;
        }
        this.z += f2;
        RectF rectF = this.D;
        int iWidth = (int) ((rectF.width() / 2.0f) + rectF.left);
        RectF rectF2 = this.D;
        this.g.postRotate(f2, iWidth, (int) ((rectF2.height() / 2.0f) + rectF2.top));
        c();
    }

    public void setBounceEnable(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "641989318")) {
            iSurgeon.surgeon$dispatch("641989318", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.Y0 = z;
        }
    }

    public void setCanShowTouchLine(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2049569921")) {
            iSurgeon.surgeon$dispatch("2049569921", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.W0 = z;
            invalidate();
        }
    }

    public void setCircle(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1395974165")) {
            iSurgeon.surgeon$dispatch("-1395974165", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.X0 = z;
            invalidate();
        }
    }

    public void setCropMargin(int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "732151464")) {
            iSurgeon.surgeon$dispatch("732151464", new Object[]{this, Integer.valueOf(i2)});
        } else {
            this.W = i2;
        }
    }

    public void setCropRatio(int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "823356214")) {
            iSurgeon.surgeon$dispatch("823356214", new Object[]{this, Integer.valueOf(i2), Integer.valueOf(i3)});
            return;
        }
        this.T = i2;
        this.V = i3;
        ValueAnimator valueAnimator = this.d1;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.d1.cancel();
        }
        if (i2 > 0 && i3 > 0) {
            this.n = ImageView.ScaleType.CENTER_CROP;
            j(getWidth(), getHeight());
        } else {
            this.D.set(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, getWidth(), getHeight());
            this.n = ImageView.ScaleType.CENTER_INSIDE;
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
        if (e1 == 0) {
            e1 = Math.max(bitmap.getWidth(), bitmap.getHeight());
        }
        float width = ((bitmap.getWidth() * 1.0f) / bitmap.getHeight()) * 1.0f;
        int width2 = bitmap.getWidth();
        int i2 = e1;
        if (width2 > i2) {
            bitmap = Bitmap.createScaledBitmap(bitmap, i2, (int) (i2 / width), false);
        }
        int height = bitmap.getHeight();
        int i3 = e1;
        if (height > i3) {
            bitmap = Bitmap.createScaledBitmap(bitmap, (int) (i3 * width), i3, false);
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
            this.p = false;
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1482407464")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1482407464", new Object[]{this, drawable})).booleanValue();
        } else {
            zBooleanValue = (drawable.getIntrinsicHeight() > 0 && drawable.getIntrinsicWidth() > 0) || (drawable.getMinimumWidth() > 0 && drawable.getMinimumHeight() > 0) || (drawable.getBounds().width() > 0 && drawable.getBounds().height() > 0);
        }
        if (zBooleanValue) {
            this.p = true;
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
            this.n = info.getScaleType();
            Info info2 = this.S;
            this.D = info2.mWidgetRect;
            this.T = (int) info2.mCropX;
            this.V = (int) info2.mCropY;
            initBase();
            post(new b());
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i2) {
        Drawable drawable;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1659264101")) {
            iSurgeon.surgeon$dispatch("-1659264101", new Object[]{this, Integer.valueOf(i2)});
            return;
        }
        try {
            drawable = getResources().getDrawable(i2);
        } catch (Exception unused) {
            drawable = null;
        }
        setImageDrawable(drawable);
    }

    public void setMaxScale(float f2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1142962099")) {
            iSurgeon.surgeon$dispatch("-1142962099", new Object[]{this, Float.valueOf(f2)});
        } else {
            this.c = f2;
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-418742523")) {
            iSurgeon.surgeon$dispatch("-418742523", new Object[]{this, onClickListener});
        } else {
            super.setOnClickListener(onClickListener);
            this.m = onClickListener;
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

    public void setRotateEnable(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1012353575")) {
            iSurgeon.surgeon$dispatch("-1012353575", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.t = z;
        }
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1103526329")) {
            iSurgeon.surgeon$dispatch("-1103526329", new Object[]{this, scaleType});
        } else {
            if (scaleType == ImageView.ScaleType.MATRIX || scaleType == this.n) {
                return;
            }
            this.n = scaleType;
            initBase();
        }
    }

    public void setShowCropRect(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "324204620")) {
            iSurgeon.surgeon$dispatch("324204620", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.Q = z;
            invalidate();
        }
    }

    public void setShowImageRectLine(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1432867545")) {
            iSurgeon.surgeon$dispatch("1432867545", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.V0 = z;
            invalidate();
        }
    }

    public CropImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = 0;
        this.e = 0;
        this.f = new Matrix();
        this.g = new Matrix();
        this.h = new Matrix();
        this.i = new Matrix();
        this.n = ImageView.ScaleType.CENTER_INSIDE;
        this.s = false;
        this.t = false;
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
        this.c0 = false;
        this.T0 = new Rect();
        this.U0 = new Path();
        this.V0 = false;
        this.W0 = true;
        this.X0 = false;
        this.Y0 = true;
        this.Z0 = new c();
        this.a1 = new d();
        this.b1 = new e();
        this.c1 = new f();
        f();
    }

    public CropImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.d = 0;
        this.e = 0;
        this.f = new Matrix();
        this.g = new Matrix();
        this.h = new Matrix();
        this.i = new Matrix();
        this.n = ImageView.ScaleType.CENTER_INSIDE;
        this.s = false;
        this.t = false;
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
        this.c0 = false;
        this.T0 = new Rect();
        this.U0 = new Path();
        this.V0 = false;
        this.W0 = true;
        this.X0 = false;
        this.Y0 = true;
        this.Z0 = new c();
        this.a1 = new d();
        this.b1 = new e();
        this.c1 = new f();
        f();
    }
}
