package com.ahe.jscore.sdk.module.log;

import androidx.annotation.NonNull;
import androidx.room.RoomDatabase;
import com.ahe.jscore.jni.JSExport;
import com.ahe.jscore.sdk.api.AHEModule;
import com.ahe.jscore.sdk.api.ModuleType;
import com.ahe.jscore.sdk.module.BaseProperty;
import com.ahe.jscore.sdk.util.RVLogUtil;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@AHEModule(moduleType = ModuleType.NORMAL, name = "console", priority = RoomDatabase.MAX_BIND_PARAMETER_CNT)
public class Console extends BaseProperty {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String TAG = "AHE.console";

    @JSExport
    public Console() {
    }

    @NonNull
    private String assembleDisplayString(Object[] objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1387715236")) {
            return (String) iSurgeon.surgeon$dispatch("-1387715236", new Object[]{this, objArr});
        }
        StringBuilder sb2 = new StringBuilder();
        if (objArr != null) {
            for (Object obj : objArr) {
                sb2.append(" ");
                sb2.append(obj);
            }
        }
        return sb2.toString();
    }

    @JSExport
    public void error(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1049120203")) {
            iSurgeon.surgeon$dispatch("1049120203", new Object[]{this, objArr});
        } else {
            RVLogUtil.printErrorLog(RVLogUtil.RVLogType.Console, assembleDisplayString(objArr));
        }
    }

    @JSExport
    public void log(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1513347129")) {
            iSurgeon.surgeon$dispatch("-1513347129", new Object[]{this, objArr});
        } else {
            RVLogUtil.printInfoLog(RVLogUtil.RVLogType.Console, assembleDisplayString(objArr));
        }
    }

    @JSExport
    public void warn(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-702805349")) {
            iSurgeon.surgeon$dispatch("-702805349", new Object[]{this, objArr});
        } else {
            RVLogUtil.printWarnLog(RVLogUtil.RVLogType.Console, assembleDisplayString(objArr));
        }
    }
}
