package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import androidx.core.view.d0;
import androidx.core.widget.NestedScrollView;
import aq0.a0;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class MotionLayout extends ConstraintLayout implements d0 {
    public static final int DEBUG_SHOW_NONE = 0;
    public static final int DEBUG_SHOW_PATH = 2;
    public static final int DEBUG_SHOW_PROGRESS = 1;
    public static boolean IS_IN_EDIT_MODE = false;
    static final int MAX_KEY_FRAMES = 50;
    static final String TAG = "MotionLayout";
    public static final int TOUCH_UP_COMPLETE = 0;
    public static final int TOUCH_UP_COMPLETE_TO_END = 2;
    public static final int TOUCH_UP_COMPLETE_TO_START = 1;
    public static final int TOUCH_UP_DECELERATE = 4;
    public static final int TOUCH_UP_DECELERATE_AND_COMPLETE = 5;
    public static final int TOUCH_UP_STOP = 3;
    public static final int VELOCITY_LAYOUT = 1;
    public static final int VELOCITY_POST_LAYOUT = 0;
    public static final int VELOCITY_STATIC_LAYOUT = 3;
    public static final int VELOCITY_STATIC_POST_LAYOUT = 2;
    public boolean A;
    public ArrayList<MotionHelper> B;
    public ArrayList<MotionHelper> C;
    public ArrayList<i> D;
    public int E;
    public long F;
    public float G;
    public int H;
    public float I;
    public final androidx.constraintlayout.motion.widget.e J;
    public boolean K;
    public h L;
    public boolean M;
    public final RectF N;
    public View O;
    boolean firstDown;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f859m;
    int mCurrentState;
    int mDebugPath;
    d mDevModeDraw;
    int mEndWrapHeight;
    int mEndWrapWidth;
    HashMap<View, o> mFrameArrayList;
    int mHeightMeasureMode;
    boolean mInTransition;
    boolean mIndirectTransition;
    Interpolator mInterpolator;
    boolean mIsAnimating;
    int mLastLayoutHeight;
    int mLastLayoutWidth;
    float mLastVelocity;
    protected boolean mMeasureDuringTransition;
    e mModel;
    int mOldHeight;
    int mOldWidth;
    float mPostInterpolationPosition;
    r mScene;
    float mScrollTargetDT;
    float mScrollTargetDX;
    float mScrollTargetDY;
    long mScrollTargetTime;
    int mStartWrapHeight;
    int mStartWrapWidth;
    ArrayList<Integer> mTransitionCompleted;
    float mTransitionGoalPosition;
    float mTransitionLastPosition;
    float mTransitionPosition;
    TransitionState mTransitionState;
    boolean mUndergoingMotion;
    int mWidthMeasureMode;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f860n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f861o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f862p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f863q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f864r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f865s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f866t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f867u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public i f868v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f869w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final j1.g f870x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final c f871y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public androidx.constraintlayout.motion.widget.b f872z;

    public enum TransitionState {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f873a;

        public a(View view) {
            this.f873a = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f873a.setNestedScrollingEnabled(true);
        }
    }

    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f874a;

        static {
            int[] iArr = new int[TransitionState.values().length];
            f874a = iArr;
            try {
                iArr[TransitionState.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f874a[TransitionState.SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f874a[TransitionState.MOVING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f874a[TransitionState.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public class c extends p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f875a = 0.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f876b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f877c;

        public c() {
        }

        @Override // androidx.constraintlayout.motion.widget.p
        public final float a() {
            return MotionLayout.this.mLastVelocity;
        }

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float f11 = this.f875a;
            MotionLayout motionLayout = MotionLayout.this;
            if (f11 > 0.0f) {
                float f12 = this.f877c;
                if (f11 / f12 < f10) {
                    f10 = f11 / f12;
                }
                motionLayout.mLastVelocity = f11 - (f12 * f10);
                return ((f11 * f10) - (((f12 * f10) * f10) / 2.0f)) + this.f876b;
            }
            float f13 = this.f877c;
            if ((-f11) / f13 < f10) {
                f10 = (-f11) / f13;
            }
            motionLayout.mLastVelocity = (f13 * f10) + f11;
            return (((f13 * f10) * f10) / 2.0f) + (f11 * f10) + this.f876b;
        }
    }

    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float[] f879a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f880b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float[] f881c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Path f882d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Paint f883e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Paint f884f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Paint f885g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Paint f886h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final Paint f887i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final float[] f888j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f889k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final Rect f890l = new Rect();

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final int f891m = 1;

        public d() {
            Paint paint = new Paint();
            this.f883e = paint;
            paint.setAntiAlias(true);
            paint.setColor(-21965);
            paint.setStrokeWidth(2.0f);
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            Paint paint2 = new Paint();
            this.f884f = paint2;
            paint2.setAntiAlias(true);
            paint2.setColor(-2067046);
            paint2.setStrokeWidth(2.0f);
            paint2.setStyle(style);
            Paint paint3 = new Paint();
            this.f885g = paint3;
            paint3.setAntiAlias(true);
            paint3.setColor(-13391360);
            paint3.setStrokeWidth(2.0f);
            paint3.setStyle(style);
            Paint paint4 = new Paint();
            this.f886h = paint4;
            paint4.setAntiAlias(true);
            paint4.setColor(-13391360);
            paint4.setTextSize(MotionLayout.this.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this.f888j = new float[8];
            Paint paint5 = new Paint();
            this.f887i = paint5;
            paint5.setAntiAlias(true);
            paint3.setPathEffect(new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f));
            this.f881c = new float[100];
            this.f880b = new int[50];
        }

        public final void a(Canvas canvas, int i10, int i11, o oVar) {
            Canvas canvas2;
            int width;
            int height;
            float f10;
            int[] iArr = this.f880b;
            int i12 = 4;
            if (i10 == 4) {
                boolean z10 = false;
                boolean z11 = false;
                for (int i13 = 0; i13 < this.f889k; i13++) {
                    int i14 = iArr[i13];
                    if (i14 == 1) {
                        z10 = true;
                    }
                    if (i14 == 2) {
                        z11 = true;
                    }
                }
                if (z10) {
                    float[] fArr = this.f879a;
                    canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.f885g);
                }
                if (z11) {
                    b(canvas);
                }
            }
            if (i10 == 2) {
                float[] fArr2 = this.f879a;
                canvas2 = canvas;
                canvas2.drawLine(fArr2[0], fArr2[1], fArr2[fArr2.length - 2], fArr2[fArr2.length - 1], this.f885g);
            } else {
                canvas2 = canvas;
            }
            if (i10 == 3) {
                b(canvas);
            }
            canvas2.drawLines(this.f879a, this.f883e);
            View view = oVar.f1032a;
            if (view != null) {
                width = view.getWidth();
                height = oVar.f1032a.getHeight();
            } else {
                width = 0;
                height = 0;
            }
            int i15 = 1;
            while (i15 < i11 - 1) {
                if (i10 != i12 || iArr[i15 - 1] != 0) {
                    int i16 = i15 * 2;
                    float[] fArr3 = this.f881c;
                    float f11 = fArr3[i16];
                    float f12 = fArr3[i16 + 1];
                    this.f882d.reset();
                    this.f882d.moveTo(f11, f12 + 10.0f);
                    this.f882d.lineTo(f11 + 10.0f, f12);
                    this.f882d.lineTo(f11, f12 - 10.0f);
                    this.f882d.lineTo(f11 - 10.0f, f12);
                    this.f882d.close();
                    int i17 = i15 - 1;
                    oVar.f1050s.get(i17);
                    Paint paint = this.f887i;
                    if (i10 == i12) {
                        int i18 = iArr[i17];
                        if (i18 == 1) {
                            d(canvas2, f11 - 0.0f, f12 - 0.0f);
                        } else if (i18 == 2) {
                            c(canvas2, f11 - 0.0f, f12 - 0.0f);
                        } else {
                            if (i18 == 3) {
                                f10 = f12;
                                e(canvas2, f11 - 0.0f, f10 - 0.0f, width, height);
                            }
                            canvas2.drawPath(this.f882d, paint);
                        }
                        f10 = f12;
                        canvas2.drawPath(this.f882d, paint);
                    } else {
                        f10 = f12;
                    }
                    if (i10 == 2) {
                        d(canvas2, f11 - 0.0f, f10 - 0.0f);
                    }
                    if (i10 == 3) {
                        c(canvas2, f11 - 0.0f, f10 - 0.0f);
                    }
                    if (i10 == 6) {
                        e(canvas2, f11 - 0.0f, f10 - 0.0f, width, height);
                    }
                    canvas2.drawPath(this.f882d, paint);
                }
                i15++;
                i12 = 4;
            }
            float[] fArr4 = this.f879a;
            if (fArr4.length > 1) {
                float f13 = fArr4[0];
                float f14 = fArr4[1];
                Paint paint2 = this.f884f;
                canvas2.drawCircle(f13, f14, 8.0f, paint2);
                float[] fArr5 = this.f879a;
                canvas2.drawCircle(fArr5[fArr5.length - 2], fArr5[fArr5.length - 1], 8.0f, paint2);
            }
        }

        public final void b(Canvas canvas) {
            float[] fArr = this.f879a;
            float f10 = fArr[0];
            float f11 = fArr[1];
            float f12 = fArr[fArr.length - 2];
            float f13 = fArr[fArr.length - 1];
            float fMin = Math.min(f10, f12);
            float fMax = Math.max(f11, f13);
            float fMax2 = Math.max(f10, f12);
            float fMax3 = Math.max(f11, f13);
            Paint paint = this.f885g;
            canvas.drawLine(fMin, fMax, fMax2, fMax3, paint);
            canvas.drawLine(Math.min(f10, f12), Math.min(f11, f13), Math.min(f10, f12), Math.max(f11, f13), paint);
        }

        public final void c(Canvas canvas, float f10, float f11) {
            float[] fArr = this.f879a;
            float f12 = fArr[0];
            float f13 = fArr[1];
            float f14 = fArr[fArr.length - 2];
            float f15 = fArr[fArr.length - 1];
            float fMin = Math.min(f12, f14);
            float fMax = Math.max(f13, f15);
            float fMin2 = f10 - Math.min(f12, f14);
            float fMax2 = Math.max(f13, f15) - f11;
            String str = CodeInputView.EMPTY_TEXT + (((int) (((double) ((fMin2 * 100.0f) / Math.abs(f14 - f12))) + 0.5d)) / 100.0f);
            Paint paint = this.f886h;
            paint.getTextBounds(str, 0, str.length(), this.f890l);
            Rect rect = this.f890l;
            canvas.drawText(str, ((fMin2 / 2.0f) - (rect.width() / 2)) + fMin, f11 - 20.0f, paint);
            float fMin3 = Math.min(f12, f14);
            Paint paint2 = this.f885g;
            canvas.drawLine(f10, f11, fMin3, f11, paint2);
            String str2 = CodeInputView.EMPTY_TEXT + (((int) (((double) ((fMax2 * 100.0f) / Math.abs(f15 - f13))) + 0.5d)) / 100.0f);
            paint.getTextBounds(str2, 0, str2.length(), this.f890l);
            canvas.drawText(str2, f10 + 5.0f, fMax - ((fMax2 / 2.0f) - (rect.height() / 2)), paint);
            canvas.drawLine(f10, f11, f10, Math.max(f13, f15), paint2);
        }

        public final void d(Canvas canvas, float f10, float f11) {
            float[] fArr = this.f879a;
            float f12 = fArr[0];
            float f13 = fArr[1];
            float f14 = fArr[fArr.length - 2];
            float f15 = fArr[fArr.length - 1];
            float fHypot = (float) Math.hypot(f12 - f14, f13 - f15);
            float f16 = f14 - f12;
            float f17 = f15 - f13;
            float f18 = (((f11 - f13) * f17) + ((f10 - f12) * f16)) / (fHypot * fHypot);
            float f19 = (f16 * f18) + f12;
            float f20 = (f18 * f17) + f13;
            Path path = new Path();
            path.moveTo(f10, f11);
            path.lineTo(f19, f20);
            float fHypot2 = (float) Math.hypot(f19 - f10, f20 - f11);
            String str = CodeInputView.EMPTY_TEXT + (((int) ((fHypot2 * 100.0f) / fHypot)) / 100.0f);
            Paint paint = this.f886h;
            paint.getTextBounds(str, 0, str.length(), this.f890l);
            canvas.drawTextOnPath(str, path, (fHypot2 / 2.0f) - (this.f890l.width() / 2), -20.0f, paint);
            canvas.drawLine(f10, f11, f19, f20, this.f885g);
        }

        public final void e(Canvas canvas, float f10, float f11, int i10, int i11) {
            StringBuilder sb2 = new StringBuilder(CodeInputView.EMPTY_TEXT);
            MotionLayout motionLayout = MotionLayout.this;
            sb2.append(((int) (((double) (((f10 - (i10 / 2)) * 100.0f) / (motionLayout.getWidth() - i10))) + 0.5d)) / 100.0f);
            String string = sb2.toString();
            Paint paint = this.f886h;
            paint.getTextBounds(string, 0, string.length(), this.f890l);
            Rect rect = this.f890l;
            canvas.drawText(string, ((f10 / 2.0f) - (rect.width() / 2)) + 0.0f, f11 - 20.0f, paint);
            float fMin = Math.min(0.0f, 1.0f);
            Paint paint2 = this.f885g;
            canvas.drawLine(f10, f11, fMin, f11, paint2);
            String str = CodeInputView.EMPTY_TEXT + (((int) (((double) (((f11 - (i11 / 2)) * 100.0f) / (motionLayout.getHeight() - i11))) + 0.5d)) / 100.0f);
            paint.getTextBounds(str, 0, str.length(), this.f890l);
            canvas.drawText(str, f10 + 5.0f, 0.0f - ((f11 / 2.0f) - (rect.height() / 2)), paint);
            canvas.drawLine(f10, f11, f10, Math.max(0.0f, 1.0f), paint2);
        }
    }

    public class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.constraintlayout.solver.widgets.d f893a = new androidx.constraintlayout.solver.widgets.d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public androidx.constraintlayout.solver.widgets.d f894b = new androidx.constraintlayout.solver.widgets.d();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.constraintlayout.widget.b f895c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public androidx.constraintlayout.widget.b f896d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f897e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f898f;

        public e() {
        }

        public static void b(androidx.constraintlayout.solver.widgets.d dVar, androidx.constraintlayout.solver.widgets.d dVar2) {
            ConstraintWidget bVar;
            ArrayList<ConstraintWidget> arrayList = dVar.f14494n0;
            HashMap<ConstraintWidget, ConstraintWidget> map = new HashMap<>();
            map.put(dVar, dVar2);
            dVar2.f14494n0.clear();
            dVar2.j(dVar, map);
            for (ConstraintWidget constraintWidget : arrayList) {
                if (constraintWidget instanceof androidx.constraintlayout.solver.widgets.a) {
                    bVar = new androidx.constraintlayout.solver.widgets.a();
                } else if (constraintWidget instanceof androidx.constraintlayout.solver.widgets.f) {
                    bVar = new androidx.constraintlayout.solver.widgets.f();
                } else if (constraintWidget instanceof androidx.constraintlayout.solver.widgets.e) {
                    bVar = new androidx.constraintlayout.solver.widgets.e();
                } else {
                    bVar = constraintWidget instanceof l1.a ? new l1.b() : new ConstraintWidget();
                }
                dVar2.f14494n0.add(bVar);
                ConstraintWidget constraintWidget2 = bVar.P;
                if (constraintWidget2 != null) {
                    ((l1.c) constraintWidget2).f14494n0.remove(bVar);
                    bVar.C();
                }
                bVar.P = dVar2;
                map.put(constraintWidget, bVar);
            }
            for (ConstraintWidget constraintWidget3 : arrayList) {
                map.get(constraintWidget3).j(constraintWidget3, map);
            }
        }

        public static ConstraintWidget c(androidx.constraintlayout.solver.widgets.d dVar, View view) {
            if (dVar.f1223b0 == view) {
                return dVar;
            }
            ArrayList<ConstraintWidget> arrayList = dVar.f14494n0;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ConstraintWidget constraintWidget = arrayList.get(i10);
                if (constraintWidget.f1223b0 == view) {
                    return constraintWidget;
                }
            }
            return null;
        }

        public final void a() {
            MotionLayout motionLayout = MotionLayout.this;
            int childCount = motionLayout.getChildCount();
            motionLayout.mFrameArrayList.clear();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = motionLayout.getChildAt(i10);
                motionLayout.mFrameArrayList.put(childAt, new o(childAt));
            }
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt2 = motionLayout.getChildAt(i11);
                o oVar = motionLayout.mFrameArrayList.get(childAt2);
                if (oVar != null) {
                    if (this.f895c != null) {
                        ConstraintWidget constraintWidgetC = c(this.f893a, childAt2);
                        if (constraintWidgetC != null) {
                            androidx.constraintlayout.widget.b bVar = this.f895c;
                            q qVar = oVar.f1035d;
                            qVar.f1061c = 0.0f;
                            qVar.f1062d = 0.0f;
                            oVar.e(qVar);
                            float fS = constraintWidgetC.s();
                            float fT = constraintWidgetC.t();
                            float fR = constraintWidgetC.r();
                            float fO = constraintWidgetC.o();
                            qVar.f1063e = fS;
                            qVar.f1064f = fT;
                            qVar.f1065g = fR;
                            qVar.f1066h = fO;
                            androidx.constraintlayout.widget.b.a aVarH = bVar.h(oVar.f1033b);
                            qVar.a(aVarH);
                            oVar.f1041j = aVarH.f1539c.f1586f;
                            oVar.f1037f.d(constraintWidgetC, bVar, oVar.f1033b);
                        } else if (motionLayout.mDebugPath != 0) {
                            androidx.constraintlayout.motion.widget.a.a();
                            androidx.constraintlayout.motion.widget.a.c(childAt2);
                            childAt2.getClass();
                        }
                    }
                    if (this.f896d != null) {
                        ConstraintWidget constraintWidgetC2 = c(this.f894b, childAt2);
                        if (constraintWidgetC2 != null) {
                            androidx.constraintlayout.widget.b bVar2 = this.f896d;
                            q qVar2 = oVar.f1036e;
                            qVar2.f1061c = 1.0f;
                            qVar2.f1062d = 1.0f;
                            oVar.e(qVar2);
                            float fS2 = constraintWidgetC2.s();
                            float fT2 = constraintWidgetC2.t();
                            float fR2 = constraintWidgetC2.r();
                            float fO2 = constraintWidgetC2.o();
                            qVar2.f1063e = fS2;
                            qVar2.f1064f = fT2;
                            qVar2.f1065g = fR2;
                            qVar2.f1066h = fO2;
                            qVar2.a(bVar2.h(oVar.f1033b));
                            oVar.f1038g.d(constraintWidgetC2, bVar2, oVar.f1033b);
                        } else if (motionLayout.mDebugPath != 0) {
                            androidx.constraintlayout.motion.widget.a.a();
                            androidx.constraintlayout.motion.widget.a.c(childAt2);
                            childAt2.getClass();
                        }
                    }
                }
            }
        }

        public final void d(androidx.constraintlayout.widget.b bVar, androidx.constraintlayout.widget.b bVar2) {
            this.f895c = bVar;
            this.f896d = bVar2;
            this.f893a = new androidx.constraintlayout.solver.widgets.d();
            this.f894b = new androidx.constraintlayout.solver.widgets.d();
            androidx.constraintlayout.solver.widgets.d dVar = this.f893a;
            MotionLayout motionLayout = MotionLayout.this;
            androidx.constraintlayout.solver.widgets.analyzer.b.InterfaceC0010b interfaceC0010b = ((ConstraintLayout) motionLayout).mLayoutWidget.f1345q0;
            dVar.f1345q0 = interfaceC0010b;
            dVar.f1344p0.f1308f = interfaceC0010b;
            androidx.constraintlayout.solver.widgets.d dVar2 = this.f894b;
            androidx.constraintlayout.solver.widgets.analyzer.b.InterfaceC0010b interfaceC0010b2 = ((ConstraintLayout) motionLayout).mLayoutWidget.f1345q0;
            dVar2.f1345q0 = interfaceC0010b2;
            dVar2.f1344p0.f1308f = interfaceC0010b2;
            this.f893a.f14494n0.clear();
            this.f894b.f14494n0.clear();
            b(((ConstraintLayout) motionLayout).mLayoutWidget, this.f893a);
            b(((ConstraintLayout) motionLayout).mLayoutWidget, this.f894b);
            if (motionLayout.mTransitionLastPosition > 0.5d) {
                if (bVar != null) {
                    f(this.f893a, bVar);
                }
                f(this.f894b, bVar2);
            } else {
                f(this.f894b, bVar2);
                if (bVar != null) {
                    f(this.f893a, bVar);
                }
            }
            this.f893a.f1346r0 = motionLayout.isRtl();
            androidx.constraintlayout.solver.widgets.d dVar3 = this.f893a;
            dVar3.f1343o0.c(dVar3);
            this.f894b.f1346r0 = motionLayout.isRtl();
            androidx.constraintlayout.solver.widgets.d dVar4 = this.f894b;
            dVar4.f1343o0.c(dVar4);
            ViewGroup.LayoutParams layoutParams = motionLayout.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.width == -2) {
                    androidx.constraintlayout.solver.widgets.d dVar5 = this.f893a;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    dVar5.J(dimensionBehaviour);
                    this.f894b.J(dimensionBehaviour);
                }
                if (layoutParams.height == -2) {
                    androidx.constraintlayout.solver.widgets.d dVar6 = this.f893a;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    dVar6.K(dimensionBehaviour2);
                    this.f894b.K(dimensionBehaviour2);
                }
            }
        }

        public final void e() {
            MotionLayout motionLayout = MotionLayout.this;
            int i10 = motionLayout.f861o;
            int i11 = motionLayout.f862p;
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            motionLayout.mWidthMeasureMode = mode;
            motionLayout.mHeightMeasureMode = mode2;
            int optimizationLevel = motionLayout.getOptimizationLevel();
            if (motionLayout.mCurrentState == motionLayout.getStartState()) {
                motionLayout.resolveSystem(this.f894b, optimizationLevel, i10, i11);
                if (this.f895c != null) {
                    motionLayout.resolveSystem(this.f893a, optimizationLevel, i10, i11);
                }
            } else {
                if (this.f895c != null) {
                    motionLayout.resolveSystem(this.f893a, optimizationLevel, i10, i11);
                }
                motionLayout.resolveSystem(this.f894b, optimizationLevel, i10, i11);
            }
            if (!(motionLayout.getParent() instanceof MotionLayout) || mode != 1073741824 || mode2 != 1073741824) {
                motionLayout.mWidthMeasureMode = mode;
                motionLayout.mHeightMeasureMode = mode2;
                if (motionLayout.mCurrentState == motionLayout.getStartState()) {
                    motionLayout.resolveSystem(this.f894b, optimizationLevel, i10, i11);
                    if (this.f895c != null) {
                        motionLayout.resolveSystem(this.f893a, optimizationLevel, i10, i11);
                    }
                } else {
                    if (this.f895c != null) {
                        motionLayout.resolveSystem(this.f893a, optimizationLevel, i10, i11);
                    }
                    motionLayout.resolveSystem(this.f894b, optimizationLevel, i10, i11);
                }
                motionLayout.mStartWrapWidth = this.f893a.r();
                motionLayout.mStartWrapHeight = this.f893a.o();
                motionLayout.mEndWrapWidth = this.f894b.r();
                int iO = this.f894b.o();
                motionLayout.mEndWrapHeight = iO;
                motionLayout.mMeasureDuringTransition = (motionLayout.mStartWrapWidth == motionLayout.mEndWrapWidth && motionLayout.mStartWrapHeight == iO) ? false : true;
            }
            int i12 = motionLayout.mStartWrapWidth;
            int i13 = motionLayout.mStartWrapHeight;
            int i14 = motionLayout.mWidthMeasureMode;
            if (i14 == Integer.MIN_VALUE || i14 == 0) {
                i12 = (int) ((motionLayout.mPostInterpolationPosition * (motionLayout.mEndWrapWidth - i12)) + i12);
            }
            int i15 = motionLayout.mHeightMeasureMode;
            if (i15 == Integer.MIN_VALUE || i15 == 0) {
                i13 = (int) ((motionLayout.mPostInterpolationPosition * (motionLayout.mEndWrapHeight - i13)) + i13);
            }
            androidx.constraintlayout.solver.widgets.d dVar = this.f893a;
            motionLayout.resolveMeasuredDimension(i10, i11, i12, i13, dVar.A0 || this.f894b.A0, dVar.B0 || this.f894b.B0);
            MotionLayout.access$1100(motionLayout);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void f(androidx.constraintlayout.solver.widgets.d dVar, androidx.constraintlayout.widget.b bVar) {
            SparseArray<ConstraintWidget> sparseArray = new SparseArray<>();
            Constraints.LayoutParams layoutParams = new Constraints.LayoutParams();
            sparseArray.clear();
            sparseArray.put(0, dVar);
            MotionLayout motionLayout = MotionLayout.this;
            sparseArray.put(motionLayout.getId(), dVar);
            for (ConstraintWidget constraintWidget : dVar.f14494n0) {
                sparseArray.put(constraintWidget.f1223b0.getId(), constraintWidget);
            }
            for (ConstraintWidget constraintWidget2 : dVar.f14494n0) {
                View view = constraintWidget2.f1223b0;
                int id = view.getId();
                HashMap<Integer, androidx.constraintlayout.widget.b.a> map = bVar.f1536c;
                if (map.containsKey(Integer.valueOf(id))) {
                    map.get(Integer.valueOf(id)).a(layoutParams);
                }
                constraintWidget2.L(bVar.h(view.getId()).f1540d.f1548c);
                constraintWidget2.I(bVar.h(view.getId()).f1540d.f1550d);
                if (view instanceof ConstraintHelper) {
                    ConstraintHelper constraintHelper = (ConstraintHelper) view;
                    int id2 = constraintHelper.getId();
                    HashMap<Integer, androidx.constraintlayout.widget.b.a> map2 = bVar.f1536c;
                    if (map2.containsKey(Integer.valueOf(id2))) {
                        androidx.constraintlayout.widget.b.a aVar = map2.get(Integer.valueOf(id2));
                        if (constraintWidget2 instanceof l1.b) {
                            constraintHelper.loadParameters(aVar, (l1.b) constraintWidget2, layoutParams, sparseArray);
                        }
                    }
                    if (view instanceof Barrier) {
                        ((Barrier) view).validateParams();
                    }
                }
                layoutParams.resolveLayoutDirection(motionLayout.getLayoutDirection());
                motionLayout.applyConstraintsFromLayoutParams(false, view, constraintWidget2, layoutParams, sparseArray);
                if (bVar.h(view.getId()).f1538b.f1590c == 1) {
                    constraintWidget2.f1225c0 = view.getVisibility();
                } else {
                    constraintWidget2.f1225c0 = bVar.h(view.getId()).f1538b.f1589b;
                }
            }
            for (ConstraintWidget constraintWidget3 : dVar.f14494n0) {
                if (constraintWidget3 instanceof androidx.constraintlayout.solver.widgets.h) {
                    ConstraintHelper constraintHelper2 = (ConstraintHelper) constraintWidget3.f1223b0;
                    l1.a aVar2 = (l1.a) constraintWidget3;
                    constraintHelper2.updatePreLayout(dVar, aVar2, sparseArray);
                    androidx.constraintlayout.solver.widgets.h hVar = (androidx.constraintlayout.solver.widgets.h) aVar2;
                    for (int i10 = 0; i10 < hVar.f14493o0; i10++) {
                        ConstraintWidget constraintWidget4 = hVar.f14492n0[i10];
                        if (constraintWidget4 != null) {
                            constraintWidget4.A = true;
                        }
                    }
                }
            }
        }
    }

    public interface f {
    }

    public static class g implements f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final g f900b = new g();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public VelocityTracker f901a;
    }

    public class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f902a = Float.NaN;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f903b = Float.NaN;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f904c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f905d = -1;

        public h() {
        }

        public final void a() {
            int i10 = this.f904c;
            MotionLayout motionLayout = MotionLayout.this;
            if (i10 != -1 || this.f905d != -1) {
                if (i10 == -1) {
                    motionLayout.transitionToState(this.f905d);
                } else {
                    int i11 = this.f905d;
                    if (i11 == -1) {
                        motionLayout.setState(i10, -1, -1);
                    } else {
                        motionLayout.setTransition(i10, i11);
                    }
                }
                motionLayout.setState(TransitionState.SETUP);
            }
            if (Float.isNaN(this.f903b)) {
                if (Float.isNaN(this.f902a)) {
                    return;
                }
                motionLayout.setProgress(this.f902a);
            } else {
                motionLayout.setProgress(this.f902a, this.f903b);
                this.f902a = Float.NaN;
                this.f903b = Float.NaN;
                this.f904c = -1;
                this.f905d = -1;
            }
        }
    }

    public interface i {
        void onTransitionChange(MotionLayout motionLayout, int i10, int i11, float f10);

        void onTransitionCompleted(MotionLayout motionLayout, int i10);

        void onTransitionStarted(MotionLayout motionLayout, int i10, int i11);

        void onTransitionTrigger(MotionLayout motionLayout, int i10, boolean z10, float f10);
    }

    public MotionLayout(@NonNull Context context) {
        super(context);
        this.mLastVelocity = 0.0f;
        this.f859m = -1;
        this.mCurrentState = -1;
        this.f860n = -1;
        this.f861o = 0;
        this.f862p = 0;
        this.f863q = true;
        this.mFrameArrayList = new HashMap<>();
        this.f864r = 0L;
        this.f865s = 1.0f;
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mTransitionGoalPosition = 0.0f;
        this.mInTransition = false;
        this.mIndirectTransition = false;
        this.mDebugPath = 0;
        this.f869w = false;
        this.f870x = new j1.g();
        this.f871y = new c();
        this.firstDown = true;
        this.mUndergoingMotion = false;
        this.A = false;
        this.B = null;
        this.C = null;
        this.D = null;
        this.E = 0;
        this.F = -1L;
        this.G = 0.0f;
        this.H = 0;
        this.I = 0.0f;
        this.mIsAnimating = false;
        this.mMeasureDuringTransition = false;
        this.J = new androidx.constraintlayout.motion.widget.e();
        this.K = false;
        this.mTransitionState = TransitionState.UNDEFINED;
        this.mModel = new e();
        this.M = false;
        this.N = new RectF();
        this.O = null;
        this.mTransitionCompleted = new ArrayList<>();
        e(null);
    }

    public static void access$1100(MotionLayout motionLayout) {
        int childCount = motionLayout.getChildCount();
        motionLayout.mModel.a();
        motionLayout.mInTransition = true;
        int width = motionLayout.getWidth();
        int height = motionLayout.getHeight();
        r.b bVar = motionLayout.mScene.f1075c;
        int i10 = bVar != null ? bVar.f1107o : -1;
        int i11 = 0;
        if (i10 != -1) {
            for (int i12 = 0; i12 < childCount; i12++) {
                o oVar = motionLayout.mFrameArrayList.get(motionLayout.getChildAt(i12));
                if (oVar != null) {
                    oVar.f1057z = i10;
                }
            }
        }
        for (int i13 = 0; i13 < childCount; i13++) {
            o oVar2 = motionLayout.mFrameArrayList.get(motionLayout.getChildAt(i13));
            if (oVar2 != null) {
                motionLayout.mScene.f(oVar2);
                oVar2.f(motionLayout.getNanoTime(), width, height);
            }
        }
        r.b bVar2 = motionLayout.mScene.f1075c;
        float f10 = bVar2 != null ? bVar2.f1101i : 0.0f;
        if (f10 != 0.0f) {
            boolean z10 = ((double) f10) < 0.0d;
            float fAbs = Math.abs(f10);
            float fMax = -3.4028235E38f;
            float fMin = Float.MAX_VALUE;
            float fMin2 = Float.MAX_VALUE;
            float fMax2 = -3.4028235E38f;
            for (int i14 = 0; i14 < childCount; i14++) {
                o oVar3 = motionLayout.mFrameArrayList.get(motionLayout.getChildAt(i14));
                if (!Float.isNaN(oVar3.f1041j)) {
                    for (int i15 = 0; i15 < childCount; i15++) {
                        o oVar4 = motionLayout.mFrameArrayList.get(motionLayout.getChildAt(i15));
                        if (!Float.isNaN(oVar4.f1041j)) {
                            fMin = Math.min(fMin, oVar4.f1041j);
                            fMax = Math.max(fMax, oVar4.f1041j);
                        }
                    }
                    while (i11 < childCount) {
                        o oVar5 = motionLayout.mFrameArrayList.get(motionLayout.getChildAt(i11));
                        if (!Float.isNaN(oVar5.f1041j)) {
                            oVar5.f1043l = 1.0f / (1.0f - fAbs);
                            if (z10) {
                                oVar5.f1042k = fAbs - (((fMax - oVar5.f1041j) / (fMax - fMin)) * fAbs);
                            } else {
                                oVar5.f1042k = fAbs - (((oVar5.f1041j - fMin) * fAbs) / (fMax - fMin));
                            }
                        }
                        i11++;
                    }
                    return;
                }
                q qVar = oVar3.f1036e;
                float f11 = qVar.f1063e;
                float f12 = qVar.f1064f;
                float f13 = z10 ? f12 - f11 : f12 + f11;
                fMin2 = Math.min(fMin2, f13);
                fMax2 = Math.max(fMax2, f13);
            }
            while (i11 < childCount) {
                o oVar6 = motionLayout.mFrameArrayList.get(motionLayout.getChildAt(i11));
                q qVar2 = oVar6.f1036e;
                float f14 = qVar2.f1063e;
                float f15 = qVar2.f1064f;
                float f16 = z10 ? f15 - f14 : f15 + f14;
                oVar6.f1043l = 1.0f / (1.0f - fAbs);
                oVar6.f1042k = fAbs - (((f16 - fMin2) * fAbs) / (fMax2 - fMin2));
                i11++;
            }
        }
    }

    public void addTransitionListener(i iVar) {
        if (this.D == null) {
            this.D = new ArrayList<>();
        }
        this.D.add(iVar);
    }

    public void animateTo(float f10) {
        r rVar = this.mScene;
        if (rVar == null) {
            return;
        }
        float f11 = this.mTransitionLastPosition;
        float f12 = this.mTransitionPosition;
        if (f11 != f12 && this.f867u) {
            this.mTransitionLastPosition = f12;
        }
        float f13 = this.mTransitionLastPosition;
        if (f13 == f10) {
            return;
        }
        this.f869w = false;
        this.mTransitionGoalPosition = f10;
        r.b bVar = rVar.f1075c;
        this.f865s = (bVar != null ? bVar.f1100h : rVar.f1083k) / 1000.0f;
        setProgress(f10);
        this.mInterpolator = this.mScene.e();
        this.f867u = false;
        this.f864r = getNanoTime();
        this.mInTransition = true;
        this.mTransitionPosition = f13;
        this.mTransitionLastPosition = f13;
        invalidate();
    }

    public final void c() {
        ArrayList<i> arrayList;
        if ((this.f868v == null && ((arrayList = this.D) == null || arrayList.isEmpty())) || this.I == this.mTransitionPosition) {
            return;
        }
        if (this.H != -1) {
            i iVar = this.f868v;
            if (iVar != null) {
                iVar.onTransitionStarted(this, this.f859m, this.f860n);
            }
            ArrayList<i> arrayList2 = this.D;
            if (arrayList2 != null) {
                Iterator<i> it = arrayList2.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionStarted(this, this.f859m, this.f860n);
                }
            }
            this.mIsAnimating = true;
        }
        this.H = -1;
        float f10 = this.mTransitionPosition;
        this.I = f10;
        i iVar2 = this.f868v;
        if (iVar2 != null) {
            iVar2.onTransitionChange(this, this.f859m, this.f860n, f10);
        }
        ArrayList<i> arrayList3 = this.D;
        if (arrayList3 != null) {
            Iterator<i> it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                it2.next().onTransitionChange(this, this.f859m, this.f860n, this.mTransitionPosition);
            }
        }
        this.mIsAnimating = true;
    }

    public final boolean d(float f10, float f11, View view, MotionEvent motionEvent) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                if (d(view.getLeft() + f10, view.getTop() + f11, viewGroup.getChildAt(i10), motionEvent)) {
                    return true;
                }
            }
        }
        float left = view.getLeft() + f10;
        float top = view.getTop() + f11;
        float right = f10 + view.getRight();
        float bottom = f11 + view.getBottom();
        RectF rectF = this.N;
        rectF.set(left, top, right, bottom);
        if (motionEvent.getAction() == 0) {
            if (rectF.contains(motionEvent.getX(), motionEvent.getY()) && view.onTouchEvent(motionEvent)) {
                return true;
            }
        } else if (view.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public void disableAutoTransition(boolean z10) {
        r rVar = this.mScene;
        if (rVar == null) {
            return;
        }
        rVar.f1076d = z10;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int i10;
        int i11;
        char c10;
        int i12;
        d dVar;
        Iterator<o> it;
        Paint paint;
        int i13;
        float f10;
        double dA;
        Paint paint2;
        Canvas canvas2 = canvas;
        char c11 = 0;
        evaluate(false);
        super.dispatchDraw(canvas);
        if (this.mScene == null) {
            return;
        }
        if ((this.mDebugPath & 1) == 1 && !isInEditMode()) {
            this.E++;
            long nanoTime = getNanoTime();
            long j10 = this.F;
            if (j10 != -1) {
                long j11 = nanoTime - j10;
                if (j11 > 200000000) {
                    this.G = ((int) ((this.E / (j11 * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.E = 0;
                    this.F = nanoTime;
                }
            } else {
                this.F = nanoTime;
            }
            Paint paint3 = new Paint();
            paint3.setTextSize(42.0f);
            float progress = ((int) (getProgress() * 1000.0f)) / 10.0f;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.G);
            sb2.append(" fps ");
            int i14 = this.f859m;
            StringBuilder sbA = m0.b.a(a0.b(sb2, i14 == -1 ? "UNDEFINED" : getContext().getResources().getResourceEntryName(i14), " -> "));
            int i15 = this.f860n;
            sbA.append(i15 == -1 ? "UNDEFINED" : getContext().getResources().getResourceEntryName(i15));
            sbA.append(" (progress: ");
            sbA.append(progress);
            sbA.append(" ) state=");
            int i16 = this.mCurrentState;
            sbA.append(i16 == -1 ? "undefined" : i16 != -1 ? getContext().getResources().getResourceEntryName(i16) : "UNDEFINED");
            String string = sbA.toString();
            paint3.setColor(-16777216);
            canvas2.drawText(string, 11.0f, getHeight() - 29, paint3);
            paint3.setColor(-7864184);
            canvas2.drawText(string, 10.0f, getHeight() - 30, paint3);
        }
        if (this.mDebugPath > 1) {
            if (this.mDevModeDraw == null) {
                this.mDevModeDraw = new d();
            }
            d dVar2 = this.mDevModeDraw;
            HashMap<View, o> map = this.mFrameArrayList;
            r rVar = this.mScene;
            r.b bVar = rVar.f1075c;
            int i17 = bVar != null ? bVar.f1100h : rVar.f1083k;
            int i18 = this.mDebugPath;
            dVar2.getClass();
            if (map == null || map.size() == 0) {
                return;
            }
            canvas2.save();
            MotionLayout motionLayout = MotionLayout.this;
            boolean zIsInEditMode = motionLayout.isInEditMode();
            Paint paint4 = dVar2.f883e;
            if (!zIsInEditMode && (i18 & 1) == 2) {
                String str = motionLayout.getContext().getResources().getResourceName(motionLayout.f860n) + ":" + motionLayout.getProgress();
                canvas2.drawText(str, 10.0f, motionLayout.getHeight() - 30, dVar2.f886h);
                canvas2.drawText(str, 11.0f, motionLayout.getHeight() - 29, paint4);
            }
            Iterator<o> it2 = map.values().iterator();
            while (it2.hasNext()) {
                o next = it2.next();
                int iMax = next.f1035d.f1060b;
                ArrayList<q> arrayList = next.f1050s;
                Iterator<q> it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    iMax = Math.max(iMax, it3.next().f1060b);
                }
                int iMax2 = Math.max(iMax, next.f1036e.f1060b);
                if (i18 > 0 && iMax2 == 0) {
                    iMax2 = 1;
                }
                if (iMax2 != 0) {
                    q qVar = next.f1035d;
                    float[] fArr = dVar2.f881c;
                    if (fArr != null) {
                        double[] dArrG = next.f1039h[c11].g();
                        c10 = 0;
                        int[] iArr = dVar2.f880b;
                        if (iArr != null) {
                            Iterator<q> it4 = arrayList.iterator();
                            int i19 = 0;
                            while (it4.hasNext()) {
                                iArr[i19] = it4.next().f1070l;
                                i19++;
                            }
                        }
                        int i20 = 0;
                        int i21 = 0;
                        while (i20 < dArrG.length) {
                            next.f1039h[0].c(dArrG[i20], next.f1045n);
                            qVar.d(next.f1044m, next.f1045n, fArr, i21);
                            i21 += 2;
                            i20++;
                            i17 = i17;
                            i18 = i18;
                        }
                        i10 = i17;
                        i11 = i18;
                        i12 = i21 / 2;
                    } else {
                        i10 = i17;
                        i11 = i18;
                        c10 = 0;
                        i12 = 0;
                    }
                    dVar2.f889k = i12;
                    if (iMax2 >= 1) {
                        int i22 = i10 / 16;
                        float[] fArr2 = dVar2.f879a;
                        if (fArr2 == null || fArr2.length != i22 * 2) {
                            dVar2.f879a = new float[i22 * 2];
                            dVar2.f882d = new Path();
                        }
                        int i23 = dVar2.f891m;
                        float f11 = i23;
                        canvas2.translate(f11, f11);
                        paint4.setColor(1996488704);
                        Paint paint5 = dVar2.f887i;
                        paint5.setColor(1996488704);
                        Paint paint6 = dVar2.f884f;
                        paint6.setColor(1996488704);
                        Paint paint7 = dVar2.f885g;
                        paint7.setColor(1996488704);
                        float[] fArr3 = dVar2.f879a;
                        float f12 = 1.0f / (i22 - 1);
                        HashMap<String, s> map2 = next.f1054w;
                        it = it2;
                        s sVar = map2 == null ? null : map2.get("translationX");
                        HashMap<String, s> map3 = next.f1054w;
                        s sVar2 = map3 == null ? null : map3.get("translationY");
                        HashMap<String, androidx.constraintlayout.motion.widget.h> map4 = next.f1055x;
                        androidx.constraintlayout.motion.widget.h hVar = map4 == null ? null : map4.get("translationX");
                        HashMap<String, androidx.constraintlayout.motion.widget.h> map5 = next.f1055x;
                        androidx.constraintlayout.motion.widget.h hVar2 = map5 == null ? null : map5.get("translationY");
                        int i24 = 0;
                        while (true) {
                            float f13 = Float.NaN;
                            float f14 = 0.0f;
                            if (i24 >= i22) {
                                break;
                            }
                            int i25 = i22;
                            float f15 = i24 * f12;
                            float f16 = next.f1043l;
                            if (f16 != 1.0f) {
                                float f17 = next.f1042k;
                                f10 = f15 < f17 ? 0.0f : f15;
                                paint = paint7;
                                i13 = i24;
                                if (f10 > f17 && f10 < 1.0d) {
                                    f10 = (f10 - f17) * f16;
                                }
                            } else {
                                paint = paint7;
                                i13 = i24;
                                f10 = f15;
                            }
                            double d10 = f10;
                            j1.c cVar = qVar.f1059a;
                            Iterator<q> it5 = arrayList.iterator();
                            while (it5.hasNext()) {
                                Iterator<q> it6 = it5;
                                q next2 = it5.next();
                                Paint paint8 = paint5;
                                j1.c cVar2 = next2.f1059a;
                                if (cVar2 != null) {
                                    float f18 = next2.f1061c;
                                    if (f18 < f10) {
                                        f14 = f18;
                                        cVar = cVar2;
                                    } else if (Float.isNaN(f13)) {
                                        f13 = next2.f1061c;
                                    }
                                }
                                paint5 = paint8;
                                it5 = it6;
                            }
                            Paint paint9 = paint5;
                            if (cVar != null) {
                                if (Float.isNaN(f13)) {
                                    f13 = 1.0f;
                                }
                                float f19 = f13 - f14;
                                dA = (((float) cVar.a((f10 - f14) / f19)) * f19) + f14;
                            } else {
                                dA = d10;
                            }
                            d dVar3 = dVar2;
                            next.f1039h[c10].c(dA, next.f1045n);
                            j1.a aVar = next.f1040i;
                            if (aVar != null) {
                                double[] dArr = next.f1045n;
                                paint2 = paint6;
                                if (dArr.length > 0) {
                                    aVar.c(dA, dArr);
                                }
                            } else {
                                paint2 = paint6;
                            }
                            int i26 = i13 * 2;
                            qVar.d(next.f1044m, next.f1045n, fArr3, i26);
                            if (hVar != null) {
                                fArr3[i26] = hVar.a(f10) + fArr3[i26];
                            } else if (sVar != null) {
                                fArr3[i26] = sVar.a(f10) + fArr3[i26];
                            }
                            if (hVar2 != null) {
                                int i27 = i26 + 1;
                                fArr3[i27] = hVar2.a(f10) + fArr3[i27];
                            } else if (sVar2 != null) {
                                int i28 = i26 + 1;
                                fArr3[i28] = sVar2.a(f10) + fArr3[i28];
                            }
                            i24 = i13 + 1;
                            dVar2 = dVar3;
                            i22 = i25;
                            paint6 = paint2;
                            paint5 = paint9;
                            paint7 = paint;
                        }
                        dVar = dVar2;
                        dVar.a(canvas2, iMax2, dVar.f889k, next);
                        paint4.setColor(-21965);
                        paint6.setColor(-2067046);
                        paint5.setColor(-2067046);
                        paint7.setColor(-13391360);
                        float f20 = -i23;
                        canvas2.translate(f20, f20);
                        dVar.a(canvas2, iMax2, dVar.f889k, next);
                        if (iMax2 == 5) {
                            dVar.f882d.reset();
                            for (int i29 = 0; i29 <= 50; i29++) {
                                next.f1039h[c10].c(next.a(i29 / 50, null), next.f1045n);
                                int[] iArr2 = next.f1044m;
                                double[] dArr2 = next.f1045n;
                                float f21 = qVar.f1063e;
                                float f22 = qVar.f1064f;
                                float f23 = qVar.f1065g;
                                float f24 = qVar.f1066h;
                                for (int i30 = 0; i30 < iArr2.length; i30++) {
                                    float f25 = (float) dArr2[i30];
                                    int i31 = iArr2[i30];
                                    if (i31 == 1) {
                                        f21 = f25;
                                    } else if (i31 == 2) {
                                        f22 = f25;
                                    } else if (i31 == 3) {
                                        f23 = f25;
                                    } else if (i31 == 4) {
                                        f24 = f25;
                                    }
                                }
                                float f26 = f23 + f21;
                                float f27 = f24 + f22;
                                Float.isNaN(Float.NaN);
                                Float.isNaN(Float.NaN);
                                float f28 = f21 + 0.0f;
                                float f29 = f22 + 0.0f;
                                float f30 = f26 + 0.0f;
                                float f31 = f27 + 0.0f;
                                float[] fArr4 = dVar.f888j;
                                fArr4[c10] = f28;
                                fArr4[1] = f29;
                                fArr4[2] = f30;
                                fArr4[3] = f29;
                                fArr4[4] = f30;
                                fArr4[5] = f31;
                                fArr4[6] = f28;
                                fArr4[7] = f31;
                                dVar.f882d.moveTo(f28, f29);
                                dVar.f882d.lineTo(fArr4[2], fArr4[3]);
                                dVar.f882d.lineTo(fArr4[4], fArr4[5]);
                                dVar.f882d.lineTo(fArr4[6], fArr4[7]);
                                dVar.f882d.close();
                            }
                            paint4.setColor(1140850688);
                            canvas2 = canvas;
                            canvas2.translate(2.0f, 2.0f);
                            canvas2.drawPath(dVar.f882d, paint4);
                            canvas2.translate(-2.0f, -2.0f);
                            paint4.setColor(-65536);
                            canvas2.drawPath(dVar.f882d, paint4);
                        }
                        dVar2 = dVar;
                        i17 = i10;
                        i18 = i11;
                        it2 = it;
                        c11 = 0;
                    } else {
                        dVar = dVar2;
                        it = it2;
                    }
                    dVar2 = dVar;
                    i17 = i10;
                    i18 = i11;
                    it2 = it;
                    c11 = 0;
                }
            }
            canvas2.restore();
        }
    }

    public final void e(AttributeSet attributeSet) {
        r rVar;
        r rVar2;
        IS_IN_EDIT_MODE = isInEditMode();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.aliexpress.app.d.C2);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            boolean z10 = true;
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 2) {
                    this.mScene = new r(getContext(), this, typedArrayObtainStyledAttributes.getResourceId(index, -1));
                } else if (index == 1) {
                    this.mCurrentState = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                } else if (index == 4) {
                    this.mTransitionGoalPosition = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                    this.mInTransition = true;
                } else if (index == 0) {
                    z10 = typedArrayObtainStyledAttributes.getBoolean(index, z10);
                } else if (index == 5) {
                    if (this.mDebugPath == 0) {
                        this.mDebugPath = typedArrayObtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == 3) {
                    this.mDebugPath = typedArrayObtainStyledAttributes.getInt(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (!z10) {
                this.mScene = null;
            }
        }
        if (this.mDebugPath != 0 && (rVar2 = this.mScene) != null) {
            int iH = rVar2.h();
            r rVar3 = this.mScene;
            androidx.constraintlayout.widget.b bVarC = rVar3.c(rVar3.h());
            androidx.constraintlayout.motion.widget.a.b(iH, getContext());
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (bVarC.i(childAt.getId()) == null) {
                    androidx.constraintlayout.motion.widget.a.c(childAt);
                }
            }
            Integer[] numArr = (Integer[]) bVarC.f1536c.keySet().toArray(new Integer[0]);
            int length = numArr.length;
            int[] iArr = new int[length];
            for (int i12 = 0; i12 < length; i12++) {
                iArr[i12] = numArr[i12].intValue();
            }
            for (int i13 = 0; i13 < length; i13++) {
                int i14 = iArr[i13];
                androidx.constraintlayout.motion.widget.a.b(i14, getContext());
                findViewById(iArr[i13]);
                int i15 = bVarC.h(i14).f1540d.f1550d;
                int i16 = bVarC.h(i14).f1540d.f1548c;
            }
            SparseIntArray sparseIntArray = new SparseIntArray();
            SparseIntArray sparseIntArray2 = new SparseIntArray();
            for (r.b bVar : this.mScene.f1077e) {
                r.b bVar2 = this.mScene.f1075c;
                Context context = getContext();
                if (bVar.f1096d != -1) {
                    context.getResources().getResourceEntryName(bVar.f1096d);
                }
                if (bVar.f1095c != -1) {
                    context.getResources().getResourceEntryName(bVar.f1095c);
                }
                int i17 = bVar.f1096d;
                int i18 = bVar.f1095c;
                androidx.constraintlayout.motion.widget.a.b(i17, getContext());
                androidx.constraintlayout.motion.widget.a.b(i18, getContext());
                sparseIntArray.get(i17);
                sparseIntArray2.get(i18);
                sparseIntArray.put(i17, i18);
                sparseIntArray2.put(i18, i17);
                this.mScene.c(i17);
                this.mScene.c(i18);
            }
        }
        if (this.mCurrentState != -1 || (rVar = this.mScene) == null) {
            return;
        }
        this.mCurrentState = rVar.h();
        this.f859m = this.mScene.h();
        r.b bVar3 = this.mScene.f1075c;
        this.f860n = bVar3 != null ? bVar3.f1095c : -1;
    }

    public void enableTransition(int i10, boolean z10) {
        r.b transition = getTransition(i10);
        if (z10) {
            transition.f1106n = false;
            return;
        }
        r rVar = this.mScene;
        if (transition == rVar.f1075c) {
            for (r.b bVar : rVar.i(this.mCurrentState)) {
                if (!bVar.f1106n) {
                    this.mScene.f1075c = bVar;
                    break;
                }
            }
        }
        transition.f1106n = true;
    }

    public void evaluate(boolean z10) {
        float f10;
        boolean z11;
        int i10;
        float interpolation;
        boolean z12;
        if (this.f866t == -1) {
            this.f866t = getNanoTime();
        }
        float f11 = this.mTransitionLastPosition;
        if (f11 > 0.0f && f11 < 1.0f) {
            this.mCurrentState = -1;
        }
        boolean z13 = false;
        if (this.A || (this.mInTransition && (z10 || this.mTransitionGoalPosition != f11))) {
            float fSignum = Math.signum(this.mTransitionGoalPosition - f11);
            long nanoTime = getNanoTime();
            Interpolator interpolator = this.mInterpolator;
            if (interpolator instanceof p) {
                f10 = 0.0f;
            } else {
                f10 = (((nanoTime - this.f866t) * fSignum) * 1.0E-9f) / this.f865s;
                this.mLastVelocity = f10;
            }
            float f12 = this.mTransitionLastPosition + f10;
            if (this.f867u) {
                f12 = this.mTransitionGoalPosition;
            }
            if ((fSignum <= 0.0f || f12 < this.mTransitionGoalPosition) && (fSignum > 0.0f || f12 > this.mTransitionGoalPosition)) {
                z11 = false;
            } else {
                f12 = this.mTransitionGoalPosition;
                this.mInTransition = false;
                z11 = true;
            }
            this.mTransitionLastPosition = f12;
            this.mTransitionPosition = f12;
            this.f866t = nanoTime;
            if (interpolator != null && !z11) {
                if (this.f869w) {
                    interpolation = interpolator.getInterpolation((nanoTime - this.f864r) * 1.0E-9f);
                    this.mTransitionLastPosition = interpolation;
                    this.f866t = nanoTime;
                    Interpolator interpolator2 = this.mInterpolator;
                    if (interpolator2 instanceof p) {
                        float fA = ((p) interpolator2).a();
                        this.mLastVelocity = fA;
                        if (Math.abs(fA) * this.f865s <= 1.0E-5f) {
                            this.mInTransition = false;
                        }
                        if (fA > 0.0f && interpolation >= 1.0f) {
                            this.mTransitionLastPosition = 1.0f;
                            this.mInTransition = false;
                            interpolation = 1.0f;
                        }
                        if (fA < 0.0f && interpolation <= 0.0f) {
                            this.mTransitionLastPosition = 0.0f;
                            this.mInTransition = false;
                            f12 = 0.0f;
                        }
                    }
                } else {
                    interpolation = interpolator.getInterpolation(f12);
                    Interpolator interpolator3 = this.mInterpolator;
                    if (interpolator3 instanceof p) {
                        this.mLastVelocity = ((p) interpolator3).a();
                    } else {
                        this.mLastVelocity = ((interpolator3.getInterpolation(f12 + f10) - interpolation) * fSignum) / f10;
                    }
                }
                f12 = interpolation;
            }
            if (Math.abs(this.mLastVelocity) > 1.0E-5f) {
                setState(TransitionState.MOVING);
            }
            if ((fSignum > 0.0f && f12 >= this.mTransitionGoalPosition) || (fSignum <= 0.0f && f12 <= this.mTransitionGoalPosition)) {
                f12 = this.mTransitionGoalPosition;
                this.mInTransition = false;
            }
            float f13 = f12;
            if (f13 >= 1.0f || f13 <= 0.0f) {
                this.mInTransition = false;
                setState(TransitionState.FINISHED);
            }
            int childCount = getChildCount();
            this.A = false;
            long nanoTime2 = getNanoTime();
            this.mPostInterpolationPosition = f13;
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                o oVar = this.mFrameArrayList.get(childAt);
                if (oVar != null) {
                    this.A = oVar.d(f13, nanoTime2, childAt, this.J) | this.A;
                }
            }
            boolean z14 = (fSignum > 0.0f && f13 >= this.mTransitionGoalPosition) || (fSignum <= 0.0f && f13 <= this.mTransitionGoalPosition);
            if (!this.A && !this.mInTransition && z14) {
                setState(TransitionState.FINISHED);
            }
            if (this.mMeasureDuringTransition) {
                requestLayout();
            }
            this.A = (!z14) | this.A;
            if (f13 <= 0.0f && (i10 = this.f859m) != -1 && this.mCurrentState != i10) {
                this.mCurrentState = i10;
                this.mScene.c(i10).a(this);
                setState(TransitionState.FINISHED);
                z13 = true;
            }
            if (f13 >= 1.0d) {
                int i12 = this.mCurrentState;
                int i13 = this.f860n;
                if (i12 != i13) {
                    this.mCurrentState = i13;
                    this.mScene.c(i13).a(this);
                    setState(TransitionState.FINISHED);
                    z13 = true;
                }
            }
            if (this.A || this.mInTransition) {
                invalidate();
            } else if ((fSignum > 0.0f && f13 == 1.0f) || (fSignum < 0.0f && f13 == 0.0f)) {
                setState(TransitionState.FINISHED);
            }
            if ((!this.A && this.mInTransition && fSignum > 0.0f && f13 == 1.0f) || (fSignum < 0.0f && f13 == 0.0f)) {
                onNewStateAttachHandlers();
            }
        }
        float f14 = this.mTransitionLastPosition;
        if (f14 < 1.0f) {
            if (f14 <= 0.0f) {
                int i14 = this.mCurrentState;
                int i15 = this.f859m;
                z12 = i14 == i15 ? z13 : true;
                this.mCurrentState = i15;
            }
            this.M |= z13;
            if (z13 && !this.K) {
                requestLayout();
            }
            this.mTransitionPosition = this.mTransitionLastPosition;
        }
        int i16 = this.mCurrentState;
        int i17 = this.f860n;
        z12 = i16 == i17 ? z13 : true;
        this.mCurrentState = i17;
        z13 = z12;
        this.M |= z13;
        if (z13) {
            requestLayout();
        }
        this.mTransitionPosition = this.mTransitionLastPosition;
    }

    public final void f() {
        ArrayList<i> arrayList;
        if (this.f868v == null && ((arrayList = this.D) == null || arrayList.isEmpty())) {
            return;
        }
        this.mIsAnimating = false;
        for (Integer num : this.mTransitionCompleted) {
            i iVar = this.f868v;
            if (iVar != null) {
                iVar.onTransitionCompleted(this, num.intValue());
            }
            ArrayList<i> arrayList2 = this.D;
            if (arrayList2 != null) {
                Iterator<i> it = arrayList2.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionCompleted(this, num.intValue());
                }
            }
        }
        this.mTransitionCompleted.clear();
    }

    public void fireTransitionCompleted() {
        ArrayList<i> arrayList;
        if ((this.f868v != null || ((arrayList = this.D) != null && !arrayList.isEmpty())) && this.H == -1) {
            this.H = this.mCurrentState;
            int iIntValue = !this.mTransitionCompleted.isEmpty() ? ((Integer) ah1.c.a(1, this.mTransitionCompleted)).intValue() : -1;
            int i10 = this.mCurrentState;
            if (iIntValue != i10 && i10 != -1) {
                this.mTransitionCompleted.add(Integer.valueOf(i10));
            }
        }
        f();
    }

    public void fireTrigger(int i10, boolean z10, float f10) {
        i iVar = this.f868v;
        if (iVar != null) {
            iVar.onTransitionTrigger(this, i10, z10, f10);
        }
        ArrayList<i> arrayList = this.D;
        if (arrayList != null) {
            Iterator<i> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onTransitionTrigger(this, i10, z10, f10);
            }
        }
    }

    public void getAnchorDpDt(int i10, float f10, float f11, float f12, float[] fArr) {
        HashMap<View, o> map = this.mFrameArrayList;
        View viewById = getViewById(i10);
        o oVar = map.get(viewById);
        if (oVar != null) {
            oVar.b(f10, f11, f12, fArr);
            viewById.getY();
        } else {
            if (viewById == null) {
                return;
            }
            viewById.getContext().getResources().getResourceName(i10);
        }
    }

    public androidx.constraintlayout.widget.b getConstraintSet(int i10) {
        r rVar = this.mScene;
        if (rVar == null) {
            return null;
        }
        return rVar.c(i10);
    }

    public int[] getConstraintSetIds() {
        r rVar = this.mScene;
        if (rVar == null) {
            return null;
        }
        SparseArray<androidx.constraintlayout.widget.b> sparseArray = rVar.f1080h;
        int size = sparseArray.size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = sparseArray.keyAt(i10);
        }
        return iArr;
    }

    public String getConstraintSetNames(int i10) {
        r rVar = this.mScene;
        if (rVar == null) {
            return null;
        }
        for (Map.Entry<String, Integer> entry : rVar.f1081i.entrySet()) {
            if (entry.getValue().intValue() == i10) {
                return entry.getKey();
            }
        }
        return null;
    }

    public int getCurrentState() {
        return this.mCurrentState;
    }

    public void getDebugMode(boolean z10) {
        this.mDebugPath = z10 ? 2 : 1;
        invalidate();
    }

    public ArrayList<r.b> getDefinedTransitions() {
        r rVar = this.mScene;
        if (rVar == null) {
            return null;
        }
        return rVar.f1077e;
    }

    public androidx.constraintlayout.motion.widget.b getDesignTool() {
        if (this.f872z == null) {
            this.f872z = new androidx.constraintlayout.motion.widget.b();
        }
        return this.f872z;
    }

    public int getEndState() {
        return this.f860n;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.mTransitionLastPosition;
    }

    public int getStartState() {
        return this.f859m;
    }

    public float getTargetPosition() {
        return this.mTransitionGoalPosition;
    }

    public r.b getTransition(int i10) {
        for (r.b bVar : this.mScene.f1077e) {
            if (bVar.f1093a == i10) {
                return bVar;
            }
        }
        return null;
    }

    public Bundle getTransitionState() {
        if (this.L == null) {
            this.L = new h();
        }
        h hVar = this.L;
        MotionLayout motionLayout = MotionLayout.this;
        hVar.f905d = motionLayout.f860n;
        hVar.f904c = motionLayout.f859m;
        hVar.f903b = motionLayout.getVelocity();
        hVar.f902a = motionLayout.getProgress();
        h hVar2 = this.L;
        hVar2.getClass();
        Bundle bundle = new Bundle();
        bundle.putFloat("motion.progress", hVar2.f902a);
        bundle.putFloat("motion.velocity", hVar2.f903b);
        bundle.putInt("motion.StartState", hVar2.f904c);
        bundle.putInt("motion.EndState", hVar2.f905d);
        return bundle;
    }

    public long getTransitionTimeMs() {
        r rVar = this.mScene;
        if (rVar != null) {
            r.b bVar = rVar.f1075c;
            this.f865s = (bVar != null ? bVar.f1100h : rVar.f1083k) / 1000.0f;
        }
        return (long) (this.f865s * 1000.0f);
    }

    public float getVelocity() {
        return this.mLastVelocity;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0165  */
    public void getViewVelocity(View view, float f10, float f11, float[] fArr, int i10) {
        float[] fArr2;
        float f12;
        char c10;
        char c11;
        androidx.constraintlayout.motion.widget.h hVar;
        double[] dArr;
        float fA = this.mLastVelocity;
        float f13 = this.mTransitionLastPosition;
        if (this.mInterpolator != null) {
            float fSignum = Math.signum(this.mTransitionGoalPosition - f13);
            float interpolation = this.mInterpolator.getInterpolation(this.mTransitionLastPosition + 1.0E-5f);
            float interpolation2 = this.mInterpolator.getInterpolation(this.mTransitionLastPosition);
            fA = (((interpolation - interpolation2) / 1.0E-5f) * fSignum) / this.f865s;
            f13 = interpolation2;
        }
        Interpolator interpolator = this.mInterpolator;
        if (interpolator instanceof p) {
            fA = ((p) interpolator).a();
        }
        float f14 = fA;
        o oVar = this.mFrameArrayList.get(view);
        if ((i10 & 1) == 0) {
            int width = view.getWidth();
            int height = view.getHeight();
            float[] fArr3 = oVar.f1051t;
            float fA2 = oVar.a(f13, fArr3);
            HashMap<String, s> map = oVar.f1054w;
            s sVar = map == null ? null : map.get("translationX");
            HashMap<String, s> map2 = oVar.f1054w;
            s sVar2 = map2 == null ? null : map2.get("translationY");
            HashMap<String, s> map3 = oVar.f1054w;
            s sVar3 = map3 == null ? null : map3.get("rotation");
            c10 = 1;
            HashMap<String, s> map4 = oVar.f1054w;
            c11 = 0;
            s sVar4 = map4 == null ? null : map4.get("scaleX");
            HashMap<String, s> map5 = oVar.f1054w;
            f12 = f14;
            s sVar5 = map5 == null ? null : map5.get("scaleY");
            HashMap<String, androidx.constraintlayout.motion.widget.h> map6 = oVar.f1055x;
            androidx.constraintlayout.motion.widget.h hVar2 = map6 == null ? null : map6.get("translationX");
            HashMap<String, androidx.constraintlayout.motion.widget.h> map7 = oVar.f1055x;
            androidx.constraintlayout.motion.widget.h hVar3 = map7 == null ? null : map7.get("translationY");
            HashMap<String, androidx.constraintlayout.motion.widget.h> map8 = oVar.f1055x;
            androidx.constraintlayout.motion.widget.h hVar4 = map8 == null ? null : map8.get("rotation");
            HashMap<String, androidx.constraintlayout.motion.widget.h> map9 = oVar.f1055x;
            androidx.constraintlayout.motion.widget.h hVar5 = map9 == null ? null : map9.get("scaleX");
            HashMap<String, androidx.constraintlayout.motion.widget.h> map10 = oVar.f1055x;
            androidx.constraintlayout.motion.widget.h hVar6 = map10 == null ? null : map10.get("scaleY");
            j1.h hVar7 = new j1.h();
            hVar7.f14151e = 0.0f;
            hVar7.f14150d = 0.0f;
            hVar7.f14149c = 0.0f;
            hVar7.f14148b = 0.0f;
            hVar7.f14147a = 0.0f;
            if (sVar3 != null) {
                hVar7.f14151e = (float) sVar3.f1113a.e(fA2);
                hVar7.f14152f = sVar3.a(fA2);
            }
            if (sVar != null) {
                hVar7.f14149c = (float) sVar.f1113a.e(fA2);
            }
            if (sVar2 != null) {
                hVar7.f14150d = (float) sVar2.f1113a.e(fA2);
            }
            if (sVar4 != null) {
                hVar7.f14147a = (float) sVar4.f1113a.e(fA2);
            }
            if (sVar5 != null) {
                hVar7.f14148b = (float) sVar5.f1113a.e(fA2);
            }
            if (hVar4 != null) {
                hVar7.f14151e = hVar4.b(fA2);
            }
            if (hVar2 != null) {
                hVar7.f14149c = hVar2.b(fA2);
            }
            if (hVar3 != null) {
                hVar7.f14150d = hVar3.b(fA2);
            }
            if (hVar5 == null && hVar6 == null) {
                hVar = hVar6;
            } else {
                if (hVar5 == null) {
                    hVar7.f14147a = hVar5.b(fA2);
                }
                if (hVar6 == 0) {
                    hVar = hVar6;
                    hVar7.f14148b = hVar.b(fA2);
                } else {
                    hVar = hVar6;
                }
            }
            j1.a aVar = oVar.f1040i;
            if (aVar != null) {
                double[] dArr2 = oVar.f1045n;
                if (dArr2.length > 0) {
                    double d10 = fA2;
                    aVar.c(d10, dArr2);
                    oVar.f1040i.f(d10, oVar.f1046o);
                    int[] iArr = oVar.f1044m;
                    double[] dArr3 = oVar.f1046o;
                    double[] dArr4 = oVar.f1045n;
                    oVar.f1035d.getClass();
                    q.h(f10, f11, fArr, iArr, dArr3, dArr4);
                }
                hVar7.a(f10, f11, width, height, fArr);
            } else if (oVar.f1039h != null) {
                double dA = oVar.a(fA2, fArr3);
                oVar.f1039h[0].f(dA, oVar.f1046o);
                oVar.f1039h[0].c(dA, oVar.f1045n);
                float f15 = fArr3[0];
                int i11 = 0;
                while (true) {
                    dArr = oVar.f1046o;
                    if (i11 >= dArr.length) {
                        break;
                    }
                    dArr[i11] = dArr[i11] * ((double) f15);
                    i11++;
                }
                int[] iArr2 = oVar.f1044m;
                double[] dArr5 = oVar.f1045n;
                oVar.f1035d.getClass();
                q.h(f10, f11, fArr, iArr2, dArr, dArr5);
                hVar7.a(f10, f11, width, height, fArr);
            } else {
                q qVar = oVar.f1036e;
                float f16 = qVar.f1063e;
                q qVar2 = oVar.f1035d;
                float f17 = f16 - qVar2.f1063e;
                float f18 = qVar.f1064f - qVar2.f1064f;
                float f19 = qVar.f1065g - qVar2.f1065g;
                float f20 = f18 + (qVar.f1066h - qVar2.f1066h);
                fArr[0] = ((f17 + f19) * f10) + ((1.0f - f10) * f17);
                fArr[1] = (f20 * f11) + ((1.0f - f11) * f18);
                hVar7.f14151e = 0.0f;
                hVar7.f14150d = 0.0f;
                hVar7.f14149c = 0.0f;
                hVar7.f14148b = 0.0f;
                hVar7.f14147a = 0.0f;
                if (sVar3 != null) {
                    hVar7.f14151e = (float) sVar3.f1113a.e(fA2);
                    hVar7.f14152f = sVar3.a(fA2);
                }
                if (sVar != 0) {
                    hVar7.f14149c = (float) sVar.f1113a.e(fA2);
                }
                if (sVar2 != null) {
                    hVar7.f14150d = (float) sVar2.f1113a.e(fA2);
                }
                if (sVar4 != null) {
                    hVar7.f14147a = (float) sVar4.f1113a.e(fA2);
                }
                if (sVar5 != null) {
                    hVar7.f14148b = (float) sVar5.f1113a.e(fA2);
                }
                if (hVar4 != null) {
                    hVar7.f14151e = hVar4.b(fA2);
                }
                if (hVar2 != null) {
                    hVar7.f14149c = hVar2.b(fA2);
                }
                if (hVar3 != null) {
                    hVar7.f14150d = hVar3.b(fA2);
                }
                if (hVar5 != null || hVar != null) {
                    if (hVar5 == null) {
                        hVar7.f14147a = hVar5.b(fA2);
                    }
                    if (hVar == null) {
                        hVar7.f14148b = hVar.b(fA2);
                    }
                }
                fArr2 = fArr;
                hVar7.a(f10, f11, width, height, fArr2);
            }
            fArr2 = fArr;
        } else {
            fArr2 = fArr;
            f12 = f14;
            c10 = 1;
            c11 = 0;
            oVar.b(f13, f10, f11, fArr2);
        }
        if (i10 < 2) {
            fArr2[c11] = fArr2[c11] * f12;
            fArr2[c10] = fArr2[c10] * f12;
        }
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return super.isAttachedToWindow();
    }

    public boolean isInteractionEnabled() {
        return this.f863q;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void loadLayoutDescription(int i10) {
        w wVar;
        if (i10 == 0) {
            this.mScene = null;
            return;
        }
        try {
            this.mScene = new r(getContext(), this, i10);
            if (isAttachedToWindow()) {
                this.mScene.m(this);
                this.mModel.d(this.mScene.c(this.f859m), this.mScene.c(this.f860n));
                rebuildScene();
                r rVar = this.mScene;
                boolean zIsRtl = isRtl();
                rVar.f1089q = zIsRtl;
                r.b bVar = rVar.f1075c;
                if (bVar == null || (wVar = bVar.f1103k) == null) {
                    return;
                }
                wVar.b(zIsRtl);
            }
        } catch (Exception e10) {
            throw new IllegalArgumentException("unable to parse MotionScene file", e10);
        }
    }

    public int lookUpConstraintId(String str) {
        r rVar = this.mScene;
        if (rVar == null) {
            return 0;
        }
        return rVar.f1081i.get(str).intValue();
    }

    public f obtainVelocityTracker() {
        g gVar = g.f900b;
        gVar.f901a = VelocityTracker.obtain();
        return gVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        r.b bVar;
        int i10;
        super.onAttachedToWindow();
        r rVar = this.mScene;
        if (rVar != null && (i10 = this.mCurrentState) != -1) {
            androidx.constraintlayout.widget.b bVarC = rVar.c(i10);
            this.mScene.m(this);
            if (bVarC != null) {
                bVarC.b(this);
            }
            this.f859m = this.mCurrentState;
        }
        onNewStateAttachHandlers();
        h hVar = this.L;
        if (hVar != null) {
            hVar.a();
            return;
        }
        r rVar2 = this.mScene;
        if (rVar2 == null || (bVar = rVar2.f1075c) == null || bVar.f1105m != 4) {
            return;
        }
        transitionToEnd();
        setState(TransitionState.SETUP);
        setState(TransitionState.MOVING);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        r.b bVar;
        w wVar;
        int i10;
        RectF rectFA;
        r rVar = this.mScene;
        if (rVar == null || !this.f863q || (bVar = rVar.f1075c) == null || bVar.f1106n || (wVar = bVar.f1103k) == null) {
            return false;
        }
        if ((motionEvent.getAction() == 0 && (rectFA = wVar.a(this, new RectF())) != null && !rectFA.contains(motionEvent.getX(), motionEvent.getY())) || (i10 = wVar.f1143e) == -1) {
            return false;
        }
        View view = this.O;
        if (view == null || view.getId() != i10) {
            this.O = findViewById(i10);
        }
        View view2 = this.O;
        if (view2 == null) {
            return false;
        }
        float left = view2.getLeft();
        float top = this.O.getTop();
        float right = this.O.getRight();
        float bottom = this.O.getBottom();
        RectF rectF = this.N;
        rectF.set(left, top, right, bottom);
        if (!rectF.contains(motionEvent.getX(), motionEvent.getY()) || d(0.0f, 0.0f, this.O, motionEvent)) {
            return false;
        }
        return onTouchEvent(motionEvent);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) throws Throwable {
        MotionLayout motionLayout;
        this.K = true;
        try {
            if (this.mScene == null) {
                super.onLayout(z10, i10, i11, i12, i13);
                this.K = false;
                return;
            }
            motionLayout = this;
            int i14 = i12 - i10;
            int i15 = i13 - i11;
            try {
                if (motionLayout.mLastLayoutWidth != i14 || motionLayout.mLastLayoutHeight != i15) {
                    rebuildScene();
                    evaluate(true);
                }
                motionLayout.mLastLayoutWidth = i14;
                motionLayout.mLastLayoutHeight = i15;
                motionLayout.mOldWidth = i14;
                motionLayout.mOldHeight = i15;
                motionLayout.K = false;
                return;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            motionLayout = this;
        }
        Throwable th4 = th;
        motionLayout.K = false;
        throw th4;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:0x0074  */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        boolean z10;
        if (this.mScene == null) {
            super.onMeasure(i10, i11);
            return;
        }
        boolean z11 = true;
        boolean z12 = (this.f861o == i10 && this.f862p == i11) ? false : true;
        if (this.M) {
            this.M = false;
            onNewStateAttachHandlers();
            f();
            z12 = true;
        }
        if (this.mDirtyHierarchy) {
            z12 = true;
        }
        this.f861o = i10;
        this.f862p = i11;
        int iH = this.mScene.h();
        r.b bVar = this.mScene.f1075c;
        int i12 = bVar == null ? -1 : bVar.f1095c;
        if (!z12) {
            e eVar = this.mModel;
            if (iH == eVar.f897e && i12 == eVar.f898f) {
                z10 = true;
            } else if (this.f859m != -1) {
                super.onMeasure(i10, i11);
                this.mModel.d(this.mScene.c(iH), this.mScene.c(i12));
                this.mModel.e();
                e eVar2 = this.mModel;
                eVar2.f897e = iH;
                eVar2.f898f = i12;
                z10 = false;
            } else {
                z10 = true;
            }
        } else if (this.f859m != -1) {
            super.onMeasure(i10, i11);
            this.mModel.d(this.mScene.c(iH), this.mScene.c(i12));
            this.mModel.e();
            e eVar3 = this.mModel;
            eVar3.f897e = iH;
            eVar3.f898f = i12;
            z10 = false;
        } else {
            z10 = true;
        }
        if (this.mMeasureDuringTransition || z10) {
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            int iR = this.mLayoutWidget.r() + getPaddingRight() + getPaddingLeft();
            int iO = this.mLayoutWidget.o() + paddingBottom;
            int i13 = this.mWidthMeasureMode;
            if (i13 == Integer.MIN_VALUE || i13 == 0) {
                int i14 = this.mStartWrapWidth;
                iR = (int) ((this.mPostInterpolationPosition * (this.mEndWrapWidth - i14)) + i14);
                requestLayout();
            }
            int i15 = this.mHeightMeasureMode;
            if (i15 == Integer.MIN_VALUE || i15 == 0) {
                int i16 = this.mStartWrapHeight;
                iO = (int) ((this.mPostInterpolationPosition * (this.mEndWrapHeight - i16)) + i16);
                requestLayout();
            }
            setMeasuredDimension(iR, iO);
        }
        float fSignum = Math.signum(this.mTransitionGoalPosition - this.mTransitionLastPosition);
        long nanoTime = getNanoTime();
        Interpolator interpolator = this.mInterpolator;
        float interpolation = this.mTransitionLastPosition + (!(interpolator instanceof j1.g) ? (((nanoTime - this.f866t) * fSignum) * 1.0E-9f) / this.f865s : 0.0f);
        if (this.f867u) {
            interpolation = this.mTransitionGoalPosition;
        }
        if ((fSignum <= 0.0f || interpolation < this.mTransitionGoalPosition) && (fSignum > 0.0f || interpolation > this.mTransitionGoalPosition)) {
            z11 = false;
        } else {
            interpolation = this.mTransitionGoalPosition;
        }
        if (interpolator != null && !z11) {
            interpolation = this.f869w ? interpolator.getInterpolation((nanoTime - this.f864r) * 1.0E-9f) : interpolator.getInterpolation(interpolation);
        }
        if ((fSignum > 0.0f && interpolation >= this.mTransitionGoalPosition) || (fSignum <= 0.0f && interpolation <= this.mTransitionGoalPosition)) {
            interpolation = this.mTransitionGoalPosition;
        }
        float f10 = interpolation;
        this.mPostInterpolationPosition = f10;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            o oVar = this.mFrameArrayList.get(childAt);
            if (oVar != null) {
                oVar.d(f10, nanoTime2, childAt, this.J);
            }
        }
        if (this.mMeasureDuringTransition) {
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v6 */
    @Override // androidx.core.view.c0
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr, int i12) {
        r.b bVar;
        boolean z10;
        char c10;
        ?? r15;
        w wVar;
        float f10;
        w wVar2;
        w wVar3;
        int i13;
        r rVar = this.mScene;
        if (rVar == null || (bVar = rVar.f1075c) == null || (z10 = bVar.f1106n)) {
            return;
        }
        if (z10 || (wVar3 = bVar.f1103k) == null || (i13 = wVar3.f1143e) == -1 || view.getId() == i13) {
            r rVar2 = this.mScene;
            if (rVar2 != null) {
                r.b bVar2 = rVar2.f1075c;
                if ((bVar2 == null || (wVar2 = bVar2.f1103k) == null) ? false : wVar2.f1156r) {
                    float f11 = this.mTransitionPosition;
                    if ((f11 == 1.0f || f11 == 0.0f) && view.canScrollVertically(-1)) {
                        return;
                    }
                }
            }
            if (bVar.f1103k != null) {
                w wVar4 = this.mScene.f1075c.f1103k;
                if ((wVar4.f1158t & 1) != 0) {
                    float f12 = i10;
                    float f13 = i11;
                    wVar4.f1153o.getAnchorDpDt(wVar4.f1142d, wVar4.f1153o.getProgress(), wVar4.f1146h, wVar4.f1145g, wVar4.f1150l);
                    float f14 = wVar4.f1147i;
                    float[] fArr = wVar4.f1150l;
                    if (f14 != 0.0f) {
                        if (fArr[0] == 0.0f) {
                            fArr[0] = 1.0E-7f;
                        }
                        f10 = (f12 * f14) / fArr[0];
                    } else {
                        if (fArr[1] == 0.0f) {
                            fArr[1] = 1.0E-7f;
                        }
                        f10 = (f13 * wVar4.f1148j) / fArr[1];
                    }
                    float f15 = this.mTransitionLastPosition;
                    if ((f15 <= 0.0f && f10 < 0.0f) || (f15 >= 1.0f && f10 > 0.0f)) {
                        view.setNestedScrollingEnabled(false);
                        view.post(new a(view));
                        return;
                    }
                }
            }
            float f16 = this.mTransitionPosition;
            long nanoTime = getNanoTime();
            float f17 = i10;
            this.mScrollTargetDX = f17;
            float f18 = i11;
            this.mScrollTargetDY = f18;
            this.mScrollTargetDT = (float) ((nanoTime - this.mScrollTargetTime) * 1.0E-9d);
            this.mScrollTargetTime = nanoTime;
            r.b bVar3 = this.mScene.f1075c;
            if (bVar3 == null || (wVar = bVar3.f1103k) == null) {
                c10 = 1;
                r15 = 0;
            } else {
                MotionLayout motionLayout = wVar.f1153o;
                float progress = motionLayout.getProgress();
                if (!wVar.f1149k) {
                    wVar.f1149k = true;
                    motionLayout.setProgress(progress);
                }
                c10 = 1;
                wVar.f1153o.getAnchorDpDt(wVar.f1142d, progress, wVar.f1146h, wVar.f1145g, wVar.f1150l);
                float f19 = wVar.f1147i;
                float[] fArr2 = wVar.f1150l;
                r15 = 0;
                r15 = 0;
                if (Math.abs((wVar.f1148j * fArr2[1]) + (f19 * fArr2[0])) < 0.01d) {
                    fArr2[0] = 0.01f;
                    fArr2[1] = 0.01f;
                }
                float f20 = wVar.f1147i;
                float fMax = Math.max(Math.min(progress + (f20 != 0.0f ? (f17 * f20) / fArr2[0] : (f18 * wVar.f1148j) / fArr2[1]), 1.0f), 0.0f);
                if (fMax != motionLayout.getProgress()) {
                    motionLayout.setProgress(fMax);
                }
            }
            if (f16 != this.mTransitionPosition) {
                iArr[r15] = i10;
                iArr[c10] = i11;
            }
            evaluate(r15);
            if (iArr[r15] == 0 && iArr[c10] == 0) {
                return;
            }
            this.mUndergoingMotion = true;
        }
    }

    @Override // androidx.core.view.c0
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14) {
    }

    @Override // androidx.core.view.c0
    public void onNestedScrollAccepted(View view, View view2, int i10, int i11) {
    }

    public void onNewStateAttachHandlers() {
        r.b bVar;
        w wVar;
        View viewFindViewById;
        View viewFindViewById2;
        r rVar = this.mScene;
        if (rVar == null) {
            return;
        }
        if (rVar.b(this, this.mCurrentState)) {
            requestLayout();
            return;
        }
        int i10 = this.mCurrentState;
        View view = null;
        if (i10 != -1) {
            r rVar2 = this.mScene;
            ArrayList<r.b> arrayList = rVar2.f1077e;
            for (r.b bVar2 : arrayList) {
                if (bVar2.f1104l.size() > 0) {
                    Iterator<r.b.a> it = bVar2.f1104l.iterator();
                    while (it.hasNext()) {
                        int i11 = it.next().f1111b;
                        if (i11 != -1 && (viewFindViewById2 = findViewById(i11)) != null) {
                            viewFindViewById2.setOnClickListener(null);
                        }
                    }
                }
            }
            ArrayList<r.b> arrayList2 = rVar2.f1079g;
            for (r.b bVar3 : arrayList2) {
                if (bVar3.f1104l.size() > 0) {
                    Iterator<r.b.a> it2 = bVar3.f1104l.iterator();
                    while (it2.hasNext()) {
                        int i12 = it2.next().f1111b;
                        if (i12 != -1 && (viewFindViewById = findViewById(i12)) != null) {
                            viewFindViewById.setOnClickListener(null);
                        }
                    }
                }
            }
            for (r.b bVar4 : arrayList) {
                if (bVar4.f1104l.size() > 0) {
                    Iterator<r.b.a> it3 = bVar4.f1104l.iterator();
                    while (it3.hasNext()) {
                        it3.next().a(this, i10, bVar4);
                    }
                }
            }
            for (r.b bVar5 : arrayList2) {
                if (bVar5.f1104l.size() > 0) {
                    Iterator<r.b.a> it4 = bVar5.f1104l.iterator();
                    while (it4.hasNext()) {
                        it4.next().a(this, i10, bVar5);
                    }
                }
            }
        }
        if (!this.mScene.o() || (bVar = this.mScene.f1075c) == null || (wVar = bVar.f1103k) == null) {
            return;
        }
        int i13 = wVar.f1142d;
        if (i13 != -1) {
            MotionLayout motionLayout = wVar.f1153o;
            View viewFindViewById3 = motionLayout.findViewById(i13);
            if (viewFindViewById3 == null) {
                androidx.constraintlayout.motion.widget.a.b(wVar.f1142d, motionLayout.getContext());
            }
            view = viewFindViewById3;
        }
        if (view instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            nestedScrollView.setOnTouchListener(new u());
            nestedScrollView.setOnScrollChangeListener(new v());
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        w wVar;
        r rVar = this.mScene;
        if (rVar != null) {
            boolean zIsRtl = isRtl();
            rVar.f1089q = zIsRtl;
            r.b bVar = rVar.f1075c;
            if (bVar == null || (wVar = bVar.f1103k) == null) {
                return;
            }
            wVar.b(zIsRtl);
        }
    }

    @Override // androidx.core.view.c0
    public boolean onStartNestedScroll(View view, View view2, int i10, int i11) {
        r.b bVar;
        w wVar;
        r rVar = this.mScene;
        return (rVar == null || (bVar = rVar.f1075c) == null || (wVar = bVar.f1103k) == null || (wVar.f1158t & 2) != 0) ? false : true;
    }

    @Override // androidx.core.view.c0
    public void onStopNestedScroll(View view, int i10) {
        w wVar;
        r rVar = this.mScene;
        if (rVar == null) {
            return;
        }
        float f10 = this.mScrollTargetDX;
        float f11 = this.mScrollTargetDT;
        float f12 = f10 / f11;
        float f13 = this.mScrollTargetDY / f11;
        r.b bVar = rVar.f1075c;
        if (bVar == null || (wVar = bVar.f1103k) == null) {
            return;
        }
        wVar.f1149k = false;
        MotionLayout motionLayout = wVar.f1153o;
        float progress = motionLayout.getProgress();
        wVar.f1153o.getAnchorDpDt(wVar.f1142d, progress, wVar.f1146h, wVar.f1145g, wVar.f1150l);
        float f14 = wVar.f1147i;
        float[] fArr = wVar.f1150l;
        float f15 = f14 != 0.0f ? (f12 * f14) / fArr[0] : (f13 * wVar.f1148j) / fArr[1];
        if (!Float.isNaN(f15)) {
            progress += f15 / 3.0f;
        }
        if (progress != 0.0f) {
            boolean z10 = progress != 1.0f;
            int i11 = wVar.f1141c;
            if ((i11 != 3) && z10) {
                motionLayout.touchAnimateTo(i11, ((double) progress) >= 0.5d ? 1.0f : 0.0f, f15);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x004e  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float f10;
        f fVar;
        f fVar2;
        w wVar;
        char c10;
        char c11;
        int i10;
        float f11;
        char c12;
        char c13;
        char c14;
        View viewFindViewById;
        RectF rectF;
        MotionEvent motionEvent2;
        r.b bVar;
        w wVar2;
        RectF rectFA;
        r rVar = this.mScene;
        if (rVar == null || !this.f863q || !rVar.o()) {
            return super.onTouchEvent(motionEvent);
        }
        r rVar2 = this.mScene;
        r.b bVar2 = rVar2.f1075c;
        if (bVar2 != null && bVar2.f1106n) {
            return super.onTouchEvent(motionEvent);
        }
        int currentState = getCurrentState();
        RectF rectF2 = new RectF();
        f fVar3 = rVar2.f1088p;
        MotionLayout motionLayout = rVar2.f1073a;
        if (fVar3 == null) {
            rVar2.f1088p = motionLayout.obtainVelocityTracker();
        }
        VelocityTracker velocityTracker = ((g) rVar2.f1088p).f901a;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        if (currentState == -1) {
            f10 = 0.0f;
        } else {
            int action = motionEvent.getAction();
            if (action == 0) {
                rVar2.f1090r = motionEvent.getRawX();
                rVar2.f1091s = motionEvent.getRawY();
                rVar2.f1085m = motionEvent;
                rVar2.f1086n = false;
                w wVar3 = rVar2.f1075c.f1103k;
                if (wVar3 == null) {
                    return true;
                }
                int i11 = wVar3.f1144f;
                if (i11 == -1 || (viewFindViewById = motionLayout.findViewById(i11)) == null) {
                    rectF = null;
                } else {
                    rectF2.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
                    rectF = rectF2;
                }
                if (rectF != null && !rectF.contains(rVar2.f1085m.getX(), rVar2.f1085m.getY())) {
                    rVar2.f1085m = null;
                    rVar2.f1086n = true;
                    return true;
                }
                RectF rectFA2 = rVar2.f1075c.f1103k.a(motionLayout, rectF2);
                if (rectFA2 == null || rectFA2.contains(rVar2.f1085m.getX(), rVar2.f1085m.getY())) {
                    rVar2.f1087o = false;
                } else {
                    rVar2.f1087o = true;
                }
                w wVar4 = rVar2.f1075c.f1103k;
                float f12 = rVar2.f1090r;
                float f13 = rVar2.f1091s;
                wVar4.f1151m = f12;
                wVar4.f1152n = f13;
                return true;
            }
            if (action == 2 && !rVar2.f1086n) {
                float rawY = motionEvent.getRawY() - rVar2.f1091s;
                float rawX = motionEvent.getRawX() - rVar2.f1090r;
                if ((rawX == 0.0d && rawY == 0.0d) || (motionEvent2 = rVar2.f1085m) == null) {
                    return true;
                }
                if (currentState != -1) {
                    ArrayList<r.b> arrayListI = rVar2.i(currentState);
                    f10 = 0.0f;
                    RectF rectF3 = new RectF();
                    float f14 = 0.0f;
                    r.b bVar3 = null;
                    for (r.b bVar4 : arrayListI) {
                        if (!bVar4.f1106n && (wVar2 = bVar4.f1103k) != null) {
                            wVar2.b(rVar2.f1089q);
                            RectF rectFA3 = bVar4.f1103k.a(motionLayout, rectF3);
                            if ((rectFA3 == null || rectFA3.contains(motionEvent2.getX(), motionEvent2.getY())) && ((rectFA = bVar4.f1103k.a(motionLayout, rectF3)) == null || rectFA.contains(motionEvent2.getX(), motionEvent2.getY()))) {
                                w wVar5 = bVar4.f1103k;
                                float f15 = ((wVar5.f1148j * rawY) + (wVar5.f1147i * rawX)) * (bVar4.f1095c == currentState ? -1.0f : 1.1f);
                                if (f15 > f14) {
                                    f14 = f15;
                                    bVar3 = bVar4;
                                }
                            }
                        }
                    }
                    bVar = bVar3;
                } else {
                    f10 = 0.0f;
                    bVar = rVar2.f1075c;
                }
                if (bVar != null) {
                    setTransition(bVar);
                    RectF rectFA4 = rVar2.f1075c.f1103k.a(motionLayout, rectF2);
                    rVar2.f1087o = (rectFA4 == null || rectFA4.contains(rVar2.f1085m.getX(), rVar2.f1085m.getY())) ? false : true;
                    w wVar6 = rVar2.f1075c.f1103k;
                    float f16 = rVar2.f1090r;
                    float f17 = rVar2.f1091s;
                    wVar6.f1151m = f16;
                    wVar6.f1152n = f17;
                    wVar6.f1149k = false;
                }
            } else {
                f10 = 0.0f;
            }
        }
        if (rVar2.f1086n) {
            return true;
        }
        r.b bVar5 = rVar2.f1075c;
        if (bVar5 != null && (wVar = bVar5.f1103k) != null && !rVar2.f1087o) {
            g gVar = (g) rVar2.f1088p;
            VelocityTracker velocityTracker2 = gVar.f901a;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            int action2 = motionEvent.getAction();
            if (action2 != 0) {
                float[] fArr = wVar.f1150l;
                MotionLayout motionLayout2 = wVar.f1153o;
                if (action2 == 1) {
                    wVar.f1149k = false;
                    VelocityTracker velocityTracker3 = gVar.f901a;
                    if (velocityTracker3 != null) {
                        velocityTracker3.computeCurrentVelocity(1000);
                    }
                    VelocityTracker velocityTracker4 = gVar.f901a;
                    float xVelocity = velocityTracker4 != null ? velocityTracker4.getXVelocity() : 0.0f;
                    VelocityTracker velocityTracker5 = gVar.f901a;
                    float yVelocity = velocityTracker5 != null ? velocityTracker5.getYVelocity() : 0.0f;
                    float progress = motionLayout2.getProgress();
                    int i12 = wVar.f1142d;
                    if (i12 != -1) {
                        wVar.f1153o.getAnchorDpDt(i12, progress, wVar.f1146h, wVar.f1145g, wVar.f1150l);
                        c11 = 0;
                        c10 = 1;
                    } else {
                        float fMin = Math.min(motionLayout2.getWidth(), motionLayout2.getHeight());
                        c10 = 1;
                        fArr[1] = wVar.f1148j * fMin;
                        c11 = 0;
                        fArr[0] = fMin * wVar.f1147i;
                    }
                    float f18 = wVar.f1147i != 0.0f ? xVelocity / fArr[c11] : yVelocity / fArr[c10];
                    float f19 = !Float.isNaN(f18) ? (f18 / 3.0f) + progress : progress;
                    if (f19 != 0.0f && f19 != 1.0f && (i10 = wVar.f1141c) != 3) {
                        motionLayout2.touchAnimateTo(i10, ((double) f19) < 0.5d ? 0.0f : 1.0f, f18);
                        if (0.0f >= progress || 1.0f <= progress) {
                            motionLayout2.setState(TransitionState.FINISHED);
                        }
                    } else if (0.0f >= f19 || 1.0f <= f19) {
                        motionLayout2.setState(TransitionState.FINISHED);
                    }
                } else if (action2 == 2) {
                    float rawY2 = motionEvent.getRawY() - wVar.f1152n;
                    float rawX2 = motionEvent.getRawX() - wVar.f1151m;
                    if (Math.abs((wVar.f1148j * rawY2) + (wVar.f1147i * rawX2)) > wVar.f1159u || wVar.f1149k) {
                        float progress2 = motionLayout2.getProgress();
                        if (!wVar.f1149k) {
                            wVar.f1149k = true;
                            motionLayout2.setProgress(progress2);
                        }
                        int i13 = wVar.f1142d;
                        if (i13 != -1) {
                            c12 = 0;
                            f11 = progress2;
                            wVar.f1153o.getAnchorDpDt(i13, f11, wVar.f1146h, wVar.f1145g, wVar.f1150l);
                            c13 = 1;
                        } else {
                            f11 = progress2;
                            c12 = 0;
                            float fMin2 = Math.min(motionLayout2.getWidth(), motionLayout2.getHeight());
                            c13 = 1;
                            fArr[1] = wVar.f1148j * fMin2;
                            fArr[0] = fMin2 * wVar.f1147i;
                        }
                        if (Math.abs(((wVar.f1148j * fArr[c13]) + (wVar.f1147i * fArr[c12])) * wVar.f1157s) < 0.01d) {
                            fArr[c12] = 0.01f;
                            c14 = 1;
                            fArr[1] = 0.01f;
                        } else {
                            c14 = 1;
                        }
                        float fMax = Math.max(Math.min(f11 + (wVar.f1147i != f10 ? rawX2 / fArr[c12] : rawY2 / fArr[c14]), 1.0f), 0.0f);
                        if (fMax != motionLayout2.getProgress()) {
                            motionLayout2.setProgress(fMax);
                            VelocityTracker velocityTracker6 = gVar.f901a;
                            if (velocityTracker6 != null) {
                                velocityTracker6.computeCurrentVelocity(1000);
                            }
                            VelocityTracker velocityTracker7 = gVar.f901a;
                            float xVelocity2 = velocityTracker7 != null ? velocityTracker7.getXVelocity() : 0.0f;
                            VelocityTracker velocityTracker8 = gVar.f901a;
                            motionLayout2.mLastVelocity = wVar.f1147i != 0.0f ? xVelocity2 / fArr[c12] : (velocityTracker8 != null ? velocityTracker8.getYVelocity() : 0.0f) / fArr[1];
                        } else {
                            motionLayout2.mLastVelocity = 0.0f;
                        }
                        wVar.f1151m = motionEvent.getRawX();
                        wVar.f1152n = motionEvent.getRawY();
                    }
                }
            } else {
                wVar.f1151m = motionEvent.getRawX();
                wVar.f1152n = motionEvent.getRawY();
                wVar.f1149k = false;
            }
        }
        rVar2.f1090r = motionEvent.getRawX();
        rVar2.f1091s = motionEvent.getRawY();
        if (motionEvent.getAction() != 1 || (fVar = rVar2.f1088p) == null) {
            return true;
        }
        g gVar2 = (g) fVar;
        VelocityTracker velocityTracker9 = gVar2.f901a;
        if (velocityTracker9 != null) {
            velocityTracker9.recycle();
            fVar2 = null;
            gVar2.f901a = null;
        } else {
            fVar2 = null;
        }
        rVar2.f1088p = fVar2;
        int i14 = this.mCurrentState;
        if (i14 == -1) {
            return true;
        }
        rVar2.b(this, i14);
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.D == null) {
                this.D = new ArrayList<>();
            }
            this.D.add(motionHelper);
            if (motionHelper.isUsedOnShow()) {
                if (this.B == null) {
                    this.B = new ArrayList<>();
                }
                this.B.add(motionHelper);
            }
            if (motionHelper.isUseOnHide()) {
                if (this.C == null) {
                    this.C = new ArrayList<>();
                }
                this.C.add(motionHelper);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList<MotionHelper> arrayList = this.B;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList<MotionHelper> arrayList2 = this.C;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void parseLayoutDescription(int i10) {
        this.mConstraintLayoutSpec = null;
    }

    @Deprecated
    public void rebuildMotion() {
        rebuildScene();
    }

    public void rebuildScene() {
        this.mModel.e();
        invalidate();
    }

    public boolean removeTransitionListener(i iVar) {
        ArrayList<i> arrayList = this.D;
        if (arrayList == null) {
            return false;
        }
        return arrayList.remove(iVar);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        r rVar;
        r.b bVar;
        if (this.mMeasureDuringTransition || this.mCurrentState != -1 || (rVar = this.mScene) == null || (bVar = rVar.f1075c) == null || bVar.f1108p != 0) {
            super.requestLayout();
        }
    }

    public void setDebugMode(int i10) {
        this.mDebugPath = i10;
        invalidate();
    }

    public void setInteractionEnabled(boolean z10) {
        this.f863q = z10;
    }

    public void setInterpolatedProgress(float f10) {
        if (this.mScene != null) {
            setState(TransitionState.MOVING);
            Interpolator interpolatorE = this.mScene.e();
            if (interpolatorE != null) {
                setProgress(interpolatorE.getInterpolation(f10));
                return;
            }
        }
        setProgress(f10);
    }

    public void setOnHide(float f10) {
        ArrayList<MotionHelper> arrayList = this.C;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.C.get(i10).setProgress(f10);
            }
        }
    }

    public void setOnShow(float f10) {
        ArrayList<MotionHelper> arrayList = this.B;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.B.get(i10).setProgress(f10);
            }
        }
    }

    public void setProgress(float f10, float f11) {
        if (isAttachedToWindow()) {
            setProgress(f10);
            setState(TransitionState.MOVING);
            this.mLastVelocity = f11;
            animateTo(1.0f);
            return;
        }
        if (this.L == null) {
            this.L = new h();
        }
        h hVar = this.L;
        hVar.f902a = f10;
        hVar.f903b = f11;
    }

    public void setScene(r rVar) {
        w wVar;
        this.mScene = rVar;
        boolean zIsRtl = isRtl();
        rVar.f1089q = zIsRtl;
        r.b bVar = rVar.f1075c;
        if (bVar != null && (wVar = bVar.f1103k) != null) {
            wVar.b(zIsRtl);
        }
        rebuildScene();
    }

    public void setState(TransitionState transitionState) {
        TransitionState transitionState2 = TransitionState.FINISHED;
        if (transitionState == transitionState2 && this.mCurrentState == -1) {
            return;
        }
        TransitionState transitionState3 = this.mTransitionState;
        this.mTransitionState = transitionState;
        TransitionState transitionState4 = TransitionState.MOVING;
        if (transitionState3 == transitionState4 && transitionState == transitionState4) {
            c();
        }
        int i10 = b.f874a[transitionState3.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 == 3 && transitionState == transitionState2) {
                fireTransitionCompleted();
                return;
            }
            return;
        }
        if (transitionState == transitionState4) {
            c();
        }
        if (transitionState == transitionState2) {
            fireTransitionCompleted();
        }
    }

    public void setTransition(int i10, int i11) {
        if (!isAttachedToWindow()) {
            if (this.L == null) {
                this.L = new h();
            }
            h hVar = this.L;
            hVar.f904c = i10;
            hVar.f905d = i11;
            return;
        }
        r rVar = this.mScene;
        if (rVar != null) {
            this.f859m = i10;
            this.f860n = i11;
            rVar.n(i10, i11);
            this.mModel.d(this.mScene.c(i10), this.mScene.c(i11));
            rebuildScene();
            this.mTransitionLastPosition = 0.0f;
            transitionToStart();
        }
    }

    public void setTransitionDuration(int i10) {
        r rVar = this.mScene;
        if (rVar == null) {
            return;
        }
        r.b bVar = rVar.f1075c;
        if (bVar != null) {
            bVar.f1100h = i10;
        } else {
            rVar.f1083k = i10;
        }
    }

    public void setTransitionListener(i iVar) {
        this.f868v = iVar;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.L == null) {
            this.L = new h();
        }
        h hVar = this.L;
        hVar.getClass();
        hVar.f902a = bundle.getFloat("motion.progress");
        hVar.f903b = bundle.getFloat("motion.velocity");
        hVar.f904c = bundle.getInt("motion.StartState");
        hVar.f905d = bundle.getInt("motion.EndState");
        if (isAttachedToWindow()) {
            this.L.a();
        }
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return androidx.constraintlayout.motion.widget.a.b(this.f859m, context) + "->" + androidx.constraintlayout.motion.widget.a.b(this.f860n, context) + " (pos:" + this.mTransitionLastPosition + " Dpos/Dt:" + this.mLastVelocity;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006d  */
    /* JADX WARN: Code duplicated, block: B:29:0x007f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0097  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ad  */
    public void touchAnimateTo(int i10, float f10, float f11) {
        boolean z10;
        w wVar;
        float f12;
        float f13;
        float fG;
        r.b bVar;
        float f14;
        j1.g gVar;
        w wVar2;
        if (this.mScene == null || this.mTransitionLastPosition == f10) {
            return;
        }
        this.f869w = true;
        this.f864r = getNanoTime();
        r rVar = this.mScene;
        r.b bVar2 = rVar.f1075c;
        float f15 = (bVar2 != null ? bVar2.f1100h : rVar.f1083k) / 1000.0f;
        this.f865s = f15;
        this.mTransitionGoalPosition = f10;
        this.mInTransition = true;
        j1.g gVar2 = this.f870x;
        if (i10 == 0 || i10 == 1 || i10 == 2) {
            if (i10 == 1) {
                f10 = 0.0f;
            } else if (i10 == 2) {
                f10 = 1.0f;
            }
            float f16 = this.mTransitionLastPosition;
            float fG2 = rVar.g();
            r.b bVar3 = this.mScene.f1075c;
            float f17 = (bVar3 == null || (wVar = bVar3.f1103k) == null) ? 0.0f : wVar.f1154p;
            j1.g gVar3 = this.f870x;
            gVar3.f14145l = f16;
            z10 = f16 > f10;
            gVar3.f14144k = z10;
            if (z10) {
                gVar3.c(-f11, f16 - f10, fG2, f17, f15);
            } else {
                gVar3.c(f11, f10 - f16, fG2, f17, f15);
            }
            int i11 = this.mCurrentState;
            this.mTransitionGoalPosition = f10;
            this.mCurrentState = i11;
            this.mInterpolator = gVar2;
        } else {
            c cVar = this.f871y;
            if (i10 == 4) {
                float f18 = this.mTransitionLastPosition;
                float fG3 = rVar.g();
                cVar.f875a = f11;
                cVar.f876b = f18;
                cVar.f877c = fG3;
                this.mInterpolator = cVar;
            } else if (i10 == 5) {
                float f19 = this.mTransitionLastPosition;
                float fG4 = rVar.g();
                if (f11 > 0.0f) {
                    float f20 = f11 / fG4;
                    if (((f11 * f20) - (((fG4 * f20) * f20) / 2.0f)) + f19 > 1.0f) {
                        float f21 = this.mTransitionLastPosition;
                        float fG5 = this.mScene.g();
                        cVar.f875a = f11;
                        cVar.f876b = f21;
                        cVar.f877c = fG5;
                        this.mInterpolator = cVar;
                    } else {
                        f12 = this.mTransitionLastPosition;
                        f13 = this.f865s;
                        fG = this.mScene.g();
                        bVar = this.mScene.f1075c;
                        if (bVar != null || (wVar2 = bVar.f1103k) == null) {
                            f14 = 0.0f;
                        } else {
                            f14 = wVar2.f1154p;
                        }
                        gVar = this.f870x;
                        gVar.f14145l = f12;
                        z10 = f12 > f10;
                        gVar.f14144k = z10;
                        if (z10) {
                            gVar.c(-f11, f12 - f10, fG, f14, f13);
                        } else {
                            gVar.c(f11, f10 - f12, fG, f14, f13);
                        }
                        this.mLastVelocity = 0.0f;
                        int i12 = this.mCurrentState;
                        this.mTransitionGoalPosition = f10;
                        this.mCurrentState = i12;
                        this.mInterpolator = gVar2;
                    }
                } else {
                    float f22 = (-f11) / fG4;
                    if ((((fG4 * f22) * f22) / 2.0f) + (f11 * f22) + f19 < 0.0f) {
                        float f23 = this.mTransitionLastPosition;
                        float fG6 = this.mScene.g();
                        cVar.f875a = f11;
                        cVar.f876b = f23;
                        cVar.f877c = fG6;
                        this.mInterpolator = cVar;
                    } else {
                        f12 = this.mTransitionLastPosition;
                        f13 = this.f865s;
                        fG = this.mScene.g();
                        bVar = this.mScene.f1075c;
                        if (bVar != null) {
                            f14 = 0.0f;
                        } else {
                            f14 = 0.0f;
                        }
                        gVar = this.f870x;
                        gVar.f14145l = f12;
                        if (f12 > f10) {
                        }
                        gVar.f14144k = z10;
                        if (z10) {
                            gVar.c(-f11, f12 - f10, fG, f14, f13);
                        } else {
                            gVar.c(f11, f10 - f12, fG, f14, f13);
                        }
                        this.mLastVelocity = 0.0f;
                        int i13 = this.mCurrentState;
                        this.mTransitionGoalPosition = f10;
                        this.mCurrentState = i13;
                        this.mInterpolator = gVar2;
                    }
                }
            }
        }
        this.f867u = false;
        this.f864r = getNanoTime();
        invalidate();
    }

    public void transitionToEnd() {
        animateTo(1.0f);
    }

    public void transitionToStart() {
        animateTo(0.0f);
    }

    public void transitionToState(int i10) {
        if (isAttachedToWindow()) {
            transitionToState(i10, -1, -1);
            return;
        }
        if (this.L == null) {
            this.L = new h();
        }
        this.L.f905d = i10;
    }

    public void updateState(int i10, androidx.constraintlayout.widget.b bVar) {
        r rVar = this.mScene;
        if (rVar != null) {
            rVar.f1080h.put(i10, bVar);
        }
        updateState();
        if (this.mCurrentState == i10) {
            bVar.b(this);
        }
    }

    @Override // androidx.core.view.d0
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (this.mUndergoingMotion || i10 != 0 || i11 != 0) {
            iArr[0] = iArr[0] + i12;
            iArr[1] = iArr[1] + i13;
        }
        this.mUndergoingMotion = false;
    }

    public void updateState() {
        this.mModel.d(this.mScene.c(this.f859m), this.mScene.c(this.f860n));
        rebuildScene();
    }

    public void transitionToState(int i10, int i11, int i12) {
        int i13;
        androidx.constraintlayout.widget.e eVar;
        r rVar = this.mScene;
        if (rVar != null && (eVar = rVar.f1074b) != null) {
            int i14 = this.mCurrentState;
            float f10 = i11;
            float f11 = i12;
            androidx.constraintlayout.widget.e.a aVar = eVar.f1608b.get(i10);
            if (aVar != null) {
                ArrayList<androidx.constraintlayout.widget.e.b> arrayList = aVar.f1610b;
                int i15 = aVar.f1611c;
                if (f10 != -1.0f && f11 != -1.0f) {
                    Iterator<androidx.constraintlayout.widget.e.b> it = arrayList.iterator();
                    androidx.constraintlayout.widget.e.b bVar = null;
                    while (true) {
                        if (!it.hasNext()) {
                            if (bVar != null) {
                                i14 = bVar.f1616e;
                                break;
                            } else {
                                i14 = i15;
                                break;
                            }
                        }
                        androidx.constraintlayout.widget.e.b next = it.next();
                        if (next.a(f10, f11)) {
                            if (i14 == next.f1616e) {
                                break;
                            } else {
                                bVar = next;
                            }
                        }
                    }
                } else if (i15 != i14) {
                    Iterator<androidx.constraintlayout.widget.e.b> it2 = arrayList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            i14 = i15;
                            break;
                        }
                    } while (i14 != it2.next().f1616e);
                }
            } else {
                i14 = i10;
            }
            if (i14 != -1) {
                i10 = i14;
            }
        }
        int i16 = this.mCurrentState;
        if (i16 == i10) {
            return;
        }
        if (this.f859m == i10) {
            animateTo(0.0f);
            return;
        }
        if (this.f860n == i10) {
            animateTo(1.0f);
            return;
        }
        this.f860n = i10;
        if (i16 != -1) {
            setTransition(i16, i10);
            animateTo(1.0f);
            this.mTransitionLastPosition = 0.0f;
            transitionToEnd();
            return;
        }
        this.f869w = false;
        this.mTransitionGoalPosition = 1.0f;
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.f866t = getNanoTime();
        this.f864r = getNanoTime();
        this.f867u = false;
        this.mInterpolator = null;
        r rVar2 = this.mScene;
        r.b bVar2 = rVar2.f1075c;
        if (bVar2 != null) {
            i13 = bVar2.f1100h;
        } else {
            i13 = rVar2.f1083k;
        }
        this.f865s = i13 / 1000.0f;
        this.f859m = -1;
        rVar2.n(-1, this.f860n);
        this.mScene.h();
        int childCount = getChildCount();
        this.mFrameArrayList.clear();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            this.mFrameArrayList.put(childAt, new o(childAt));
        }
        this.mInTransition = true;
        this.mModel.d(null, this.mScene.c(i10));
        rebuildScene();
        this.mModel.a();
        int childCount2 = getChildCount();
        for (int i18 = 0; i18 < childCount2; i18++) {
            View childAt2 = getChildAt(i18);
            o oVar = this.mFrameArrayList.get(childAt2);
            if (oVar != null) {
                q qVar = oVar.f1035d;
                qVar.f1061c = 0.0f;
                qVar.f1062d = 0.0f;
                float x10 = childAt2.getX();
                float y10 = childAt2.getY();
                float width = childAt2.getWidth();
                float height = childAt2.getHeight();
                qVar.f1063e = x10;
                qVar.f1064f = y10;
                qVar.f1065g = width;
                qVar.f1066h = height;
                n nVar = oVar.f1037f;
                nVar.getClass();
                childAt2.getX();
                childAt2.getY();
                childAt2.getWidth();
                childAt2.getHeight();
                nVar.f1017c = childAt2.getVisibility();
                nVar.f1015a = childAt2.getVisibility() != 0 ? 0.0f : childAt2.getAlpha();
                nVar.f1018d = childAt2.getElevation();
                nVar.f1019e = childAt2.getRotation();
                nVar.f1020f = childAt2.getRotationX();
                nVar.f1021g = childAt2.getRotationY();
                nVar.f1022h = childAt2.getScaleX();
                nVar.f1023i = childAt2.getScaleY();
                nVar.f1024j = childAt2.getPivotX();
                nVar.f1025k = childAt2.getPivotY();
                nVar.f1026l = childAt2.getTranslationX();
                nVar.f1027m = childAt2.getTranslationY();
                nVar.f1028n = childAt2.getTranslationZ();
            }
        }
        int width2 = getWidth();
        int height2 = getHeight();
        for (int i19 = 0; i19 < childCount; i19++) {
            o oVar2 = this.mFrameArrayList.get(getChildAt(i19));
            this.mScene.f(oVar2);
            oVar2.f(getNanoTime(), width2, height2);
        }
        r.b bVar3 = this.mScene.f1075c;
        float f12 = bVar3 != null ? bVar3.f1101i : 0.0f;
        if (f12 != 0.0f) {
            float fMin = Float.MAX_VALUE;
            float fMax = -3.4028235E38f;
            for (int i20 = 0; i20 < childCount; i20++) {
                q qVar2 = this.mFrameArrayList.get(getChildAt(i20)).f1036e;
                float f13 = qVar2.f1064f + qVar2.f1063e;
                fMin = Math.min(fMin, f13);
                fMax = Math.max(fMax, f13);
            }
            for (int i21 = 0; i21 < childCount; i21++) {
                o oVar3 = this.mFrameArrayList.get(getChildAt(i21));
                q qVar3 = oVar3.f1036e;
                float f14 = qVar3.f1063e;
                float f15 = qVar3.f1064f;
                oVar3.f1043l = 1.0f / (1.0f - f12);
                oVar3.f1042k = f12 - ((((f14 + f15) - fMin) * f12) / (fMax - fMin));
            }
        }
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mInTransition = true;
        invalidate();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void setState(int i10, int i11, int i12) {
        setState(TransitionState.SETUP);
        this.mCurrentState = i10;
        this.f859m = -1;
        this.f860n = -1;
        androidx.constraintlayout.widget.a aVar = this.mConstraintLayoutSpec;
        if (aVar != null) {
            aVar.b(i11, i12, i10);
            return;
        }
        r rVar = this.mScene;
        if (rVar != null) {
            rVar.c(i10).b(this);
        }
    }

    public void setProgress(float f10) {
        if (f10 >= 0.0f) {
            int i10 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
        }
        if (!isAttachedToWindow()) {
            if (this.L == null) {
                this.L = new h();
            }
            this.L.f902a = f10;
            return;
        }
        if (f10 <= 0.0f) {
            this.mCurrentState = this.f859m;
            if (this.mTransitionLastPosition == 0.0f) {
                setState(TransitionState.FINISHED);
            }
        } else if (f10 >= 1.0f) {
            this.mCurrentState = this.f860n;
            if (this.mTransitionLastPosition == 1.0f) {
                setState(TransitionState.FINISHED);
            }
        } else {
            this.mCurrentState = -1;
            setState(TransitionState.MOVING);
        }
        if (this.mScene == null) {
            return;
        }
        this.f867u = true;
        this.mTransitionGoalPosition = f10;
        this.mTransitionPosition = f10;
        this.f866t = -1L;
        this.f864r = -1L;
        this.mInterpolator = null;
        this.mInTransition = true;
        invalidate();
    }

    public void setTransition(int i10) {
        float f10;
        if (this.mScene != null) {
            r.b transition = getTransition(i10);
            this.f859m = transition.f1096d;
            this.f860n = transition.f1095c;
            if (!isAttachedToWindow()) {
                if (this.L == null) {
                    this.L = new h();
                }
                h hVar = this.L;
                hVar.f904c = this.f859m;
                hVar.f905d = this.f860n;
                return;
            }
            int i11 = this.mCurrentState;
            if (i11 == this.f859m) {
                f10 = 0.0f;
            } else {
                f10 = i11 == this.f860n ? 1.0f : Float.NaN;
            }
            r rVar = this.mScene;
            rVar.f1075c = transition;
            w wVar = transition.f1103k;
            if (wVar != null) {
                wVar.b(rVar.f1089q);
            }
            this.mModel.d(this.mScene.c(this.f859m), this.mScene.c(this.f860n));
            rebuildScene();
            this.mTransitionLastPosition = Float.isNaN(f10) ? 0.0f : f10;
            if (Float.isNaN(f10)) {
                androidx.constraintlayout.motion.widget.a.a();
                transitionToStart();
            } else {
                setProgress(f10);
            }
        }
    }

    public void setTransition(r.b bVar) {
        w wVar;
        r rVar = this.mScene;
        rVar.f1075c = bVar;
        if (bVar != null && (wVar = bVar.f1103k) != null) {
            wVar.b(rVar.f1089q);
        }
        setState(TransitionState.SETUP);
        int i10 = this.mCurrentState;
        r.b bVar2 = this.mScene.f1075c;
        if (i10 == (bVar2 == null ? -1 : bVar2.f1095c)) {
            this.mTransitionLastPosition = 1.0f;
            this.mTransitionPosition = 1.0f;
            this.mTransitionGoalPosition = 1.0f;
        } else {
            this.mTransitionLastPosition = 0.0f;
            this.mTransitionPosition = 0.0f;
            this.mTransitionGoalPosition = 0.0f;
        }
        this.f866t = (bVar.f1109q & 1) != 0 ? -1L : getNanoTime();
        int iH = this.mScene.h();
        r rVar2 = this.mScene;
        r.b bVar3 = rVar2.f1075c;
        int i11 = bVar3 != null ? bVar3.f1095c : -1;
        if (iH == this.f859m && i11 == this.f860n) {
            return;
        }
        this.f859m = iH;
        this.f860n = i11;
        rVar2.n(iH, i11);
        this.mModel.d(this.mScene.c(this.f859m), this.mScene.c(this.f860n));
        e eVar = this.mModel;
        int i12 = this.f859m;
        int i13 = this.f860n;
        eVar.f897e = i12;
        eVar.f898f = i13;
        eVar.e();
        rebuildScene();
    }

    public MotionLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mLastVelocity = 0.0f;
        this.f859m = -1;
        this.mCurrentState = -1;
        this.f860n = -1;
        this.f861o = 0;
        this.f862p = 0;
        this.f863q = true;
        this.mFrameArrayList = new HashMap<>();
        this.f864r = 0L;
        this.f865s = 1.0f;
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mTransitionGoalPosition = 0.0f;
        this.mInTransition = false;
        this.mIndirectTransition = false;
        this.mDebugPath = 0;
        this.f869w = false;
        this.f870x = new j1.g();
        this.f871y = new c();
        this.firstDown = true;
        this.mUndergoingMotion = false;
        this.A = false;
        this.B = null;
        this.C = null;
        this.D = null;
        this.E = 0;
        this.F = -1L;
        this.G = 0.0f;
        this.H = 0;
        this.I = 0.0f;
        this.mIsAnimating = false;
        this.mMeasureDuringTransition = false;
        this.J = new androidx.constraintlayout.motion.widget.e();
        this.K = false;
        this.mTransitionState = TransitionState.UNDEFINED;
        this.mModel = new e();
        this.M = false;
        this.N = new RectF();
        this.O = null;
        this.mTransitionCompleted = new ArrayList<>();
        e(attributeSet);
    }

    public MotionLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mLastVelocity = 0.0f;
        this.f859m = -1;
        this.mCurrentState = -1;
        this.f860n = -1;
        this.f861o = 0;
        this.f862p = 0;
        this.f863q = true;
        this.mFrameArrayList = new HashMap<>();
        this.f864r = 0L;
        this.f865s = 1.0f;
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mTransitionGoalPosition = 0.0f;
        this.mInTransition = false;
        this.mIndirectTransition = false;
        this.mDebugPath = 0;
        this.f869w = false;
        this.f870x = new j1.g();
        this.f871y = new c();
        this.firstDown = true;
        this.mUndergoingMotion = false;
        this.A = false;
        this.B = null;
        this.C = null;
        this.D = null;
        this.E = 0;
        this.F = -1L;
        this.G = 0.0f;
        this.H = 0;
        this.I = 0.0f;
        this.mIsAnimating = false;
        this.mMeasureDuringTransition = false;
        this.J = new androidx.constraintlayout.motion.widget.e();
        this.K = false;
        this.mTransitionState = TransitionState.UNDEFINED;
        this.mModel = new e();
        this.M = false;
        this.N = new RectF();
        this.O = null;
        this.mTransitionCompleted = new ArrayList<>();
        e(attributeSet);
    }
}
