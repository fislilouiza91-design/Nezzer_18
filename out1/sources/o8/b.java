package o8;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lo8/b;", "Lw8/a;", "Lla/a;", "<init>", "()V", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b extends w8.a<la.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // w8.a
    public final w9.b O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1305086002")) {
            return (la.a) iSurgeon.surgeon$dispatch("-1305086002", new Object[]{this});
        }
        if (!(getSearchResult() instanceof la.a)) {
            return null;
        }
        w9.b searchResult = getSearchResult();
        if (searchResult instanceof la.a) {
            return (la.a) searchResult;
        }
        return null;
    }
}
