package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f2550q = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0029a f2551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AccelerateInterpolator f2552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ListView f2553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f2554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f2555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f2556f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2557g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2558h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f2559i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f2560j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float[] f2561k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2562l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2563m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f2564n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f2565o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f2566p;

    /* JADX INFO: renamed from: androidx.core.widget.a$a, reason: collision with other inner class name */
    public static class C0029a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2567a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2568b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f2569c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f2570d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f2571e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f2572f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f2573g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f2574h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f2575i;

        public final float a(long j12) {
            long j13 = this.f2571e;
            if (j12 < j13) {
                return 0.0f;
            }
            long j14 = this.f2573g;
            if (j14 < 0 || j12 < j14) {
                return a.b((j12 - j13) / this.f2567a, 0.0f, 1.0f) * 0.5f;
            }
            float f12 = this.f2574h;
            return (a.b((j12 - j14) / this.f2575i, 0.0f, 1.0f) * f12) + (1.0f - f12);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            if (aVar.f2565o) {
                boolean z12 = aVar.f2563m;
                C0029a c0029a = aVar.f2551a;
                if (z12) {
                    aVar.f2563m = false;
                    long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                    c0029a.f2571e = jCurrentAnimationTimeMillis;
                    c0029a.f2573g = -1L;
                    c0029a.f2572f = jCurrentAnimationTimeMillis;
                    c0029a.f2574h = 0.5f;
                }
                if ((c0029a.f2573g > 0 && AnimationUtils.currentAnimationTimeMillis() > c0029a.f2573g + ((long) c0029a.f2575i)) || !aVar.e()) {
                    aVar.f2565o = false;
                    return;
                }
                boolean z13 = aVar.f2564n;
                ListView listView = aVar.f2553c;
                if (z13) {
                    aVar.f2564n = false;
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    listView.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (c0029a.f2572f == 0) {
                    throw new RuntimeException("Cannot compute scroll delta before calling start()");
                }
                long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                float fA = c0029a.a(jCurrentAnimationTimeMillis2);
                long j12 = jCurrentAnimationTimeMillis2 - c0029a.f2572f;
                c0029a.f2572f = jCurrentAnimationTimeMillis2;
                k.b(((j) aVar).f2584r, (int) (j12 * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * c0029a.f2570d));
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                ViewCompat.d.m(listView, this);
            }
        }
    }

    public a(@NonNull ListView listView) {
        C0029a c0029a = new C0029a();
        c0029a.f2571e = Long.MIN_VALUE;
        c0029a.f2573g = -1L;
        c0029a.f2572f = 0L;
        this.f2551a = c0029a;
        this.f2552b = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f2555e = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f2556f = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f2559i = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f2560j = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f2561k = fArr5;
        this.f2553c = listView;
        float f12 = Resources.getSystem().getDisplayMetrics().density;
        float f13 = ((int) ((1575.0f * f12) + 0.5f)) / 1000.0f;
        fArr5[0] = f13;
        fArr5[1] = f13;
        float f14 = ((int) ((f12 * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f14;
        fArr4[1] = f14;
        this.f2557g = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f2558h = f2550q;
        c0029a.f2567a = 500;
        c0029a.f2568b = 500;
    }

    public static float b(float f12, float f13, float f14) {
        if (f12 > f14) {
            return f14;
        }
        return f12 < f13 ? f13 : f12;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    /* JADX WARN: Code duplicated, block: B:15:0x004d  */
    /* JADX WARN: Code duplicated, block: B:17:0x0054  */
    public final float a(float f12, float f13, float f14, int i12) {
        float fB;
        float interpolation;
        float fB2 = b(this.f2555e[i12] * f13, 0.0f, this.f2556f[i12]);
        float fC = c(f13 - f12, fB2) - c(f12, fB2);
        AccelerateInterpolator accelerateInterpolator = this.f2552b;
        if (fC >= 0.0f) {
            if (fC > 0.0f) {
                interpolation = accelerateInterpolator.getInterpolation(fC);
            } else {
                fB = 0.0f;
            }
            if (fB == 0.0f) {
                return 0.0f;
            }
            float f15 = this.f2559i[i12];
            float f16 = this.f2560j[i12];
            float f17 = this.f2561k[i12];
            float f18 = f15 * f14;
            return fB > 0.0f ? b(fB * f18, f16, f17) : -b((-fB) * f18, f16, f17);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-fC);
        fB = b(interpolation, -1.0f, 1.0f);
        if (fB == 0.0f) {
            return 0.0f;
        }
        float f19 = this.f2559i[i12];
        float f110 = this.f2560j[i12];
        float f111 = this.f2561k[i12];
        float f112 = f19 * f14;
        if (fB > 0.0f) {
        }
    }

    public final float c(float f12, float f13) {
        if (f13 != 0.0f) {
            int i12 = this.f2557g;
            if (i12 == 0 || i12 == 1) {
                if (f12 < f13) {
                    if (f12 >= 0.0f) {
                        return 1.0f - (f12 / f13);
                    }
                    if (this.f2565o && i12 == 1) {
                        return 1.0f;
                    }
                }
            } else if (i12 == 2 && f12 < 0.0f) {
                return f12 / (-f13);
            }
        }
        return 0.0f;
    }

    public final void d() {
        int i12 = 0;
        if (this.f2563m) {
            this.f2565o = false;
            return;
        }
        C0029a c0029a = this.f2551a;
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i13 = (int) (jCurrentAnimationTimeMillis - c0029a.f2571e);
        int i14 = c0029a.f2568b;
        if (i13 > i14) {
            i12 = i14;
        } else if (i13 >= 0) {
            i12 = i13;
        }
        c0029a.f2575i = i12;
        c0029a.f2574h = c0029a.a(jCurrentAnimationTimeMillis);
        c0029a.f2573g = jCurrentAnimationTimeMillis;
    }

    public final boolean e() {
        ListView listView;
        int count;
        C0029a c0029a = this.f2551a;
        float f12 = c0029a.f2570d;
        int iAbs = (int) (f12 / Math.abs(f12));
        Math.abs(c0029a.f2569c);
        if (iAbs != 0 && (count = (listView = ((j) this).f2584r).getCount()) != 0) {
            int childCount = listView.getChildCount();
            int firstVisiblePosition = listView.getFirstVisiblePosition();
            int i12 = firstVisiblePosition + childCount;
            if (iAbs <= 0 ? !(iAbs >= 0 || (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0)) : !(i12 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0014, code lost:
    
        if (r0 != 3) goto L30;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
        /*
            r7 = this;
            boolean r0 = r7.f2566p
            r1 = 0
            if (r0 != 0) goto L7
            goto L7c
        L7:
            int r0 = r9.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L17
            r3 = 2
            if (r0 == r3) goto L1f
            r8 = 3
            if (r0 == r8) goto L17
            goto L7c
        L17:
            r7.d()
            return r1
        L1b:
            r7.f2564n = r2
            r7.f2562l = r1
        L1f:
            float r0 = r9.getX()
            int r3 = r8.getWidth()
            float r3 = (float) r3
            android.widget.ListView r4 = r7.f2553c
            int r5 = r4.getWidth()
            float r5 = (float) r5
            float r0 = r7.a(r0, r3, r5, r1)
            float r9 = r9.getY()
            int r8 = r8.getHeight()
            float r8 = (float) r8
            int r3 = r4.getHeight()
            float r3 = (float) r3
            float r8 = r7.a(r9, r8, r3, r2)
            androidx.core.widget.a$a r9 = r7.f2551a
            r9.f2569c = r0
            r9.f2570d = r8
            boolean r8 = r7.f2565o
            if (r8 != 0) goto L7c
            boolean r8 = r7.e()
            if (r8 == 0) goto L7c
            androidx.core.widget.a$b r8 = r7.f2554d
            if (r8 != 0) goto L60
            androidx.core.widget.a$b r8 = new androidx.core.widget.a$b
            r8.<init>()
            r7.f2554d = r8
        L60:
            r7.f2565o = r2
            r7.f2563m = r2
            boolean r8 = r7.f2562l
            if (r8 != 0) goto L75
            int r8 = r7.f2558h
            if (r8 <= 0) goto L75
            androidx.core.widget.a$b r9 = r7.f2554d
            long r5 = (long) r8
            java.util.WeakHashMap<android.view.View, androidx.core.view.d1> r8 = androidx.core.view.ViewCompat.f2417a
            androidx.core.view.ViewCompat.d.n(r4, r9, r5)
            goto L7a
        L75:
            androidx.core.widget.a$b r8 = r7.f2554d
            r8.run()
        L7a:
            r7.f2562l = r2
        L7c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.a.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
