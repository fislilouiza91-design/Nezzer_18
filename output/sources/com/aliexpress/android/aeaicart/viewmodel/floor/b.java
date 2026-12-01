package com.aliexpress.android.aeaicart.viewmodel.floor;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.scene.CartScene;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.framework.inject.cart.IShoppingCartDIService;
import com.aliexpress.module.traffic.service.constants.TrafficConstants;
import com.iap.ac.android.rpc.constant.BodyFields;
import com.taobao.android.abilitykit.ability.LoadingAbility;
import com.taobao.message.ripple.constant.RippleMonitorConstants;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends com.aliexpress.android.aeaicart.viewmodel.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final Integer f17318f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final String f17319g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f17320h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final JSONObject f17321i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final String f17322j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final String f17323k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public final String f17324l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public final String f17325m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public final JSONObject f17326n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public final JSONObject f17327o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public final String f17328p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public final String f17329q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public final String f17330r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public final String f17331s;

    public b(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull lu.b bVar) {
        String string;
        super(iGalaxyComponent, bVar);
        JSONObject fields = getData().getFields();
        JSONObject jSONObject = fields != null ? fields.getJSONObject("wishList") : null;
        this.f17321i = jSONObject;
        if (jSONObject == null || (string = jSONObject.getString("actionUrl")) == null) {
            string = jSONObject != null ? jSONObject.getString("actionTarget") : null;
        }
        this.f17322j = string;
        this.f17323k = jSONObject != null ? jSONObject.getString("text") : null;
        JSONObject fields2 = getData().getFields();
        JSONObject jSONObject2 = fields2 != null ? fields2.getJSONObject("coinAccount") : null;
        this.f17324l = jSONObject2 != null ? jSONObject2.getString("coinIcon") : null;
        this.f17325m = jSONObject2 != null ? jSONObject2.getString("actionUrl") : null;
        JSONObject fields3 = getData().getFields();
        JSONObject jSONObject3 = fields3 != null ? fields3.getJSONObject("businessCartInfo") : null;
        this.f17326n = jSONObject3;
        JSONObject fields4 = getData().getFields();
        JSONObject jSONObject4 = fields4 != null ? fields4.getJSONObject("search") : null;
        this.f17327o = jSONObject4;
        this.f17328p = jSONObject4 != null ? jSONObject4.getString("icon") : null;
        this.f17329q = jSONObject4 != null ? jSONObject4.getString("iconDark") : null;
        this.f17330r = jSONObject4 != null ? jSONObject4.getString("actionUrl") : null;
        this.f17331s = jSONObject3 != null ? jSONObject3.getString("icon") : null;
        JSONObject fields5 = getData().getFields();
        if (fields5 != null) {
            fields5.getString("title");
            this.f17318f = Integer.valueOf(fields5.getIntValue(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT));
            this.f17320h = fields5.getIntValue("selectNum");
            this.f17319g = fields5.getString("mode");
            fields5.getString("loginGuideTip");
            fields5.getString("noAddressTip");
        }
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.a
    public final void Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "737612442")) {
            iSurgeon.surgeon$dispatch("737612442", new Object[]{this});
            return;
        }
        super.Z0();
        try {
            IShoppingCartDIService iShoppingCartDIService = (IShoppingCartDIService) com.alibaba.droid.ripper.c.getServiceInstance(IShoppingCartDIService.class);
            if (iShoppingCartDIService != null) {
                Integer num = this.f17318f;
                iShoppingCartDIService.setShopCartCache(num != null ? num.intValue() : 0);
            }
            Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    @Nullable
    public final String b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1280621805") ? (String) iSurgeon.surgeon$dispatch("1280621805", new Object[]{this}) : this.f17331s;
    }

    @Nullable
    public final JSONObject c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-570416418") ? (JSONObject) iSurgeon.surgeon$dispatch("-570416418", new Object[]{this}) : this.f17326n;
    }

    @Nullable
    public final String d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1741410262") ? (String) iSurgeon.surgeon$dispatch("-1741410262", new Object[]{this}) : this.f17325m;
    }

    @Nullable
    public final String e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-942817273") ? (String) iSurgeon.surgeon$dispatch("-942817273", new Object[]{this}) : this.f17324l;
    }

    @Nullable
    public final Integer f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1523982070") ? (Integer) iSurgeon.surgeon$dispatch("1523982070", new Object[]{this}) : this.f17318f;
    }

    @Nullable
    public final String g1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1510537907") ? (String) iSurgeon.surgeon$dispatch("1510537907", new Object[]{this}) : this.f17330r;
    }

    @Nullable
    public final String h1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "711262586") ? (String) iSurgeon.surgeon$dispatch("711262586", new Object[]{this}) : this.f17329q;
    }

    @Nullable
    public final String i1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "70621392") ? (String) iSurgeon.surgeon$dispatch("70621392", new Object[]{this}) : this.f17328p;
    }

    @Nullable
    public final String j1() {
        Map<String, Object> mapI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "157189766")) {
            return (String) iSurgeon.surgeon$dispatch("157189766", new Object[]{this});
        }
        lu.b bVarU0 = U0();
        Object obj = (bVarU0 == null || (mapI = bVarU0.i()) == null) ? null : mapI.get("searchKeywords");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final int m1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-374723769") ? ((Integer) iSurgeon.surgeon$dispatch("-374723769", new Object[]{this})).intValue() : this.f17320h;
    }

    public final boolean n1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1226865778")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1226865778", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean o1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1627407962")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1627407962", new Object[]{this})).booleanValue();
        }
        return this.f17331s != null;
    }

    public final boolean p1() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-74593725")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-74593725", new Object[]{this})).booleanValue();
        }
        String str2 = this.f17324l;
        return (str2 == null || w.E(str2) || (str = this.f17325m) == null || w.E(str)) ? false : true;
    }

    public final boolean q1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1030665142") ? ((Boolean) iSurgeon.surgeon$dispatch("1030665142", new Object[]{this})).booleanValue() : true ^ kotlin.jvm.internal.i.a(this.f17319g, "DEGRADED");
    }

    public final boolean r1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1711235700")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1711235700", new Object[]{this})).booleanValue();
        }
        lu.b bVarU0 = U0();
        return kotlin.jvm.internal.i.a(bVarU0 != null ? bVarU0.l() : null, CartScene.Search.INSTANCE);
    }

    public final boolean s1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-812138958")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-812138958", new Object[]{this})).booleanValue();
        }
        return this.f17327o != null;
    }

    public final boolean t1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "475734670")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("475734670", new Object[]{this})).booleanValue();
        }
        JSONObject jSONObject = this.f17321i;
        Boolean bool = jSONObject != null ? jSONObject.getBoolean(LoadingAbility.API_SHOW) : null;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Nullable
    public final String u1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1167245782") ? (String) iSurgeon.surgeon$dispatch("1167245782", new Object[]{this}) : this.f17322j;
    }

    @Nullable
    public final String v1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1657015302") ? (String) iSurgeon.surgeon$dispatch("1657015302", new Object[]{this}) : this.f17323k;
    }

    public final boolean x1() {
        Map<String, Object> mapI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "505629796")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("505629796", new Object[]{this})).booleanValue();
        }
        lu.b bVarU0 = U0();
        Object obj = (bVarU0 == null || (mapI = bVarU0.i()) == null) ? null : mapI.get("isFromHomeTab");
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof String) {
            return Boolean.parseBoolean((String) obj);
        }
        return false;
    }

    public final void y1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1582168540")) {
            iSurgeon.surgeon$dispatch("-1582168540", new Object[]{this});
            return;
        }
        lu.b bVarU0 = U0();
        if (bVarU0 == null) {
            return;
        }
        getData().record();
        getData().writeFields(BodyFields.OPERATION_TYPE, "DELETE");
        bVarU0.c().a(TrafficConstants.PPC_DYNAMIC_ROUTE_SOURCE_TYPE_ASYNC, i0.k(new Pair("action", "DELETE"), new Pair("asyncObject", getData())));
    }
}
