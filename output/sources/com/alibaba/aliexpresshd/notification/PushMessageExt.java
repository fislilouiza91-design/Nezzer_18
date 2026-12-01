package com.alibaba.aliexpresshd.notification;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.api.pojo.PushMessage;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PushMessageExt extends PushMessage {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean enableHeadsup = false;
    public Map<String, String> exts;
    public String messageId;
    public String sound;

    public Map<String, String> getExts() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "520196809") ? (Map) iSurgeon.surgeon$dispatch("520196809", new Object[]{this}) : this.exts;
    }

    public void setExts(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-348780163")) {
            iSurgeon.surgeon$dispatch("-348780163", new Object[]{this, map});
        } else {
            this.exts = map;
        }
    }
}
