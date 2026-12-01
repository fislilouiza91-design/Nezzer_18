package com.taobao.message.msgboxtree.tree.sort;

import androidx.annotation.Keep;
import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Keep
public class SortData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String DEFALUT_SORT_PARAM = "viewModifyTime";
    private static final long serialVersionUID = 1;
    private String sortParam = "viewModifyTime";

    public String getSortParam() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "849511081") ? (String) iSurgeon.surgeon$dispatch("849511081", new Object[]{this}) : this.sortParam;
    }

    public void setSortParam(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1400165139")) {
            iSurgeon.surgeon$dispatch("-1400165139", new Object[]{this, str});
        } else {
            this.sortParam = str;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2120081724") ? (String) iSurgeon.surgeon$dispatch("2120081724", new Object[]{this}) : a0.b(new StringBuilder("SortData{sortParam='"), this.sortParam, "'}");
    }
}
