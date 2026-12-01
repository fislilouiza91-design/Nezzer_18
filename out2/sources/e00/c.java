package e00;

import ah1.e;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.collections.i0;
import kotlin.collections.o;
import kotlin.collections.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a b = new a();

    @NotNull
    public static final Set<String> c = o.A(new String[]{"attr", "cate"});

    @NotNull
    public static final Set<String> d = o.A(new String[]{"last_term_id", "guide_trace_template"});

    @NotNull
    public final oz.a a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Set<String> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-39098452") ? (Set) iSurgeon.surgeon$dispatch("-39098452", new Object[]{this}) : c.d;
        }
    }

    public c(@NotNull oz.a aVar) {
        this.a = aVar;
    }

    @NotNull
    public final e00.a a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Map<String, String> map, @Nullable Map<String, String> map2, boolean z, boolean z2) {
        String strA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2028763119")) {
            return (e00.a) iSurgeon.surgeon$dispatch("2028763119", new Object[]{this, str, str2, str3, map, map2, Boolean.valueOf(z), Boolean.valueOf(z2)});
        }
        if (!this.a.a()) {
            return e00.a.c.a();
        }
        Set<String> set = d;
        if (z) {
            return new e00.a(i0.e(), set);
        }
        Set<String> set2 = c;
        if (!z2 && !y.A(set2, str3)) {
            return e00.a.c.a();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "552669843")) {
            strA = (String) iSurgeon2.surgeon$dispatch("552669843", new Object[]{this, str, str2, str3, Boolean.valueOf(z2)});
        } else {
            strA = ((!z2 && !y.A(set2, str3)) || str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? null : e.a(':', str, str2);
        }
        if (strA == null) {
            return new e00.a(b(map, map2), set);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(b(map, map2));
        linkedHashMap.put("last_term_id", strA);
        return new e00.a(linkedHashMap, EmptySet.INSTANCE);
    }

    @NotNull
    public final Map<String, String> b(@Nullable Map<String, String> map, @Nullable Map<String, String> map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "728911458")) {
            return (Map) iSurgeon.surgeon$dispatch("728911458", new Object[]{this, map, map2});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        if (map2 != null) {
            linkedHashMap.putAll(map2);
        }
        return linkedHashMap;
    }
}
