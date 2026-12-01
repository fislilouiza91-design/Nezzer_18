package com.taobao.message.common.code;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SessionCodeConverter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static String getSessionId(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1967120263")) {
            return (String) iSurgeon.surgeon$dispatch("-1967120263", new Object[]{code});
        }
        if (code == null) {
            return null;
        }
        return code.getId();
    }
}
