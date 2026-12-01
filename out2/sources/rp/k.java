package rp;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.cache.upr.UprManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nUprPreLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UprPreLoader.kt\ncom/aliexpress/adc/adapter/inject/preload/UprPreLoader\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,104:1\n215#2,2:105\n215#2,2:107\n*S KotlinDebug\n*F\n+ 1 UprPreLoader.kt\ncom/aliexpress/adc/adapter/inject/preload/UprPreLoader\n*L\n23#1:105,2\n85#1:107,2\n*E\n"})
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final LinkedHashMap a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public h a;

        @Nullable
        public h b;

        @Nullable
        public h c;

        @Nullable
        public final h a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1896618748") ? (h) iSurgeon.surgeon$dispatch("-1896618748", new Object[]{this}) : this.c;
        }

        @Nullable
        public final h b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1247887920") ? (h) iSurgeon.surgeon$dispatch("-1247887920", new Object[]{this}) : this.b;
        }

        @Nullable
        public final h c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1916094331") ? (h) iSurgeon.surgeon$dispatch("1916094331", new Object[]{this}) : this.a;
        }

        @NotNull
        public final e d() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2036345993")) {
                return (e) iSurgeon.surgeon$dispatch("2036345993", new Object[]{this});
            }
            h hVar = this.a;
            return (hVar == null || !hVar.f()) ? new e(new ArrayList(), new ArrayList(), new LinkedHashMap()) : new e(hVar.d(), hVar.e(), hVar.c());
        }

        public final int e() {
            String strB;
            String strB2;
            String strB3;
            int length = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "212239201")) {
                return ((Integer) iSurgeon.surgeon$dispatch("212239201", new Object[]{this})).intValue();
            }
            h hVar = this.a;
            int length2 = (hVar == null || (strB3 = hVar.b()) == null) ? 0 : strB3.length();
            h hVar2 = this.b;
            int length3 = (hVar2 == null || (strB2 = hVar2.b()) == null) ? 0 : strB2.length();
            h hVar3 = this.c;
            if (hVar3 != null && (strB = hVar3.b()) != null) {
                length = strB.length();
            }
            return length2 + length3 + length;
        }

        @NotNull
        public final h f() {
            List<String> listD;
            List<String> listD2;
            List<String> listD3;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2047101448")) {
                return (h) iSurgeon.surgeon$dispatch("2047101448", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder();
            h hVar = this.a;
            sb.append(hVar != null ? hVar.b() : null);
            h hVar2 = this.b;
            sb.append(hVar2 != null ? hVar2.b() : null);
            String string = sb.toString();
            ArrayList arrayList = new ArrayList();
            h hVar3 = this.a;
            if (hVar3 != null && (listD3 = hVar3.d()) != null) {
                arrayList.addAll(listD3);
            }
            h hVar4 = this.b;
            if (hVar4 != null && (listD2 = hVar4.d()) != null) {
                arrayList.addAll(listD2);
            }
            h hVar5 = this.b;
            arrayList.addAll((hVar5 == null || (listD = hVar5.d()) == null) ? EmptyList.INSTANCE : listD);
            return new h(string, arrayList, (List) null, 12);
        }

        public final boolean g() {
            h hVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1466095115")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1466095115", new Object[]{this})).booleanValue();
            }
            h hVar2 = this.a;
            return hVar2 != null && hVar2.f() && (hVar = this.b) != null && hVar.f();
        }

        public final void h(@Nullable h hVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1653945538")) {
                iSurgeon.surgeon$dispatch("1653945538", new Object[]{this, hVar});
            } else {
                this.c = hVar;
            }
        }

        public final void i(@Nullable h hVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1122534642")) {
                iSurgeon.surgeon$dispatch("-1122534642", new Object[]{this, hVar});
            } else {
                this.b = hVar;
            }
        }

        public final void j(@Nullable h hVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "147208747")) {
                iSurgeon.surgeon$dispatch("147208747", new Object[]{this, hVar});
            } else {
                this.a = hVar;
            }
        }
    }

    public k() {
        LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("jsService", new f()), new Pair("cssModule", new rp.a()), new Pair("jsModule", new d())});
        this.a = linkedHashMapK;
        Iterator it = linkedHashMapK.entrySet().iterator();
        while (it.hasNext()) {
            ((c) ((Map.Entry) it.next()).getValue()).c();
        }
    }

    @NotNull
    public final a a(@NotNull com.aliexpress.adc.cache.upr.config.c cVar, @Nullable e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1230734248")) {
            return (a) iSurgeon.surgeon$dispatch("-1230734248", new Object[]{this, cVar, eVar});
        }
        a aVar = new a();
        com.aliexpress.adc.cache.upr.config.b bVarH = UprManager.a.h();
        if (bVarH != null) {
            for (Map.Entry entry : this.a.entrySet()) {
                String str = (String) entry.getKey();
                h hVarF = ((c) entry.getValue()).f(bVarH, cVar, eVar);
                int iHashCode = str.hashCode();
                if (iHashCode != -403079892) {
                    if (iHashCode != 1304118863) {
                        if (iHashCode == 1348060437 && str.equals("jsModule")) {
                            aVar.i(hVarF);
                        }
                    } else if (str.equals("cssModule")) {
                        aVar.h(hVarF);
                    }
                } else if (str.equals("jsService")) {
                    aVar.j(hVarF);
                }
                if (str.equals("jsService") && (hVarF == null || !hVarF.f())) {
                    break;
                }
            }
        }
        return aVar;
    }

    @Nullable
    public final h b(@NotNull com.aliexpress.adc.cache.upr.config.c cVar) {
        c cVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "472329881")) {
            return (h) iSurgeon.surgeon$dispatch("472329881", new Object[]{this, cVar});
        }
        kotlin.jvm.internal.i.f(cVar, "requestPage");
        com.aliexpress.adc.cache.upr.config.b bVarH = UprManager.a.h();
        if (bVarH == null || (cVar2 = (c) this.a.get("jsService")) == null) {
            return null;
        }
        return cVar2.f(bVarH, cVar, null);
    }
}
