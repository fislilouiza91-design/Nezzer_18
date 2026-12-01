package com.aliexpress.module.settings.safefilter;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class InputFormatRule implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 1;

    @JSONField(name = "reg")
    public String reg;

    @JSONField(name = "regOpts")
    public String regOpts;

    @JSONField(name = "result")
    public String result;

    public boolean isGlobal() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1045128975")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1045128975", new Object[]{this})).booleanValue();
        }
        String str = this.regOpts;
        return str != null && str.contains("g");
    }
}
