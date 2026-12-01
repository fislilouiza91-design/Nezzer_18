package e00;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.i0;
import kotlin.collections.o0;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Map<String, String> a;

        @NotNull
        public final Set<String> b;

        public a(@NotNull Map<String, String> map, @NotNull Set<String> set) {
            i.f(set, "keysToRemove");
            this.a = map;
            this.b = set;
        }

        @NotNull
        public final Set<String> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1525882464") ? (Set) iSurgeon.surgeon$dispatch("1525882464", new Object[]{this}) : this.b;
        }

        @NotNull
        public final Map<String, String> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "343832921") ? (Map) iSurgeon.surgeon$dispatch("343832921", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1609454225")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1609454225", new Object[]{this, obj})).booleanValue();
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
            return InstrumentAPI.support(iSurgeon, "-1511290808") ? ((Integer) iSurgeon.surgeon$dispatch("-1511290808", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-534850372")) {
                return (String) iSurgeon.surgeon$dispatch("-534850372", new Object[]{this});
            }
            return "Result(rapidParams=" + this.a + ", keysToRemove=" + this.b + ')';
        }
    }

    @NotNull
    public final a a(@NotNull String str, @NotNull String str2, @NotNull Map map, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1468774990")) {
            return (a) iSurgeon.surgeon$dispatch("-1468774990", new Object[]{this, map, str, str2, Boolean.valueOf(z)});
        }
        i.f(map, "currentParams");
        i.f(str, "paramName");
        i.f(str2, "selectedValue");
        LinkedHashMap linkedHashMapS = i0.s(map);
        Set setM0 = y.m0(linkedHashMapS.keySet());
        String str3 = (String) linkedHashMapS.get(str);
        if (str3 != null) {
            List listM = w.M(str3, new String[]{","}, 0, 6);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM) {
                if (!i.a((String) obj, str2)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayListJ0 = y.j0(arrayList);
            if (!z) {
                arrayListJ0.add(str2);
            }
            if (arrayListJ0.isEmpty()) {
                linkedHashMapS.remove(str);
            } else {
                linkedHashMapS.put(str, y.N(arrayListJ0, ",", (String) null, (String) null, (l) null, 62));
            }
        } else if (!z) {
            linkedHashMapS.put(str, str2);
        }
        return new a(i0.q(linkedHashMapS), o0.b(setM0, linkedHashMapS.keySet()));
    }
}
