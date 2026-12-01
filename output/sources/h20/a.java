package h20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // h20.c
    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1434629734") ? (String) iSurgeon.surgeon$dispatch("1434629734", new Object[]{this}) : "ES_Country_Region_AB_Loaded";
    }

    @Override // h20.c
    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "8104435") ? (String) iSurgeon.surgeon$dispatch("8104435", new Object[]{this}) : "isESNewStyle";
    }

    @Override // h20.c
    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1457849328") ? (String) iSurgeon.surgeon$dispatch("-1457849328", new Object[]{this}) : "is_spain_region_enable";
    }
}
