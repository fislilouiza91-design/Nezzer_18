package android.taobao.windvane.jsbridge.api;

import android.media.AudioRecord;
import android.os.Handler;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class BlowSensor {
    public static final int BLOW_HANDLER_BLOWING = 4101;
    public static final int BLOW_HANDLER_FAIL = 4102;

    /* JADX INFO: renamed from: ar, reason: collision with root package name */
    private AudioRecord f1002ar;

    /* JADX INFO: renamed from: bs, reason: collision with root package name */
    private int f1003bs;
    private byte[] buffer;
    private Handler mHandler;
    private Timer mTimer;
    private int SAMPLE_RATE_IN_HZ = JosStatusCodes.RTN_CODE_COMMON_ERROR;
    private int number = 1;
    private long time = 1;
    private int BLOW_ACTIVI = 3000;

    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            BlowSensor.this.recordBlow();
        }
    }

    public BlowSensor(Handler handler) {
        this.f1003bs = 100;
        this.mHandler = handler;
        this.f1003bs = AudioRecord.getMinBufferSize(JosStatusCodes.RTN_CODE_COMMON_ERROR, 16, 2);
        this.f1002ar = new AudioRecord(1, this.SAMPLE_RATE_IN_HZ, 16, 2, this.f1003bs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void recordBlow() {
        try {
            this.number++;
            Thread.sleep(8L);
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i12 = 0;
            int i13 = this.f1002ar.read(this.buffer, 0, this.f1003bs) + 1;
            int i14 = 0;
            while (true) {
                byte[] bArr = this.buffer;
                if (i12 >= bArr.length) {
                    break;
                }
                byte b12 = bArr[i12];
                i14 += b12 * b12;
                i12++;
            }
            int i15 = i14 / i13;
            long jCurrentTimeMillis2 = (System.currentTimeMillis() - jCurrentTimeMillis) + this.time;
            this.time = jCurrentTimeMillis2;
            if ((jCurrentTimeMillis2 >= 500 || this.number > 5) && i15 > this.BLOW_ACTIVI) {
                this.mHandler.sendEmptyMessage(BLOW_HANDLER_BLOWING);
                this.number = 1;
                this.time = 1L;
            }
        } catch (Exception unused) {
            this.mHandler.sendEmptyMessage(BLOW_HANDLER_FAIL);
            stop();
        }
    }

    public void start() {
        try {
            this.f1002ar.startRecording();
            this.buffer = new byte[this.f1003bs];
            Timer timer = new Timer("WVBlowTimer");
            this.mTimer = timer;
            timer.scheduleAtFixedRate(new a(), 0L, 100L);
        } catch (Exception unused) {
            stop();
        }
    }

    public void stop() {
        try {
            AudioRecord audioRecord = this.f1002ar;
            if (audioRecord != null) {
                audioRecord.stop();
                this.f1002ar.release();
                this.f1003bs = 100;
            }
        } catch (Exception unused) {
        }
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
        }
    }
}
