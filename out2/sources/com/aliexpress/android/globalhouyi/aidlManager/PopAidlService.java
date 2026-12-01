package com.aliexpress.android.globalhouyi.aidlManager;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PopAidlService extends Service {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1823772642") ? (IBinder) iSurgeon.surgeon$dispatch("-1823772642", new Object[]{this, intent}) : new PopBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2042662941")) {
            iSurgeon.surgeon$dispatch("-2042662941", new Object[]{this});
        } else {
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "151627526") ? ((Integer) iSurgeon.surgeon$dispatch("151627526", new Object[]{this, intent, Integer.valueOf(i), Integer.valueOf(i2)})).intValue() : super.onStartCommand(intent, i, i2);
    }
}
