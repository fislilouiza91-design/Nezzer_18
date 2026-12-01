package lib.android.paypal.com.magnessdk;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a0 extends dx1.e implements SensorEventListener {
    public static final AtomicInteger i = new AtomicInteger(0);
    public final Sensor a;
    public final SensorManager b;
    public JSONObject c;
    public JSONArray d;
    public final dx1.g e;
    public JSONArray f;
    public final int g;
    public long h = 0;

    public a0(Context context, dx1.g gVar, int i2) {
        this.e = gVar;
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.b = sensorManager;
        this.g = i2;
        this.a = sensorManager.getDefaultSensor(i2);
    }

    public final JSONObject b() {
        Sensor sensor = this.a;
        if (sensor == null) {
            return new JSONObject();
        }
        this.b.unregisterListener(this, sensor);
        AtomicInteger atomicInteger = i;
        if (atomicInteger != null && atomicInteger.get() > 0) {
            atomicInteger.getAndDecrement();
        }
        try {
            this.c.put(c.a.SENSOR_PAYLOAD.toString(), this.f);
            this.d.put(this.c);
        } catch (JSONException e) {
            lib.android.paypal.com.magnessdk.log.a.a(a0.class, e);
        }
        return this.c;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i2) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.h <= 25 || this.f.length() >= 150) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(String.valueOf(sensorEvent.values[0]));
        jSONArray.put(String.valueOf(sensorEvent.values[1]));
        jSONArray.put(String.valueOf(sensorEvent.values[2]));
        jSONArray.put(jCurrentTimeMillis);
        this.f.put(jSONArray);
        this.h = jCurrentTimeMillis;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dx1.g gVar = this.e;
        if (gVar == null) {
            return;
        }
        SensorManager sensorManager = this.b;
        Sensor sensor = this.a;
        if (sensor != null) {
            try {
                AtomicInteger atomicInteger = i;
                if (atomicInteger == null || atomicInteger.get() >= 120) {
                    return;
                }
                sensorManager.registerListener(this, sensor, 50000, gVar);
                atomicInteger.getAndIncrement();
                JSONObject jSONObjectD = h.d(sensor);
                JSONObject jSONObject = this.c;
                Iterator<String> itKeys = jSONObjectD.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!jSONObject.has(next)) {
                        try {
                            jSONObject.put(next, jSONObjectD.opt(next));
                        } catch (JSONException e) {
                            lib.android.paypal.com.magnessdk.log.a.a(h.class, e);
                        }
                    }
                }
                this.c = jSONObject;
                int i2 = this.g;
                if (i2 == 1) {
                    jSONObject.put(c.a.SENSOR_TYPE.toString(), c.l.AC.toString());
                }
                if (i2 == 4) {
                    this.c.put(c.a.SENSOR_TYPE.toString(), c.l.GY.toString());
                }
                if (i2 == 2) {
                    this.c.put(c.a.SENSOR_TYPE.toString(), c.l.MG.toString());
                }
            } catch (JSONException e2) {
                lib.android.paypal.com.magnessdk.log.a.a(a0.class, e2);
            }
        }
    }
}
