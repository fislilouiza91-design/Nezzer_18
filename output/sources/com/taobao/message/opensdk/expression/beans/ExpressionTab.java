package com.taobao.message.opensdk.expression.beans;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ExpressionTab implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String icon;
    private List<ExpressionInfo> list;
    private int localDrawableId;
    private String name;
    private String resUrl;
    private String tag;
    private String type;

    public String getIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1909879787") ? (String) iSurgeon.surgeon$dispatch("-1909879787", new Object[]{this}) : this.icon;
    }

    public List<ExpressionInfo> getList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "194729953") ? (List) iSurgeon.surgeon$dispatch("194729953", new Object[]{this}) : this.list;
    }

    public int getLocalDrawableId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1779174955") ? ((Integer) iSurgeon.surgeon$dispatch("-1779174955", new Object[]{this})).intValue() : this.localDrawableId;
    }

    public String getName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1734479143") ? (String) iSurgeon.surgeon$dispatch("1734479143", new Object[]{this}) : this.name;
    }

    public String getResUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1673238795") ? (String) iSurgeon.surgeon$dispatch("1673238795", new Object[]{this}) : this.resUrl;
    }

    public String getTag() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-449085964") ? (String) iSurgeon.surgeon$dispatch("-449085964", new Object[]{this}) : this.tag;
    }

    public String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-677186474") ? (String) iSurgeon.surgeon$dispatch("-677186474", new Object[]{this}) : this.type;
    }

    public void setIcon(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "630511977")) {
            iSurgeon.surgeon$dispatch("630511977", new Object[]{this, str});
        } else {
            this.icon = str;
        }
    }

    public void setList(List<ExpressionInfo> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1488560139")) {
            iSurgeon.surgeon$dispatch("1488560139", new Object[]{this, list});
        } else {
            this.list = list;
        }
    }

    public void setLocalDrawableId(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1993309397")) {
            iSurgeon.surgeon$dispatch("1993309397", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.localDrawableId = i12;
        }
    }

    public void setName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1936489111")) {
            iSurgeon.surgeon$dispatch("1936489111", new Object[]{this, str});
        } else {
            this.name = str;
        }
    }

    public void setResUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1064296909")) {
            iSurgeon.surgeon$dispatch("-1064296909", new Object[]{this, str});
        } else {
            this.resUrl = str;
        }
    }

    public void setTag(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "381785090")) {
            iSurgeon.surgeon$dispatch("381785090", new Object[]{this, str});
        } else {
            this.tag = str;
        }
    }

    public void setType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "189299016")) {
            iSurgeon.surgeon$dispatch("189299016", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }
}
