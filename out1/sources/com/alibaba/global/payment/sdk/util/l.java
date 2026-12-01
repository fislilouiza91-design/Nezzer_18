package com.alibaba.global.payment.sdk.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.utils.UnifyLog;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(Closeable... closeableArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2114424837")) {
            iSurgeon.surgeon$dispatch("2114424837", new Object[]{closeableArr});
            return;
        }
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (IOException e10) {
                    UnifyLog.e("IOUtils", new String[]{e10.getMessage()});
                }
            }
        }
    }
}
