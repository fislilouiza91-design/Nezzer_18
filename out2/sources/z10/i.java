package z10;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.v;
import kotlin.collections.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final LinkedHashMap a;

    @NotNull
    public final LinkedHashSet b;

    public i(LinkedHashMap linkedHashMap) {
        this.a = linkedHashMap;
        this.b = new LinkedHashSet();
    }

    @Nullable
    public final String a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1426838861") ? (String) iSurgeon.surgeon$dispatch("1426838861", new Object[]{this, str}) : (String) this.a.get(str);
    }

    @NotNull
    public final Set<String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1112405088") ? (Set) iSurgeon.surgeon$dispatch("-1112405088", new Object[]{this}) : y.m0(this.b);
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1392643018")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1392643018", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @NotNull
    public final void d(@NotNull String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1046608616")) {
        } else {
            v.r(this.b, strArr);
        }
    }

    public final void e(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1633330448")) {
            iSurgeon.surgeon$dispatch("1633330448", new Object[]{this, map});
            return;
        }
        kotlin.jvm.internal.i.f(map, "defaults");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            LinkedHashMap linkedHashMap = this.a;
            if (!linkedHashMap.containsKey(key)) {
                linkedHashMap.put(key, value);
            }
        }
    }

    @NotNull
    public final i f(@NotNull i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1043379619")) {
            return (i) iSurgeon.surgeon$dispatch("1043379619", new Object[]{this, iVar});
        }
        kotlin.jvm.internal.i.f(iVar, "base");
        return new i(i0.s(i0.m(iVar.a, this.a)));
    }

    public final void g(@NotNull String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "990344024")) {
            iSurgeon.surgeon$dispatch("990344024", new Object[]{this, strArr});
            return;
        }
        kotlin.jvm.internal.i.f(strArr, "keys");
        for (String str : strArr) {
            this.a.remove(str);
        }
    }

    public final void h(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1240325169")) {
            iSurgeon.surgeon$dispatch("1240325169", new Object[]{this, str, str2});
            return;
        }
        kotlin.jvm.internal.i.f(str, "key");
        kotlin.jvm.internal.i.f(str2, "value");
        this.a.put(str, str2);
    }

    @NotNull
    public final Map<String, String> i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2020060455") ? (Map) iSurgeon.surgeon$dispatch("-2020060455", new Object[]{this}) : i0.q(this.a);
    }

    public i() {
        this(new LinkedHashMap());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(@NotNull Pair<String, String>... pairArr) {
        this(i0.k((Pair[]) Arrays.copyOf(pairArr, pairArr.length)));
        kotlin.jvm.internal.i.f(pairArr, "pairs");
    }
}
