package com.alibaba.aliexpresshd.push.pojo;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class NotificationRevokeResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String revoke;
    private String revokeType;
    private List<String> types;

    public String getRevoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1121662735") ? (String) iSurgeon.surgeon$dispatch("-1121662735", new Object[]{this}) : this.revoke;
    }

    public String getRevokeType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1269327797") ? (String) iSurgeon.surgeon$dispatch("-1269327797", new Object[]{this}) : this.revokeType;
    }

    public List<String> getTypes() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-231422261") ? (List) iSurgeon.surgeon$dispatch("-231422261", new Object[]{this}) : this.types;
    }

    public void setRevoke(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1806898419")) {
            iSurgeon.surgeon$dispatch("-1806898419", new Object[]{this, str});
        } else {
            this.revoke = str;
        }
    }

    public void setRevokeType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1490627827")) {
            iSurgeon.surgeon$dispatch("1490627827", new Object[]{this, str});
        } else {
            this.revokeType = str;
        }
    }

    public void setTypes(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-555027975")) {
            iSurgeon.surgeon$dispatch("-555027975", new Object[]{this, list});
        } else {
            this.types = list;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1139653965")) {
            return (String) iSurgeon.surgeon$dispatch("1139653965", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("NotificationRevokeResult{types=");
        sb2.append(this.types);
        sb2.append(", revoke='");
        sb2.append(this.revoke);
        sb2.append("', revokeType='");
        return a0.b(sb2, this.revokeType, "'}");
    }
}
