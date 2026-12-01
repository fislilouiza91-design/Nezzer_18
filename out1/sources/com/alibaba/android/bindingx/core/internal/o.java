package com.alibaba.android.bindingx.core.internal;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o implements SensorEventListener {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static o f9096p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Object f9097q = new Object();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final HashSet f9098r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final HashSet f9099s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final HashSet f9100t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HandlerThread f9101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Handler f9102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f9103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f9104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f9105e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float[] f9106f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double[] f9107g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @VisibleForTesting
    public t f9108h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f9110j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Set<Integer> f9111k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f9112l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f9113m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f9114n;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashSet f9109i = new HashSet();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList<a> f9115o = new ArrayList<>();

    public interface a {
        void a(double d10, double d11, double d12);
    }

    static {
        HashSet hashSet = new HashSet(1);
        Collections.addAll(hashSet, 15);
        f9098r = hashSet;
        HashSet hashSet2 = new HashSet(1);
        Collections.addAll(hashSet2, 11);
        f9099s = hashSet2;
        HashSet hashSet3 = new HashSet(2);
        Collections.addAll(hashSet3, 1, 2);
        f9100t = hashSet3;
    }

    public o(@NonNull Context context) {
        this.f9103c = context.getApplicationContext();
        Set[] setArr = {f9098r, f9099s, f9100t};
        ArrayList arrayList = new ArrayList(3);
        Collections.addAll(arrayList, setArr);
        this.f9110j = arrayList;
    }

    public static void a(float[] fArr, double[] dArr) {
        double d10;
        if (fArr.length != 9) {
            return;
        }
        float f10 = fArr[8];
        if (f10 > 0.0f) {
            dArr[0] = Math.atan2(-fArr[1], fArr[4]);
            dArr[1] = Math.asin(fArr[7]);
            dArr[2] = Math.atan2(-fArr[6], fArr[8]);
            d10 = 0.0d;
        } else {
            if (f10 < 0.0f) {
                d10 = 0.0d;
                dArr[0] = Math.atan2(fArr[1], -fArr[4]);
                double d11 = -Math.asin(fArr[7]);
                dArr[1] = d11;
                dArr[1] = d11 + (d11 >= 0.0d ? -3.141592653589793d : 3.141592653589793d);
                dArr[2] = Math.atan2(fArr[6], -fArr[8]);
            } else {
                d10 = 0.0d;
                float f11 = fArr[6];
                if (f11 > 0.0f) {
                    dArr[0] = Math.atan2(-fArr[1], fArr[4]);
                    dArr[1] = Math.asin(fArr[7]);
                    dArr[2] = -1.5707963267948966d;
                } else if (f11 < 0.0f) {
                    dArr[0] = Math.atan2(fArr[1], -fArr[4]);
                    double d12 = -Math.asin(fArr[7]);
                    dArr[1] = d12;
                    dArr[1] = d12 + (d12 >= 0.0d ? -3.141592653589793d : 3.141592653589793d);
                    dArr[2] = -1.5707963267948966d;
                } else {
                    dArr[0] = Math.atan2(fArr[3], fArr[0]);
                    dArr[1] = fArr[7] > 0.0f ? 1.5707963267948966d : -1.5707963267948966d;
                    dArr[2] = 0.0d;
                }
            }
        }
        double d13 = dArr[0];
        if (d13 < d10) {
            dArr[0] = d13 + 6.283185307179586d;
        }
    }

    public final void b(float[] fArr, double[] dArr) {
        if (fArr.length > 4) {
            System.arraycopy(fArr, 0, this.f9105e, 0, 4);
            SensorManager.getRotationMatrixFromVector(this.f9106f, this.f9105e);
        } else {
            SensorManager.getRotationMatrixFromVector(this.f9106f, fArr);
        }
        a(this.f9106f, dArr);
        for (int i10 = 0; i10 < 3; i10++) {
            dArr[i10] = Math.toDegrees(dArr[i10]);
        }
    }

    @VisibleForTesting
    public final void c(double d10, double d11, double d12) {
        ArrayList<a> arrayList = this.f9115o;
        if (arrayList != null) {
            try {
                Iterator<a> it = arrayList.iterator();
                while (it.hasNext()) {
                    double d13 = d10;
                    double d14 = d11;
                    double d15 = d12;
                    it.next().a(d13, d14, d15);
                    d10 = d13;
                    d11 = d14;
                    d12 = d15;
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    public final boolean d(Set set) {
        boolean zRegisterListener;
        HashSet<Integer> hashSet = new HashSet(set);
        HashSet hashSet2 = this.f9109i;
        hashSet.removeAll(hashSet2);
        if (hashSet.isEmpty()) {
            return true;
        }
        boolean z10 = false;
        for (Integer num : hashSet) {
            int iIntValue = num.intValue();
            t tVar = this.f9108h;
            if (tVar == null) {
                SensorManager sensorManager = (SensorManager) this.f9103c.getSystemService("sensor");
                if (sensorManager != null) {
                    this.f9108h = new t(sensorManager);
                }
                tVar = this.f9108h;
            }
            if (tVar != null) {
                if (this.f9102b == null) {
                    HandlerThread handlerThread = new HandlerThread("DeviceOrientation");
                    this.f9101a = handlerThread;
                    handlerThread.start();
                    this.f9102b = new Handler(this.f9101a.getLooper());
                }
                Handler handler = this.f9102b;
                SensorManager sensorManager2 = (SensorManager) tVar.f9139a;
                List<Sensor> sensorList = sensorManager2.getSensorList(iIntValue);
                if (sensorList.isEmpty()) {
                    zRegisterListener = false;
                } else {
                    zRegisterListener = sensorManager2.registerListener(this, sensorList.get(0), 1, handler);
                }
            } else {
                zRegisterListener = false;
            }
            if (!zRegisterListener) {
                e(hashSet);
                return false;
            }
            if (zRegisterListener) {
                hashSet2.add(num);
                z10 = true;
            }
        }
        return z10;
    }

    public final void e(HashSet hashSet) {
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            HashSet hashSet2 = this.f9109i;
            if (hashSet2.contains(num)) {
                t tVar = this.f9108h;
                if (tVar == null) {
                    SensorManager sensorManager = (SensorManager) this.f9103c.getSystemService("sensor");
                    if (sensorManager != null) {
                        this.f9108h = new t(sensorManager);
                    }
                    tVar = this.f9108h;
                }
                int iIntValue = num.intValue();
                SensorManager sensorManager2 = (SensorManager) tVar.f9139a;
                List<Sensor> sensorList = sensorManager2.getSensorList(iIntValue);
                if (!sensorList.isEmpty()) {
                    try {
                        sensorManager2.unregisterListener(this, sensorList.get(0));
                    } catch (Throwable unused) {
                        sensorList.get(0).getName();
                    }
                }
                hashSet2.remove(num);
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i10) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        int type = sensorEvent.sensor.getType();
        float[] fArr = sensorEvent.values;
        if (type == 1) {
            if (this.f9113m) {
                float[] fArr2 = this.f9104d;
                if (fArr == null || fArr2 == null || !SensorManager.getRotationMatrix(this.f9106f, null, fArr, fArr2)) {
                    return;
                }
                a(this.f9106f, this.f9107g);
                c(Math.toDegrees(this.f9107g[0]), Math.toDegrees(this.f9107g[1]), Math.toDegrees(this.f9107g[2]));
                return;
            }
            return;
        }
        if (type == 2) {
            if (this.f9113m) {
                if (this.f9104d == null) {
                    this.f9104d = new float[3];
                }
                float[] fArr3 = this.f9104d;
                System.arraycopy(fArr, 0, fArr3, 0, fArr3.length);
                return;
            }
            return;
        }
        if (type != 11) {
            if (type == 15 && this.f9112l) {
                b(fArr, this.f9107g);
                double[] dArr = this.f9107g;
                c(dArr[0], dArr[1], dArr[2]);
                return;
            }
            return;
        }
        if (this.f9112l && this.f9111k == f9099s) {
            b(fArr, this.f9107g);
            double[] dArr2 = this.f9107g;
            c(dArr2[0], dArr2[1], dArr2[2]);
        }
    }
}
