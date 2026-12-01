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

    @NotNull
    public final LinkedHashSet a = new LinkedHashSet();

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1600566253")) {
            iSurgeon.surgeon$dispatch("-1600566253", new Object[]{this});
        } else {
            this.a.clear();
        }
    }

    @Nullable
    public final c b(int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1850463760")) {
            return (c) iSurgeon.surgeon$dispatch("-1850463760", new Object[]{this, str, Integer.valueOf(i)});
        }
        kotlin.jvm.internal.i.f(str, "productId");
        if (str.length() != 0 && this.a.add(str)) {
            return new c(str, i);
        }
        return null;
    }

    @NotNull
    public final List<c> c(int i, int i2, @NotNull List<c> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "385954999")) {
            return (List) iSurgeon.surgeon$dispatch("385954999", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), list});
        }
        kotlin.jvm.internal.i.f(list, "products");
        ArrayList arrayList = new ArrayList();
        for (c cVar : list) {
            int iA = cVar.a();
            c cVarB = (i > iA || iA > i2) ? null : b(cVar.a(), cVar.b());
            if (cVarB != null) {
                arrayList.add(cVarB);
            }
        }
        return arrayList;
    }
}
