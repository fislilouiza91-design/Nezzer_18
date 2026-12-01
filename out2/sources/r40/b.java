package r40;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements SensorEventListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public a a;
    public SensorManager b;
    public long c;
    public int d;
    public double[] e;
    public long[] f;
    public long g;
    public int h;

    public interface a {
        void onShake();
    }

    public static b a(FragmentActivity fragmentActivity, a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1188779409")) {
            return (b) iSurgeon.surgeon$dispatch("-1188779409", new Object[]{fragmentActivity, aVar});
        }
        if (fragmentActivity == null) {
            return null;
        }
        b bVar = new b();
        bVar.g = 0L;
        bVar.h = 0;
        bVar.a = aVar;
        try {
            SensorManager sensorManager = (SensorManager) fragmentActivity.getSystemService("sensor");
            bVar.b = sensorManager;
            if (sensorManager != null) {
                bVar.c = -1L;
                bVar.d = 0;
                bVar.e = new double[25];
                bVar.f = new long[25];
                bVar.g = 0L;
                new Handler();
                return bVar;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bVar;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-998420012")) {
            iSurgeon.surgeon$dispatch("-998420012", new Object[]{this});
            return;
        }
        SensorManager sensorManager = this.b;
        if (sensorManager != null) {
            try {
                sensorManager.unregisterListener(this);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.a = null;
        this.b = null;
    }

    public final void c(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1559268908")) {
            iSurgeon.surgeon$dispatch("1559268908", new Object[]{this, Long.valueOf(j)});
            return;
        }
        if (this.f == null || this.e == null) {
            return;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 25; i3++) {
            int i4 = ((this.d - i3) + 25) % 25;
            if (j - this.f[i4] < 500) {
                i2++;
                if (this.e[i4] >= 25.0d) {
                    i++;
                }
            }
        }
        if (((double) i) / ((double) i2) <= 0.66d || this.a == null) {
            return;
        }
        if (this.g == 0) {
            this.g = System.currentTimeMillis();
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.g;
        this.h++;
        StringBuilder sbA = androidx.concurrent.futures.a.a(jCurrentTimeMillis, "ShakeDetector shake intervalTime = ", ", mShakeCount = ");
        sbA.append(this.h);
        l.a("ShakeDetector", sbA.toString(), new Object[0]);
        if (this.h < 2 || jCurrentTimeMillis < 1500) {
            return;
        }
        this.a.onShake();
        this.g = System.currentTimeMillis();
        this.h = 0;
        l.a("ShakeDetector", "ShakeDetector shake success , mLastOnShakeTime = " + this.g, new Object[0]);
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-343914832")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-343914832", new Object[]{this})).getClass();
            return;
        }
        SensorManager sensorManager = this.b;
        if (sensorManager != null) {
            try {
                sensorManager.registerListener(this, sensorManager.getDefaultSensor(1), 2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-275391942")) {
            iSurgeon.surgeon$dispatch("-275391942", new Object[]{this});
            return;
        }
        SensorManager sensorManager = this.b;
        if (sensorManager != null) {
            try {
                sensorManager.unregisterListener(this);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "947090773")) {
            iSurgeon.surgeon$dispatch("947090773", new Object[]{this, sensor, Integer.valueOf(i)});
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        double[] dArr;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2124779753")) {
            iSurgeon.surgeon$dispatch("2124779753", new Object[]{this, sensorEvent});
            return;
        }
        try {
            long[] jArr = this.f;
            if (jArr != null && (dArr = this.e) != null && sensorEvent != null) {
                long j = sensorEvent.timestamp;
                if (j - this.c < 20) {
                    return;
                }
                float[] fArr = sensorEvent.values;
                float f = fArr[0];
                float f2 = fArr[1];
                float f3 = fArr[2];
                this.c = j;
                int i = this.d;
                jArr[i] = j;
                dArr[i] = Math.sqrt((f3 * f3) + (f2 * f2) + (f * f));
                c(sensorEvent.timestamp);
                this.d = (this.d + 1) % 25;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
