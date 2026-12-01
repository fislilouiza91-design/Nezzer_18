package ca;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Lca/f;", "T", "Lva0/c;", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class f<T> extends va0.c<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.e
    public final boolean isEnableThreadSwitchOpt() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "495331975")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("495331975", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
