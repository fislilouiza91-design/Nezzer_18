package com.ahe.android.hybridengine.customevent;

import android.taobao.windvane.jsbridge.WVPluginManager;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.g;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class AHECustomEventCenter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f5047a = f.b(new a<Map<Integer, Pair<? extends WeakReference<AHERuntimeContext>, ? extends List<? extends String>>>>() { // from class: com.ahe.android.hybridengine.customevent.AHECustomEventCenter$referenceMap$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Map<Integer, Pair<WeakReference<AHERuntimeContext>, List<String>>> invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "498813175") ? (Map) iSurgeon.surgeon$dispatch("498813175", new Object[]{this}) : new LinkedHashMap();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final e f5048b = f.b(new a<Map<String, JSONObject>>() { // from class: com.ahe.android.hybridengine.customevent.AHECustomEventCenter$eventDataCache$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Map<String, JSONObject> invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-676483798") ? (Map) iSurgeon.surgeon$dispatch("-676483798", new Object[]{this}) : new LinkedHashMap();
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final e f5049c = f.b(new a<JSONObject>() { // from class: com.ahe.android.hybridengine.customevent.AHECustomEventCenter$msg$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final JSONObject m99invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-960760536")) {
                return (JSONObject) iSurgeon.surgeon$dispatch("-960760536", new Object[]{this});
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "custom_event");
            return jSONObject;
        }
    });

    public final void a(@NotNull JSONObject jSONObject, @NotNull String str) {
        AHERuntimeContext aHERuntimeContext;
        g gVarV;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1643329109")) {
            iSurgeon.surgeon$dispatch("-1643329109", new Object[]{this, str, jSONObject});
            return;
        }
        i.f(str, WVPluginManager.KEY_NAME);
        b().put("params", jSONObject);
        jSONObject.put("eventName", str);
        ISurgeon iSurgeon2 = $surgeonFlag;
        (InstrumentAPI.support(iSurgeon2, "-1265000352") ? (Map) iSurgeon2.surgeon$dispatch("-1265000352", new Object[]{this}) : (Map) this.f5048b.getValue()).put(str, jSONObject);
        ISurgeon iSurgeon3 = $surgeonFlag;
        for (Map.Entry entry : (InstrumentAPI.support(iSurgeon3, "-1365740499") ? (Map) iSurgeon3.surgeon$dispatch("-1365740499", new Object[]{this}) : (Map) this.f5047a.getValue()).entrySet()) {
            if (((List) ((Pair) entry.getValue()).getSecond()).contains(str) && (aHERuntimeContext = (AHERuntimeContext) ((WeakReference) ((Pair) entry.getValue()).getFirst()).get()) != null && (gVarV = aHERuntimeContext.v()) != null) {
                AHERuntimeContext aHERuntimeContext2 = (AHERuntimeContext) ((WeakReference) ((Pair) entry.getValue()).getFirst()).get();
                gVarV.f(aHERuntimeContext2 == null ? null : aHERuntimeContext2.T(), b());
            }
        }
    }

    public final JSONObject b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1908888768") ? (JSONObject) iSurgeon.surgeon$dispatch("1908888768", new Object[]{this}) : (JSONObject) this.f5049c.getValue();
    }

    @NotNull
    public final JSONObject c(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1229163705")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1229163705", new Object[]{this, str});
        }
        if (str == null || str.length() == 0) {
            return b();
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "custom_event");
        ISurgeon iSurgeon2 = $surgeonFlag;
        jSONObject.put("params", (InstrumentAPI.support(iSurgeon2, "-1265000352") ? (Map) iSurgeon2.surgeon$dispatch("-1265000352", new Object[]{this}) : (Map) this.f5048b.getValue()).get(str));
        return jSONObject;
    }

    public final void d(@NotNull String str, @NotNull AHERuntimeContext aHERuntimeContext) {
        List list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1025698590")) {
            iSurgeon.surgeon$dispatch("1025698590", new Object[]{this, str, aHERuntimeContext});
            return;
        }
        i.f(str, WVPluginManager.KEY_NAME);
        i.f(aHERuntimeContext, "context");
        int iHashCode = aHERuntimeContext.hashCode();
        ISurgeon iSurgeon2 = $surgeonFlag;
        Map map = InstrumentAPI.support(iSurgeon2, "-1365740499") ? (Map) iSurgeon2.surgeon$dispatch("-1365740499", new Object[]{this}) : (Map) this.f5047a.getValue();
        Integer numValueOf = Integer.valueOf(iHashCode);
        WeakReference weakReference = new WeakReference(aHERuntimeContext);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-405131612")) {
            list = (List) iSurgeon3.surgeon$dispatch("-405131612", new Object[]{this, str});
        } else {
            ArrayList arrayList = new ArrayList();
            for (String str2 : w.M(str, new String[]{","}, 0, 6)) {
                if (str2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                arrayList.add(w.X(str2).toString());
            }
            list = arrayList;
        }
        map.put(numValueOf, new Pair(weakReference, list));
    }
}
