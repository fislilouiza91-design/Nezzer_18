package com.taobao.message.opensdk.expression.beans;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ExpressionInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String emoticonId;
    private String imgUrl;
    private String key;
    private int localDrawableId;
    private String name;
    private String packId;
    private String smallImgUrl;

    public String getEmoticonId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2103691838") ? (String) iSurgeon.surgeon$dispatch("-2103691838", new Object[]{this}) : this.emoticonId;
    }

    public String getImgUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "332929453") ? (String) iSurgeon.surgeon$dispatch("332929453", new Object[]{this}) : this.imgUrl;
    }

    public String getKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "791374644") ? (String) iSurgeon.surgeon$dispatch("791374644", new Object[]{this}) : this.key;
    }

    public int getLocalDrawableId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-187916806") ? ((Integer) iSurgeon.surgeon$dispatch("-187916806", new Object[]{this})).intValue() : this.localDrawableId;
    }

    public String getName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1722791540") ? (String) iSurgeon.surgeon$dispatch("-1722791540", new Object[]{this}) : this.name;
    }

    public String getPackId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1854940181") ? (String) iSurgeon.surgeon$dispatch("1854940181", new Object[]{this}) : this.packId;
    }

    public String getSmallImgUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1343937384") ? (String) iSurgeon.surgeon$dispatch("1343937384", new Object[]{this}) : this.smallImgUrl;
    }

    public void setEmoticonId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1395146332")) {
            iSurgeon.surgeon$dispatch("1395146332", new Object[]{this, str});
        } else {
            this.emoticonId = str;
        }
    }

    public void setImgUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "335786449")) {
            iSurgeon.surgeon$dispatch("335786449", new Object[]{this, str});
        } else {
            this.imgUrl = str;
        }
    }

    public void setKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "181358274")) {
            iSurgeon.surgeon$dispatch("181358274", new Object[]{this, str});
        } else {
            this.key = str;
        }
    }

    public void setLocalDrawableId(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-217295536")) {
            iSurgeon.surgeon$dispatch("-217295536", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.localDrawableId = i12;
        }
    }

    public void setName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2135280338")) {
            iSurgeon.surgeon$dispatch("2135280338", new Object[]{this, str});
        } else {
            this.name = str;
        }
    }

    public void setPackId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "273478761")) {
            iSurgeon.surgeon$dispatch("273478761", new Object[]{this, str});
        } else {
            this.packId = str;
        }
    }

    public void setSmallImgUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "707401998")) {
            iSurgeon.surgeon$dispatch("707401998", new Object[]{this, str});
        } else {
            this.smallImgUrl = str;
        }
    }
}
