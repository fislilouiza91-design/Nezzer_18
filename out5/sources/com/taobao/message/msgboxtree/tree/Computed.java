package com.taobao.message.msgboxtree.tree;

import androidx.annotation.Keep;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Keep
public class Computed<T> implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 1;
    private String data;
    private String strategy;

    public Computed() {
    }

    public String getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1995200375") ? (String) iSurgeon.surgeon$dispatch("-1995200375", new Object[]{this}) : this.data;
    }

    public String getStrategy() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2000647122") ? (String) iSurgeon.surgeon$dispatch("2000647122", new Object[]{this}) : this.strategy;
    }

    public void setData(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2014426251")) {
            iSurgeon.surgeon$dispatch("-2014426251", new Object[]{this, str});
        } else {
            this.data = str;
        }
    }

    public void setStrategy(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2008190796")) {
            iSurgeon.surgeon$dispatch("2008190796", new Object[]{this, str});
        } else {
            this.strategy = str;
        }
    }

    public Computed(String str, String str2) {
        this.strategy = str;
        this.data = str2;
    }
}
