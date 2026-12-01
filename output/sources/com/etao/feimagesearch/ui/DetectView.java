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
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.etao.feimagesearch.detect.DetectRegion;
import com.etao.feimagesearch.result.IrpPresenter;
import com.etao.feimagesearch.result.k;
import com.etao.feimagesearch.result.n;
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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f42041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f42042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f42043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RectF f42044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RectF f42045e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public bg1.a f42046f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f42047g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f42048h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f42049i;
    boolean isMove;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f42050j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final RectF f42051k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f42052l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f42053m;
    float mLastX;
    float mLastY;
    float mTotalDX;
    float mTotalDY;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f42054n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final d f42055o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Rect f42056p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Rect f42057q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Rect f42058r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Paint f42059s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Paint f42060t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Paint f42061u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f42062v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f42063w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f42064x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public DetectRegion.Point f42065y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public c f42066z;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f42067a;

        static {
            int[] iArr = new int[DetectRegion.Point.values().length];
            f42067a = iArr;
            try {
                iArr[DetectRegion.Point.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f42067a[DetectRegion.Point.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f42067a[DetectRegion.Point.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f42067a[DetectRegion.Point.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f42067a[DetectRegion.Point.LEFT_TOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f42067a[DetectRegion.Point.RIGHT_TOP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f42067a[DetectRegion.Point.LEFT_BOTTOM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f42067a[DetectRegion.Point.RIGHT_BOTTOM.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f42067a[DetectRegion.Point.CENTER.ordinal()] = 9;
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
        public final void applyTransformation(float f12, Transformation transformation) {
            super.applyTransformation(f12, transformation);
            DetectView detectView = DetectView.this;
            detectView.f42043c = f12;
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
            this.f42044d = null;
            return;
        }
        if (this.f42044d == null) {
            this.f42044d = new RectF();
        }
        this.f42044d.set(rectF);
    }

    private void setLastRect(RectF rectF) {
        if (rectF == null) {
            this.f42045e = null;
            return;
        }
        if (this.f42045e == null) {
            this.f42045e = new RectF();
        }
        this.f42045e.set(rectF);
    }

    public final boolean a(int i12, int i13) {
        this.f42046f.getClass();
        return false;
    }

    public final void b(Canvas canvas, RectF rectF, Paint paint) {
        if (this.f42049i.isEmpty()) {
            return;
        }
        RectF rectF2 = this.f42051k;
        rectF2.set(rectF);
        float f12 = rectF2.left;
        int i12 = D;
        rectF2.left = f12 - i12;
        rectF2.right += i12;
        rectF2.bottom += i12;
        rectF2.top -= i12;
        canvas.save();
        RectF rectF3 = this.f42041a;
        float f13 = rectF2.left;
        int i13 = C;
        float f14 = rectF2.top;
        int i14 = CORNER_WIDTH;
        rectF3.set(f13 - i13, f14 - i13, f13 + i14, f14 + i14);
        canvas.clipRect(rectF3);
        int i15 = E;
        canvas.drawRoundRect(rectF2, i15, i15, paint);
        canvas.restore();
        canvas.save();
        float f15 = rectF2.right;
        float f16 = rectF2.top;
        rectF3.set(f15 - i14, f16 - i13, f15 + i13, f16 + i14);
        canvas.clipRect(rectF3);
        canvas.drawRoundRect(rectF2, i15, i15, paint);
        canvas.restore();
        canvas.save();
        float f17 = rectF2.left;
        float f18 = rectF2.bottom;
        rectF3.set(f17 - i13, f18 - i14, f17 + i14, f18 + i13);
        canvas.clipRect(rectF3);
        canvas.drawRoundRect(rectF2, i15, i15, paint);
        canvas.restore();
        canvas.save();
        float f19 = rectF2.right;
        float f22 = rectF2.bottom;
        rectF3.set(f19 - i14, f22 - i14, f19 + i13, f22 + i13);
        canvas.clipRect(rectF3);
        canvas.drawRoundRect(rectF2, i15, i15, paint);
        canvas.restore();
    }

    public final void c(Canvas canvas, RectF rectF) {
        int width = getWidth();
        int height = getHeight();
        if (rectF.isEmpty()) {
            return;
        }
        float f12 = rectF.left;
        float f13 = height;
        Paint paint = this.f42060t;
        canvas.drawRect(0.0f, 0.0f, f12, f13, paint);
        canvas.drawRect(rectF.left, 0.0f, rectF.right, rectF.top, paint);
        canvas.drawRect(rectF.right, 0.0f, width, f13, paint);
        canvas.drawRect(rectF.left, rectF.bottom, rectF.right, f13, paint);
    }

    public void clear() {
        this.f42044d = null;
        this.f42045e = null;
    }

    public final void d() {
        Rect rect = this.f42056p;
        boolean zIsEmpty = rect.isEmpty();
        RectF rectF = this.f42048h;
        RectF rectF2 = this.f42049i;
        if (!zIsEmpty) {
            Rect rect2 = this.f42057q;
            if (!rect2.isEmpty()) {
                Rect rect3 = this.f42058r;
                if (!rect3.isEmpty()) {
                    RectF rectF3 = this.f42041a;
                    rectF3.left = rect2.left / rect.width();
                    rectF3.top = rect2.top / rect.height();
                    rectF3.right = rect2.right / rect.width();
                    rectF3.bottom = rect2.bottom / rect.height();
                    RectF rectF4 = this.f42050j;
                    rectF4.left = (rect3.width() * rectF3.left) + rect3.left;
                    rectF4.top = (rect3.height() * rectF3.top) + rect3.top;
                    rectF4.right = (rect3.width() * rectF3.right) + rect3.left;
                    rectF4.bottom = (rect3.height() * rectF3.bottom) + rect3.top;
                    RectF rectF5 = this.f42044d;
                    if (rectF5 != null) {
                        q.f(rectF4, rectF5, rectF2);
                        float fWidth = rectF2.width();
                        int i12 = CORNER_WIDTH;
                        if (fWidth < i12) {
                            float fCenterX = rectF2.centerX();
                            float fCenterY = rectF2.centerY();
                            float f12 = i12 / 2;
                            rectF2.set(fCenterX - f12, fCenterY - f12, fCenterX + f12, fCenterY + f12);
                        }
                    } else {
                        rectF2.setEmpty();
                    }
                    RectF rectF6 = this.f42045e;
                    if (rectF6 != null) {
                        q.f(rectF4, rectF6, rectF);
                        float fWidth2 = rectF.width();
                        int i13 = CORNER_WIDTH;
                        if (fWidth2 < i13) {
                            float fCenterX2 = rectF2.centerX();
                            float fCenterY2 = rectF2.centerY();
                            float f13 = i13 / 2;
                            rectF.set(fCenterX2 - f13, fCenterY2 - f13, fCenterX2 + f13, fCenterY2 + f13);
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
    public final void e(@Nullable RectF rectF, @Nullable bg1.a.b bVar, boolean z12, int i12) {
        boolean z13;
        d dVar = this.f42055o;
        if (dVar.hasStarted() && !dVar.hasEnded()) {
            dVar.cancel();
        }
        this.f42047g = true;
        if (!bg1.a.a(rectF, this.f42044d)) {
            if (rectF == null) {
                setLastRect(this.f42044d);
                setCurrentRect(null);
                if (this.f42045e != null) {
                }
            } else if (!z12 || this.f42046f == null) {
                setLastRect(this.f42044d);
                setCurrentRect(rectF);
            } else {
                setLastRect(this.f42044d);
                setCurrentRect(rectF);
            }
            z13 = i12 != 0;
        }
        d();
        this.f42043c = z13 ? 0.0f : 1.0f;
        this.f42054n = i12;
        if (z13) {
            startAnimation(dVar);
        }
        invalidate();
    }

    public RectF getCurrentRect() {
        return this.f42044d;
    }

    public bg1.a getDetectResultModel() {
        return this.f42046f;
    }

    public Rect getImageSourceDetectRect() {
        return this.f42057q;
    }

    public Rect getImageSourceRect() {
        return this.f42056p;
    }

    public Rect getImageViewRect() {
        return this.f42058r;
    }

    public boolean isAmining() {
        d dVar = this.f42055o;
        return dVar.hasStarted() && !dVar.hasEnded();
    }

    public boolean onClickAt(float f12, float f13) {
        a((int) f12, (int) f13);
        return false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint paint = this.f42059s;
        paint.setAlpha(CommonSearchBar.STROKE_ALPHA_OPAQUE);
        Paint paint2 = this.f42060t;
        paint2.setAlpha(102);
        int i12 = this.f42054n;
        RectF rectF = this.f42049i;
        RectF rectF2 = this.f42042b;
        if (i12 == 0) {
            if (this.f42053m) {
                c(canvas, rectF);
            }
            if (!rectF.isEmpty()) {
                b(canvas, rectF, paint);
            }
        } else if (i12 == 4) {
            if (this.f42053m) {
                paint2.setAlpha((int) (this.f42043c * 102.0f));
                c(canvas, rectF);
            }
            if (!rectF.isEmpty()) {
                b(canvas, rectF, paint);
            }
        } else {
            RectF rectF3 = this.f42048h;
            if (i12 == 3) {
                if (this.f42053m) {
                    c(canvas, rectF);
                }
                paint.setAlpha((int) (this.f42043c * 255.0f));
                if (!rectF.isEmpty()) {
                    b(canvas, rectF, paint);
                }
                paint.setAlpha(CommonSearchBar.STROKE_ALPHA_OPAQUE - ((int) (this.f42043c * 255.0f)));
                if (!rectF3.isEmpty()) {
                    b(canvas, rectF3, paint);
                }
            } else if (i12 == 2) {
                if (!rectF.isEmpty()) {
                    float fWidth = (rectF.width() / 2.0f) * this.f42043c;
                    float fHeight = (rectF.height() / 2.0f) * this.f42043c;
                    rectF2.set(rectF.centerX(), rectF.centerY(), rectF.centerX(), rectF.centerY());
                    rectF2.inset(-fWidth, -fHeight);
                    if (this.f42053m) {
                        c(canvas, rectF2);
                    }
                    b(canvas, rectF2, paint);
                } else if (this.f42053m) {
                    c(canvas, rectF);
                }
                if (!rectF3.isEmpty()) {
                    float fWidth2 = (rectF3.width() / 2.0f) * this.f42043c;
                    float fHeight2 = (rectF3.height() / 2.0f) * this.f42043c;
                    rectF2.set(rectF3);
                    rectF2.inset(fWidth2, fHeight2);
                    b(canvas, rectF2, paint);
                }
            } else if (i12 == 1) {
                if (rectF.isEmpty()) {
                    rectF2.setEmpty();
                } else if (rectF3.isEmpty()) {
                    rectF2.set(rectF);
                } else {
                    float f12 = rectF3.left;
                    float f13 = rectF.left - f12;
                    float f14 = this.f42043c;
                    float f15 = (f13 * f14) + f12;
                    float f16 = rectF3.top;
                    float fA = androidx.appcompat.graphics.drawable.a.a(rectF.top, f16, f14, f16);
                    float f17 = rectF3.right;
                    float fA2 = androidx.appcompat.graphics.drawable.a.a(rectF.right, f17, f14, f17);
                    float f18 = rectF3.bottom;
                    rectF2.set(f15, fA, fA2, androidx.appcompat.graphics.drawable.a.a(rectF.bottom, f18, f14, f18));
                }
                if (this.f42053m) {
                    c(canvas, rectF2);
                }
                b(canvas, rectF2, paint);
            }
        }
        RectF rectF4 = this.f42041a;
        RectF rectF5 = this.f42050j;
        if (DEBUG) {
            Paint paint3 = this.f42061u;
            paint3.setPathEffect(null);
            paint3.setColor(-3732992);
            rectF2.set(ag1.a.f559a);
            q.f(rectF5, rectF2, rectF4);
            canvas.drawRect(rectF4, paint3);
            paint3.setColor(-2986033);
            float f19 = ag1.a.f560b / 2.0f;
            float f22 = ag1.a.f561c / 2.0f;
            rectF2.set(0.5f - f19, 0.5f - f22, f19 + 0.5f, f22 + 0.5f);
            q.f(rectF5, rectF2, rectF4);
            canvas.drawRect(rectF4, paint3);
            this.f42046f.getClass();
            this.f42046f.getClass();
            paint3.setPathEffect(this.B);
            this.f42046f.getClass();
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0241  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z12;
        if (this.A) {
            int action = motionEvent.getAction();
            RectF rectF = this.f42049i;
            if (action == 0) {
                this.f42047g = false;
                this.f42062v = false;
                this.f42063w = (int) motionEvent.getX();
                int y12 = (int) motionEvent.getY();
                this.f42064x = y12;
                float f12 = this.f42063w;
                float f13 = y12;
                int i12 = DetectRegion.f41908a;
                DetectRegion.Point point = DetectRegion.Point.NULL;
                float f14 = rectF.left;
                float f15 = DetectRegion.f41908a;
                if (f12 > f14 - f15 && f12 < rectF.right + f15) {
                    float f16 = rectF.top;
                    if (f13 > f16 - f15 && f13 < rectF.bottom + f15) {
                        float fA = DetectRegion.a(f14, (rectF.height() / 2.0f) + f16, f12, f13);
                        if (fA < Float.MAX_VALUE) {
                            point = DetectRegion.Point.LEFT;
                        } else {
                            fA = Float.MAX_VALUE;
                        }
                        float fA2 = DetectRegion.a((rectF.width() / 2.0f) + rectF.left, rectF.top, f12, f13);
                        if (fA2 < fA) {
                            point = DetectRegion.Point.TOP;
                            fA = fA2;
                        }
                        float fA3 = DetectRegion.a(rectF.right, (rectF.height() / 2.0f) + rectF.top, f12, f13);
                        if (fA3 < fA) {
                            point = DetectRegion.Point.RIGHT;
                            fA = fA3;
                        }
                        float fA4 = DetectRegion.a((rectF.width() / 2.0f) + rectF.left, rectF.height() + rectF.top, f12, f13);
                        if (fA4 < fA) {
                            point = DetectRegion.Point.BOTTOM;
                            fA = fA4;
                        }
                        float fA5 = DetectRegion.a((rectF.width() / 2.0f) + rectF.left, (rectF.height() / 2.0f) + rectF.top, f12, f13);
                        if (fA5 < fA) {
                            point = DetectRegion.Point.CENTER;
                            fA = fA5;
                        }
                        float fA6 = DetectRegion.a(rectF.left, rectF.top, f12, f13);
                        if (fA6 < fA) {
                            point = DetectRegion.Point.LEFT_TOP;
                            fA = fA6;
                        }
                        float fA7 = DetectRegion.a(rectF.left, rectF.height() + rectF.top, f12, f13);
                        if (fA7 < fA) {
                            point = DetectRegion.Point.LEFT_BOTTOM;
                            fA = fA7;
                        }
                        float fA8 = DetectRegion.a(rectF.right, rectF.top, f12, f13);
                        if (fA8 < fA) {
                            point = DetectRegion.Point.RIGHT_TOP;
                            fA = fA8;
                        }
                        if (DetectRegion.a(rectF.right, rectF.height() + rectF.top, f12, f13) < fA) {
                            point = DetectRegion.Point.RIGHT_BOTTOM;
                        }
                    }
                }
                this.f42065y = point;
                this.isMove = false;
                this.mTotalDX = 0.0f;
                this.mTotalDY = 0.0f;
                this.mLastX = motionEvent.getX();
                this.mLastY = motionEvent.getY();
                return true;
            }
            if (action != 1) {
                if (action == 2) {
                    if (!this.f42047g) {
                        float x12 = motionEvent.getX() - this.mLastX;
                        float y13 = motionEvent.getY() - this.mLastY;
                        if (this.f42052l) {
                            RectF rectF2 = null;
                            switch (a.f42067a[this.f42065y.ordinal()]) {
                                case 1:
                                    rectF.left += x12;
                                    z12 = true;
                                    break;
                                case 2:
                                    rectF.top += y13;
                                    z12 = true;
                                    break;
                                case 3:
                                    rectF.right += x12;
                                    z12 = true;
                                    break;
                                case 4:
                                    rectF.bottom += y13;
                                    z12 = true;
                                    break;
                                case 5:
                                    rectF.left += x12;
                                    rectF.top += y13;
                                    z12 = true;
                                    break;
                                case 6:
                                    rectF.right += x12;
                                    rectF.top += y13;
                                    z12 = true;
                                    break;
                                case 7:
                                    rectF.left += x12;
                                    rectF.bottom += y13;
                                    z12 = true;
                                    break;
                                case 8:
                                    rectF.right += x12;
                                    rectF.bottom += y13;
                                    z12 = true;
                                    break;
                                case 9:
                                    rectF2 = new RectF(rectF);
                                    rectF.left += x12;
                                    rectF.top += y13;
                                    rectF.right += x12;
                                    rectF.bottom += y13;
                                    z12 = true;
                                    break;
                                default:
                                    c cVar = this.f42066z;
                                    if (cVar != null) {
                                        int i13 = (int) y13;
                                        bg1.b.a aVar = ((bg1.b) cVar).f5914b;
                                        if (aVar != null) {
                                            k kVar = (k) aVar;
                                            if (kVar.f41993d.getHeight() > kVar.f41992c.getHeight()) {
                                                kVar.f41992c.setCenter(false);
                                                kVar.f41992c.moveChildBy(i13);
                                                Rect rect = k.f41989w;
                                                kVar.c(rect);
                                                kVar.f42006q.f5913a.setImageViewRect(rect);
                                            }
                                        }
                                    }
                                    z12 = false;
                                    break;
                            }
                            float f17 = rectF.left;
                            Rect rect2 = this.f42058r;
                            int i14 = rect2.left;
                            int i15 = G;
                            float f18 = i14 + i15;
                            if (f17 < f18) {
                                rectF.left = f18;
                            }
                            float f19 = rectF.top;
                            float f22 = rect2.top + i15;
                            if (f19 < f22) {
                                rectF.top = f22;
                            }
                            float f23 = rectF.right;
                            float f24 = rect2.right - i15;
                            if (f23 > f24) {
                                rectF.right = f24;
                            }
                            float f25 = rectF.bottom;
                            float f26 = rect2.bottom - i15;
                            if (f25 > f26) {
                                rectF.bottom = f26;
                            }
                            if (this.f42065y == DetectRegion.Point.CENTER && rectF2 != null) {
                                float f27 = rectF.left;
                                if (f27 == f18) {
                                    rectF.right = rectF2.width() + f27;
                                }
                                float f28 = rectF.right;
                                if (f28 == rect2.right - i15) {
                                    rectF.left = f28 - rectF2.width();
                                }
                                float f29 = rectF.top;
                                if (f29 == rect2.top + i15) {
                                    rectF.bottom = rectF2.height() + f29;
                                }
                                float f32 = rectF.bottom;
                                if (f32 == rect2.bottom - i15) {
                                    rectF.top = f32 - rectF2.height();
                                }
                            }
                            int i16 = CORNER_WIDTH * 2;
                            DetectRegion.Point point2 = this.f42065y;
                            if (point2 == DetectRegion.Point.LEFT || point2 == DetectRegion.Point.LEFT_TOP || point2 == DetectRegion.Point.LEFT_BOTTOM) {
                                float f33 = i16;
                                if (rectF.width() < f33) {
                                    rectF.left = rectF.right - f33;
                                }
                            }
                            DetectRegion.Point point3 = this.f42065y;
                            if (point3 == DetectRegion.Point.TOP || point3 == DetectRegion.Point.LEFT_TOP || point3 == DetectRegion.Point.RIGHT_TOP) {
                                float f34 = i16;
                                if (rectF.height() < f34) {
                                    rectF.top = rectF.bottom - f34;
                                }
                            }
                            DetectRegion.Point point4 = this.f42065y;
                            if (point4 == DetectRegion.Point.RIGHT || point4 == DetectRegion.Point.RIGHT_TOP || point4 == DetectRegion.Point.RIGHT_BOTTOM) {
                                float f35 = i16;
                                if (rectF.width() < f35) {
                                    rectF.right = rectF.left + f35;
                                }
                            }
                            DetectRegion.Point point5 = this.f42065y;
                            if (point5 == DetectRegion.Point.BOTTOM || point5 == DetectRegion.Point.LEFT_BOTTOM || point5 == DetectRegion.Point.RIGHT_BOTTOM) {
                                float f36 = i16;
                                if (rectF.height() < f36) {
                                    rectF.bottom = rectF.top + f36;
                                }
                            }
                            this.f42055o.cancel();
                            RectF rectF3 = this.f42044d;
                            if (rectF3 != null) {
                                float f37 = rectF.left;
                                RectF rectF4 = this.f42050j;
                                rectF3.left = (f37 - rectF4.left) / rectF4.width();
                                this.f42044d.right = (rectF.right - rectF4.left) / rectF4.width();
                                this.f42044d.top = (rectF.top - rectF4.top) / rectF4.height();
                                this.f42044d.bottom = (rectF.bottom - rectF4.top) / rectF4.height();
                            }
                            d();
                            this.f42062v = z12;
                        }
                        float f38 = this.mTotalDX + x12;
                        this.mTotalDX = f38;
                        this.mTotalDY += y13;
                        Application applicationA = am1.d.f654b.a();
                        if ((applicationA == null ? 0 : (int) (f38 / applicationA.getResources().getDisplayMetrics().density)) <= 2) {
                            float f39 = this.mTotalDY;
                            Application applicationA2 = am1.d.f654b.a();
                            if ((applicationA2 != null ? (int) (f39 / applicationA2.getResources().getDisplayMetrics().density) : 0) > 2) {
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
            if (!this.f42047g) {
                if (!this.isMove) {
                    a(this.f42063w, this.f42064x);
                    return true;
                }
                if (this.f42062v && this.f42052l) {
                    c cVar2 = this.f42066z;
                    RectF rectF5 = this.f42044d;
                    bg1.b.a aVar2 = ((bg1.b) cVar2).f5914b;
                    if (aVar2 != null) {
                        IrpPresenter irpPresenter = ((k) aVar2).f41991b;
                        irpPresenter.getClass();
                        if (rectF5 != null) {
                            xf1.f.f72972a.g(n.f42014d, "PartEdited", xf1.f.a(new String[0]));
                            irpPresenter.getClass();
                            HashMap map = new HashMap();
                            if (irpPresenter.f41922h.f52198d != null) {
                                try {
                                    irpPresenter.f41936v.f42003n.c(rectF5);
                                } catch (Exception e12) {
                                    e12.printStackTrace();
                                }
                                String strD = IrpPresenter.d(rectF5, irpPresenter.f41922h.c(), irpPresenter.f41922h.b());
                                map.put("region", strD);
                                irpPresenter.f41936v.a("ImageSearch.result.regionEditor", map);
                                k kVar2 = irpPresenter.f41936v;
                                com.aliexpress.module.imagesearch.irp.a aVar3 = kVar2.f42011v;
                                if (aVar3 != null) {
                                    aVar3.d(strD);
                                } else {
                                    ig1.a aVar4 = kVar2.f42004o;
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
        this.f42066z = cVar;
    }

    public void setClickCallback(b bVar) {
    }

    public void setDetectResultModel(bg1.a aVar) {
        this.f42046f = aVar;
    }

    public void setDrawOtherPart(boolean z12) {
    }

    public void setDrawShadow(boolean z12) {
        this.f42053m = z12;
    }

    public void setEditable(boolean z12) {
        this.f42052l = z12;
    }

    public void setImageSourceDetectRect(Rect rect) {
        this.f42057q.set(rect);
        d();
    }

    public void setImageSourceRect(Rect rect) {
        this.f42056p.set(rect);
        d();
    }

    public void setImageViewRect(Rect rect) {
        this.f42058r.set(rect);
        d();
    }

    public void setIndependentCurrentRect(RectF rectF) {
        this.f42044d.set(rectF);
        d();
    }

    public void setTouchable(boolean z12) {
        this.A = z12;
    }

    public void updateBean(@Nullable bg1.a.b bVar, int i12) {
        e(null, bVar, false, i12);
    }

    public void updateRect(RectF rectF, boolean z12) {
        e(rectF, null, z12, 0);
    }

    public void updateRectWithAnim(RectF rectF, boolean z12, int i12) {
        e(rectF, null, z12, i12);
    }

    public DetectView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DetectView(Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f42041a = new RectF();
        this.f42042b = new RectF();
        this.f42044d = null;
        this.f42045e = null;
        this.f42047g = false;
        this.f42048h = new RectF();
        this.f42049i = new RectF();
        this.f42050j = new RectF();
        this.f42051k = new RectF();
        this.f42052l = false;
        this.f42053m = true;
        this.f42054n = 0;
        d dVar = new d();
        this.f42055o = dVar;
        this.f42056p = new Rect();
        this.f42057q = new Rect();
        this.f42058r = new Rect();
        Paint paint = new Paint();
        this.f42059s = paint;
        Paint paint2 = new Paint();
        this.f42060t = paint2;
        Paint paint3 = new Paint();
        Paint paint4 = new Paint();
        Paint paint5 = new Paint();
        Paint paint6 = new Paint();
        this.f42061u = paint6;
        this.isMove = false;
        this.mLastX = 0.0f;
        this.mLastY = 0.0f;
        this.mTotalDX = 0.0f;
        this.mTotalDY = 0.0f;
        this.f42062v = false;
        this.A = true;
        this.B = new DashPathEffect(new float[]{8.0f, 8.0f, 8.0f, 8.0f}, 0.0f);
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setAlpha(231);
        float f12 = C;
        paint.setStrokeWidth(f12);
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
        paint4.setStrokeWidth(f12);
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
