package com.etao.feimagesearch.ui;

import android.app.Application;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.annotation.Nullable;
import com.etao.feimagesearch.detect.DetectRegion;
import com.etao.feimagesearch.result.IrpPresenter;
import com.etao.feimagesearch.result.k;
import com.etao.feimagesearch.result.n;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.play.core.splitinstall.internal.p;
import com.google.android.play.core.splitinstall.internal.q;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class DetectView extends View {
    public static final int ANIMATION_TYPE_ALPHA = 3;
    public static final int ANIMATION_TYPE_MASK_ALPHA = 4;
    public static final int ANIMATION_TYPE_MOVE = 1;
    public static final int ANIMATION_TYPE_NONE = 0;
    public static final int ANIMATION_TYPE_ZOOM = 2;
    public static final int C = p.b(4.0f);
    public static final int CORNER_WIDTH;
    public static final int D;
    public static boolean DEBUG = false;
    public static final int E;
    public static final int F;
    public static final int G;
    public boolean A;
    public final DashPathEffect B;
    public final RectF a;
    public final RectF b;
    public float c;
    public RectF d;
    public RectF e;
    public bg1.a f;
    public boolean g;
    public final RectF h;
    public final RectF i;
    boolean isMove;
    public final RectF j;
    public final RectF k;
    public boolean l;
    public boolean m;
    float mLastX;
    float mLastY;
    float mTotalDX;
    float mTotalDY;
    public int n;
    public final d o;
    public final Rect p;
    public final Rect q;
    public final Rect r;
    public final Paint s;
    public final Paint t;
    public final Paint u;
    public boolean v;
    public int w;
    public int x;
    public DetectRegion.Point y;
    public c z;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[DetectRegion.Point.values().length];
            a = iArr;
            try {
                iArr[DetectRegion.Point.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[DetectRegion.Point.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[DetectRegion.Point.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[DetectRegion.Point.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[DetectRegion.Point.LEFT_TOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[DetectRegion.Point.RIGHT_TOP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[DetectRegion.Point.LEFT_BOTTOM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[DetectRegion.Point.RIGHT_BOTTOM.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[DetectRegion.Point.CENTER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public interface b {
    }

    public interface c {
    }

    public class d extends Animation {
        public d() {
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f, Transformation transformation) {
            super.applyTransformation(f, transformation);
            DetectView detectView = DetectView.this;
            detectView.c = f;
            detectView.invalidate();
        }
    }

    static {
        p.b(1.0f);
        D = p.b(1.0f);
        E = p.b(7.5f);
        CORNER_WIDTH = p.b(22.0f);
        F = p.b(15.0f);
        p.b(7.5f);
        G = p.b(2.0f);
    }

    public DetectView(Context context) {
        this(context, null);
    }

    private void setCurrentRect(RectF rectF) {
        if (rectF == null) {
            this.d = null;
            return;
        }
        if (this.d == null) {
            this.d = new RectF();
        }
        this.d.set(rectF);
    }

    private void setLastRect(RectF rectF) {
        if (rectF == null) {
            this.e = null;
            return;
        }
        if (this.e == null) {
            this.e = new RectF();
        }
        this.e.set(rectF);
    }

    public final boolean a(int i, int i2) {
        this.f.getClass();
        return false;
    }

    public final void b(Canvas canvas, RectF rectF, Paint paint) {
        if (this.i.isEmpty()) {
            return;
        }
        RectF rectF2 = this.k;
        rectF2.set(rectF);
        float f = rectF2.left;
        int i = D;
        rectF2.left = f - i;
        rectF2.right += i;
        rectF2.bottom += i;
        rectF2.top -= i;
        canvas.save();
        RectF rectF3 = this.a;
        float f2 = rectF2.left;
        int i2 = C;
        float f3 = rectF2.top;
        int i3 = CORNER_WIDTH;
        rectF3.set(f2 - i2, f3 - i2, f2 + i3, f3 + i3);
        canvas.clipRect(rectF3);
        int i4 = E;
        canvas.drawRoundRect(rectF2, i4, i4, paint);
        canvas.restore();
        canvas.save();
        float f4 = rectF2.right;
        float f5 = rectF2.top;
        rectF3.set(f4 - i3, f5 - i2, f4 + i2, f5 + i3);
        canvas.clipRect(rectF3);
        canvas.drawRoundRect(rectF2, i4, i4, paint);
        canvas.restore();
        canvas.save();
        float f6 = rectF2.left;
        float f7 = rectF2.bottom;
        rectF3.set(f6 - i2, f7 - i3, f6 + i3, f7 + i2);
        canvas.clipRect(rectF3);
        canvas.drawRoundRect(rectF2, i4, i4, paint);
        canvas.restore();
        canvas.save();
        float f8 = rectF2.right;
        float f9 = rectF2.bottom;
        rectF3.set(f8 - i3, f9 - i3, f8 + i2, f9 + i2);
        canvas.clipRect(rectF3);
        canvas.drawRoundRect(rectF2, i4, i4, paint);
        canvas.restore();
    }

    public final void c(Canvas canvas, RectF rectF) {
        int width = getWidth();
        int height = getHeight();
        if (rectF.isEmpty()) {
            return;
        }
        float f = rectF.left;
        float f2 = height;
        Paint paint = this.t;
        canvas.drawRect(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, f, f2, paint);
        canvas.drawRect(rectF.left, BitmapDescriptorFactory.HUE_RED, rectF.right, rectF.top, paint);
        canvas.drawRect(rectF.right, BitmapDescriptorFactory.HUE_RED, width, f2, paint);
        canvas.drawRect(rectF.left, rectF.bottom, rectF.right, f2, paint);
    }

    public void clear() {
        this.d = null;
        this.e = null;
    }

    public final void d() {
        Rect rect = this.p;
        boolean zIsEmpty = rect.isEmpty();
        RectF rectF = this.h;
        RectF rectF2 = this.i;
        if (!zIsEmpty) {
            Rect rect2 = this.q;
            if (!rect2.isEmpty()) {
                Rect rect3 = this.r;
                if (!rect3.isEmpty()) {
                    RectF rectF3 = this.a;
                    rectF3.left = rect2.left / rect.width();
                    rectF3.top = rect2.top / rect.height();
                    rectF3.right = rect2.right / rect.width();
                    rectF3.bottom = rect2.bottom / rect.height();
                    RectF rectF4 = this.j;
                    rectF4.left = (rect3.width() * rectF3.left) + rect3.left;
                    rectF4.top = (rect3.height() * rectF3.top) + rect3.top;
                    rectF4.right = (rect3.width() * rectF3.right) + rect3.left;
                    rectF4.bottom = (rect3.height() * rectF3.bottom) + rect3.top;
                    RectF rectF5 = this.d;
                    if (rectF5 != null) {
                        q.f(rectF4, rectF5, rectF2);
                        float fWidth = rectF2.width();
                        int i = CORNER_WIDTH;
                        if (fWidth < i) {
                            float fCenterX = rectF2.centerX();
                            float fCenterY = rectF2.centerY();
                            float f = i / 2;
                            rectF2.set(fCenterX - f, fCenterY - f, fCenterX + f, fCenterY + f);
                        }
                    } else {
                        rectF2.setEmpty();
                    }
                    RectF rectF6 = this.e;
                    if (rectF6 != null) {
                        q.f(rectF4, rectF6, rectF);
                        float fWidth2 = rectF.width();
                        int i2 = CORNER_WIDTH;
                        if (fWidth2 < i2) {
                            float fCenterX2 = rectF2.centerX();
                            float fCenterY2 = rectF2.centerY();
                            float f2 = i2 / 2;
                            rectF.set(fCenterX2 - f2, fCenterY2 - f2, fCenterX2 + f2, fCenterY2 + f2);
                        }
                    } else {
                        rectF.setEmpty();
                    }
                    invalidate();
                    return;
                }
            }
        }
        rectF2.setEmpty();
        rectF.setEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    public final void e(@Nullable RectF rectF, @Nullable bg1.a.b bVar, boolean z, int i) {
        boolean z2;
        d dVar = this.o;
        if (dVar.hasStarted() && !dVar.hasEnded()) {
            dVar.cancel();
        }
        this.g = true;
        if (!bg1.a.a(rectF, this.d)) {
            if (rectF == null) {
                setLastRect(this.d);
                setCurrentRect(null);
                if (this.e != null) {
                }
            } else if (!z || this.f == null) {
                setLastRect(this.d);
                setCurrentRect(rectF);
            } else {
                setLastRect(this.d);
                setCurrentRect(rectF);
            }
            z2 = i != 0;
        }
        d();
        this.c = z2 ? BitmapDescriptorFactory.HUE_RED : 1.0f;
        this.n = i;
        if (z2) {
            startAnimation(dVar);
        }
        invalidate();
    }

    public RectF getCurrentRect() {
        return this.d;
    }

    public bg1.a getDetectResultModel() {
        return this.f;
    }

    public Rect getImageSourceDetectRect() {
        return this.q;
    }

    public Rect getImageSourceRect() {
        return this.p;
    }

    public Rect getImageViewRect() {
        return this.r;
    }

    public boolean isAmining() {
        d dVar = this.o;
        return dVar.hasStarted() && !dVar.hasEnded();
    }

    public boolean onClickAt(float f, float f2) {
        a((int) f, (int) f2);
        return false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint paint = this.s;
        paint.setAlpha(255);
        Paint paint2 = this.t;
        paint2.setAlpha(102);
        int i = this.n;
        RectF rectF = this.i;
        RectF rectF2 = this.b;
        if (i == 0) {
            if (this.m) {
                c(canvas, rectF);
            }
            if (!rectF.isEmpty()) {
                b(canvas, rectF, paint);
            }
        } else if (i == 4) {
            if (this.m) {
                paint2.setAlpha((int) (this.c * 102.0f));
                c(canvas, rectF);
            }
            if (!rectF.isEmpty()) {
                b(canvas, rectF, paint);
            }
        } else {
            RectF rectF3 = this.h;
            if (i == 3) {
                if (this.m) {
                    c(canvas, rectF);
                }
                paint.setAlpha((int) (this.c * 255.0f));
                if (!rectF.isEmpty()) {
                    b(canvas, rectF, paint);
                }
                paint.setAlpha(255 - ((int) (this.c * 255.0f)));
                if (!rectF3.isEmpty()) {
                    b(canvas, rectF3, paint);
                }
            } else if (i == 2) {
                if (!rectF.isEmpty()) {
                    float fWidth = (rectF.width() / 2.0f) * this.c;
                    float fHeight = (rectF.height() / 2.0f) * this.c;
                    rectF2.set(rectF.centerX(), rectF.centerY(), rectF.centerX(), rectF.centerY());
                    rectF2.inset(-fWidth, -fHeight);
                    if (this.m) {
                        c(canvas, rectF2);
                    }
                    b(canvas, rectF2, paint);
                } else if (this.m) {
                    c(canvas, rectF);
                }
                if (!rectF3.isEmpty()) {
                    float fWidth2 = (rectF3.width() / 2.0f) * this.c;
                    float fHeight2 = (rectF3.height() / 2.0f) * this.c;
                    rectF2.set(rectF3);
                    rectF2.inset(fWidth2, fHeight2);
                    b(canvas, rectF2, paint);
                }
            } else if (i == 1) {
                if (rectF.isEmpty()) {
                    rectF2.setEmpty();
                } else if (rectF3.isEmpty()) {
                    rectF2.set(rectF);
                } else {
                    float f = rectF3.left;
                    float f2 = rectF.left - f;
                    float f3 = this.c;
                    float f4 = (f2 * f3) + f;
                    float f5 = rectF3.top;
                    float fA = androidx.appcompat.graphics.drawable.a.a(rectF.top, f5, f3, f5);
                    float f6 = rectF3.right;
                    float fA2 = androidx.appcompat.graphics.drawable.a.a(rectF.right, f6, f3, f6);
                    float f7 = rectF3.bottom;
                    rectF2.set(f4, fA, fA2, androidx.appcompat.graphics.drawable.a.a(rectF.bottom, f7, f3, f7));
                }
                if (this.m) {
                    c(canvas, rectF2);
                }
                b(canvas, rectF2, paint);
            }
        }
        RectF rectF4 = this.a;
        RectF rectF5 = this.j;
        if (DEBUG) {
            Paint paint3 = this.u;
            paint3.setPathEffect(null);
            paint3.setColor(-3732992);
            rectF2.set(ag1.a.a);
            q.f(rectF5, rectF2, rectF4);
            canvas.drawRect(rectF4, paint3);
            paint3.setColor(-2986033);
            float f8 = ag1.a.b / 2.0f;
            float f9 = ag1.a.c / 2.0f;
            rectF2.set(0.5f - f8, 0.5f - f9, f8 + 0.5f, f9 + 0.5f);
            q.f(rectF5, rectF2, rectF4);
            canvas.drawRect(rectF4, paint3);
            this.f.getClass();
            this.f.getClass();
            paint3.setPathEffect(this.B);
            this.f.getClass();
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0241  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.A) {
            int action = motionEvent.getAction();
            RectF rectF = this.i;
            if (action == 0) {
                this.g = false;
                this.v = false;
                this.w = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                this.x = y;
                float f = this.w;
                float f2 = y;
                int i = DetectRegion.a;
                DetectRegion.Point point = DetectRegion.Point.NULL;
                float f3 = rectF.left;
                float f4 = DetectRegion.a;
                if (f > f3 - f4 && f < rectF.right + f4) {
                    float f5 = rectF.top;
                    if (f2 > f5 - f4 && f2 < rectF.bottom + f4) {
                        float fA = DetectRegion.a(f3, (rectF.height() / 2.0f) + f5, f, f2);
                        if (fA < Float.MAX_VALUE) {
                            point = DetectRegion.Point.LEFT;
                        } else {
                            fA = Float.MAX_VALUE;
                        }
                        float fA2 = DetectRegion.a((rectF.width() / 2.0f) + rectF.left, rectF.top, f, f2);
                        if (fA2 < fA) {
                            point = DetectRegion.Point.TOP;
                            fA = fA2;
                        }
                        float fA3 = DetectRegion.a(rectF.right, (rectF.height() / 2.0f) + rectF.top, f, f2);
                        if (fA3 < fA) {
                            point = DetectRegion.Point.RIGHT;
                            fA = fA3;
                        }
                        float fA4 = DetectRegion.a((rectF.width() / 2.0f) + rectF.left, rectF.height() + rectF.top, f, f2);
                        if (fA4 < fA) {
                            point = DetectRegion.Point.BOTTOM;
                            fA = fA4;
                        }
                        float fA5 = DetectRegion.a((rectF.width() / 2.0f) + rectF.left, (rectF.height() / 2.0f) + rectF.top, f, f2);
                        if (fA5 < fA) {
                            point = DetectRegion.Point.CENTER;
                            fA = fA5;
                        }
                        float fA6 = DetectRegion.a(rectF.left, rectF.top, f, f2);
                        if (fA6 < fA) {
                            point = DetectRegion.Point.LEFT_TOP;
                            fA = fA6;
                        }
                        float fA7 = DetectRegion.a(rectF.left, rectF.height() + rectF.top, f, f2);
                        if (fA7 < fA) {
                            point = DetectRegion.Point.LEFT_BOTTOM;
                            fA = fA7;
                        }
                        float fA8 = DetectRegion.a(rectF.right, rectF.top, f, f2);
                        if (fA8 < fA) {
                            point = DetectRegion.Point.RIGHT_TOP;
                            fA = fA8;
                        }
                        if (DetectRegion.a(rectF.right, rectF.height() + rectF.top, f, f2) < fA) {
                            point = DetectRegion.Point.RIGHT_BOTTOM;
                        }
                    }
                }
                this.y = point;
                this.isMove = false;
                this.mTotalDX = BitmapDescriptorFactory.HUE_RED;
                this.mTotalDY = BitmapDescriptorFactory.HUE_RED;
                this.mLastX = motionEvent.getX();
                this.mLastY = motionEvent.getY();
                return true;
            }
            if (action != 1) {
                if (action == 2) {
                    if (!this.g) {
                        float x = motionEvent.getX() - this.mLastX;
                        float y2 = motionEvent.getY() - this.mLastY;
                        if (this.l) {
                            RectF rectF2 = null;
                            switch (a.a[this.y.ordinal()]) {
                                case 1:
                                    rectF.left += x;
                                    z = true;
                                    break;
                                case 2:
                                    rectF.top += y2;
                                    z = true;
                                    break;
                                case 3:
                                    rectF.right += x;
                                    z = true;
                                    break;
                                case 4:
                                    rectF.bottom += y2;
                                    z = true;
                                    break;
                                case 5:
                                    rectF.left += x;
                                    rectF.top += y2;
                                    z = true;
                                    break;
                                case 6:
                                    rectF.right += x;
                                    rectF.top += y2;
                                    z = true;
                                    break;
                                case 7:
                                    rectF.left += x;
                                    rectF.bottom += y2;
                                    z = true;
                                    break;
                                case 8:
                                    rectF.right += x;
                                    rectF.bottom += y2;
                                    z = true;
                                    break;
                                case 9:
                                    rectF2 = new RectF(rectF);
                                    rectF.left += x;
                                    rectF.top += y2;
                                    rectF.right += x;
                                    rectF.bottom += y2;
                                    z = true;
                                    break;
                                default:
                                    c cVar = this.z;
                                    if (cVar != null) {
                                        int i2 = (int) y2;
                                        bg1.b.a aVar = ((bg1.b) cVar).b;
                                        if (aVar != null) {
                                            k kVar = (k) aVar;
                                            if (kVar.d.getHeight() > kVar.c.getHeight()) {
                                                kVar.c.setCenter(false);
                                                kVar.c.moveChildBy(i2);
                                                Rect rect = k.w;
                                                kVar.c(rect);
                                                kVar.q.a.setImageViewRect(rect);
                                            }
                                        }
                                    }
                                    z = false;
                                    break;
                            }
                            float f6 = rectF.left;
                            Rect rect2 = this.r;
                            int i3 = rect2.left;
                            int i4 = G;
                            float f7 = i3 + i4;
                            if (f6 < f7) {
                                rectF.left = f7;
                            }
                            float f8 = rectF.top;
                            float f9 = rect2.top + i4;
                            if (f8 < f9) {
                                rectF.top = f9;
                            }
                            float f10 = rectF.right;
                            float f11 = rect2.right - i4;
                            if (f10 > f11) {
                                rectF.right = f11;
                            }
                            float f12 = rectF.bottom;
                            float f13 = rect2.bottom - i4;
                            if (f12 > f13) {
                                rectF.bottom = f13;
                            }
                            if (this.y == DetectRegion.Point.CENTER && rectF2 != null) {
                                float f14 = rectF.left;
                                if (f14 == f7) {
                                    rectF.right = rectF2.width() + f14;
                                }
                                float f15 = rectF.right;
                                if (f15 == rect2.right - i4) {
                                    rectF.left = f15 - rectF2.width();
                                }
                                float f16 = rectF.top;
                                if (f16 == rect2.top + i4) {
                                    rectF.bottom = rectF2.height() + f16;
                                }
                                float f17 = rectF.bottom;
                                if (f17 == rect2.bottom - i4) {
                                    rectF.top = f17 - rectF2.height();
                                }
                            }
                            int i5 = CORNER_WIDTH * 2;
                            DetectRegion.Point point2 = this.y;
                            if (point2 == DetectRegion.Point.LEFT || point2 == DetectRegion.Point.LEFT_TOP || point2 == DetectRegion.Point.LEFT_BOTTOM) {
                                float f18 = i5;
                                if (rectF.width() < f18) {
                                    rectF.left = rectF.right - f18;
                                }
                            }
                            DetectRegion.Point point3 = this.y;
                            if (point3 == DetectRegion.Point.TOP || point3 == DetectRegion.Point.LEFT_TOP || point3 == DetectRegion.Point.RIGHT_TOP) {
                                float f19 = i5;
                                if (rectF.height() < f19) {
                                    rectF.top = rectF.bottom - f19;
                                }
                            }
                            DetectRegion.Point point4 = this.y;
                            if (point4 == DetectRegion.Point.RIGHT || point4 == DetectRegion.Point.RIGHT_TOP || point4 == DetectRegion.Point.RIGHT_BOTTOM) {
                                float f20 = i5;
                                if (rectF.width() < f20) {
                                    rectF.right = rectF.left + f20;
                                }
                            }
                            DetectRegion.Point point5 = this.y;
                            if (point5 == DetectRegion.Point.BOTTOM || point5 == DetectRegion.Point.LEFT_BOTTOM || point5 == DetectRegion.Point.RIGHT_BOTTOM) {
                                float f21 = i5;
                                if (rectF.height() < f21) {
                                    rectF.bottom = rectF.top + f21;
                                }
                            }
                            this.o.cancel();
                            RectF rectF3 = this.d;
                            if (rectF3 != null) {
                                float f22 = rectF.left;
                                RectF rectF4 = this.j;
                                rectF3.left = (f22 - rectF4.left) / rectF4.width();
                                this.d.right = (rectF.right - rectF4.left) / rectF4.width();
                                this.d.top = (rectF.top - rectF4.top) / rectF4.height();
                                this.d.bottom = (rectF.bottom - rectF4.top) / rectF4.height();
                            }
                            d();
                            this.v = z;
                        }
                        float f23 = this.mTotalDX + x;
                        this.mTotalDX = f23;
                        this.mTotalDY += y2;
                        Application applicationA = am1.d.b.a();
                        if ((applicationA == null ? 0 : (int) (f23 / applicationA.getResources().getDisplayMetrics().density)) <= 2) {
                            float f24 = this.mTotalDY;
                            Application applicationA2 = am1.d.b.a();
                            if ((applicationA2 != null ? (int) (f24 / applicationA2.getResources().getDisplayMetrics().density) : 0) > 2) {
                                this.isMove = true;
                            }
                        } else {
                            this.isMove = true;
                        }
                        this.mLastX = motionEvent.getX();
                        this.mLastY = motionEvent.getY();
                        return true;
                    }
                }
                return true;
            }
            if (!this.g) {
                if (!this.isMove) {
                    a(this.w, this.x);
                    return true;
                }
                if (this.v && this.l) {
                    c cVar2 = this.z;
                    RectF rectF5 = this.d;
                    bg1.b.a aVar2 = ((bg1.b) cVar2).b;
                    if (aVar2 != null) {
                        IrpPresenter irpPresenter = ((k) aVar2).b;
                        irpPresenter.getClass();
                        if (rectF5 != null) {
                            xf1.f.a.g(n.d, "PartEdited", xf1.f.a(new String[0]));
                            irpPresenter.getClass();
                            HashMap map = new HashMap();
                            if (irpPresenter.h.d != null) {
                                try {
                                    irpPresenter.v.n.c(rectF5);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                                String strD = IrpPresenter.d(rectF5, irpPresenter.h.c(), irpPresenter.h.b());
                                map.put("region", strD);
                                irpPresenter.v.a("ImageSearch.result.regionEditor", map);
                                k kVar2 = irpPresenter.v;
                                com.aliexpress.module.imagesearch.irp.a aVar3 = kVar2.v;
                                if (aVar3 != null) {
                                    aVar3.d(strD);
                                } else {
                                    ig1.a aVar4 = kVar2.o;
                                    if (aVar4 != null) {
                                        aVar4.e(strD);
                                    }
                                }
                            }
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    public void setCallback(c cVar) {
        this.z = cVar;
    }

    public void setClickCallback(b bVar) {
    }

    public void setDetectResultModel(bg1.a aVar) {
        this.f = aVar;
    }

    public void setDrawOtherPart(boolean z) {
    }

    public void setDrawShadow(boolean z) {
        this.m = z;
    }

    public void setEditable(boolean z) {
        this.l = z;
    }

    public void setImageSourceDetectRect(Rect rect) {
        this.q.set(rect);
        d();
    }

    public void setImageSourceRect(Rect rect) {
        this.p.set(rect);
        d();
    }

    public void setImageViewRect(Rect rect) {
        this.r.set(rect);
        d();
    }

    public void setIndependentCurrentRect(RectF rectF) {
        this.d.set(rectF);
        d();
    }

    public void setTouchable(boolean z) {
        this.A = z;
    }

    public void updateBean(@Nullable bg1.a.b bVar, int i) {
        e(null, bVar, false, i);
    }

    public void updateRect(RectF rectF, boolean z) {
        e(rectF, null, z, 0);
    }

    public void updateRectWithAnim(RectF rectF, boolean z, int i) {
        e(rectF, null, z, i);
    }

    public DetectView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DetectView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new RectF();
        this.b = new RectF();
        this.d = null;
        this.e = null;
        this.g = false;
        this.h = new RectF();
        this.i = new RectF();
        this.j = new RectF();
        this.k = new RectF();
        this.l = false;
        this.m = true;
        this.n = 0;
        d dVar = new d();
        this.o = dVar;
        this.p = new Rect();
        this.q = new Rect();
        this.r = new Rect();
        Paint paint = new Paint();
        this.s = paint;
        Paint paint2 = new Paint();
        this.t = paint2;
        Paint paint3 = new Paint();
        Paint paint4 = new Paint();
        Paint paint5 = new Paint();
        Paint paint6 = new Paint();
        this.u = paint6;
        this.isMove = false;
        this.mLastX = BitmapDescriptorFactory.HUE_RED;
        this.mLastY = BitmapDescriptorFactory.HUE_RED;
        this.mTotalDX = BitmapDescriptorFactory.HUE_RED;
        this.mTotalDY = BitmapDescriptorFactory.HUE_RED;
        this.v = false;
        this.A = true;
        this.B = new DashPathEffect(new float[]{8.0f, 8.0f, 8.0f, 8.0f}, BitmapDescriptorFactory.HUE_RED);
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setAlpha(231);
        float f = C;
        paint.setStrokeWidth(f);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setColor(1711276032);
        paint3.setAntiAlias(true);
        paint3.setDither(true);
        paint3.setColor(Color.parseColor("#FFE900"));
        paint3.setStrokeWidth(F);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint4.setAntiAlias(true);
        paint4.setColor(Color.parseColor("#ffffff"));
        paint4.setStyle(style);
        paint4.setStrokeWidth(f);
        dVar.setDuration(300L);
        dVar.setAnimationListener(new com.etao.feimagesearch.ui.c(this));
        paint5.setTextAlign(Paint.Align.CENTER);
        paint5.setTextSize(p.b(10.0f));
        paint6.setStyle(style);
        paint6.setStrokeWidth(4.0f);
        addOnLayoutChangeListener(new com.etao.feimagesearch.ui.d(this));
    }

    public void setCurrentBean(bg1.a.b bVar) {
    }
}
