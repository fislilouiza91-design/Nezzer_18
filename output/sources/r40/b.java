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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f67055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SensorManager f67056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f67057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f67058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double[] f67059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long[] f67060f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f67061g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f67062h;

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
        bVar.f67061g = 0L;
        bVar.f67062h = 0;
        bVar.f67055a = aVar;
        try {
            SensorManager sensorManager = (SensorManager) fragmentActivity.getSystemService("sensor");
            bVar.f67056b = sensorManager;
            if (sensorManager != null) {
                bVar.f67057c = -1L;
                bVar.f67058d = 0;
                bVar.f67059e = new double[25];
                bVar.f67060f = new long[25];
                bVar.f67061g = 0L;
                new Handler();
                return bVar;
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        return bVar;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-998420012")) {
            iSurgeon.surgeon$dispatch("-998420012", new Object[]{this});
            return;
        }
        SensorManager sensorManager = this.f67056b;
        if (sensorManager != null) {
            try {
                sensorManager.unregisterListener(this);
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        this.f67055a = null;
        this.f67056b = null;
    }

    public final void c(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1559268908")) {
            iSurgeon.surgeon$dispatch("1559268908", new Object[]{this, Long.valueOf(j12)});
            return;
        }
        if (this.f67060f == null || this.f67059e == null) {
            return;
        }
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < 25; i14++) {
            int i15 = ((this.f67058d - i14) + 25) % 25;
            if (j12 - this.f67060f[i15] < 500) {
                i13++;
                if (this.f67059e[i15] >= 25.0d) {
                    i12++;
                }
            }
        }
        if (((double) i12) / ((double) i13) <= 0.66d || this.f67055a == null) {
            return;
        }
        if (this.f67061g == 0) {
            this.f67061g = System.currentTimeMillis();
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f67061g;
        this.f67062h++;
        StringBuilder sbA = androidx.concurrent.futures.a.a(jCurrentTimeMillis, "ShakeDetector shake intervalTime = ", ", mShakeCount = ");
        sbA.append(this.f67062h);
        l.a("ShakeDetector", sbA.toString(), new Object[0]);
        if (this.f67062h < 2 || jCurrentTimeMillis < 1500) {
            return;
        }
        this.f67055a.onShake();
        this.f67061g = System.currentTimeMillis();
        this.f67062h = 0;
        l.a("ShakeDetector", "ShakeDetector shake success , mLastOnShakeTime = " + this.f67061g, new Object[0]);
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-343914832")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-343914832", new Object[]{this})).getClass();
            return;
        }
        SensorManager sensorManager = this.f67056b;
        if (sensorManager != null) {
            try {
                sensorManager.registerListener(this, sensorManager.getDefaultSensor(1), 2);
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-275391942")) {
            iSurgeon.surgeon$dispatch("-275391942", new Object[]{this});
            return;
        }
        SensorManager sensorManager = this.f67056b;
        if (sensorManager != null) {
            try {
                sensorManager.unregisterListener(this);
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "947090773")) {
            iSurgeon.surgeon$dispatch("947090773", new Object[]{this, sensor, Integer.valueOf(i12)});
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
            long[] jArr = this.f67060f;
            if (jArr != null && (dArr = this.f67059e) != null && sensorEvent != null) {
                long j12 = sensorEvent.timestamp;
                if (j12 - this.f67057c < 20) {
                    return;
                }
                float[] fArr = sensorEvent.values;
                float f12 = fArr[0];
                float f13 = fArr[1];
                float f14 = fArr[2];
                this.f67057c = j12;
                int i12 = this.f67058d;
                jArr[i12] = j12;
                dArr[i12] = Math.sqrt((f14 * f14) + (f13 * f13) + (f12 * f12));
                c(sensorEvent.timestamp);
                this.f67058d = (this.f67058d + 1) % 25;
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }
}
