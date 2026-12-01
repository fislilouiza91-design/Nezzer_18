package o40;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final g f63775a = new g();

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "946803147") ? (String) iSurgeon.surgeon$dispatch("946803147", new Object[]{this}) : "isPreloadDBCacheSuccess";
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1240288673") ? (String) iSurgeon.surgeon$dispatch("1240288673", new Object[]{this}) : "isUseCacheParseDataSuccess";
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-626629101") ? (String) iSurgeon.surgeon$dispatch("-626629101", new Object[]{this}) : "cacheRenderTotalCostTime";
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-508135098") ? (String) iSurgeon.surgeon$dispatch("-508135098", new Object[]{this}) : "HomeFragmentResumeCost";
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "938755769") ? (String) iSurgeon.surgeon$dispatch("938755769", new Object[]{this}) : "MainActivityToHomePagerFragmentCreateCost";
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "326842094") ? (String) iSurgeon.surgeon$dispatch("326842094", new Object[]{this}) : "netRenderTotalCostTime";
    }

    @NotNull
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1361251122") ? (String) iSurgeon.surgeon$dispatch("1361251122", new Object[]{this}) : "HomePagerFragmentCreateToHomeFragmentOnCreateRecord";
    }

    @NotNull
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1665617949") ? (String) iSurgeon.surgeon$dispatch("-1665617949", new Object[]{this}) : "HomePagerFragmentCreateToHomeFragmentResumeCost";
    }

    @NotNull
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1477147835") ? (String) iSurgeon.surgeon$dispatch("-1477147835", new Object[]{this}) : "parseCacheDataCost";
    }

    @NotNull
    public final String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "815673199") ? (String) iSurgeon.surgeon$dispatch("815673199", new Object[]{this}) : "preloadParseCacheDataCost";
    }
}
