package com.taobao.message.ripple.network.clearallremind;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ClearUnreadResult {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String TYPE_IM = "IM";
    public static final String TYPE_IMBA = "IMBA";
    public static final String TYPE_MSG_BOX = "MsgBox";
    public String errorCode;
    public String errorMsg;
    public boolean success;
    public String type;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Type {
    }

    public boolean isIm() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "24461522") ? ((Boolean) iSurgeon.surgeon$dispatch("24461522", new Object[]{this})).booleanValue() : TYPE_IM.equals(this.type);
    }

    public boolean isImba() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2087871987") ? ((Boolean) iSurgeon.surgeon$dispatch("2087871987", new Object[]{this})).booleanValue() : TYPE_IMBA.equals(this.type);
    }

    public boolean isMsgBox() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1049746644") ? ((Boolean) iSurgeon.surgeon$dispatch("-1049746644", new Object[]{this})).booleanValue() : TYPE_MSG_BOX.equals(this.type);
    }
}
