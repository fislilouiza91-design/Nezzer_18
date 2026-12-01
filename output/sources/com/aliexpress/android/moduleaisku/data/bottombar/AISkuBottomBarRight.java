package com.aliexpress.android.moduleaisku.data.bottombar;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AISkuBottomBarRight implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String buttonArrangement;

    @Nullable
    private List<AISkuBottomBarButtons> buttons;

    @Nullable
    public Boolean showCoinPromotionMark;

    public String getButtonArrangement() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "613465968") ? (String) iSurgeon.surgeon$dispatch("613465968", new Object[]{this}) : this.buttonArrangement;
    }

    public List<AISkuBottomBarButtons> getButtons() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "621659168") ? (List) iSurgeon.surgeon$dispatch("621659168", new Object[]{this}) : this.buttons;
    }

    public void setButtonArrangement(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1446396666")) {
            iSurgeon.surgeon$dispatch("-1446396666", new Object[]{this, str});
        } else {
            this.buttonArrangement = str;
        }
    }

    public void setButtons(List<AISkuBottomBarButtons> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1193512004")) {
            iSurgeon.surgeon$dispatch("1193512004", new Object[]{this, list});
        } else {
            this.buttons = list;
        }
    }
}
