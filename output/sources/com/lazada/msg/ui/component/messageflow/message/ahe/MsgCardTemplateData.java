package com.lazada.msg.ui.component.messageflow.message.ahe;

import androidx.annotation.NonNull;
import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MsgCardTemplateData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String AHE_STORE_INFO_FOLLOW_STORE = "im_ahe_store_operation_follow";
    public static final String AHE_STORE_INFO_NEW_ARRIVE_PRODUCTS = "im_ahe_store_marketing_info_new_arrive";
    private static final long serialVersionUID = 7100409904939224200L;
    private String name;
    private String url;
    private long version;

    public MsgCardTemplateData() {
    }

    public String getName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-992667444") ? (String) iSurgeon.surgeon$dispatch("-992667444", new Object[]{this}) : this.name;
    }

    public String getUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1155157244") ? (String) iSurgeon.surgeon$dispatch("-1155157244", new Object[]{this}) : this.url;
    }

    public long getVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "96335367") ? ((Long) iSurgeon.surgeon$dispatch("96335367", new Object[]{this})).longValue() : this.version;
    }

    public void setName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1000676462")) {
            iSurgeon.surgeon$dispatch("-1000676462", new Object[]{this, str});
        } else {
            this.name = str;
        }
    }

    public void setUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-31588110")) {
            iSurgeon.surgeon$dispatch("-31588110", new Object[]{this, str});
        } else {
            this.url = str;
        }
    }

    public void setVersion(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1214690949")) {
            iSurgeon.surgeon$dispatch("1214690949", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.version = j12;
        }
    }

    @NonNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2097944503")) {
            return (String) iSurgeon.surgeon$dispatch("2097944503", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("MsgCardTemplateData{name='");
        sb2.append(this.name);
        sb2.append("', version=");
        sb2.append(this.version);
        sb2.append(", url='");
        return a0.b(sb2, this.url, "'}");
    }

    public MsgCardTemplateData(String str, long j12, String str2) {
        this.name = str;
        this.version = j12;
        this.url = str2;
    }
}
