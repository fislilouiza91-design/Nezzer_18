package com.aliexpress.common.util;

import android.media.SoundPool;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static o b;
    public SoundPool a;

    public static o a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "651677888")) {
            return (o) iSurgeon.surgeon$dispatch("651677888", new Object[0]);
        }
        if (b == null) {
            b = new o();
        }
        return b;
    }

    public final void b(AEBasicActivity aEBasicActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "494407417")) {
            iSurgeon.surgeon$dispatch("494407417", new Object[]{this, aEBasicActivity, 2131820544});
            return;
        }
        SoundPool soundPool = new SoundPool(10, 1, 5);
        this.a = soundPool;
        soundPool.load(aEBasicActivity, 2131820544, 1);
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "182321883")) {
            iSurgeon.surgeon$dispatch("182321883", new Object[]{this});
            return;
        }
        SoundPool soundPool = this.a;
        if (soundPool != null) {
            try {
                soundPool.play(1, 1.0f, 1.0f, 0, 0, 1.0f);
            } catch (Exception e) {
                com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
            }
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "913368244")) {
            iSurgeon.surgeon$dispatch("913368244", new Object[]{this});
            return;
        }
        try {
            this.a.release();
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
        }
    }
}
