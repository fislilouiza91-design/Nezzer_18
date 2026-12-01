package sa;

import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.aliexpress.android.search.core.sheet.empty.SrpNoItemFoundBean;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lsa/a;", "Lw9/a;", "<init>", "()V", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a extends w9.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public SrpNoItemFoundBean f15793a;

    @Nullable
    public final SrpNoItemFoundBean N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1220361919") ? (SrpNoItemFoundBean) iSurgeon.surgeon$dispatch("-1220361919", new Object[]{this}) : this.f15793a;
    }

    public final void O0(@Nullable SrpNoItemFoundBean srpNoItemFoundBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2116114229")) {
            iSurgeon.surgeon$dispatch("2116114229", new Object[]{this, srpNoItemFoundBean});
        } else {
            this.f15793a = srpNoItemFoundBean;
        }
    }

    @Override // w9.a
    @Nullable
    public final BaseSearchBean getBean() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-529167232") ? (BaseSearchBean) iSurgeon.surgeon$dispatch("-529167232", new Object[]{this}) : this.f15793a;
    }
}
