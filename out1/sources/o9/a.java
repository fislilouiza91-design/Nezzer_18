package o9;

import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends w9.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1674323874")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1674323874", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "545775281")) {
            iSurgeon.surgeon$dispatch("545775281", new Object[]{this, Boolean.FALSE});
        }
    }

    @Override // w9.a
    @Nullable
    public final BaseSearchBean getBean() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1694206422")) {
            return (BaseSearchBean) iSurgeon.surgeon$dispatch("1694206422", new Object[]{this});
        }
        return null;
    }

    public final boolean sameContent(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "406284659")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("406284659", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, "other");
        if (!(aVar instanceof a)) {
            return false;
        }
        return true;
    }

    public final boolean sameItem(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1791306895")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1791306895", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, "other");
        return aVar instanceof a;
    }
}
