package com.aliexpress.module.placeorder.biz.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ProductPriceContainer implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private Map<String, Price> children;

    @Nullable
    private List<String> displayPriceKeys;

    @Nullable
    public Map<String, Price> getChildren() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "545199250") ? (Map) iSurgeon.surgeon$dispatch("545199250", new Object[]{this}) : this.children;
    }

    @Nullable
    public List<String> getDisplayPriceKeys() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-831765050") ? (List) iSurgeon.surgeon$dispatch("-831765050", new Object[]{this}) : this.displayPriceKeys;
    }

    public void setChildren(@Nullable Map<String, Price> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-689710380")) {
            iSurgeon.surgeon$dispatch("-689710380", new Object[]{this, map});
        } else {
            this.children = map;
        }
    }

    public void setDisplayPriceKeys(@Nullable List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1773527238")) {
            iSurgeon.surgeon$dispatch("1773527238", new Object[]{this, list});
        } else {
            this.displayPriceKeys = list;
        }
    }
}
