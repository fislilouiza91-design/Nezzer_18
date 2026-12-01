package com.taobao.message.msgboxtree.remote.mtop.querySessionList;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.ripple.datasource.dataobject.Session;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SessionDO extends Session {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String sessionId;
    private String tag;

    public void setSessionId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-324526314")) {
            iSurgeon.surgeon$dispatch("-324526314", new Object[]{this, str});
        } else {
            this.sessionId = str;
            setSessionCode(new Code(str));
        }
    }

    public void setTag(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-447861907")) {
            iSurgeon.surgeon$dispatch("-447861907", new Object[]{this, str});
        } else {
            this.tag = str;
            setMergeTag(str);
        }
    }
}
