package ua;

import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.aliexpress.android.search.core.tab.RcmdTabBean;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.taobao.android.ultron.datamodel.imp.DMComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lua/d;", "Lw9/a;", "<init>", "()V", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d extends w9.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public RcmdTabBean f16472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public DMComponent f16473b;

    @Nullable
    public final RcmdTabBean N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1822329786") ? (RcmdTabBean) iSurgeon.surgeon$dispatch("1822329786", new Object[]{this}) : this.f16472a;
    }

    @Nullable
    public final ia.d O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1483848464")) {
            return (ia.d) iSurgeon.surgeon$dispatch("1483848464", new Object[]{this});
        }
        if (!(getSearchResult() instanceof ia.d)) {
            return null;
        }
        w9.b searchResult = getSearchResult();
        i.d(searchResult, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.core.net.rcmd.RcmdResult");
        return (ia.d) searchResult;
    }

    public final void P0(@Nullable RcmdTabBean rcmdTabBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1623361326")) {
            iSurgeon.surgeon$dispatch("-1623361326", new Object[]{this, rcmdTabBean});
        } else {
            this.f16472a = rcmdTabBean;
        }
    }

    public final void S0(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "695407939")) {
            iSurgeon.surgeon$dispatch("695407939", new Object[]{this, obj});
        } else {
            this.f16473b = (DMComponent) obj;
        }
    }

    @Override // w9.a
    @Nullable
    public final BaseSearchBean getBean() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1992806233") ? (BaseSearchBean) iSurgeon.surgeon$dispatch("-1992806233", new Object[]{this}) : this.f16472a;
    }

    @Nullable
    public final Object getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-119709729") ? iSurgeon.surgeon$dispatch("-119709729", new Object[]{this}) : this.f16473b;
    }

    public final boolean sameItem(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1944926688")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1944926688", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, "other");
        return sameFloor((IAncItemModel) aVar);
    }
}
