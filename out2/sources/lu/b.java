package lu;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.recommend.CartReducePriceItem;
import com.aliexpress.android.aeaicart.types.scene.CartScene;
import com.aliexpress.android.aeaicart.ui.CartPageFragment;
import com.aliexpress.android.aeaicart.viewmodel.parser.PageConfig;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import ke.f;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public CartPageFragment b;

    @Nullable
    public t20.a d;

    @Nullable
    public String e;
    public boolean f;
    public boolean g;

    @Nullable
    public Map<String, ? extends Map<String, ? extends Object>> h;

    @Nullable
    public PageConfig i;

    @Nullable
    public String j;

    @Nullable
    public IGalaxyComponent k;

    @Nullable
    public JSONObject l;

    @Nullable
    public Map<String, CartReducePriceItem> m;

    @Nullable
    public CartScene o;

    @NotNull
    public final a a = new a();

    @NotNull
    public Map<String, ? extends Object> c = i0.e();

    @NotNull
    public final HashMap<String, Object> n = new HashMap<>();

    public final void A(@NotNull CartScene cartScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1884685756")) {
            iSurgeon.surgeon$dispatch("1884685756", new Object[]{this, cartScene});
        } else {
            i.f(cartScene, "value");
            this.o = cartScene;
        }
    }

    public final void B(@Nullable IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "346435074")) {
            iSurgeon.surgeon$dispatch("346435074", new Object[]{this, iGalaxyComponent});
        } else {
            this.k = iGalaxyComponent;
        }
    }

    public final void C(@Nullable t20.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2144443312")) {
            iSurgeon.surgeon$dispatch("2144443312", new Object[]{this, aVar});
        } else {
            this.d = aVar;
        }
    }

    public final void D(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "715234407")) {
            iSurgeon.surgeon$dispatch("715234407", new Object[]{this, str});
        } else {
            this.e = str;
        }
    }

    @NotNull
    public final HashMap<String, Object> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1587351911") ? (HashMap) iSurgeon.surgeon$dispatch("-1587351911", new Object[]{this}) : this.n;
    }

    @Nullable
    public final Map<String, Map<String, Object>> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2107682394") ? (Map) iSurgeon.surgeon$dispatch("2107682394", new Object[]{this}) : this.h;
    }

    @NotNull
    public final a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1751160602") ? (a) iSurgeon.surgeon$dispatch("1751160602", new Object[]{this}) : this.a;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-680071097") ? (String) iSurgeon.surgeon$dispatch("-680071097", new Object[]{this}) : this.j;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1959699438") ? ((Boolean) iSurgeon.surgeon$dispatch("-1959699438", new Object[]{this})).booleanValue() : this.f;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1415267505") ? ((Boolean) iSurgeon.surgeon$dispatch("-1415267505", new Object[]{this})).booleanValue() : this.g;
    }

    @Nullable
    public final PageConfig g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1457634977") ? (PageConfig) iSurgeon.surgeon$dispatch("-1457634977", new Object[]{this}) : this.i;
    }

    @Nullable
    public final f h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1657366459") ? (f) iSurgeon.surgeon$dispatch("-1657366459", new Object[]{this}) : this.b;
    }

    @NotNull
    public final Map<String, Object> i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1687412275") ? (Map) iSurgeon.surgeon$dispatch("-1687412275", new Object[]{this}) : this.c;
    }

    @Nullable
    public final JSONObject j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-870628006") ? (JSONObject) iSurgeon.surgeon$dispatch("-870628006", new Object[]{this}) : this.l;
    }

    @Nullable
    public final Map<String, CartReducePriceItem> k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "139773942") ? (Map) iSurgeon.surgeon$dispatch("139773942", new Object[]{this}) : this.m;
    }

    @NotNull
    public final CartScene l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1535684116")) {
            return (CartScene) iSurgeon.surgeon$dispatch("-1535684116", new Object[]{this});
        }
        CartScene cartScene = this.o;
        if (cartScene != null) {
            return cartScene;
        }
        CartScene.Companion companion = CartScene.INSTANCE;
        Object obj = this.c.get("scene");
        CartScene cartSceneA = companion.a(obj instanceof String ? (String) obj : null);
        CartScene.Null r2 = CartScene.Null.INSTANCE;
        if (i.a(cartSceneA, r2)) {
            Object obj2 = this.c.get("siteType");
            cartSceneA = companion.a(obj2 instanceof String ? (String) obj2 : null);
        }
        if (i.a(cartSceneA, r2)) {
            Object obj3 = this.c.get("business");
            cartSceneA = companion.a(obj3 instanceof String ? (String) obj3 : null);
        }
        if (i.a(cartSceneA, r2) || i.a(cartSceneA, CartScene.Default.INSTANCE)) {
            Object obj4 = this.c.get("searchKeywords");
            String str = obj4 instanceof String ? (String) obj4 : null;
            if (str != null && str.length() != 0) {
                cartSceneA = CartScene.Search.INSTANCE;
            }
        }
        if (i.a(cartSceneA, r2)) {
            cartSceneA = CartScene.Default.INSTANCE;
        }
        this.o = cartSceneA;
        return cartSceneA;
    }

    @Nullable
    public final IGalaxyComponent m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-117983584") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("-117983584", new Object[]{this}) : this.k;
    }

    @Nullable
    public final t20.a n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1276420228") ? (t20.a) iSurgeon.surgeon$dispatch("1276420228", new Object[]{this}) : this.d;
    }

    @Nullable
    public final String o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "391978071") ? (String) iSurgeon.surgeon$dispatch("391978071", new Object[]{this}) : this.e;
    }

    public final void p(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1619193890")) {
            iSurgeon.surgeon$dispatch("1619193890", new Object[]{this, str});
            return;
        }
        Map<String, CartReducePriceItem> map = this.m;
        if (str == null || str.length() == 0 || map == null || !map.containsKey(str)) {
            return;
        }
        this.m = i0.j(str, map);
    }

    public final void q(@Nullable Map<String, ? extends Map<String, ? extends Object>> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-314051316")) {
            iSurgeon.surgeon$dispatch("-314051316", new Object[]{this, map});
        } else {
            this.h = map;
        }
    }

    public final void r(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1717250953")) {
            iSurgeon.surgeon$dispatch("-1717250953", new Object[]{this, str});
        } else {
            this.j = str;
        }
    }

    public final void s(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1842429690")) {
            iSurgeon.surgeon$dispatch("1842429690", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.f = z;
        }
    }

    public final void t(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1534497443")) {
            iSurgeon.surgeon$dispatch("-1534497443", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.g = z;
        }
    }

    public final void u() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "388054603")) {
            iSurgeon.surgeon$dispatch("388054603", new Object[]{this, Boolean.TRUE});
        }
    }

    public final void v(@Nullable PageConfig pageConfig) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1489007269")) {
            iSurgeon.surgeon$dispatch("-1489007269", new Object[]{this, pageConfig});
        } else {
            this.i = pageConfig;
        }
    }

    public final void w(@Nullable CartPageFragment cartPageFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-95739083")) {
            iSurgeon.surgeon$dispatch("-95739083", new Object[]{this, cartPageFragment});
        } else {
            this.b = cartPageFragment;
        }
    }

    public final void x(@NotNull Map<String, ? extends Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "740080993")) {
            iSurgeon.surgeon$dispatch("740080993", new Object[]{this, map});
        } else {
            this.c = map;
        }
    }

    public final void y(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-555056894")) {
            iSurgeon.surgeon$dispatch("-555056894", new Object[]{this, jSONObject});
        } else {
            this.l = jSONObject;
        }
    }

    public final void z(@Nullable LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1712420080")) {
            iSurgeon.surgeon$dispatch("1712420080", new Object[]{this, linkedHashMap});
        } else {
            this.m = linkedHashMap;
        }
    }
}
