package com.taobao.message.sync.sdk.pushandpullv2;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AccsWatchDog {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private Handler mHandler;

    @Nullable
    private OnWatchDogListener mOnWatchDogListener;
    private long mStartTimeMs;

    @NonNull
    private Status mStatus;

    @NonNull
    private long mTimeoutThreshold;
    private final String TAG = "AccsWatchDog";
    private Runnable mWatchDogRunnable = new Runnable() { // from class: com.taobao.message.sync.sdk.pushandpullv2.AccsWatchDog.1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.lang.Runnable
        public void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-757203260")) {
                iSurgeon.surgeon$dispatch("-757203260", new Object[]{this});
            } else {
                AccsWatchDog.this.handleTimeOut();
            }
        }
    };

    public interface OnWatchDogListener {
        void onTimeOut();
    }

    public enum Status {
        INIT,
        RUNNING,
        PAUSED
    }

    public AccsWatchDog(long j) {
        this.mTimeoutThreshold = j <= 0 ? 500L : j;
        this.mStatus = Status.INIT;
        this.mHandler = new Handler(a0.b("im_accs_push_direct_watch_dog").getLooper());
    }

    private void debugLog(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1394636063")) {
            iSurgeon.surgeon$dispatch("-1394636063", new Object[]{this, str});
        } else if (Env.isDebug()) {
            MessageLog.d("AccsWatchDog", str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void handleTimeOut() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "357120969")) {
            iSurgeon.surgeon$dispatch("357120969", new Object[]{this});
            return;
        }
        resetStatus();
        OnWatchDogListener onWatchDogListener = this.mOnWatchDogListener;
        if (onWatchDogListener != null) {
            onWatchDogListener.onTimeOut();
        }
    }

    private void resetStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-113139231")) {
            iSurgeon.surgeon$dispatch("-113139231", new Object[]{this});
        } else {
            this.mStatus = Status.INIT;
            this.mStartTimeMs = 0L;
        }
    }

    private void startWatchImpl(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1302435223")) {
            iSurgeon.surgeon$dispatch("-1302435223", new Object[]{this, Long.valueOf(j)});
            return;
        }
        MessageLog.d("AccsWatchDog", "startWatchImpl delay:" + j);
        this.mHandler.removeCallbacks(this.mWatchDogRunnable);
        this.mHandler.postDelayed(this.mWatchDogRunnable, j);
    }

    public synchronized void pauseWatch() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-999243121")) {
            iSurgeon.surgeon$dispatch("-999243121", new Object[]{this});
            return;
        }
        debugLog("pause watch");
        if (this.mStatus == Status.RUNNING) {
            this.mStatus = Status.PAUSED;
            debugLog("pause watch paused");
            this.mHandler.removeCallbacksAndMessages(null);
        }
    }

    public void setOnWatchDogListener(@Nullable OnWatchDogListener onWatchDogListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-818319525")) {
            iSurgeon.surgeon$dispatch("-818319525", new Object[]{this, onWatchDogListener});
        } else {
            this.mOnWatchDogListener = onWatchDogListener;
        }
    }

    public synchronized void startWatch() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1006908667")) {
            iSurgeon.surgeon$dispatch("1006908667", new Object[]{this});
            return;
        }
        debugLog("startWatch");
        Status status = this.mStatus;
        Status status2 = Status.RUNNING;
        if (status == status2) {
            debugLog("startWatch running, ignore");
            return;
        }
        if (status == Status.INIT) {
            debugLog("startWatch  init --> running");
            this.mStatus = status2;
            this.mStartTimeMs = System.currentTimeMillis();
            startWatchImpl(this.mTimeoutThreshold);
            return;
        }
        if (status == Status.PAUSED) {
            debugLog("startWatch paused --> running");
            this.mStatus = status2;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.mStartTimeMs;
            if (jCurrentTimeMillis < j) {
                handleTimeOut();
            } else {
                long j2 = jCurrentTimeMillis - j;
                long j3 = this.mTimeoutThreshold;
                if (j2 >= j3) {
                    handleTimeOut();
                } else {
                    startWatchImpl(j3 - (jCurrentTimeMillis - j));
                }
            }
        }
    }

    public synchronized void stopWatch() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-478836267")) {
            iSurgeon.surgeon$dispatch("-478836267", new Object[]{this});
            return;
        }
        debugLog("stopWatch");
        resetStatus();
        this.mHandler.removeCallbacks(this.mWatchDogRunnable);
    }
}
