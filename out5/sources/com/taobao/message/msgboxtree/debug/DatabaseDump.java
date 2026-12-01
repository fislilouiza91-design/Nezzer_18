package com.taobao.message.msgboxtree.debug;

import android.taobao.windvane.embed.a;
import android.taobao.windvane.extra.uc.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DatabaseDump {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final boolean DEBUG = false;
    private static final String FILE_NAME = "ampData";

    private String getAmpDatabaseFilePath(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1371803406")) {
            return (String) iSurgeon.surgeon$dispatch("-1371803406", new Object[]{this, str});
        }
        String path = Env.getApplication().getDatabasePath(a.c("RippleDB_", str)).getPath();
        if (u.c(path)) {
            return path;
        }
        return null;
    }

    public void packAndUpload(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1069074535")) {
            iSurgeon.surgeon$dispatch("1069074535", new Object[]{this, str});
        }
    }
}
