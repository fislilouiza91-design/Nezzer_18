package com.taobao.message.kit.sessionid;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class SessionIdFormat {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    private SessionIdFormat() {
    }

    public static SessionIdPolicy.Mode classify(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "553965804")) {
            return (SessionIdPolicy.Mode) iSurgeon.surgeon$dispatch("553965804", new Object[]{str});
        }
        if (str == null || str.length() == 0) {
            return null;
        }
        return str.indexOf(35) >= 0 ? SessionIdPolicy.Mode.PLAIN : SessionIdPolicy.Mode.CIPHER;
    }

    public static boolean matches(String str, SessionIdPolicy.Mode mode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-539510311")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-539510311", new Object[]{str, mode})).booleanValue();
        }
        return mode != null && classify(str) == mode;
    }
}
