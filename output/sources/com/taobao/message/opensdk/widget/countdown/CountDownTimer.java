package com.taobao.message.opensdk.widget.countdown;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class CountDownTimer {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final int MSG = 1;
    private final long mCountdownInterval;
    private long mStopTimeInFuture;
    private boolean mCancelled = false;
    private boolean mStarted = false;
    private Handler mHandler = new Handler(Looper.myLooper()) { // from class: com.taobao.message.opensdk.widget.countdown.CountDownTimer.1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            long j12;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1847939542")) {
                iSurgeon.surgeon$dispatch("-1847939542", new Object[]{this, message});
                return;
            }
            if (CountDownTimer.this.mCancelled) {
                return;
            }
            long jElapsedRealtime = CountDownTimer.this.mStopTimeInFuture - SystemClock.elapsedRealtime();
            long j13 = 0;
            if (jElapsedRealtime <= 0) {
                CountDownTimer.this.onFinish();
                return;
            }
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            CountDownTimer.this.onTick(jElapsedRealtime);
            long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
            if (jElapsedRealtime < CountDownTimer.this.mCountdownInterval) {
                j12 = jElapsedRealtime - jElapsedRealtime3;
                if (j12 >= 0) {
                }
                sendMessageDelayed(obtainMessage(1), j13);
            } else {
                j12 = CountDownTimer.this.mCountdownInterval - jElapsedRealtime3;
                while (j12 < 0) {
                    j12 += CountDownTimer.this.mCountdownInterval;
                }
            }
            j13 = j12;
            sendMessageDelayed(obtainMessage(1), j13);
        }
    };

    public CountDownTimer(long j12, long j13) {
        this.mCountdownInterval = j13;
        this.mStopTimeInFuture = SystemClock.elapsedRealtime() + j12;
    }

    private void cancelInner() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "250970221")) {
            iSurgeon.surgeon$dispatch("250970221", new Object[]{this});
        } else {
            this.mCancelled = true;
            this.mHandler.removeMessages(1);
        }
    }

    private void startInner() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-386610451")) {
            iSurgeon.surgeon$dispatch("-386610451", new Object[]{this});
            return;
        }
        this.mCancelled = false;
        if (this.mStopTimeInFuture - SystemClock.elapsedRealtime() <= 0) {
            onFinish();
            return;
        }
        this.mHandler.removeMessages(1);
        Handler handler = this.mHandler;
        handler.sendMessage(handler.obtainMessage(1));
    }

    public final void cancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1034418233")) {
            iSurgeon.surgeon$dispatch("-1034418233", new Object[]{this});
        } else {
            this.mStarted = false;
            cancelInner();
        }
    }

    public final long getStopTimeInFuture() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-506980112") ? ((Long) iSurgeon.surgeon$dispatch("-506980112", new Object[]{this})).longValue() : this.mStopTimeInFuture;
    }

    public abstract void onFinish();

    public abstract void onTick(long j12);

    public final void setMillisInFuture(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1327887957")) {
            iSurgeon.surgeon$dispatch("-1327887957", new Object[]{this, Long.valueOf(j12)});
        } else {
            setStopTimeInFuture(SystemClock.elapsedRealtime() + j12);
        }
    }

    public final void setStopTimeInFuture(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-779178924")) {
            iSurgeon.surgeon$dispatch("-779178924", new Object[]{this, Long.valueOf(j12)});
            return;
        }
        if (this.mStopTimeInFuture != j12) {
            if (this.mStarted) {
                cancelInner();
            }
            this.mStopTimeInFuture = j12;
            if (this.mStarted) {
                startInner();
            }
        }
    }

    public final CountDownTimer start() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "730050971")) {
            return (CountDownTimer) iSurgeon.surgeon$dispatch("730050971", new Object[]{this});
        }
        this.mStarted = true;
        startInner();
        return this;
    }
}
