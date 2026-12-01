package com.taobao.monitor.impl.data.battery;

import android.annotation.SuppressLint;
import android.content.Context;
import com.taobao.monitor.impl.common.APMContext;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.data.GlobalStats;
import com.taobao.monitor.impl.trace.ApplicationBackgroundChangedDispatcher;
import com.taobao.monitor.impl.trace.DispatcherManager;
import com.taobao.monitor.impl.trace.IDispatcher;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class BatteryCanary implements ApplicationBackgroundChangedDispatcher.BackgroundChangedListener, Runnable {
    private static final String TAG = "BatteryCanary";

    @SuppressLint({"StaticFieldLeak"})
    private static BatteryInfoReceiver sBatteryInfoReceiver = null;
    private static boolean sStarted = false;
    private final BatteryRecorder mBgFgBatteryRecoder = new BatteryRecorder(false, "BgFgRecord");
    private final BatteryRecorder mBgTickBatteryRecoder = new BatteryRecorder(false, "BgTickRecord");
    private int mBgBatteryRecordTickTaskDelay = 300000;

    public static void init(Context context) {
        if (sStarted || context == null || !DynamicConstants.needBatteryCanary || GlobalStats.isFirstInstall) {
            return;
        }
        sStarted = true;
        BatteryInfoReceiver batteryInfoReceiver = new BatteryInfoReceiver(context);
        sBatteryInfoReceiver = batteryInfoReceiver;
        batteryInfoReceiver.onStart();
        IDispatcher dispatcher = DispatcherManager.getDispatcher(APMContext.APPLICATION_BACKGROUND_CHANGED_DISPATCHER);
        if (dispatcher instanceof ApplicationBackgroundChangedDispatcher) {
            ((ApplicationBackgroundChangedDispatcher) dispatcher).addListener(new BatteryCanary());
        }
    }

    private void startNextBgBatteryTick() {
        Global.instance().handler().postDelayed(this, this.mBgBatteryRecordTickTaskDelay);
    }

    @Override // com.taobao.monitor.impl.trace.ApplicationBackgroundChangedDispatcher.BackgroundChangedListener
    public void onChanged(int i, long j) {
        if (DynamicConstants.needBatteryCanary) {
            this.mBgFgBatteryRecoder.onNote(i == 0 ? "bg" : "fg");
        }
        if (!DynamicConstants.needBatteryCanary || i != 1) {
            Global.instance().handler().removeCallbacks(this);
        } else {
            this.mBgTickBatteryRecoder.onStart();
            startNextBgBatteryTick();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        this.mBgTickBatteryRecoder.onNote("bg");
        startNextBgBatteryTick();
    }
}
