package tx;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltx/b;", "Lwx/a;", "<init>", "()V", "harness-ae-search-common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class b extends wx.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String e = "viewMore";

    @Override // wx.a, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1840807450") ? (String) iSurgeon.surgeon$dispatch("-1840807450", new Object[]{this}) : this.e;
    }
}
