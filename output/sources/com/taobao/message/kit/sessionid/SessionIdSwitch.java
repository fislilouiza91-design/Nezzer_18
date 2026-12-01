package com.taobao.message.kit.sessionid;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class SessionIdSwitch {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private static volatile boolean enabled;

    private SessionIdSwitch() {
    }

    public static void adopt(SessionIdPolicy sessionIdPolicy) {
        boolean z12 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2113644662")) {
            iSurgeon.surgeon$dispatch("-2113644662", new Object[]{sessionIdPolicy});
            return;
        }
        if (sessionIdPolicy != null && sessionIdPolicy.status == SessionIdPolicy.Status.AVAILABLE && sessionIdPolicy.mode == SessionIdPolicy.Mode.CIPHER) {
            z12 = true;
        }
        enabled = z12;
    }

    public static boolean isEnabled() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "448833513") ? ((Boolean) iSurgeon.surgeon$dispatch("448833513", new Object[0])).booleanValue() : enabled;
    }
}
