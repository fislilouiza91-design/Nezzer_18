package com.ahe.android.hybridengine.eventchain;

import android.text.TextUtils;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.monitor.AHETraceUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.FalcoAbilitySpan;
import com.taobao.analysis.v3.FalcoBusinessSpan;
import com.taobao.analysis.v3.FalcoContainerSpan;
import com.taobao.analysis.v3.FalcoStage;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.abilitykit.AKFullTracingRuntimeContext;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f5074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public JSONObject f5075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JSONObject f5076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashMap f5077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AHEAtomicFTData f5078e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AKBaseAbility f5079f;

    public final void a(JSONArray jSONArray, d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-959504946")) {
            iSurgeon.surgeon$dispatch("-959504946", new Object[]{this, jSONArray, dVar});
            return;
        }
        for (int i10 = 0; i10 < jSONArray.size(); i10++) {
            Object obj = jSONArray.get(i10);
            if (obj instanceof JSONObject) {
                b((JSONObject) obj, dVar);
            } else if (obj instanceof JSONArray) {
                a((JSONArray) obj, dVar);
            } else {
                jSONArray.set(i10, c(obj.toString(), dVar));
            }
        }
    }

    public final void b(JSONObject jSONObject, d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1759978180")) {
            iSurgeon.surgeon$dispatch("1759978180", new Object[]{this, jSONObject, dVar});
            return;
        }
        for (Map.Entry<String, Object> entry : jSONObject.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof JSONObject) {
                b((JSONObject) value, dVar);
            } else if (value instanceof JSONArray) {
                a((JSONArray) value, dVar);
            } else {
                Object objC = c(value.toString(), dVar);
                if (objC == null) {
                    jSONObject.put(key, CodeInputView.EMPTY_TEXT);
                } else {
                    jSONObject.put(key, objC);
                }
            }
        }
    }

    public final Object c(String str, d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1567837438")) {
            return iSurgeon.surgeon$dispatch("-1567837438", new Object[]{this, str, dVar});
        }
        return (str.startsWith("@") && str.endsWith("}")) ? dVar.m().b(str).b(null, dVar.e()) : str;
    }

    public final void d(JSONObject jSONObject, JSONObject jSONObject2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-457221260")) {
            iSurgeon.surgeon$dispatch("-457221260", new Object[]{this, jSONObject, jSONObject2});
            return;
        }
        for (Map.Entry<String, Object> entry : jSONObject.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof JSONObject) {
                JSONObject jSONObject3 = new JSONObject();
                d((JSONObject) value, jSONObject3);
                jSONObject2.put(entry.getKey(), (Object) jSONObject3);
            } else if (value instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) value;
                JSONArray jSONArray2 = new JSONArray();
                int size = jSONArray.size();
                for (int i10 = 0; i10 < size; i10++) {
                    JSONObject jSONObject4 = new JSONObject();
                    Object obj = jSONArray.get(i10);
                    if (obj instanceof JSONObject) {
                        d((JSONObject) obj, jSONObject4);
                        jSONArray2.add(jSONObject4);
                    } else if ((obj instanceof String) || (obj instanceof Number)) {
                        jSONArray2.add(obj);
                    } else {
                        String jSONString = JSON.toJSONString(obj);
                        jSONArray2.add(JSON.parse(jSONString));
                        b5.b.a("命中deepClone else逻辑" + jSONString);
                    }
                }
                jSONObject2.put(entry.getKey(), (Object) jSONArray2);
            } else if (entry.getValue() != null) {
                jSONObject2.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public final h e(d dVar, g.a aVar) {
        JSONObject jSONObject;
        FalcoAbilitySpan falcoAbilitySpanB;
        AKFullTracingRuntimeContext aKFullTracingRuntimeContextH;
        JSONObject jSONObject2;
        AHERuntimeContext aHERuntimeContextE;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-403436628")) {
            return (h) iSurgeon.surgeon$dispatch("-403436628", new Object[]{this, dVar, aVar});
        }
        AKAbilityEngine aKAbilityEngineG = dVar.g();
        if (aKAbilityEngineG == null) {
            return h.b(e.f5096c);
        }
        AHETraceUtil.a(2, "AHE-AtomicEvent-Start", " : ", null);
        b5.a.g("execute ", null, this.f5074a, this.f5077d);
        AHETraceUtil.a(2, "AHE-AtomicEvent-构造Node");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1437675533")) {
            iSurgeon2.surgeon$dispatch("1437675533", new Object[]{this});
        } else if (TextUtils.isEmpty(null)) {
            b5.a.f("AHEAtomicEventNode", "eventchain parse event info : atom event content is null");
        } else {
            JSONObject jSONObject5 = new JSONObject();
            d(null, jSONObject5);
            JSONObject jSONObject6 = jSONObject5.getJSONObject("callback");
            if (jSONObject6 != null) {
                this.f5077d = new HashMap();
                for (Map.Entry<String, Object> entry : jSONObject6.entrySet()) {
                    this.f5077d.put(entry.getKey(), entry.getValue() + CodeInputView.EMPTY_TEXT);
                }
            }
            if (jSONObject5.containsKey("params")) {
                this.f5075b = jSONObject5.getJSONObject("params");
                this.f5074a = jSONObject5.getJSONObject("params").toJSONString();
            }
            if (jSONObject5.containsKey("ftData") && (jSONObject = jSONObject5.getJSONObject("ftData")) != null) {
                this.f5078e = new AHEAtomicFTData(jSONObject);
            }
        }
        AHETraceUtil.d(2);
        JSONObject jSONObject7 = this.f5075b;
        AHETraceUtil.a(2, "AHE-AtomicEvent-执行表达式");
        b(jSONObject7, dVar);
        this.f5076c = jSONObject7;
        AHETraceUtil.d(2);
        if (dVar.j() != null && dVar.k() != null && !TextUtils.isEmpty(this.f5078e.d())) {
            c5.a.h(dVar.p());
            FalcoStage falcoStageG = c5.a.g(dVar.k(), this.f5078e.b());
            c5.a.q(falcoStageG);
            dVar.D(falcoStageG);
        }
        if (dVar.j() == null || dVar.k() == null) {
            falcoAbilitySpanB = null;
        } else {
            falcoAbilitySpanB = c5.a.b(c5.a.i(dVar.k()));
            c5.a.p(falcoAbilitySpanB, "AHEEventChain_AbilityName", null);
            if (this.f5078e.e() && (jSONObject4 = this.f5076c) != null) {
                c5.a.m(falcoAbilitySpanB, JSON.toJSONString(jSONObject4));
            }
            if (this.f5078e.e() && (jSONObject3 = this.f5076c) != null) {
                c5.a.m(falcoAbilitySpanB, JSON.toJSONString(jSONObject3));
            }
        }
        if (!TextUtils.isEmpty(this.f5078e.a()) && !"none".equals(this.f5078e.a()) && (aHERuntimeContextE = dVar.e()) != null && aHERuntimeContextE.v().d().s()) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-509582889")) {
                falcoAbilitySpanB = (FalcoAbilitySpan) iSurgeon3.surgeon$dispatch("-509582889", new Object[]{this, dVar});
            } else {
                b5.a.g("Atomic ftData is not null ", this.f5078e);
                if (dVar.e() != null) {
                    if (this.f5078e.a() == "start") {
                        FalcoBusinessSpan falcoBusinessSpanC = c5.a.c(dVar.e().m(), this.f5078e.c());
                        if (falcoBusinessSpanC != null) {
                            dVar.y(falcoBusinessSpanC);
                            c5.a.l(falcoBusinessSpanC);
                            c5.a.p(falcoBusinessSpanC, "AHEEventChain_ChainName", dVar.n());
                            FalcoContainerSpan falcoContainerSpanD = c5.a.d(this.f5078e.c(), falcoBusinessSpanC.context());
                            dVar.z(falcoContainerSpanD);
                            dVar.e().y0(falcoContainerSpanD);
                            c5.a.l(falcoContainerSpanD);
                            FalcoStage falcoStageF = TextUtils.isEmpty(this.f5078e.d()) ? c5.a.f(falcoContainerSpanD) : c5.a.g(falcoContainerSpanD, this.f5078e.b());
                            c5.a.q(falcoStageF);
                            dVar.D(falcoStageF);
                            c5.a.p(c5.a.a(falcoContainerSpanD.context()), "AHEEventChain_AbilityName", null);
                            throw null;
                        }
                    } else if (this.f5078e.a() == "finish") {
                        c5.a.h(dVar.p());
                        f(dVar);
                    }
                }
                falcoAbilitySpanB = null;
            }
        }
        b5.a.g("atomic ", null, this.f5077d);
        if (dVar.j() != null && dVar.k() != null) {
            dVar.a();
        }
        JSONObject object = JSON.parseObject(null);
        object.put("params", (Object) jSONObject7);
        if (falcoAbilitySpanB != null) {
            JSONObject jSONObject8 = object.getJSONObject("params");
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1914755578")) {
                jSONObject2 = (JSONObject) iSurgeon4.surgeon$dispatch("-1914755578", new Object[]{this, jSONObject8});
            } else if (jSONObject8 == null) {
                jSONObject2 = null;
            } else {
                jSONObject2 = new JSONObject();
                for (Map.Entry<String, Object> entry2 : jSONObject8.entrySet()) {
                    String key = entry2.getKey();
                    Object value = entry2.getValue();
                    if (!(value instanceof JSONObject) && !(value instanceof JSONArray)) {
                        jSONObject2.put(key, value);
                    }
                }
            }
            c5.a.p(falcoAbilitySpanB, "AHEEventChain_AbilityParams", JSON.toJSONString(jSONObject2));
        }
        AKBaseAbility ability = aKAbilityEngineG.getAbility("null");
        this.f5079f = ability;
        if (ability == null) {
            AHETraceUtil.d(2);
            return h.b(e.f5094a);
        }
        ability.setAbilitySpan(falcoAbilitySpanB);
        c5.a.p(falcoAbilitySpanB, "AHEEventChain_AbilityType", this.f5079f.getClass().getSimpleName());
        AKIAbilityCallback aKIAbilityCallbackA = new a(this, aVar, dVar).a(falcoAbilitySpanB);
        if (dVar.j() != null && dVar.k() != null && falcoAbilitySpanB != null && (dVar.h() instanceof AKFullTracingRuntimeContext) && (aKFullTracingRuntimeContextH = dVar.h()) != null) {
            aKFullTracingRuntimeContextH.setSpan(falcoAbilitySpanB);
        }
        AKAbilityExecuteResult aKAbilityExecuteResultExecuteWithData = this.f5079f.executeWithData(object, dVar.h(), aKIAbilityCallbackA);
        if (TextUtils.isEmpty(null) && dVar.s() <= 0 && dVar.j() != null && dVar.k() != null) {
            b5.a.f("AHEFullTrace", "EvnetChian finish  ", null);
            f(dVar);
        }
        AHETraceUtil.d(2);
        return h.c(aKAbilityExecuteResultExecuteWithData);
    }

    public final void f(d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "157270661")) {
            iSurgeon.surgeon$dispatch("157270661", new Object[]{this, dVar});
            return;
        }
        b5.a.f("AHEFullTrace", "EventChain finish");
        c5.a.h(dVar.p());
        if (dVar.j() != null) {
            c5.a.k(dVar.j());
        }
        if (dVar.k() != null) {
            c5.a.k(dVar.k());
        }
        dVar.y(null);
        dVar.z(null);
        dVar.c();
    }

    public final Map<String, String> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "527740699") ? (Map) iSurgeon.surgeon$dispatch("527740699", new Object[]{this}) : this.f5077d;
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "962707925")) {
        }
    }

    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-421687747")) {
            return (String) iSurgeon.surgeon$dispatch("-421687747", new Object[]{this});
        }
        return null;
    }

    public final JSONObject j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-61312976") ? (JSONObject) iSurgeon.surgeon$dispatch("-61312976", new Object[]{this}) : this.f5076c;
    }

    public final Long k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2099743111")) {
            return (Long) iSurgeon.surgeon$dispatch("-2099743111", new Object[]{this});
        }
        return null;
    }
}
