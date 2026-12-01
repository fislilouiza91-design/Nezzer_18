package e00;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final C0104a c = new C0104a();

    @NotNull
    public static final a d = new a(i0.e(), EmptySet.INSTANCE);

    @NotNull
    public final Map<String, String> a;

    @NotNull
    public final Set<String> b;

    /* JADX INFO: renamed from: e00.a$a, reason: collision with other inner class name */
    public static final class C0104a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final a a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1028894561") ? (a) iSurgeon.surgeon$dispatch("1028894561", new Object[]{this}) : a.d;
        }
    }

    public a(@NotNull Map<String, String> map, @NotNull Set<String> set) {
        i.f(map, "params");
        i.f(set, "removeKeys");
        this.a = map;
        this.b = set;
    }

    @NotNull
    public final Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2118185874") ? (Map) iSurgeon.surgeon$dispatch("-2118185874", new Object[]{this}) : this.a;
    }

    @NotNull
    public final Set<String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1464162218") ? (Set) iSurgeon.surgeon$dispatch("-1464162218", new Object[]{this}) : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "989659446")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("989659446", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.a, aVar.a) && i.a(this.b, aVar.b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1806573805") ? ((Integer) iSurgeon.surgeon$dispatch("1806573805", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1726347959")) {
            return (String) iSurgeon.surgeon$dispatch("1726347959", new Object[]{this});
        }
        return "PassthroughResult(params=" + this.a + ", removeKeys=" + this.b + ')';
    }
}
