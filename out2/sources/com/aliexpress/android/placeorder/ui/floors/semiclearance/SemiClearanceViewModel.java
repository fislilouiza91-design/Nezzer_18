package com.aliexpress.android.placeorder.ui.floors.semiclearance;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.PageConfig;
import com.aliexpress.android.placeorder.types.WithUtParams;
import com.aliexpress.android.placeorder.usecase.floors.a;
import com.aliexpress.android.placeorder.viewmodel.i;
import d80.c;
import d80.h;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import ke.f;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SemiClearanceViewModel extends i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String d;

    @Nullable
    public final String e;

    @Nullable
    public final String f;

    @Nullable
    public final String g;

    @Nullable
    public final String h;

    @Nullable
    public final WithUtParams.UtParams i;

    @NotNull
    public final SemiClearanceViewModel$navigateToForm$1 j;

    @Nullable
    public a k;
    public boolean l;

    public SemiClearanceViewModel(@NotNull IGalaxyComponent iGalaxyComponent) {
        Object obj;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        String string;
        String string2;
        JSONObject jSONObject3;
        String string3;
        JSONObject jSONObject4;
        String string4;
        super(iGalaxyComponent);
        JSONObject fields = getData().getFields();
        this.d = (fields == null || (jSONObject4 = fields.getJSONObject("title")) == null || (string4 = jSONObject4.getString("title")) == null || w.E(string4)) ? null : string4;
        JSONObject fields2 = getData().getFields();
        this.e = (fields2 == null || (jSONObject3 = fields2.getJSONObject("content")) == null || (string3 = jSONObject3.getString("content")) == null || w.E(string3)) ? null : string3;
        JSONObject fields3 = getData().getFields();
        this.f = (fields3 == null || (string2 = fields3.getString("retentionHint")) == null || w.E(string2)) ? null : string2;
        JSONObject fields4 = getData().getFields();
        this.g = (fields4 == null || (jSONObject2 = fields4.getJSONObject("content")) == null || (string = jSONObject2.getString("schema")) == null || w.E(string)) ? null : string;
        JSONObject fields5 = getData().getFields();
        this.h = (fields5 == null || (jSONObject = fields5.getJSONObject("features")) == null) ? null : jSONObject.toJSONString();
        try {
            JSONObject fields6 = getData().getFields();
            JSONObject jSONObject5 = fields6 != null ? fields6.getJSONObject("utParams") : null;
            obj = Result.constructor-impl(jSONObject5 == null ? null : (WithUtParams.UtParams) JSON.parseObject(jSONObject5.toJSONString(), WithUtParams.UtParams.class));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        this.i = (WithUtParams.UtParams) (Result.isFailure-impl(obj) ? null : obj);
        this.j = SemiClearanceViewModel$navigateToForm$1.INSTANCE;
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i, e80.b
    public final boolean G0(@NotNull e80.a aVar) {
        a aVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "684111688")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("684111688", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        if (aVar instanceof e80.a.C0106a) {
            e80.a.C0106a c0106a = (e80.a.C0106a) aVar;
            if (c0106a.b() == 40002 && (aVar2 = this.k) != null) {
                if (aVar2 != null) {
                    aVar2.a(c0106a.c());
                }
                return true;
            }
        }
        if (!(aVar instanceof e80.a.f) || !kotlin.jvm.internal.i.a(((e80.a.f) aVar).c(), "clearance_retain_coupon_continue")) {
            return false;
        }
        b1();
        return true;
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    public final void W0(@NotNull com.aliexpress.android.placeorder.viewmodel.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-352612159")) {
            iSurgeon.surgeon$dispatch("-352612159", new Object[]{this, gVar});
            return;
        }
        this.k = new a(getData(), gVar);
        if (V0() || this.l || !gVar.c().getNeedClearanceDialog()) {
            return;
        }
        this.l = true;
        b1();
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    @NotNull
    public final c Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1216461165") ? (c) iSurgeon.surgeon$dispatch("-1216461165", new Object[]{this}) : Z0(true);
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    @NotNull
    public final c Z0(boolean z) {
        PageConfig pageConfigC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1594470589")) {
            return (c) iSurgeon.surgeon$dispatch("-1594470589", new Object[]{this, Boolean.valueOf(z)});
        }
        com.aliexpress.android.placeorder.viewmodel.g gVarT0 = T0();
        if (!kotlin.jvm.internal.i.a((gVarT0 == null || (pageConfigC = gVarT0.c()) == null) ? null : pageConfigC.getHasClearance(), Boolean.FALSE)) {
            return c.b.a;
        }
        if (z) {
            b1();
        }
        return new c.a("ADDRESS_ID_IS_NULL_CLIENT");
    }

    @Nullable
    public final String a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-206103257") ? (String) iSurgeon.surgeon$dispatch("-206103257", new Object[]{this}) : this.f;
    }

    public final void b1() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-402124806")) {
            iSurgeon.surgeon$dispatch("-402124806", new Object[]{this});
            return;
        }
        h hVarU0 = U0();
        if (hVarU0 == null || !hVarU0.z() || hVarU0.D() || (str = this.g) == null) {
            return;
        }
        com.aliexpress.android.placeorder.viewmodel.g gVarT0 = T0();
        Activity activity = gVarT0 != null ? gVarT0.getActivity() : null;
        FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
        if (fragmentActivity == null) {
            return;
        }
        this.j.invoke(fragmentActivity, str, Integer.valueOf(SnsAuthErrorInfo.TWITTER_AUTH_FAILED_GET_USER_INFO_FAILED), this.h);
    }

    public final void c1() {
        f fVarE;
        WithUtParams.UtParams utParams;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "882712526")) {
            iSurgeon.surgeon$dispatch("882712526", new Object[]{this});
            return;
        }
        com.aliexpress.android.placeorder.viewmodel.g gVarT0 = T0();
        if (gVarT0 == null || (fVarE = gVarT0.e()) == null || (utParams = this.i) == null || (str = utParams.clickName) == null) {
            return;
        }
        try {
            ke.i.F(fVarE.getPage(), str, e1(utParams.args));
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void d1() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1896029837")) {
            iSurgeon.surgeon$dispatch("1896029837", new Object[]{this});
            return;
        }
        WithUtParams.UtParams utParams = this.i;
        if (utParams == null || (str = utParams.expName) == null) {
            return;
        }
        String key = getData().getKey();
        if (key == null) {
            key = "aeg_semi_clearance_content_std";
        }
        S0(key, "Page_PlaceOrder", str, null, e1(utParams.args));
    }

    public final Map<String, String> e1(HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1377707089")) {
            return (Map) iSurgeon.surgeon$dispatch("-1377707089", new Object[]{this, map});
        }
        if (map == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        return linkedHashMap;
    }

    @Nullable
    public final String getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "809458203") ? (String) iSurgeon.surgeon$dispatch("809458203", new Object[]{this}) : this.e;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "683559994") ? (String) iSurgeon.surgeon$dispatch("683559994", new Object[]{this}) : this.d;
    }
}
