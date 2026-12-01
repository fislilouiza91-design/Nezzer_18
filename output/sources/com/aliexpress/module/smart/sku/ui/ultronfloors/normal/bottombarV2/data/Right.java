package com.aliexpress.module.smart.sku.ui.ultronfloors.normal.bottombarV2.data;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class Right implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String buttonArrangement;

    @Nullable
    private List<Buttons> buttons;

    @Nullable
    public Boolean showCoinPromotionMark;

    public String getButtonArrangement() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-366754523") ? (String) iSurgeon.surgeon$dispatch("-366754523", new Object[]{this}) : this.buttonArrangement;
    }

    public List<Buttons> getButtons() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "106688853") ? (List) iSurgeon.surgeon$dispatch("106688853", new Object[]{this}) : this.buttons;
    }

    public void setButtonArrangement(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1768460815")) {
            iSurgeon.surgeon$dispatch("-1768460815", new Object[]{this, str});
        } else {
            this.buttonArrangement = str;
        }
    }

    public void setButtons(List<Buttons> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1885665873")) {
            iSurgeon.surgeon$dispatch("-1885665873", new Object[]{this, list});
        } else {
            this.buttons = list;
        }
    }
}
