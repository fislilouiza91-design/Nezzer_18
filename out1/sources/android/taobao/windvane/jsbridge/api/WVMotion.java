package android.taobao.windvane.jsbridge.api;

import android.annotation.TargetApi;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Vibrator;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import c1.n;
import java.net.URLDecoder;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVMotion extends WVApiPlugin implements Handler.Callback {
    private static final int SHAKE_STOP = 1;
    private static final String TAG = "WVMotion";
    private BlowSensor blowSensor;
    private Vibrator vibrator;
    private ShakeListener mShakeListener = null;
    private SensorManager sm = null;
    private long currentTime = 0;
    private long currentTime2 = 0;
    private long frequency = 0;
    private long frequency2 = 0;
    private WVCallBackContext mCallback = null;
    protected SensorEventListener mSensorListener = new c();
    protected SensorEventListener mSensorListener2 = new d();
    private Handler handler = new Handler(Looper.getMainLooper(), this);

    public class MyShakeListener implements ShakeListener.OnShakeListener {
        private long frequency;
        private long mLastUpdateTime = 0;
        private WVCallBackContext wvCallback;

        public MyShakeListener(WVCallBackContext wVCallBackContext, long j10) {
            this.wvCallback = wVCallBackContext;
            this.frequency = j10;
        }

        @Override // android.taobao.windvane.jsbridge.api.ShakeListener.OnShakeListener
        public void onShake() {
            if (((WVApiPlugin) WVMotion.this).isAlive) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.mLastUpdateTime < this.frequency) {
                    return;
                }
                WVResult wVResult = new WVResult();
                wVResult.setSuccess();
                WVCallBackContext wVCallBackContext = this.wvCallback;
                if (wVCallBackContext != null) {
                    wVCallBackContext.fireEvent("motion.shake", wVResult.toJsonString());
                }
                this.mLastUpdateTime = jCurrentTimeMillis;
            }
        }
    }

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WVCallBackContext f524a;

        public a(WVCallBackContext wVCallBackContext) {
            this.f524a = wVCallBackContext;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f524a.error(android.taobao.windvane.jsbridge.api.a.b("msg", "NO_PERMISSION"));
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WVCallBackContext f525a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f526b;

        public b(WVCallBackContext wVCallBackContext, String str) {
            this.f525a = wVCallBackContext;
            this.f526b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            WVMotion.this.listenBlow(this.f525a, this.f526b);
        }
    }

    public class c implements SensorEventListener {
        public c() {
        }

        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i10) {
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            if (9 != sensorEvent.sensor.getType()) {
                return;
            }
            WVMotion wVMotion = WVMotion.this;
            if (wVMotion.frequency > System.currentTimeMillis() - wVMotion.currentTime) {
                return;
            }
            float[] fArr = sensorEvent.values;
            String str = "{\"x\":\"" + ((-fArr[0]) / 10.0f) + "\",\"y\":\"" + ((-fArr[1]) / 10.0f) + "\",\"z\":\"" + ((-fArr[2]) / 10.0f) + "\"}";
            if (wVMotion.mCallback != null) {
                wVMotion.mCallback.fireEvent("motion.gyro", str);
            } else {
                wVMotion.stopListenGyro();
            }
            wVMotion.currentTime = System.currentTimeMillis();
        }
    }

    public class d implements SensorEventListener {
        public d() {
        }

        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i10) {
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            if (4 != sensorEvent.sensor.getType()) {
                return;
            }
            WVMotion wVMotion = WVMotion.this;
            if (wVMotion.frequency2 > System.currentTimeMillis() - wVMotion.currentTime2) {
                return;
            }
            float[] fArr = sensorEvent.values;
            String str = "{\"alpha\":\"" + fArr[0] + "\",\"beta\":\"" + fArr[1] + "\",\"gama\":\"" + fArr[2] + "\"}";
            if (wVMotion.mCallback != null) {
                wVMotion.mCallback.fireEvent("WV.Event.Motion.RotationRate", str);
            } else {
                wVMotion.stopListenRota();
            }
            wVMotion.currentTime2 = System.currentTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopListenGyro() {
        SensorManager sensorManager = this.sm;
        if (sensorManager != null) {
            SensorEventListener sensorEventListener = this.mSensorListener;
            if (sensorEventListener != null) {
                sensorManager.unregisterListener(sensorEventListener);
            }
            this.sm = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopListenRota() {
        SensorManager sensorManager = this.sm;
        if (sensorManager != null) {
            SensorEventListener sensorEventListener = this.mSensorListener2;
            if (sensorEventListener != null) {
                sensorManager.unregisterListener(sensorEventListener);
            }
            this.sm = null;
        }
    }

    private void stopShake() {
        ShakeListener shakeListener = this.mShakeListener;
        if (shakeListener != null) {
            shakeListener.stop();
            this.mShakeListener = null;
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("listeningShake".equals(str)) {
            listeningShake(wVCallBackContext, str2);
            return true;
        }
        if ("vibrate".equals(str)) {
            vibrate(wVCallBackContext, str2);
            return true;
        }
        if ("listenBlow".equals(str)) {
            try {
                x0.b.a aVarA = x0.b.a(this.mContext, new String[]{"android.permission.RECORD_AUDIO"});
                aVarA.f16844c = new b(wVCallBackContext, str2);
                aVarA.f16845d = new a(wVCallBackContext);
                aVarA.a();
                return true;
            } catch (Exception unused) {
                return true;
            }
        }
        if ("stopListenBlow".equals(str)) {
            stopListenBlow(wVCallBackContext, str2);
            return true;
        }
        if ("listenGyro".equals(str)) {
            listenGyro(wVCallBackContext, str2);
            return true;
        }
        if (!"listenRotationRate".equals(str)) {
            return false;
        }
        listenRotationRate(wVCallBackContext, str2);
        return true;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i10 = message.what;
        if (i10 == 1) {
            stopShake();
            Object obj = message.obj;
            if (obj instanceof WVCallBackContext) {
                ((WVCallBackContext) obj).success(new WVResult());
            }
            return true;
        }
        if (i10 != 4101) {
            if (i10 != 4102) {
                return false;
            }
            WVCallBackContext wVCallBackContext = this.mCallback;
            if (wVCallBackContext != null) {
                wVCallBackContext.error(new WVResult());
            }
            return true;
        }
        if (!this.isAlive) {
            return true;
        }
        WVResult wVResult = new WVResult();
        wVResult.setSuccess();
        wVResult.addData("pass", "1");
        WVCallBackContext wVCallBackContext2 = this.mCallback;
        if (wVCallBackContext2 != null) {
            wVCallBackContext2.fireEvent("motion.blow", wVResult.toJsonString());
        }
        return true;
    }

    public synchronized void listenBlow(WVCallBackContext wVCallBackContext, String str) {
        try {
            if (n.e()) {
                n.a();
            }
            this.mCallback = wVCallBackContext;
            BlowSensor blowSensor = this.blowSensor;
            if (blowSensor != null) {
                blowSensor.stop();
            }
            BlowSensor blowSensor2 = new BlowSensor(this.handler);
            this.blowSensor = blowSensor2;
            blowSensor2.start();
            wVCallBackContext.success(new WVResult());
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void listenGyro(WVCallBackContext wVCallBackContext, String str) {
        try {
            if (n.e()) {
                n.a();
            }
            WVResult wVResult = new WVResult();
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.frequency = jSONObject.optInt("frequency", 100);
                boolean zOptBoolean = jSONObject.optBoolean("on");
                this.mCallback = wVCallBackContext;
                if (this.sm == null) {
                    this.sm = (SensorManager) this.mContext.getSystemService("sensor");
                }
                if (zOptBoolean) {
                    SensorManager sensorManager = this.sm;
                    sensorManager.registerListener(this.mSensorListener, sensorManager.getDefaultSensor(9), 3);
                    this.currentTime = System.currentTimeMillis();
                } else {
                    stopListenGyro();
                }
                wVCallBackContext.success(new WVResult());
            } catch (JSONException unused) {
                n.g();
                wVResult.setResult(WVResult.PARAM_ERR);
                wVCallBackContext.error(wVResult);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void listenRotationRate(WVCallBackContext wVCallBackContext, String str) {
        try {
            if (n.e()) {
                n.a();
            }
            WVResult wVResult = new WVResult();
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.frequency2 = jSONObject.optInt("frequency", 100);
                boolean zOptBoolean = jSONObject.optBoolean("on");
                this.mCallback = wVCallBackContext;
                if (this.sm == null) {
                    this.sm = (SensorManager) this.mContext.getSystemService("sensor");
                }
                if (zOptBoolean) {
                    SensorManager sensorManager = this.sm;
                    sensorManager.registerListener(this.mSensorListener2, sensorManager.getDefaultSensor(4), 3);
                    this.currentTime = System.currentTimeMillis();
                } else {
                    stopListenRota();
                }
                wVCallBackContext.success(new WVResult());
            } catch (JSONException unused) {
                n.g();
                wVResult.setResult(WVResult.PARAM_ERR);
                wVCallBackContext.error(wVResult);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void listeningShake(WVCallBackContext wVCallBackContext, String str) {
        boolean z10;
        long jOptLong;
        WVResult wVResult = new WVResult();
        boolean z11 = false;
        if (TextUtils.isEmpty(str)) {
            jOptLong = 500;
            z10 = false;
        } else {
            try {
                str = URLDecoder.decode(str, "utf-8");
            } catch (Exception unused) {
                n.g();
                z11 = true;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                z10 = jSONObject.getBoolean("on");
                jOptLong = jSONObject.optLong("frequency");
            } catch (JSONException unused2) {
                n.g();
                wVResult.setResult(WVResult.PARAM_ERR);
                wVCallBackContext.error(wVResult);
                return;
            }
        }
        if (z11) {
            if (n.e()) {
                n.h();
            }
            wVCallBackContext.error(wVResult);
            return;
        }
        if (z10) {
            n.a();
            if (this.mShakeListener == null) {
                this.mShakeListener = new ShakeListener(this.mContext);
            }
            this.mShakeListener.setOnShakeListener(new MyShakeListener(wVCallBackContext, jOptLong));
            wVCallBackContext.success(wVResult);
        } else {
            n.a();
            Message message = new Message();
            message.what = 1;
            message.obj = wVCallBackContext;
            Handler handler = this.handler;
            if (handler != null) {
                handler.sendMessage(message);
            }
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void onDestroy() {
        stopShake();
        stopListenGyro();
        stopListenRota();
        Vibrator vibrator = this.vibrator;
        if (vibrator != null) {
            vibrator.cancel();
            this.vibrator = null;
        }
        this.mCallback = null;
        BlowSensor blowSensor = this.blowSensor;
        if (blowSensor != null) {
            blowSensor.stop();
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void onPause() {
        SensorEventListener sensorEventListener;
        SensorManager sensorManager = this.sm;
        if (sensorManager != null && (sensorEventListener = this.mSensorListener) != null) {
            sensorManager.unregisterListener(sensorEventListener);
        }
        ShakeListener shakeListener = this.mShakeListener;
        if (shakeListener != null) {
            shakeListener.pause();
        }
        BlowSensor blowSensor = this.blowSensor;
        if (blowSensor != null) {
            blowSensor.stop();
        }
        super.onPause();
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    @TargetApi(9)
    public void onResume() {
        SensorEventListener sensorEventListener;
        SensorManager sensorManager = this.sm;
        if (sensorManager != null && (sensorEventListener = this.mSensorListener) != null) {
            sensorManager.registerListener(sensorEventListener, sensorManager.getDefaultSensor(9), 3);
        }
        ShakeListener shakeListener = this.mShakeListener;
        if (shakeListener != null) {
            shakeListener.resume();
        }
        BlowSensor blowSensor = this.blowSensor;
        if (blowSensor != null) {
            blowSensor.start();
        }
        super.onResume();
    }

    public synchronized void stopListenBlow(WVCallBackContext wVCallBackContext, String str) {
        try {
            if (n.e()) {
                n.a();
            }
            BlowSensor blowSensor = this.blowSensor;
            if (blowSensor != null) {
                blowSensor.stop();
                this.blowSensor = null;
            }
            wVCallBackContext.success(new WVResult());
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void vibrate(WVCallBackContext wVCallBackContext, String str) {
        try {
            WVResult wVResult = new WVResult();
            try {
                int iOptInt = new JSONObject(str).optInt("duration", 350);
                int i10 = iOptInt >= 0 ? iOptInt : 350;
                if (this.vibrator == null) {
                    this.vibrator = (Vibrator) this.mContext.getSystemService("vibrator");
                }
                this.vibrator.vibrate(i10);
                n.a();
                wVCallBackContext.success(new WVResult());
            } catch (JSONException unused) {
                n.g();
                wVResult.setResult(WVResult.PARAM_ERR);
                wVCallBackContext.error(wVResult);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
