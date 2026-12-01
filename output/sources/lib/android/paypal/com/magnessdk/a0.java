package lib.android.paypal.com.magnessdk;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.taobao.android.trade.event.EventConstants;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a0 extends dx1.e implements SensorEventListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicInteger f60772i = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Sensor f60773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SensorManager f60774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JSONObject f60775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public JSONArray f60776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dx1.g f60777e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public JSONArray f60778f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f60779g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f60780h = 0;

    public a0(Context context, dx1.g gVar, int i12) {
        this.f60777e = gVar;
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.f60774b = sensorManager;
        this.f60779g = i12;
        this.f60773a = sensorManager.getDefaultSensor(i12);
    }

    public final JSONObject b() {
        Sensor sensor = this.f60773a;
        if (sensor == null) {
            return new JSONObject();
        }
        this.f60774b.unregisterListener(this, sensor);
        AtomicInteger atomicInteger = f60772i;
        if (atomicInteger != null && atomicInteger.get() > 0) {
            atomicInteger.getAndDecrement();
        }
        try {
            this.f60775c.put(c.a.SENSOR_PAYLOAD.toString(), this.f60778f);
            this.f60776d.put(this.f60775c);
        } catch (JSONException e12) {
            lib.android.paypal.com.magnessdk.log.a.a(a0.class, e12);
        }
        return this.f60775c;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i12) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f60780h <= 25 || this.f60778f.length() >= 150) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(String.valueOf(sensorEvent.values[0]));
        jSONArray.put(String.valueOf(sensorEvent.values[1]));
        jSONArray.put(String.valueOf(sensorEvent.values[2]));
        jSONArray.put(jCurrentTimeMillis);
        this.f60778f.put(jSONArray);
        this.f60780h = jCurrentTimeMillis;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dx1.g gVar = this.f60777e;
        if (gVar == null) {
            return;
        }
        SensorManager sensorManager = this.f60774b;
        Sensor sensor = this.f60773a;
        if (sensor != null) {
            try {
                AtomicInteger atomicInteger = f60772i;
                if (atomicInteger == null || atomicInteger.get() >= 120) {
                    return;
                }
                sensorManager.registerListener(this, sensor, EventConstants.EVENT_ID_BASE_HOMEPAGE, gVar);
                atomicInteger.getAndIncrement();
                JSONObject jSONObjectD = h.d(sensor);
                JSONObject jSONObject = this.f60775c;
                Iterator<String> itKeys = jSONObjectD.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!jSONObject.has(next)) {
                        try {
                            jSONObject.put(next, jSONObjectD.opt(next));
                        } catch (JSONException e12) {
                            lib.android.paypal.com.magnessdk.log.a.a(h.class, e12);
                        }
                    }
                }
                this.f60775c = jSONObject;
                int i12 = this.f60779g;
                if (i12 == 1) {
                    jSONObject.put(c.a.SENSOR_TYPE.toString(), c.l.AC.toString());
                }
                if (i12 == 4) {
                    this.f60775c.put(c.a.SENSOR_TYPE.toString(), c.l.GY.toString());
                }
                if (i12 == 2) {
                    this.f60775c.put(c.a.SENSOR_TYPE.toString(), c.l.MG.toString());
                }
            } catch (JSONException e13) {
                lib.android.paypal.com.magnessdk.log.a.a(a0.class, e13);
            }
        }
    }
}
