package com.aliexpress.android.aeaicart.viewmodel.floor;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.scene.CartScene;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.order.ui.OrderSearchActivity;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.framework.inject.cart.IShoppingCartDIService;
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

    @Nullable
    public final Integer f;

    @Nullable
    public final String g;
    public final int h;

    @Nullable
    public final JSONObject i;

    @Nullable
    public final String j;

    @Nullable
    public final String k;

    @Nullable
    public final String l;

    @Nullable
    public final String m;

    @Nullable
    public final JSONObject n;

    @Nullable
    public final JSONObject o;

    @Nullable
    public final String p;

    @Nullable
    public final String q;

    @Nullable
    public final String r;

    @Nullable
    public final String s;

    public b(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull lu.b bVar) {
        String string;
        super(iGalaxyComponent, bVar);
        JSONObject fields = getData().getFields();
        JSONObject jSONObject = fields != null ? fields.getJSONObject("wishList") : null;
        this.i = jSONObject;
        if (jSONObject == null || (string = jSONObject.getString("actionUrl")) == null) {
            string = jSONObject != null ? jSONObject.getString("actionTarget") : null;
        }
        this.j = string;
        this.k = jSONObject != null ? jSONObject.getString(AEDetailRichTextBannerItem.TYPE_TEXT) : null;
        JSONObject fields2 = getData().getFields();
        JSONObject jSONObject2 = fields2 != null ? fields2.getJSONObject("coinAccount") : null;
        this.l = jSONObject2 != null ? jSONObject2.getString("coinIcon") : null;
        this.m = jSONObject2 != null ? jSONObject2.getString("actionUrl") : null;
        JSONObject fields3 = getData().getFields();
        JSONObject jSONObject3 = fields3 != null ? fields3.getJSONObject("businessCartInfo") : null;
        this.n = jSONObject3;
        JSONObject fields4 = getData().getFields();
        JSONObject jSONObject4 = fields4 != null ? fields4.getJSONObject(OrderSearchActivity.CLICK_CONTROL_SPM) : null;
        this.o = jSONObject4;
        this.p = jSONObject4 != null ? jSONObject4.getString(AEDetailRichTextBannerItem.TYPE_ICON) : null;
        this.q = jSONObject4 != null ? jSONObject4.getString("iconDark") : null;
        this.r = jSONObject4 != null ? jSONObject4.getString("actionUrl") : null;
        this.s = jSONObject3 != null ? jSONObject3.getString(AEDetailRichTextBannerItem.TYPE_ICON) : null;
        JSONObject fields5 = getData().getFields();
        if (fields5 != null) {
            fields5.getString("title");
            this.f = Integer.valueOf(fields5.getIntValue("count"));
            this.h = fields5.getIntValue("selectNum");
            this.g = fields5.getString("mode");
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
            IShoppingCartDIService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShoppingCartDIService.class);
            if (serviceInstance != null) {
                Integer num = this.f;
                serviceInstance.setShopCartCache(num != null ? num.intValue() : 0);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Nullable
    public final String b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1280621805") ? (String) iSurgeon.surgeon$dispatch("1280621805", new Object[]{this}) : this.s;
    }

    @Nullable
    public final JSONObject c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-570416418") ? (JSONObject) iSurgeon.surgeon$dispatch("-570416418", new Object[]{this}) : this.n;
    }

    @Nullable
    public final String d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1741410262") ? (String) iSurgeon.surgeon$dispatch("-1741410262", new Object[]{this}) : this.m;
    }

    @Nullable
    public final String e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-942817273") ? (String) iSurgeon.surgeon$dispatch("-942817273", new Object[]{this}) : this.l;
    }

    @Nullable
    public final Integer f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1523982070") ? (Integer) iSurgeon.surgeon$dispatch("1523982070", new Object[]{this}) : this.f;
    }

    @Nullable
    public final String g1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1510537907") ? (String) iSurgeon.surgeon$dispatch("1510537907", new Object[]{this}) : this.r;
    }

    @Nullable
    public final String h1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "711262586") ? (String) iSurgeon.surgeon$dispatch("711262586", new Object[]{this}) : this.q;
    }

    @Nullable
    public final String i1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "70621392") ? (String) iSurgeon.surgeon$dispatch("70621392", new Object[]{this}) : this.p;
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
        return InstrumentAPI.support(iSurgeon, "-374723769") ? ((Integer) iSurgeon.surgeon$dispatch("-374723769", new Object[]{this})).intValue() : this.h;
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
        return this.s != null;
    }

    public final boolean p1() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-74593725")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-74593725", new Object[]{this})).booleanValue();
        }
        String str2 = this.l;
        return (str2 == null || w.E(str2) || (str = this.m) == null || w.E(str)) ? false : true;
    }

    public final boolean q1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1030665142") ? ((Boolean) iSurgeon.surgeon$dispatch("1030665142", new Object[]{this})).booleanValue() : true ^ kotlin.jvm.internal.i.a(this.g, "DEGRADED");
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
        return this.o != null;
    }

    public final boolean t1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "475734670")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("475734670", new Object[]{this})).booleanValue();
        }
        JSONObject jSONObject = this.i;
        Boolean bool = jSONObject != null ? jSONObject.getBoolean("show") : null;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Nullable
    public final String u1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1167245782") ? (String) iSurgeon.surgeon$dispatch("1167245782", new Object[]{this}) : this.j;
    }

    @Nullable
    public final String v1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1657015302") ? (String) iSurgeon.surgeon$dispatch("1657015302", new Object[]{this}) : this.k;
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
        getData().writeFields("operationType", "DELETE");
        bVarU0.c().a("async", i0.k(new Pair[]{new Pair("action", "DELETE"), new Pair("asyncObject", getData())}));
    }
}
