package h20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // h20.c
    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "641325244") ? (String) iSurgeon.surgeon$dispatch("641325244", new Object[]{this}) : "ME_Country_Region_AB_Loaded";
    }

    @Override // h20.c
    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1113269155") ? (String) iSurgeon.surgeon$dispatch("-1113269155", new Object[]{this}) : "isSANewStyle";
    }

    @Override // h20.c
    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-993870874") ? (String) iSurgeon.surgeon$dispatch("-993870874", new Object[]{this}) : "is_middle_east_region_enable";
    }
}
