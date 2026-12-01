package w8;

import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;
import w9.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lw8/a;", "Lw9/b;", "T", "Lw9/a;", "<init>", "()V", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class a<T extends w9.b> extends w9.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public AHEListBean f16755a;

    @Nullable
    public final AHEListBean N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1712018711") ? (AHEListBean) iSurgeon.surgeon$dispatch("1712018711", new Object[]{this}) : this.f16755a;
    }

    @Nullable
    public abstract T O0();

    public final void P0(@Nullable AHEListBean aHEListBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1073307681")) {
            iSurgeon.surgeon$dispatch("1073307681", new Object[]{this, aHEListBean});
        } else {
            this.f16755a = aHEListBean;
        }
    }

    @Override // w9.a
    @Nullable
    public BaseSearchBean getBean() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "181341726") ? (BaseSearchBean) iSurgeon.surgeon$dispatch("181341726", new Object[]{this}) : this.f16755a;
    }
}
