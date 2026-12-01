package com.taobao.message.kit.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class IMPreconditions {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    private IMPreconditions() {
        throw new UnsupportedOperationException();
    }

    public static void checkArgument(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1666507862")) {
            iSurgeon.surgeon$dispatch("1666507862", new Object[]{Boolean.valueOf(z12)});
        } else if (!z12) {
            throw new IllegalArgumentException();
        }
    }

    public static <T> T checkNotNull(T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-529539103")) {
            return (T) iSurgeon.surgeon$dispatch("-529539103", new Object[]{t7});
        }
        t7.getClass();
        return t7;
    }
}
