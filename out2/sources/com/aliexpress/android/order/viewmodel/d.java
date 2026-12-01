package com.aliexpress.android.order.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends u implements x70.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String a;

    @Nullable
    public final String b;

    @Nullable
    public final x70.a c;

    @Nullable
    public final x70.o d;

    @Nullable
    public final String e;
    public boolean f;

    @Nullable
    public com.aliexpress.android.order.ui.c0 g;

    public d(@NotNull IGalaxyComponent iGalaxyComponent) {
        JSONObject jSONObject;
        Object obj;
        x70.a aVar;
        JSONObject jSONObject2;
        Object obj2;
        x70.o oVar;
        Set<String> setKeySet;
        super(iGalaxyComponent);
        JSONObject fields = iGalaxyComponent.getFields();
        this.a = fields != null ? fields.getString("title") : null;
        this.b = fields != null ? fields.getString("content") : null;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "268396532")) {
            aVar = (x70.a) iSurgeon.surgeon$dispatch("268396532", new Object[]{this, fields});
        } else {
            if (fields != null) {
                try {
                    jSONObject = fields.getJSONObject("buttonVO");
                } catch (Throwable th) {
                    obj = Result.constructor-impl(kotlin.g.a(th));
                }
            } else {
                jSONObject = null;
            }
            if (jSONObject == null) {
                aVar = null;
            } else {
                obj = Result.constructor-impl(new x70.a(jSONObject.getString(AEDetailRichTextBannerItem.TYPE_TEXT), jSONObject.getString("href"), jSONObject.getString("actionType"), jSONObject.getString("bgColor"), jSONObject.getString("textColor")));
                aVar = (x70.a) (Result.isFailure-impl(obj) ? null : obj);
            }
        }
        this.c = aVar;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1605156949")) {
            oVar = (x70.o) iSurgeon2.surgeon$dispatch("-1605156949", new Object[]{this, fields});
        } else {
            if (fields != null) {
                try {
                    jSONObject2 = fields.getJSONObject("utParams");
                } catch (Throwable th2) {
                    obj2 = Result.constructor-impl(kotlin.g.a(th2));
                }
            } else {
                jSONObject2 = null;
            }
            if (jSONObject2 == null) {
                oVar = null;
            } else {
                JSONObject jSONObject3 = jSONObject2.getJSONObject("args");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (jSONObject3 != null && (setKeySet = jSONObject3.keySet()) != null) {
                    for (String str : setKeySet) {
                        String string = jSONObject3.getString(str);
                        if (string != null) {
                            kotlin.jvm.internal.i.e(str, "key");
                            linkedHashMap.put(str, string);
                        }
                    }
                }
                String string2 = jSONObject2.getString("expName");
                String str2 = InitSecurityBridge.BLANK_STRING;
                string2 = string2 == null ? InitSecurityBridge.BLANK_STRING : string2;
                String string3 = jSONObject2.getString("clickName");
                if (string3 != null) {
                    str2 = string3;
                }
                obj2 = Result.constructor-impl(new x70.o(string2, str2, linkedHashMap));
                oVar = (x70.o) (Result.isFailure-impl(obj2) ? null : obj2);
            }
        }
        this.d = oVar;
        this.e = fields != null ? fields.getString("sheetUrl") : null;
        this.f = fields != null ? fields.getBooleanValue("autoOpenSheet") : false;
    }

    @Override // x70.c
    public final boolean I0(@NotNull x70.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "282091909")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("282091909", new Object[]{this, fVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(fVar, "event");
        return false;
    }

    public final boolean N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-394780453") ? ((Boolean) iSurgeon.surgeon$dispatch("-394780453", new Object[]{this})).booleanValue() : this.f;
    }

    @Nullable
    public final x70.a O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-332343125") ? (x70.a) iSurgeon.surgeon$dispatch("-332343125", new Object[]{this}) : this.c;
    }

    @Nullable
    public final String P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1719608125") ? (String) iSurgeon.surgeon$dispatch("-1719608125", new Object[]{this}) : this.e;
    }

    @Nullable
    public final x70.o S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1866297426") ? (x70.o) iSurgeon.surgeon$dispatch("-1866297426", new Object[]{this}) : this.d;
    }

    public final void T0() {
        r rVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1799807452")) {
            iSurgeon.surgeon$dispatch("1799807452", new Object[]{this});
            return;
        }
        com.aliexpress.android.order.ui.c0 c0Var = this.g;
        if (c0Var != null && (rVarB = c0Var.b()) != null) {
            rVarB.l(this);
        }
        this.g = null;
    }

    public final void U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "35830097")) {
            iSurgeon.surgeon$dispatch("35830097", new Object[]{this, Boolean.FALSE});
        } else {
            this.f = false;
        }
    }

    public final void V0(@NotNull com.aliexpress.android.order.ui.c0 c0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2049536407")) {
            iSurgeon.surgeon$dispatch("-2049536407", new Object[]{this, c0Var});
            return;
        }
        kotlin.jvm.internal.i.f(c0Var, "ctx");
        this.g = c0Var;
        c0Var.b().f(this, this);
    }

    @Nullable
    public final String getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1484328796") ? (String) iSurgeon.surgeon$dispatch("1484328796", new Object[]{this}) : this.b;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-290038341") ? (String) iSurgeon.surgeon$dispatch("-290038341", new Object[]{this}) : this.a;
    }
}
