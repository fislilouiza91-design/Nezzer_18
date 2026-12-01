package com.alibaba.aliexpresshd.data.model;

import com.alibaba.analytics.core.model.Log;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import eu0.i;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AgooPushMessageBodyExts extends JSONObject implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public AgooPushMessageBodyExts() {
    }

    public String getFrom() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1384830777") ? (String) iSurgeon.surgeon$dispatch("-1384830777", new Object[]{this}) : getString("from");
    }

    public String getMessageId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1775979323") ? (String) iSurgeon.surgeon$dispatch("1775979323", new Object[]{this}) : getString("messageId");
    }

    public int getPriority() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-650610254")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-650610254", new Object[]{this})).intValue();
        }
        try {
            return getIntValue(Log.FIELD_NAME_PRIORITY);
        } catch (Exception e10) {
            i.a("AgooPushMessageBodyExts_getPriority", e10);
            e10.printStackTrace();
            return 0;
        }
    }

    public String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1633404841") ? (String) iSurgeon.surgeon$dispatch("-1633404841", new Object[]{this}) : getString("type");
    }

    public AgooPushMessageBodyExts(Map<String, Object> map) {
        super(map);
    }
}
