package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUProperty;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b2 extends q0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IGalaxyComponent d;
    public final JSONObject e;

    @Nullable
    public final JSONObject f;

    @Nullable
    public final JSONArray g;
    public final boolean h;
    public final int i;

    @Nullable
    public final List<GalaxySKUPropertyValue> j;
    public final boolean k;

    @Nullable
    public final String l;

    @Nullable
    public final String m;

    @Nullable
    public final String n;

    @Nullable
    public final JSONObject o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull AISkuPanelViewModel aISkuPanelViewModel) {
        Object next;
        List<GalaxySKUPropertyValue> propValues;
        kotlin.l lVar;
        Object objD;
        Object obj;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONArray jSONArray;
        String string;
        super(iGalaxyComponent, aISkuPanelViewModel);
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuViewModel");
        this.d = iGalaxyComponent;
        JSONObject fields = iGalaxyComponent.getFields();
        if (fields != null) {
            fields.getString("selectedSkuId");
        }
        JSONObject fields2 = iGalaxyComponent.getFields();
        if (fields2 != null) {
            fields2.getBooleanValue("selectedSkuSaleable");
        }
        JSONObject fields3 = iGalaxyComponent.getFields();
        this.e = fields3;
        if (fields3 != null && (jSONArray = fields3.getJSONArray("skuProperties")) != null) {
            Iterator it = jSONArray.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                JSONObject jSONObject5 = next instanceof JSONObject ? (JSONObject) next : null;
                if (jSONObject5 != null && (string = jSONObject5.getString("countryList")) != null && string.length() > 0) {
                    break;
                }
            }
        } else {
            next = null;
            break;
        }
        JSONObject jSONObject6 = next instanceof JSONObject ? (JSONObject) next : null;
        this.f = jSONObject6;
        this.g = jSONObject6 != null ? jSONObject6.getJSONArray("skuPropertyValues") : null;
        JSONObject fields4 = this.d.getFields();
        Boolean bool = fields4 != null ? fields4.getBoolean("showLongImage") : null;
        this.h = bool == null ? false : bool.booleanValue();
        JSONObject fields5 = this.d.getFields();
        Integer integer = (fields5 == null || (jSONObject4 = fields5.getJSONObject("extraInfo")) == null) ? null : jSONObject4.getInteger("skuCountThreshold4ShowSmallImage");
        this.i = integer == null ? 20 : integer.intValue();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1823500658")) {
            propValues = (List) iSurgeon.surgeon$dispatch("-1823500658", new Object[]{this});
        } else {
            try {
                List list = (List) N0().e3().d();
                if (list != null) {
                    com.aliexpress.android.moduleaisku.util.t tVar = com.aliexpress.android.moduleaisku.util.t.a;
                    androidx.lifecycle.e0<JSONObject> e0VarO2 = N0().o2();
                    if (!(e0VarO2 instanceof androidx.lifecycle.d0) || e0VarO2.e()) {
                        objD = e0VarO2.d();
                    } else {
                        LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
                        Object obj2 = linkedHashMap.get(JSONObject.class);
                        if (obj2 == null) {
                            obj2 = a2.a;
                            linkedHashMap.put(JSONObject.class, obj2);
                        }
                        androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj2;
                        e0VarO2.g(f0Var);
                        objD = e0VarO2.d();
                        e0VarO2.k(f0Var);
                    }
                    Iterator it2 = com.aliexpress.android.moduleaisku.util.x.a.b(list, tVar.b((JSONObject) objD), (JSONObject) N0().o2().d()).iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            GalaxySKUProperty galaxySKUProperty = (GalaxySKUProperty) it2.next();
                            Iterator<GalaxySKUPropertyValue> it3 = galaxySKUProperty.getPropValues().iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    if (it3.next().useImageType()) {
                                        propValues = galaxySKUProperty.getPropValues();
                                    }
                                }
                            }
                        } else {
                            lVar = kotlin.l.a;
                        }
                    }
                } else {
                    lVar = null;
                }
                Result.constructor-impl(lVar);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
            propValues = null;
        }
        this.j = propValues;
        this.k = (propValues != null ? propValues.size() : 0) <= this.i;
        JSONObject fields6 = this.d.getFields();
        this.l = (fields6 == null || (jSONObject3 = fields6.getJSONObject("materialMap")) == null) ? null : jSONObject3.getString("cautionIcon");
        JSONObject fields7 = this.d.getFields();
        this.m = (fields7 == null || (jSONObject2 = fields7.getJSONObject("materialMap")) == null) ? null : jSONObject2.getString("cautionText");
        JSONObject fields8 = this.d.getFields();
        this.n = (fields8 == null || (jSONObject = fields8.getJSONObject("materialMap")) == null) ? null : jSONObject.getString("unfoldIcon");
        try {
            JSONObject jSONObject7 = this.e;
            obj = Result.constructor-impl(jSONObject7 != null ? jSONObject7.getJSONObject("extraInfo") : null);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        this.o = (JSONObject) (Result.isFailure-impl(obj) ? null : obj);
    }

    @Nullable
    public final String O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "685961763") ? (String) iSurgeon.surgeon$dispatch("685961763", new Object[]{this}) : this.l;
    }

    @Nullable
    public final String P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1751082793") ? (String) iSurgeon.surgeon$dispatch("-1751082793", new Object[]{this}) : this.m;
    }

    @Nullable
    public final JSONObject S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1903808931") ? (JSONObject) iSurgeon.surgeon$dispatch("1903808931", new Object[]{this}) : this.o;
    }

    public final boolean T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1190072843") ? ((Boolean) iSurgeon.surgeon$dispatch("-1190072843", new Object[]{this})).booleanValue() : this.k;
    }

    public final boolean U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "377214243") ? ((Boolean) iSurgeon.surgeon$dispatch("377214243", new Object[]{this})).booleanValue() : this.h;
    }

    @Nullable
    public final JSONObject V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-533542639") ? (JSONObject) iSurgeon.surgeon$dispatch("-533542639", new Object[]{this}) : this.f;
    }

    @Nullable
    public final JSONArray W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1181198033") ? (JSONArray) iSurgeon.surgeon$dispatch("1181198033", new Object[]{this}) : this.g;
    }

    @Nullable
    public final String X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1071247786") ? (String) iSurgeon.surgeon$dispatch("1071247786", new Object[]{this}) : this.n;
    }

    @NotNull
    public final IGalaxyComponent getComponent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "430783159") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("430783159", new Object[]{this}) : this.d;
    }
}
