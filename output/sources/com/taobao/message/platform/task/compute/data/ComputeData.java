package com.taobao.message.platform.task.compute.data;

import android.taobao.windvane.extra.uc.m;
import androidx.annotation.Keep;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.msgboxtree.tree.ContentNode;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Keep
public class ComputeData<T> implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 1;
    private Code code;
    private ContentNode contentNode;
    private T data;
    private Map<Code, T> dataMap = new HashMap();

    public Code getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "3641322") ? (Code) iSurgeon.surgeon$dispatch("3641322", new Object[]{this}) : this.code;
    }

    public ContentNode getContentNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-468512884") ? (ContentNode) iSurgeon.surgeon$dispatch("-468512884", new Object[]{this}) : this.contentNode;
    }

    public T getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "680734928") ? (T) iSurgeon.surgeon$dispatch("680734928", new Object[]{this}) : this.data;
    }

    public Map<Code, T> getDataMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1595577439") ? (Map) iSurgeon.surgeon$dispatch("-1595577439", new Object[]{this}) : this.dataMap;
    }

    public void setCode(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "370697832")) {
            iSurgeon.surgeon$dispatch("370697832", new Object[]{this, code});
        } else {
            this.code = code;
        }
    }

    public void setContentNode(ContentNode contentNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-587391576")) {
            iSurgeon.surgeon$dispatch("-587391576", new Object[]{this, contentNode});
        } else {
            this.contentNode = contentNode;
        }
    }

    public void setData(T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-260611470")) {
            iSurgeon.surgeon$dispatch("-260611470", new Object[]{this, t7});
        } else {
            this.data = t7;
        }
    }

    public void setDataMap(Map<Code, T> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1118435315")) {
            iSurgeon.surgeon$dispatch("-1118435315", new Object[]{this, map});
        } else {
            this.dataMap = map;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "860392516")) {
            return (String) iSurgeon.surgeon$dispatch("860392516", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("ComputeData{data=");
        sb2.append(this.data);
        sb2.append(", dataMap=");
        return m.b(sb2, this.dataMap, '}');
    }
}
