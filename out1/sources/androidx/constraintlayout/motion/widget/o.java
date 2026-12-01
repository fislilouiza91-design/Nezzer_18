package androidx.constraintlayout.motion.widget;

import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import aq0.a0;
import com.alibaba.fastjson.parser.JSONToken;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f1032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1033b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j1.b[] f1039h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public j1.a f1040i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[] f1044m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public double[] f1045n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public double[] f1046o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String[] f1047p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int[] f1048q;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public HashMap<String, t> f1053v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public HashMap<String, s> f1054w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public HashMap<String, h> f1055x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public m[] f1056y;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1034c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f1035d = new q();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f1036e = new q();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f1037f = new n();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n f1038g = new n();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f1041j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f1042k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f1043l = 1.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final float[] f1049r = new float[4];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ArrayList<q> f1050s = new ArrayList<>();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float[] f1051t = new float[1];

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ArrayList<c> f1052u = new ArrayList<>();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f1057z = -1;

    public o(View view) {
        this.f1032a = view;
        this.f1033b = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            ((ConstraintLayout.LayoutParams) layoutParams).getClass();
        }
    }

    public final float a(float f10, float[] fArr) {
        float f11 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f12 = this.f1043l;
            if (f12 != 1.0d) {
                float f13 = this.f1042k;
                if (f10 < f13) {
                    f10 = 0.0f;
                }
                if (f10 > f13 && f10 < 1.0d) {
                    f10 = (f10 - f13) * f12;
                }
            }
        }
        j1.c cVar = this.f1035d.f1059a;
        float f14 = Float.NaN;
        for (q qVar : this.f1050s) {
            j1.c cVar2 = qVar.f1059a;
            if (cVar2 != null) {
                float f15 = qVar.f1061c;
                if (f15 < f10) {
                    cVar = cVar2;
                    f11 = f15;
                } else if (Float.isNaN(f14)) {
                    f14 = qVar.f1061c;
                }
            }
        }
        if (cVar != null) {
            float f16 = (Float.isNaN(f14) ? 1.0f : f14) - f11;
            double d10 = (f10 - f11) / f16;
            f10 = (((float) cVar.a(d10)) * f16) + f11;
            if (fArr != null) {
                fArr[0] = (float) cVar.b(d10);
            }
        }
        return f10;
    }

    public final void b(float f10, float f11, float f12, float[] fArr) {
        double[] dArr;
        float[] fArr2 = this.f1051t;
        float fA = a(f10, fArr2);
        j1.b[] bVarArr = this.f1039h;
        int i10 = 0;
        if (bVarArr == null) {
            q qVar = this.f1036e;
            float f13 = qVar.f1063e;
            q qVar2 = this.f1035d;
            float f14 = f13 - qVar2.f1063e;
            float f15 = qVar.f1064f - qVar2.f1064f;
            float f16 = qVar.f1065g - qVar2.f1065g;
            float f17 = (qVar.f1066h - qVar2.f1066h) + f15;
            fArr[0] = ((f16 + f14) * f11) + ((1.0f - f11) * f14);
            fArr[1] = (f17 * f12) + ((1.0f - f12) * f15);
            return;
        }
        double d10 = fA;
        bVarArr[0].f(d10, this.f1046o);
        this.f1039h[0].c(d10, this.f1045n);
        float f18 = fArr2[0];
        while (true) {
            dArr = this.f1046o;
            if (i10 >= dArr.length) {
                break;
            }
            dArr[i10] = dArr[i10] * ((double) f18);
            i10++;
        }
        j1.a aVar = this.f1040i;
        if (aVar == null) {
            int[] iArr = this.f1044m;
            double[] dArr2 = this.f1045n;
            this.f1035d.getClass();
            q.h(f11, f12, fArr, iArr, dArr, dArr2);
            return;
        }
        double[] dArr3 = this.f1045n;
        if (dArr3.length > 0) {
            aVar.c(d10, dArr3);
            this.f1040i.f(d10, this.f1046o);
            int[] iArr2 = this.f1044m;
            double[] dArr4 = this.f1046o;
            double[] dArr5 = this.f1045n;
            this.f1035d.getClass();
            q.h(f11, f12, fArr, iArr2, dArr4, dArr5);
        }
    }

    public final float c() {
        float[] fArr = new float[2];
        float f10 = 1.0f / 99;
        double d10 = 0.0d;
        double d11 = 0.0d;
        int i10 = 0;
        float fHypot = 0.0f;
        while (i10 < 100) {
            float f11 = i10 * f10;
            double dA = f11;
            q qVar = this.f1035d;
            j1.c cVar = qVar.f1059a;
            float f12 = Float.NaN;
            float f13 = 0.0f;
            for (q qVar2 : this.f1050s) {
                float f14 = f10;
                j1.c cVar2 = qVar2.f1059a;
                if (cVar2 != null) {
                    float f15 = qVar2.f1061c;
                    if (f15 < f11) {
                        f13 = f15;
                        cVar = cVar2;
                    } else if (Float.isNaN(f12)) {
                        f12 = qVar2.f1061c;
                    }
                }
                f10 = f14;
            }
            float f16 = f10;
            if (cVar != null) {
                if (Float.isNaN(f12)) {
                    f12 = 1.0f;
                }
                float f17 = f12 - f13;
                dA = (((float) cVar.a((f11 - f13) / f17)) * f17) + f13;
            }
            this.f1039h[0].c(dA, this.f1045n);
            qVar.d(this.f1044m, this.f1045n, fArr, 0);
            if (i10 > 0) {
                fHypot = (float) (Math.hypot(d11 - ((double) fArr[1]), d10 - ((double) fArr[0])) + ((double) fHypot));
            }
            d10 = fArr[0];
            d11 = fArr[1];
            i10++;
            f10 = f16;
        }
        return fHypot;
    }

    /* JADX WARN: Code duplicated, block: B:146:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:151:0x0302  */
    /* JADX WARN: Code duplicated, block: B:153:0x0310  */
    /* JADX WARN: Code duplicated, block: B:157:0x0318  */
    /* JADX WARN: Code duplicated, block: B:159:0x0325  */
    /* JADX WARN: Code duplicated, block: B:162:0x032e  */
    /* JADX WARN: Code duplicated, block: B:164:0x0336  */
    /* JADX WARN: Code duplicated, block: B:166:0x0344  */
    public final boolean d(float f10, long j10, View view, e eVar) {
        boolean zD;
        t.d dVar;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        float f11;
        float f12;
        boolean z14;
        boolean z15;
        float f13;
        float f14;
        boolean z16;
        boolean z17;
        float f15;
        t.d dVar2 = null;
        float fA = a(f10, null);
        HashMap<String, s> map = this.f1054w;
        if (map != null) {
            Iterator<s> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().c(view, fA);
            }
        }
        HashMap<String, t> map2 = this.f1053v;
        if (map2 != null) {
            t.d dVar3 = null;
            zD = false;
            for (t tVar : map2.values()) {
                if (tVar instanceof t.d) {
                    dVar3 = (t.d) tVar;
                } else {
                    zD |= tVar.d(fA, j10, view, eVar);
                }
            }
            dVar2 = dVar3;
        } else {
            zD = false;
        }
        j1.b[] bVarArr = this.f1039h;
        q qVar = this.f1035d;
        if (bVarArr != null) {
            double d10 = fA;
            bVarArr[0].c(d10, this.f1045n);
            this.f1039h[0].f(d10, this.f1046o);
            j1.a aVar = this.f1040i;
            if (aVar != null) {
                double[] dArr = this.f1045n;
                if (dArr.length > 0) {
                    aVar.c(d10, dArr);
                    this.f1040i.f(d10, this.f1046o);
                }
            }
            int[] iArr = this.f1044m;
            double[] dArr2 = this.f1045n;
            double[] dArr3 = this.f1046o;
            float f16 = qVar.f1063e;
            float f17 = qVar.f1064f;
            float f18 = qVar.f1065g;
            float f19 = qVar.f1066h;
            if (iArr.length != 0) {
                dVar = dVar2;
                if (qVar.f1071m.length <= iArr[iArr.length - 1]) {
                    int i10 = iArr[iArr.length - 1] + 1;
                    qVar.f1071m = new double[i10];
                    qVar.f1072n = new double[i10];
                }
            } else {
                dVar = dVar2;
            }
            float f20 = f18;
            Arrays.fill(qVar.f1071m, Double.NaN);
            for (int i11 = 0; i11 < iArr.length; i11++) {
                double[] dArr4 = qVar.f1071m;
                int i12 = iArr[i11];
                dArr4[i12] = dArr2[i11];
                qVar.f1072n[i12] = dArr3[i11];
            }
            float f21 = f17;
            int i13 = 0;
            float f22 = Float.NaN;
            float f23 = 0.0f;
            float f24 = 0.0f;
            float f25 = 0.0f;
            float f26 = 0.0f;
            while (true) {
                double[] dArr5 = qVar.f1071m;
                if (i13 >= dArr5.length) {
                    break;
                }
                if (Double.isNaN(dArr5[i13])) {
                    f15 = f21;
                } else {
                    f15 = f21;
                    float f27 = (float) (Double.isNaN(qVar.f1071m[i13]) ? 0.0d : qVar.f1071m[i13] + 0.0d);
                    float f28 = (float) qVar.f1072n[i13];
                    if (i13 != 1) {
                        if (i13 == 2) {
                            f25 = f28;
                            f21 = f27;
                        } else if (i13 == 3) {
                            f24 = f28;
                            f20 = f27;
                        } else if (i13 == 4) {
                            f26 = f28;
                            f19 = f27;
                        } else if (i13 == 5) {
                            f21 = f15;
                            f22 = f27;
                        }
                        i13++;
                    } else {
                        f23 = f28;
                        f16 = f27;
                    }
                }
                f21 = f15;
                i13++;
            }
            float f29 = f21;
            if (!Float.isNaN(f22)) {
                view.setRotation((float) (Math.toDegrees(Math.atan2((f26 / 2.0f) + f25, (f24 / 2.0f) + f23)) + ((double) f22) + ((double) (Float.isNaN(Float.NaN) ? 0.0f : Float.NaN))));
            } else if (!Float.isNaN(Float.NaN)) {
                view.setRotation(Float.NaN);
            }
            float f30 = f16 + 0.5f;
            int i14 = (int) f30;
            float f31 = f29 + 0.5f;
            int i15 = (int) f31;
            int i16 = (int) (f30 + f20);
            int i17 = (int) (f31 + f19);
            int i18 = i16 - i14;
            int i19 = i17 - i15;
            if (i18 != view.getMeasuredWidth() || i19 != view.getMeasuredHeight()) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i18, 1073741824), View.MeasureSpec.makeMeasureSpec(i19, 1073741824));
            }
            view.layout(i14, i15, i16, i17);
            HashMap<String, s> map3 = this.f1054w;
            if (map3 != null) {
                for (s sVar : map3.values()) {
                    if (sVar instanceof s.d) {
                        double[] dArr6 = this.f1046o;
                        view.setRotation(((s.d) sVar).a(fA) + ((float) Math.toDegrees(Math.atan2(dArr6[1], dArr6[0]))));
                    }
                }
            }
            if (dVar != null) {
                double[] dArr7 = this.f1046o;
                double d11 = dArr7[0];
                double d12 = dArr7[1];
                t.d dVar4 = dVar;
                view.setRotation(dVar4.b(fA, j10, view, eVar) + ((float) Math.toDegrees(Math.atan2(d12, d11))));
                zD |= dVar4.f1128h;
            }
            int i20 = 1;
            while (true) {
                j1.b[] bVarArr2 = this.f1039h;
                if (i20 >= bVarArr2.length) {
                    break;
                }
                j1.b bVar = bVarArr2[i20];
                float[] fArr = this.f1049r;
                bVar.d(d10, fArr);
                qVar.f1069k.get(this.f1047p[i20 - 1]).g(view, fArr);
                i20++;
            }
            n nVar = this.f1037f;
            if (nVar.f1016b == 0) {
                if (fA <= 0.0f) {
                    view.setVisibility(nVar.f1017c);
                } else {
                    n nVar2 = this.f1038g;
                    if (fA >= 1.0f) {
                        view.setVisibility(nVar2.f1017c);
                    } else if (nVar2.f1017c != nVar.f1017c) {
                        view.setVisibility(0);
                    }
                }
            }
            if (this.f1056y != null) {
                int i21 = 0;
                while (true) {
                    m[] mVarArr = this.f1056y;
                    if (i21 >= mVarArr.length) {
                        break;
                    }
                    m mVar = mVarArr[i21];
                    if (mVar.f1000j != -1) {
                        if (mVar.f1001k == null) {
                            mVar.f1001k = ((ViewGroup) view.getParent()).findViewById(mVar.f1000j);
                        }
                        RectF rectF = mVar.f1012v;
                        m.d(rectF, mVar.f1001k, mVar.f1011u);
                        RectF rectF2 = mVar.f1013w;
                        m.d(rectF2, view, mVar.f1011u);
                        if (rectF.intersect(rectF2)) {
                            if (mVar.f1003m) {
                                z16 = false;
                                mVar.f1003m = false;
                                z13 = true;
                            } else {
                                z16 = false;
                                z13 = false;
                            }
                            if (mVar.f1005o) {
                                mVar.f1005o = z16;
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            mVar.f1004n = true;
                            z15 = z17;
                            z12 = false;
                        } else {
                            if (mVar.f1003m) {
                                z13 = false;
                            } else {
                                mVar.f1003m = true;
                                z13 = true;
                            }
                            if (mVar.f1004n) {
                                mVar.f1004n = false;
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            mVar.f1005o = true;
                            z15 = false;
                        }
                    } else {
                        if (mVar.f1003m) {
                            float f32 = mVar.f1006p;
                            if ((mVar.f1010t - f32) * (fA - f32) < 0.0f) {
                                mVar.f1003m = false;
                                z10 = true;
                            }
                            if (mVar.f1004n) {
                                f13 = mVar.f1006p;
                                f14 = fA - f13;
                                if ((mVar.f1010t - f13) * f14 >= 0.0f && f14 < 0.0f) {
                                    mVar.f1004n = false;
                                    z11 = true;
                                }
                                if (mVar.f1005o) {
                                    f11 = mVar.f1006p;
                                    f12 = fA - f11;
                                    if ((mVar.f1010t - f11) * f12 < 0.0f || f12 <= 0.0f) {
                                        z14 = false;
                                    } else {
                                        mVar.f1005o = false;
                                        z14 = true;
                                    }
                                    boolean z18 = z11;
                                    z13 = z10;
                                    z15 = z14;
                                    z12 = z18;
                                } else {
                                    if (Math.abs(fA - mVar.f1006p) > mVar.f1002l) {
                                        mVar.f1005o = true;
                                    }
                                    z12 = z11;
                                    z13 = z10;
                                    z15 = false;
                                }
                            } else if (Math.abs(fA - mVar.f1006p) > mVar.f1002l) {
                                mVar.f1004n = true;
                            }
                            z11 = false;
                            if (mVar.f1005o) {
                                f11 = mVar.f1006p;
                                f12 = fA - f11;
                                if ((mVar.f1010t - f11) * f12 < 0.0f) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                boolean z19 = z11;
                                z13 = z10;
                                z15 = z14;
                                z12 = z19;
                            } else {
                                if (Math.abs(fA - mVar.f1006p) > mVar.f1002l) {
                                    mVar.f1005o = true;
                                }
                                z12 = z11;
                                z13 = z10;
                                z15 = false;
                            }
                        } else if (Math.abs(fA - mVar.f1006p) > mVar.f1002l) {
                            mVar.f1003m = true;
                        }
                        z10 = false;
                        if (mVar.f1004n) {
                            f13 = mVar.f1006p;
                            f14 = fA - f13;
                            if ((mVar.f1010t - f13) * f14 >= 0.0f) {
                            }
                            if (mVar.f1005o) {
                                f11 = mVar.f1006p;
                                f12 = fA - f11;
                                if ((mVar.f1010t - f11) * f12 < 0.0f) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                boolean z110 = z11;
                                z13 = z10;
                                z15 = z14;
                                z12 = z110;
                            } else {
                                if (Math.abs(fA - mVar.f1006p) > mVar.f1002l) {
                                    mVar.f1005o = true;
                                }
                                z12 = z11;
                                z13 = z10;
                                z15 = false;
                            }
                        } else if (Math.abs(fA - mVar.f1006p) > mVar.f1002l) {
                            mVar.f1004n = true;
                        }
                        z11 = false;
                        if (mVar.f1005o) {
                            f11 = mVar.f1006p;
                            f12 = fA - f11;
                            if ((mVar.f1010t - f11) * f12 < 0.0f) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            boolean z111 = z11;
                            z13 = z10;
                            z15 = z14;
                            z12 = z111;
                        } else {
                            if (Math.abs(fA - mVar.f1006p) > mVar.f1002l) {
                                mVar.f1005o = true;
                            }
                            z12 = z11;
                            z13 = z10;
                            z15 = false;
                        }
                    }
                    mVar.f1010t = fA;
                    if (z12 || z13 || z15) {
                        ((MotionLayout) view.getParent()).fireTrigger(mVar.f999i, z15, fA);
                    }
                    View viewFindViewById = mVar.f996f == -1 ? view : ((MotionLayout) view.getParent()).findViewById(mVar.f996f);
                    if (z12 && mVar.f997g != null) {
                        if (mVar.f1008r == null) {
                            try {
                                mVar.f1008r = viewFindViewById.getClass().getMethod(mVar.f997g, new Class[0]);
                            } catch (NoSuchMethodException unused) {
                                viewFindViewById.getClass();
                                a.c(viewFindViewById);
                            }
                        }
                        try {
                            mVar.f1008r.invoke(viewFindViewById, new Object[0]);
                        } catch (Exception unused2) {
                            viewFindViewById.getClass();
                            a.c(viewFindViewById);
                        }
                    }
                    if (z15 && mVar.f998h != null) {
                        if (mVar.f1009s == null) {
                            try {
                                mVar.f1009s = viewFindViewById.getClass().getMethod(mVar.f998h, new Class[0]);
                            } catch (NoSuchMethodException unused3) {
                                viewFindViewById.getClass();
                                a.c(viewFindViewById);
                            }
                        }
                        try {
                            mVar.f1009s.invoke(viewFindViewById, new Object[0]);
                        } catch (Exception unused4) {
                            viewFindViewById.getClass();
                            a.c(viewFindViewById);
                        }
                    }
                    if (z13 && mVar.f995e != null) {
                        if (mVar.f1007q == null) {
                            try {
                                mVar.f1007q = viewFindViewById.getClass().getMethod(mVar.f995e, new Class[0]);
                            } catch (NoSuchMethodException unused5) {
                                viewFindViewById.getClass();
                                a.c(viewFindViewById);
                            }
                        }
                        try {
                            mVar.f1007q.invoke(viewFindViewById, new Object[0]);
                        } catch (Exception unused6) {
                            viewFindViewById.getClass();
                            a.c(viewFindViewById);
                        }
                    }
                    i21++;
                }
            }
        } else {
            boolean z20 = zD;
            float f33 = qVar.f1063e;
            q qVar2 = this.f1036e;
            float fA2 = androidx.appcompat.graphics.drawable.a.a(qVar2.f1063e, f33, fA, f33);
            float f34 = qVar.f1064f;
            float fA3 = androidx.appcompat.graphics.drawable.a.a(qVar2.f1064f, f34, fA, f34);
            float f35 = qVar.f1065g;
            float f36 = qVar2.f1065g;
            float fA4 = androidx.appcompat.graphics.drawable.a.a(f36, f35, fA, f35);
            float f37 = qVar.f1066h;
            float f38 = qVar2.f1066h;
            float f39 = fA2 + 0.5f;
            int i22 = (int) f39;
            float f40 = fA3 + 0.5f;
            int i23 = (int) f40;
            int i24 = (int) (f39 + fA4);
            int iA = (int) (f40 + androidx.appcompat.graphics.drawable.a.a(f38, f37, fA, f37));
            int i25 = i24 - i22;
            int i26 = iA - i23;
            if (f36 != f35 || f38 != f37) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i25, 1073741824), View.MeasureSpec.makeMeasureSpec(i26, 1073741824));
            }
            view.layout(i22, i23, i24, iA);
            zD = z20;
        }
        HashMap<String, h> map4 = this.f1055x;
        if (map4 != null) {
            for (h hVar : map4.values()) {
                if (hVar instanceof h.e) {
                    double[] dArr8 = this.f1046o;
                    view.setRotation(((h.e) hVar).a(fA) + ((float) Math.toDegrees(Math.atan2(dArr8[1], dArr8[0]))));
                } else {
                    hVar.c(view, fA);
                }
            }
        }
        return zD;
    }

    public final void e(q qVar) {
        float x10 = (int) this.f1032a.getX();
        float y10 = (int) this.f1032a.getY();
        float width = this.f1032a.getWidth();
        float height = this.f1032a.getHeight();
        qVar.f1063e = x10;
        qVar.f1064f = y10;
        qVar.f1065g = width;
        qVar.f1066h = height;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:176:0x0592  */
    /* JADX WARN: Code duplicated, block: B:264:0x07df  */
    /* JADX WARN: Code duplicated, block: B:423:0x0b3c  */
    /* JADX WARN: Code duplicated, block: B:622:0x10b8  */
    /* JADX WARN: Code duplicated, block: B:625:0x10ca A[PHI: r0 r3 r4 r5 r7 r8 r9 r11 r54
      0x10ca: PHI (r0v94 java.lang.Object) = 
      (r0v69 java.lang.Object)
      (r0v70 java.lang.Object)
      (r0v71 java.lang.Object)
      (r0v73 java.lang.Object)
      (r0v95 java.lang.Object)
     binds: [B:680:0x1282, B:676:0x1265, B:672:0x1248, B:669:0x1221, B:624:0x10c8] A[DONT_GENERATE, DONT_INLINE]
      0x10ca: PHI (r3v44 java.lang.String) = 
      (r3v15 java.lang.String)
      (r3v16 java.lang.String)
      (r3v17 java.lang.String)
      (r3v18 java.lang.String)
      (r3v45 java.lang.String)
     binds: [B:680:0x1282, B:676:0x1265, B:672:0x1248, B:669:0x1221, B:624:0x10c8] A[DONT_GENERATE, DONT_INLINE]
      0x10ca: PHI (r4v34 java.lang.String) = 
      (r4v17 java.lang.String)
      (r4v18 java.lang.String)
      (r4v19 java.lang.String)
      (r4v20 java.lang.String)
      (r4v35 java.lang.String)
     binds: [B:680:0x1282, B:676:0x1265, B:672:0x1248, B:669:0x1221, B:624:0x10c8] A[DONT_GENERATE, DONT_INLINE]
      0x10ca: PHI (r5v26 java.lang.String) = 
      (r5v8 java.lang.String)
      (r5v9 java.lang.String)
      (r5v10 java.lang.String)
      (r5v11 java.lang.String)
      (r5v27 java.lang.String)
     binds: [B:680:0x1282, B:676:0x1265, B:672:0x1248, B:669:0x1221, B:624:0x10c8] A[DONT_GENERATE, DONT_INLINE]
      0x10ca: PHI (r7v20 java.lang.String) = 
      (r7v2 java.lang.String)
      (r7v3 java.lang.String)
      (r7v4 java.lang.String)
      (r7v5 java.lang.String)
      (r7v21 java.lang.String)
     binds: [B:680:0x1282, B:676:0x1265, B:672:0x1248, B:669:0x1221, B:624:0x10c8] A[DONT_GENERATE, DONT_INLINE]
      0x10ca: PHI (r8v18 java.lang.String) = 
      (r8v2 java.lang.String)
      (r8v3 java.lang.String)
      (r8v4 java.lang.String)
      (r8v5 java.lang.String)
      (r8v19 java.lang.String)
     binds: [B:680:0x1282, B:676:0x1265, B:672:0x1248, B:669:0x1221, B:624:0x10c8] A[DONT_GENERATE, DONT_INLINE]
      0x10ca: PHI (r9v40 java.lang.String) = 
      (r9v22 java.lang.String)
      (r9v23 java.lang.String)
      (r9v24 java.lang.String)
      (r9v27 java.lang.String)
      (r9v41 java.lang.String)
     binds: [B:680:0x1282, B:676:0x1265, B:672:0x1248, B:669:0x1221, B:624:0x10c8] A[DONT_GENERATE, DONT_INLINE]
      0x10ca: PHI (r11v20 java.lang.String) = 
      (r11v3 java.lang.String)
      (r11v4 java.lang.String)
      (r11v5 java.lang.String)
      (r11v7 java.lang.String)
      (r11v21 java.lang.String)
     binds: [B:680:0x1282, B:676:0x1265, B:672:0x1248, B:669:0x1221, B:624:0x10c8] A[DONT_GENERATE, DONT_INLINE]
      0x10ca: PHI (r54v17 java.util.Iterator<java.lang.String>) = 
      (r54v1 java.util.Iterator<java.lang.String>)
      (r54v2 java.util.Iterator<java.lang.String>)
      (r54v3 java.util.Iterator<java.lang.String>)
      (r54v4 java.util.Iterator<java.lang.String>)
      (r54v18 java.util.Iterator<java.lang.String>)
     binds: [B:680:0x1282, B:676:0x1265, B:672:0x1248, B:669:0x1221, B:624:0x10c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:701:0x130f  */
    /* JADX WARN: Code duplicated, block: B:703:0x1322  */
    /* JADX WARN: Code duplicated, block: B:725:0x07c5 A[SYNTHETIC] */
    public final void f(long j10, int i10, int i11) {
        String str;
        ArrayList arrayList;
        q qVar;
        HashSet<String> hashSet;
        q qVar2;
        String str2;
        String str3;
        Object obj;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        o oVar;
        String str9;
        Object obj2;
        q[] qVarArr;
        String str10;
        String str11;
        String str12;
        Object obj3;
        String str13;
        String str14;
        String str15;
        byte b10;
        h jVar;
        h bVar;
        h c0009h;
        int i12;
        q qVar3;
        HashSet<String> hashSet2;
        Iterator<String> it;
        HashMap<String, Integer> map;
        String str16;
        byte b11;
        t gVar;
        String str17;
        t tVar;
        ConstraintAttribute constraintAttribute;
        String str18;
        Object obj4;
        byte b12;
        q qVar4;
        HashSet<String> hashSet3;
        q qVar5;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        Object obj5;
        byte b13;
        Object obj6;
        s iVar;
        s kVar;
        ConstraintAttribute constraintAttribute2;
        String str25;
        String str26;
        q qVar6;
        HashSet<String> hashSet4;
        HashSet<String> hashSet5;
        HashMap<String, Integer> map2;
        float f10;
        float f11;
        float f12;
        float f13;
        String str27 = "translationY";
        String str28 = "translationX";
        String str29 = "scaleY";
        String str30 = "scaleX";
        String str31 = "rotationY";
        String str32 = "progress";
        new HashSet();
        HashSet<String> hashSet6 = new HashSet<>();
        HashSet<String> hashSet7 = new HashSet<>();
        HashSet<String> hashSet8 = new HashSet<>();
        HashSet<String> hashSet9 = hashSet6;
        HashMap<String, Integer> map3 = new HashMap<>();
        int i13 = this.f1057z;
        HashSet<String> hashSet10 = hashSet8;
        q qVar7 = this.f1035d;
        if (i13 != -1) {
            qVar7.f1068j = i13;
        }
        n nVar = this.f1037f;
        float f14 = nVar.f1015a;
        q qVar8 = qVar7;
        n nVar2 = this.f1038g;
        if (n.b(f14, nVar2.f1015a)) {
            hashSet7.add("alpha");
        }
        if (n.b(nVar.f1018d, nVar2.f1018d)) {
            hashSet7.add("elevation");
        }
        int i14 = nVar.f1017c;
        int i15 = nVar2.f1017c;
        if (i14 != i15 && nVar.f1016b == 0 && (i14 == 0 || i15 == 0)) {
            hashSet7.add("alpha");
        }
        if (n.b(nVar.f1019e, nVar2.f1019e)) {
            hashSet7.add("rotation");
        }
        if (!Float.isNaN(nVar.f1029o) || !Float.isNaN(nVar2.f1029o)) {
            hashSet7.add("transitionPathRotate");
        }
        if (!Float.isNaN(nVar.f1030p) || !Float.isNaN(nVar2.f1030p)) {
            hashSet7.add("progress");
        }
        if (n.b(nVar.f1020f, nVar2.f1020f)) {
            hashSet7.add("rotationX");
        }
        if (n.b(nVar.f1021g, nVar2.f1021g)) {
            hashSet7.add("rotationY");
        }
        if (n.b(nVar.f1024j, nVar2.f1024j)) {
            hashSet7.add("transformPivotX");
        }
        if (n.b(nVar.f1025k, nVar2.f1025k)) {
            hashSet7.add("transformPivotY");
        }
        if (n.b(nVar.f1022h, nVar2.f1022h)) {
            hashSet7.add("scaleX");
        }
        if (n.b(nVar.f1023i, nVar2.f1023i)) {
            hashSet7.add("scaleY");
        }
        if (n.b(nVar.f1026l, nVar2.f1026l)) {
            hashSet7.add("translationX");
        }
        if (n.b(nVar.f1027m, nVar2.f1027m)) {
            hashSet7.add("translationY");
        }
        if (n.b(nVar.f1028n, nVar2.f1028n)) {
            str = "translationZ";
            hashSet7.add(str);
        } else {
            str = "translationZ";
        }
        o oVar2 = this;
        ArrayList<c> arrayList2 = oVar2.f1052u;
        q qVar9 = oVar2.f1036e;
        ArrayList<q> arrayList3 = oVar2.f1050s;
        Object obj7 = "rotationX";
        if (arrayList2 != null) {
            ArrayList arrayList4 = null;
            for (c cVar : arrayList2) {
                String str33 = str31;
                if (cVar instanceof j) {
                    j jVar2 = (j) cVar;
                    q qVar10 = new q();
                    str26 = str28;
                    qVar10.f1060b = 0;
                    qVar10.f1067i = Float.NaN;
                    qVar10.f1068j = -1;
                    qVar10.f1069k = new LinkedHashMap<>();
                    qVar10.f1070l = 0;
                    str25 = str27;
                    qVar10.f1071m = new double[18];
                    qVar10.f1072n = new double[18];
                    int i16 = jVar2.f975m;
                    if (i16 == 1) {
                        qVar6 = qVar8;
                        str = str;
                        float f15 = jVar2.f907a / 100.0f;
                        qVar10.f1061c = f15;
                        qVar10.f1060b = jVar2.f970h;
                        if (Float.isNaN(jVar2.f971i)) {
                            f10 = f15;
                            f11 = f10;
                        } else {
                            f10 = jVar2.f971i;
                            f11 = f15;
                        }
                        float f16 = Float.isNaN(jVar2.f972j) ? f11 : jVar2.f972j;
                        float f17 = qVar9.f1065g - qVar6.f1065g;
                        float f18 = qVar9.f1066h - qVar6.f1066h;
                        qVar10.f1062d = qVar10.f1061c;
                        if (!Float.isNaN(jVar2.f973k)) {
                            f11 = jVar2.f973k;
                        }
                        float f19 = qVar6.f1063e;
                        float f20 = qVar6.f1065g;
                        float f21 = (f20 / 2.0f) + f19;
                        float f22 = qVar6.f1064f;
                        float f23 = qVar6.f1066h;
                        float f24 = ((qVar9.f1065g / 2.0f) + qVar9.f1063e) - f21;
                        float f25 = ((qVar9.f1066h / 2.0f) + qVar9.f1064f) - ((f23 / 2.0f) + f22);
                        float f26 = f24 * f11;
                        float f27 = f10 * f17;
                        float f28 = f27 / 2.0f;
                        qVar10.f1063e = (int) ((f19 + f26) - f28);
                        float f29 = f11 * f25;
                        float f30 = f16 * f18;
                        float f31 = f30 / 2.0f;
                        qVar10.f1064f = (int) ((f22 + f29) - f31);
                        qVar10.f1065g = (int) (f20 + f27);
                        qVar10.f1066h = (int) (f23 + f30);
                        float f32 = Float.isNaN(jVar2.f974l) ? 0.0f : jVar2.f974l;
                        float f33 = (-f25) * f32;
                        float f34 = f24 * f32;
                        qVar10.f1070l = 1;
                        float f35 = (int) ((qVar6.f1063e + f26) - f28);
                        float f36 = (int) ((qVar6.f1064f + f29) - f31);
                        qVar10.f1063e = f35 + f33;
                        qVar10.f1064f = f36 + f34;
                        qVar10.f1059a = j1.c.c(jVar2.f968f);
                        qVar10.f1068j = jVar2.f969g;
                    } else if (i16 != 2) {
                        float f37 = jVar2.f907a / 100.0f;
                        qVar10.f1061c = f37;
                        qVar10.f1060b = jVar2.f970h;
                        if (Float.isNaN(jVar2.f971i)) {
                            f12 = f37;
                            f13 = f12;
                        } else {
                            f12 = jVar2.f971i;
                            f13 = f37;
                        }
                        float f38 = Float.isNaN(jVar2.f972j) ? f13 : jVar2.f972j;
                        float f39 = qVar9.f1065g;
                        qVar6 = qVar8;
                        float f40 = f12;
                        float f41 = qVar6.f1065g;
                        float f42 = f39 - f41;
                        float f43 = qVar9.f1066h;
                        float f44 = qVar6.f1066h;
                        float f45 = f43 - f44;
                        qVar10.f1062d = qVar10.f1061c;
                        float f46 = qVar6.f1063e;
                        float f47 = (f41 / 2.0f) + f46;
                        float f48 = qVar6.f1064f;
                        float f49 = ((f39 / 2.0f) + qVar9.f1063e) - f47;
                        float f50 = ((f43 / 2.0f) + qVar9.f1064f) - ((f44 / 2.0f) + f48);
                        float f51 = f42 * f40;
                        float f52 = f51 / 2.0f;
                        qVar10.f1063e = (int) (((f49 * f13) + f46) - f52);
                        float f53 = f45 * f38;
                        float f54 = f53 / 2.0f;
                        qVar10.f1064f = (int) (((f50 * f13) + f48) - f54);
                        qVar10.f1065g = (int) (f41 + f51);
                        qVar10.f1066h = (int) (f44 + f53);
                        float f55 = Float.isNaN(jVar2.f973k) ? f13 : jVar2.f973k;
                        float f56 = Float.isNaN(Float.NaN) ? 0.0f : Float.NaN;
                        float f57 = f55;
                        if (!Float.isNaN(jVar2.f974l)) {
                            f13 = jVar2.f974l;
                        }
                        float f58 = Float.isNaN(Float.NaN) ? 0.0f : Float.NaN;
                        qVar10.f1070l = 2;
                        qVar10.f1063e = (int) (((f58 * f50) + ((f57 * f49) + qVar6.f1063e)) - f52);
                        qVar10.f1064f = (int) (((f50 * f13) + ((f49 * f56) + qVar6.f1064f)) - f54);
                        qVar10.f1059a = j1.c.c(jVar2.f968f);
                        qVar10.f1068j = jVar2.f969g;
                        str = str;
                    } else {
                        qVar6 = qVar8;
                        float f59 = jVar2.f907a / 100.0f;
                        qVar10.f1061c = f59;
                        qVar10.f1060b = jVar2.f970h;
                        float f60 = Float.isNaN(jVar2.f971i) ? f59 : jVar2.f971i;
                        float f61 = Float.isNaN(jVar2.f972j) ? f59 : jVar2.f972j;
                        float f62 = qVar9.f1065g;
                        float f63 = qVar6.f1065g;
                        float f64 = f62 - f63;
                        float f65 = qVar9.f1066h;
                        float f66 = qVar6.f1066h;
                        float f67 = f65 - f66;
                        qVar10.f1062d = qVar10.f1061c;
                        float f68 = qVar6.f1063e;
                        float f69 = (f63 / 2.0f) + f68;
                        float f70 = qVar6.f1064f;
                        float f71 = (f62 / 2.0f) + qVar9.f1063e;
                        float f72 = ((f65 / 2.0f) + qVar9.f1064f) - ((f66 / 2.0f) + f70);
                        float f73 = f64 * f60;
                        qVar10.f1063e = (int) ((((f71 - f69) * f59) + f68) - (f73 / 2.0f));
                        float f74 = f67 * f61;
                        qVar10.f1064f = (int) (((f72 * f59) + f70) - (f74 / 2.0f));
                        qVar10.f1065g = (int) (f63 + f73);
                        qVar10.f1066h = (int) (f66 + f74);
                        qVar10.f1070l = 3;
                        if (!Float.isNaN(jVar2.f973k)) {
                            qVar10.f1063e = (int) (jVar2.f973k * ((int) (i10 - qVar10.f1065g)));
                        }
                        if (!Float.isNaN(jVar2.f974l)) {
                            qVar10.f1064f = (int) (jVar2.f974l * ((int) (i11 - qVar10.f1066h)));
                        }
                        qVar10.f1059a = j1.c.c(jVar2.f968f);
                        qVar10.f1068j = jVar2.f969g;
                    }
                    arrayList3.add((-Collections.binarySearch(arrayList3, qVar10)) - 1, qVar10);
                    int i17 = jVar2.f977e;
                    if (i17 != -1) {
                        oVar2.f1034c = i17;
                    }
                    hashSet5 = hashSet9;
                    map2 = map3;
                    hashSet4 = hashSet10;
                } else {
                    str25 = str27;
                    str26 = str28;
                    qVar6 = qVar8;
                    str = str;
                    if (cVar instanceof f) {
                        hashSet4 = hashSet10;
                        cVar.a(hashSet4);
                        hashSet5 = hashSet9;
                    } else {
                        hashSet4 = hashSet10;
                        if (cVar instanceof l) {
                            hashSet5 = hashSet9;
                            cVar.a(hashSet5);
                        } else {
                            hashSet5 = hashSet9;
                            if (cVar instanceof m) {
                                if (arrayList4 == null) {
                                    arrayList4 = new ArrayList();
                                }
                                ArrayList arrayList5 = arrayList4;
                                arrayList5.add((m) cVar);
                                arrayList4 = arrayList5;
                            } else {
                                map2 = map3;
                                cVar.c(map2);
                                cVar.a(hashSet7);
                            }
                        }
                    }
                    map2 = map3;
                }
                hashSet10 = hashSet4;
                hashSet9 = hashSet5;
                map3 = map2;
                str = str;
                str31 = str33;
                str28 = str26;
                qVar8 = qVar6;
                str27 = str25;
            }
            arrayList = arrayList4;
        } else {
            arrayList = null;
        }
        String str34 = str27;
        String str35 = str28;
        String str36 = str31;
        HashSet<String> hashSet11 = hashSet9;
        HashMap<String, Integer> map4 = map3;
        q qVar11 = qVar8;
        String str37 = str;
        HashSet<String> hashSet12 = hashSet10;
        if (arrayList != null) {
            oVar2.f1056y = (m[]) arrayList.toArray(new m[0]);
        }
        String str38 = "CUSTOM";
        String str39 = "CUSTOM,";
        String str40 = ",";
        if (hashSet7.isEmpty()) {
            qVar = qVar9;
            hashSet = hashSet7;
            qVar2 = qVar11;
            str2 = "CUSTOM,";
            str3 = str37;
            obj = obj7;
            str4 = str36;
            str5 = str35;
            str6 = str34;
            str7 = ",";
            str8 = "CUSTOM";
        } else {
            oVar2.f1054w = new HashMap<>();
            Iterator<String> it2 = hashSet7.iterator();
            while (it2.hasNext()) {
                Iterator<String> it3 = it2;
                String next = it2.next();
                if (next.startsWith(str39)) {
                    hashSet3 = hashSet7;
                    SparseArray<ConstraintAttribute> sparseArray = new SparseArray<>();
                    qVar5 = qVar11;
                    String str41 = next.split(str40)[1];
                    for (c cVar2 : arrayList2) {
                        q qVar12 = qVar9;
                        String str42 = str39;
                        HashMap<String, ConstraintAttribute> map5 = cVar2.f910d;
                        if (map5 != null && (constraintAttribute2 = map5.get(str41)) != null) {
                            sparseArray.append(cVar2.f907a, constraintAttribute2);
                        }
                        str39 = str42;
                        qVar9 = qVar12;
                    }
                    qVar4 = qVar9;
                    str19 = str39;
                    s.b bVar2 = new s.b();
                    String str43 = next.split(str40)[1];
                    bVar2.f1118f = sparseArray;
                    String str44 = str37;
                    str24 = str40;
                    iVar = bVar2;
                    str20 = str44;
                    obj6 = obj7;
                    str21 = str36;
                    str22 = str35;
                    str23 = str34;
                } else {
                    qVar4 = qVar9;
                    hashSet3 = hashSet7;
                    qVar5 = qVar11;
                    str19 = str39;
                    switch (next.hashCode()) {
                        case -1249320806:
                            str20 = str37;
                            str21 = str36;
                            str22 = str35;
                            str23 = str34;
                            str24 = str40;
                            obj5 = obj7;
                            b13 = next.equals(obj5) ? (byte) 0 : (byte) -1;
                            break;
                        case -1249320805:
                            str20 = str37;
                            str21 = str36;
                            str22 = str35;
                            str23 = str34;
                            if (next.equals(str21)) {
                                str24 = str40;
                                obj5 = obj7;
                                b13 = 1;
                            } else {
                                str24 = str40;
                                obj5 = obj7;
                            }
                            break;
                        case -1225497657:
                            str20 = str37;
                            str22 = str35;
                            str23 = str34;
                            str24 = str40;
                            obj5 = obj7;
                            if (next.equals(str22)) {
                                str21 = str36;
                                b13 = 2;
                            } else {
                                str21 = str36;
                            }
                            break;
                        case -1225497656:
                            str20 = str37;
                            str23 = str34;
                            str24 = str40;
                            obj5 = obj7;
                            str21 = str36;
                            if (next.equals(str23)) {
                                str22 = str35;
                                b13 = 3;
                            } else {
                                str22 = str35;
                            }
                            break;
                        case -1225497655:
                            str20 = str37;
                            str24 = str40;
                            obj5 = obj7;
                            str21 = str36;
                            str22 = str35;
                            if (next.equals(str20)) {
                                str23 = str34;
                                b13 = 4;
                            } else {
                                str23 = str34;
                            }
                            break;
                        case -1001078227:
                            if (next.equals("progress")) {
                                str20 = str37;
                                str21 = str36;
                                str22 = str35;
                                str23 = str34;
                                str24 = str40;
                                obj5 = obj7;
                                b13 = 5;
                            } else {
                                str20 = str37;
                                str21 = str36;
                                str22 = str35;
                                str23 = str34;
                                str24 = str40;
                                obj5 = obj7;
                            }
                            break;
                        case -908189618:
                            if (next.equals("scaleX")) {
                                str20 = str37;
                                str21 = str36;
                                str22 = str35;
                                str23 = str34;
                                str24 = str40;
                                obj5 = obj7;
                                b13 = 6;
                            } else {
                                str20 = str37;
                                str21 = str36;
                                str22 = str35;
                                str23 = str34;
                                str24 = str40;
                                obj5 = obj7;
                            }
                            break;
                        case -908189617:
                            if (next.equals("scaleY")) {
                                str20 = str37;
                                str21 = str36;
                                str22 = str35;
                                str23 = str34;
                                str24 = str40;
                                obj5 = obj7;
                                b13 = 7;
                            } else {
                                str20 = str37;
                                str21 = str36;
                                str22 = str35;
                                str23 = str34;
                                str24 = str40;
                                obj5 = obj7;
                            }
                            break;
                        case -797520672:
                            if (next.equals("waveVariesBy")) {
                                str20 = str37;
                                str21 = str36;
                                str22 = str35;
                                str23 = str34;
                                str24 = str40;
                                obj5 = obj7;
                                b13 = 8;
                            } else {
                                str20 = str37;
                                str21 = str36;
                                str22 = str35;
                                str23 = str34;
                                str24 = str40;
                                obj5 = obj7;
                            }
                            break;
                        case -760884510:
                            if (next.equals("transformPivotX")) {
                                str20 = str37;
                                str21 = str36;
                                str22 = str35;
                                str23 = str34;
                                str24 = str40;
                                obj5 = obj7;
                                b13 = 9;
                            } else {
                                str20 = str37;
                                str21 = str36;
                                str22 = str35;
                                str23 = str34;
                                str24 = str40;
                                obj5 = obj7;
                            }
                            break;
                        case -760884509:
                            if (next.equals("transformPivotY")) {
                                str20 = str37;
                                str21 = str36;
                                str22 = str35;
                                str23 = str34;
                                str24 = str40;
                                obj5 = obj7;
                                b13 = 10;
                            } else {
                                str20 = str37;
                                str21 = str36;
                                str22 = str35;
                                str23 = str34;
                                str24 = str40;
                                obj5 = obj7;
                            }
                            break;
                        case -40300674:
                            if (next.equals("rotation")) {
                                str20 = str37;
                                str21 = str36;
                                str22 = str35;
                                str23 = str34;
                                str24 = str40;
                                obj5 = obj7;
                                b13 = 11;
                            } else {
                                str20 = str37;
                                str21 = str36;
                                str22 = str35;
                                str23 = str34;
                                str24 = str40;
                                obj5 = obj7;
                            }
                            break;
                        case -4379043:
                            if (next.equals("elevation")) {
                                str20 = str37;
                                str21 = str36;
                                str22 = str35;
                                str23 = str34;
                                str24 = str40;
                                obj5 = obj7;
                                b13 = 12;
                            } else {
                                str20 = str37;
                                str21 = str36;
                                str22 = str35;
                                str23 = str34;
                                str24 = str40;
                                obj5 = obj7;
                            }
                            break;
                        case 37232917:
                            if (next.equals("transitionPathRotate")) {
                                str20 = str37;
                                str21 = str36;
                                str22 = str35;
                                str23 = str34;
                                str24 = str40;
                                obj5 = obj7;
                                b13 = 13;
                            } else {
                                str20 = str37;
                                str21 = str36;
                                str22 = str35;
                                str23 = str34;
                                str24 = str40;
                                obj5 = obj7;
                            }
                            break;
                        case 92909918:
                            if (next.equals("alpha")) {
                                str20 = str37;
                                str21 = str36;
                                str22 = str35;
                                str23 = str34;
                                str24 = str40;
                                obj5 = obj7;
                                b13 = 14;
                            } else {
                                str20 = str37;
                                str21 = str36;
                                str22 = str35;
                                str23 = str34;
                                str24 = str40;
                                obj5 = obj7;
                            }
                            break;
                        case 156108012:
                            if (next.equals("waveOffset")) {
                                str20 = str37;
                                str21 = str36;
                                str22 = str35;
                                str23 = str34;
                                str24 = str40;
                                obj5 = obj7;
                                b13 = 15;
                            } else {
                                str20 = str37;
                                str21 = str36;
                                str22 = str35;
                                str23 = str34;
                                str24 = str40;
                                obj5 = obj7;
                            }
                            break;
                        default:
                            str20 = str37;
                            str21 = str36;
                            str22 = str35;
                            str23 = str34;
                            str24 = str40;
                            obj5 = obj7;
                            break;
                    }
                    switch (b13) {
                        case 0:
                            obj6 = obj5;
                            iVar = new s.i();
                            break;
                        case 1:
                            obj6 = obj5;
                            iVar = new s.j();
                            break;
                        case 2:
                            obj6 = obj5;
                            iVar = new s.m();
                            break;
                        case 3:
                            obj6 = obj5;
                            iVar = new s.n();
                            break;
                        case 4:
                            obj6 = obj5;
                            iVar = new s.o();
                            break;
                        case 5:
                            s.g gVar2 = new s.g();
                            obj6 = obj5;
                            gVar2.f1120f = false;
                            iVar = gVar2;
                            break;
                        case 6:
                            kVar = new s.k();
                            obj6 = obj5;
                            iVar = kVar;
                            break;
                        case 7:
                            kVar = new s.l();
                            obj6 = obj5;
                            iVar = kVar;
                            break;
                        case 8:
                            kVar = new s.a();
                            obj6 = obj5;
                            iVar = kVar;
                            break;
                        case 9:
                            kVar = new s.e();
                            obj6 = obj5;
                            iVar = kVar;
                            break;
                        case 10:
                            kVar = new s.f();
                            obj6 = obj5;
                            iVar = kVar;
                            break;
                        case 11:
                            kVar = new s.h();
                            obj6 = obj5;
                            iVar = kVar;
                            break;
                        case 12:
                            kVar = new s.c();
                            obj6 = obj5;
                            iVar = kVar;
                            break;
                        case JSONToken.RBRACE /* 13 */:
                            kVar = new s.d();
                            obj6 = obj5;
                            iVar = kVar;
                            break;
                        case JSONToken.LBRACKET /* 14 */:
                            kVar = new s.a();
                            obj6 = obj5;
                            iVar = kVar;
                            break;
                        case 15:
                            kVar = new s.a();
                            obj6 = obj5;
                            iVar = kVar;
                            break;
                        default:
                            obj6 = obj5;
                            iVar = null;
                            break;
                    }
                    if (iVar == null) {
                        iVar.f1117e = next;
                        oVar2.f1054w.put(next, iVar);
                    }
                    it2 = it3;
                    str34 = str23;
                    str35 = str22;
                    str36 = str21;
                    str40 = str24;
                    map4 = map4;
                    hashSet7 = hashSet3;
                    obj7 = obj6;
                    qVar11 = qVar5;
                    str39 = str19;
                    str37 = str20;
                    qVar9 = qVar4;
                }
                if (iVar == null) {
                    iVar.f1117e = next;
                    oVar2.f1054w.put(next, iVar);
                }
                it2 = it3;
                str34 = str23;
                str35 = str22;
                str36 = str21;
                str40 = str24;
                map4 = map4;
                hashSet7 = hashSet3;
                obj7 = obj6;
                qVar11 = qVar5;
                str39 = str19;
                str37 = str20;
                qVar9 = qVar4;
            }
            qVar = qVar9;
            hashSet = hashSet7;
            qVar2 = qVar11;
            str2 = str39;
            str3 = str37;
            obj = obj7;
            str4 = str36;
            str5 = str35;
            str6 = str34;
            str7 = str40;
            HashMap<String, Integer> map6 = map4;
            if (arrayList2 != null) {
                Iterator<c> it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    c next2 = it4.next();
                    if (next2 instanceof d) {
                        HashMap<String, s> map7 = oVar2.f1054w;
                        d dVar = (d) next2;
                        dVar.getClass();
                        for (String str45 : map7.keySet()) {
                            Iterator<c> it5 = it4;
                            HashMap<String, s> map8 = map7;
                            s sVar = map7.get(str45);
                            if (!str45.startsWith(str38)) {
                                str18 = str38;
                                switch (str45.hashCode()) {
                                    case -1249320806:
                                        obj4 = obj;
                                        b12 = str45.equals(obj4) ? (byte) 0 : (byte) -1;
                                        break;
                                    case -1249320805:
                                        if (str45.equals(str4)) {
                                            obj4 = obj;
                                            b12 = 1;
                                        } else {
                                            obj4 = obj;
                                        }
                                        break;
                                    case -1225497657:
                                        if (str45.equals(str5)) {
                                            obj4 = obj;
                                            b12 = 2;
                                        } else {
                                            obj4 = obj;
                                        }
                                        break;
                                    case -1225497656:
                                        if (str45.equals(str6)) {
                                            obj4 = obj;
                                            b12 = 3;
                                        } else {
                                            obj4 = obj;
                                        }
                                        break;
                                    case -1225497655:
                                        if (str45.equals(str3)) {
                                            obj4 = obj;
                                            b12 = 4;
                                        } else {
                                            obj4 = obj;
                                        }
                                        break;
                                    case -1001078227:
                                        if (str45.equals("progress")) {
                                            obj4 = obj;
                                            b12 = 5;
                                        } else {
                                            obj4 = obj;
                                        }
                                        break;
                                    case -908189618:
                                        if (str45.equals("scaleX")) {
                                            obj4 = obj;
                                            b12 = 6;
                                        } else {
                                            obj4 = obj;
                                        }
                                        break;
                                    case -908189617:
                                        if (str45.equals("scaleY")) {
                                            obj4 = obj;
                                            b12 = 7;
                                        } else {
                                            obj4 = obj;
                                        }
                                        break;
                                    case -760884510:
                                        if (str45.equals("transformPivotX")) {
                                            obj4 = obj;
                                            b12 = 8;
                                        } else {
                                            obj4 = obj;
                                        }
                                        break;
                                    case -760884509:
                                        if (str45.equals("transformPivotY")) {
                                            b12 = 9;
                                            obj4 = obj;
                                        } else {
                                            obj4 = obj;
                                        }
                                        break;
                                    case -40300674:
                                        if (str45.equals("rotation")) {
                                            b12 = 10;
                                            obj4 = obj;
                                        } else {
                                            obj4 = obj;
                                        }
                                        break;
                                    case -4379043:
                                        if (str45.equals("elevation")) {
                                            b12 = 11;
                                            obj4 = obj;
                                        } else {
                                            obj4 = obj;
                                        }
                                        break;
                                    case 37232917:
                                        if (str45.equals("transitionPathRotate")) {
                                            b12 = 12;
                                            obj4 = obj;
                                        } else {
                                            obj4 = obj;
                                        }
                                        break;
                                    case 92909918:
                                        if (str45.equals("alpha")) {
                                            b12 = 13;
                                            obj4 = obj;
                                        } else {
                                            obj4 = obj;
                                        }
                                        break;
                                    default:
                                        obj4 = obj;
                                        break;
                                }
                                switch (b12) {
                                    case 0:
                                        obj = obj4;
                                        if (!Float.isNaN(dVar.f915i)) {
                                            sVar.b(dVar.f915i, dVar.f907a);
                                        }
                                        break;
                                    case 1:
                                        obj = obj4;
                                        if (!Float.isNaN(dVar.f916j)) {
                                            sVar.b(dVar.f916j, dVar.f907a);
                                        }
                                        break;
                                    case 2:
                                        obj = obj4;
                                        if (!Float.isNaN(dVar.f922p)) {
                                            sVar.b(dVar.f922p, dVar.f907a);
                                        }
                                        break;
                                    case 3:
                                        obj = obj4;
                                        if (!Float.isNaN(dVar.f923q)) {
                                            sVar.b(dVar.f923q, dVar.f907a);
                                        }
                                        break;
                                    case 4:
                                        obj = obj4;
                                        if (!Float.isNaN(dVar.f924r)) {
                                            sVar.b(dVar.f924r, dVar.f907a);
                                        }
                                        break;
                                    case 5:
                                        obj = obj4;
                                        if (!Float.isNaN(dVar.f925s)) {
                                            sVar.b(dVar.f925s, dVar.f907a);
                                        }
                                        break;
                                    case 6:
                                        obj = obj4;
                                        if (!Float.isNaN(dVar.f920n)) {
                                            sVar.b(dVar.f920n, dVar.f907a);
                                        }
                                        break;
                                    case 7:
                                        obj = obj4;
                                        if (!Float.isNaN(dVar.f921o)) {
                                            sVar.b(dVar.f921o, dVar.f907a);
                                        }
                                        break;
                                    case 8:
                                        obj = obj4;
                                        if (!Float.isNaN(dVar.f915i)) {
                                            sVar.b(dVar.f917k, dVar.f907a);
                                        }
                                        break;
                                    case 9:
                                        obj = obj4;
                                        if (!Float.isNaN(dVar.f916j)) {
                                            sVar.b(dVar.f918l, dVar.f907a);
                                        }
                                        break;
                                    case 10:
                                        obj = obj4;
                                        if (!Float.isNaN(dVar.f914h)) {
                                            sVar.b(dVar.f914h, dVar.f907a);
                                        }
                                        break;
                                    case 11:
                                        obj = obj4;
                                        if (!Float.isNaN(dVar.f913g)) {
                                            sVar.b(dVar.f913g, dVar.f907a);
                                        }
                                        break;
                                    case 12:
                                        obj = obj4;
                                        if (!Float.isNaN(dVar.f919m)) {
                                            sVar.b(dVar.f919m, dVar.f907a);
                                        }
                                        break;
                                    case JSONToken.RBRACE /* 13 */:
                                        if (!Float.isNaN(dVar.f912f)) {
                                            obj = obj4;
                                            sVar.b(dVar.f912f, dVar.f907a);
                                            break;
                                        }
                                    default:
                                        obj = obj4;
                                        break;
                                }
                            } else {
                                str18 = str38;
                                ConstraintAttribute constraintAttribute3 = dVar.f910d.get(str45.substring(7));
                                if (constraintAttribute3 != null) {
                                    ((s.b) sVar).f1118f.append(dVar.f907a, constraintAttribute3);
                                }
                            }
                            it4 = it5;
                            str38 = str18;
                            map7 = map8;
                        }
                    }
                    it4 = it4;
                    str38 = str38;
                }
            }
            str8 = str38;
            nVar.a(0, oVar2.f1054w);
            nVar2.a(100, oVar2.f1054w);
            Iterator<String> it6 = oVar2.f1054w.keySet().iterator();
            while (it6.hasNext()) {
                String next3 = it6.next();
                HashMap<String, Integer> map9 = map6;
                Iterator<String> it7 = it6;
                oVar2.f1054w.get(next3).d(map9.containsKey(next3) ? map9.get(next3).intValue() : 0);
                it6 = it7;
                map6 = map9;
            }
            map4 = map6;
        }
        if (hashSet11.isEmpty()) {
            oVar = oVar2;
            str9 = str4;
            obj2 = obj;
        } else {
            if (oVar2.f1053v == null) {
                oVar2.f1053v = new HashMap<>();
            }
            Iterator<String> it8 = hashSet11.iterator();
            while (it8.hasNext()) {
                String next4 = it8.next();
                if (!oVar2.f1053v.containsKey(next4)) {
                    String str46 = str2;
                    if (!next4.startsWith(str46)) {
                        it = it8;
                        str2 = str46;
                        map = map4;
                        String str47 = str4;
                        str7 = str7;
                        switch (next4.hashCode()) {
                            case -1249320806:
                                obj = obj;
                                str16 = str47;
                                b11 = next4.equals(obj) ? (byte) 0 : (byte) -1;
                                break;
                            case -1249320805:
                                str16 = str47;
                                if (next4.equals(str16)) {
                                    obj = obj;
                                    b11 = 1;
                                } else {
                                    obj = obj;
                                }
                                break;
                            case -1225497657:
                                if (next4.equals(str5)) {
                                    obj = obj;
                                    str16 = str47;
                                    b11 = 2;
                                } else {
                                    obj = obj;
                                    str16 = str47;
                                }
                                break;
                            case -1225497656:
                                if (next4.equals(str6)) {
                                    obj = obj;
                                    str16 = str47;
                                    b11 = 3;
                                } else {
                                    obj = obj;
                                    str16 = str47;
                                }
                                break;
                            case -1225497655:
                                if (next4.equals(str3)) {
                                    obj = obj;
                                    str16 = str47;
                                    b11 = 4;
                                } else {
                                    obj = obj;
                                    str16 = str47;
                                }
                                break;
                            case -1001078227:
                                if (next4.equals("progress")) {
                                    obj = obj;
                                    str16 = str47;
                                    b11 = 5;
                                } else {
                                    obj = obj;
                                    str16 = str47;
                                }
                                break;
                            case -908189618:
                                if (next4.equals("scaleX")) {
                                    obj = obj;
                                    str16 = str47;
                                    b11 = 6;
                                } else {
                                    obj = obj;
                                    str16 = str47;
                                }
                                break;
                            case -908189617:
                                if (next4.equals("scaleY")) {
                                    obj = obj;
                                    str16 = str47;
                                    b11 = 7;
                                } else {
                                    obj = obj;
                                    str16 = str47;
                                }
                                break;
                            case -40300674:
                                if (next4.equals("rotation")) {
                                    obj = obj;
                                    str16 = str47;
                                    b11 = 8;
                                } else {
                                    obj = obj;
                                    str16 = str47;
                                }
                                break;
                            case -4379043:
                                if (next4.equals("elevation")) {
                                    obj = obj;
                                    str16 = str47;
                                    b11 = 9;
                                } else {
                                    obj = obj;
                                    str16 = str47;
                                }
                                break;
                            case 37232917:
                                if (next4.equals("transitionPathRotate")) {
                                    obj = obj;
                                    str16 = str47;
                                    b11 = 10;
                                } else {
                                    obj = obj;
                                    str16 = str47;
                                }
                                break;
                            case 92909918:
                                if (next4.equals("alpha")) {
                                    obj = obj;
                                    str16 = str47;
                                    b11 = 11;
                                } else {
                                    obj = obj;
                                    str16 = str47;
                                }
                                break;
                            default:
                                obj = obj;
                                str16 = str47;
                                break;
                        }
                        switch (b11) {
                            case 0:
                                gVar = new t.g();
                                str17 = str16;
                                gVar.f1129i = j10;
                                tVar = gVar;
                                break;
                            case 1:
                                gVar = new t.h();
                                str17 = str16;
                                gVar.f1129i = j10;
                                tVar = gVar;
                                break;
                            case 2:
                                gVar = new t.k();
                                str17 = str16;
                                gVar.f1129i = j10;
                                tVar = gVar;
                                break;
                            case 3:
                                gVar = new t.l();
                                str17 = str16;
                                gVar.f1129i = j10;
                                tVar = gVar;
                                break;
                            case 4:
                                gVar = new t.m();
                                str17 = str16;
                                gVar.f1129i = j10;
                                tVar = gVar;
                                break;
                            case 5:
                                t.e eVar = new t.e();
                                eVar.f1136k = false;
                                gVar = eVar;
                                str17 = str16;
                                gVar.f1129i = j10;
                                tVar = gVar;
                                break;
                            case 6:
                                gVar = new t.i();
                                str17 = str16;
                                gVar.f1129i = j10;
                                tVar = gVar;
                                break;
                            case 7:
                                gVar = new t.j();
                                str17 = str16;
                                gVar.f1129i = j10;
                                tVar = gVar;
                                break;
                            case 8:
                                gVar = new t.f();
                                str17 = str16;
                                gVar.f1129i = j10;
                                tVar = gVar;
                                break;
                            case 9:
                                gVar = new t.c();
                                str17 = str16;
                                gVar.f1129i = j10;
                                tVar = gVar;
                                break;
                            case 10:
                                gVar = new t.d();
                                str17 = str16;
                                gVar.f1129i = j10;
                                tVar = gVar;
                                break;
                            case 11:
                                gVar = new t.a();
                                str17 = str16;
                                gVar.f1129i = j10;
                                tVar = gVar;
                                break;
                            default:
                                str17 = str16;
                                tVar = null;
                                break;
                        }
                    } else {
                        it = it8;
                        SparseArray<ConstraintAttribute> sparseArray2 = new SparseArray<>();
                        str2 = str46;
                        str7 = str7;
                        map = map4;
                        String str48 = next4.split(str7)[1];
                        for (c cVar3 : arrayList2) {
                            String str49 = str4;
                            HashMap<String, ConstraintAttribute> map10 = cVar3.f910d;
                            if (map10 != null && (constraintAttribute = map10.get(str48)) != null) {
                                sparseArray2.append(cVar3.f907a, constraintAttribute);
                            }
                            str4 = str49;
                        }
                        str17 = str4;
                        t.b bVar3 = new t.b();
                        bVar3.f1133m = new SparseArray<>();
                        bVar3.f1131k = next4.split(str7)[1];
                        bVar3.f1132l = sparseArray2;
                        obj = obj;
                        tVar = bVar3;
                    }
                    if (tVar == null) {
                        oVar2 = this;
                    } else {
                        tVar.f1126f = next4;
                        this.f1053v.put(next4, tVar);
                        oVar2 = this;
                    }
                    map4 = map;
                    str4 = str17;
                    it8 = it;
                }
            }
            oVar = oVar2;
            HashMap<String, Integer> map11 = map4;
            str9 = str4;
            obj2 = obj;
            if (arrayList2 != null) {
                for (c cVar4 : arrayList2) {
                    if (cVar4 instanceof l) {
                        ((l) cVar4).d(oVar.f1053v);
                    }
                }
            }
            Iterator<String> it9 = oVar.f1053v.keySet().iterator();
            while (it9.hasNext()) {
                String next5 = it9.next();
                HashMap<String, Integer> map12 = map11;
                Iterator<String> it10 = it9;
                oVar.f1053v.get(next5).e(map12.containsKey(next5) ? map12.get(next5).intValue() : 0);
                it9 = it10;
                map11 = map12;
            }
        }
        int size = arrayList3.size();
        int i18 = size + 2;
        q[] qVarArr2 = new q[i18];
        qVarArr2[0] = qVar2;
        qVarArr2[size + 1] = qVar;
        if (arrayList3.size() > 0) {
            qVarArr = qVarArr2;
            if (oVar.f1034c == -1) {
                oVar.f1034c = 0;
            }
        } else {
            qVarArr = qVarArr2;
        }
        Iterator<q> it11 = arrayList3.iterator();
        int i19 = 1;
        while (it11.hasNext()) {
            qVarArr[i19] = it11.next();
            i19++;
        }
        HashSet hashSet13 = new HashSet();
        Iterator<String> it12 = qVar.f1069k.keySet().iterator();
        while (it12.hasNext()) {
            String next6 = it12.next();
            Object obj8 = obj2;
            Iterator<String> it13 = it12;
            q qVar13 = qVar2;
            if (qVar13.f1069k.containsKey(next6)) {
                qVar3 = qVar13;
                hashSet2 = hashSet;
                if (!hashSet2.contains(str2 + next6)) {
                    hashSet13.add(next6);
                }
            } else {
                qVar3 = qVar13;
                hashSet2 = hashSet;
            }
            hashSet = hashSet2;
            qVar2 = qVar3;
            obj2 = obj8;
            it12 = it13;
        }
        Object obj9 = obj2;
        String[] strArr = (String[]) hashSet13.toArray(new String[0]);
        oVar.f1047p = strArr;
        oVar.f1048q = new int[strArr.length];
        int i20 = 0;
        while (true) {
            String[] strArr2 = oVar.f1047p;
            if (i20 < strArr2.length) {
                String str50 = strArr2[i20];
                oVar.f1048q[i20] = 0;
                for (int i21 = 0; i21 < i18; i21++) {
                    if (qVarArr[i21].f1069k.containsKey(str50)) {
                        int[] iArr = oVar.f1048q;
                        iArr[i20] = qVarArr[i21].f1069k.get(str50).d() + iArr[i20];
                        i20++;
                    }
                }
                i20++;
            } else {
                boolean z10 = qVarArr[0].f1068j != -1;
                int length = 18 + strArr2.length;
                boolean[] zArr = new boolean[length];
                int i22 = 1;
                while (i22 < i18) {
                    boolean z11 = z10;
                    q qVar14 = qVarArr[i22];
                    boolean[] zArr2 = zArr;
                    q qVar15 = qVarArr[i22 - 1];
                    qVar14.getClass();
                    zArr2[0] = zArr2[0] | q.b(qVar14.f1062d, qVar15.f1062d);
                    zArr2[1] = zArr2[1] | q.b(qVar14.f1063e, qVar15.f1063e) | z11;
                    zArr2[2] = zArr2[2] | q.b(qVar14.f1064f, qVar15.f1064f) | z11;
                    zArr2[3] = zArr2[3] | q.b(qVar14.f1065g, qVar15.f1065g);
                    zArr2[4] = q.b(qVar14.f1066h, qVar15.f1066h) | zArr2[4];
                    i22++;
                    z10 = z11;
                    zArr = zArr2;
                    str5 = str5;
                }
                boolean[] zArr3 = zArr;
                String str51 = str5;
                int i23 = 0;
                for (int i24 = 1; i24 < length; i24++) {
                    if (zArr3[i24]) {
                        i23++;
                    }
                }
                oVar.f1044m = new int[i23];
                oVar.f1045n = new double[i23];
                oVar.f1046o = new double[i23];
                int i25 = 0;
                for (int i26 = 1; i26 < length; i26++) {
                    if (zArr3[i26]) {
                        oVar.f1044m[i25] = i26;
                        i25++;
                    }
                }
                int[] iArr2 = {i18, oVar.f1044m.length};
                Class cls = Double.TYPE;
                double[][] dArr = (double[][]) Array.newInstance((Class<?>) cls, iArr2);
                double[] dArr2 = new double[i18];
                int i27 = 0;
                while (i27 < i18) {
                    q qVar16 = qVarArr[i27];
                    double[] dArr3 = dArr[i27];
                    int i28 = i27;
                    String str52 = str6;
                    float[] fArr = {qVar16.f1062d, qVar16.f1063e, qVar16.f1064f, qVar16.f1065g, qVar16.f1066h, qVar16.f1067i};
                    int i29 = 0;
                    int i30 = 0;
                    for (int[] iArr3 = oVar.f1044m; i29 < iArr3.length; iArr3 = iArr3) {
                        int i31 = iArr3[i29];
                        int i32 = i29;
                        if (i31 < 6) {
                            dArr3[i30] = fArr[i31];
                            i30++;
                        }
                        i29 = i32 + 1;
                    }
                    dArr2[i28] = qVarArr[i28].f1061c;
                    i27 = i28 + 1;
                    str6 = str52;
                }
                String str53 = str6;
                int i33 = 0;
                while (true) {
                    int[] iArr4 = oVar.f1044m;
                    if (i33 < iArr4.length) {
                        if (iArr4[i33] < 6) {
                            i12 = i33;
                            String strB = a0.b(new StringBuilder(), q.f1058o[oVar.f1044m[i33]], " [");
                            for (int i34 = 0; i34 < i18; i34++) {
                                StringBuilder sbA = m0.b.a(strB);
                                sbA.append(dArr[i34][i12]);
                                strB = sbA.toString();
                            }
                        } else {
                            i12 = i33;
                        }
                        i33 = i12 + 1;
                    } else {
                        oVar.f1039h = new j1.b[oVar.f1047p.length + 1];
                        int i35 = 0;
                        while (true) {
                            String[] strArr3 = oVar.f1047p;
                            if (i35 >= strArr3.length) {
                                String str54 = str3;
                                String str55 = str29;
                                String str56 = str30;
                                String str57 = str32;
                                oVar.f1039h[0] = j1.b.a(oVar.f1034c, dArr2, dArr);
                                if (qVarArr[0].f1068j != -1) {
                                    int[] iArr5 = new int[i18];
                                    double[] dArr4 = new double[i18];
                                    double[][] dArr5 = (double[][]) Array.newInstance((Class<?>) cls, i18, 2);
                                    for (int i36 = 0; i36 < i18; i36++) {
                                        q qVar17 = qVarArr[i36];
                                        iArr5[i36] = qVar17.f1068j;
                                        dArr4[i36] = qVar17.f1061c;
                                        double[] dArr6 = dArr5[i36];
                                        dArr6[0] = qVar17.f1063e;
                                        dArr6[1] = qVar17.f1064f;
                                    }
                                    oVar.f1040i = new j1.a(iArr5, dArr4, dArr5);
                                }
                                oVar.f1055x = new HashMap<>();
                                if (arrayList2 != null) {
                                    Iterator<String> it14 = hashSet12.iterator();
                                    float fC = Float.NaN;
                                    while (it14.hasNext()) {
                                        String next7 = it14.next();
                                        str8 = str8;
                                        if (next7.startsWith(str8)) {
                                            it14 = it14;
                                            bVar = new h.b();
                                            str10 = str54;
                                            str11 = str57;
                                            str12 = str51;
                                            str55 = str55;
                                            str13 = str9;
                                            str14 = str56;
                                            str15 = str53;
                                        } else {
                                            switch (next7.hashCode()) {
                                                case -1249320806:
                                                    it14 = it14;
                                                    str10 = str54;
                                                    str11 = str57;
                                                    str12 = str51;
                                                    obj3 = obj9;
                                                    str55 = str55;
                                                    str13 = str9;
                                                    str14 = str56;
                                                    str15 = str53;
                                                    if (next7.equals(obj3)) {
                                                        b10 = 0;
                                                    } else {
                                                        b10 = -1;
                                                    }
                                                    break;
                                                case -1249320805:
                                                    str10 = str54;
                                                    str11 = str57;
                                                    str12 = str51;
                                                    str55 = str55;
                                                    str13 = str9;
                                                    str14 = str56;
                                                    str15 = str53;
                                                    it14 = it14;
                                                    obj3 = obj9;
                                                    if (next7.equals(str13)) {
                                                        b10 = 1;
                                                    } else {
                                                        b10 = -1;
                                                    }
                                                    break;
                                                case -1225497657:
                                                    str10 = str54;
                                                    str11 = str57;
                                                    str12 = str51;
                                                    str55 = str55;
                                                    str14 = str56;
                                                    str15 = str53;
                                                    it14 = it14;
                                                    obj3 = obj9;
                                                    str13 = str9;
                                                    if (next7.equals(str12)) {
                                                        b10 = 2;
                                                    } else {
                                                        b10 = -1;
                                                    }
                                                    break;
                                                case -1225497656:
                                                    str10 = str54;
                                                    str11 = str57;
                                                    str55 = str55;
                                                    str14 = str56;
                                                    str15 = str53;
                                                    it14 = it14;
                                                    if (next7.equals(str15)) {
                                                        str12 = str51;
                                                        obj3 = obj9;
                                                        str13 = str9;
                                                        b10 = 3;
                                                    } else {
                                                        str12 = str51;
                                                        obj3 = obj9;
                                                        str13 = str9;
                                                        b10 = -1;
                                                    }
                                                    break;
                                                case -1225497655:
                                                    str10 = str54;
                                                    str11 = str57;
                                                    str55 = str55;
                                                    str14 = str56;
                                                    it14 = it14;
                                                    str12 = str51;
                                                    obj3 = obj9;
                                                    str13 = str9;
                                                    if (next7.equals(str10)) {
                                                        str15 = str53;
                                                        b10 = 4;
                                                    } else {
                                                        str15 = str53;
                                                        b10 = -1;
                                                    }
                                                    break;
                                                case -1001078227:
                                                    str11 = str57;
                                                    str55 = str55;
                                                    str14 = str56;
                                                    it14 = it14;
                                                    if (next7.equals(str11)) {
                                                        str10 = str54;
                                                        str12 = str51;
                                                        obj3 = obj9;
                                                        str13 = str9;
                                                        str15 = str53;
                                                        b10 = 5;
                                                    } else {
                                                        str10 = str54;
                                                        str12 = str51;
                                                        obj3 = obj9;
                                                        str13 = str9;
                                                        str15 = str53;
                                                        b10 = -1;
                                                    }
                                                    break;
                                                case -908189618:
                                                    str55 = str55;
                                                    str14 = str56;
                                                    it14 = it14;
                                                    str10 = str54;
                                                    if (next7.equals(str14)) {
                                                        str11 = str57;
                                                        str12 = str51;
                                                        obj3 = obj9;
                                                        str13 = str9;
                                                        str15 = str53;
                                                        b10 = 6;
                                                    } else {
                                                        str11 = str57;
                                                        str12 = str51;
                                                        obj3 = obj9;
                                                        str13 = str9;
                                                        str15 = str53;
                                                        b10 = -1;
                                                    }
                                                    break;
                                                case -908189617:
                                                    str55 = str55;
                                                    it14 = it14;
                                                    str10 = str54;
                                                    str11 = str57;
                                                    str12 = str51;
                                                    obj3 = obj9;
                                                    str13 = str9;
                                                    if (next7.equals(str55)) {
                                                        str14 = str56;
                                                        str15 = str53;
                                                        b10 = 7;
                                                    } else {
                                                        str14 = str56;
                                                        str15 = str53;
                                                        b10 = -1;
                                                    }
                                                    break;
                                                case -797520672:
                                                    if (next7.equals("waveVariesBy")) {
                                                        it14 = it14;
                                                        str10 = str54;
                                                        str11 = str57;
                                                        str12 = str51;
                                                        obj3 = obj9;
                                                        str55 = str55;
                                                        str13 = str9;
                                                        str14 = str56;
                                                        str15 = str53;
                                                        b10 = 8;
                                                    } else {
                                                        it14 = it14;
                                                        str10 = str54;
                                                        str11 = str57;
                                                        str12 = str51;
                                                        obj3 = obj9;
                                                        str55 = str55;
                                                        str13 = str9;
                                                        str14 = str56;
                                                        str15 = str53;
                                                        b10 = -1;
                                                    }
                                                    break;
                                                case -40300674:
                                                    if (next7.equals("rotation")) {
                                                        it14 = it14;
                                                        str10 = str54;
                                                        str11 = str57;
                                                        str12 = str51;
                                                        obj3 = obj9;
                                                        str55 = str55;
                                                        str13 = str9;
                                                        str14 = str56;
                                                        str15 = str53;
                                                        b10 = 9;
                                                    } else {
                                                        it14 = it14;
                                                        str10 = str54;
                                                        str11 = str57;
                                                        str12 = str51;
                                                        obj3 = obj9;
                                                        str55 = str55;
                                                        str13 = str9;
                                                        str14 = str56;
                                                        str15 = str53;
                                                        b10 = -1;
                                                    }
                                                    break;
                                                case -4379043:
                                                    if (next7.equals("elevation")) {
                                                        it14 = it14;
                                                        str10 = str54;
                                                        str11 = str57;
                                                        str12 = str51;
                                                        obj3 = obj9;
                                                        str55 = str55;
                                                        str13 = str9;
                                                        str14 = str56;
                                                        str15 = str53;
                                                        b10 = 10;
                                                    } else {
                                                        it14 = it14;
                                                        str10 = str54;
                                                        str11 = str57;
                                                        str12 = str51;
                                                        obj3 = obj9;
                                                        str55 = str55;
                                                        str13 = str9;
                                                        str14 = str56;
                                                        str15 = str53;
                                                        b10 = -1;
                                                    }
                                                    break;
                                                case 37232917:
                                                    if (next7.equals("transitionPathRotate")) {
                                                        it14 = it14;
                                                        str10 = str54;
                                                        str11 = str57;
                                                        str12 = str51;
                                                        obj3 = obj9;
                                                        str55 = str55;
                                                        str13 = str9;
                                                        str14 = str56;
                                                        str15 = str53;
                                                        b10 = 11;
                                                    } else {
                                                        it14 = it14;
                                                        str10 = str54;
                                                        str11 = str57;
                                                        str12 = str51;
                                                        obj3 = obj9;
                                                        str55 = str55;
                                                        str13 = str9;
                                                        str14 = str56;
                                                        str15 = str53;
                                                        b10 = -1;
                                                    }
                                                    break;
                                                case 92909918:
                                                    if (next7.equals("alpha")) {
                                                        it14 = it14;
                                                        str10 = str54;
                                                        str11 = str57;
                                                        str12 = str51;
                                                        obj3 = obj9;
                                                        str55 = str55;
                                                        str13 = str9;
                                                        str14 = str56;
                                                        str15 = str53;
                                                        b10 = 12;
                                                    } else {
                                                        it14 = it14;
                                                        str10 = str54;
                                                        str11 = str57;
                                                        str12 = str51;
                                                        obj3 = obj9;
                                                        str55 = str55;
                                                        str13 = str9;
                                                        str14 = str56;
                                                        str15 = str53;
                                                        b10 = -1;
                                                    }
                                                    break;
                                                case 156108012:
                                                    if (next7.equals("waveOffset")) {
                                                        it14 = it14;
                                                        str10 = str54;
                                                        str11 = str57;
                                                        str12 = str51;
                                                        obj3 = obj9;
                                                        str55 = str55;
                                                        str13 = str9;
                                                        str14 = str56;
                                                        str15 = str53;
                                                        b10 = 13;
                                                    } else {
                                                        it14 = it14;
                                                        str10 = str54;
                                                        str11 = str57;
                                                        str12 = str51;
                                                        obj3 = obj9;
                                                        str55 = str55;
                                                        str13 = str9;
                                                        str14 = str56;
                                                        str15 = str53;
                                                        b10 = -1;
                                                    }
                                                    break;
                                                default:
                                                    it14 = it14;
                                                    str10 = str54;
                                                    str11 = str57;
                                                    str12 = str51;
                                                    obj3 = obj9;
                                                    str55 = str55;
                                                    str13 = str9;
                                                    str14 = str56;
                                                    str15 = str53;
                                                    b10 = -1;
                                                    break;
                                            }
                                            switch (b10) {
                                                case 0:
                                                    obj9 = obj3;
                                                    str8 = str8;
                                                    c0009h = new h.C0009h();
                                                    break;
                                                case 1:
                                                    obj9 = obj3;
                                                    str8 = str8;
                                                    c0009h = new h.i();
                                                    break;
                                                case 2:
                                                    obj9 = obj3;
                                                    str8 = str8;
                                                    c0009h = new h.l();
                                                    break;
                                                case 3:
                                                    obj9 = obj3;
                                                    str8 = str8;
                                                    c0009h = new h.m();
                                                    break;
                                                case 4:
                                                    obj9 = obj3;
                                                    str8 = str8;
                                                    c0009h = new h.n();
                                                    break;
                                                case 5:
                                                    obj9 = obj3;
                                                    h.f fVar = new h.f();
                                                    str8 = str8;
                                                    fVar.f961g = false;
                                                    c0009h = fVar;
                                                    break;
                                                case 6:
                                                    jVar = new h.j();
                                                    obj9 = obj3;
                                                    bVar = jVar;
                                                    break;
                                                case 7:
                                                    jVar = new h.k();
                                                    obj9 = obj3;
                                                    bVar = jVar;
                                                    break;
                                                case 8:
                                                    jVar = new h.a();
                                                    obj9 = obj3;
                                                    bVar = jVar;
                                                    break;
                                                case 9:
                                                    jVar = new h.g();
                                                    obj9 = obj3;
                                                    bVar = jVar;
                                                    break;
                                                case 10:
                                                    jVar = new h.d();
                                                    obj9 = obj3;
                                                    bVar = jVar;
                                                    break;
                                                case 11:
                                                    jVar = new h.e();
                                                    obj9 = obj3;
                                                    bVar = jVar;
                                                    break;
                                                case 12:
                                                    jVar = new h.a();
                                                    obj9 = obj3;
                                                    bVar = jVar;
                                                    break;
                                                case JSONToken.RBRACE /* 13 */:
                                                    jVar = new h.a();
                                                    obj9 = obj3;
                                                    bVar = jVar;
                                                    break;
                                                default:
                                                    obj9 = obj3;
                                                    bVar = null;
                                                    break;
                                            }
                                            if (c0009h != null) {
                                                if (c0009h.f950e == 1 && Float.isNaN(fC)) {
                                                    fC = oVar.c();
                                                }
                                                c0009h.f948c = next7;
                                                oVar.f1055x.put(next7, c0009h);
                                            }
                                            str56 = str14;
                                            str57 = str11;
                                            str54 = str10;
                                            str53 = str15;
                                            str51 = str12;
                                            str9 = str13;
                                        }
                                        c0009h = bVar;
                                        if (c0009h != null) {
                                            if (c0009h.f950e == 1) {
                                                fC = oVar.c();
                                            }
                                            c0009h.f948c = next7;
                                            oVar.f1055x.put(next7, c0009h);
                                        }
                                        str56 = str14;
                                        str57 = str11;
                                        str54 = str10;
                                        str53 = str15;
                                        str51 = str12;
                                        str9 = str13;
                                    }
                                    for (c cVar5 : arrayList2) {
                                        if (cVar5 instanceof f) {
                                            ((f) cVar5).d(oVar.f1055x);
                                        }
                                    }
                                    Iterator<h> it15 = oVar.f1055x.values().iterator();
                                    while (it15.hasNext()) {
                                        it15.next().d();
                                    }
                                    return;
                                }
                                return;
                            }
                            String str58 = strArr3[i35];
                            String str59 = str3;
                            int i37 = i35;
                            String str60 = str32;
                            double[] dArr7 = null;
                            double[][] dArr8 = null;
                            int i38 = 0;
                            int i39 = 0;
                            while (i39 < i18) {
                                int i40 = i39;
                                if (qVarArr[i40].f1069k.containsKey(str58)) {
                                    if (dArr8 == null) {
                                        dArr8 = (double[][]) Array.newInstance((Class<?>) cls, i18, qVarArr[i40].f1069k.get(str58).d());
                                        dArr7 = new double[i18];
                                    }
                                    q qVar18 = qVarArr[i40];
                                    double[] dArr9 = dArr7;
                                    dArr9[i38] = qVar18.f1061c;
                                    double[] dArr10 = dArr8[i38];
                                    ConstraintAttribute constraintAttribute4 = qVar18.f1069k.get(str58);
                                    if (constraintAttribute4.d() == 1) {
                                        dArr10[0] = constraintAttribute4.b();
                                    } else {
                                        int iD = constraintAttribute4.d();
                                        float[] fArr2 = new float[iD];
                                        constraintAttribute4.c(fArr2);
                                        int i41 = 0;
                                        int i42 = 0;
                                        while (i41 < iD) {
                                            double[] dArr11 = dArr10;
                                            dArr11[i42] = fArr2[i41];
                                            i41++;
                                            dArr10 = dArr11;
                                            iD = iD;
                                            i42++;
                                        }
                                    }
                                    i38++;
                                    dArr7 = dArr9;
                                }
                                i39 = i40 + 1;
                                str29 = str29;
                                str30 = str30;
                            }
                            String str61 = str30;
                            int i43 = i37 + 1;
                            oVar.f1039h[i43] = j1.b.a(oVar.f1034c, Arrays.copyOf(dArr7, i38), (double[][]) Arrays.copyOf(dArr8, i38));
                            i35 = i43;
                            str3 = str59;
                            str32 = str60;
                            str29 = str29;
                            str30 = str61;
                        }
                    }
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(" start: x: ");
        q qVar = this.f1035d;
        sb2.append(qVar.f1063e);
        sb2.append(" y: ");
        sb2.append(qVar.f1064f);
        sb2.append(" end: x: ");
        q qVar2 = this.f1036e;
        sb2.append(qVar2.f1063e);
        sb2.append(" y: ");
        sb2.append(qVar2.f1064f);
        return sb2.toString();
    }
}
