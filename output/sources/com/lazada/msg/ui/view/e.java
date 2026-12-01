package com.lazada.msg.ui.view;

import android.annotation.SuppressLint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Message;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.widget.Scroller;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f48399v = ViewConfiguration.getLongPressTimeout();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f48400w = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Scroller f48401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f48402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f48403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f48404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f48405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public VelocityTracker f48406f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f48407g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f48408h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PointF f48409i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f48410j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f48411k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a f48412l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f48413m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f48414n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f48415o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f48416p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public MotionEvent f48417q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public MotionEvent f48418r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f48419s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f48420t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public b f48421u;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MultiTransformImageView f48422a;

        public a(MultiTransformImageView multiTransformImageView) {
            this.f48422a = multiTransformImageView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-179986527")) {
                iSurgeon.surgeon$dispatch("-179986527", new Object[]{this});
                return;
            }
            e eVar = e.this;
            if (!eVar.f48401a.computeScrollOffset()) {
                eVar.getClass();
                return;
            }
            int currX = eVar.f48401a.getCurrX();
            int currY = eVar.f48401a.getCurrY();
            float f12 = currX;
            float f13 = f12 - eVar.f48413m;
            float f14 = currY;
            float f15 = f14 - eVar.f48414n;
            eVar.f48413m = f12;
            eVar.f48414n = f14;
            MultiTransformImageView multiTransformImageView = this.f48422a;
            multiTransformImageView.postTranslateCenter(f13, f15);
            multiTransformImageView.post(this);
        }
    }

    public class b extends Handler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "707706670")) {
                iSurgeon.surgeon$dispatch("707706670", new Object[]{this, message});
                return;
            }
            int i12 = message.what;
            e eVar = e.this;
            if (i12 == 2) {
                e.a(eVar);
            } else {
                if (i12 == 3) {
                    return;
                }
                throw new RuntimeException("Unknown message " + message);
            }
        }
    }

    public interface c {
    }

    public interface d {
    }

    /* JADX INFO: renamed from: com.lazada.msg.ui.view.e$e, reason: collision with other inner class name */
    public interface InterfaceC0394e {
    }

    public interface f {
    }

    static {
        ViewConfiguration.getDoubleTapTimeout();
    }

    public static void a(e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "678843274")) {
            iSurgeon.surgeon$dispatch("678843274", new Object[]{eVar});
        } else {
            eVar.f48421u.removeMessages(3);
            eVar.f48415o = true;
        }
    }

    public final float b(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1312386723")) {
            return ((Float) iSurgeon.surgeon$dispatch("1312386723", new Object[]{this, motionEvent})).floatValue();
        }
        float x12 = motionEvent.getX(0) - motionEvent.getX(1);
        float y12 = motionEvent.getY(0) - motionEvent.getY(1);
        return (float) Math.sqrt((y12 * y12) + (x12 * x12));
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:180:0x033d  */
    /* JADX WARN: Code duplicated, block: B:183:0x0353  */
    /* JADX WARN: Code duplicated, block: B:185:0x035b  */
    /* JADX WARN: Code duplicated, block: B:187:0x035f  */
    /* JADX WARN: Code duplicated, block: B:200:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:238:? A[RETURN, SYNTHETIC] */
    @SuppressLint({"InlinedApi"})
    public final void c(MultiTransformImageView multiTransformImageView, MotionEvent motionEvent) {
        boolean zBooleanValue;
        RectF transformRect;
        int i12;
        int i13;
        int i14;
        int i15;
        String str;
        MotionEvent motionEvent2;
        ISurgeon iSurgeon;
        VelocityTracker velocityTracker;
        int i16;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "122214553")) {
            ((Boolean) iSurgeon2.surgeon$dispatch("122214553", new Object[]{this, multiTransformImageView, motionEvent})).getClass();
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-851386134")) {
            iSurgeon3.surgeon$dispatch("-851386134", new Object[]{this, motionEvent});
        } else {
            if (this.f48406f == null) {
                this.f48406f = VelocityTracker.obtain();
            }
            this.f48406f.addMovement(motionEvent);
        }
        int action = motionEvent.getAction() & CommonSearchBar.STROKE_ALPHA_OPAQUE;
        Scroller scroller = this.f48401a;
        b bVar = this.f48421u;
        if (action == 0) {
            this.f48407g = 1;
            if (multiTransformImageView.getTransformRect() != null) {
                float fWidth = multiTransformImageView.getTransformRect().width();
                float fHeight = multiTransformImageView.getTransformRect().height();
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-472699960")) {
                    zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("-472699960", new Object[]{Float.valueOf(fWidth), Float.valueOf(fHeight)})).booleanValue();
                } else {
                    zBooleanValue = fWidth * 1.78f < fHeight;
                }
                if (zBooleanValue) {
                    this.f48407g = 0;
                } else if (this.f48419s && multiTransformImageView.getDrawable() != null && (multiTransformImageView.getZoomScale() > 1.0f || multiTransformImageView.getZoomScale() < 1.0f)) {
                    this.f48407g = 0;
                }
            } else if (this.f48419s) {
                this.f48407g = 0;
            }
            MotionEvent motionEvent3 = this.f48417q;
            if (motionEvent3 != null) {
                motionEvent3.recycle();
            }
            this.f48417q = MotionEvent.obtain(motionEvent);
            this.f48416p = true;
            this.f48415o = false;
            if (this.f48420t) {
                bVar.removeMessages(2);
                bVar.sendEmptyMessageAtTime(2, this.f48417q.getDownTime() + ((long) f48400w) + ((long) f48399v));
            }
            this.f48413m = motionEvent.getX();
            this.f48414n = motionEvent.getY();
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "1920865977")) {
                iSurgeon5.surgeon$dispatch("1920865977", new Object[]{this, multiTransformImageView});
                return;
            }
            scroller.forceFinished(true);
            a aVar = this.f48412l;
            if (aVar != null) {
                multiTransformImageView.removeCallbacks(aVar);
                return;
            }
            return;
        }
        if (action == 1) {
            this.f48407g = 0;
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            if (!this.f48415o) {
                if (!this.f48416p && this.f48408h == 1) {
                    this.f48406f.computeCurrentVelocity(1000, this.f48405e);
                    int xVelocity = (int) this.f48406f.getXVelocity();
                    int yVelocity = (int) this.f48406f.getYVelocity();
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon6, "1756287458")) {
                        iSurgeon6.surgeon$dispatch("1756287458", new Object[]{this, multiTransformImageView, Integer.valueOf(xVelocity), Integer.valueOf(yVelocity)});
                    } else {
                        int iAbs = Math.abs(yVelocity);
                        int i17 = this.f48404d;
                        if ((iAbs >= i17 || Math.abs(xVelocity) <= i17) && (transformRect = multiTransformImageView.getTransformRect()) != null) {
                            int iMax = (int) Math.max(0.0f, transformRect.width() - multiTransformImageView.getWidth());
                            int iMax2 = (int) Math.max(0.0f, transformRect.height() - multiTransformImageView.getHeight());
                            if (xVelocity <= 0) {
                                i13 = -iMax;
                                i12 = 0;
                            } else {
                                i12 = iMax;
                                i13 = 0;
                            }
                            if (yVelocity <= 0) {
                                i15 = -iMax2;
                                i14 = 0;
                            } else {
                                i14 = iMax2;
                                i15 = 0;
                            }
                            if (this.f48412l == null) {
                                this.f48412l = new a(multiTransformImageView);
                            }
                            this.f48413m = 0.0f;
                            this.f48414n = 0.0f;
                            str = "-1006232417";
                            scroller.fling(0, 0, xVelocity, yVelocity, i13, i12, i15, i14);
                            multiTransformImageView.post(this.f48412l);
                        }
                    }
                }
                motionEvent2 = this.f48418r;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                this.f48418r = motionEventObtain;
                bVar.removeMessages(1);
                bVar.removeMessages(2);
                this.f48408h = 0;
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, str)) {
                    iSurgeon.surgeon$dispatch(str, new Object[]{this});
                    return;
                }
                velocityTracker = this.f48406f;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f48406f = 0;
                    return;
                }
                return;
            }
            bVar.removeMessages(3);
            this.f48415o = false;
            str = "-1006232417";
            motionEvent2 = this.f48418r;
            if (motionEvent2 != null) {
                motionEvent2.recycle();
            }
            this.f48418r = motionEventObtain;
            bVar.removeMessages(1);
            bVar.removeMessages(2);
            this.f48408h = 0;
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, str)) {
                iSurgeon.surgeon$dispatch(str, new Object[]{this});
                return;
            }
            velocityTracker = this.f48406f;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f48406f = 0;
                return;
            }
            return;
        }
        PointF pointF = this.f48409i;
        if (action != 2) {
            if (action == 3) {
                this.f48407g = 0;
                ISurgeon iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "-61822727")) {
                    iSurgeon7.surgeon$dispatch("-61822727", new Object[]{this});
                    return;
                }
                bVar.removeMessages(1);
                bVar.removeMessages(2);
                bVar.removeMessages(3);
                this.f48416p = false;
                if (this.f48415o) {
                    this.f48415o = false;
                }
                ISurgeon iSurgeon8 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon8, "-1006232417")) {
                    iSurgeon8.surgeon$dispatch("-1006232417", new Object[]{this});
                    return;
                }
                VelocityTracker velocityTracker2 = this.f48406f;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f48406f = null;
                    return;
                }
                return;
            }
            if (action != 5) {
                if (action == 6 && motionEvent.getPointerCount() == 2 && this.f48408h == 2) {
                    if (multiTransformImageView.getZoomScale() < multiTransformImageView.minZoomScale()) {
                        multiTransformImageView.animationZoomTo(multiTransformImageView.minZoomScale(), multiTransformImageView.getWidth() / 2, multiTransformImageView.getHeight() / 2, 200.0f);
                        return;
                    } else {
                        if (multiTransformImageView.getZoomScale() > multiTransformImageView.maxZoomScale()) {
                            multiTransformImageView.animationZoomTo(multiTransformImageView.maxZoomScale(), multiTransformImageView.getWidth() / 2, multiTransformImageView.getHeight() / 2, 200.0f);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            if (this.f48408h == 4 || motionEvent.getPointerCount() != 2 || multiTransformImageView.getDrawable() == null) {
                return;
            }
            this.f48408h = 2;
            this.f48410j = b(motionEvent);
            this.f48411k = multiTransformImageView.getZoomScale();
            ISurgeon iSurgeon9 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon9, "1655226801")) {
                iSurgeon9.surgeon$dispatch("1655226801", new Object[]{this, pointF, motionEvent});
                return;
            } else if (motionEvent.getPointerCount() == 1) {
                pointF.set(motionEvent.getX(), motionEvent.getY());
                return;
            } else {
                pointF.set((motionEvent.getX(0) + motionEvent.getX(1)) / 2.0f, (motionEvent.getY(0) + motionEvent.getY(1)) / 2.0f);
                return;
            }
        }
        if (this.f48415o) {
            return;
        }
        float x12 = motionEvent.getX();
        float y12 = motionEvent.getY();
        float f12 = x12 - this.f48413m;
        float f13 = y12 - this.f48414n;
        float fAbs = Math.abs(f12);
        float fAbs2 = Math.abs(f13);
        int i18 = (int) ((fAbs2 * fAbs2) + (fAbs * fAbs));
        boolean z12 = this.f48416p;
        int i19 = this.f48403c;
        if (z12 && i18 > i19) {
            this.f48413m = x12;
            this.f48414n = y12;
            this.f48416p = false;
            bVar.removeMessages(3);
            bVar.removeMessages(2);
        }
        if (this.f48408h != 0) {
            i16 = 1;
        } else {
            if (this.f48407g == 1 && fAbs2 > fAbs) {
                this.f48407g = 2;
            }
            if (i18 <= i19) {
                i16 = 1;
            } else if (multiTransformImageView.getTransformRect() == null || (multiTransformImageView.getTransformRect() != null && multiTransformImageView.getTransformRect().width() <= multiTransformImageView.getWidth() && fAbs > fAbs2)) {
                i16 = 1;
                this.f48408h = 3;
                this.f48413m = x12;
            } else {
                if (this.f48407g == 2 && ((multiTransformImageView.getTransformRect() == null || multiTransformImageView.getTransformRect().height() <= multiTransformImageView.getHeight()) && fAbs2 > fAbs)) {
                    this.f48408h = 4;
                } else if (multiTransformImageView.getDrawable() != null) {
                    i16 = 1;
                    this.f48408h = 1;
                }
                i16 = 1;
            }
        }
        int i22 = this.f48408h;
        if (i22 != i16) {
            if (i22 == 3) {
                motionEvent.getRawX();
                this.f48413m = motionEvent.getRawX();
                return;
            } else {
                if (i22 == 2 && motionEvent.getPointerCount() == 2) {
                    multiTransformImageView.zoomToSpecial((b(motionEvent) / this.f48410j) * this.f48411k, pointF.x, pointF.y);
                    return;
                }
                return;
            }
        }
        this.f48413m = x12;
        this.f48414n = y12;
        int iPostTranslateCenter = multiTransformImageView.postTranslateCenter(f12, f13);
        float f14 = this.f48402b;
        if (fAbs > f14 && fAbs > fAbs2) {
            if ((f12 <= 0.0f || (TransformImageView.LEFT_EDGE_REACHED & iPostTranslateCenter) == 0) && (f12 >= 0.0f || (iPostTranslateCenter & TransformImageView.RIGHT_EDGE_REACHED) == 0)) {
                return;
            }
            this.f48408h = 3;
            this.f48413m = motionEvent.getRawX();
            return;
        }
        if (this.f48407g == 0 || fAbs2 <= f14 || fAbs2 <= fAbs) {
            return;
        }
        if ((f13 <= 0.0f || (TransformImageView.TOP_EDGE_REACHED & iPostTranslateCenter) == 0) && (f13 >= 0.0f || (iPostTranslateCenter & TransformImageView.BOTTOM_EDGE_REACHED) == 0)) {
            return;
        }
        this.f48407g = 2;
        this.f48408h = 4;
    }

    public final void d(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "652871811")) {
            iSurgeon.surgeon$dispatch("652871811", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f48420t = z12;
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-655934998")) {
            iSurgeon.surgeon$dispatch("-655934998", new Object[]{this, null});
        }
    }

    public final void f(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "606478522")) {
            iSurgeon.surgeon$dispatch("606478522", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f48419s = z12;
        }
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-789832516")) {
            iSurgeon.surgeon$dispatch("-789832516", new Object[]{this, null});
        }
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "433584984")) {
            iSurgeon.surgeon$dispatch("433584984", new Object[]{this, null});
        }
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-878938024")) {
            iSurgeon.surgeon$dispatch("-878938024", new Object[]{this, null});
        }
    }
}
