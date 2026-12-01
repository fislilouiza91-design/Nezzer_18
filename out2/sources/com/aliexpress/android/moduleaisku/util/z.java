package com.aliexpress.android.moduleaisku.util;

import android.app.Activity;
import android.content.SharedPreferences;
import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.abtest.Variation;
import com.aliexpress.android.abtest.VariationSet;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.product.service.pojo.ProductUltronDetail;
import com.aliexpress.service.config.IAppConfig;
import com.taobao.orange.OrangeConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class z {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final z a;
    public static final boolean b;
    public static final boolean c;
    public static final boolean d;
    public static final boolean e;

    @Nullable
    public static volatile Boolean f;

    @Nullable
    public static volatile Boolean g;

    static {
        IAppConfig iAppConfigA;
        z zVar = new z();
        a = zVar;
        boolean zA1 = zVar.a1("allLocalFlash");
        b = zVar.a1("searchLocalFlashV2") || zA1;
        zVar.a1("channelLocalFlashV2");
        c = zVar.a1("supportLocalFlash") || zA1;
        d = zVar.a1("noFloorTemplate");
        y51.c cVarB = y51.c.b();
        e = (cVarB == null || (iAppConfigA = cVarB.a()) == null || !iAppConfigA.isDebug()) ? false : true;
        try {
            zVar.m0();
        } catch (Throwable unused) {
        }
    }

    public static boolean P(z zVar, String str) {
        Variation variation;
        String valueAsString;
        zVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1612285910")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1612285910", new Object[]{zVar, "page@3", str, "enable", "false", null})).booleanValue();
        }
        VariationSet variationSetA = vf0.c.d().a(str);
        boolean z = (variationSetA == null || (variation = variationSetA.getVariation("enable")) == null || (valueAsString = variation.getValueAsString("false")) == null) ? false : Boolean.parseBoolean(valueAsString);
        com.aliexpress.service.utils.l.a("ABTest", "module:" + str + ", result:" + z, new Object[0]);
        return z;
    }

    @JvmStatic
    public static final boolean l0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1696305263")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1696305263", new Object[0])).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "liftBarOpt", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean A() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-525609923")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-525609923", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "enableServerCacheHasPriceWhenLocalPageFlash", "false");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return false;
    }

    public final int A0() {
        Integer numH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1275435539")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1275435539", new Object[]{this})).intValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "localPageFlashSameFloorNum", "8");
        if (config == null || (numH = kotlin.text.s.h(config)) == null) {
            return 8;
        }
        return numH.intValue();
    }

    public final boolean B() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1116156152")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1116156152", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "enableSkuLocalPageFlash", "true");
        return (config != null ? Boolean.parseBoolean(config) : true) && P(this, "1753950069565");
    }

    public final boolean B0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "376550233")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("376550233", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "localSwitch", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean C() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-950130652")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-950130652", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "enableUpdateGalaxyTemplate", "false");
        return t1("enableUpdateGalaxyTemplate", config != null ? Boolean.parseBoolean(config) : false);
    }

    public final long C0() {
        Long lI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1727521760")) {
            return ((Long) iSurgeon.surgeon$dispatch("1727521760", new Object[]{this})).longValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "localSyncPostDelayTime", "0");
        if (config == null || (lI = kotlin.text.s.i(config)) == null) {
            return 0L;
        }
        return lI.longValue();
    }

    public final boolean D() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2003869101")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2003869101", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "excludePromotionToolCodes", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    @NotNull
    public final String D0() {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1658692312")) {
            return (String) iSurgeon.surgeon$dispatch("-1658692312", new Object[]{this});
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "longImageExp", "true");
        return (config == null || (string = config.toString()) == null) ? "true" : string;
    }

    public final boolean E() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-196874269")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-196874269", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "fakeMainPicOpt", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean E0() {
        int iIntValue;
        Integer numH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "301579387")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("301579387", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "lowDeviceNoSellPointFlipper", "true");
        boolean z = config != null ? Boolean.parseBoolean(config) : true;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1034310804")) {
            iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("-1034310804", new Object[]{this})).intValue();
        } else {
            String config2 = OrangeConfig.getInstance().getConfig("ae_detail_switches", "noSellPointFlipperDeviceLine", "45");
            iIntValue = (config2 == null || (numH = kotlin.text.s.h(config2)) == null) ? 45 : numH.intValue();
        }
        return z && dh0.v.a.b() < iIntValue;
    }

    public final boolean F() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-178418789")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-178418789", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "fixAboutGroupBuy", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final int F0() {
        Integer numH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1721481066")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1721481066", new Object[]{this})).intValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "lowPerfDeviceScoreLine", "54");
        if (config == null || (numH = kotlin.text.s.h(config)) == null) {
            return 54;
        }
        return numH.intValue();
    }

    public final boolean G() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1307182992")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1307182992", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "fixAddCartParamsTypeBug", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean G0() {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-131789606")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-131789606", new Object[]{this})).booleanValue();
        }
        String str = "KR;ES;MX;BR;US;UA;FR;PL;CL;IT";
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "fakeShippingInfoCountry", "KR;ES;MX;BR;US;UA;FR;PL;CL;IT");
        if (config != null && (string = config.toString()) != null) {
            str = string;
        }
        return kotlin.text.w.M(str, new String[]{";"}, 0, 6).contains(tg0.e.q().g());
    }

    public final boolean H() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "74038803")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("74038803", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "fixQuantityView", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean H0(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1950841859")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1950841859", new Object[]{this, str})).booleanValue();
        }
        return true;
    }

    public final boolean I() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2078213057")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2078213057", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "fixSkuAnchorBug", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean I0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-703030073")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-703030073", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "newPicViewCustomPageExpose", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean J() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "271294525")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("271294525", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "fixSkuQuantityWhenInit", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean J0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-562381612") ? ((Boolean) iSurgeon.surgeon$dispatch("-562381612", new Object[]{this})).booleanValue() : com.aliexpress.service.utils.t.b;
    }

    public final boolean K() {
        String str;
        String string;
        List list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-148336002")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-148336002", new Object[]{this})).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        String str2 = "veryLow";
        if (InstrumentAPI.support(iSurgeon2, "6093986")) {
            str = (String) iSurgeon2.surgeon$dispatch("6093986", new Object[]{this});
        } else {
            int iB = dh0.v.a.b();
            if (iB >= 80) {
                str = "high";
            } else if (iB >= 62) {
                str = "medium";
            } else if (iB >= 54) {
                str = "midLow";
            } else {
                str = iB >= 45 ? "low" : "veryLow";
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-818079190")) {
            list = (List) iSurgeon3.surgeon$dispatch("-818079190", new Object[]{this});
        } else {
            ArrayList arrayList = new ArrayList();
            try {
                String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "floorTemplatePureTextSKULevel", "veryLow");
                if (config != null && (string = config.toString()) != null) {
                    str2 = string;
                }
                Result.constructor-impl(Boolean.valueOf(arrayList.addAll(kotlin.collections.y.j0(kotlin.text.w.M(str2, new String[]{","}, 0, 6)))));
                list = arrayList;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                list = arrayList;
            }
        }
        return list.contains(str);
    }

    public final int K0() {
        Integer numH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1410998593")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1410998593", new Object[]{this})).intValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "pageFlashBlur", "0");
        if (config == null || (numH = kotlin.text.s.h(config)) == null) {
            return 0;
        }
        return numH.intValue();
    }

    public final boolean L(@Nullable String str) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        boolean zT1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-914504027")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-914504027", new Object[]{this, str})).booleanValue();
        }
        if (B0() && c) {
            return true;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "777106422")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("777106422", new Object[]{this})).booleanValue();
        } else {
            if (g == null) {
                String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "enableSaveCacheForFixed", "false");
                if (config != null) {
                    Boolean.parseBoolean(config);
                }
                String config2 = OrangeConfig.getInstance().getConfig("ae_detail_switches", "enable_save_by_net", "true");
                g = Boolean.valueOf(config2 != null ? Boolean.parseBoolean(config2) : true);
            }
            Boolean bool = g;
            zBooleanValue = bool != null ? bool.booleanValue() : false;
        }
        if (!zBooleanValue) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1034232543")) {
                zBooleanValue2 = ((Boolean) iSurgeon3.surgeon$dispatch("1034232543", new Object[]{this})).booleanValue();
            } else {
                if (f == null) {
                    String config3 = OrangeConfig.getInstance().getConfig("ae_detail_switches", "enableSaveCacheForFixed", "false");
                    if (config3 != null) {
                        Boolean.parseBoolean(config3);
                    }
                    String config4 = OrangeConfig.getInstance().getConfig("ae_detail_switches", "enable_save_by_web", "true");
                    f = Boolean.valueOf(config4 != null ? Boolean.parseBoolean(config4) : true);
                }
                Boolean bool2 = f;
                zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
            }
            if (!zBooleanValue2) {
                if (M(str)) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "1278674637")) {
                        zT1 = ((Boolean) iSurgeon4.surgeon$dispatch("1278674637", new Object[]{this})).booleanValue();
                    } else {
                        String config5 = OrangeConfig.getInstance().getConfig("ae_detail_switches", "detail_local_flash_enable", "true");
                        zT1 = t1("searchLocalFlash", config5 != null ? Boolean.parseBoolean(config5) : true);
                    }
                    if (zT1) {
                    }
                }
                return false;
            }
        }
        return true;
    }

    public final boolean L0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1125557899")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1125557899", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "pageFlashRealPriceView2", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean M(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1847255668")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1847255668", new Object[]{this, str})).booleanValue();
        }
        try {
            String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "local_flash_source_scene_spm", "a1z65.productlist.prod.,a1z65.detail.rcmdprod.,a1z65.home.10009201.,a1z65.cart.rcmdprod.");
            if (config == null) {
                config = "a1z65.productlist.prod.";
            }
            for (String str2 : kotlin.text.w.M(config, new String[]{","}, 0, 6)) {
                if (str != null && kotlin.text.t.t(str, str2, false)) {
                    return true;
                }
            }
            Result.constructor-impl(kotlin.l.a);
            return false;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return false;
        }
    }

    @NotNull
    public final List<String> M0() {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2007738542")) {
            return (List) iSurgeon.surgeon$dispatch("2007738542", new Object[]{this});
        }
        OrangeConfig orangeConfig = OrangeConfig.getInstance();
        String str = InitSecurityBridge.BLANK_STRING;
        String config = orangeConfig.getConfig("ae_detail_switches", "pageFlashSpmUrlBlackList", InitSecurityBridge.BLANK_STRING);
        if (config != null && (string = config.toString()) != null) {
            str = string;
        }
        return str.length() == 0 ? new ArrayList() : kotlin.collections.y.j0(kotlin.text.w.M(str, new String[]{","}, 0, 6));
    }

    public final boolean N() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "689256200")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("689256200", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "fromSearchNoChannel", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final void N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1183195683")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-1183195683", new Object[]{this})).getClass();
            return;
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "pdpBuyParamsLocal", "false");
        if (config != null) {
            Boolean.parseBoolean(config);
        }
    }

    public final boolean O() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1906256247")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1906256247", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean O0(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1634032654") ? ((Boolean) iSurgeon.surgeon$dispatch("1634032654", new Object[]{this, str})).booleanValue() : P0();
    }

    public final boolean P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1912677554")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1912677554", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Nullable
    public final String Q(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "170834458")) {
            return (String) iSurgeon.surgeon$dispatch("170834458", new Object[]{this, jSONObject});
        }
        if (Z(jSONObject)) {
            return "islandPdp";
        }
        if (Y(jSONObject)) {
            return "choicePdp";
        }
        return null;
    }

    public final boolean Q0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "622744437")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("622744437", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "placeOrderUrlNew", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    @NotNull
    public final String R() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-729597256")) {
            return (String) iSurgeon.surgeon$dispatch("-729597256", new Object[]{this});
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "ahe_degrade_list", InitSecurityBridge.BLANK_STRING);
        return config == null ? InitSecurityBridge.BLANK_STRING : config;
    }

    public final boolean R0(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "40101811")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("40101811", new Object[]{this, str})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "preRequestGetLocalFlash", "true");
        return (config != null ? Boolean.parseBoolean(config) : true) && L(str);
    }

    public final long S() {
        Long lI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1994658189")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1994658189", new Object[]{this})).longValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "buyNowTipsDelay", "300");
        if (config == null || (lI = kotlin.text.s.i(config)) == null) {
            return 300L;
        }
        return lI.longValue();
    }

    public final boolean S0(@Nullable JSONObject jSONObject) {
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-314614800")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-314614800", new Object[]{this, jSONObject})).booleanValue();
        }
        Boolean bool = (jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("bottomBarExtraInfo")) == null) ? null : jSONObject2.getBoolean("preSaleOrder");
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean T() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1240161154")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1240161154", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "descLoadPicOpt", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final long T0() {
        Long lI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-858713888")) {
            return ((Long) iSurgeon.surgeon$dispatch("-858713888", new Object[]{this})).longValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "priceAnimationHour", "86400000");
        if (config == null || (lI = kotlin.text.s.i(config)) == null) {
            return 86400000L;
        }
        return lI.longValue();
    }

    public final double U() {
        Double dF;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1343163398")) {
            return ((Double) iSurgeon.surgeon$dispatch("-1343163398", new Object[]{this})).doubleValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "wideAspectRatioConfig", "0.75");
        if (config == null || (dF = kotlin.text.s.f(config)) == null) {
            return 0.75d;
        }
        return dF.doubleValue();
    }

    public final boolean U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1603119478")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1603119478", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "priceLocalFlash2", "false");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return false;
    }

    @Nullable
    public final String V() {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-387679685")) {
            return (String) iSurgeon.surgeon$dispatch("-387679685", new Object[]{this});
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "globalFakeShippingTitleColor", "#000000");
        return (config == null || (string = config.toString()) == null) ? "#000000" : string;
    }

    public final boolean V0(@Nullable JSONObject jSONObject) {
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1733850860")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1733850860", new Object[]{this, jSONObject})).booleanValue();
        }
        Boolean bool = (jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("bottomBarExtraInfo")) == null) ? null : jSONObject2.getBoolean("quickOrder");
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean W() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1358141170")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1358141170", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "hookWidthHeight", "false");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return false;
    }

    public final boolean W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1364132091")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1364132091", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "realDataSemiPreLoad", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean X() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "690275057")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("690275057", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "imgForceSize", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean X0(@Nullable String str) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-612598996")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-612598996", new Object[]{this, str})).booleanValue();
        }
        if (str != null) {
            String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "remove_desc_gif", "true");
            boolean z = config != null ? Boolean.parseBoolean(config) : true;
            OrangeConfig orangeConfig = OrangeConfig.getInstance();
            String str2 = InitSecurityBridge.BLANK_STRING;
            String config2 = orangeConfig.getConfig("ae_detail_ab", "remove_desc_gif_item_ids", InitSecurityBridge.BLANK_STRING);
            if (config2 != null && (string = config2.toString()) != null) {
                str2 = string;
            }
            if (kotlin.text.w.u(str2, str, false) && z) {
                return true;
            }
        }
        return false;
    }

    public final boolean Y(@Nullable JSONObject jSONObject) {
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-79037178")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-79037178", new Object[]{this, jSONObject})).booleanValue();
        }
        return kotlin.jvm.internal.i.a((jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("itemTagInfo")) == null) ? null : jSONObject2.getString("choice2Cart"), "true");
    }

    public final boolean Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "103662653")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("103662653", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "removeGifInDesc", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean Z(@Nullable JSONObject jSONObject) {
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "890543845")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("890543845", new Object[]{this, jSONObject})).booleanValue();
        }
        return kotlin.jvm.internal.i.a((jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("itemTagInfo")) == null) ? null : jSONObject2.getString("choice3Cart"), "true");
    }

    public final boolean Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1542350772")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1542350772", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "repeatCacheHasPrice", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1397101680")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1397101680", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "addFromPageHash", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean a0(@Nullable JSONObject jSONObject) {
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1529736484")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1529736484", new Object[]{this, jSONObject})).booleanValue();
        }
        return kotlin.jvm.internal.i.a((jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("footRibbonInfo")) == null) ? null : jSONObject2.getString("type"), "find_similar");
    }

    public final boolean a1(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-391387676")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-391387676", new Object[]{this, str})).booleanValue();
        }
        try {
            return Log.isLoggable(str, 3);
        } catch (Throwable unused) {
            return false;
        }
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1910251834")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1910251834", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "adjustSkuIdUpdate", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean b0(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1358927770")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1358927770", new Object[]{this, jSONObject})).booleanValue();
        }
        return kotlin.jvm.internal.i.a(jSONObject != null ? jSONObject.getString("bottomBarType") : null, "groupBuy");
    }

    public final boolean b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1959703178")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1959703178", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "serverReportText", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean c(@Nullable JSONObject jSONObject) {
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-196310692")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-196310692", new Object[]{this, jSONObject})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "anchor_unselected_prop", "true");
        boolean z = config != null ? Boolean.parseBoolean(config) : true;
        Boolean bool = (jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("appSwitchInfo")) == null) ? null : jSONObject2.getBoolean("anchorUnselectedProperty");
        return z && (bool == null ? false : bool.booleanValue());
    }

    public final boolean c0(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1817188737")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1817188737", new Object[]{this, jSONObject})).booleanValue();
        }
        Boolean bool = jSONObject != null ? jSONObject.getBoolean("isShareGroupProduct") : null;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-814328295")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-814328295", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "shipLocalFlash", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1933325677") ? ((Boolean) iSurgeon.surgeon$dispatch("1933325677", new Object[]{this})).booleanValue() : P(this, "1757923856065");
    }

    public final boolean d0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "806336229")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("806336229", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "isHideTabLayout", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1568767973")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1568767973", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "shippingIconMargin", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "99601669")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("99601669", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "brandStoryBlur", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean e0(@Nullable JSONObject jSONObject) {
        boolean zBooleanValue;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1009099858")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1009099858", new Object[]{this, jSONObject})).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "698011210")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("698011210", new Object[]{a})).booleanValue();
        } else {
            String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "useNewBlackLight", "true");
            zBooleanValue = config != null ? Boolean.parseBoolean(config) : true;
        }
        if (zBooleanValue) {
            Boolean bool = (jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("appSwitchInfo")) == null) ? null : jSONObject2.getBoolean("showBlackLightPage");
            if (bool == null ? false : bool.booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final boolean e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "900588111")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("900588111", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "showNewAddCartToast", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1546812699")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1546812699", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "buyNowChangeSourceType", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean f0(@Nullable JSONObject jSONObject) {
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "689426217")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("689426217", new Object[]{this, jSONObject})).booleanValue();
        }
        Boolean bool = (jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("appSwitchInfo")) == null) ? null : jSONObject2.getBoolean("hideFloatCart");
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1870570645")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1870570645", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "skuAnrFix", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean g(@Nullable ProductUltronDetail productUltronDetail) {
        ProductUltronDetail.BizSceneInfo bizSceneInfo;
        Map map;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1044623185")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1044623185", new Object[]{this, productUltronDetail})).booleanValue();
        }
        if (productUltronDetail == null || (bizSceneInfo = productUltronDetail.bizSceneInfo) == null || (map = bizSceneInfo.featureMap) == null || (str = (String) map.get("dailyFloatingCart")) == null) {
            return false;
        }
        return Boolean.parseBoolean(str);
    }

    public final boolean g0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1884127300")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1884127300", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "littleBusinessReport", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    @NotNull
    public final String g1() {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-138991271")) {
            return (String) iSurgeon.surgeon$dispatch("-138991271", new Object[]{this});
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "sku_ahe_degrade_list", InitSecurityBridge.BLANK_STRING);
        return (config == null || (string = config.toString()) == null) ? InitSecurityBridge.BLANK_STRING : string;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1967665224")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1967665224", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "deepLinkUseDefaultFlash", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean h0(int i, @Nullable String str) {
        boolean zBooleanValue;
        String config;
        boolean z;
        String config2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "950328809")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("950328809", new Object[]{this, str, Integer.valueOf(i)})).booleanValue();
        }
        if (str != null && str.length() != 0) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1947102796")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1947102796", new Object[]{this})).booleanValue();
            } else {
                String config3 = OrangeConfig.getInstance().getConfig("detail_player_config", "downgradeVideoPlay", "false");
                zBooleanValue = config3 != null ? Boolean.parseBoolean(config3) : false;
            }
            if (zBooleanValue) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-512124796")) {
                    config = (String) iSurgeon3.surgeon$dispatch("-512124796", new Object[]{this});
                } else {
                    config = OrangeConfig.getInstance().getConfig("detail_player_config", "downgradeVideoApiLevel", "33");
                    if (config == null) {
                        config = "33";
                    }
                }
                List listM = kotlin.text.w.M(config, new String[]{","}, 0, 6);
                if (!(listM instanceof Collection) || !listM.isEmpty()) {
                    Iterator it = listM.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        if (kotlin.jvm.internal.i.a(kotlin.text.w.X((String) it.next()).toString(), String.valueOf(i))) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = false;
                    break;
                }
                if (z) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "2005758314")) {
                        config2 = (String) iSurgeon4.surgeon$dispatch("2005758314", new Object[]{this});
                    } else {
                        config2 = OrangeConfig.getInstance().getConfig("detail_player_config", "downgradeVideoUrls", InitSecurityBridge.BLANK_STRING);
                        if (config2 == null) {
                            config2 = InitSecurityBridge.BLANK_STRING;
                        }
                    }
                    if (!(config2.length() == 0)) {
                        return kotlin.text.w.u(config2, str, false);
                    }
                }
            }
        }
        return false;
    }

    public final boolean h1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "626134768")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("626134768", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "skuUseAncContainer", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-920492988")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-920492988", new Object[]{this})).booleanValue();
        }
        int iB = dh0.v.a.b();
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "delayInitPlayer", "54");
        return iB <= (config != null ? Integer.parseInt(config) : 54);
    }

    public final boolean i0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1599664908")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1599664908", new Object[]{this})).booleanValue();
        }
        try {
            Activity activityF = kb0.a.c().f();
            return activityF != null && ((double) com.aliexpress.service.utils.a.i(activityF)) / ((double) com.aliexpress.service.utils.a.h(activityF)) > 0.56d;
        } catch (Exception unused) {
        }
    }

    public final boolean i1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1559959818")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1559959818", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "skuLocalFlash", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final float j() {
        Float fG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1943352066")) {
            return ((Float) iSurgeon.surgeon$dispatch("-1943352066", new Object[]{this})).floatValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "descImageExceptionRatio", "2");
        if (config == null || (fG = kotlin.text.s.g(config)) == null) {
            return 2.0f;
        }
        return fG.floatValue();
    }

    @Nullable
    public final String j0() {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1110415745")) {
            return (String) iSurgeon.surgeon$dispatch("-1110415745", new Object[]{this});
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "krFakeShippingTitleColor", "#2ABD05");
        return (config == null || (string = config.toString()) == null) ? "#2ABD05" : string;
    }

    public final boolean j1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-530843068")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-530843068", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "skuNoWVListenerByMeasure", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final float k() {
        Float fG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "99162450")) {
            return ((Float) iSurgeon.surgeon$dispatch("99162450", new Object[]{this})).floatValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "descImageExceptionRatio", "3.0");
        if (config == null || (fG = kotlin.text.s.g(config)) == null) {
            return 3.0f;
        }
        return fG.floatValue();
    }

    public final long k0() {
        Long lI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1627942603")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1627942603", new Object[]{this})).longValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "layoutStateScrollIdleIntervalMs", "200");
        if (config == null || (lI = kotlin.text.s.i(config)) == null) {
            return 200L;
        }
        long jLongValue = lI.longValue();
        if (0 > jLongValue || jLongValue >= 60001) {
            lI = null;
        }
        if (lI != null) {
            return lI.longValue();
        }
        return 200L;
    }

    public final boolean k1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1108008356")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1108008356", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "skuSupportCps", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final int l() {
        Integer numH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "537710950")) {
            return ((Integer) iSurgeon.surgeon$dispatch("537710950", new Object[]{this})).intValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "descImageExceptionWidth", "200");
        if (config == null || (numH = kotlin.text.s.h(config)) == null) {
            return 200;
        }
        return numH.intValue();
    }

    public final boolean l1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "976532035")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("976532035", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "skuTTINoOtherApi", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-409041117")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-409041117", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "descImageExceptionWidthSwitch", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00d5  */
    public final void m0() {
        boolean z;
        IAppConfig iAppConfigA;
        boolean z2 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-481697373")) {
            ((Long) iSurgeon.surgeon$dispatch("-481697373", new Object[]{this})).getClass();
            return;
        }
        y51.c cVarB = y51.c.b();
        if (cVarB == null || (iAppConfigA = cVarB.a()) == null || !iAppConfigA.isDebug() || !((za0.g) za0.k.d(za0.g.class)).n()) {
            String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "enableTooLongLocalForFixed", "true");
            if (config != null ? Boolean.parseBoolean(config) : true) {
                try {
                    String str = "{\n    \"80\": {\n        \"enable\": \"false\",\n        \"timeout\": \"6000\"\n    },\n    \"62\": {\n        \"enable\": \"true\",\n        \"timeout\": \"4500\"\n    },\n    \"54\": {\n        \"enable\": \"true\",\n        \"timeout\": \"3500\"\n        \"specCoun\": \"BR\"\n        \"specTimeout\": \"2500\"\n    },\n    \"45\": {\n        \"enable\": \"true\",\n        \"timeout\": \"2500\"\n    },\n    \"0\": {\n        \"enable\": \"true\",\n        \"timeout\": \"2500\"\n    }\n}";
                    String config2 = OrangeConfig.getInstance().getConfig("ae_detail_switches", "pdp_load_too_long_opt", "{\n    \"80\": {\n        \"enable\": \"false\",\n        \"timeout\": \"6000\"\n    },\n    \"62\": {\n        \"enable\": \"true\",\n        \"timeout\": \"4500\"\n    },\n    \"54\": {\n        \"enable\": \"true\",\n        \"timeout\": \"3500\"\n        \"specCoun\": \"BR\"\n        \"specTimeout\": \"2500\"\n    },\n    \"45\": {\n        \"enable\": \"true\",\n        \"timeout\": \"2500\"\n    },\n    \"0\": {\n        \"enable\": \"true\",\n        \"timeout\": \"2500\"\n    }\n}");
                    if (config2 != null) {
                        str = config2;
                    }
                    JSONObject object = JSON.parseObject(str);
                    int iB = dh0.v.a.b();
                    Set setKeySet = object.keySet();
                    kotlin.jvm.internal.i.e(setKeySet, "orangeConfig.keys");
                    for (String str2 : kotlin.collections.y.e0(setKeySet, new y())) {
                        kotlin.jvm.internal.i.e(str2, "it");
                        if (iB >= Integer.parseInt(str2)) {
                            JSONObject jSONObject = object.getJSONObject(str2);
                            if (jSONObject != null ? kotlin.jvm.internal.i.a(jSONObject.getBoolean("enable"), Boolean.TRUE) : false) {
                                String string = jSONObject.getString("specCoun");
                                if (string == null) {
                                    z = false;
                                } else if (string.length() > 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    String string2 = jSONObject.getString("specCoun");
                                    if (string2 != null) {
                                        String strG = tg0.e.q().g();
                                        kotlin.jvm.internal.i.e(strG, "getInstance().countryCode");
                                        if (kotlin.text.w.u(string2, strG, false)) {
                                            z2 = true;
                                        }
                                    }
                                    if (z2) {
                                        jSONObject.getLong("specTimeout");
                                    }
                                }
                                kotlin.jvm.internal.i.e(jSONObject.getLong("timeout"), "{\n                      …t\")\n                    }");
                                return;
                            }
                            return;
                        }
                    }
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
        }
    }

    public final boolean m1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1174639412")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1174639412", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "sku_use_ahe", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    @NotNull
    public final String n() {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-459571734")) {
            return (String) iSurgeon.surgeon$dispatch("-459571734", new Object[]{this});
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "descImageOptFormat", ".jpg,.png,.jpeg,.webp,.gif");
        return (config == null || (string = config.toString()) == null) ? ".jpg,.png,.jpeg,.webp,.gif" : string;
    }

    public final boolean n0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "357036987")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("357036987", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final long n1() {
        Long lI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1802816655")) {
            return ((Long) iSurgeon.surgeon$dispatch("1802816655", new Object[]{this})).longValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "streamTimeOutTime", "10000");
        if (config == null || (lI = kotlin.text.s.i(config)) == null) {
            return 10000L;
        }
        return lI.longValue();
    }

    @NotNull
    public final String o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-34183500")) {
            return (String) iSurgeon.surgeon$dispatch("-34183500", new Object[]{this});
        }
        try {
            int iB = dh0.v.a.b();
            if (iB >= 80) {
                return "high";
            }
            if (iB >= 62) {
                return "medium";
            }
            if (iB >= 54) {
                return "midLow";
            }
            return iB >= 45 ? "low" : "veryLow";
        } catch (Exception unused) {
            return "medium";
        }
    }

    public final boolean o0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1747405663")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1747405663", new Object[]{this})).booleanValue();
        }
        int iB = dh0.v.a.b();
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "localFlashNativePlaceHolder", "54");
        return t1("localFlashNativePlaceHolder", iB <= (config != null ? Integer.parseInt(config) : 54));
    }

    public final long o1() {
        Long lI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1134128426")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1134128426", new Object[]{this})).longValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "subSequentTimeOutTime", "10000");
        if (config == null || (lI = kotlin.text.s.i(config)) == null) {
            return 10000L;
        }
        return lI.longValue();
    }

    public final boolean p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1765579430")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1765579430", new Object[]{this})).booleanValue();
        }
        int iB = dh0.v.a.b();
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "downGradePriceBanner", "54");
        return t1("downGradePriceBanner", iB <= (config != null ? Integer.parseInt(config) : 54));
    }

    public final boolean p0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "337118710")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("337118710", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "localFlashOptSwitch", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean p1(@Nullable ProductUltronDetail productUltronDetail) {
        boolean zBooleanValue;
        ProductUltronDetail.BizSceneInfo bizSceneInfo;
        Map map;
        String str;
        ProductUltronDetail.BizSceneInfo bizSceneInfo2;
        ProductUltronDetail.BizSceneInfo.ExtraInfoDTO extraInfoDTO;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1039022121")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1039022121", new Object[]{this, productUltronDetail})).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-626886885")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-626886885", new Object[]{this, productUltronDetail})).booleanValue();
        } else {
            zBooleanValue = (productUltronDetail == null || (bizSceneInfo = productUltronDetail.bizSceneInfo) == null || (map = bizSceneInfo.featureMap) == null || (str = (String) map.get("floatingCart")) == null) ? false : Boolean.parseBoolean(str);
        }
        if (zBooleanValue) {
            if (kotlin.jvm.internal.i.a((productUltronDetail == null || (bizSceneInfo2 = productUltronDetail.bizSceneInfo) == null || (extraInfoDTO = bizSceneInfo2.extraInfo) == null) ? null : extraInfoDTO.floatingCartVersion, "3.0")) {
                return true;
            }
        }
        return false;
    }

    public final boolean q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2054203269")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2054203269", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "enableBuyTogether", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean q0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-461279082")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-461279082", new Object[]{this})).booleanValue();
        }
        if (B0() && d) {
            return false;
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "localFlashUseFloorTemplate", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean q1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1128413263")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1128413263", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "supportPriceAnim", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean r() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-505822883")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-505822883", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("detail_player_config", "enableH265", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    @NotNull
    public final List<String> r0() {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "966830346")) {
            return (List) iSurgeon.surgeon$dispatch("966830346", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        String str = "galaxy_main_sku_pic,galaxy_main_sku_tile,galaxy_sku_clothes_kr,galaxy_sku_kr_revision_new,galaxy_main_sku_nonselectable";
        try {
            String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "localGalaxyPageFlashSku", "galaxy_main_sku_pic,galaxy_main_sku_tile,galaxy_sku_clothes_kr,galaxy_sku_kr_revision_new,galaxy_main_sku_nonselectable");
            if (config != null && (string = config.toString()) != null) {
                str = string;
            }
            arrayList = kotlin.collections.y.j0(kotlin.text.w.M(str, new String[]{","}, 0, 6));
            Result.constructor-impl(kotlin.l.a);
            return arrayList;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return arrayList;
        }
    }

    public final boolean r1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1810882569")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1810882569", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "supportPriceCouponAnim", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "393770421")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("393770421", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "enableDescImgExceptionRatioSwitch", "true");
        boolean z = config != null ? Boolean.parseBoolean(config) : true;
        String config2 = OrangeConfig.getInstance().getConfig("ae_detail_switches", "enableDescImageExceptionRatio", "false");
        return (config2 != null ? Boolean.parseBoolean(config2) : false) || (P(this, "1763000543584") && z);
    }

    @NotNull
    public final List<String> s0() {
        String string;
        String str = "ahe$galaxy_star_sold,ahe$galaxy_kr_rating";
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "190093417")) {
            return (List) iSurgeon.surgeon$dispatch("190093417", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        try {
            String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "localGalaxyPageFlashStar", "ahe$galaxy_star_sold,ahe$galaxy_kr_rating");
            if (config != null && (string = config.toString()) != null) {
                str = string;
            }
            arrayList = kotlin.collections.y.j0(kotlin.text.w.M(str, new String[]{","}, 0, 6));
            Result.constructor-impl(kotlin.l.a);
            return arrayList;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return arrayList;
        }
    }

    public final boolean s1(@Nullable JSONObject jSONObject) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "351244908")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("351244908", new Object[]{this, jSONObject})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "stealthSelectionNew", "true");
        return jSONObject != null && (string = jSONObject.getString("stealthSelection")) != null && Boolean.parseBoolean(string) && (config != null ? Boolean.parseBoolean(config) : true);
    }

    public final boolean t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1317531307")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1317531307", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "enableExcludeExtForReapt2d", "false");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return false;
    }

    @NotNull
    public final List<String> t0() {
        String string;
        String str = InitSecurityBridge.BLANK_STRING;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-461369188")) {
            return (List) iSurgeon.surgeon$dispatch("-461369188", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        try {
            String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "localPageFlashClothCategory2ID", InitSecurityBridge.BLANK_STRING);
            if (config != null && (string = config.toString()) != null) {
                str = string;
            }
            arrayList = kotlin.collections.y.j0(kotlin.text.w.M(str, new String[]{","}, 0, 6));
            Result.constructor-impl(kotlin.l.a);
            return arrayList;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return arrayList;
        }
    }

    public final boolean t1(@Nullable String str, boolean z) {
        Boolean boolA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1008823213")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1008823213", new Object[]{this, str, Boolean.valueOf(z)})).booleanValue();
        }
        return (!e || !B0() || str.length() == 0 || (boolA = e.a.a(str)) == null) ? z : boolA.booleanValue();
    }

    public final boolean u() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "700385256")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("700385256", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "enableFakeBottomBar", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    @NotNull
    public final List<String> u0() {
        String string;
        String str = InitSecurityBridge.BLANK_STRING;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-250018275")) {
            return (List) iSurgeon.surgeon$dispatch("-250018275", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        try {
            String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "localPageFlashClothCategory3ID", InitSecurityBridge.BLANK_STRING);
            if (config != null && (string = config.toString()) != null) {
                str = string;
            }
            arrayList = kotlin.collections.y.j0(kotlin.text.w.M(str, new String[]{","}, 0, 6));
            Result.constructor-impl(kotlin.l.a);
            return arrayList;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return arrayList;
        }
    }

    public final boolean u1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "582541")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("582541", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "updateGroupBuyAdjustInfo", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean v() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "9165870")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("9165870", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("detail_player_config", "enableH265", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    @NotNull
    public final List<String> v0() {
        String string;
        String str = InitSecurityBridge.BLANK_STRING;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-38667362")) {
            return (List) iSurgeon.surgeon$dispatch("-38667362", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        try {
            String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "localPageFlashClothCategory4ID", InitSecurityBridge.BLANK_STRING);
            if (config != null && (string = config.toString()) != null) {
                str = string;
            }
            arrayList = kotlin.collections.y.j0(kotlin.text.w.M(str, new String[]{","}, 0, 6));
            Result.constructor-impl(kotlin.l.a);
            return arrayList;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return arrayList;
        }
    }

    public final boolean v1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1557114443")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1557114443", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "use_ahe", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean w() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1769633709")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1769633709", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "enableLayoutStateTrack", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    @NotNull
    public final List<String> w0() {
        String string;
        String str = InitSecurityBridge.BLANK_STRING;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-238608023")) {
            return (List) iSurgeon.surgeon$dispatch("-238608023", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        try {
            String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "localPageFlashClothCategoryElseID", InitSecurityBridge.BLANK_STRING);
            if (config != null && (string = config.toString()) != null) {
                str = string;
            }
            arrayList = kotlin.collections.y.j0(kotlin.text.w.M(str, new String[]{","}, 0, 6));
            Result.constructor-impl(kotlin.l.a);
            return arrayList;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return arrayList;
        }
    }

    public final boolean w1() {
        IAppConfig iAppConfigA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-239988027")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-239988027", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "useFlowStyleRequest", "true");
        boolean z = config != null ? Boolean.parseBoolean(config) : true;
        y51.c cVarB = y51.c.b();
        if (cVarB == null || (iAppConfigA = cVarB.a()) == null || !iAppConfigA.isDebug()) {
            return z;
        }
        return z && !ib0.a.c().a("pdp_close_stream", false);
    }

    public final boolean x() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-807378171")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-807378171", new Object[]{this})).booleanValue();
        }
        if (B0() && b) {
            return P0();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "enableLocalPageFlashV2", "true");
        return (config != null ? Boolean.parseBoolean(config) : true) && P0();
    }

    @NotNull
    public final List<String> x0() {
        Collection arrayList;
        String string;
        Collection arrayList2;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1487519760")) {
            return (List) iSurgeon.surgeon$dispatch("1487519760", new Object[]{this});
        }
        ArrayList arrayList3 = new ArrayList();
        if (kotlin.jvm.internal.i.a(tg0.e.q().g(), "KR") || kotlin.jvm.internal.i.a(tg0.e.q().g(), "JP")) {
            String str = "200000345,200000343,310,200000937,311,200000947,200000500,322,200000950,301,200001866,200574005";
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1964672284")) {
                arrayList = (List) iSurgeon2.surgeon$dispatch("-1964672284", new Object[]{this});
            } else {
                arrayList = new ArrayList();
                try {
                    String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "localPageFlashClothCategoryIDForKR", "200000345,200000343,310,200000937,311,200000947,200000500,322,200000950,301,200001866,200574005");
                    if (config != null && (string = config.toString()) != null) {
                        str = string;
                    }
                    arrayList = kotlin.collections.y.j0(kotlin.text.w.M(str, new String[]{","}, 0, 6));
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
            arrayList3.addAll(arrayList);
        } else {
            String str2 = "200000345,200000343,322";
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1651803328")) {
                arrayList2 = (List) iSurgeon3.surgeon$dispatch("1651803328", new Object[]{this});
            } else {
                arrayList2 = new ArrayList();
                try {
                    String config2 = OrangeConfig.getInstance().getConfig("ae_detail_switches", "localPageFlashClothCategoryIDForGlobal", "200000345,200000343,322");
                    if (config2 != null && (string2 = config2.toString()) != null) {
                        str2 = string2;
                    }
                    arrayList2 = kotlin.collections.y.j0(kotlin.text.w.M(str2, new String[]{","}, 0, 6));
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th2) {
                    Result.constructor-impl(kotlin.g.a(th2));
                }
            }
            arrayList3.addAll(arrayList2);
        }
        return arrayList3;
    }

    public final boolean x1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "623541633")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("623541633", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "useListForSkuPVIds", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1838606621")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1838606621", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "enablePageFlashSkuList", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final float y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "967313929")) {
            return ((Float) iSurgeon.surgeon$dispatch("967313929", new Object[]{this})).floatValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "localPageFlashHeadImgDownBorder", "0.74");
        if (config != null) {
            return Float.parseFloat(config);
        }
        return 0.74f;
    }

    public final boolean y1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "802640378")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("802640378", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "useServerProductId", "true");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }

    public final boolean z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "245681628")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("245681628", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "enableRepeat2DetailLocalCache", "true");
        return t1("enableRepeatCache", config != null ? Boolean.parseBoolean(config) : true);
    }

    public final float z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "35542192")) {
            return ((Float) iSurgeon.surgeon$dispatch("35542192", new Object[]{this})).floatValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "localPageFlashHeadImgUpBorder", "0.86");
        if (config != null) {
            return Float.parseFloat(config);
        }
        return 0.86f;
    }

    public final int z1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-165639224")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-165639224", new Object[]{this})).intValue();
        }
        try {
            SharedPreferences sharedPreferences = com.aidc.immortal.a.a.getSharedPreferences("detail_working_day", 0);
            if (sharedPreferences != null) {
                return sharedPreferences.getInt("workingDayViewCount", 0);
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }
}
