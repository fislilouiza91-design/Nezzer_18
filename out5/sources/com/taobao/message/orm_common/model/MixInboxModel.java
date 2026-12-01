package com.taobao.message.orm_common.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MixInboxModel {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private long createTime;
    private String data;
    private Long id;
    private String key;
    private long modifyTime;
    private long serverTime;

    public MixInboxModel(Long l, String str, String str2, long j, long j2, long j3) {
        this.id = l;
        this.key = str;
        this.data = str2;
        this.createTime = j;
        this.modifyTime = j2;
        this.serverTime = j3;
    }

    public long getCreateTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1883250881") ? ((Long) iSurgeon.surgeon$dispatch("1883250881", new Object[]{this})).longValue() : this.createTime;
    }

    public String getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1760771572") ? (String) iSurgeon.surgeon$dispatch("1760771572", new Object[]{this}) : this.data;
    }

    public Long getId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-824062374") ? (Long) iSurgeon.surgeon$dispatch("-824062374", new Object[]{this}) : this.id;
    }

    public String getKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2062346571") ? (String) iSurgeon.surgeon$dispatch("2062346571", new Object[]{this}) : this.key;
    }

    public long getModifyTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1182156989") ? ((Long) iSurgeon.surgeon$dispatch("-1182156989", new Object[]{this})).longValue() : this.modifyTime;
    }

    public long getServerTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "612058266") ? ((Long) iSurgeon.surgeon$dispatch("612058266", new Object[]{this})).longValue() : this.serverTime;
    }

    public void setCreateTime(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1606080419")) {
            iSurgeon.surgeon$dispatch("1606080419", new Object[]{this, Long.valueOf(j)});
        } else {
            this.createTime = j;
        }
    }

    public void setData(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1543412886")) {
            iSurgeon.surgeon$dispatch("-1543412886", new Object[]{this, str});
        } else {
            this.data = str;
        }
    }

    public void setId(Long l) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-818823666")) {
            iSurgeon.surgeon$dispatch("-818823666", new Object[]{this, l});
        } else {
            this.id = l;
        }
    }

    public void setKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "926782347")) {
            iSurgeon.surgeon$dispatch("926782347", new Object[]{this, str});
        } else {
            this.key = str;
        }
    }

    public void setModifyTime(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1067716961")) {
            iSurgeon.surgeon$dispatch("1067716961", new Object[]{this, Long.valueOf(j)});
        } else {
            this.modifyTime = j;
        }
    }

    public void setServerTime(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "853815018")) {
            iSurgeon.surgeon$dispatch("853815018", new Object[]{this, Long.valueOf(j)});
        } else {
            this.serverTime = j;
        }
    }

    public MixInboxModel() {
        this.key = "";
    }
}
