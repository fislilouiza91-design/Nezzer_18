package va;

import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.aliexpress.android.search.core.title.RcmdTitleBean;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lva/b;", "Lw9/a;", "<init>", "()V", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b extends w9.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public RcmdTitleBean f16660a;

    @Nullable
    public final RcmdTitleBean N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2086803438") ? (RcmdTitleBean) iSurgeon.surgeon$dispatch("-2086803438", new Object[]{this}) : this.f16660a;
    }

    public final void O0(@Nullable RcmdTitleBean rcmdTitleBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1347883730")) {
            iSurgeon.surgeon$dispatch("-1347883730", new Object[]{this, rcmdTitleBean});
        } else {
            this.f16660a = rcmdTitleBean;
        }
    }

    @Override // w9.a
    @Nullable
    public final BaseSearchBean getBean() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1626416763") ? (BaseSearchBean) iSurgeon.surgeon$dispatch("-1626416763", new Object[]{this}) : this.f16660a;
    }

    public final boolean sameContent(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-934260188")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-934260188", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, "other");
        if (aVar instanceof b) {
            b bVar = (b) aVar;
            RcmdTitleBean rcmdTitleBean = bVar.f16660a;
            String str = rcmdTitleBean != null ? rcmdTitleBean.title : null;
            RcmdTitleBean rcmdTitleBean2 = this.f16660a;
            if (i.a(str, rcmdTitleBean2 != null ? rcmdTitleBean2.title : null)) {
                RcmdTitleBean rcmdTitleBean3 = bVar.f16660a;
                String str2 = rcmdTitleBean3 != null ? rcmdTitleBean3.textColor : null;
                RcmdTitleBean rcmdTitleBean4 = this.f16660a;
                if (i.a(str2, rcmdTitleBean4 != null ? rcmdTitleBean4.textColor : null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean sameItem(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1608554114")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1608554114", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, "other");
        return aVar instanceof b;
    }
}
