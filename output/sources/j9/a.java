package j9;

import com.alibaba.aliexpress.android.search.core.header.suggest.SrpSuggestBarBean;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lj9/a;", "Lw9/a;", "<init>", "()V", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a extends w9.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f56981a = "SrpSuggestBarViewModel";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public SrpSuggestBarBean f56982b;

    public final void N0(@Nullable SrpSuggestBarBean srpSuggestBarBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-932980869")) {
            iSurgeon.surgeon$dispatch("-932980869", new Object[]{this, srpSuggestBarBean});
        } else {
            this.f56982b = srpSuggestBarBean;
        }
    }

    @Override // w9.a
    @Nullable
    public final BaseSearchBean getBean() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "712389002") ? (BaseSearchBean) iSurgeon.surgeon$dispatch("712389002", new Object[]{this}) : this.f56982b;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1761913344") ? (String) iSurgeon.surgeon$dispatch("-1761913344", new Object[]{this}) : this.f56981a;
    }
}
