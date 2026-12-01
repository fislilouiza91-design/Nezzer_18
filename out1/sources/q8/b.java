package q8;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import ia.d;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lq8/b;", "Lw8/a;", "Lia/d;", "<init>", "()V", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b extends w8.a<d> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public String f15424b;

    @Override // w8.a
    public final w9.b O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-436995342")) {
            return (d) iSurgeon.surgeon$dispatch("-436995342", new Object[]{this});
        }
        if (!(getSearchResult() instanceof d)) {
            return null;
        }
        w9.b searchResult = getSearchResult();
        if (searchResult instanceof d) {
            return (d) searchResult;
        }
        return null;
    }

    public final void S0(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1189044948")) {
            iSurgeon.surgeon$dispatch("-1189044948", new Object[]{this, str});
        } else {
            this.f15424b = str;
        }
    }

    public final boolean sameItem(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1418310910")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1418310910", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, "other");
        return (aVar instanceof b) && i.a(((b) aVar).f15424b, this.f15424b);
    }
}
