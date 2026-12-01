package com.taobao.message.kit.core;

import android.os.Process;
import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.provider.TimeOutScheduleProvider;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class BaseMsgRunnable implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private volatile boolean isFinish;
    private long mDelayInMillis;
    private long mTimeOutMillis;

    public BaseMsgRunnable() {
        this.mDelayInMillis = 0L;
        this.mTimeOutMillis = 0L;
        this.isFinish = false;
    }

    public abstract void execute();

    @Override // java.lang.Runnable
    public void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "489860395")) {
            iSurgeon.surgeon$dispatch("489860395", new Object[]{this});
            return;
        }
        try {
            if (!Env.isDebug()) {
                Process.setThreadPriority(10);
            }
            long j12 = this.mDelayInMillis;
            if (j12 > 0) {
                try {
                    Thread.sleep(j12);
                } catch (InterruptedException e12) {
                    MessageLog.e("BaseMsgRunnable", e12, new Object[0]);
                }
            }
            if (!Env.isDebuggerConnected() && this.mTimeOutMillis > 0) {
                final Thread threadCurrentThread = Thread.currentThread();
                TimeOutScheduleProvider timeOutScheduleProvider = ConfigManager.getInstance().getTimeOutScheduleProvider();
                if (timeOutScheduleProvider != null && timeOutScheduleProvider.getOutTimeScheduler() != null) {
                    timeOutScheduleProvider.getOutTimeScheduler().run(new BaseMsgRunnable() { // from class: com.taobao.message.kit.core.BaseMsgRunnable.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        @Override // com.taobao.message.kit.core.BaseMsgRunnable
                        public void execute() {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "-529603442")) {
                                iSurgeon2.surgeon$dispatch("-529603442", new Object[]{this});
                            } else {
                                if (BaseMsgRunnable.this.isFinish || threadCurrentThread.isInterrupted()) {
                                    return;
                                }
                                threadCurrentThread.interrupt();
                            }
                        }
                    });
                }
            }
            execute();
            this.isFinish = true;
        } catch (Exception e13) {
            if (Env.isDebug()) {
                MessageLog.e("BaseMsgRunnable", Log.getStackTraceString(e13));
                return;
            }
            MessageLog.e("BaseMsgRunnable", Log.getStackTraceString(e13));
            if (Coordinator.getExceptionListener() != null) {
                Coordinator.getExceptionListener().onException(e13);
            }
        }
    }

    public BaseMsgRunnable(long j12) {
        this.mDelayInMillis = 0L;
        this.mTimeOutMillis = 0L;
        this.isFinish = false;
        this.mDelayInMillis = j12;
    }
}
