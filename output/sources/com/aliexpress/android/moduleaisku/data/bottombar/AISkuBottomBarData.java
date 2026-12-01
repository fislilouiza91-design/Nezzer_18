package com.aliexpress.android.moduleaisku.data.bottombar;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AISkuBottomBarData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String bottomBarType;

    @Nullable
    private AISkuBottomBarLeft left;

    @Nullable
    private AISkuBottomBarRight right;

    public AISkuBottomBarLeft getLeft() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2024012201") ? (AISkuBottomBarLeft) iSurgeon.surgeon$dispatch("-2024012201", new Object[]{this}) : this.left;
    }

    public AISkuBottomBarRight getRight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "5917065") ? (AISkuBottomBarRight) iSurgeon.surgeon$dispatch("5917065", new Object[]{this}) : this.right;
    }

    public void setLeft(AISkuBottomBarLeft aISkuBottomBarLeft) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2009723343")) {
            iSurgeon.surgeon$dispatch("2009723343", new Object[]{this, aISkuBottomBarLeft});
        } else {
            this.left = aISkuBottomBarLeft;
        }
    }

    public void setRight(AISkuBottomBarRight aISkuBottomBarRight) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "374599353")) {
            iSurgeon.surgeon$dispatch("374599353", new Object[]{this, aISkuBottomBarRight});
        } else {
            this.right = aISkuBottomBarRight;
        }
    }
}
