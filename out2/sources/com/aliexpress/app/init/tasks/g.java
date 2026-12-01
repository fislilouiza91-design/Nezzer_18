package com.aliexpress.app.init.tasks;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.service.eventcenter.EventCenter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1949445719")) {
            iSurgeon.surgeon$dispatch("-1949445719", new Object[0]);
        } else {
            com.aliexpress.service.utils.l.a(o40.j.a.c0(), "home flow task post delay event", new Object[0]);
            b.b.b("home_event_ui_render_callback_delay_5000ms", SecExceptionCode.SEC_ERROR_ATLAS_ENC, EventCenter.b());
        }
    }
}
