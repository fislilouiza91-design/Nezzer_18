package u70;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxyProductDetail;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.android.moduleaisku.viewmodel.q0;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class h extends q0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final GalaxyComponent d;

    @Nullable
    public final List<GalaxyProductDetail.GalaxySkuProperty> e;

    @Nullable
    public final String f;

    @Nullable
    public final JSONObject g;

    @Nullable
    public final JSONArray h;

    @Nullable
    public final String i;

    @Nullable
    public final String j;
    public final boolean k;

    @Nullable
    public final String l;

    @Nullable
    public final String m;

    @Nullable
    public final JSONObject n;

    @Nullable
    public final String o;

    @Nullable
    public final JSONObject p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(@NotNull GalaxyComponent galaxyComponent, @NotNull AISkuPanelViewModel aISkuPanelViewModel) {
        List<GalaxyProductDetail.GalaxySkuProperty> list;
        Object obj;
        Object obj2;
        Object obj3;
        Object next;
        JSONArray jSONArray;
        JSONObject jSONObject;
        JSONObject fields;
        JSONArray jSONArray2;
        JSONObject fields2;
        JSONArray jSONArray3;
        JSONObject fields3;
        String appLanguage;
        super(galaxyComponent, aISkuPanelViewModel);
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuViewModel");
        this.d = galaxyComponent;
        try {
            JSONObject fields4 = galaxyComponent.getFields();
            Object obj4 = fields4 != null ? fields4.get("skuPropertyList") : null;
            list = obj4 instanceof List ? (List) obj4 : null;
        } catch (Exception unused) {
        }
        this.e = list;
        JSONObject fields5 = this.d.getFields();
        this.f = fields5 != null ? fields5.getString("productId") : null;
        if (kotlin.jvm.internal.i.a(tg0.e.q().g(), "US") && (appLanguage = tg0.i.e().getAppLanguage()) != null) {
            w.u(appLanguage, "en", false);
        }
        JSONObject fields6 = this.d.getFields();
        this.g = fields6 != null ? fields6.getJSONObject("sellingPointInfo") : null;
        try {
            JSONObject fields7 = this.d.getFields();
            obj = Result.constructor-impl((fields7 == null || !fields7.containsKey("outerProps") || (fields3 = this.d.getFields()) == null) ? null : fields3.getJSONArray("outerProps"));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        this.h = (JSONArray) (Result.isFailure-impl(obj) ? null : obj);
        try {
            JSONObject fields8 = this.d.getFields();
            obj2 = Result.constructor-impl((fields8 == null || !fields8.containsKey("propGroups") || (fields2 = this.d.getFields()) == null || (jSONArray3 = fields2.getJSONArray("propGroups")) == null) ? null : jSONArray3.toJSONString());
        } catch (Throwable th2) {
            obj2 = Result.constructor-impl(kotlin.g.a(th2));
        }
        this.i = (String) (Result.isFailure-impl(obj2) ? null : obj2);
        try {
            JSONObject fields9 = this.d.getFields();
            obj3 = Result.constructor-impl((fields9 == null || !fields9.containsKey("allAppGroups") || (fields = this.d.getFields()) == null || (jSONArray2 = fields.getJSONArray("allAppGroups")) == null) ? null : jSONArray2.toJSONString());
        } catch (Throwable th3) {
            obj3 = Result.constructor-impl(kotlin.g.a(th3));
        }
        this.j = (String) (Result.isFailure-impl(obj3) ? null : obj3);
        JSONObject fields10 = this.d.getFields();
        this.k = fields10 != null ? fields10.getBooleanValue("showPropsGroups") : false;
        JSONObject fields11 = this.d.getFields();
        this.l = fields11 != null ? fields11.getString("title") : null;
        JSONObject fields12 = this.d.getFields();
        this.m = fields12 != null ? fields12.getString("reportText") : null;
        JSONObject fields13 = this.d.getFields();
        this.n = fields13 != null ? fields13.getJSONObject("productSheet") : null;
        JSONObject fields14 = this.d.getFields();
        this.o = fields14 != null ? fields14.getString("preContentTitle") : null;
        JSONObject fields15 = this.d.getFields();
        if (fields15 != null && (jSONArray = fields15.getJSONArray("preContent")) != null) {
            Iterator it = jSONArray.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    jSONObject = next instanceof JSONObject ? (JSONObject) next : null;
                }
            } while (!kotlin.jvm.internal.i.a(jSONObject != null ? jSONObject.getString("type") : null, "brandPlus"));
        } else {
            next = null;
            break;
        }
        JSONObject jSONObject2 = next instanceof JSONObject ? (JSONObject) next : null;
        this.p = jSONObject2 != null ? jSONObject2.getJSONObject(AHEWrapperView.DATA) : null;
    }

    @Nullable
    public final String O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1309038889") ? (String) iSurgeon.surgeon$dispatch("-1309038889", new Object[]{this}) : this.j;
    }

    @Nullable
    public final JSONObject P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-438571400") ? (JSONObject) iSurgeon.surgeon$dispatch("-438571400", new Object[]{this}) : this.p;
    }

    @Nullable
    public final JSONArray S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-979741278") ? (JSONArray) iSurgeon.surgeon$dispatch("-979741278", new Object[]{this}) : this.h;
    }

    @Nullable
    public final String T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-726360343") ? (String) iSurgeon.surgeon$dispatch("-726360343", new Object[]{this}) : this.o;
    }

    @Nullable
    public final String U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-298630479") ? (String) iSurgeon.surgeon$dispatch("-298630479", new Object[]{this}) : this.f;
    }

    @Nullable
    public final JSONObject V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1545290593") ? (JSONObject) iSurgeon.surgeon$dispatch("1545290593", new Object[]{this}) : this.n;
    }

    @Nullable
    public final String W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "721350502") ? (String) iSurgeon.surgeon$dispatch("721350502", new Object[]{this}) : this.i;
    }

    @Nullable
    public final String X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "741234640") ? (String) iSurgeon.surgeon$dispatch("741234640", new Object[]{this}) : this.m;
    }

    @Nullable
    public final JSONObject Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1418869091") ? (JSONObject) iSurgeon.surgeon$dispatch("1418869091", new Object[]{this}) : this.g;
    }

    public final boolean Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2119417846") ? ((Boolean) iSurgeon.surgeon$dispatch("2119417846", new Object[]{this})).booleanValue() : this.k;
    }

    @NotNull
    public final IGalaxyComponent getComponent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "142773007") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("142773007", new Object[]{this}) : this.d;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "93776287") ? (String) iSurgeon.surgeon$dispatch("93776287", new Object[]{this}) : this.l;
    }
}
