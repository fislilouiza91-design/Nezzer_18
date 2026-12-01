package com.taobao.message.kit.monitor.trace;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class TracerUtils {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean isLocalDBRelativeStage(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1928256170")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1928256170", new Object[]{str})).booleanValue();
        }
        return TracerConsts.STAGE_LOCAL_LOAD_DB_PRE.equals(str) || TracerConsts.STAGE_LOCAL_LOAD_DB.equals(str);
    }
}
