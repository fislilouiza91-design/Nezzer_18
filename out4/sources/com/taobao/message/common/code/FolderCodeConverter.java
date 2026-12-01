package com.taobao.message.common.code;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class FolderCodeConverter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static String getFolderId(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1045369415")) {
            return (String) iSurgeon.surgeon$dispatch("-1045369415", new Object[]{code});
        }
        if (code == null) {
            return null;
        }
        return code.getId();
    }
}
