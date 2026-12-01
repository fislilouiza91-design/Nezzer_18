package com.aliexpress.android.aesearch.srp.module.aipanel;

import androidx.lifecycle.a1;
import androidx.lifecycle.v0;
import androidx.lifecycle.w0;
import androidx.lifecycle.z0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.w1;
import kotlinx.coroutines.flow.x1;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AiGuidePanelViewModel extends j00.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final rz.a c;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;

    @Nullable
    public String i;
    public int j;

    @Nullable
    public qz.c k;

    @NotNull
    public final StateFlowImpl s;

    @NotNull
    public final StateFlowImpl t;

    @NotNull
    public final String d = "deepInsight";

    @NotNull
    public Map<String, String> l = i0.e();

    @NotNull
    public Object m = i0.e();

    @NotNull
    public Map<String, String> n = i0.e();

    @NotNull
    public Map<String, ? extends Map<String, String>> o = i0.e();

    @NotNull
    public String p = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String q = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String r = InitSecurityBridge.BLANK_STRING;

    public static final class a implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final rz.a a = new rz.a();

        public final /* synthetic */ v0 a(Class cls, i2.c cVar) {
            return a1.a(this, cls, cVar);
        }

        @NotNull
        public final <T extends v0> T b(@NotNull Class<T> cls) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-250345792")) {
                return (T) iSurgeon.surgeon$dispatch("-250345792", new Object[]{this, cls});
            }
            i.f(cls, "modelClass");
            return new AiGuidePanelViewModel(this.a);
        }
    }

    public AiGuidePanelViewModel(@NotNull rz.a aVar) {
        this.c = aVar;
        StateFlowImpl stateFlowImplA = x1.a((Object) null);
        this.s = stateFlowImplA;
        this.t = stateFlowImplA;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @NotNull
    public final Map<String, String> P0(@NotNull String str) {
        String strA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2044106580")) {
            return (Map) iSurgeon.surgeon$dispatch("-2044106580", new Object[]{this, str});
        }
        boolean z = this.f;
        qz.c cVar = this.k;
        if (cVar == null || (strA = cVar.a()) == null) {
            strA = InitSecurityBridge.BLANK_STRING;
        }
        return this.c.a(z ? 1 : 0, str, strA);
    }

    @NotNull
    public final Map<String, String> S0() {
        String strA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-590134188")) {
            return (Map) iSurgeon.surgeon$dispatch("-590134188", new Object[]{this});
        }
        qz.c cVar = this.k;
        if (cVar == null || (strA = cVar.a()) == null) {
            strA = InitSecurityBridge.BLANK_STRING;
        }
        return this.c.b(strA, this.n);
    }

    @NotNull
    public final Map<String, String> T0(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-765740019") ? (Map) iSurgeon.surgeon$dispatch("-765740019", new Object[]{this, str}) : this.c.e(str, this.n, this.o);
    }

    public final void U0(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-515388709")) {
            iSurgeon.surgeon$dispatch("-515388709", new Object[]{this, str});
            return;
        }
        if (!this.e || this.g) {
            return;
        }
        f.b bVar = new f.b(!this.f, str);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2138275843")) {
            iSurgeon2.surgeon$dispatch("2138275843", new Object[]{this, bVar});
        } else {
            this.s.setValue(bVar);
        }
    }

    public final boolean V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-976544569")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-976544569", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @NotNull
    public final String W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "784282925") ? (String) iSurgeon.surgeon$dispatch("784282925", new Object[]{this}) : this.r;
    }

    @Nullable
    public final qz.c X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "955334936") ? (qz.c) iSurgeon.surgeon$dispatch("955334936", new Object[]{this}) : this.k;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, java.util.Map] */
    @NotNull
    public final String Y0(@NotNull String str) {
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2128201348")) {
            return (String) iSurgeon.surgeon$dispatch("-2128201348", new Object[]{this, str});
        }
        i.f(str, "term");
        String str2 = (String) this.m.get(str);
        if (str2 != null) {
            return str2;
        }
        Iterator it = this.m.entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!t.m((String) ((Map.Entry) next).getKey(), str, true));
        Map.Entry entry = (Map.Entry) next;
        String str3 = entry != null ? (String) entry.getValue() : null;
        return str3 == null ? InitSecurityBridge.BLANK_STRING : str3;
    }

    @Nullable
    public final String Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-771610171") ? (String) iSurgeon.surgeon$dispatch("-771610171", new Object[]{this}) : this.i;
    }

    public final int a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "304464602") ? ((Integer) iSurgeon.surgeon$dispatch("304464602", new Object[]{this})).intValue() : this.j;
    }

    @NotNull
    public final w1<f> b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "250886074") ? (w1) iSurgeon.surgeon$dispatch("250886074", new Object[]{this}) : this.t;
    }

    public final void c1(@NotNull qz.c cVar, @NotNull com.aliexpress.android.aesearch.srp.module.appbar.aifilter.e eVar, @NotNull String str, @NotNull String str2, int i, int i2) {
        Map<String, ? extends Map<String, String>> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-431296009")) {
            iSurgeon.surgeon$dispatch("-431296009", new Object[]{this, cVar, eVar, str, str2, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        i.f(str, "rawQueryStr");
        i.f(str2, "dispQStr");
        if (this.e) {
            return;
        }
        this.k = cVar;
        this.p = str;
        this.q = str2;
        this.r = eVar.X0();
        Map<String, String> mapY0 = eVar.Y0();
        this.l = mapY0;
        Set<String> setKeySet = mapY0.keySet();
        int iA = h0.a(s.m(setKeySet));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Object obj : setKeySet) {
            linkedHashMap.put(obj, eVar.a1((String) obj));
        }
        this.m = linkedHashMap;
        this.n = eVar.V0();
        Set<String> setKeySet2 = this.l.keySet();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-49348265")) {
            map = (Map) iSurgeon2.surgeon$dispatch("-49348265", new Object[]{this, eVar, setKeySet2});
        } else {
            int iA2 = h0.a(s.m(setKeySet2));
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA2 >= 16 ? iA2 : 16);
            for (Object obj2 : setKeySet2) {
                linkedHashMap2.put(obj2, eVar.Z0((String) obj2));
            }
            map = linkedHashMap2;
        }
        this.o = map;
        this.j = (i2 / 2) - i;
        this.e = true;
    }

    public final boolean d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "240137922") ? ((Boolean) iSurgeon.surgeon$dispatch("240137922", new Object[]{this})).booleanValue() : this.h;
    }

    public final void e1(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1276512873")) {
            iSurgeon.surgeon$dispatch("-1276512873", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.f = z;
            this.g = false;
        }
    }

    public final void f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1274372298")) {
            iSurgeon.surgeon$dispatch("-1274372298", new Object[]{this});
            return;
        }
        this.g = true;
        if (this.f) {
            return;
        }
        this.h = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @NotNull
    public final g g1(@NotNull String str) {
        String strA;
        String strA2;
        String strA3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-925366512")) {
            return (g) iSurgeon.surgeon$dispatch("-925366512", new Object[]{this, str});
        }
        String str2 = this.i;
        boolean zA = i.a(str2, str);
        Map<String, String> mapC = null;
        String str3 = InitSecurityBridge.BLANK_STRING;
        if (zA) {
            this.i = null;
            z10.i iVarD = this.c.d(this.p, this.q);
            qz.c cVar = this.k;
            return new g.a(str, this.c.c(str, false, (cVar == null || (strA3 = cVar.a()) == null) ? InitSecurityBridge.BLANK_STRING : strA3, this.n, this.o), iVarD);
        }
        this.i = str;
        z10.i iVarF = this.c.f(str, this.l, this.m, this.p, this.q);
        qz.c cVar2 = this.k;
        Map<String, String> mapC2 = this.c.c(str, true, (cVar2 == null || (strA2 = cVar2.a()) == null) ? InitSecurityBridge.BLANK_STRING : strA2, this.n, this.o);
        if (str2 != null) {
            qz.c cVar3 = this.k;
            if (cVar3 != null && (strA = cVar3.a()) != null) {
                str3 = strA;
            }
            mapC = this.c.c(str2, false, str3, this.n, this.o);
        }
        return new g.b(str, str2, iVarF, mapC2, mapC);
    }

    @Override // wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1480233497") ? (String) iSurgeon.surgeon$dispatch("1480233497", new Object[]{this}) : this.d;
    }

    @Nullable
    public final qz.c h1(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1183951349") ? (qz.c) iSurgeon.surgeon$dispatch("1183951349", new Object[]{this, jSONObject}) : this.c.i(jSONObject);
    }

    public final void i1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1431024819")) {
            iSurgeon.surgeon$dispatch("1431024819", new Object[]{this});
        } else {
            kotlinx.coroutines.f.a(w0.a(this), (z) null, (CoroutineStart) null, new AiGuidePanelViewModel$scheduleAutoExpand$1(this, null), 3);
        }
    }

    public final void j1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-560792909")) {
            iSurgeon.surgeon$dispatch("-560792909", new Object[]{this, str});
            return;
        }
        this.i = str;
        f.a aVar = new f.a(str);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2138275843")) {
            iSurgeon2.surgeon$dispatch("2138275843", new Object[]{this, aVar});
        } else {
            this.s.setValue(aVar);
        }
    }

    public final void m1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1119379341")) {
            iSurgeon.surgeon$dispatch("-1119379341", new Object[]{this});
            return;
        }
        qz.c cVar = this.k;
        if (cVar == null) {
            return;
        }
        this.c.j(cVar.a(), y.i0(this.l.keySet()));
    }
}
