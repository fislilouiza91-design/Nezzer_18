package m8;

import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import w9.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lm8/a;", "Lw8/a;", "Lx9/a;", "<init>", "()V", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class a extends w8.a<x9.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // w8.a
    public final b O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-981436230")) {
            return (x9.a) iSurgeon.surgeon$dispatch("-981436230", new Object[]{this});
        }
        if (!(getSearchResult() instanceof x9.a)) {
            return null;
        }
        b searchResult = getSearchResult();
        if (searchResult instanceof x9.a) {
            return (x9.a) searchResult;
        }
        return null;
    }

    public final boolean sameContent(@NotNull dt.a aVar) {
        AHEListBean aHEListBeanN0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1268840216")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1268840216", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, "other");
        AHEListBean aHEListBeanN1 = N0();
        JSONObject model = null;
        JSONObject model2 = aHEListBeanN1 != null ? aHEListBeanN1.getModel() : null;
        a aVar2 = aVar instanceof a ? (a) aVar : null;
        if (aVar2 != null && (aHEListBeanN0 = aVar2.N0()) != null) {
            model = aHEListBeanN0.getModel();
        }
        return i.a(model2, model);
    }

    public final boolean sameItem(@NotNull dt.a aVar) {
        AHEListBean aHEListBeanN0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1771440394")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1771440394", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, "other");
        boolean z10 = aVar instanceof a;
        if (z10) {
            AHEListBean aHEListBeanN1 = N0();
            String productId = null;
            String productId2 = aHEListBeanN1 != null ? aHEListBeanN1.getProductId() : null;
            a aVar2 = z10 ? (a) aVar : null;
            if (aVar2 != null && (aHEListBeanN0 = aVar2.N0()) != null) {
                productId = aHEListBeanN0.getProductId();
            }
            if (i.a(productId2, productId)) {
                return true;
            }
        }
        return false;
    }
}
