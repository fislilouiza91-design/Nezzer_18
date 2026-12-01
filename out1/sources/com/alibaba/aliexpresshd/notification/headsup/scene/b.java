package com.alibaba.aliexpresshd.notification.headsup.scene;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.alibaba.aliexpresshd.notification.headsup.scene.a
    public final ScenesEvent.TYPE c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "216929027") ? (ScenesEvent.TYPE) iSurgeon.surgeon$dispatch("216929027", new Object[]{this}) : ScenesEvent.TYPE.DEVICE_UN_LOCK;
    }

    @Override // com.alibaba.aliexpresshd.notification.headsup.scene.a
    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "508797847") ? ((Boolean) iSurgeon.surgeon$dispatch("508797847", new Object[]{this})).booleanValue() : ((Boolean) wf.b.e(Boolean.TRUE, "device_unlock_check_app_setting")).booleanValue();
    }

    @Override // com.alibaba.aliexpresshd.notification.headsup.scene.a
    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1942511123") ? ((Boolean) iSurgeon.surgeon$dispatch("1942511123", new Object[]{this})).booleanValue() : ((Boolean) wf.b.e(Boolean.TRUE, "device_unlock_permission")).booleanValue();
    }

    @Override // com.alibaba.aliexpresshd.notification.headsup.scene.a
    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1346293246") ? ((Boolean) iSurgeon.surgeon$dispatch("-1346293246", new Object[]{this})).booleanValue() : ((Boolean) wf.b.e(Boolean.TRUE, "device_unlock_enable")).booleanValue();
    }
}
