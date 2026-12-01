package com.aliexpress.localprice.impl.model;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class PriceStructureConfig {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public PriceStructure from;

    @Nullable
    public PriceStructure single;

    @Nullable
    public PriceStructure to;
    public boolean useful = false;
    public String version = "";
    public String separatorStr = "";
    public boolean roundOffZero = false;

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1698187718")) {
            return (String) iSurgeon.surgeon$dispatch("1698187718", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("PriceStructureConfig{useful=");
        sb2.append(this.useful);
        sb2.append(", version='");
        sb2.append(this.version);
        sb2.append("', single=");
        sb2.append(this.single);
        sb2.append(", from=");
        sb2.append(this.from);
        sb2.append(", to=");
        sb2.append(this.to);
        sb2.append(", separatorStr='");
        sb2.append(this.separatorStr);
        sb2.append("', roundOffZero=");
        return c.c(sb2, this.roundOffZero, '}');
    }
}
