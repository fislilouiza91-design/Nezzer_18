package ly;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final LinkedHashMap<String, kv1.a<a>> a = new LinkedHashMap<>();

    @NotNull
    public final LinkedHashMap<String, a> b = new LinkedHashMap<>();

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1894419316")) {
            iSurgeon.surgeon$dispatch("1894419316", new Object[]{this});
            return;
        }
        LinkedHashMap<String, a> linkedHashMap = this.b;
        Collection<a> collectionValues = linkedHashMap.values();
        i.e(collectionValues, "modules.values");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((a) it.next()).b();
        }
        linkedHashMap.clear();
    }

    @Nullable
    public final <T extends a> T b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1280064777")) {
            return (T) iSurgeon.surgeon$dispatch("1280064777", new Object[]{this, str});
        }
        a aVar = this.b.get(str);
        if (aVar instanceof a) {
            return (T) aVar;
        }
        return null;
    }

    public final void c(@NotNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-996141460")) {
            iSurgeon.surgeon$dispatch("-996141460", new Object[]{this, bVar});
            return;
        }
        for (Map.Entry<String, kv1.a<a>> entry : this.a.entrySet()) {
            String key = entry.getKey();
            a aVar = (a) entry.getValue().invoke();
            aVar.a(bVar);
            this.b.put(key, aVar);
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1573834200")) {
            iSurgeon.surgeon$dispatch("1573834200", new Object[]{this});
            return;
        }
        Collection<a> collectionValues = this.b.values();
        i.e(collectionValues, "modules.values");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((a) it.next()).h();
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1102960849")) {
            iSurgeon.surgeon$dispatch("-1102960849", new Object[]{this});
            return;
        }
        Collection<a> collectionValues = this.b.values();
        i.e(collectionValues, "modules.values");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((a) it.next()).i();
        }
    }

    public final void f(@NotNull String str, @NotNull kv1.a<? extends a> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1709116745")) {
            iSurgeon.surgeon$dispatch("1709116745", new Object[]{this, str, aVar});
        } else {
            i.f(aVar, "factory");
            this.a.put(str, aVar);
        }
    }
}
