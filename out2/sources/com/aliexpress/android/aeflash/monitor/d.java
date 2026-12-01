package com.aliexpress.android.aeflash.monitor;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import hv.e;
import hv.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.sequences.v;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements hv.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final d a;

    @NotNull
    public static final ArrayList<hv.b> b;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final String b;

        @NotNull
        public final hv.b c;

        public a(@NotNull String str, @NotNull String str2, @NotNull hv.b bVar) {
            this.a = str;
            this.b = str2;
            this.c = bVar;
        }

        @NotNull
        public final hv.b a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1254825127") ? (hv.b) iSurgeon.surgeon$dispatch("1254825127", new Object[]{this}) : this.c;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1714924604") ? (String) iSurgeon.surgeon$dispatch("-1714924604", new Object[]{this}) : this.b;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1137871295") ? (String) iSurgeon.surgeon$dispatch("-1137871295", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-791032951")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-791032951", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return i.a(this.a, aVar.a) && i.a(this.b, aVar.b) && i.a(this.c, aVar.c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-937955008") ? ((Integer) iSurgeon.surgeon$dispatch("-937955008", new Object[]{this})).intValue() : this.c.hashCode() + d1.a(this.a.hashCode() * 31, 31, this.b);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1935508796")) {
                return (String) iSurgeon.surgeon$dispatch("-1935508796", new Object[]{this});
            }
            return "CollectorSwitcher(key=" + this.a + ", defaultValue=" + this.b + ", collector=" + this.c + ')';
        }
    }

    static {
        d dVar = new d();
        a = dVar;
        b = new ArrayList<>();
        if (Boolean.parseBoolean(com.aliexpress.android.aeflash.ability.switcher.a.a.a("enableEnvInfoCollector", "true"))) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1700086722")) {
                iSurgeon.surgeon$dispatch("-1700086722", new Object[]{dVar});
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(new a("enableActivityInfoCollector", "true", hv.a.a));
            arrayList.add(new a("enableNetworkInfoCollector", "true", hv.c.a));
            arrayList.add(new a("enableThreadInfoCollector", "false", e.a));
            arrayList.add(new a("enableUserLogCollector", "true", f.a));
            arrayList.add(new a("enableSystemInfoCollector", "true", hv.d.a));
            kotlin.sequences.e.a aVar = new kotlin.sequences.e.a(v.f(y.y(arrayList), new l<a, Boolean>() { // from class: com.aliexpress.android.aeflash.monitor.EnvLogCollector$initCollect$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                public final Boolean invoke(@NotNull d.a aVar2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1474920394")) {
                        return (Boolean) iSurgeon2.surgeon$dispatch("1474920394", new Object[]{this, aVar2});
                    }
                    i.f(aVar2, "it");
                    return Boolean.valueOf("true".equals(com.aliexpress.android.aeflash.ability.switcher.a.a.a(aVar2.c(), aVar2.b())));
                }
            }));
            while (aVar.hasNext()) {
                b.add(((a) aVar.next()).a());
            }
        }
    }

    @Override // hv.b
    @NotNull
    public final Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1658096195")) {
            return (Map) iSurgeon.surgeon$dispatch("1658096195", new Object[]{this});
        }
        HashMap map = new HashMap();
        Iterator it = y.y(b).a.iterator();
        while (it.hasNext()) {
            map.putAll(((hv.b) it.next()).a());
        }
        return map;
    }
}
