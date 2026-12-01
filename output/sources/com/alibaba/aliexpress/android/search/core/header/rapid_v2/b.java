package com.alibaba.aliexpress.android.search.core.header.rapid_v2;

import com.alibaba.aliexpress.android.search.core.header.rapid.SrpRapidFilterBean;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/header/rapid_v2/b;", "Lw9/a;", "<init>", "()V", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b extends w9.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f9101a = "SrpRapidViewModel";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public SrpRapidFilterBean f9102b;

    @Nullable
    public final SrpRapidFilterBean N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2038808544") ? (SrpRapidFilterBean) iSurgeon.surgeon$dispatch("-2038808544", new Object[]{this}) : this.f9102b;
    }

    public final void O0(@Nullable SrpRapidFilterBean srpRapidFilterBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "122530434")) {
            iSurgeon.surgeon$dispatch("122530434", new Object[]{this, srpRapidFilterBean});
        } else {
            this.f9102b = srpRapidFilterBean;
        }
    }

    @Override // w9.a
    @Nullable
    public final BaseSearchBean getBean() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1162259282") ? (BaseSearchBean) iSurgeon.surgeon$dispatch("1162259282", new Object[]{this}) : this.f9102b;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "845634504") ? (String) iSurgeon.surgeon$dispatch("845634504", new Object[]{this}) : this.f9101a;
    }
}
