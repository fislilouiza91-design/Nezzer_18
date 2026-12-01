package i70;

import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import com.aliexpress.module.module_store.SellerStoreActivity;
import com.aliexpress.module.product.service.pojo.CalculateFreightResult;
import com.aliexpress.module.product.service.pojo.ProductUltronDetail;
import com.aliexpress.module.product.service.pojo.SkuDetailInfoVO;
import com.aliexpress.module.widget.service.constant.WidgetConstant;
import com.aliexpress.module.windvane.plugin.AEPop;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.taobao.analysis.v3.FalcoSpanLayer;
import com.taobao.ju.track.server.JTrackParams;
import com.taobao.zcache.global.ZCacheGlobal;
import com.uc.webview.export.extension.SettingKeys;
import com.uc.webview.export.extension.UCCore;
import java.io.Serializable;
import java.util.List;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f55771a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f55772b = new a(null, false, null, null, "", "", null, null, 1, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, false, false, null, null, null, null, null, null, null, null, -4177920, -1, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_UPDATED_ERROR);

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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final ProductUltronDetail f55773a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f55774b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final String f55775c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final String f55776d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final String f55777e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public final String f55778f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        public final String f55779g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        public final String f55780h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f55781i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @Nullable
        public final String f55782j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @Nullable
        public final String f55783k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @Nullable
        public final String f55784l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @Nullable
        public final String f55785m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @Nullable
        public final String f55786n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @Nullable
        public final SelectedShippingInfo f55787o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        @Nullable
        public final String f55788p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        @Nullable
        public final String f55789q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        @Nullable
        public final List<SelectedShippingInfo> f55790r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        @Nullable
        public final String f55791s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        @Nullable
        public final String f55792t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        @Nullable
        public final String f55793u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        @Nullable
        public final String f55794v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final boolean f55795w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final boolean f55796x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final boolean f55797y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        @Nullable
        public final String f55798z;

        public a() {
            throw null;
        }

        public a(ProductUltronDetail productUltronDetail, boolean z12, String str, String str2, String str3, String str4, String str5, String str6, int i12, String str7, String str8, String str9, String str10, String str11, SelectedShippingInfo selectedShippingInfo, String str12, String str13, List list, String str14, String str15, String str16, String str17, boolean z13, boolean z14, boolean z15, String str18, JSONObject jSONObject, String str19, boolean z16, String str20, String str21, String str22, String str23, String str24, boolean z17, String str25, String str26, String str27, String str28, String str29, boolean z18, boolean z19, boolean z22, String str30, String str31, String str32, Serializable serializable, String str33, String str34, String str35, String str36, int i13, int i14, int i15) {
            String str37 = (i13 & 16384) != 0 ? null : str8;
            String str38 = (i13 & 4194304) != 0 ? null : str12;
            String str39 = (i13 & 16777216) != 0 ? null : str13;
            List list2 = (i13 & 67108864) != 0 ? null : list;
            String str40 = (i13 & 268435456) != 0 ? null : str14;
            String str41 = (i13 & UCCore.VERIFY_POLICY_PAK_QUICK) != 0 ? null : str15;
            String str42 = (i13 & UCCore.VERIFY_POLICY_QUICK) != 0 ? null : str16;
            String str43 = (i13 & Integer.MIN_VALUE) != 0 ? null : str17;
            boolean z23 = (i14 & 2) != 0 ? false : z13;
            boolean z24 = (i14 & 4) != 0 ? false : z14;
            boolean z25 = (i14 & 8) != 0 ? false : z15;
            String str44 = (i14 & 32) != 0 ? null : str18;
            JSONObject jSONObject2 = (i14 & 64) != 0 ? null : jSONObject;
            String str45 = (i14 & 256) != 0 ? null : str19;
            boolean z26 = (i14 & 512) != 0 ? false : z16;
            String str46 = (i14 & 1024) != 0 ? null : str20;
            String str47 = (i14 & 2048) != 0 ? "handleInside" : str21;
            String str48 = (i14 & 4096) != 0 ? "addToCartAndBuyNow" : str22;
            String str49 = (i14 & ZCacheGlobal.ZCacheFeatureDisableIncrement) != 0 ? null : str23;
            String str50 = (i14 & ZCacheGlobal.ZCacheFeatureUseOldAWPServerAPI) != 0 ? null : str24;
            boolean z27 = (i14 & 262144) != 0 ? false : z17;
            String str51 = (i14 & SettingKeys.CREATE_FLAG_RENDER_STRATEGY_ONLY_VALID_ONCE) != 0 ? "false" : str25;
            String str52 = (i14 & 1048576) != 0 ? null : str26;
            String str53 = (i14 & UCCore.VERIFY_POLICY_WITH_SHA1) != 0 ? null : str27;
            String str54 = (i14 & 4194304) != 0 ? null : str28;
            String str55 = (i14 & 16777216) != 0 ? null : str29;
            boolean z28 = (i14 & 67108864) != 0 ? false : z18;
            boolean z29 = (i14 & 134217728) != 0 ? false : z19;
            boolean z31 = (i14 & 268435456) != 0 ? false : z22;
            String str56 = (i14 & UCCore.VERIFY_POLICY_PAK_QUICK) != 0 ? null : str30;
            String str57 = (i14 & UCCore.VERIFY_POLICY_QUICK) != 0 ? null : str31;
            String str58 = (i15 & 1) != 0 ? null : str32;
            Serializable serializable2 = (i15 & 2) != 0 ? null : serializable;
            String str59 = (i15 & 4) != 0 ? null : str33;
            String str60 = (i15 & 8) != 0 ? null : str34;
            String str61 = (i15 & 16) != 0 ? null : str35;
            String str62 = (i15 & 64) != 0 ? null : str36;
            this.f55773a = productUltronDetail;
            this.f55774b = z12;
            this.f55775c = str;
            this.f55776d = str2;
            this.f55777e = str3;
            this.f55778f = str4;
            this.f55779g = str5;
            this.f55780h = str6;
            this.f55781i = i12;
            this.f55782j = str7;
            this.f55783k = str37;
            this.f55784l = str9;
            this.f55785m = str10;
            this.f55786n = str11;
            this.f55787o = selectedShippingInfo;
            this.f55788p = str38;
            this.f55789q = str39;
            this.f55790r = list2;
            this.f55791s = str40;
            this.f55792t = str41;
            this.f55793u = str42;
            this.f55794v = str43;
            this.f55795w = z23;
            this.f55796x = z24;
            this.f55797y = z25;
            this.f55798z = str44;
            this.A = jSONObject2;
            this.B = str45;
            this.C = z26;
            this.D = str46;
            this.E = str47;
            this.F = str48;
            this.G = str49;
            this.H = str50;
            this.I = z27;
            this.J = str51;
            this.K = str52;
            this.L = str53;
            this.M = str54;
            this.N = str55;
            this.O = z28;
            this.P = z29;
            this.Q = z31;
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
            return InstrumentAPI.support(iSurgeon, "-1630433203") ? (ProductUltronDetail) iSurgeon.surgeon$dispatch("-1630433203", new Object[]{this}) : this.f55773a;
        }

        @NotNull
        public final String G() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "745084329") ? (String) iSurgeon.surgeon$dispatch("745084329", new Object[]{this}) : this.f55778f;
        }

        @Nullable
        public final String H() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1798112931") ? (String) iSurgeon.surgeon$dispatch("-1798112931", new Object[]{this}) : this.f55784l;
        }

        @Nullable
        public final String I() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "544511036") ? (String) iSurgeon.surgeon$dispatch("544511036", new Object[]{this}) : this.f55785m;
        }

        public final boolean J() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2044660816") ? ((Boolean) iSurgeon.surgeon$dispatch("2044660816", new Object[]{this})).booleanValue() : this.O;
        }

        @Nullable
        public final String K() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1276846948") ? (String) iSurgeon.surgeon$dispatch("-1276846948", new Object[]{this}) : this.f55776d;
        }

        @Nullable
        public final String L() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "668500700") ? (String) iSurgeon.surgeon$dispatch("668500700", new Object[]{this}) : this.f55775c;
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
            return InstrumentAPI.support(iSurgeon, "-94903820") ? (List) iSurgeon.surgeon$dispatch("-94903820", new Object[]{this}) : this.f55790r;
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
            return InstrumentAPI.support(iSurgeon, "-1296944308") ? (String) iSurgeon.surgeon$dispatch("-1296944308", new Object[]{this}) : this.f55780h;
        }

        @Nullable
        public final String S() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1735510876") ? (String) iSurgeon.surgeon$dispatch("-1735510876", new Object[]{this}) : this.f55789q;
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
            return InstrumentAPI.support(iSurgeon, "-1254851527") ? (String) iSurgeon.surgeon$dispatch("-1254851527", new Object[]{this}) : this.f55782j;
        }

        @Nullable
        public final String W() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1847387028") ? (String) iSurgeon.surgeon$dispatch("-1847387028", new Object[]{this}) : this.f55783k;
        }

        @Nullable
        public final String X() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1106791259") ? (String) iSurgeon.surgeon$dispatch("-1106791259", new Object[]{this}) : this.T;
        }

        public final boolean Y() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-826544351") ? ((Boolean) iSurgeon.surgeon$dispatch("-826544351", new Object[]{this})).booleanValue() : this.f55774b;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-614699252") ? (String) iSurgeon.surgeon$dispatch("-614699252", new Object[]{this}) : this.f55786n;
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
            return InstrumentAPI.support(iSurgeon, "-1599812457") ? (String) iSurgeon.surgeon$dispatch("-1599812457", new Object[]{this}) : this.f55792t;
        }

        @Nullable
        public final String h() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1892089150") ? (String) iSurgeon.surgeon$dispatch("-1892089150", new Object[]{this}) : this.f55791s;
        }

        @Nullable
        public final String i() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2073127547") ? (String) iSurgeon.surgeon$dispatch("-2073127547", new Object[]{this}) : this.f55798z;
        }

        @Nullable
        public final String j() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "908001075") ? (String) iSurgeon.surgeon$dispatch("908001075", new Object[]{this}) : this.W;
        }

        @Nullable
        public final String k() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "983662702") ? (String) iSurgeon.surgeon$dispatch("983662702", new Object[]{this}) : this.f55788p;
        }

        public final boolean l() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1848949505") ? ((Boolean) iSurgeon.surgeon$dispatch("1848949505", new Object[]{this})).booleanValue() : this.f55797y;
        }

        @Nullable
        public final SelectedShippingInfo m() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1470289191") ? (SelectedShippingInfo) iSurgeon.surgeon$dispatch("-1470289191", new Object[]{this}) : this.f55787o;
        }

        @Nullable
        public final String n() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-834640364") ? (String) iSurgeon.surgeon$dispatch("-834640364", new Object[]{this}) : this.f55794v;
        }

        @Nullable
        public final String o() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1271288013") ? (String) iSurgeon.surgeon$dispatch("-1271288013", new Object[]{this}) : this.f55779g;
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
            return InstrumentAPI.support(iSurgeon, "367044446") ? (String) iSurgeon.surgeon$dispatch("367044446", new Object[]{this}) : this.f55793u;
        }

        public final boolean s() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1594500269") ? ((Boolean) iSurgeon.surgeon$dispatch("-1594500269", new Object[]{this})).booleanValue() : this.I;
        }

        public final boolean t() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1574229472") ? ((Boolean) iSurgeon.surgeon$dispatch("1574229472", new Object[]{this})).booleanValue() : this.f55795w;
        }

        public final boolean u() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1110202915") ? ((Boolean) iSurgeon.surgeon$dispatch("-1110202915", new Object[]{this})).booleanValue() : this.f55796x;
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
            return InstrumentAPI.support(iSurgeon, "1447689846") ? (String) iSurgeon.surgeon$dispatch("1447689846", new Object[]{this}) : this.f55777e;
        }

        public final int y() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2029513564") ? ((Integer) iSurgeon.surgeon$dispatch("2029513564", new Object[]{this})).intValue() : this.f55781i;
        }

        @Nullable
        public final String z() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-251268993") ? (String) iSurgeon.surgeon$dispatch("-251268993", new Object[]{this}) : this.S;
        }
    }

    @NotNull
    public final a a(@Nullable Bundle bundle) {
        int i12;
        Object objM197constructorimpl;
        JSONObject object;
        Object objM197constructorimpl2;
        String string;
        String string2;
        String string3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1305556692")) {
            return (a) iSurgeon.surgeon$dispatch("-1305556692", new Object[]{this, bundle});
        }
        if (bundle == null) {
            return f55772b;
        }
        String string4 = bundle.getString("type", "");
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
            string10 = "";
        }
        Serializable serializable = bundle.getSerializable("detailData");
        ProductUltronDetail productUltronDetail = serializable instanceof ProductUltronDetail ? (ProductUltronDetail) serializable : null;
        Serializable serializable2 = bundle.getSerializable("skudetail");
        SkuDetailInfoVO skuDetailInfoVO = serializable2 instanceof SkuDetailInfoVO ? (SkuDetailInfoVO) serializable2 : null;
        if (TextUtils.isEmpty(string10)) {
            string10 = skuDetailInfoVO != null ? skuDetailInfoVO.productId : null;
            if (string10 == null) {
                string10 = "";
            }
        }
        String str3 = string10;
        String string11 = bundle.getString(kg0.a.PARA_FROM_PROMOTION_ID);
        String string12 = bundle.getString("promotionType");
        String string13 = bundle.getString("sourceType");
        String str4 = string13 == null ? "" : string13;
        String string14 = bundle.getString(FalcoSpanLayer.BUSINESS);
        String str5 = string14 == null ? "" : string14;
        String string15 = bundle.getString("fromPageHash");
        String str6 = string15 == null ? "" : string15;
        bundle.getString("shipFromId");
        bundle.getString(CommonConstant.KEY_CARRIER_ID);
        String string16 = bundle.getString("quantity");
        if (string16 != null) {
            try {
                i12 = Integer.parseInt(string16);
            } catch (Throwable th2) {
                objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
            }
        } else {
            i12 = 1;
        }
        if (i12 < 1) {
            i12 = 1;
        }
        objM197constructorimpl = Result.m197constructorimpl(Integer.valueOf(i12));
        if (Result.m203isFailureimpl(objM197constructorimpl)) {
            objM197constructorimpl = null;
        }
        Integer num = (Integer) objM197constructorimpl;
        int iIntValue = num != null ? num.intValue() : 1;
        boolean z12 = bundle.getBoolean("isVirtualTypeProduct", false);
        bundle.getString("ext");
        bundle.getBoolean("isClickAndCollectEnable");
        String string17 = bundle.getString("actId");
        Serializable serializable3 = bundle.getSerializable("dxSelectedShipping");
        SelectedShippingInfo selectedShippingInfo = serializable3 instanceof SelectedShippingInfo ? (SelectedShippingInfo) serializable3 : null;
        boolean z13 = bundle.getSerializable("oldSelectedFreightItem") instanceof CalculateFreightResult.FreightItem;
        String string18 = bundle.getString("detailTraceId");
        bundle.getString("detailPageSource");
        String string19 = bundle.getString(SellerStoreActivity.SPREAD_TYPE);
        bundle.getBoolean("hasClickedBuyNowBtn");
        List<SelectedShippingInfo> list = AISkuPanelFragment.W.a().get(str3);
        bundle.getString("shippingStyleCode");
        String string20 = bundle.getString(WidgetConstant.CHANNEL);
        String string21 = bundle.getString(AEPop.POP_BROADCAST_EVENT_ID);
        bundle.getString("btnText");
        Object obj = bundle.get("hideQuantity");
        boolean z14 = (obj == null || (string3 = obj.toString()) == null) ? false : Boolean.parseBoolean(string3);
        Object obj2 = bundle.get("hideShipping");
        boolean z15 = (obj2 == null || (string2 = obj2.toString()) == null) ? false : Boolean.parseBoolean(string2);
        Object obj3 = bundle.get("disableAddWhenInvalid");
        boolean z16 = (obj3 == null || (string = obj3.toString()) == null) ? false : Boolean.parseBoolean(string);
        String string22 = bundle.getString("combineBizType");
        try {
            object = JSON.parseObject(JSON.toJSONString(bundle.getSerializable("key_selectedSkuExtraInfo")));
            try {
                Result.m197constructorimpl(l.f58020a);
            } catch (Throwable th3) {
                th = th3;
                Result.m197constructorimpl(kotlin.g.a(th));
            }
        } catch (Throwable th4) {
            th = th4;
            object = null;
        }
        JSONObject jSONObject = object;
        String string23 = bundle.getString("pdpProgressBar");
        if (!TextUtils.isEmpty(string23)) {
            try {
                JSON.parseObject(string23);
                Result.m197constructorimpl(l.f58020a);
            } catch (Throwable th5) {
                Result.m197constructorimpl(kotlin.g.a(th5));
            }
        }
        String string24 = bundle.getString("pdp_ext_f");
        String string25 = bundle.getString("asynAddtoCart");
        boolean z17 = string25 != null ? Boolean.parseBoolean(string25) : false;
        String string26 = bundle.getString(JTrackParams.TRACK_PARAMS);
        bundle.getString("_launchTID");
        String string27 = bundle.getString("invokeType");
        String string28 = bundle.getString("bottomBarType");
        bundle.getString("orderParams");
        bundle.getString("addToCartParams");
        String string29 = bundle.getString("backEventName");
        String string30 = bundle.getString("backInfo");
        boolean z18 = bundle.getBoolean("fromPdp");
        String string31 = bundle.getString("showAddCartToast");
        if (string31 == null) {
            string31 = "false";
        }
        String str7 = string31;
        String string32 = bundle.getString("preselectLogisticsCompany");
        String string33 = bundle.getString("preselectLogisticsGroup");
        String string34 = bundle.getString("pdp_npi");
        bundle.getString(SellerStoreActivity.INVITATION_CODE);
        String string35 = bundle.getString("selectedSkuIds");
        bundle.getBoolean("skuPanelSwitchNew");
        boolean z19 = bundle.getBoolean("remindMeForClient");
        boolean z22 = bundle.getBoolean("fromNewUltronPdp");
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
            objM197constructorimpl2 = Result.m197constructorimpl(string43 != null ? Boolean.valueOf(Boolean.parseBoolean(string43)) : null);
        } catch (Throwable th6) {
            objM197constructorimpl2 = Result.m197constructorimpl(kotlin.g.a(th6));
        }
        Boolean bool = (Boolean) (Result.m203isFailureimpl(objM197constructorimpl2) ? null : objM197constructorimpl2);
        return new a(productUltronDetail, z12, str2, string9, str, str3, string4, str4, iIntValue, string5, string6, string11, string12, string17, selectedShippingInfo, string18, string19, list, string20, str5, str6, string21, z14, z15, z16, string22, jSONObject, string24, z17, string26, string27, string28, string30, string29, z18, str7, string32, string33, string34, string35, z19, z22, bool != null ? bool.booleanValue() : false, string36, string37, string38, serializable4, string39, string40, string41, string42, SettingKeys.CREATE_FLAG_RENDER_STRATEGY_ONLY_VALID_ONCE, 32768, 0);
    }
}
