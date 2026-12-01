package com.alibaba.aliexpress.aeui.countdownview;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import androidx.fragment.app.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class HandlerTimer implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Handler f6601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f6602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TimerStatus f6603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f6604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f6605e;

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
        Handler handler = this.f6601a;
        handler.removeCallbacks(this);
        this.f6603c = TimerStatus.Running;
        handler.postDelayed(this, this.f6602b);
    }

    public final void b() {
        this.f6603c = TimerStatus.Stopped;
        boolean z10 = AECountDownTimerView.isFixMemLeak;
        Handler handler = this.f6601a;
        if (z10) {
            handler.removeCallbacks(this);
        } else {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        TimerStatus timerStatus = this.f6603c;
        if (timerStatus == TimerStatus.Waiting || timerStatus == TimerStatus.Paused || timerStatus == TimerStatus.Stopped) {
            return;
        }
        if (AECountDownTimerView.isFixMemLeak && (context = this.f6605e) != null && (context instanceof Activity)) {
            Activity activity = (Activity) context;
            if (activity.isFinishing() || activity.isDestroyed()) {
                this.f6605e = null;
                b();
                return;
            }
        }
        this.f6604d.run();
        Handler handler = this.f6601a;
        handler.removeCallbacks(this);
        handler.postDelayed(this, this.f6602b);
    }
}
