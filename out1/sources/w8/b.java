package w8;

import com.alibaba.aliexpress.android.search.core.ahe.CommonAHEModsBean;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lw8/b;", "Lw9/a;", "<init>", "()V", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b extends w9.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f16756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public CommonAHEModsBean f16757b;

    @Nullable
    public final CommonAHEModsBean N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "416268663") ? (CommonAHEModsBean) iSurgeon.surgeon$dispatch("416268663", new Object[]{this}) : this.f16757b;
    }

    public final void O0(@Nullable CommonAHEModsBean commonAHEModsBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "384492469")) {
            iSurgeon.surgeon$dispatch("384492469", new Object[]{this, commonAHEModsBean});
        } else {
            this.f16757b = commonAHEModsBean;
        }
    }

    public final void P0(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1605546139")) {
            iSurgeon.surgeon$dispatch("1605546139", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f16756a = z10;
        }
    }

    @Override // w9.a
    @Nullable
    public final BaseSearchBean getBean() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "530869892") ? (BaseSearchBean) iSurgeon.surgeon$dispatch("530869892", new Object[]{this}) : this.f16757b;
    }

    public final boolean isSticky() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-617113755") ? ((Boolean) iSurgeon.surgeon$dispatch("-617113755", new Object[]{this})).booleanValue() : this.f16756a;
    }
}
