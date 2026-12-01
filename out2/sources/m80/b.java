package m80;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.WithUtParams;
import com.aliexpress.android.placeorder.types.productitem.Product;
import com.aliexpress.android.placeorder.viewmodel.i;
import com.aliexpress.service.nav.Nav;
import d80.h;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ke.f;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String d;

    @Nullable
    public final String e;
    public final boolean f;

    @NotNull
    public final List<Product> g;

    @Nullable
    public final WithUtParams.UtParams h;
    public boolean i;

    public b(@NotNull IGalaxyComponent iGalaxyComponent) {
        Object obj;
        List<Product> list;
        Object obj2;
        super(iGalaxyComponent);
        JSONObject fields = getData().getFields();
        WithUtParams.UtParams utParams = null;
        this.d = fields != null ? fields.getString("title") : null;
        JSONObject fields2 = getData().getFields();
        this.e = fields2 != null ? fields2.getString("subTitle") : null;
        JSONObject fields3 = getData().getFields();
        Boolean bool = fields3 != null ? fields3.getBoolean("canRemove") : null;
        this.f = bool == null ? false : bool.booleanValue();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "220896537")) {
            list = (List) iSurgeon.surgeon$dispatch("220896537", new Object[]{this});
        } else {
            JSONObject fields4 = getData().getFields();
            JSONArray jSONArray = fields4 != null ? fields4.getJSONArray("itemList") : null;
            if (jSONArray == null) {
                list = EmptyList.INSTANCE;
            } else {
                try {
                    EmptyList emptyList = (List) JSON.parseObject(jSONArray.toJSONString(), new TypeReference<List<? extends Product>>() { // from class: com.aliexpress.android.placeorder.ui.floors.errorproducts.ErrorProductsFloorViewModel$parseProductList$1$1
                    }, new Feature[0]);
                    obj = Result.constructor-impl(emptyList == null ? EmptyList.INSTANCE : emptyList);
                } catch (Throwable th) {
                    obj = Result.constructor-impl(g.a(th));
                }
                list = (List) (Result.isFailure-impl(obj) ? EmptyList.INSTANCE : obj);
            }
        }
        this.g = list;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-765002356")) {
            utParams = (WithUtParams.UtParams) iSurgeon2.surgeon$dispatch("-765002356", new Object[]{this});
        } else {
            JSONObject fields5 = getData().getFields();
            JSONObject jSONObject = fields5 != null ? fields5.getJSONObject("utParams") : null;
            if (jSONObject != null) {
                try {
                    obj2 = Result.constructor-impl((WithUtParams.UtParams) JSON.parseObject(jSONObject.toJSONString(), WithUtParams.UtParams.class));
                } catch (Throwable th2) {
                    obj2 = Result.constructor-impl(g.a(th2));
                }
                utParams = (WithUtParams.UtParams) (Result.isFailure-impl(obj2) ? null : obj2);
            }
        }
        this.h = utParams;
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i, e80.b
    public final boolean G0(@NotNull e80.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "792997416")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("792997416", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        if (aVar instanceof e80.a.j) {
            e80.a.j jVar = (e80.a.j) aVar;
            if (kotlin.jvm.internal.i.a(jVar.c(), "order_product_remove_event")) {
                Object objA = jVar.a();
                Map map = objA instanceof Map ? (Map) objA : null;
                Object obj = map != null ? map.get("needRemove") : null;
                Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                if (bool != null ? bool.booleanValue() : false) {
                    P0("invalidItems.remove", null);
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    public final void W0(@NotNull com.aliexpress.android.placeorder.viewmodel.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-190954015")) {
            iSurgeon.surgeon$dispatch("-190954015", new Object[]{this, gVar});
        } else {
            if (V0() || this.i || this.g.isEmpty()) {
                return;
            }
            this.i = true;
            c1();
        }
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    @NotNull
    public final d80.c Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-102046797") ? (d80.c) iSurgeon.surgeon$dispatch("-102046797", new Object[]{this}) : Z0(true);
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    @NotNull
    public final d80.c Z0(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1407363549")) {
            return (d80.c) iSurgeon.surgeon$dispatch("-1407363549", new Object[]{this, Boolean.valueOf(z)});
        }
        if (this.g.isEmpty()) {
            return d80.c.b.a;
        }
        if (z) {
            c1();
        }
        return new d80.c.a("ERROR_PRODUCTS");
    }

    @NotNull
    public final List<Product> a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1821505898") ? (List) iSurgeon.surgeon$dispatch("-1821505898", new Object[]{this}) : this.g;
    }

    @Nullable
    public final String b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1269317484") ? (String) iSurgeon.surgeon$dispatch("1269317484", new Object[]{this}) : this.e;
    }

    public final void c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1286559016")) {
            iSurgeon.surgeon$dispatch("-1286559016", new Object[]{this});
            return;
        }
        h hVarU0 = U0();
        if (hVarU0 == null || !hVarU0.z()) {
            return;
        }
        com.aliexpress.android.placeorder.viewmodel.g gVarT0 = T0();
        Activity activity = gVarT0 != null ? gVarT0.getActivity() : null;
        FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
        if (fragmentActivity == null) {
            return;
        }
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        kotlin.jvm.internal.i.e(supportFragmentManager, "activity.supportFragmentManager");
        if (supportFragmentManager.B("OrderProductListFloatFragment") != null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("title", this.d);
        boolean z = this.f;
        bundle.putBoolean("canRemove", z);
        if (z) {
            bundle.putString("subtitle", fragmentActivity.getString(2131890226));
        }
        bundle.putString("floatFragDataKey", JSON.toJSONString(this.g));
        Nav.d(fragmentActivity).C(bundle).z("https://m.aliexpress.com/app/placeorder/popup/product/simpleProductList.html");
    }

    public final void d1() {
        WithUtParams.UtParams utParams;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-205200237")) {
            iSurgeon.surgeon$dispatch("-205200237", new Object[]{this});
            return;
        }
        com.aliexpress.android.placeorder.viewmodel.g gVarT0 = T0();
        f fVarE = gVarT0 != null ? gVarT0.e() : null;
        if (fVarE == null) {
            fVarE = null;
        }
        if (fVarE == null || (utParams = this.h) == null || (str = utParams.expName) == null) {
            return;
        }
        try {
            String page = fVarE.getPage();
            HashMap<String, String> map = utParams.args;
            ke.i.e(page, str, map != null ? map.get("spm-cnt") : null, utParams.args);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1210327834") ? (String) iSurgeon.surgeon$dispatch("1210327834", new Object[]{this}) : this.d;
    }
}
