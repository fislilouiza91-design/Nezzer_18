package com.alibaba.aliexpresshd.notification.headsup.scene;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class ScenesEvent {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TYPE f10689a;

    public enum TYPE {
        MESSAGE_ARRIVAL,
        DEVICE_SCREEN_ON,
        DEVICE_UN_LOCK,
        APP_SWITCH_TO_BACKGROUND
    }

    public ScenesEvent(@NonNull TYPE type) {
        this.f10689a = type;
    }

    public final TYPE a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-951207493") ? (TYPE) iSurgeon.surgeon$dispatch("-951207493", new Object[]{this}) : this.f10689a;
    }
}
