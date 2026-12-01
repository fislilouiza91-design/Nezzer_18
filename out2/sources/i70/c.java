package i70;

import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.globalhouyiadapter.service.LoginRefererHolder;
import com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import com.aliexpress.module.product.service.pojo.CalculateFreightResult;
import com.aliexpress.module.product.service.pojo.ProductUltronDetail;
import com.aliexpress.module.product.service.pojo.SkuDetailInfoVO;
import java.io.Serializable;
import java.util.List;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    @NotNull
    public static final a b = new a(null, false, null, null, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, null, null, 1, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, false, false, null, null, null, null, null, null, null, null, -4177920, -1, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_UPDATED_ERROR);

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final JSONObject A;

        @Nullable
        public final String B;
        public final boolean C;

        @Nullable
        public final String D;

        @Nullable
        public final String E;

        @Nullable
        public final String F;

        @Nullable
        public final String G;

        @Nullable
        public final String H;
        public final boolean I;

        @NotNull
        public final String J;

        @Nullable
        public final String K;

        @Nullable
        public final String L;

        @Nullable
        public final String M;

        @Nullable
        public final String N;
        public final boolean O;
        public final boolean P;
        public final boolean Q;

        @Nullable
        public final String R;

        @Nullable
        public final String S;

        @Nullable
        public final String T;

        @Nullable
        public final Object U;

        @Nullable
        public final String V;

        @Nullable
        public final String W;

        @Nullable
        public final String X;

        @Nullable
        public final String Y;

        @Nullable
        public final ProductUltronDetail a;
        public final boolean b;

        @Nullable
        public final String c;

        @Nullable
        public final String d;

        @NotNull
        public final String e;

        @NotNull
        public final String f;

        @Nullable
        public final String g;

        @Nullable
        public final String h;
        public final int i;

        @Nullable
        public final String j;

        @Nullable
        public final String k;

        @Nullable
        public final String l;

        @Nullable
        public final String m;

        @Nullable
        public final String n;

        @Nullable
        public final SelectedShippingInfo o;

        @Nullable
        public final String p;

        @Nullable
        public final String q;

        @Nullable
        public final List<SelectedShippingInfo> r;

        @Nullable
        public final String s;

        @Nullable
        public final String t;

        @Nullable
        public final String u;

        @Nullable
        public final String v;
        public final boolean w;
        public final boolean x;
        public final boolean y;

        @Nullable
        public final String z;

        public a() {
            throw null;
        }

        public a(ProductUltronDetail productUltronDetail, boolean z, String str, String str2, String str3, String str4, String str5, String str6, int i, String str7, String str8, String str9, String str10, String str11, SelectedShippingInfo selectedShippingInfo, String str12, String str13, List list, String str14, String str15, String str16, String str17, boolean z2, boolean z3, boolean z4, String str18, JSONObject jSONObject, String str19, boolean z5, String str20, String str21, String str22, String str23, String str24, boolean z6, String str25, String str26, String str27, String str28, String str29, boolean z7, boolean z8, boolean z9, String str30, String str31, String str32, Serializable serializable, String str33, String str34, String str35, String str36, int i2, int i3, int i4) {
            String str37 = (i2 & 16384) != 0 ? null : str8;
            String str38 = (i2 & 4194304) != 0 ? null : str12;
            String str39 = (i2 & 16777216) != 0 ? null : str13;
            List list2 = (i2 & 67108864) != 0 ? null : list;
            String str40 = (i2 & 268435456) != 0 ? null : str14;
            String str41 = (i2 & 536870912) != 0 ? null : str15;
            String str42 = (i2 & 1073741824) != 0 ? null : str16;
            String str43 = (i2 & Integer.MIN_VALUE) != 0 ? null : str17;
            boolean z11 = (i3 & 2) != 0 ? false : z2;
            boolean z12 = (i3 & 4) != 0 ? false : z3;
            boolean z13 = (i3 & 8) != 0 ? false : z4;
            String str44 = (i3 & 32) != 0 ? null : str18;
            JSONObject jSONObject2 = (i3 & 64) != 0 ? null : jSONObject;
            String str45 = (i3 & 256) != 0 ? null : str19;
            boolean z14 = (i3 & 512) != 0 ? false : z5;
            String str46 = (i3 & 1024) != 0 ? null : str20;
            String str47 = (i3 & 2048) != 0 ? "handleInside" : str21;
            String str48 = (i3 & 4096) != 0 ? "addToCartAndBuyNow" : str22;
            String str49 = (i3 & 65536) != 0 ? null : str23;
            String str50 = (i3 & 131072) != 0 ? null : str24;
            boolean z15 = (i3 & 262144) != 0 ? false : z6;
            String str51 = (i3 & 524288) != 0 ? "false" : str25;
            String str52 = (i3 & 1048576) != 0 ? null : str26;
            String str53 = (i3 & 2097152) != 0 ? null : str27;
            String str54 = (i3 & 4194304) != 0 ? null : str28;
            String str55 = (i3 & 16777216) != 0 ? null : str29;
            boolean z16 = (i3 & 67108864) != 0 ? false : z7;
            boolean z17 = (i3 & 134217728) != 0 ? false : z8;
            boolean z18 = (i3 & 268435456) != 0 ? false : z9;
            String str56 = (i3 & 536870912) != 0 ? null : str30;
            String str57 = (i3 & 1073741824) != 0 ? null : str31;
            String str58 = (i4 & 1) != 0 ? null : str32;
            Serializable serializable2 = (i4 & 2) != 0 ? null : serializable;
            String str59 = (i4 & 4) != 0 ? null : str33;
            String str60 = (i4 & 8) != 0 ? null : str34;
            String str61 = (i4 & 16) != 0 ? null : str35;
            String str62 = (i4 & 64) != 0 ? null : str36;
            this.a = productUltronDetail;
            this.b = z;
            this.c = str;
            this.d = str2;
            this.e = str3;
            this.f = str4;
            this.g = str5;
            this.h = str6;
            this.i = i;
            this.j = str7;
            this.k = str37;
            this.l = str9;
            this.m = str10;
            this.n = str11;
            this.o = selectedShippingInfo;
            this.p = str38;
            this.q = str39;
            this.r = list2;
            this.s = str40;
            this.t = str41;
            this.u = str42;
            this.v = str43;
            this.w = z11;
            this.x = z12;
            this.y = z13;
            this.z = str44;
            this.A = jSONObject2;
            this.B = str45;
            this.C = z14;
            this.D = str46;
            this.E = str47;
            this.F = str48;
            this.G = str49;
            this.H = str50;
            this.I = z15;
            this.J = str51;
            this.K = str52;
            this.L = str53;
            this.M = str54;
            this.N = str55;
            this.O = z16;
            this.P = z17;
            this.Q = z18;
            this.R = str56;
            this.S = str57;
            this.T = str58;
            this.U = serializable2;
            this.V = str59;
            this.W = str60;
            this.X = str61;
            this.Y = str62;
        }

        @Nullable
        public final String A() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1130910688") ? (String) iSurgeon.surgeon$dispatch("-1130910688", new Object[]{this}) : this.B;
        }

        @Nullable
        public final String B() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1714635614") ? (String) iSurgeon.surgeon$dispatch("-1714635614", new Object[]{this}) : this.M;
        }

        @Nullable
        public final String C() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-818096316") ? (String) iSurgeon.surgeon$dispatch("-818096316", new Object[]{this}) : this.V;
        }

        @Nullable
        public final String D() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1519859752") ? (String) iSurgeon.surgeon$dispatch("1519859752", new Object[]{this}) : this.K;
        }

        @Nullable
        public final String E() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "232846634") ? (String) iSurgeon.surgeon$dispatch("232846634", new Object[]{this}) : this.L;
        }

        @Nullable
        public final ProductUltronDetail F() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1630433203") ? (ProductUltronDetail) iSurgeon.surgeon$dispatch("-1630433203", new Object[]{this}) : this.a;
        }

        @NotNull
        public final String G() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "745084329") ? (String) iSurgeon.surgeon$dispatch("745084329", new Object[]{this}) : this.f;
        }

        @Nullable
        public final String H() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1798112931") ? (String) iSurgeon.surgeon$dispatch("-1798112931", new Object[]{this}) : this.l;
        }

        @Nullable
        public final String I() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "544511036") ? (String) iSurgeon.surgeon$dispatch("544511036", new Object[]{this}) : this.m;
        }

        public final boolean J() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2044660816") ? ((Boolean) iSurgeon.surgeon$dispatch("2044660816", new Object[]{this})).booleanValue() : this.O;
        }

        @Nullable
        public final String K() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1276846948") ? (String) iSurgeon.surgeon$dispatch("-1276846948", new Object[]{this}) : this.d;
        }

        @Nullable
        public final String L() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "668500700") ? (String) iSurgeon.surgeon$dispatch("668500700", new Object[]{this}) : this.c;
        }

        @Nullable
        public final JSONObject M() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1730015245") ? (JSONObject) iSurgeon.surgeon$dispatch("1730015245", new Object[]{this}) : this.A;
        }

        @Nullable
        public final String N() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1063461971") ? (String) iSurgeon.surgeon$dispatch("-1063461971", new Object[]{this}) : this.N;
        }

        @Nullable
        public final List<SelectedShippingInfo> O() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-94903820") ? (List) iSurgeon.surgeon$dispatch("-94903820", new Object[]{this}) : this.r;
        }

        @NotNull
        public final String P() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-112273350") ? (String) iSurgeon.surgeon$dispatch("-112273350", new Object[]{this}) : this.J;
        }

        @Nullable
        public final String Q() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-912381974") ? (String) iSurgeon.surgeon$dispatch("-912381974", new Object[]{this}) : this.R;
        }

        @Nullable
        public final String R() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1296944308") ? (String) iSurgeon.surgeon$dispatch("-1296944308", new Object[]{this}) : this.h;
        }

        @Nullable
        public final String S() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1735510876") ? (String) iSurgeon.surgeon$dispatch("-1735510876", new Object[]{this}) : this.q;
        }

        @Nullable
        public final String T() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "908065018") ? (String) iSurgeon.surgeon$dispatch("908065018", new Object[]{this}) : this.X;
        }

        @Nullable
        public final String U() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-874808464") ? (String) iSurgeon.surgeon$dispatch("-874808464", new Object[]{this}) : this.D;
        }

        @Nullable
        public final String V() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1254851527") ? (String) iSurgeon.surgeon$dispatch("-1254851527", new Object[]{this}) : this.j;
        }

        @Nullable
        public final String W() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1847387028") ? (String) iSurgeon.surgeon$dispatch("-1847387028", new Object[]{this}) : this.k;
        }

        @Nullable
        public final String X() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1106791259") ? (String) iSurgeon.surgeon$dispatch("-1106791259", new Object[]{this}) : this.T;
        }

        public final boolean Y() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-826544351") ? ((Boolean) iSurgeon.surgeon$dispatch("-826544351", new Object[]{this})).booleanValue() : this.b;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-614699252") ? (String) iSurgeon.surgeon$dispatch("-614699252", new Object[]{this}) : this.n;
        }

        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "398513918") ? ((Boolean) iSurgeon.surgeon$dispatch("398513918", new Object[]{this})).booleanValue() : this.Q;
        }

        public final boolean c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1810524336") ? ((Boolean) iSurgeon.surgeon$dispatch("-1810524336", new Object[]{this})).booleanValue() : this.C;
        }

        @Nullable
        public final String d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "326841949") ? (String) iSurgeon.surgeon$dispatch("326841949", new Object[]{this}) : this.H;
        }

        @Nullable
        public final String e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "963728012") ? (String) iSurgeon.surgeon$dispatch("963728012", new Object[]{this}) : this.G;
        }

        @Nullable
        public final String f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1188426111") ? (String) iSurgeon.surgeon$dispatch("-1188426111", new Object[]{this}) : this.F;
        }

        @Nullable
        public final String g() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1599812457") ? (String) iSurgeon.surgeon$dispatch("-1599812457", new Object[]{this}) : this.t;
        }

        @Nullable
        public final String h() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1892089150") ? (String) iSurgeon.surgeon$dispatch("-1892089150", new Object[]{this}) : this.s;
        }

        @Nullable
        public final String i() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2073127547") ? (String) iSurgeon.surgeon$dispatch("-2073127547", new Object[]{this}) : this.z;
        }

        @Nullable
        public final String j() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "908001075") ? (String) iSurgeon.surgeon$dispatch("908001075", new Object[]{this}) : this.W;
        }

        @Nullable
        public final String k() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "983662702") ? (String) iSurgeon.surgeon$dispatch("983662702", new Object[]{this}) : this.p;
        }

        public final boolean l() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1848949505") ? ((Boolean) iSurgeon.surgeon$dispatch("1848949505", new Object[]{this})).booleanValue() : this.y;
        }

        @Nullable
        public final SelectedShippingInfo m() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1470289191") ? (SelectedShippingInfo) iSurgeon.surgeon$dispatch("-1470289191", new Object[]{this}) : this.o;
        }

        @Nullable
        public final String n() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-834640364") ? (String) iSurgeon.surgeon$dispatch("-834640364", new Object[]{this}) : this.v;
        }

        @Nullable
        public final String o() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1271288013") ? (String) iSurgeon.surgeon$dispatch("-1271288013", new Object[]{this}) : this.g;
        }

        @Nullable
        public final String p() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-473438814") ? (String) iSurgeon.surgeon$dispatch("-473438814", new Object[]{this}) : this.Y;
        }

        public final boolean q() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-641177029") ? ((Boolean) iSurgeon.surgeon$dispatch("-641177029", new Object[]{this})).booleanValue() : this.P;
        }

        @Nullable
        public final String r() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "367044446") ? (String) iSurgeon.surgeon$dispatch("367044446", new Object[]{this}) : this.u;
        }

        public final boolean s() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1594500269") ? ((Boolean) iSurgeon.surgeon$dispatch("-1594500269", new Object[]{this})).booleanValue() : this.I;
        }

        public final boolean t() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1574229472") ? ((Boolean) iSurgeon.surgeon$dispatch("1574229472", new Object[]{this})).booleanValue() : this.w;
        }

        public final boolean u() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1110202915") ? ((Boolean) iSurgeon.surgeon$dispatch("-1110202915", new Object[]{this})).booleanValue() : this.x;
        }

        @Nullable
        public final String v() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-699660119") ? (String) iSurgeon.surgeon$dispatch("-699660119", new Object[]{this}) : this.E;
        }

        @Nullable
        public final Object w() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "416997001") ? iSurgeon.surgeon$dispatch("416997001", new Object[]{this}) : this.U;
        }

        @NotNull
        public final String x() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1447689846") ? (String) iSurgeon.surgeon$dispatch("1447689846", new Object[]{this}) : this.e;
        }

        public final int y() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2029513564") ? ((Integer) iSurgeon.surgeon$dispatch("2029513564", new Object[]{this})).intValue() : this.i;
        }

        @Nullable
        public final String z() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-251268993") ? (String) iSurgeon.surgeon$dispatch("-251268993", new Object[]{this}) : this.S;
        }
    }

    @NotNull
    public final a a(@Nullable Bundle bundle) {
        int i;
        Object obj;
        JSONObject object;
        Object obj2;
        String string;
        String string2;
        String string3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1305556692")) {
            return (a) iSurgeon.surgeon$dispatch("-1305556692", new Object[]{this, bundle});
        }
        if (bundle == null) {
            return b;
        }
        String string4 = bundle.getString("type", InitSecurityBridge.BLANK_STRING);
        String string5 = bundle.getString("currentVehicleId");
        String string6 = bundle.getString("AEGarageReqKey");
        bundle.getString("intent_extra_sku_bundle_id", null);
        String string7 = bundle.getString("intent_extra_sku_from", "from_detail");
        String str = string7 == null ? "from_detail" : string7;
        String string8 = bundle.getString("selectSKUID");
        if (string8 == null) {
            string8 = bundle.getString("selectedSkuId");
        }
        String str2 = string8;
        String string9 = bundle.getString("selectedPropValueIds");
        String string10 = bundle.getString("productId");
        if (string10 == null) {
            string10 = InitSecurityBridge.BLANK_STRING;
        }
        ProductUltronDetail serializable = bundle.getSerializable("detailData");
        ProductUltronDetail productUltronDetail = serializable instanceof ProductUltronDetail ? serializable : null;
        SkuDetailInfoVO serializable2 = bundle.getSerializable("skudetail");
        SkuDetailInfoVO skuDetailInfoVO = serializable2 instanceof SkuDetailInfoVO ? serializable2 : null;
        if (TextUtils.isEmpty(string10)) {
            string10 = skuDetailInfoVO != null ? skuDetailInfoVO.productId : null;
            if (string10 == null) {
                string10 = InitSecurityBridge.BLANK_STRING;
            }
        }
        String str3 = string10;
        String string11 = bundle.getString("promotionId");
        String string12 = bundle.getString("promotionType");
        String string13 = bundle.getString("sourceType");
        String str4 = string13 == null ? InitSecurityBridge.BLANK_STRING : string13;
        String string14 = bundle.getString("business");
        String str5 = string14 == null ? InitSecurityBridge.BLANK_STRING : string14;
        String string15 = bundle.getString("fromPageHash");
        String str6 = string15 == null ? InitSecurityBridge.BLANK_STRING : string15;
        bundle.getString("shipFromId");
        bundle.getString("carrierId");
        String string16 = bundle.getString("quantity");
        if (string16 != null) {
            try {
                i = Integer.parseInt(string16);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
        } else {
            i = 1;
        }
        if (i < 1) {
            i = 1;
        }
        obj = Result.constructor-impl(Integer.valueOf(i));
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Integer num = (Integer) obj;
        int iIntValue = num != null ? num.intValue() : 1;
        boolean z = bundle.getBoolean("isVirtualTypeProduct", false);
        bundle.getString(LoginRefererHolder.EXT_PARAM);
        bundle.getBoolean("isClickAndCollectEnable");
        String string17 = bundle.getString("actId");
        Serializable serializable3 = bundle.getSerializable("dxSelectedShipping");
        SelectedShippingInfo selectedShippingInfo = serializable3 instanceof SelectedShippingInfo ? (SelectedShippingInfo) serializable3 : null;
        boolean z2 = bundle.getSerializable("oldSelectedFreightItem") instanceof CalculateFreightResult.FreightItem;
        String string18 = bundle.getString("detailTraceId");
        bundle.getString("detailPageSource");
        String string19 = bundle.getString("spreadType");
        bundle.getBoolean("hasClickedBuyNowBtn");
        List<SelectedShippingInfo> list = AISkuPanelFragment.W.a().get(str3);
        bundle.getString("shippingStyleCode");
        String string20 = bundle.getString("channel");
        String string21 = bundle.getString("eventId");
        bundle.getString("btnText");
        Object obj3 = bundle.get("hideQuantity");
        boolean z3 = (obj3 == null || (string3 = obj3.toString()) == null) ? false : Boolean.parseBoolean(string3);
        Object obj4 = bundle.get("hideShipping");
        boolean z4 = (obj4 == null || (string2 = obj4.toString()) == null) ? false : Boolean.parseBoolean(string2);
        Object obj5 = bundle.get("disableAddWhenInvalid");
        boolean z5 = (obj5 == null || (string = obj5.toString()) == null) ? false : Boolean.parseBoolean(string);
        String string22 = bundle.getString("combineBizType");
        try {
            object = JSON.parseObject(JSON.toJSONString(bundle.getSerializable("key_selectedSkuExtraInfo")));
            try {
                Result.constructor-impl(l.a);
            } catch (Throwable th2) {
                th = th2;
                Result.constructor-impl(kotlin.g.a(th));
            }
        } catch (Throwable th3) {
            th = th3;
            object = null;
        }
        JSONObject jSONObject = object;
        String string23 = bundle.getString("pdpProgressBar");
        if (!TextUtils.isEmpty(string23)) {
            try {
                JSON.parseObject(string23);
                Result.constructor-impl(l.a);
            } catch (Throwable th4) {
                Result.constructor-impl(kotlin.g.a(th4));
            }
        }
        String string24 = bundle.getString("pdp_ext_f");
        String string25 = bundle.getString("asynAddtoCart");
        boolean z6 = string25 != null ? Boolean.parseBoolean(string25) : false;
        String string26 = bundle.getString("trackParams");
        bundle.getString("_launchTID");
        String string27 = bundle.getString("invokeType");
        String string28 = bundle.getString("bottomBarType");
        bundle.getString("orderParams");
        bundle.getString("addToCartParams");
        String string29 = bundle.getString("backEventName");
        String string30 = bundle.getString("backInfo");
        boolean z7 = bundle.getBoolean("fromPdp");
        String string31 = bundle.getString("showAddCartToast");
        if (string31 == null) {
            string31 = "false";
        }
        String str7 = string31;
        String string32 = bundle.getString("preselectLogisticsCompany");
        String string33 = bundle.getString("preselectLogisticsGroup");
        String string34 = bundle.getString("pdp_npi");
        bundle.getString("invitationCode");
        String string35 = bundle.getString("selectedSkuIds");
        bundle.getBoolean("skuPanelSwitchNew");
        boolean z8 = bundle.getBoolean("remindMeForClient");
        boolean z9 = bundle.getBoolean("fromNewUltronPdp");
        String string36 = bundle.getString("sizeCountryCodeNotConsume");
        String string37 = bundle.getString("mSizeCountry");
        String string38 = bundle.getString("_kr_coin_update_time");
        String string39 = bundle.getString("place_order_param");
        String string40 = bundle.getString("current_tab");
        String string41 = bundle.getString("sub_channel");
        Serializable serializable4 = bundle.getSerializable("linkParams");
        bundle.getString("mainPicRatio");
        String string42 = bundle.getString("_from_galaxy_detail_");
        try {
            String string43 = bundle.getString("addCartMutely");
            obj2 = Result.constructor-impl(string43 != null ? Boolean.valueOf(Boolean.parseBoolean(string43)) : null);
        } catch (Throwable th5) {
            obj2 = Result.constructor-impl(kotlin.g.a(th5));
        }
        Boolean bool = (Boolean) (Result.isFailure-impl(obj2) ? null : obj2);
        return new a(productUltronDetail, z, str2, string9, str, str3, string4, str4, iIntValue, string5, string6, string11, string12, string17, selectedShippingInfo, string18, string19, list, string20, str5, str6, string21, z3, z4, z5, string22, jSONObject, string24, z6, string26, string27, string28, string30, string29, z7, str7, string32, string33, string34, string35, z8, z9, bool != null ? bool.booleanValue() : false, string36, string37, string38, serializable4, string39, string40, string41, string42, 524288, 32768, 0);
    }
}
