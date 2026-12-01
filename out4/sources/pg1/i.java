package pg1;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i implements SensorEventListener {

    @Nullable
    public c a;

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(@NotNull Sensor sensor, int i) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.i.f(sensor, "sensor");
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(@NotNull SensorEvent sensorEvent) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.i.f(sensorEvent, "event");
            c cVar = this.a;
            if (cVar == null) {
                return;
            }
            float[] fArr = sensorEvent.values;
            double d = fArr[0] / 9.80665f;
            double d2 = fArr[1] / 9.80665f;
            double d3 = fArr[2] / 9.80665f;
            if (Math.sqrt((d3 * d3) + (d2 * d2) + (d * d)) > 2.3d) {
                cVar.a();
            }
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }
}
