package com.taobao.message.msgboxtree.tree.sort.linear;

import androidx.annotation.Keep;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Keep
public class LinearChildSortData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int DIRECTION_POSITIVE = 0;
    public static final int DIRECTION_REVERSE = 1;
    private static final long serialVersionUID = 1;
    private int direction;

    public int getDirection() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-131799540") ? ((Integer) iSurgeon.surgeon$dispatch("-131799540", new Object[]{this})).intValue() : this.direction;
    }

    public void setDirection(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1622231426")) {
            iSurgeon.surgeon$dispatch("-1622231426", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.direction = i12;
        }
    }
}
