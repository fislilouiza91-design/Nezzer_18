package sp;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.cache.upr.UprManager;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rp.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nReactPreLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReactPreLoader.kt\ncom/aliexpress/adc/adapter/inject/preload/react/ReactPreLoader\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,121:1\n215#2,2:122\n215#2,2:124\n*S KotlinDebug\n*F\n+ 1 ReactPreLoader.kt\ncom/aliexpress/adc/adapter/inject/preload/react/ReactPreLoader\n*L\n22#1:122,2\n102#1:124,2\n*E\n"})
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final LinkedHashMap a;

    @SourceDebugExtension({"SMAP\nReactPreLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReactPreLoader.kt\ncom/aliexpress/adc/adapter/inject/preload/react/ReactPreLoader$ReactPageResult\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,121:1\n1855#2,2:122\n*S KotlinDebug\n*F\n+ 1 ReactPreLoader.kt\ncom/aliexpress/adc/adapter/inject/preload/react/ReactPreLoader$ReactPageResult\n*L\n71#1:122,2\n*E\n"})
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
            return InstrumentAPI.support(iSurgeon, "410491797") ? (h) iSurgeon.surgeon$dispatch("410491797", new Object[]{this}) : this.c;
        }

        @NotNull
        public final String b() {
            List<String> listA;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-752899898")) {
                return (String) iSurgeon.surgeon$dispatch("-752899898", new Object[]{this});
            }
            h hVar = this.b;
            if (hVar == null || (listA = hVar.a()) == null) {
                return InitSecurityBridge.BLANK_STRING;
            }
            StringBuilder sb = new StringBuilder();
            for (String strP : listA) {
                if (t.t(strP, "https:", false)) {
                    strP = t.p(strP, "https:", InitSecurityBridge.BLANK_STRING);
                }
                sb.append("<script src=\"" + strP + "\" crossorigin=\"anonymous\"></script>");
            }
            String string = sb.toString();
            i.e(string, "injectBuilder.toString()");
            return string;
        }

        @Nullable
        public final h c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "795572703") ? (h) iSurgeon.surgeon$dispatch("795572703", new Object[]{this}) : this.b;
        }

        @Nullable
        public final h d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "838864204") ? (h) iSurgeon.surgeon$dispatch("838864204", new Object[]{this}) : this.a;
        }

        @NotNull
        public final rp.e e() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2072735398")) {
                return (rp.e) iSurgeon.surgeon$dispatch("-2072735398", new Object[]{this});
            }
            h hVar = this.a;
            return (hVar == null || !hVar.f()) ? new rp.e(new ArrayList(), new ArrayList(), new LinkedHashMap()) : new rp.e(hVar.d(), hVar.e(), hVar.c());
        }

        public final int f() {
            String strB;
            String strB2;
            String strB3;
            int length = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1140740048")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1140740048", new Object[]{this})).intValue();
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
        public final h g() {
            List<String> listD;
            List<String> listD2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-204405225")) {
                return (h) iSurgeon.surgeon$dispatch("-204405225", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder();
            h hVar = this.a;
            sb.append(hVar != null ? hVar.b() : null);
            h hVar2 = this.b;
            sb.append(hVar2 != null ? hVar2.b() : null);
            String string = sb.toString();
            ArrayList arrayList = new ArrayList();
            h hVar3 = this.a;
            if (hVar3 != null && (listD2 = hVar3.d()) != null) {
                arrayList.addAll(listD2);
            }
            h hVar4 = this.b;
            if (hVar4 != null && (listD = hVar4.d()) != null) {
                arrayList.addAll(listD);
            }
            return new h(string, arrayList, (List) null, 12);
        }

        public final boolean h() {
            h hVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1666839782")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1666839782", new Object[]{this})).booleanValue();
            }
            h hVar2 = this.a;
            return hVar2 != null && hVar2.f() && (hVar = this.b) != null && hVar.f();
        }

        public final void i(@Nullable h hVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "159928401")) {
                iSurgeon.surgeon$dispatch("159928401", new Object[]{this, hVar});
            } else {
                this.c = hVar;
            }
        }

        public final void j(@Nullable h hVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2095202527")) {
                iSurgeon.surgeon$dispatch("2095202527", new Object[]{this, hVar});
            } else {
                this.b = hVar;
            }
        }

        public final void k(@Nullable h hVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1112813178")) {
                iSurgeon.surgeon$dispatch("1112813178", new Object[]{this, hVar});
            } else {
                this.a = hVar;
            }
        }
    }

    public e() {
        LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("jsService", new b()), new Pair("cssModule", new rp.a()), new Pair("jsModule", new sp.a())});
        this.a = linkedHashMapK;
        Iterator it = linkedHashMapK.entrySet().iterator();
        while (it.hasNext()) {
            ((rp.c) ((Map.Entry) it.next()).getValue()).c();
        }
    }

    @NotNull
    public final a a(@NotNull com.aliexpress.adc.cache.upr.config.c cVar, @Nullable rp.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1458430863")) {
            return (a) iSurgeon.surgeon$dispatch("1458430863", new Object[]{this, cVar, eVar});
        }
        a aVar = new a();
        com.aliexpress.adc.cache.upr.config.b bVarH = UprManager.a.h();
        if (bVarH != null) {
            for (Map.Entry entry : this.a.entrySet()) {
                String str = (String) entry.getKey();
                h hVarF = ((rp.c) entry.getValue()).f(bVarH, cVar, eVar);
                int iHashCode = str.hashCode();
                if (iHashCode != -403079892) {
                    if (iHashCode != 1304118863) {
                        if (iHashCode == 1348060437 && str.equals("jsModule")) {
                            aVar.j(hVarF);
                        }
                    } else if (str.equals("cssModule")) {
                        aVar.i(hVarF);
                    }
                } else if (str.equals("jsService")) {
                    aVar.k(hVarF);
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
        rp.c cVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1254041806")) {
            return (h) iSurgeon.surgeon$dispatch("-1254041806", new Object[]{this, cVar});
        }
        i.f(cVar, "requestPage");
        com.aliexpress.adc.cache.upr.config.b bVarH = UprManager.a.h();
        if (bVarH == null || (cVar2 = (rp.c) this.a.get("jsService")) == null) {
            return null;
        }
        return cVar2.f(bVarH, cVar, null);
    }
}
