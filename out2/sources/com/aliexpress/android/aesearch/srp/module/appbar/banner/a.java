package com.aliexpress.android.aesearch.srp.module.appbar.banner;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sz.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/appbar/banner/a;", "Lsz/b;", "<init>", "()V", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class a extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String g = "bigSaleBanner";

    @NotNull
    public final yz.a h = new yz.a();

    @NotNull
    public List<? extends JSONObject> i = EmptyList.INSTANCE;
    public int j = -1;

    @Nullable
    public JSONObject k;

    @Nullable
    public Map<String, String> l;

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
    @Override // sz.b, wx.a
    public final void P0(@NotNull JSONObject jSONObject) {
        EmptyList emptyListD;
        JSONArray jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1576295021")) {
            iSurgeon.surgeon$dispatch("1576295021", new Object[]{this, jSONObject});
            return;
        }
        i.f(jSONObject, "json");
        super.P0(jSONObject);
        JSONObject jSONObject2 = jSONObject.getJSONObject("content");
        if (jSONObject2 == null || (jSONArray = jSONObject2.getJSONArray("elements")) == null) {
            emptyListD = EmptyList.INSTANCE;
        } else {
            emptyListD = new ArrayList();
            for (Object obj : jSONArray) {
                if (obj instanceof JSONObject) {
                    emptyListD.add(obj);
                }
            }
        }
        if (jSONObject2 != null) {
            jSONObject2.getString("bgdImage");
        }
        yz.a aVar = this.h;
        Pair<Integer, JSONObject> pairA = aVar.a(emptyListD);
        Map<String, String> mapE = null;
        if (pairA != null) {
            this.j = ((Number) pairA.getFirst()).intValue();
            this.k = (JSONObject) pairA.getSecond();
            emptyListD = aVar.d(emptyListD);
            try {
                mapE = aVar.e((JSONObject) pairA.getSecond());
            } catch (Throwable unused) {
            }
            this.l = mapE;
        } else {
            this.j = -1;
            this.k = null;
            this.l = null;
        }
        Z0(emptyListD);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1011285802")) {
            iSurgeon2.surgeon$dispatch("-1011285802", new Object[]{this});
        } else {
            setShow(!aVar.c(this.i));
        }
    }

    public final void V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-278301604")) {
            iSurgeon.surgeon$dispatch("-278301604", new Object[]{this});
            return;
        }
        this.j = -1;
        this.k = null;
        this.l = null;
    }

    @Nullable
    public final Map<String, String> W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1756619182") ? (Map) iSurgeon.surgeon$dispatch("1756619182", new Object[]{this}) : this.l;
    }

    public final boolean X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1909772625")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1909772625", new Object[]{this})).booleanValue();
        }
        return this.l != null;
    }

    public final void Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2088934200")) {
            iSurgeon.surgeon$dispatch("-2088934200", new Object[]{this});
            return;
        }
        JSONObject jSONObject = this.k;
        if (jSONObject == null) {
            return;
        }
        Z0(this.h.b(this.i, this.j, jSONObject));
        V0();
    }

    public final void Z0(List<? extends JSONObject> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "503817817")) {
            iSurgeon.surgeon$dispatch("503817817", new Object[]{this, list});
            return;
        }
        this.i = list;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "270373613")) {
            iSurgeon2.surgeon$dispatch("270373613", new Object[]{this, list});
            return;
        }
        JSONObject jSONObjectY0 = y0();
        JSONObject jSONObject = jSONObjectY0 != null ? jSONObjectY0.getJSONObject("content") : null;
        if (jSONObject == null) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.add((JSONObject) it.next());
        }
        jSONObject.put("elements", jSONArray);
    }

    @Override // sz.b, wx.a, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1849686831") ? (String) iSurgeon.surgeon$dispatch("1849686831", new Object[]{this}) : this.g;
    }
}
