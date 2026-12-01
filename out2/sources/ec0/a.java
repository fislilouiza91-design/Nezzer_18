package ec0;

import androidx.lifecycle.v0;
import com.ahe.android.hybridengine.AHEEngineConfig;
import com.ahe.android.hybridengine.AHEngine;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lec0/a;", "Landroidx/lifecycle/v0;", "<init>", "()V", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class a extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final androidx.collection.a a = new androidx.collection.a(1);

    @JvmOverloads
    @NotNull
    public final AHEngine N0(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-326030519")) {
            return (AHEngine) iSurgeon.surgeon$dispatch("-326030519", new Object[]{this, str});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1935730446")) {
            return (AHEngine) iSurgeon2.surgeon$dispatch("-1935730446", new Object[]{this, str});
        }
        androidx.collection.a aVar = this.a;
        if (aVar == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<K, *>");
        }
        if (aVar.containsKey(str)) {
            Object obj = aVar.get(str);
            i.c(obj);
            return (AHEngine) obj;
        }
        aVar.put(str, new AHEngine(new AHEEngineConfig(str)));
        Object obj2 = aVar.get(str);
        i.c(obj2);
        return (AHEngine) obj2;
    }

    public final void onCleared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1696210489")) {
            iSurgeon.surgeon$dispatch("1696210489", new Object[]{this});
            return;
        }
        super.onCleared();
        Iterator it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            ((AHEngine) ((Map.Entry) it.next()).getValue()).B();
        }
    }
}
