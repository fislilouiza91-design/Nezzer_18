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
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final int v = ViewConfiguration.getLongPressTimeout();
    public static final int w = ViewConfiguration.getTapTimeout();
    public Scroller a;
    public int b;
    public int c;
    public int d;
    public int e;
    public VelocityTracker f;
    public int g;
    public int h;
    public PointF i;
    public float j;
    public float k;
    public a l;
    public float m;
    public float n;
    public boolean o;
    public boolean p;
    public MotionEvent q;
    public MotionEvent r;
    public boolean s;
    public boolean t;
    public b u;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final MultiTransformImageView a;

        public a(MultiTransformImageView multiTransformImageView) {
            this.a = multiTransformImageView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-179986527")) {
                iSurgeon.surgeon$dispatch("-179986527", new Object[]{this});
                return;
            }
            e eVar = e.this;
            if (!eVar.a.computeScrollOffset()) {
                eVar.getClass();
                return;
            }
            int currX = eVar.a.getCurrX();
            int currY = eVar.a.getCurrY();
            float f = currX;
            float f2 = f - eVar.m;
            float f3 = currY;
            float f4 = f3 - eVar.n;
            eVar.m = f;
            eVar.n = f3;
            MultiTransformImageView multiTransformImageView = this.a;
            multiTransformImageView.postTranslateCenter(f2, f4);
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
            int i = message.what;
            e eVar = e.this;
            if (i == 2) {
                e.a(eVar);
            } else {
                if (i == 3) {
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
    public interface InterfaceC0049e {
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
            eVar.u.removeMessages(3);
            eVar.o = true;
        }
    }

    public final float b(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1312386723")) {
            return ((Float) iSurgeon.surgeon$dispatch("1312386723", new Object[]{this, motionEvent})).floatValue();
        }
        float x = motionEvent.getX(0) - motionEvent.getX(1);
        float y = motionEvent.getY(0) - motionEvent.getY(1);
        return (float) Math.sqrt((y * y) + (x * x));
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
        int i;
        int i2;
        int i3;
        int i4;
        String str;
        MotionEvent motionEvent2;
        ISurgeon iSurgeon;
        VelocityTracker velocityTracker;
        int i5;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "122214553")) {
            ((Boolean) iSurgeon2.surgeon$dispatch("122214553", new Object[]{this, multiTransformImageView, motionEvent})).getClass();
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-851386134")) {
            iSurgeon3.surgeon$dispatch("-851386134", new Object[]{this, motionEvent});
        } else {
            if (this.f == null) {
                this.f = VelocityTracker.obtain();
            }
            this.f.addMovement(motionEvent);
        }
        int action = motionEvent.getAction() & 255;
        Scroller scroller = this.a;
        b bVar = this.u;
        if (action == 0) {
            this.g = 1;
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
                    this.g = 0;
                } else if (this.s && multiTransformImageView.getDrawable() != null && (multiTransformImageView.getZoomScale() > 1.0f || multiTransformImageView.getZoomScale() < 1.0f)) {
                    this.g = 0;
                }
            } else if (this.s) {
                this.g = 0;
            }
            MotionEvent motionEvent3 = this.q;
            if (motionEvent3 != null) {
                motionEvent3.recycle();
            }
            this.q = MotionEvent.obtain(motionEvent);
            this.p = true;
            this.o = false;
            if (this.t) {
                bVar.removeMessages(2);
                bVar.sendEmptyMessageAtTime(2, this.q.getDownTime() + ((long) w) + ((long) v));
            }
            this.m = motionEvent.getX();
            this.n = motionEvent.getY();
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "1920865977")) {
                iSurgeon5.surgeon$dispatch("1920865977", new Object[]{this, multiTransformImageView});
                return;
            }
            scroller.forceFinished(true);
            a aVar = this.l;
            if (aVar != null) {
                multiTransformImageView.removeCallbacks(aVar);
                return;
            }
            return;
        }
        if (action == 1) {
            this.g = 0;
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            if (!this.o) {
                if (!this.p && this.h == 1) {
                    this.f.computeCurrentVelocity(1000, this.e);
                    int xVelocity = (int) this.f.getXVelocity();
                    int yVelocity = (int) this.f.getYVelocity();
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon6, "1756287458")) {
                        iSurgeon6.surgeon$dispatch("1756287458", new Object[]{this, multiTransformImageView, Integer.valueOf(xVelocity), Integer.valueOf(yVelocity)});
                    } else {
                        int iAbs = Math.abs(yVelocity);
                        int i6 = this.d;
                        if ((iAbs >= i6 || Math.abs(xVelocity) <= i6) && (transformRect = multiTransformImageView.getTransformRect()) != null) {
                            int iMax = (int) Math.max(BitmapDescriptorFactory.HUE_RED, transformRect.width() - multiTransformImageView.getWidth());
                            int iMax2 = (int) Math.max(BitmapDescriptorFactory.HUE_RED, transformRect.height() - multiTransformImageView.getHeight());
                            if (xVelocity <= 0) {
                                i2 = -iMax;
                                i = 0;
                            } else {
                                i = iMax;
                                i2 = 0;
                            }
                            if (yVelocity <= 0) {
                                i4 = -iMax2;
                                i3 = 0;
                            } else {
                                i3 = iMax2;
                                i4 = 0;
                            }
                            if (this.l == null) {
                                this.l = new a(multiTransformImageView);
                            }
                            this.m = BitmapDescriptorFactory.HUE_RED;
                            this.n = BitmapDescriptorFactory.HUE_RED;
                            str = "-1006232417";
                            scroller.fling(0, 0, xVelocity, yVelocity, i2, i, i4, i3);
                            multiTransformImageView.post(this.l);
                        }
                    }
                }
                motionEvent2 = this.r;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                this.r = motionEventObtain;
                bVar.removeMessages(1);
                bVar.removeMessages(2);
                this.h = 0;
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, str)) {
                    iSurgeon.surgeon$dispatch(str, new Object[]{this});
                    return;
                }
                velocityTracker = this.f;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f = 0;
                    return;
                }
                return;
            }
            bVar.removeMessages(3);
            this.o = false;
            str = "-1006232417";
            motionEvent2 = this.r;
            if (motionEvent2 != null) {
                motionEvent2.recycle();
            }
            this.r = motionEventObtain;
            bVar.removeMessages(1);
            bVar.removeMessages(2);
            this.h = 0;
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, str)) {
                iSurgeon.surgeon$dispatch(str, new Object[]{this});
                return;
            }
            velocityTracker = this.f;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f = 0;
                return;
            }
            return;
        }
        PointF pointF = this.i;
        if (action != 2) {
            if (action == 3) {
                this.g = 0;
                ISurgeon iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "-61822727")) {
                    iSurgeon7.surgeon$dispatch("-61822727", new Object[]{this});
                    return;
                }
                bVar.removeMessages(1);
                bVar.removeMessages(2);
                bVar.removeMessages(3);
                this.p = false;
                if (this.o) {
                    this.o = false;
                }
                ISurgeon iSurgeon8 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon8, "-1006232417")) {
                    iSurgeon8.surgeon$dispatch("-1006232417", new Object[]{this});
                    return;
                }
                VelocityTracker velocityTracker2 = this.f;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f = null;
                    return;
                }
                return;
            }
            if (action != 5) {
                if (action == 6 && motionEvent.getPointerCount() == 2 && this.h == 2) {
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
            if (this.h == 4 || motionEvent.getPointerCount() != 2 || multiTransformImageView.getDrawable() == null) {
                return;
            }
            this.h = 2;
            this.j = b(motionEvent);
            this.k = multiTransformImageView.getZoomScale();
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
        if (this.o) {
            return;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        float f2 = x - this.m;
        float f3 = y - this.n;
        float fAbs = Math.abs(f2);
        float fAbs2 = Math.abs(f3);
        int i7 = (int) ((fAbs2 * fAbs2) + (fAbs * fAbs));
        boolean z = this.p;
        int i8 = this.c;
        if (z && i7 > i8) {
            this.m = x;
            this.n = y;
            this.p = false;
            bVar.removeMessages(3);
            bVar.removeMessages(2);
        }
        if (this.h != 0) {
            i5 = 1;
        } else {
            if (this.g == 1 && fAbs2 > fAbs) {
                this.g = 2;
            }
            if (i7 <= i8) {
                i5 = 1;
            } else if (multiTransformImageView.getTransformRect() == null || (multiTransformImageView.getTransformRect() != null && multiTransformImageView.getTransformRect().width() <= multiTransformImageView.getWidth() && fAbs > fAbs2)) {
                i5 = 1;
                this.h = 3;
                this.m = x;
            } else {
                if (this.g == 2 && ((multiTransformImageView.getTransformRect() == null || multiTransformImageView.getTransformRect().height() <= multiTransformImageView.getHeight()) && fAbs2 > fAbs)) {
                    this.h = 4;
                } else if (multiTransformImageView.getDrawable() != null) {
                    i5 = 1;
                    this.h = 1;
                }
                i5 = 1;
            }
        }
        int i9 = this.h;
        if (i9 != i5) {
            if (i9 == 3) {
                motionEvent.getRawX();
                this.m = motionEvent.getRawX();
                return;
            } else {
                if (i9 == 2 && motionEvent.getPointerCount() == 2) {
                    multiTransformImageView.zoomToSpecial((b(motionEvent) / this.j) * this.k, pointF.x, pointF.y);
                    return;
                }
                return;
            }
        }
        this.m = x;
        this.n = y;
        int iPostTranslateCenter = multiTransformImageView.postTranslateCenter(f2, f3);
        float f4 = this.b;
        if (fAbs > f4 && fAbs > fAbs2) {
            if ((f2 <= BitmapDescriptorFactory.HUE_RED || (TransformImageView.LEFT_EDGE_REACHED & iPostTranslateCenter) == 0) && (f2 >= BitmapDescriptorFactory.HUE_RED || (iPostTranslateCenter & TransformImageView.RIGHT_EDGE_REACHED) == 0)) {
                return;
            }
            this.h = 3;
            this.m = motionEvent.getRawX();
            return;
        }
        if (this.g == 0 || fAbs2 <= f4 || fAbs2 <= fAbs) {
            return;
        }
        if ((f3 <= BitmapDescriptorFactory.HUE_RED || (TransformImageView.TOP_EDGE_REACHED & iPostTranslateCenter) == 0) && (f3 >= BitmapDescriptorFactory.HUE_RED || (iPostTranslateCenter & TransformImageView.BOTTOM_EDGE_REACHED) == 0)) {
            return;
        }
        this.g = 2;
        this.h = 4;
    }

    public final void d(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "652871811")) {
            iSurgeon.surgeon$dispatch("652871811", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.t = z;
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-655934998")) {
            iSurgeon.surgeon$dispatch("-655934998", new Object[]{this, null});
        }
    }

    public final void f(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "606478522")) {
            iSurgeon.surgeon$dispatch("606478522", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.s = z;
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
