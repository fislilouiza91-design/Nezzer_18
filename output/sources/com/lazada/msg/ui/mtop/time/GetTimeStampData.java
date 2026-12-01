package com.lazada.msg.ui.mtop.time;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import sx1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class GetTimeStampData implements a, Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f48116t;

    public String getT() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1626814500") ? (String) iSurgeon.surgeon$dispatch("1626814500", new Object[]{this}) : this.f48116t;
    }

    public void setT(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1795951918")) {
            iSurgeon.surgeon$dispatch("-1795951918", new Object[]{this, str});
        } else {
            this.f48116t = str;
        }
    }
}
