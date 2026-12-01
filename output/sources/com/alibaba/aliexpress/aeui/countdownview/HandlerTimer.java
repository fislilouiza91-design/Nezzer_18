package com.alibaba.aliexpress.aeui.countdownview;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import androidx.fragment.app.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class HandlerTimer implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Handler f8705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f8706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TimerStatus f8707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f8708d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f8709e;

    public enum TimerStatus {
        Waiting(0, "待启动"),
        Running(1, "运行中"),
        Paused(-1, "暂停"),
        Stopped(-2, "停止");

        private int code;
        private String desc;

        TimerStatus(int i12, String str) {
            this.code = i12;
            this.desc = str;
        }

        public int getCode() {
            return this.code;
        }

        public String getDesc() {
            return this.desc;
        }

        public void setCode(int i12) {
            this.code = i12;
        }

        public void setDesc(String str) {
            this.desc = str;
        }
    }

    public final void a() {
        Handler handler = this.f8705a;
        handler.removeCallbacks(this);
        this.f8707c = TimerStatus.Running;
        handler.postDelayed(this, this.f8706b);
    }

    public final void b() {
        this.f8707c = TimerStatus.Stopped;
        boolean z12 = AECountDownTimerView.isFixMemLeak;
        Handler handler = this.f8705a;
        if (z12) {
            handler.removeCallbacks(this);
        } else {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        TimerStatus timerStatus = this.f8707c;
        if (timerStatus == TimerStatus.Waiting || timerStatus == TimerStatus.Paused || timerStatus == TimerStatus.Stopped) {
            return;
        }
        if (AECountDownTimerView.isFixMemLeak && (context = this.f8709e) != null && (context instanceof Activity)) {
            Activity activity = (Activity) context;
            if (activity.isFinishing() || activity.isDestroyed()) {
                this.f8709e = null;
                b();
                return;
            }
        }
        this.f8708d.run();
        Handler handler = this.f8705a;
        handler.removeCallbacks(this);
        handler.postDelayed(this, this.f8706b);
    }
}
