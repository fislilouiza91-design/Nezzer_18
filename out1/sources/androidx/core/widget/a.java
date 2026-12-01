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
    public static final int f2022q = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0018a f2023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AccelerateInterpolator f2024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ListView f2025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f2026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f2027e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f2028f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2029g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2030h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f2031i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f2032j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float[] f2033k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2034l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2035m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f2036n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f2037o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f2038p;

    /* JADX INFO: renamed from: androidx.core.widget.a$a, reason: collision with other inner class name */
    public static class C0018a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2039a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2040b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f2041c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f2042d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f2043e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f2044f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f2045g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f2046h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f2047i;

        public final float a(long j10) {
            long j11 = this.f2043e;
            if (j10 < j11) {
                return 0.0f;
            }
            long j12 = this.f2045g;
            if (j12 < 0 || j10 < j12) {
                return a.b((j10 - j11) / this.f2039a, 0.0f, 1.0f) * 0.5f;
            }
            float f10 = this.f2046h;
            return (a.b((j10 - j12) / this.f2047i, 0.0f, 1.0f) * f10) + (1.0f - f10);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            if (aVar.f2037o) {
                boolean z10 = aVar.f2035m;
                C0018a c0018a = aVar.f2023a;
                if (z10) {
                    aVar.f2035m = false;
                    long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                    c0018a.f2043e = jCurrentAnimationTimeMillis;
                    c0018a.f2045g = -1L;
                    c0018a.f2044f = jCurrentAnimationTimeMillis;
                    c0018a.f2046h = 0.5f;
                }
                if ((c0018a.f2045g > 0 && AnimationUtils.currentAnimationTimeMillis() > c0018a.f2045g + ((long) c0018a.f2047i)) || !aVar.e()) {
                    aVar.f2037o = false;
                    return;
                }
                boolean z11 = aVar.f2036n;
                ListView listView = aVar.f2025c;
                if (z11) {
                    aVar.f2036n = false;
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    listView.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (c0018a.f2044f == 0) {
                    throw new RuntimeException("Cannot compute scroll delta before calling start()");
                }
                long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                float fA = c0018a.a(jCurrentAnimationTimeMillis2);
                long j10 = jCurrentAnimationTimeMillis2 - c0018a.f2044f;
                c0018a.f2044f = jCurrentAnimationTimeMillis2;
                k.b(((j) aVar).f2056r, (int) (j10 * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * c0018a.f2042d));
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                ViewCompat.d.m(listView, this);
            }
        }
    }

    public a(@NonNull ListView listView) {
        C0018a c0018a = new C0018a();
        c0018a.f2043e = Long.MIN_VALUE;
        c0018a.f2045g = -1L;
        c0018a.f2044f = 0L;
        this.f2023a = c0018a;
        this.f2024b = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f2027e = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f2028f = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f2031i = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f2032j = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f2033k = fArr5;
        this.f2025c = listView;
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        float f11 = ((int) ((1575.0f * f10) + 0.5f)) / 1000.0f;
        fArr5[0] = f11;
        fArr5[1] = f11;
        float f12 = ((int) ((f10 * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f12;
        fArr4[1] = f12;
        this.f2029g = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f2030h = f2022q;
        c0018a.f2039a = 500;
        c0018a.f2040b = 500;
    }

    public static float b(float f10, float f11, float f12) {
        if (f10 > f12) {
            return f12;
        }
        return f10 < f11 ? f11 : f10;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    /* JADX WARN: Code duplicated, block: B:15:0x004d  */
    /* JADX WARN: Code duplicated, block: B:17:0x0054  */
    public final float a(float f10, float f11, float f12, int i10) {
        float fB;
        float interpolation;
        float fB2 = b(this.f2027e[i10] * f11, 0.0f, this.f2028f[i10]);
        float fC = c(f11 - f10, fB2) - c(f10, fB2);
        AccelerateInterpolator accelerateInterpolator = this.f2024b;
        if (fC >= 0.0f) {
            if (fC > 0.0f) {
                interpolation = accelerateInterpolator.getInterpolation(fC);
            } else {
                fB = 0.0f;
            }
            if (fB == 0.0f) {
                return 0.0f;
            }
            float f13 = this.f2031i[i10];
            float f14 = this.f2032j[i10];
            float f15 = this.f2033k[i10];
            float f16 = f13 * f12;
            return fB > 0.0f ? b(fB * f16, f14, f15) : -b((-fB) * f16, f14, f15);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-fC);
        fB = b(interpolation, -1.0f, 1.0f);
        if (fB == 0.0f) {
            return 0.0f;
        }
        float f17 = this.f2031i[i10];
        float f18 = this.f2032j[i10];
        float f19 = this.f2033k[i10];
        float f110 = f17 * f12;
        if (fB > 0.0f) {
        }
    }

    public final float c(float f10, float f11) {
        if (f11 != 0.0f) {
            int i10 = this.f2029g;
            if (i10 == 0 || i10 == 1) {
                if (f10 < f11) {
                    if (f10 >= 0.0f) {
                        return 1.0f - (f10 / f11);
                    }
                    if (this.f2037o && i10 == 1) {
                        return 1.0f;
                    }
                }
            } else if (i10 == 2 && f10 < 0.0f) {
                return f10 / (-f11);
            }
        }
        return 0.0f;
    }

    public final void d() {
        int i10 = 0;
        if (this.f2035m) {
            this.f2037o = false;
            return;
        }
        C0018a c0018a = this.f2023a;
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i11 = (int) (jCurrentAnimationTimeMillis - c0018a.f2043e);
        int i12 = c0018a.f2040b;
        if (i11 > i12) {
            i10 = i12;
        } else if (i11 >= 0) {
            i10 = i11;
        }
        c0018a.f2047i = i10;
        c0018a.f2046h = c0018a.a(jCurrentAnimationTimeMillis);
        c0018a.f2045g = jCurrentAnimationTimeMillis;
    }

    public final boolean e() {
        ListView listView;
        int count;
        C0018a c0018a = this.f2023a;
        float f10 = c0018a.f2042d;
        int iAbs = (int) (f10 / Math.abs(f10));
        Math.abs(c0018a.f2041c);
        if (iAbs != 0 && (count = (listView = ((j) this).f2056r).getCount()) != 0) {
            int childCount = listView.getChildCount();
            int firstVisiblePosition = listView.getFirstVisiblePosition();
            int i10 = firstVisiblePosition + childCount;
            if (iAbs <= 0 ? !(iAbs >= 0 || (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0)) : !(i10 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight())) {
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
            boolean r0 = r7.f2038p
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
            r7.f2036n = r2
            r7.f2034l = r1
        L1f:
            float r0 = r9.getX()
            int r3 = r8.getWidth()
            float r3 = (float) r3
            android.widget.ListView r4 = r7.f2025c
            int r5 = r4.getWidth()
            float r5 = (float) r5
            float r0 = r7.a(r0, r3, r5, r1)
            float r9 = r9.getY()
            int r8 = r8.getHeight()
            float r8 = (float) r8
            int r3 = r4.getHeight()
            float r3 = (float) r3
            float r8 = r7.a(r9, r8, r3, r2)
            androidx.core.widget.a$a r9 = r7.f2023a
            r9.f2041c = r0
            r9.f2042d = r8
            boolean r8 = r7.f2037o
            if (r8 != 0) goto L7c
            boolean r8 = r7.e()
            if (r8 == 0) goto L7c
            androidx.core.widget.a$b r8 = r7.f2026d
            if (r8 != 0) goto L60
            androidx.core.widget.a$b r8 = new androidx.core.widget.a$b
            r8.<init>()
            r7.f2026d = r8
        L60:
            r7.f2037o = r2
            r7.f2035m = r2
            boolean r8 = r7.f2034l
            if (r8 != 0) goto L75
            int r8 = r7.f2030h
            if (r8 <= 0) goto L75
            androidx.core.widget.a$b r9 = r7.f2026d
            long r5 = (long) r8
            java.util.WeakHashMap<android.view.View, androidx.core.view.d1> r8 = androidx.core.view.ViewCompat.f1889a
            androidx.core.view.ViewCompat.d.n(r4, r9, r5)
            goto L7a
        L75:
            androidx.core.widget.a$b r8 = r7.f2026d
            r8.run()
        L7a:
            r7.f2034l = r2
        L7c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.a.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
