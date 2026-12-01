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
    public static o f11203p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Object f11204q = new Object();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final HashSet f11205r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final HashSet f11206s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final HashSet f11207t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HandlerThread f11208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Handler f11209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f11210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f11211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f11212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float[] f11213f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double[] f11214g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @VisibleForTesting
    public t f11215h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f11217j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Set<Integer> f11218k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f11219l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11220m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f11221n;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashSet f11216i = new HashSet();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList<a> f11222o = new ArrayList<>();

    public interface a {
        void a(double d12, double d13, double d14);
    }

    static {
        HashSet hashSet = new HashSet(1);
        Collections.addAll(hashSet, 15);
        f11205r = hashSet;
        HashSet hashSet2 = new HashSet(1);
        Collections.addAll(hashSet2, 11);
        f11206s = hashSet2;
        HashSet hashSet3 = new HashSet(2);
        Collections.addAll(hashSet3, 1, 2);
        f11207t = hashSet3;
    }

    public o(@NonNull Context context) {
        this.f11210c = context.getApplicationContext();
        Set[] setArr = {f11205r, f11206s, f11207t};
        ArrayList arrayList = new ArrayList(3);
        Collections.addAll(arrayList, setArr);
        this.f11217j = arrayList;
    }

    public static void a(float[] fArr, double[] dArr) {
        double d12;
        if (fArr.length != 9) {
            return;
        }
        float f12 = fArr[8];
        if (f12 > 0.0f) {
            dArr[0] = Math.atan2(-fArr[1], fArr[4]);
            dArr[1] = Math.asin(fArr[7]);
            dArr[2] = Math.atan2(-fArr[6], fArr[8]);
            d12 = 0.0d;
        } else {
            if (f12 < 0.0f) {
                d12 = 0.0d;
                dArr[0] = Math.atan2(fArr[1], -fArr[4]);
                double d13 = -Math.asin(fArr[7]);
                dArr[1] = d13;
                dArr[1] = d13 + (d13 >= 0.0d ? -3.141592653589793d : 3.141592653589793d);
                dArr[2] = Math.atan2(fArr[6], -fArr[8]);
            } else {
                d12 = 0.0d;
                float f13 = fArr[6];
                if (f13 > 0.0f) {
                    dArr[0] = Math.atan2(-fArr[1], fArr[4]);
                    dArr[1] = Math.asin(fArr[7]);
                    dArr[2] = -1.5707963267948966d;
                } else if (f13 < 0.0f) {
                    dArr[0] = Math.atan2(fArr[1], -fArr[4]);
                    double d14 = -Math.asin(fArr[7]);
                    dArr[1] = d14;
                    dArr[1] = d14 + (d14 >= 0.0d ? -3.141592653589793d : 3.141592653589793d);
                    dArr[2] = -1.5707963267948966d;
                } else {
                    dArr[0] = Math.atan2(fArr[3], fArr[0]);
                    dArr[1] = fArr[7] > 0.0f ? 1.5707963267948966d : -1.5707963267948966d;
                    dArr[2] = 0.0d;
                }
            }
        }
        double d15 = dArr[0];
        if (d15 < d12) {
            dArr[0] = d15 + 6.283185307179586d;
        }
    }

    public final void b(float[] fArr, double[] dArr) {
        if (fArr.length > 4) {
            System.arraycopy(fArr, 0, this.f11212e, 0, 4);
            SensorManager.getRotationMatrixFromVector(this.f11213f, this.f11212e);
        } else {
            SensorManager.getRotationMatrixFromVector(this.f11213f, fArr);
        }
        a(this.f11213f, dArr);
        for (int i12 = 0; i12 < 3; i12++) {
            dArr[i12] = Math.toDegrees(dArr[i12]);
        }
    }

    @VisibleForTesting
    public final void c(double d12, double d13, double d14) {
        ArrayList<a> arrayList = this.f11222o;
        if (arrayList != null) {
            try {
                Iterator<a> it = arrayList.iterator();
                while (it.hasNext()) {
                    double d15 = d12;
                    double d16 = d13;
                    double d17 = d14;
                    it.next().a(d15, d16, d17);
                    d12 = d15;
                    d13 = d16;
                    d14 = d17;
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    public final boolean d(Set set) {
        boolean zRegisterListener;
        HashSet<Integer> hashSet = new HashSet(set);
        HashSet hashSet2 = this.f11216i;
        hashSet.removeAll(hashSet2);
        if (hashSet.isEmpty()) {
            return true;
        }
        boolean z12 = false;
        for (Integer num : hashSet) {
            int iIntValue = num.intValue();
            t tVar = this.f11215h;
            if (tVar == null) {
                SensorManager sensorManager = (SensorManager) this.f11210c.getSystemService("sensor");
                if (sensorManager != null) {
                    this.f11215h = new t(sensorManager);
                }
                tVar = this.f11215h;
            }
            if (tVar != null) {
                if (this.f11209b == null) {
                    HandlerThread handlerThread = new HandlerThread("DeviceOrientation");
                    this.f11208a = handlerThread;
                    handlerThread.start();
                    this.f11209b = new Handler(this.f11208a.getLooper());
                }
                Handler handler = this.f11209b;
                SensorManager sensorManager2 = (SensorManager) tVar.f11246a;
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
                z12 = true;
            }
        }
        return z12;
    }

    public final void e(HashSet hashSet) {
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            HashSet hashSet2 = this.f11216i;
            if (hashSet2.contains(num)) {
                t tVar = this.f11215h;
                if (tVar == null) {
                    SensorManager sensorManager = (SensorManager) this.f11210c.getSystemService("sensor");
                    if (sensorManager != null) {
                        this.f11215h = new t(sensorManager);
                    }
                    tVar = this.f11215h;
                }
                int iIntValue = num.intValue();
                SensorManager sensorManager2 = (SensorManager) tVar.f11246a;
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
    public final void onAccuracyChanged(Sensor sensor, int i12) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        int type = sensorEvent.sensor.getType();
        float[] fArr = sensorEvent.values;
        if (type == 1) {
            if (this.f11220m) {
                float[] fArr2 = this.f11211d;
                if (fArr == null || fArr2 == null || !SensorManager.getRotationMatrix(this.f11213f, null, fArr, fArr2)) {
                    return;
                }
                a(this.f11213f, this.f11214g);
                c(Math.toDegrees(this.f11214g[0]), Math.toDegrees(this.f11214g[1]), Math.toDegrees(this.f11214g[2]));
                return;
            }
            return;
        }
        if (type == 2) {
            if (this.f11220m) {
                if (this.f11211d == null) {
                    this.f11211d = new float[3];
                }
                float[] fArr3 = this.f11211d;
                System.arraycopy(fArr, 0, fArr3, 0, fArr3.length);
                return;
            }
            return;
        }
        if (type != 11) {
            if (type == 15 && this.f11219l) {
                b(fArr, this.f11214g);
                double[] dArr = this.f11214g;
                c(dArr[0], dArr[1], dArr[2]);
                return;
            }
            return;
        }
        if (this.f11219l && this.f11218k == f11206s) {
            b(fArr, this.f11214g);
            double[] dArr2 = this.f11214g;
            c(dArr2[0], dArr2[1], dArr2[2]);
        }
    }
}
