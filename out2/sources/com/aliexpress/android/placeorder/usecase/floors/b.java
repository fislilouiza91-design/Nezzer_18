package com.aliexpress.android.placeorder.usecase.floors;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.ComplianceItem;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IGalaxyComponent a;

    @NotNull
    public final com.aliexpress.android.placeorder.viewmodel.g b;

    @NotNull
    public final List<ComplianceItem> c;

    public b(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull com.aliexpress.android.placeorder.viewmodel.g gVar) {
        Object obj;
        List<ComplianceItem> listI0;
        JSONObject jSONObject;
        kotlin.jvm.internal.i.f(iGalaxyComponent, AHEWrapperView.DATA);
        this.a = iGalaxyComponent;
        this.b = gVar;
        try {
            JSONObject fields = iGalaxyComponent.getFields();
            obj = Result.constructor-impl(JSON.parseArray((fields == null || (jSONObject = fields.getJSONObject(AHEWrapperView.DATA)) == null) ? null : jSONObject.getString("subContents"), ComplianceItem.class));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        List list = (List) (Result.isFailure-impl(obj) ? null : obj);
        this.c = (list == null || (listI0 = y.i0(list)) == null) ? EmptyList.INSTANCE : listI0;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2059385853")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2059385853", new Object[]{this})).booleanValue();
        }
        Object obj = this.b.a().t().get("user_agree");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-589574550")) {
            iSurgeon.surgeon$dispatch("-589574550", new Object[]{this});
            return;
        }
        d80.h hVarA = this.b.a();
        JSONObject fields = this.a.getFields();
        Boolean bool = fields != null ? fields.getBoolean("checked") : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Map<String, Object> mapT = hVarA.t();
        Object objValueOf = mapT.get("user_agree");
        if (objValueOf == null) {
            objValueOf = Boolean.valueOf(zBooleanValue);
            mapT.put("user_agree", objValueOf);
        }
        Boolean bool2 = objValueOf instanceof Boolean ? (Boolean) objValueOf : null;
        if (bool2 != null) {
            zBooleanValue = bool2.booleanValue();
        }
        Iterator<T> it = this.c.iterator();
        while (it.hasNext()) {
            ((ComplianceItem) it.next()).checked = zBooleanValue;
        }
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "957465693")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("957465693", new Object[]{this})).booleanValue();
        }
        JSONObject fields = this.a.getFields();
        return true ^ kotlin.jvm.internal.i.a(fields != null ? fields.getString("contentNeedCheck") : null, "false");
    }

    @Nullable
    public final JSONObject d() {
        String string;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1575455343")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1575455343", new Object[]{this});
        }
        JSONObject fields = this.a.getFields();
        if (fields == null || (string = fields.getString("dialog")) == null) {
            return null;
        }
        if (string.length() <= 0) {
            string = null;
        }
        if (string == null) {
            return null;
        }
        try {
            obj = Result.constructor-impl(JSON.parseObject(string));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        return (JSONObject) (Result.isFailure-impl(obj) ? null : obj);
    }

    public final void e() {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "564130597")) {
            iSurgeon.surgeon$dispatch("564130597", new Object[]{this});
            return;
        }
        JSONObject fields = this.a.getFields();
        if (fields == null || (string = fields.getString("toast")) == null) {
            return;
        }
        if (string.length() <= 0) {
            string = null;
        }
        if (string == null) {
            return;
        }
        this.b.b().a(new e80.a.m(string));
    }

    public final void f(@NotNull j80.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-930670786")) {
            iSurgeon.surgeon$dispatch("-930670786", new Object[]{this, Boolean.TRUE, aVar});
            return;
        }
        Boolean bool = Boolean.TRUE;
        com.aliexpress.android.placeorder.viewmodel.g gVar = this.b;
        gVar.a().t().put("user_agree", bool);
        this.a.writeFields("needViewModelRefresh", Long.valueOf(System.currentTimeMillis()));
        gVar.b().d(new e80.c.k(aVar));
    }
}
