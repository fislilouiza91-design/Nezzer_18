package com.alibaba.aliexpress.android.search.core.compliance;

import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/compliance/d;", "Lw9/a;", "<init>", "()V", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d extends w9.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public RcmdBottomComplianceBean f6955a;

    @Nullable
    public final RcmdBottomComplianceBean N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1666667472") ? (RcmdBottomComplianceBean) iSurgeon.surgeon$dispatch("1666667472", new Object[]{this}) : this.f6955a;
    }

    public final void O0(@Nullable RcmdBottomComplianceBean rcmdBottomComplianceBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1305303234")) {
            iSurgeon.surgeon$dispatch("-1305303234", new Object[]{this, rcmdBottomComplianceBean});
        } else {
            this.f6955a = rcmdBottomComplianceBean;
        }
    }

    @Override // w9.a
    @Nullable
    public final BaseSearchBean getBean() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1898582164") ? (BaseSearchBean) iSurgeon.surgeon$dispatch("-1898582164", new Object[]{this}) : this.f6955a;
    }
}
