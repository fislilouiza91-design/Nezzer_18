package com.alibaba.sky.auth.user.pojo;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class RpBean implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = -5994001682135639462L;
    private String id;
    private String name;

    public RpBean(String str, String str2) {
        this.name = str;
        this.id = str2;
    }

    public String getId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "312921084") ? (String) iSurgeon.surgeon$dispatch("312921084", new Object[]{this}) : this.id;
    }

    public String getName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "140334060") ? (String) iSurgeon.surgeon$dispatch("140334060", new Object[]{this}) : this.name;
    }

    public void setId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-48028830")) {
            iSurgeon.surgeon$dispatch("-48028830", new Object[]{this, str});
        } else {
            this.id = str;
        }
    }

    public void setName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-237368206")) {
            iSurgeon.surgeon$dispatch("-237368206", new Object[]{this, str});
        } else {
            this.name = str;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1433714537")) {
            return (String) iSurgeon.surgeon$dispatch("-1433714537", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("RpBean{name='");
        sb2.append(this.name);
        sb2.append("', id='");
        return a0.b(sb2, this.id, "'}");
    }

    public RpBean() {
    }
}
