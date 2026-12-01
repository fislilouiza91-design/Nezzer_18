package android.taobao.windvane.jsbridge.api;

import android.media.AudioRecord;
import android.os.Handler;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class BlowSensor {
    public static final int BLOW_HANDLER_BLOWING = 4101;
    public static final int BLOW_HANDLER_FAIL = 4102;
    private AudioRecord ar;
    private int bs;
    private byte[] buffer;
    private Handler mHandler;
    private Timer mTimer;
    private int SAMPLE_RATE_IN_HZ = 8000;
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
        this.bs = 100;
        this.mHandler = handler;
        this.bs = AudioRecord.getMinBufferSize(8000, 16, 2);
        this.ar = new AudioRecord(1, this.SAMPLE_RATE_IN_HZ, 16, 2, this.bs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void recordBlow() {
        try {
            this.number++;
            Thread.sleep(8L);
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i10 = 0;
            int i11 = this.ar.read(this.buffer, 0, this.bs) + 1;
            int i12 = 0;
            while (true) {
                byte[] bArr = this.buffer;
                if (i10 >= bArr.length) {
                    break;
                }
                byte b10 = bArr[i10];
                i12 += b10 * b10;
                i10++;
            }
            int i13 = i12 / i11;
            long jCurrentTimeMillis2 = (System.currentTimeMillis() - jCurrentTimeMillis) + this.time;
            this.time = jCurrentTimeMillis2;
            if ((jCurrentTimeMillis2 >= 500 || this.number > 5) && i13 > this.BLOW_ACTIVI) {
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
            this.ar.startRecording();
            this.buffer = new byte[this.bs];
            Timer timer = new Timer("WVBlowTimer");
            this.mTimer = timer;
            timer.scheduleAtFixedRate(new a(), 0L, 100L);
        } catch (Exception unused) {
            stop();
        }
    }

    public void stop() {
        try {
            AudioRecord audioRecord = this.ar;
            if (audioRecord != null) {
                audioRecord.stop();
                this.ar.release();
                this.bs = 100;
            }
        } catch (Exception unused) {
        }
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
        }
    }
}
