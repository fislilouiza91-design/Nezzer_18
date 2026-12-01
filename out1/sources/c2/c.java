package c2;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final a f4611w = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4613b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f4615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f4616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float[] f4617f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f4618g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f4619h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f4620i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f4621j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4622k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public VelocityTracker f4623l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f4624m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f4625n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f4626o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4627p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final OverScroller f4628q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final AbstractC0048c f4629r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public View f4630s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f4631t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ViewGroup f4632u;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4614c = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final b f4633v = new b();

    public static class a implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            c.this.r(0);
        }
    }

    public c(@NonNull Context context, @NonNull ViewGroup viewGroup, @NonNull AbstractC0048c abstractC0048c) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (abstractC0048c == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f4632u = viewGroup;
        this.f4629r = abstractC0048c;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f4626o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f4613b = viewConfiguration.getScaledTouchSlop();
        this.f4624m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f4625n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f4628q = new OverScroller(context, f4611w);
    }

    public static c i(@NonNull ViewGroup viewGroup, float f10, @NonNull AbstractC0048c abstractC0048c) {
        c cVar = new c(viewGroup.getContext(), viewGroup, abstractC0048c);
        cVar.f4613b = (int) ((1.0f / f10) * cVar.f4613b);
        return cVar;
    }

    public static boolean l(int i10, int i11, @Nullable View view) {
        return view != null && i10 >= view.getLeft() && i10 < view.getRight() && i11 >= view.getTop() && i11 < view.getBottom();
    }

    public final void a() {
        b();
        if (this.f4612a == 2) {
            OverScroller overScroller = this.f4628q;
            overScroller.getCurrX();
            overScroller.getCurrY();
            overScroller.abortAnimation();
            this.f4629r.i(overScroller.getCurrX(), overScroller.getCurrY(), this.f4630s);
        }
        r(0);
    }

    public final void b() {
        this.f4614c = -1;
        float[] fArr = this.f4615d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f4616e, 0.0f);
            Arrays.fill(this.f4617f, 0.0f);
            Arrays.fill(this.f4618g, 0.0f);
            Arrays.fill(this.f4619h, 0);
            Arrays.fill(this.f4620i, 0);
            Arrays.fill(this.f4621j, 0);
            this.f4622k = 0;
        }
        VelocityTracker velocityTracker = this.f4623l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f4623l = null;
        }
    }

    public final void c(int i10, @NonNull View view) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = this.f4632u;
        if (parent != viewGroup) {
            throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + viewGroup + ")");
        }
        this.f4630s = view;
        this.f4614c = i10;
        this.f4629r.g(i10, view);
        r(1);
    }

    public final boolean d(float f10, float f11, int i10, int i11) {
        float fAbs = Math.abs(f10);
        float fAbs2 = Math.abs(f11);
        if ((this.f4619h[i10] & i11) != i11 || (this.f4627p & i11) == 0 || (this.f4621j[i10] & i11) == i11 || (this.f4620i[i10] & i11) == i11) {
            return false;
        }
        float f12 = this.f4613b;
        if (fAbs <= f12 && fAbs2 <= f12) {
            return false;
        }
        if (fAbs < fAbs2 * 0.5f) {
            this.f4629r.getClass();
        }
        return (this.f4620i[i10] & i11) == 0 && fAbs > ((float) this.f4613b);
    }

    public final boolean e(View view, float f10, float f11) {
        if (view == null) {
            return false;
        }
        AbstractC0048c abstractC0048c = this.f4629r;
        boolean z10 = abstractC0048c.c(view) > 0;
        boolean z11 = abstractC0048c.d(view) > 0;
        if (z10 && z11) {
            float f12 = (f11 * f11) + (f10 * f10);
            int i10 = this.f4613b;
            return f12 > ((float) (i10 * i10));
        }
        if (z10) {
            return Math.abs(f10) > ((float) this.f4613b);
        }
        return z11 && Math.abs(f11) > ((float) this.f4613b);
    }

    public final void f(int i10) {
        float[] fArr = this.f4615d;
        if (fArr != null) {
            int i11 = this.f4622k;
            int i12 = 1 << i10;
            if ((i11 & i12) != 0) {
                fArr[i10] = 0.0f;
                this.f4616e[i10] = 0.0f;
                this.f4617f[i10] = 0.0f;
                this.f4618g[i10] = 0.0f;
                this.f4619h[i10] = 0;
                this.f4620i[i10] = 0;
                this.f4621j[i10] = 0;
                this.f4622k = (~i12) & i11;
            }
        }
    }

    public final int g(int i10, int i11, int i12) {
        if (i10 == 0) {
            return 0;
        }
        int width = this.f4632u.getWidth();
        float f10 = width / 2;
        float fSin = (((float) Math.sin((Math.min(1.0f, Math.abs(i10) / width) - 0.5f) * 0.47123894f)) * f10) + f10;
        int iAbs = Math.abs(i11);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fSin / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i10) / i12) + 1.0f) * 256.0f), 600);
    }

    public final boolean h() {
        if (this.f4612a == 2) {
            OverScroller overScroller = this.f4628q;
            boolean zComputeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.f4630s.getLeft();
            int top = currY - this.f4630s.getTop();
            if (left != 0) {
                ViewCompat.i(left, this.f4630s);
            }
            if (top != 0) {
                ViewCompat.j(top, this.f4630s);
            }
            if (left != 0 || top != 0) {
                this.f4629r.i(currX, currY, this.f4630s);
            }
            if (zComputeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                this.f4632u.post(this.f4633v);
            }
        }
        return this.f4612a == 2;
    }

    @Nullable
    public final View j(int i10, int i11) {
        ViewGroup viewGroup = this.f4632u;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            this.f4629r.getClass();
            View childAt = viewGroup.getChildAt(childCount);
            if (i10 >= childAt.getLeft() && i10 < childAt.getRight() && i11 >= childAt.getTop() && i11 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean k(int i10, int i11, int i12, int i13) {
        float f10;
        float f11;
        float f12;
        float f13;
        int left = this.f4630s.getLeft();
        int top = this.f4630s.getTop();
        int i14 = i10 - left;
        int i15 = i11 - top;
        OverScroller overScroller = this.f4628q;
        if (i14 == 0 && i15 == 0) {
            overScroller.abortAnimation();
            r(0);
            return false;
        }
        View view = this.f4630s;
        int i16 = (int) this.f4625n;
        int i17 = (int) this.f4624m;
        int iAbs = Math.abs(i12);
        if (iAbs < i16) {
            i12 = 0;
        } else if (iAbs > i17) {
            i12 = i12 > 0 ? i17 : -i17;
        }
        int i18 = (int) this.f4625n;
        int iAbs2 = Math.abs(i13);
        if (iAbs2 < i18) {
            i13 = 0;
        } else if (iAbs2 > i17) {
            i13 = i13 > 0 ? i17 : -i17;
        }
        int iAbs3 = Math.abs(i14);
        int iAbs4 = Math.abs(i15);
        int iAbs5 = Math.abs(i12);
        int iAbs6 = Math.abs(i13);
        int i19 = iAbs5 + iAbs6;
        int i20 = iAbs3 + iAbs4;
        if (i12 != 0) {
            f10 = iAbs5;
            f11 = i19;
        } else {
            f10 = iAbs3;
            f11 = i20;
        }
        float f14 = f10 / f11;
        if (i13 != 0) {
            f12 = iAbs6;
            f13 = i19;
        } else {
            f12 = iAbs4;
            f13 = i20;
        }
        float f15 = f12 / f13;
        AbstractC0048c abstractC0048c = this.f4629r;
        overScroller.startScroll(left, top, i14, i15, (int) ((g(i15, i13, abstractC0048c.d(view)) * f15) + (g(i14, i12, abstractC0048c.c(view)) * f14)));
        r(2);
        return true;
    }

    public final void m(@NonNull MotionEvent motionEvent) {
        int i10;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            b();
        }
        if (this.f4623l == null) {
            this.f4623l = VelocityTracker.obtain();
        }
        this.f4623l.addMovement(motionEvent);
        AbstractC0048c abstractC0048c = this.f4629r;
        int i11 = 0;
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewJ = j((int) x10, (int) y10);
            p(x10, y10, pointerId);
            v(pointerId, viewJ);
            if ((this.f4619h[pointerId] & this.f4627p) != 0) {
                abstractC0048c.f();
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f4612a == 1) {
                n();
            }
            b();
            return;
        }
        if (actionMasked == 2) {
            if (this.f4612a != 1) {
                int pointerCount = motionEvent.getPointerCount();
                for (int i12 = 0; i12 < pointerCount; i12++) {
                    int pointerId2 = motionEvent.getPointerId(i12);
                    if ((this.f4622k & (1 << pointerId2)) != 0) {
                        float x11 = motionEvent.getX(i12);
                        float y11 = motionEvent.getY(i12);
                        float f10 = x11 - this.f4615d[pointerId2];
                        float f11 = y11 - this.f4616e[pointerId2];
                        o(f10, f11, pointerId2);
                        if (this.f4612a == 1) {
                            break;
                        }
                        View viewJ2 = j((int) x11, (int) y11);
                        if (e(viewJ2, f10, f11) && v(pointerId2, viewJ2)) {
                            break;
                        }
                    }
                }
                q(motionEvent);
                return;
            }
            int i13 = this.f4614c;
            if (((this.f4622k & (1 << i13)) != 0 ? 1 : 0) == 0) {
                return;
            }
            int iFindPointerIndex = motionEvent.findPointerIndex(i13);
            float x12 = motionEvent.getX(iFindPointerIndex);
            float y12 = motionEvent.getY(iFindPointerIndex);
            float[] fArr = this.f4617f;
            int i14 = this.f4614c;
            int i15 = (int) (x12 - fArr[i14]);
            int i16 = (int) (y12 - this.f4618g[i14]);
            int left = this.f4630s.getLeft() + i15;
            int top = this.f4630s.getTop() + i16;
            int left2 = this.f4630s.getLeft();
            int top2 = this.f4630s.getTop();
            if (i15 != 0) {
                left = abstractC0048c.a(left, i15, this.f4630s);
                ViewCompat.i(left - left2, this.f4630s);
            }
            if (i16 != 0) {
                top = abstractC0048c.b(top, i16, this.f4630s);
                ViewCompat.j(top - top2, this.f4630s);
            }
            if (i15 != 0 || i16 != 0) {
                abstractC0048c.i(left, top, this.f4630s);
            }
            q(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.f4612a == 1) {
                this.f4631t = true;
                abstractC0048c.j(this.f4630s, 0.0f, 0.0f);
                this.f4631t = false;
                if (this.f4612a == 1) {
                    r(0);
                }
            }
            b();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x13 = motionEvent.getX(actionIndex);
            float y13 = motionEvent.getY(actionIndex);
            p(x13, y13, pointerId3);
            if (this.f4612a != 0) {
                if (l((int) x13, (int) y13, this.f4630s)) {
                    v(pointerId3, this.f4630s);
                    return;
                }
                return;
            } else {
                v(pointerId3, j((int) x13, (int) y13));
                if ((this.f4619h[pointerId3] & this.f4627p) != 0) {
                    abstractC0048c.f();
                    return;
                }
                return;
            }
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.f4612a == 1 && pointerId4 == this.f4614c) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i11 >= pointerCount2) {
                    i10 = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i11);
                if (pointerId5 != this.f4614c) {
                    View viewJ3 = j((int) motionEvent.getX(i11), (int) motionEvent.getY(i11));
                    View view = this.f4630s;
                    if (viewJ3 == view && v(pointerId5, view)) {
                        i10 = this.f4614c;
                        break;
                    }
                }
                i11++;
            }
            if (i10 == -1) {
                n();
            }
        }
        f(pointerId4);
    }

    public final void n() {
        VelocityTracker velocityTracker = this.f4623l;
        float f10 = this.f4624m;
        velocityTracker.computeCurrentVelocity(1000, f10);
        float xVelocity = this.f4623l.getXVelocity(this.f4614c);
        float f11 = this.f4625n;
        float fAbs = Math.abs(xVelocity);
        if (fAbs < f11) {
            xVelocity = 0.0f;
        } else if (fAbs > f10) {
            xVelocity = xVelocity > 0.0f ? f10 : -f10;
        }
        float yVelocity = this.f4623l.getYVelocity(this.f4614c);
        float f12 = this.f4625n;
        float fAbs2 = Math.abs(yVelocity);
        if (fAbs2 < f12) {
            f10 = 0.0f;
        } else if (fAbs2 <= f10) {
            f10 = yVelocity;
        } else if (yVelocity <= 0.0f) {
            f10 = -f10;
        }
        this.f4631t = true;
        this.f4629r.j(this.f4630s, xVelocity, f10);
        this.f4631t = false;
        if (this.f4612a == 1) {
            r(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [c2.c$c] */
    /* JADX WARN: Type inference failed for: r4v2 */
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
    public final void o(float f10, float f11, int i10) {
        int i11;
        boolean zD = d(f10, f11, i10, 1);
        ?? r1 = zD;
        if (d(f11, f10, i10, 4)) {
            r1 = (zD ? 1 : 0) | 4;
        }
        ?? r6 = r1;
        if (d(f10, f11, i10, 2)) {
            r6 = (r1 == true ? 1 : 0) | 2;
        }
        ?? r10 = r6;
        if (d(f11, f10, i10, 8)) {
            i11 = (r6 == true ? 1 : 0) | 8;
        }
        if (r10 == 0) {
            r10 = i11;
            return;
        }
        r10 = i11;
        int[] iArr = this.f4620i;
        iArr[i10] = (iArr[i10] | r10) == true ? 1 : 0;
        this.f4629r.e(r10, i10);
    }

    public final void p(float f10, float f11, int i10) {
        float[] fArr = this.f4615d;
        if (fArr == null || fArr.length <= i10) {
            int i11 = i10 + 1;
            float[] fArr2 = new float[i11];
            float[] fArr3 = new float[i11];
            float[] fArr4 = new float[i11];
            float[] fArr5 = new float[i11];
            int[] iArr = new int[i11];
            int[] iArr2 = new int[i11];
            int[] iArr3 = new int[i11];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f4616e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f4617f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f4618g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f4619h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f4620i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f4621j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f4615d = fArr2;
            this.f4616e = fArr3;
            this.f4617f = fArr4;
            this.f4618g = fArr5;
            this.f4619h = iArr;
            this.f4620i = iArr2;
            this.f4621j = iArr3;
        }
        float[] fArr9 = this.f4615d;
        this.f4617f[i10] = f10;
        fArr9[i10] = f10;
        float[] fArr10 = this.f4616e;
        this.f4618g[i10] = f11;
        fArr10[i10] = f11;
        int[] iArr7 = this.f4619h;
        int i12 = (int) f10;
        int i13 = (int) f11;
        ViewGroup viewGroup = this.f4632u;
        int left = viewGroup.getLeft();
        int i14 = this.f4626o;
        int i15 = i12 < left + i14 ? 1 : 0;
        if (i13 < viewGroup.getTop() + i14) {
            i15 |= 4;
        }
        if (i12 > viewGroup.getRight() - i14) {
            i15 |= 2;
        }
        if (i13 > viewGroup.getBottom() - i14) {
            i15 |= 8;
        }
        iArr7[i10] = i15;
        this.f4622k |= 1 << i10;
    }

    public final void q(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i10 = 0; i10 < pointerCount; i10++) {
            int pointerId = motionEvent.getPointerId(i10);
            if ((this.f4622k & (1 << pointerId)) != 0) {
                float x10 = motionEvent.getX(i10);
                float y10 = motionEvent.getY(i10);
                this.f4617f[pointerId] = x10;
                this.f4618g[pointerId] = y10;
            }
        }
    }

    public final void r(int i10) {
        this.f4632u.removeCallbacks(this.f4633v);
        if (this.f4612a != i10) {
            this.f4612a = i10;
            this.f4629r.h(i10);
            if (this.f4612a == 0) {
                this.f4630s = null;
            }
        }
    }

    public final boolean s(int i10, int i11) {
        if (this.f4631t) {
            return k(i10, i11, (int) this.f4623l.getXVelocity(this.f4614c), (int) this.f4623l.getYVelocity(this.f4614c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00de  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f6  */
    public final boolean t(@NonNull MotionEvent motionEvent) {
        View viewJ;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            b();
        }
        if (this.f4623l == null) {
            this.f4623l = VelocityTracker.obtain();
        }
        this.f4623l.addMovement(motionEvent);
        AbstractC0048c abstractC0048c = this.f4629r;
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            p(x10, y10, pointerId);
            View viewJ2 = j((int) x10, (int) y10);
            if (viewJ2 == this.f4630s && this.f4612a == 2) {
                v(pointerId, viewJ2);
            }
            if ((this.f4619h[pointerId] & this.f4627p) != 0) {
                abstractC0048c.f();
            }
        } else if (actionMasked == 1) {
            b();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                b();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x11 = motionEvent.getX(actionIndex);
                float y11 = motionEvent.getY(actionIndex);
                p(x11, y11, pointerId2);
                int i10 = this.f4612a;
                if (i10 == 0) {
                    if ((this.f4619h[pointerId2] & this.f4627p) != 0) {
                        abstractC0048c.f();
                    }
                } else if (i10 == 2 && (viewJ = j((int) x11, (int) y11)) == this.f4630s) {
                    v(pointerId2, viewJ);
                }
            } else if (actionMasked == 6) {
                f(motionEvent.getPointerId(actionIndex));
            }
        } else if (this.f4615d != null && this.f4616e != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i11 = 0; i11 < pointerCount; i11++) {
                int pointerId3 = motionEvent.getPointerId(i11);
                if ((this.f4622k & (1 << pointerId3)) != 0) {
                    float x12 = motionEvent.getX(i11);
                    float y12 = motionEvent.getY(i11);
                    float f10 = x12 - this.f4615d[pointerId3];
                    float f11 = y12 - this.f4616e[pointerId3];
                    View viewJ3 = j((int) x12, (int) y12);
                    boolean z10 = viewJ3 != null && e(viewJ3, f10, f11);
                    if (!z10) {
                        o(f10, f11, pointerId3);
                        if (this.f4612a != 1) {
                            break;
                        }
                    } else {
                        int left = viewJ3.getLeft();
                        int i12 = (int) f10;
                        int iA = abstractC0048c.a(left + i12, i12, viewJ3);
                        int top = viewJ3.getTop();
                        int i13 = (int) f11;
                        int iB = abstractC0048c.b(top + i13, i13, viewJ3);
                        int iC = abstractC0048c.c(viewJ3);
                        int iD = abstractC0048c.d(viewJ3);
                        if ((iC == 0 || (iC > 0 && iA == left)) && (iD == 0 || (iD > 0 && iB == top))) {
                            break;
                        }
                        o(f10, f11, pointerId3);
                        if (this.f4612a != 1 || (z10 && v(pointerId3, viewJ3))) {
                            break;
                        }
                    }
                }
            }
            q(motionEvent);
        }
        return this.f4612a == 1;
    }

    public final boolean u(int i10, int i11, @NonNull View view) {
        this.f4630s = view;
        this.f4614c = -1;
        boolean zK = k(i10, i11, 0, 0);
        if (!zK && this.f4612a == 0 && this.f4630s != null) {
            this.f4630s = null;
        }
        return zK;
    }

    public final boolean v(int i10, View view) {
        if (view == this.f4630s && this.f4614c == i10) {
            return true;
        }
        if (view == null || !this.f4629r.k(i10, view)) {
            return false;
        }
        this.f4614c = i10;
        c(i10, view);
        return true;
    }

    /* JADX INFO: renamed from: c2.c$c, reason: collision with other inner class name */
    public static abstract class AbstractC0048c {
        public abstract int a(int i10, int i11, @NonNull View view);

        public abstract int b(int i10, int i11, @NonNull View view);

        public int c(@NonNull View view) {
            return 0;
        }

        public int d(@NonNull View view) {
            return 0;
        }

        public abstract void h(int i10);

        public abstract void j(@NonNull View view, float f10, float f11);

        public abstract boolean k(int i10, @NonNull View view);

        public void f() {
        }

        public void e(int i10, int i11) {
        }

        public void g(int i10, @NonNull View view) {
        }

        public void i(int i10, int i11, @NonNull View view) {
        }
    }
}
