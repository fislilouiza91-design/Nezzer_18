package com.aliexpress.module.smart.sku.ui.ultronfloors.normal.bottombarV2.data;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class BottomBarData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String bottomBarType;

    @Nullable
    private Left left;

    @Nullable
    private Right right;

    public Left getLeft() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1569547297") ? (Left) iSurgeon.surgeon$dispatch("1569547297", new Object[]{this}) : this.left;
    }

    public Right getRight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-812197427") ? (Right) iSurgeon.surgeon$dispatch("-812197427", new Object[]{this}) : this.right;
    }

    public void setLeft(Left left) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1189386315")) {
            iSurgeon.surgeon$dispatch("1189386315", new Object[]{this, left});
        } else {
            this.left = left;
        }
    }

    public void setRight(Right right) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1004442799")) {
            iSurgeon.surgeon$dispatch("1004442799", new Object[]{this, right});
        } else {
            this.right = right;
        }
    }
}
