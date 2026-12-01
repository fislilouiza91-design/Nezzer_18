package com.aliexpress.module.update.service.pojo;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class UpdateInfo2 implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int MODE_FORCE = 1;
    public static final int MODE_REMIND = 0;
    public JSONObject content;
    public String details;
    public String downloadUrl;
    public int mode;
    public long remindPeriod;
    public String title;
    public int type;
    public String url;
    public String version;

    public boolean isBeta() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1402715698")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1402715698", new Object[]{this})).booleanValue();
        }
        return this.type == 0;
    }

    public boolean isForce() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-852673755")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-852673755", new Object[]{this})).booleanValue();
        }
        return this.mode == 1;
    }
}
