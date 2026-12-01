package r8;

import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import ia.d;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lr8/c;", "Lw8/a;", "Lia/d;", "<init>", "()V", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class c extends w8.a<d> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public IDMComponent f15625b;

    @Override // w8.a
    public final w9.b O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1112600122")) {
            return (d) iSurgeon.surgeon$dispatch("1112600122", new Object[]{this});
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

    public final void S0(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "900402009")) {
            iSurgeon.surgeon$dispatch("900402009", new Object[]{this, obj});
        } else {
            this.f15625b = (IDMComponent) obj;
        }
    }

    @Nullable
    public final Object getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2103660297") ? iSurgeon.surgeon$dispatch("2103660297", new Object[]{this}) : this.f15625b;
    }

    @NotNull
    public final String getViewTypeId() {
        String originItemType;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1959037881")) {
            return (String) iSurgeon.surgeon$dispatch("-1959037881", new Object[]{this});
        }
        AHEListBean aHEListBeanN0 = N0();
        return (aHEListBeanN0 == null || (originItemType = aHEListBeanN0.getOriginItemType()) == null) ? super.getViewTypeId() : originItemType;
    }

    public final boolean sameContent(@NotNull dt.a aVar) {
        AHEListBean aHEListBeanN0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "738182616")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("738182616", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, "other");
        AHEListBean aHEListBeanN1 = N0();
        JSONObject model = null;
        JSONObject model2 = aHEListBeanN1 != null ? aHEListBeanN1.getModel() : null;
        c cVar = aVar instanceof c ? (c) aVar : null;
        if (cVar != null && (aHEListBeanN0 = cVar.N0()) != null) {
            model = aHEListBeanN0.getModel();
        }
        return i.a(model2, model);
    }

    public final boolean sameItem(@NotNull dt.a aVar) {
        AHEListBean aHEListBeanN0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "612872778")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("612872778", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, "other");
        boolean z10 = aVar instanceof c;
        if (z10) {
            AHEListBean aHEListBeanN1 = N0();
            String productId = null;
            String productId2 = aHEListBeanN1 != null ? aHEListBeanN1.getProductId() : null;
            c cVar = z10 ? (c) aVar : null;
            if (cVar != null && (aHEListBeanN0 = cVar.N0()) != null) {
                productId = aHEListBeanN0.getProductId();
            }
            if (i.a(productId2, productId)) {
                return true;
            }
        }
        return false;
    }
}
