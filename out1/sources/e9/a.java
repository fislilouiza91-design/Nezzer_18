package e9;

import com.alibaba.aliexpress.android.search.core.header.mindbar.ahe.AHETitleModsBean;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Le9/a;", "Lw9/a;", "<init>", "()V", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a extends w9.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f13070a = "SrpSortBarViewModel_AHE";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public AHETitleModsBean f13071b;

    @Nullable
    public final AHETitleModsBean N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1313555005") ? (AHETitleModsBean) iSurgeon.surgeon$dispatch("1313555005", new Object[]{this}) : this.f13071b;
    }

    public final void O0(@Nullable AHETitleModsBean aHETitleModsBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1322219549")) {
            iSurgeon.surgeon$dispatch("1322219549", new Object[]{this, aHETitleModsBean});
        } else {
            this.f13071b = aHETitleModsBean;
        }
    }

    @Override // w9.a
    @Nullable
    public final BaseSearchBean getBean() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1389985123") ? (BaseSearchBean) iSurgeon.surgeon$dispatch("1389985123", new Object[]{this}) : this.f13071b;
    }

    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1976206169") ? (String) iSurgeon.surgeon$dispatch("1976206169", new Object[]{this}) : this.f13070a;
    }

    public final boolean sameContent(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-847810810")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-847810810", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, "other");
        return super.sameContent(aVar);
    }
}
