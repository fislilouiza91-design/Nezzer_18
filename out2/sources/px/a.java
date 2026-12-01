package px;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final nx.a a;

    @NotNull
    public final Lambda b;

    public a(@NotNull nx.a aVar, @NotNull kv1.a aVar2) {
        i.f(aVar2, "isDebug");
        this.a = aVar;
        this.b = (Lambda) aVar2;
    }

    @NotNull
    public final Map<String, String> a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-820551067")) {
            return (Map) iSurgeon.surgeon$dispatch("-820551067", new Object[]{this, str});
        }
        if (!((Boolean) this.b.invoke()).booleanValue()) {
            return i0.e();
        }
        nx.a aVar = this.a;
        String strA = aVar.a();
        if (strA.length() > 0 && !w.M(strA, new String[]{","}, 0, 6).contains(str)) {
            return i0.e();
        }
        List<ox.a> listC = aVar.c();
        ArrayList<ox.a> arrayList = new ArrayList();
        for (Object obj : listC) {
            ox.a aVar2 = (ox.a) obj;
            if (aVar2.a().length() > 0 && aVar2.b().length() > 0) {
                arrayList.add(obj);
            }
        }
        int iA = h0.a(s.m(arrayList));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (ox.a aVar3 : arrayList) {
            Pair pair = new Pair(aVar3.a(), aVar3.b());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-749468733")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-749468733", new Object[]{this})).booleanValue();
        }
        if (((Boolean) this.b.invoke()).booleanValue()) {
            return this.a.d();
        }
        return false;
    }
}
