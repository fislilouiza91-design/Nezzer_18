package py;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final LinkedHashSet f66043a = new LinkedHashSet();

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1600566253")) {
            iSurgeon.surgeon$dispatch("-1600566253", new Object[]{this});
        } else {
            this.f66043a.clear();
        }
    }

    @Nullable
    public final c b(int i12, @NotNull String productId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1850463760")) {
            return (c) iSurgeon.surgeon$dispatch("-1850463760", new Object[]{this, productId, Integer.valueOf(i12)});
        }
        kotlin.jvm.internal.i.f(productId, "productId");
        if (productId.length() != 0 && this.f66043a.add(productId)) {
            return new c(productId, i12);
        }
        return null;
    }

    @NotNull
    public final List<c> c(int i12, int i13, @NotNull List<c> products) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "385954999")) {
            return (List) iSurgeon.surgeon$dispatch("385954999", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), products});
        }
        kotlin.jvm.internal.i.f(products, "products");
        ArrayList arrayList = new ArrayList();
        for (c cVar : products) {
            int iA = cVar.a();
            c cVarB = (i12 > iA || iA > i13) ? null : b(cVar.a(), cVar.b());
            if (cVarB != null) {
                arrayList.add(cVarB);
            }
        }
        return arrayList;
    }
}
