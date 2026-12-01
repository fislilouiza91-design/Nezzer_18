package com.aliexpress.common.util;

import android.media.SoundPool;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static o f25324b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SoundPool f25325a;

    public static o a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "651677888")) {
            return (o) iSurgeon.surgeon$dispatch("651677888", new Object[0]);
        }
        if (f25324b == null) {
            f25324b = new o();
        }
        return f25324b;
    }

    public final void b(AEBasicActivity aEBasicActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "494407417")) {
            iSurgeon.surgeon$dispatch("494407417", new Object[]{this, aEBasicActivity, 2131820544});
            return;
        }
        SoundPool soundPool = new SoundPool(10, 1, 5);
        this.f25325a = soundPool;
        soundPool.load(aEBasicActivity, 2131820544, 1);
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "182321883")) {
            iSurgeon.surgeon$dispatch("182321883", new Object[]{this});
            return;
        }
        SoundPool soundPool = this.f25325a;
        if (soundPool != null) {
            try {
                soundPool.play(1, 1.0f, 1.0f, 0, 0, 1.0f);
            } catch (Exception e12) {
                com.aliexpress.service.utils.l.d("", e12, new Object[0]);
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
            this.f25325a.release();
        } catch (Exception e12) {
            com.aliexpress.service.utils.l.d("", e12, new Object[0]);
        }
    }
}
