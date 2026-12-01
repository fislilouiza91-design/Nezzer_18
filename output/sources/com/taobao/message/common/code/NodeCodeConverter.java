package com.taobao.message.common.code;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class NodeCodeConverter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static String getClientNodeId(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1311441990")) {
            return (String) iSurgeon.surgeon$dispatch("1311441990", new Object[]{code});
        }
        if (code == null) {
            return null;
        }
        return code.getClientId();
    }

    @Nullable
    public static String getDataId(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1175778839")) {
            return (String) iSurgeon.surgeon$dispatch("-1175778839", new Object[]{code});
        }
        if (code == null) {
            return null;
        }
        return code.getId();
    }

    @Nullable
    public static String getNodeId(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-911903599")) {
            return (String) iSurgeon.surgeon$dispatch("-911903599", new Object[]{code});
        }
        if (code == null) {
            return null;
        }
        return code.getId();
    }
}
