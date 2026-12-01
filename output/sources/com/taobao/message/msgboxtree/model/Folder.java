package com.taobao.message.msgboxtree.model;

import android.taobao.windvane.extra.uc.m;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Folder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String folderId;
    private Map<String, String> localData;
    private Map<String, String> viewData;
    private int viewType;

    public Folder() {
    }

    public String getFolderId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1075387718") ? (String) iSurgeon.surgeon$dispatch("-1075387718", new Object[]{this}) : this.folderId;
    }

    public Map<String, String> getLocalData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-126992741") ? (Map) iSurgeon.surgeon$dispatch("-126992741", new Object[]{this}) : this.localData;
    }

    public Map<String, String> getViewData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1326027435") ? (Map) iSurgeon.surgeon$dispatch("-1326027435", new Object[]{this}) : this.viewData;
    }

    public int getViewType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "310757763") ? ((Integer) iSurgeon.surgeon$dispatch("310757763", new Object[]{this})).intValue() : this.viewType;
    }

    public void setFolderId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1140391268")) {
            iSurgeon.surgeon$dispatch("1140391268", new Object[]{this, str});
        } else {
            this.folderId = str;
        }
    }

    public void setLocalData(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "355682131")) {
            iSurgeon.surgeon$dispatch("355682131", new Object[]{this, map});
        } else {
            this.localData = map;
        }
    }

    public void setViewData(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1431804529")) {
            iSurgeon.surgeon$dispatch("1431804529", new Object[]{this, map});
        } else {
            this.viewData = map;
        }
    }

    public void setViewType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1954338431")) {
            iSurgeon.surgeon$dispatch("1954338431", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.viewType = i12;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "253825383")) {
            return (String) iSurgeon.surgeon$dispatch("253825383", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("Folder{folderId='");
        sb2.append(this.folderId);
        sb2.append("', viewType=");
        sb2.append(this.viewType);
        sb2.append(", viewData=");
        sb2.append(this.viewData);
        sb2.append(", localData=");
        return m.b(sb2, this.localData, '}');
    }

    public Folder(String str, int i12, Map<String, String> map) {
        this.folderId = str;
        this.viewType = i12;
        this.viewData = map;
    }
}
