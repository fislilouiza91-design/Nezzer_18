package com.ahe.android.hybrid.view;

import android.os.Handler;
import com.ahe.android.hybridengine.view.AHENativeCountDownTimerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class HandlerTimer implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Handler f4764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f4765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TimerStatus f4766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AHENativeCountDownTimerView.a f4767d;

    public enum TimerStatus {
        Waiting(0, "待启动"),
        Running(1, "运行中"),
        Paused(-1, "暂停"),
        Stopped(-2, "停止");

        private int code;
        private String desc;

        TimerStatus(int i10, String str) {
            this.code = i10;
            this.desc = str;
        }

        public int getCode() {
            return this.code;
        }

        public String getDesc() {
            return this.desc;
        }

        public void setCode(int i10) {
            this.code = i10;
        }

        public void setDesc(String str) {
            this.desc = str;
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "760781874")) {
            iSurgeon.surgeon$dispatch("760781874", new Object[]{this});
            return;
        }
        Handler handler = this.f4764a;
        handler.removeCallbacks(this);
        this.f4766c = TimerStatus.Running;
        handler.postDelayed(this, this.f4765b);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "37338100")) {
            iSurgeon.surgeon$dispatch("37338100", new Object[]{this});
        } else {
            this.f4766c = TimerStatus.Stopped;
            this.f4764a.removeCallbacksAndMessages(null);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2051609897")) {
            iSurgeon.surgeon$dispatch("2051609897", new Object[]{this});
            return;
        }
        TimerStatus timerStatus = this.f4766c;
        if (timerStatus == TimerStatus.Waiting || timerStatus == TimerStatus.Paused || timerStatus == TimerStatus.Stopped) {
            return;
        }
        this.f4767d.run();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-344435275")) {
            iSurgeon2.surgeon$dispatch("-344435275", new Object[]{this});
        }
        Handler handler = this.f4764a;
        handler.removeCallbacks(this);
        handler.postDelayed(this, this.f4765b);
    }
}
