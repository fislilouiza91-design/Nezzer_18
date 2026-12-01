package fx;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.parse.CategoryFloorViewModelFactory$1;
import com.aliexpress.android.aesearch.common.floor.product.d;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final kv1.a<wx.a> a;

    @NotNull
    public final LinkedHashMap b;

    public e() {
        this(null);
    }

    public final void a(@NotNull String str, @NotNull kv1.a<? extends wx.a> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-755791179")) {
            iSurgeon.surgeon$dispatch("-755791179", new Object[]{this, str, aVar});
            return;
        }
        i.f(aVar, "creator");
        LinkedHashMap linkedHashMap = this.b;
        if (linkedHashMap.containsKey(str)) {
            return;
        }
        linkedHashMap.put(str, aVar);
    }

    @NotNull
    public final wx.a b(@NotNull String str) {
        wx.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-796708976")) {
            return (wx.a) iSurgeon.surgeon$dispatch("-796708976", new Object[]{this, str});
        }
        kv1.a aVar2 = (kv1.a) this.b.get(str);
        return (aVar2 == null || (aVar = (wx.a) aVar2.invoke()) == null) ? (wx.a) this.a.invoke() : aVar;
    }

    public e(Object obj) {
        CategoryFloorViewModelFactory$1 categoryFloorViewModelFactory$1 = new kv1.a<com.aliexpress.android.aesearch.common.floor.product.d>() { // from class: com.aliexpress.android.aesearch.category.parse.CategoryFloorViewModelFactory$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final d m353invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1100245479") ? (d) iSurgeon.surgeon$dispatch("1100245479", new Object[]{this}) : new d();
            }
        };
        i.f(categoryFloorViewModelFactory$1, "fallback");
        this.a = categoryFloorViewModelFactory$1;
        this.b = new LinkedHashMap();
    }
}
