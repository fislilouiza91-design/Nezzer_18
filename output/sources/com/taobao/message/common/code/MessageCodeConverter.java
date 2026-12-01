package com.taobao.message.common.code;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MessageCodeConverter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static String getClientId(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1032255437")) {
            return (String) iSurgeon.surgeon$dispatch("-1032255437", new Object[]{code});
        }
        if (code == null) {
            return null;
        }
        return code.getClientId();
    }

    @Nullable
    public static String getMessageId(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1538352295")) {
            return (String) iSurgeon.surgeon$dispatch("-1538352295", new Object[]{code});
        }
        if (code == null) {
            return null;
        }
        return code.getId();
    }
}
