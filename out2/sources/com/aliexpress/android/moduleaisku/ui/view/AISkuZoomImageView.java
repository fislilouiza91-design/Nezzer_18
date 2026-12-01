package com.aliexpress.android.moduleaisku.ui.view;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.OverScroller;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AISkuZoomImageView extends RemoteImageView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final float AUTOMATIC_MIN_ZOOM = -1.0f;
    public float C;
    public boolean C0;
    public final Matrix D;
    public final Matrix E;
    public boolean F;
    public FixedPixel G;
    public FixedPixel H;
    public boolean I;
    public State J;
    public float K;
    public float L;
    public boolean M;
    public float N;
    public float O;
    public float P;
    public float Q;
    public float[] R;
    public i R0;
    public final Context S;
    public int S0;
    public d T;
    public int T0;
    public int U0;
    public int V;
    public int V0;
    public ImageView.ScaleType W;
    public float W0;
    public float X0;
    public float Y0;
    public float Z0;
    public final ScaleGestureDetector a1;
    public final GestureDetector b1;
    public boolean c0;
    public GestureDetector.OnDoubleTapListener c1;
    public View.OnTouchListener d1;

    public enum FixedPixel {
        CENTER,
        TOP_LEFT,
        BOTTOM_RIGHT
    }

    public enum State {
        NONE,
        DRAG,
        ZOOM,
        FLING,
        ANIMATE_ZOOM
    }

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

    @TargetApi(9)
    public class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public OverScroller a;

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-996519175")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-996519175", new Object[]{this})).booleanValue();
            }
            OverScroller overScroller = this.a;
            overScroller.computeScrollOffset();
            return overScroller.computeScrollOffset();
        }

        public final void b(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "435604688")) {
                iSurgeon.surgeon$dispatch("435604688", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8)});
            } else {
                this.a.fling(i, i2, i3, i4, i5, i6, i7, i8);
            }
        }

        public final void c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1599915813")) {
                iSurgeon.surgeon$dispatch("1599915813", new Object[]{this, Boolean.TRUE});
            } else {
                this.a.forceFinished(true);
            }
        }

        public final int d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-338674527") ? ((Integer) iSurgeon.surgeon$dispatch("-338674527", new Object[]{this})).intValue() : this.a.getCurrX();
        }

        public final int e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-338644736") ? ((Integer) iSurgeon.surgeon$dispatch("-338644736", new Object[]{this})).intValue() : this.a.getCurrY();
        }

        public final boolean f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1574995482") ? ((Boolean) iSurgeon.surgeon$dispatch("-1574995482", new Object[]{this})).booleanValue() : this.a.isFinished();
        }
    }

    public class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final long a;
        public final float b;
        public final float c;
        public final float d;
        public final float e;
        public final boolean f;
        public final AccelerateDecelerateInterpolator g = new AccelerateDecelerateInterpolator();
        public final PointF h;
        public final PointF i;

        public c(float f, float f2, float f3, boolean z) {
            AISkuZoomImageView.this.setState(State.ANIMATE_ZOOM);
            this.a = System.currentTimeMillis();
            this.b = AISkuZoomImageView.this.C;
            this.c = f;
            this.f = z;
            PointF pointFJ = AISkuZoomImageView.this.j(f2, f3, false);
            float f4 = pointFJ.x;
            this.d = f4;
            float f5 = pointFJ.y;
            this.e = f5;
            this.h = AISkuZoomImageView.access$2400(AISkuZoomImageView.this, f4, f5);
            this.i = new PointF(AISkuZoomImageView.this.S0 / 2, AISkuZoomImageView.this.T0 / 2);
        }

        /* JADX WARN: Type inference failed for: r5v1, types: [android.widget.ImageView, com.aliexpress.android.moduleaisku.ui.view.AISkuZoomImageView] */
        @Override // java.lang.Runnable
        public final void run() {
            double dA;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1117873942")) {
                iSurgeon.surgeon$dispatch("1117873942", new Object[]{this});
                return;
            }
            ?? r5 = AISkuZoomImageView.this;
            if (r5.getDrawable() == null) {
                r5.setState(State.NONE);
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            float fFloatValue = InstrumentAPI.support(iSurgeon2, "1244815568") ? ((Float) iSurgeon2.surgeon$dispatch("1244815568", new Object[]{this})).floatValue() : this.g.getInterpolation(Math.min(1.0f, (System.currentTimeMillis() - this.a) / 500.0f));
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-883406139")) {
                dA = ((Double) iSurgeon3.surgeon$dispatch("-883406139", new Object[]{this, Float.valueOf(fFloatValue)})).doubleValue();
            } else {
                float f = this.c;
                float f2 = this.b;
                dA = ((double) androidx.appcompat.graphics.drawable.a.a(f, f2, fFloatValue, f2)) / ((double) r5.C);
            }
            r5.h(dA, this.d, this.e, this.f);
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-686253334")) {
                iSurgeon4.surgeon$dispatch("-686253334", new Object[]{this, Float.valueOf(fFloatValue)});
            } else {
                PointF pointF = this.h;
                float f3 = pointF.x;
                PointF pointF2 = this.i;
                float fA = androidx.appcompat.graphics.drawable.a.a(pointF2.x, f3, fFloatValue, f3);
                float f4 = pointF.y;
                float fA2 = androidx.appcompat.graphics.drawable.a.a(pointF2.y, f4, fFloatValue, f4);
                PointF pointFAccess$2400 = AISkuZoomImageView.access$2400(r5, this.d, this.e);
                r5.D.postTranslate(fA - pointFAccess$2400.x, fA2 - pointFAccess$2400.y);
            }
            r5.d();
            r5.setImageMatrix(r5.D);
            AISkuZoomImageView.access$2100(r5);
            if (fFloatValue < 1.0f) {
                AISkuZoomImageView.access$500(r5, this);
            } else {
                r5.setState(State.NONE);
            }
        }
    }

    public class d implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public b a;
        public int b;
        public int c;

        public d(int i, int i2) {
            int imageWidth;
            int i3;
            int imageHeight;
            int i4;
            AISkuZoomImageView.this.setState(State.FLING);
            Context context = AISkuZoomImageView.this.S;
            b bVar = new b();
            bVar.a = new OverScroller(context);
            this.a = bVar;
            AISkuZoomImageView.this.D.getValues(AISkuZoomImageView.this.R);
            int i5 = (int) AISkuZoomImageView.this.R[2];
            int i6 = (int) AISkuZoomImageView.this.R[5];
            if (AISkuZoomImageView.this.getImageWidth() > AISkuZoomImageView.this.S0) {
                imageWidth = AISkuZoomImageView.this.S0 - ((int) AISkuZoomImageView.this.getImageWidth());
                i3 = 0;
            } else {
                imageWidth = i5;
                i3 = imageWidth;
            }
            if (AISkuZoomImageView.this.getImageHeight() > AISkuZoomImageView.this.T0) {
                imageHeight = AISkuZoomImageView.this.T0 - ((int) AISkuZoomImageView.this.getImageHeight());
                i4 = 0;
            } else {
                imageHeight = i6;
                i4 = imageHeight;
            }
            this.a.b(i5, i6, i, i2, imageWidth, i3, imageHeight, i4);
            this.b = i5;
            this.c = i6;
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1952533398")) {
                iSurgeon.surgeon$dispatch("1952533398", new Object[]{this});
            } else if (this.a != null) {
                AISkuZoomImageView.this.setState(State.NONE);
                this.a.c();
            }
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.widget.ImageView, com.aliexpress.android.moduleaisku.ui.view.AISkuZoomImageView] */
        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2006682003")) {
                iSurgeon.surgeon$dispatch("-2006682003", new Object[]{this});
                return;
            }
            ?? r0 = AISkuZoomImageView.this;
            AISkuZoomImageView.access$2100(r0);
            if (this.a.f()) {
                this.a = null;
                return;
            }
            if (this.a.a()) {
                int iD = this.a.d();
                int iE = this.a.e();
                int i = iD - this.b;
                int i2 = iE - this.c;
                this.b = iD;
                this.c = iE;
                r0.D.postTranslate(i, i2);
                r0.e();
                r0.setImageMatrix(r0.D);
                AISkuZoomImageView.access$500(r0, this);
            }
        }
    }

    public class e extends GestureDetector.SimpleOnGestureListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public e() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTap(MotionEvent motionEvent) {
            boolean zOnDoubleTap = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1342825183")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1342825183", new Object[]{this, motionEvent})).booleanValue();
            }
            AISkuZoomImageView aISkuZoomImageView = AISkuZoomImageView.this;
            if (aISkuZoomImageView.isZoomEnabled()) {
                zOnDoubleTap = aISkuZoomImageView.c1 != null ? aISkuZoomImageView.c1.onDoubleTap(motionEvent) : false;
                if (aISkuZoomImageView.J == State.NONE) {
                    AISkuZoomImageView.access$500(aISkuZoomImageView, AISkuZoomImageView.this.new c(aISkuZoomImageView.C == aISkuZoomImageView.L ? aISkuZoomImageView.O : aISkuZoomImageView.L, motionEvent.getX(), motionEvent.getY(), false));
                    return true;
                }
            }
            return zOnDoubleTap;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1022587427")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1022587427", new Object[]{this, motionEvent})).booleanValue();
            }
            AISkuZoomImageView aISkuZoomImageView = AISkuZoomImageView.this;
            if (aISkuZoomImageView.c1 != null) {
                return aISkuZoomImageView.c1.onDoubleTapEvent(motionEvent);
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-961579350")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-961579350", new Object[]{this, motionEvent, motionEvent2, Float.valueOf(f), Float.valueOf(f2)})).booleanValue();
            }
            AISkuZoomImageView aISkuZoomImageView = AISkuZoomImageView.this;
            if (aISkuZoomImageView.T != null) {
                aISkuZoomImageView.T.a();
            }
            aISkuZoomImageView.T = aISkuZoomImageView.new d((int) f, (int) f2);
            AISkuZoomImageView.access$500(aISkuZoomImageView, aISkuZoomImageView.T);
            return super.onFling(motionEvent, motionEvent2, f, f2);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1764977126")) {
                iSurgeon.surgeon$dispatch("1764977126", new Object[]{this, motionEvent});
            } else {
                AISkuZoomImageView.this.performLongClick();
            }
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View, com.aliexpress.android.moduleaisku.ui.view.AISkuZoomImageView] */
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-626578073")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-626578073", new Object[]{this, motionEvent})).booleanValue();
            }
            ?? r0 = AISkuZoomImageView.this;
            return r0.c1 != null ? r0.c1.onSingleTapConfirmed(motionEvent) : r0.performClick();
        }
    }

    public interface f {
    }

    public class g implements View.OnTouchListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final PointF a = new PointF();
        public final PointF b = new PointF();

        public g() {
        }

        /* JADX WARN: Code duplicated, block: B:26:0x00b3  */
        /* JADX WARN: Code duplicated, block: B:28:0x00b9  */
        /* JADX WARN: Type inference failed for: r3v1, types: [android.view.View, android.widget.ImageView, com.aliexpress.android.moduleaisku.ui.view.AISkuZoomImageView] */
        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            float f;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-705200086")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-705200086", new Object[]{this, view, motionEvent})).booleanValue();
            }
            ?? r3 = AISkuZoomImageView.this;
            if (r3.getDrawable() == null) {
                r3.setState(State.NONE);
                return false;
            }
            r3.a1.onTouchEvent(motionEvent);
            r3.b1.onTouchEvent(motionEvent);
            PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
            State state = r3.J;
            State state2 = State.NONE;
            if (state == state2 || r3.J == State.DRAG || r3.J == State.FLING) {
                int action = motionEvent.getAction();
                PointF pointF2 = this.b;
                PointF pointF3 = this.a;
                if (action == 0) {
                    pointF3.set(pointF);
                    pointF2.set(pointF);
                    if (r3.T != null) {
                        r3.T.a();
                    }
                    r3.setState(State.DRAG);
                } else if (action == 1) {
                    if (!r3.isZoomed()) {
                        float f2 = pointF.x - pointF2.x;
                        f = pointF.y - pointF2.y;
                        if (f > 200.0f && Math.abs(f) > Math.abs(f2)) {
                            r3.performClick();
                        }
                    }
                    r3.setState(state2);
                } else if (action != 2) {
                    if (action == 6) {
                        if (!r3.isZoomed()) {
                            float f3 = pointF.x - pointF2.x;
                            f = pointF.y - pointF2.y;
                            if (f > 200.0f) {
                                r3.performClick();
                            }
                        }
                        r3.setState(state2);
                    }
                } else if (r3.J == State.DRAG) {
                    r3.D.postTranslate(AISkuZoomImageView.access$1500(r3, pointF.x - pointF3.x, r3.S0, r3.getImageWidth()), AISkuZoomImageView.access$1500(r3, pointF.y - pointF3.y, r3.T0, r3.getImageHeight()));
                    r3.e();
                    pointF3.set(pointF.x, pointF.y);
                }
            }
            r3.setImageMatrix(r3.D);
            if (r3.d1 != null) {
                r3.d1.onTouch(view, motionEvent);
            }
            AISkuZoomImageView.access$2100(r3);
            return true;
        }
    }

    public class h extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public h() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-655397113")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-655397113", new Object[]{this, scaleGestureDetector})).booleanValue();
            }
            AISkuZoomImageView.this.h(scaleGestureDetector.getScaleFactor(), scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY(), true);
            AISkuZoomImageView.access$2100(AISkuZoomImageView.this);
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-286465212")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-286465212", new Object[]{this, scaleGestureDetector})).booleanValue();
            }
            AISkuZoomImageView.this.setState(State.ZOOM);
            return true;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x004c  */
        /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            float f;
            float f2;
            boolean z = true;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-117296014")) {
                iSurgeon.surgeon$dispatch("-117296014", new Object[]{this, scaleGestureDetector});
                return;
            }
            super.onScaleEnd(scaleGestureDetector);
            State state = State.NONE;
            AISkuZoomImageView aISkuZoomImageView = AISkuZoomImageView.this;
            aISkuZoomImageView.setState(state);
            float f3 = aISkuZoomImageView.C;
            if (aISkuZoomImageView.C <= aISkuZoomImageView.O) {
                if (aISkuZoomImageView.C < aISkuZoomImageView.L) {
                    f2 = aISkuZoomImageView.L;
                } else {
                    f = f3;
                    z = false;
                }
                if (z) {
                    AISkuZoomImageView aISkuZoomImageView2 = AISkuZoomImageView.this;
                    AISkuZoomImageView.access$500(aISkuZoomImageView, aISkuZoomImageView2.new c(f, aISkuZoomImageView2.S0 / 2, aISkuZoomImageView.T0 / 2, true));
                }
            }
            f2 = aISkuZoomImageView.O;
            f = f2;
            if (z) {
                AISkuZoomImageView aISkuZoomImageView3 = AISkuZoomImageView.this;
                AISkuZoomImageView.access$500(aISkuZoomImageView, aISkuZoomImageView3.new c(f, aISkuZoomImageView3.S0 / 2, aISkuZoomImageView.T0 / 2, true));
            }
        }
    }

    public class i {
        public float a;
        public float b;
        public float c;
        public ImageView.ScaleType d;
    }

    public AISkuZoomImageView(Context context) {
        this(context, null);
    }

    public static float access$1500(AISkuZoomImageView aISkuZoomImageView, float f2, float f3, float f4) {
        aISkuZoomImageView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "561231717")) {
            return ((Float) iSurgeon.surgeon$dispatch("561231717", new Object[]{aISkuZoomImageView, Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4)})).floatValue();
        }
        return f4 <= f3 ? CommonSearchBar.STYLE_ALPHA_TRANSPARENT : f2;
    }

    public static /* synthetic */ f access$2100(AISkuZoomImageView aISkuZoomImageView) {
        aISkuZoomImageView.getClass();
        return null;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static PointF access$2400(AISkuZoomImageView aISkuZoomImageView, float f2, float f3) {
        aISkuZoomImageView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1323005301")) {
            return (PointF) iSurgeon.surgeon$dispatch("-1323005301", new Object[]{aISkuZoomImageView, Float.valueOf(f2), Float.valueOf(f3)});
        }
        aISkuZoomImageView.D.getValues(aISkuZoomImageView.R);
        return new PointF((aISkuZoomImageView.getImageWidth() * (f2 / aISkuZoomImageView.getDrawable().getIntrinsicWidth())) + aISkuZoomImageView.R[2], (aISkuZoomImageView.getImageHeight() * (f3 / aISkuZoomImageView.getDrawable().getIntrinsicHeight())) + aISkuZoomImageView.R[5]);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void access$500(AISkuZoomImageView aISkuZoomImageView, Runnable runnable) {
        aISkuZoomImageView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "641343323")) {
            iSurgeon.surgeon$dispatch("641343323", new Object[]{aISkuZoomImageView, runnable});
        } else {
            aISkuZoomImageView.postOnAnimation(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getImageHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-359547762") ? ((Float) iSurgeon.surgeon$dispatch("-359547762", new Object[]{this})).floatValue() : this.X0 * this.C;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getImageWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "731513391") ? ((Float) iSurgeon.surgeon$dispatch("731513391", new Object[]{this})).floatValue() : this.W0 * this.C;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-728511491")) {
            iSurgeon.surgeon$dispatch("-728511491", new Object[]{this, state});
        } else {
            this.J = state;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void c() {
        Matrix matrix = this.E;
        Matrix matrix2 = this.D;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "945466592")) {
            iSurgeon.surgeon$dispatch("945466592", new Object[]{this});
            return;
        }
        FixedPixel fixedPixel = this.I ? this.G : this.H;
        this.I = false;
        Drawable drawable = getDrawable();
        if (drawable == null || drawable.getIntrinsicWidth() == 0 || drawable.getIntrinsicHeight() == 0 || matrix2 == null || matrix == null) {
            return;
        }
        if (this.K == -1.0f) {
            setMinZoom(-1.0f);
            float f2 = this.C;
            float f3 = this.L;
            if (f2 < f3) {
                this.C = f3;
            }
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        float f4 = intrinsicWidth;
        float fMax = this.S0 / f4;
        float f5 = intrinsicHeight;
        float f6 = this.T0 / f5;
        int[] iArr = a.a;
        switch (iArr[this.W.ordinal()]) {
            case 1:
                fMax = 1.0f;
                f6 = 1.0f;
                break;
            case 2:
                fMax = Math.max(fMax, f6);
                f6 = fMax;
                break;
            case 3:
                fMax = Math.min(1.0f, Math.min(fMax, f6));
                f6 = fMax;
            case 4:
            case 5:
            case 6:
                fMax = Math.min(fMax, f6);
                f6 = fMax;
                break;
        }
        float f7 = this.S0;
        float f8 = f7 - (fMax * f4);
        float f9 = this.T0;
        float f11 = f9 - (f6 * f5);
        this.W0 = f7 - f8;
        this.X0 = f9 - f11;
        if (isZoomed() || this.c0) {
            if (this.Y0 == CommonSearchBar.STYLE_ALPHA_TRANSPARENT || this.Z0 == CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                savePreviousImageValues();
            }
            matrix.getValues(this.R);
            float[] fArr = this.R;
            float f12 = this.W0 / f4;
            float f13 = this.C;
            fArr[0] = f12 * f13;
            fArr[4] = (this.X0 / f5) * f13;
            float f14 = fArr[2];
            float f15 = fArr[5];
            this.R[2] = g(f14, this.Y0 * f13, getImageWidth(), this.U0, this.S0, intrinsicWidth, fixedPixel);
            this.R[5] = g(f15, this.C * this.Z0, getImageHeight(), this.V0, this.T0, intrinsicHeight, fixedPixel);
            matrix2.setValues(this.R);
        } else {
            matrix2.setScale(fMax, f6);
            int i2 = iArr[this.W.ordinal()];
            if (i2 == 5) {
                matrix2.postTranslate(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
            } else if (i2 != 6) {
                matrix2.postTranslate(f8 / 2.0f, f11 / 2.0f);
            } else {
                matrix2.postTranslate(f8, f11);
            }
            this.C = 1.0f;
        }
        e();
        setImageMatrix(matrix2);
    }

    public boolean canScrollHorizontally(int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1746886677")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1746886677", new Object[]{this, Integer.valueOf(i2)})).booleanValue();
        }
        this.D.getValues(this.R);
        float f2 = this.R[2];
        if (getImageWidth() < this.S0) {
            return false;
        }
        if (f2 < -1.0f || i2 >= 0) {
            return (Math.abs(f2) + ((float) this.S0)) + 1.0f < getImageWidth() || i2 <= 0;
        }
        return false;
    }

    public boolean canScrollHorizontallyFroyo(int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2104589576") ? ((Boolean) iSurgeon.surgeon$dispatch("2104589576", new Object[]{this, Integer.valueOf(i2)})).booleanValue() : canScrollHorizontally(i2);
    }

    public boolean canScrollVertically(int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1820607897")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1820607897", new Object[]{this, Integer.valueOf(i2)})).booleanValue();
        }
        this.D.getValues(this.R);
        float f2 = this.R[5];
        if (getImageHeight() < this.T0) {
            return false;
        }
        if (f2 < -1.0f || i2 >= 0) {
            return (Math.abs(f2) + ((float) this.T0)) + 1.0f < getImageHeight() || i2 <= 0;
        }
        return false;
    }

    public final void d() {
        Matrix matrix = this.D;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1584370515")) {
            iSurgeon.surgeon$dispatch("-1584370515", new Object[]{this});
            return;
        }
        e();
        matrix.getValues(this.R);
        float imageWidth = getImageWidth();
        int i2 = this.S0;
        if (imageWidth < i2) {
            this.R[2] = (i2 - getImageWidth()) / 2.0f;
        }
        float imageHeight = getImageHeight();
        int i3 = this.T0;
        if (imageHeight < i3) {
            this.R[5] = (i3 - getImageHeight()) / 2.0f;
        }
        matrix.setValues(this.R);
    }

    public final void e() {
        Matrix matrix = this.D;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1997663081")) {
            iSurgeon.surgeon$dispatch("-1997663081", new Object[]{this});
            return;
        }
        matrix.getValues(this.R);
        float[] fArr = this.R;
        float f2 = fArr[2];
        float f3 = fArr[5];
        float f4 = f(f2, this.S0, getImageWidth());
        float f5 = f(f3, this.T0, getImageHeight());
        if (f4 == CommonSearchBar.STYLE_ALPHA_TRANSPARENT && f5 == CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
            return;
        }
        matrix.postTranslate(f4, f5);
    }

    public final float f(float f2, float f3, float f4) {
        float f5;
        float f6;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1539731513")) {
            return ((Float) iSurgeon.surgeon$dispatch("1539731513", new Object[]{this, Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4)})).floatValue();
        }
        if (f4 <= f3) {
            f6 = f3 - f4;
            f5 = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
        } else {
            f5 = f3 - f4;
            f6 = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
        }
        if (f2 < f5) {
            return (-f2) + f5;
        }
        return f2 > f6 ? (-f2) + f6 : CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
    }

    public final float g(float f2, float f3, float f4, int i2, int i3, int i4, FixedPixel fixedPixel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-945017459")) {
            return ((Float) iSurgeon.surgeon$dispatch("-945017459", new Object[]{this, Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), fixedPixel})).floatValue();
        }
        float f5 = i3;
        float f6 = 0.5f;
        if (f4 < f5) {
            return (f5 - (i4 * this.R[0])) * 0.5f;
        }
        if (f2 > CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
            return -((f4 - f5) * 0.5f);
        }
        if (fixedPixel == FixedPixel.BOTTOM_RIGHT) {
            f6 = 1.0f;
        } else if (fixedPixel == FixedPixel.TOP_LEFT) {
            f6 = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
        }
        return -(((((i2 * f6) + (-f2)) / f3) * f4) - (f5 * f6));
    }

    public float getCurrentZoom() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "150584772") ? ((Float) iSurgeon.surgeon$dispatch("150584772", new Object[]{this})).floatValue() : this.C;
    }

    public int getDefaultDrawableId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1312192455") ? ((Integer) iSurgeon.surgeon$dispatch("-1312192455", new Object[]{this})).intValue() : super.getDefaultDrawableId();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public Drawable getDefaultImageDrawable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1055767352")) {
            return (Drawable) iSurgeon.surgeon$dispatch("-1055767352", new Object[]{this});
        }
        Drawable drawable = ((RemoteImageView) this).mDefaultDrawable;
        return drawable == null ? getContext().getDrawable(RemoteImageView.DEFAULT_DRAWABLE_RES_ID) : drawable;
    }

    public float getMaxZoom() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "734610681") ? ((Float) iSurgeon.surgeon$dispatch("734610681", new Object[]{this})).floatValue() : this.O;
    }

    public float getMinZoom() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1088357301") ? ((Float) iSurgeon.surgeon$dispatch("-1088357301", new Object[]{this})).floatValue() : this.L;
    }

    public FixedPixel getOrientationChangeFixedPixel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1669002589") ? (FixedPixel) iSurgeon.surgeon$dispatch("1669002589", new Object[]{this}) : this.G;
    }

    public ImageView.ScaleType getScaleType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1610779372") ? (ImageView.ScaleType) iSurgeon.surgeon$dispatch("-1610779372", new Object[]{this}) : this.W;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public PointF getScrollPosition() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1193842133")) {
            return (PointF) iSurgeon.surgeon$dispatch("-1193842133", new Object[]{this});
        }
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        PointF pointFJ = j(this.S0 / 2, this.T0 / 2, true);
        pointFJ.x /= intrinsicWidth;
        pointFJ.y /= intrinsicHeight;
        return pointFJ;
    }

    public FixedPixel getViewSizeChangeFixedPixel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-409069623") ? (FixedPixel) iSurgeon.surgeon$dispatch("-409069623", new Object[]{this}) : this.H;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public RectF getZoomedRect() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1757057043")) {
            return (RectF) iSurgeon.surgeon$dispatch("1757057043", new Object[]{this});
        }
        if (this.W == ImageView.ScaleType.FIT_XY) {
            throw new UnsupportedOperationException("getZoomedRect() not supported with FIT_XY");
        }
        PointF pointFJ = j(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, true);
        PointF pointFJ2 = j(this.S0, this.T0, true);
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        return new RectF(pointFJ.x / intrinsicWidth, pointFJ.y / intrinsicHeight, pointFJ2.x / intrinsicWidth, pointFJ2.y / intrinsicHeight);
    }

    public final void h(double d2, float f2, float f3, boolean z) {
        float f4;
        float f5;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-317961905")) {
            iSurgeon.surgeon$dispatch("-317961905", new Object[]{this, Double.valueOf(d2), Float.valueOf(f2), Float.valueOf(f3), Boolean.valueOf(z)});
            return;
        }
        if (z) {
            f4 = this.P;
            f5 = this.Q;
        } else {
            f4 = this.L;
            f5 = this.O;
        }
        float f6 = this.C;
        float f7 = (float) (((double) f6) * d2);
        this.C = f7;
        if (f7 > f5) {
            this.C = f5;
            d2 = f5 / f6;
        } else if (f7 < f4) {
            this.C = f4;
            d2 = f4 / f6;
        }
        float f8 = (float) d2;
        this.D.postScale(f8, f8, f2, f3);
        d();
    }

    public final int i(int i2, int i3, int i4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "303033758")) {
            return ((Integer) iSurgeon.surgeon$dispatch("303033758", new Object[]{this, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)})).intValue();
        }
        if (i2 != Integer.MIN_VALUE) {
            return i2 != 0 ? i3 : i4;
        }
        return Math.min(i4, i3);
    }

    public boolean isZoomEnabled() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-943829984") ? ((Boolean) iSurgeon.surgeon$dispatch("-943829984", new Object[]{this})).booleanValue() : this.F;
    }

    public boolean isZoomed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-596172270")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-596172270", new Object[]{this})).booleanValue();
        }
        return this.C != 1.0f;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final PointF j(float f2, float f3, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1040818891")) {
            return (PointF) iSurgeon.surgeon$dispatch("1040818891", new Object[]{this, Float.valueOf(f2), Float.valueOf(f3), Boolean.valueOf(z)});
        }
        this.D.getValues(this.R);
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float[] fArr = this.R;
        float f4 = fArr[2];
        float f5 = fArr[5];
        float imageWidth = ((f2 - f4) * intrinsicWidth) / getImageWidth();
        float imageHeight = ((f3 - f5) * intrinsicHeight) / getImageHeight();
        if (z) {
            imageWidth = Math.min(Math.max(imageWidth, CommonSearchBar.STYLE_ALPHA_TRANSPARENT), intrinsicWidth);
            imageHeight = Math.min(Math.max(imageHeight, CommonSearchBar.STYLE_ALPHA_TRANSPARENT), intrinsicHeight);
        }
        return new PointF(imageWidth, imageHeight);
    }

    public void load(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2059062264")) {
            iSurgeon.surgeon$dispatch("2059062264", new Object[]{this, str, str2});
        } else {
            te.g.n().q(this, buildRequestParams(str2).F0(str));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onConfigurationChanged(Configuration configuration) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1693416189")) {
            iSurgeon.surgeon$dispatch("-1693416189", new Object[]{this, configuration});
            return;
        }
        super/*android.widget.ImageView*/.onConfigurationChanged(configuration);
        int i2 = getResources().getConfiguration().orientation;
        if (i2 != this.V) {
            this.I = true;
            this.V = i2;
        }
        savePreviousImageValues();
    }

    public void onDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1001097314")) {
            iSurgeon.surgeon$dispatch("-1001097314", new Object[]{this, canvas});
            return;
        }
        this.C0 = true;
        this.c0 = true;
        i iVar = this.R0;
        if (iVar != null) {
            setZoom(iVar.a, iVar.b, iVar.c, iVar.d);
            this.R0 = null;
        }
        super.onDraw(canvas);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onMeasure(int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "563633601")) {
            iSurgeon.surgeon$dispatch("563633601", new Object[]{this, Integer.valueOf(i2), Integer.valueOf(i3)});
            return;
        }
        Drawable drawable = getDrawable();
        int intrinsicWidth = drawable == null ? 0 : drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable != null ? drawable.getIntrinsicHeight() : 0;
        int size = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i3);
        int i4 = i(mode, size, intrinsicWidth);
        int i5 = i(mode2, size2, intrinsicHeight);
        if (!this.I) {
            savePreviousImageValues();
        }
        setMeasuredDimension((i4 - getPaddingLeft()) - getPaddingRight(), (i5 - getPaddingTop()) - getPaddingBottom());
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onRestoreInstanceState(Parcelable parcelable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "925001110")) {
            iSurgeon.surgeon$dispatch("925001110", new Object[]{this, parcelable});
            return;
        }
        if (!(parcelable instanceof Bundle)) {
            super/*android.widget.ImageView*/.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.C = bundle.getFloat("saveScale");
        float[] floatArray = bundle.getFloatArray("matrix");
        this.R = floatArray;
        this.E.setValues(floatArray);
        this.Z0 = bundle.getFloat("matchViewHeight");
        this.Y0 = bundle.getFloat("matchViewWidth");
        this.V0 = bundle.getInt("viewHeight");
        this.U0 = bundle.getInt("viewWidth");
        this.c0 = bundle.getBoolean("imageRendered");
        this.H = (FixedPixel) bundle.getSerializable("viewSizeChangeFixedPixel");
        this.G = (FixedPixel) bundle.getSerializable("orientationChangeFixedPixel");
        if (this.V != bundle.getInt("orientation")) {
            this.I = true;
        }
        super/*android.widget.ImageView*/.onRestoreInstanceState(bundle.getParcelable("instanceState"));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public Parcelable onSaveInstanceState() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1241810787")) {
            return (Parcelable) iSurgeon.surgeon$dispatch("1241810787", new Object[]{this});
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super/*android.widget.ImageView*/.onSaveInstanceState());
        bundle.putInt("orientation", this.V);
        bundle.putFloat("saveScale", this.C);
        bundle.putFloat("matchViewHeight", this.X0);
        bundle.putFloat("matchViewWidth", this.W0);
        bundle.putInt("viewWidth", this.S0);
        bundle.putInt("viewHeight", this.T0);
        this.D.getValues(this.R);
        bundle.putFloatArray("matrix", this.R);
        bundle.putBoolean("imageRendered", this.c0);
        bundle.putSerializable("viewSizeChangeFixedPixel", this.H);
        bundle.putSerializable("orientationChangeFixedPixel", this.G);
        return bundle;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "28076332")) {
            iSurgeon.surgeon$dispatch("28076332", new Object[]{this, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)});
            return;
        }
        super/*android.widget.ImageView*/.onSizeChanged(i2, i3, i4, i5);
        this.S0 = i2;
        this.T0 = i3;
        c();
    }

    public void resetZoom() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "264513406")) {
            iSurgeon.surgeon$dispatch("264513406", new Object[]{this});
        } else {
            this.C = 1.0f;
            c();
        }
    }

    public void savePreviousImageValues() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1897721463")) {
            iSurgeon.surgeon$dispatch("1897721463", new Object[]{this});
            return;
        }
        Matrix matrix = this.D;
        if (matrix == null || this.T0 == 0 || this.S0 == 0) {
            return;
        }
        matrix.getValues(this.R);
        this.E.setValues(this.R);
        this.Z0 = this.X0;
        this.Y0 = this.W0;
        this.V0 = this.T0;
        this.U0 = this.S0;
    }

    public void setImageBitmap(Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1207643340")) {
            iSurgeon.surgeon$dispatch("1207643340", new Object[]{this, bitmap});
            return;
        }
        this.c0 = false;
        super/*androidx.appcompat.widget.AppCompatImageView*/.setImageBitmap(bitmap);
        savePreviousImageValues();
        c();
    }

    public void setImageDrawable(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2065851511")) {
            iSurgeon.surgeon$dispatch("2065851511", new Object[]{this, drawable});
            return;
        }
        this.c0 = false;
        super.setImageDrawable(drawable);
        savePreviousImageValues();
        c();
    }

    public void setImageResource(int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1348507136")) {
            iSurgeon.surgeon$dispatch("-1348507136", new Object[]{this, Integer.valueOf(i2)});
            return;
        }
        this.c0 = false;
        super/*androidx.appcompat.widget.AppCompatImageView*/.setImageResource(i2);
        savePreviousImageValues();
        c();
    }

    public void setImageURI(Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "437603482")) {
            iSurgeon.surgeon$dispatch("437603482", new Object[]{this, uri});
            return;
        }
        this.c0 = false;
        super/*androidx.appcompat.widget.AppCompatImageView*/.setImageURI(uri);
        savePreviousImageValues();
        c();
    }

    public void setMaxZoom(float f2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-473614517")) {
            iSurgeon.surgeon$dispatch("-473614517", new Object[]{this, Float.valueOf(f2)});
            return;
        }
        this.O = f2;
        this.Q = f2 * 1.25f;
        this.M = false;
    }

    public void setMaxZoomRatio(float f2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-135697162")) {
            iSurgeon.surgeon$dispatch("-135697162", new Object[]{this, Float.valueOf(f2)});
            return;
        }
        this.N = f2;
        float f3 = this.L * f2;
        this.O = f3;
        this.Q = f3 * 1.25f;
        this.M = true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setMinZoom(float f2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1151047111")) {
            iSurgeon.surgeon$dispatch("-1151047111", new Object[]{this, Float.valueOf(f2)});
            return;
        }
        this.K = f2;
        if (f2 == -1.0f) {
            ImageView.ScaleType scaleType = this.W;
            ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
            if (scaleType == scaleType2 || scaleType == ImageView.ScaleType.CENTER_CROP) {
                Drawable drawable = getDrawable();
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                    float f3 = this.S0 / intrinsicWidth;
                    float f4 = this.T0 / intrinsicHeight;
                    if (this.W == scaleType2) {
                        this.L = Math.min(f3, f4);
                    } else {
                        this.L = Math.min(f3, f4) / Math.max(f3, f4);
                    }
                }
            } else {
                this.L = 1.0f;
            }
        } else {
            this.L = f2;
        }
        if (this.M) {
            setMaxZoomRatio(this.N);
        }
        this.P = this.L * 0.75f;
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1674965492")) {
            iSurgeon.surgeon$dispatch("-1674965492", new Object[]{this, onDoubleTapListener});
        } else {
            this.c1 = onDoubleTapListener;
        }
    }

    public void setOnTouchImageViewListener(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1395957027")) {
            iSurgeon.surgeon$dispatch("-1395957027", new Object[]{this, fVar});
        }
    }

    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-592648630")) {
            iSurgeon.surgeon$dispatch("-592648630", new Object[]{this, onTouchListener});
        } else {
            this.d1 = onTouchListener;
        }
    }

    public void setOrientationChangeFixedPixel(FixedPixel fixedPixel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-355238865")) {
            iSurgeon.surgeon$dispatch("-355238865", new Object[]{this, fixedPixel});
        } else {
            this.G = fixedPixel;
        }
    }

    public void setScaleType(ImageView.ScaleType scaleType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1484508350")) {
            iSurgeon.surgeon$dispatch("-1484508350", new Object[]{this, scaleType});
            return;
        }
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.MATRIX;
        if (scaleType == scaleType2) {
            super.setScaleType(scaleType2);
            return;
        }
        this.W = scaleType;
        if (this.C0) {
            setZoom(this);
        }
    }

    public void setScrollPosition(float f2, float f3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1126712216")) {
            iSurgeon.surgeon$dispatch("-1126712216", new Object[]{this, Float.valueOf(f2), Float.valueOf(f3)});
        } else {
            setZoom(this.C, f2, f3);
        }
    }

    public void setViewSizeChangeFixedPixel(FixedPixel fixedPixel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-638877525")) {
            iSurgeon.surgeon$dispatch("-638877525", new Object[]{this, fixedPixel});
        } else {
            this.H = fixedPixel;
        }
    }

    public void setZoom(float f2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-560194219")) {
            iSurgeon.surgeon$dispatch("-560194219", new Object[]{this, Float.valueOf(f2)});
        } else {
            setZoom(f2, 0.5f, 0.5f);
        }
    }

    public void setZoomEnabled(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "330605302")) {
            iSurgeon.surgeon$dispatch("330605302", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.F = z;
        }
    }

    public AISkuZoomImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setZoom(float f2, float f3, float f4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1474882539")) {
            iSurgeon.surgeon$dispatch("-1474882539", new Object[]{this, Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4)});
        } else {
            setZoom(f2, f3, f4, this.W);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public AISkuZoomImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet);
        FixedPixel fixedPixel = FixedPixel.CENTER;
        this.G = fixedPixel;
        this.H = fixedPixel;
        this.I = false;
        this.M = false;
        this.c1 = null;
        this.d1 = null;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1962685517")) {
            iSurgeon.surgeon$dispatch("1962685517", new Object[]{this, context, attributeSet, Integer.valueOf(i2)});
            return;
        }
        this.S = context;
        super/*android.widget.ImageView*/.setClickable(true);
        this.V = getResources().getConfiguration().orientation;
        this.a1 = new ScaleGestureDetector(context, new h());
        this.b1 = new GestureDetector(context, new e());
        this.D = new Matrix();
        this.E = new Matrix();
        this.R = new float[9];
        this.C = 1.0f;
        if (this.W == null) {
            this.W = ImageView.ScaleType.FIT_CENTER;
        }
        this.L = 1.0f;
        this.O = 3.0f;
        this.P = 0.75f;
        this.Q = 3.75f;
        setImageMatrix(this.D);
        setScaleType(ImageView.ScaleType.MATRIX);
        setState(State.NONE);
        this.C0 = false;
        super/*android.widget.ImageView*/.setOnTouchListener(new g());
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, com.aliexpress.app.d.d, i2, 0);
        if (typedArrayObtainStyledAttributes != null) {
            try {
                if (!isInEditMode()) {
                    setZoomEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
                }
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        if (typedArrayObtainStyledAttributes != null) {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setZoom(float f2, float f3, float f4, ImageView.ScaleType scaleType) {
        Matrix matrix = this.D;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1791624943")) {
            iSurgeon.surgeon$dispatch("1791624943", new Object[]{this, Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4), scaleType});
            return;
        }
        if (!this.C0) {
            i iVar = new i();
            iVar.a = f2;
            iVar.b = f3;
            iVar.c = f4;
            iVar.d = scaleType;
            this.R0 = iVar;
            return;
        }
        if (this.K == -1.0f) {
            setMinZoom(-1.0f);
            float f5 = this.C;
            float f6 = this.L;
            if (f5 < f6) {
                this.C = f6;
            }
        }
        if (scaleType != this.W) {
            setScaleType(scaleType);
        }
        resetZoom();
        h(f2, this.S0 / 2, this.T0 / 2, true);
        matrix.getValues(this.R);
        this.R[2] = -((f3 * getImageWidth()) - (this.S0 * 0.5f));
        this.R[5] = -((f4 * getImageHeight()) - (this.T0 * 0.5f));
        matrix.setValues(this.R);
        e();
        setImageMatrix(matrix);
    }

    public void setZoom(AISkuZoomImageView aISkuZoomImageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-858753286")) {
            iSurgeon.surgeon$dispatch("-858753286", new Object[]{this, aISkuZoomImageView});
        } else {
            PointF scrollPosition = aISkuZoomImageView.getScrollPosition();
            setZoom(aISkuZoomImageView.getCurrentZoom(), scrollPosition.x, scrollPosition.y, aISkuZoomImageView.getScaleType());
        }
    }
}
