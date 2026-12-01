package com.taobao.message.msgboxtree.util;

import androidx.annotation.Keep;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Keep
public final class PropertyKey implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int TYPE_LOCAL_DATA = 1;
    public static final int TYPE_NORMAL = 0;
    private static final long serialVersionUID = 1;
    private String key;
    private int type;

    public PropertyKey(String str) {
        this.type = 0;
        this.key = str;
    }

    public String getKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1703699857") ? (String) iSurgeon.surgeon$dispatch("-1703699857", new Object[]{this}) : this.key;
    }

    public int getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2040855629") ? ((Integer) iSurgeon.surgeon$dispatch("-2040855629", new Object[]{this})).intValue() : this.type;
    }

    public PropertyKey(int i12, String str) {
        this.type = i12;
        this.key = str;
    }
}
