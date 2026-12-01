package i70;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.source.DataSourceCallbackManager;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.galaxy.common.model.GalaxyTemplate;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.globalhouyiadapter.service.LoginRefererHolder;
import com.aliexpress.android.moduleaisku.data.model.AISkuAsyncRequestInfo;
import com.aliexpress.android.moduleaisku.data.p000repo.AISkuRepoImpl;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxyProductDetail;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxySKUPrice;
import com.aliexpress.android.moduleaisku.repo.AISkuLinkParamsStub;
import com.aliexpress.android.moduleaisku.repo.AISkuPanelFlashCache;
import com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$createViewModel$1;
import com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$createViewModel$2;
import com.aliexpress.android.moduleaisku.util.AISkuLocalSyncTrackInfo;
import com.aliexpress.android.moduleaisku.util.findsimilar.FindSimilarUnavailableParser;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.android.moduleaisku.viewmodel.f2;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.task.task.async.a;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.log.TLog;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptySet;
import kotlin.collections.i0;
import kotlin.collections.o0;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.l;
import kotlin.text.s;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g extends pt.e<List<? extends jt.b>> implements b61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final List<String> P = a.a(new a());

    @Nullable
    public final j A;

    @NotNull
    public final ArrayList B;

    @Nullable
    public JSONObject C;

    @Nullable
    public JSONObject D;

    @NotNull
    public final e0<List<AHETemplateItem>> E;

    @NotNull
    public final e0<String> F;

    @NotNull
    public final e0<String> G;
    public long H;
    public long I;
    public boolean J;

    @NotNull
    public final LinkedHashMap K;

    @NotNull
    public final LinkedHashMap L;

    @NotNull
    public final kotlin.e M;
    public int N;

    @Nullable
    public AISkuLinkParamsStub O;

    @NotNull
    public final AISkuRepoImpl t;

    @NotNull
    public final c.a u;

    @Nullable
    public final Context v;
    public final long w;

    @NotNull
    public final AISkuPanelFragment$createViewModel$1 x;

    @NotNull
    public final AISkuPanelFragment$createViewModel$2 y;
    public long z;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final List a(a aVar) {
            String string;
            String str = "us_sku_sku,sku_nonstandard_sku,galaxy_sku_sku_info,galaxy_traverse_opt";
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1362636504")) {
                return (List) iSurgeon.surgeon$dispatch("-1362636504", new Object[]{aVar});
            }
            ArrayList arrayList = new ArrayList();
            try {
                String config = OrangeConfig.getInstance().getConfig("detail_orange_new", "galaxy_sku_sku_floor", "us_sku_sku,sku_nonstandard_sku,galaxy_sku_sku_info,galaxy_traverse_opt");
                if (config != null && (string = config.toString()) != null) {
                    str = string;
                }
                arrayList = y.j0(w.M(str, new String[]{","}, 0, 6));
                Result.constructor-impl(l.a);
                return arrayList;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                return arrayList;
            }
        }
    }

    public g(@NotNull AISkuRepoImpl aISkuRepoImpl, @NotNull c.a aVar, @Nullable Context context, long j, @NotNull AISkuPanelFragment$createViewModel$1 aISkuPanelFragment$createViewModel$1, @NotNull AISkuPanelFragment$createViewModel$2 aISkuPanelFragment$createViewModel$2) {
        kotlin.jvm.internal.i.f(aVar, "pageParams");
        this.t = aISkuRepoImpl;
        this.u = aVar;
        this.v = context;
        this.w = j;
        this.x = aISkuPanelFragment$createViewModel$1;
        this.y = aISkuPanelFragment$createViewModel$2;
        this.z = -1L;
        aVar.L();
        this.A = context != null ? new j(context) : null;
        this.B = new ArrayList();
        this.E = new e0<>();
        this.F = new e0<>();
        this.G = new e0<>();
        this.K = new LinkedHashMap();
        this.L = new LinkedHashMap();
        this.M = kotlin.f.b(new kv1.a<com.aliexpress.service.task.task.async.a>() { // from class: com.aliexpress.android.moduleaisku.repo.AISkuPageSource$taskManager$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final a m781invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "728704621") ? (a) iSurgeon.surgeon$dispatch("728704621", new Object[]{this}) : new a();
            }
        });
        A(false);
        y(false);
        Object objW = aVar.w();
        this.O = objW instanceof AISkuLinkParamsStub ? (AISkuLinkParamsStub) objW : null;
    }

    public static void G(g gVar, e0 e0Var, e0 e0Var2, e0 e0Var3, e0 e0Var4, e0 e0Var5, BusinessResult businessResult) throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1353610861")) {
            iSurgeon.surgeon$dispatch("1353610861", new Object[]{gVar, e0Var, e0Var2, e0Var3, e0Var4, e0Var5, businessResult});
            return;
        }
        kotlin.jvm.internal.i.f(gVar, "this$0");
        kotlin.jvm.internal.i.f(e0Var, "$globalData");
        kotlin.jvm.internal.i.f(e0Var2, "$skuPropertyDTOList");
        kotlin.jvm.internal.i.f(e0Var3, "$skuPriceDTOList");
        kotlin.jvm.internal.i.f(e0Var4, "$networkState");
        kotlin.jvm.internal.i.f(e0Var5, "$skuMainPriceInfo");
        Object obj = businessResult != null ? businessResult.get("StatisticData") : null;
        ec.l lVar = obj instanceof ec.l ? (ec.l) obj : null;
        if (!gVar.u.s()) {
            gd0.e.a.a().a("SKU", lVar);
        }
        kotlin.jvm.internal.i.e(businessResult, "res");
        gVar.T(businessResult, e0Var, e0Var2, e0Var3, gVar.A, e0Var4, e0Var5);
        com.aliexpress.android.moduleaisku.util.l.a(businessResult);
        gVar.J();
    }

    public static void H(g gVar, e0 e0Var, e0 e0Var2, e0 e0Var3, e0 e0Var4, e0 e0Var5, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1944714639")) {
            iSurgeon.surgeon$dispatch("1944714639", new Object[]{gVar, e0Var, e0Var2, e0Var3, e0Var4, e0Var5, businessResult});
            return;
        }
        kotlin.jvm.internal.i.f(gVar, "this$0");
        kotlin.jvm.internal.i.f(e0Var, "$globalData");
        kotlin.jvm.internal.i.f(e0Var2, "$skuPropertyDTOList");
        kotlin.jvm.internal.i.f(e0Var3, "$skuPriceDTOList");
        kotlin.jvm.internal.i.f(e0Var4, "$networkState");
        kotlin.jvm.internal.i.f(e0Var5, "$skuMainPriceInfo");
        kotlin.jvm.internal.i.e(businessResult, "res");
        gVar.T(businessResult, e0Var, e0Var2, e0Var3, gVar.A, e0Var4, e0Var5);
    }

    /* JADX WARN: Code duplicated, block: B:147:0x032f A[Catch: all -> 0x00de, TryCatch #0 {all -> 0x00de, blocks: (B:15:0x00b4, B:17:0x00cd, B:19:0x00d6, B:23:0x00e3, B:26:0x00ee, B:28:0x00f5, B:30:0x00fb, B:32:0x010a, B:34:0x010f, B:37:0x0123, B:39:0x0145, B:41:0x014b, B:45:0x0157, B:47:0x015f, B:48:0x0166, B:50:0x016c, B:52:0x0174, B:53:0x0177, B:55:0x017d, B:57:0x0185, B:44:0x0153, B:58:0x0188, B:60:0x018e, B:62:0x0194, B:64:0x019c, B:65:0x019f, B:67:0x01a7, B:68:0x01ae, B:70:0x01b6, B:71:0x01bf, B:73:0x01c7, B:74:0x01d0, B:76:0x01d8, B:77:0x01e1, B:79:0x01ef, B:80:0x01f2, B:82:0x01fa, B:84:0x0200, B:86:0x0208, B:87:0x020b, B:88:0x0211, B:93:0x021d, B:95:0x0223, B:96:0x023e, B:98:0x024c, B:100:0x0255, B:103:0x0285, B:105:0x028e, B:151:0x033d, B:153:0x034a, B:154:0x0366, B:106:0x0299, B:108:0x029f, B:110:0x02a5, B:111:0x02b0, B:113:0x02b6, B:115:0x02c2, B:117:0x02c8, B:120:0x02d4, B:122:0x02dc, B:124:0x02e2, B:126:0x02ea, B:128:0x02f0, B:132:0x02fe, B:134:0x0309, B:136:0x030f, B:138:0x0316, B:142:0x0320, B:147:0x032f, B:150:0x033a, B:155:0x0369), top: B:163:0x00b4 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x0332 A[SYNTHETIC] */
    public static void I(g gVar, e0 e0Var, e0 e0Var2, e0 e0Var3, e0 e0Var4, e0 e0Var5, d0 d0Var, BusinessResult businessResult) {
        Object obj;
        j jVar;
        ArrayList arrayList;
        String str;
        String str2;
        AHETemplateItem aHETemplateItem;
        Long lI;
        JSONObject engineInfo;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        String str3 = "aheUrl";
        String str4 = "aheName";
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-807866203")) {
            iSurgeon.surgeon$dispatch("-807866203", new Object[]{gVar, e0Var, e0Var2, e0Var3, e0Var4, e0Var5, d0Var, businessResult});
            return;
        }
        kotlin.jvm.internal.i.f(gVar, "this$0");
        kotlin.jvm.internal.i.f(e0Var, "$networkState");
        kotlin.jvm.internal.i.f(e0Var2, "$globalData");
        kotlin.jvm.internal.i.f(e0Var3, "$dataFromLocalUpdate");
        kotlin.jvm.internal.i.f(e0Var4, "$adjustPriceInfoLiveData");
        kotlin.jvm.internal.i.f(e0Var5, "$adjustUpdatedSkuIdLiveData");
        kotlin.jvm.internal.i.f(d0Var, "$selectedSkuIdLiveData");
        if (!businessResult.isSuccessful() || !(businessResult.getData() instanceof String)) {
            com.alibaba.arch.h hVar = com.alibaba.arch.h.d;
            e0Var.m(com.alibaba.arch.h.a.a(businessResult.getResultMsg(), businessResult.getException()));
            return;
        }
        gVar.a0(true, businessResult);
        Object data = businessResult.getData();
        String str5 = data instanceof String ? (String) data : null;
        if (str5 != null) {
            try {
                Object object = JSON.parseObject(str5, JSONObject.class, new Feature[0]);
                kotlin.jvm.internal.i.d(object, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                JSONObject jSONObject5 = (JSONObject) object;
                gVar.D = jSONObject5;
                JSONObject jSONObject6 = jSONObject5.getJSONObject("result");
                JSONObject jSONObject7 = (jSONObject6 == null || (jSONObject4 = jSONObject6.getJSONObject("global")) == null) ? null : jSONObject4.getJSONObject("bizContext");
                if (kotlin.jvm.internal.i.a(String.valueOf(gVar.N), jSONObject7 != null ? jSONObject7.getString("requestId") : null)) {
                    String string = jSONObject7.getString("requestId");
                    Object obj2 = businessResult.get("StatisticData");
                    ec.l lVar = obj2 instanceof ec.l ? (ec.l) obj2 : null;
                    z zVar = z.a;
                    boolean zL1 = zVar.l1();
                    gd0.e eVar = gd0.e.a;
                    if (!zL1) {
                        eVar.a().b("SKU", lVar, i0.k(new Pair[]{new Pair("uniqueSeed", string.toString())}));
                    }
                    if (zVar.u1()) {
                        Boolean bool = jSONObject7.getBoolean("isShareGroupProduct");
                        boolean zBooleanValue = bool == null ? false : bool.booleanValue();
                        JSONObject jSONObject8 = (JSONObject) e0Var2.d();
                        if (jSONObject8 != null) {
                            jSONObject8.put("isShareGroupProduct", Boolean.valueOf(zBooleanValue));
                        }
                        JSONObject jSONObject9 = jSONObject7.getJSONObject("shareGroupCard");
                        if (jSONObject9 != null && (jSONObject3 = (JSONObject) e0Var2.d()) != null) {
                            jSONObject3.put("shareGroupCard", jSONObject9);
                        }
                        JSONObject jSONObject10 = jSONObject7.getJSONObject("bottomBarExtraInfo");
                        if (jSONObject10 != null && (jSONObject2 = (JSONObject) e0Var2.d()) != null) {
                            jSONObject2.put("bottomBarExtraInfo", jSONObject10);
                        }
                    }
                    String string2 = jSONObject7.getString("bottomBarType");
                    if (string2 != null && string2.length() > 0 && (jSONObject = (JSONObject) e0Var2.d()) != null) {
                        jSONObject.put("bottomBarType", string2);
                    }
                    JSONObject jSONObject11 = (JSONObject) e0Var2.d();
                    if (jSONObject11 != null) {
                        jSONObject11.put("pdpCartSkuParams", jSONObject7.getString("pdpCartSkuParams"));
                    }
                    JSONObject jSONObject12 = (JSONObject) e0Var2.d();
                    if (jSONObject12 != null) {
                        jSONObject12.put("pdpBuySkuParams", jSONObject7.getString("pdpBuySkuParams"));
                    }
                    JSONObject jSONObject13 = (JSONObject) e0Var2.d();
                    if (jSONObject13 != null) {
                        jSONObject13.put("footRibbonInfo", jSONObject7.getString("footRibbonInfo"));
                    }
                    JSONObject jSONObject14 = (JSONObject) e0Var2.d();
                    if (jSONObject14 != null) {
                        jSONObject14.put("pdpBuyParams", jSONObject7.getString("pdpBuyParams"));
                    }
                    e0Var3.m(Boolean.FALSE);
                    JSONObject jSONObject15 = jSONObject7.getJSONObject("localSyncInfo");
                    if (jSONObject15 != null) {
                        e0Var4.m(jSONObject15);
                    }
                    String string3 = jSONObject7.getString("selectedSkuId");
                    if (string3 != null && string3.length() > 0) {
                        JSONObject jSONObject16 = (JSONObject) e0Var2.d();
                        if (jSONObject16 != null) {
                            jSONObject16.put("selectedSkuId", string3);
                        }
                        e0Var5.m(string3);
                        d0Var.m(string3);
                    }
                    if (gVar.D == null || (jVar = gVar.A) == null) {
                        return;
                    }
                    if (!zVar.l1()) {
                        eVar.a().o(i0.k(new Pair[]{new Pair("uniqueSeed", string.toString())}), "SKU");
                    }
                    AISkuPanelViewModel aISkuPanelViewModel = (AISkuPanelViewModel) gVar.y.invoke();
                    FindSimilarUnavailableParser findSimilarUnavailableParser = FindSimilarUnavailableParser.a;
                    JSONObject jSONObject17 = gVar.D;
                    aISkuPanelViewModel.z3(findSimilarUnavailableParser.b(jSONObject17 != null ? jSONObject17.getJSONObject("result") : null));
                    long jNanoTime = System.nanoTime();
                    jt.a aVarE = jVar.e(gVar.D, aISkuPanelViewModel);
                    kt.a.a.a(System.nanoTime() - jNanoTime, "skuAsync", "galaxy");
                    l lVar2 = l.a;
                    gVar.x.invoke();
                    List<GalaxyTemplate> listF = aVarE.f();
                    e0<List<AHETemplateItem>> e0Var6 = gVar.E;
                    if (listF != null && !listF.isEmpty()) {
                        e0Var6.m(com.aliexpress.android.moduleaisku.util.h.a.a(listF));
                    } else if (zVar.m1()) {
                        List<jt.b> listB = aVarE.b();
                        if (listB != null) {
                            arrayList = new ArrayList();
                            Iterator<T> it = listB.iterator();
                            while (it.hasNext()) {
                                IGalaxyComponent data2 = ((jt.b) it.next()).getData();
                                JSONObject jSONObject18 = (data2 == null || (engineInfo = data2.getEngineInfo()) == null) ? null : engineInfo.getJSONObject("extension");
                                if (jSONObject18 != null) {
                                    str = str4;
                                    String string4 = jSONObject18.getString(str);
                                    if (string4 != null && string4.length() > 0) {
                                        str2 = str3;
                                        String string5 = jSONObject18.getString(str2);
                                        if (string5 != null && string5.length() > 0) {
                                            aHETemplateItem = new AHETemplateItem();
                                            String string6 = jSONObject18.getString(str);
                                            String str6 = InitSecurityBridge.BLANK_STRING;
                                            if (string6 == null) {
                                                string6 = InitSecurityBridge.BLANK_STRING;
                                            }
                                            aHETemplateItem.name = string6;
                                            String string7 = jSONObject18.getString("aheVersion");
                                            aHETemplateItem.version = (string7 == null || (lI = s.i(string7)) == null) ? 1L : lI.longValue();
                                            String string8 = jSONObject18.getString(str2);
                                            if (string8 != null) {
                                                str6 = string8;
                                            }
                                            aHETemplateItem.templateUrl = str6;
                                            l lVar3 = l.a;
                                        }
                                        if (aHETemplateItem != null) {
                                            arrayList.add(aHETemplateItem);
                                        }
                                        str4 = str;
                                        str3 = str2;
                                    }
                                    aHETemplateItem = null;
                                    if (aHETemplateItem != null) {
                                        arrayList.add(aHETemplateItem);
                                    }
                                    str4 = str;
                                    str3 = str2;
                                } else {
                                    str = str4;
                                }
                                str2 = str3;
                                aHETemplateItem = null;
                                if (aHETemplateItem != null) {
                                    arrayList.add(aHETemplateItem);
                                }
                                str4 = str;
                                str3 = str2;
                            }
                        } else {
                            arrayList = null;
                        }
                        e0Var6.m(arrayList);
                    }
                    l lVar4 = l.a;
                    gVar.Y(aVarE);
                    if (!z.a.l1()) {
                        gd0.a.C0119a.a(eVar.a(), "SKU", i0.k(new Pair[]{new Pair("uniqueSeed", string.toString())}), 4);
                    }
                    gVar.J();
                }
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Result.isFailure-impl(obj);
            l lVar5 = l.a;
        }
        e0Var.m(com.alibaba.arch.h.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [i70.d] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void K(g gVar, final e0 e0Var, final e0 e0Var2, final d0 d0Var, final e0 e0Var3, final e0 e0Var4, final e0 e0Var5, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z, String str11, boolean z2, boolean z3, boolean z4, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, int i) {
        String str20 = (i & 32768) != 0 ? null : str9;
        String str21 = (i & 1073741824) != 0 ? null : str18;
        String str22 = (i & Integer.MIN_VALUE) != 0 ? null : str19;
        gVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1285679447")) {
            iSurgeon.surgeon$dispatch("-1285679447", new Object[]{gVar, e0Var, e0Var2, d0Var, e0Var3, e0Var4, e0Var5, str, str2, str3, str4, str5, str6, null, str7, str8, str20, str10, Boolean.valueOf(z), str11, Boolean.valueOf(z2), Boolean.valueOf(z3), Boolean.valueOf(z4), str12, str13, str14, str15, null, null, str16, str17, str21, str22});
            return;
        }
        kotlin.jvm.internal.i.f(e0Var, "globalData");
        kotlin.jvm.internal.i.f(e0Var2, "networkState");
        kotlin.jvm.internal.i.f(d0Var, "selectedSkuIdLiveData");
        kotlin.jvm.internal.i.f(e0Var3, "adjustUpdatedSkuIdLiveData");
        kotlin.jvm.internal.i.f(e0Var4, "adjustPriceInfoLiveData");
        kotlin.jvm.internal.i.f(e0Var5, "dataFromLocalUpdate");
        if (!z.a.l1()) {
            gd0.e.a.a().d("SKU", i0.k(new Pair[]{new Pair("uniqueSeed", String.valueOf(gVar.N))}), false);
        }
        String str23 = str21;
        Map mapP = P(gVar, true, z, str20, str10, str, str2, str3, str4, str5, str6, str7, str8, str11, z2, z3, z4, str12, str16, str13, str14, false, null, str15, null, null, null, str17, str22, 207618048);
        e0Var2.m(com.alibaba.arch.h.e);
        if (str23 != null) {
            mapP.put("clientUserActionType", str23);
            mapP.put("clientUserActionTimeStamp", String.valueOf(System.currentTimeMillis()));
        }
        gVar.t.c(mapP, new b61.b() { // from class: i70.d
            public final void onBusinessResult(BusinessResult businessResult) {
                e0 e0Var6 = e0Var3;
                d0 d0Var2 = d0Var;
                g.I(this.a, e0Var2, e0Var, e0Var5, e0Var4, e0Var6, d0Var2, businessResult);
            }
        });
    }

    public static Map P(g gVar, boolean z, boolean z2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, boolean z3, boolean z4, boolean z5, String str12, String str13, String str14, String str15, boolean z6, String str16, String str17, String str18, String str19, String str20, String str21, String str22, int i) {
        String str23;
        LinkedHashMap linkedHashMap;
        Object obj;
        Object obj2;
        l lVar;
        boolean z7 = (i & 2097152) != 0 ? false : z6;
        String str24 = (i & 4194304) != 0 ? null : str16;
        String str25 = (i & 67108864) != 0 ? null : str19;
        String str26 = (i & 134217728) != 0 ? null : str20;
        String str27 = (i & 536870912) != 0 ? null : str21;
        gVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1691110599")) {
            return (Map) iSurgeon.surgeon$dispatch("1691110599", new Object[]{gVar, Boolean.valueOf(z), Boolean.valueOf(z2), str, str2, str3, str4, str5, str6, str7, str8, null, str9, str10, str11, Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5), str12, str13, str14, str15, Boolean.valueOf(z7), str24, str17, str18, null, str25, str26, false, str27, str22});
        }
        AISkuLinkParamsStub aISkuLinkParamsStub = gVar.O;
        if (aISkuLinkParamsStub != null) {
            return gVar.S(aISkuLinkParamsStub, z, z2, str17, str4, str15, str14);
        }
        String str28 = str24;
        String str29 = str25;
        String str30 = str26;
        String str31 = str27;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        boolean z8 = ((str22 == null || str22.length() == 0) && (str8 == null || str8.length() == 0)) ? false : true;
        if (z2) {
            obj = "currentVehicleId";
            String strC = j70.a.c(j70.a.a, str, str22, str8, null, null, 24);
            if (strC != null) {
                linkedHashMap2.put("pdp_ext_f", strC);
                l lVar2 = l.a;
            }
            str23 = str17;
            linkedHashMap = linkedHashMap2;
        } else {
            str23 = str17;
            linkedHashMap = linkedHashMap2;
            boolean z9 = z8;
            obj = "currentVehicleId";
            try {
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put("sku_id", str13);
                try {
                    String strA = gVar.u.A();
                    if (strA != null) {
                        if (z9) {
                            strA = URLDecoder.decode(strA, "UTF-8");
                        }
                        Map map = (Map) JSON.parseObject(strA, new TypeReference<Map<String, ? extends String>>() { // from class: com.aliexpress.android.moduleaisku.repo.AISkuPageSource$getRenderParams$2$1$1$pdpExtFJo$1
                        }, new Feature[0]);
                        kotlin.jvm.internal.i.e(map, "pdpExtFJo");
                        linkedHashMap3.putAll(map);
                        lVar = l.a;
                    } else {
                        lVar = null;
                    }
                    obj2 = Result.constructor-impl(lVar);
                } catch (Throwable th) {
                    obj2 = Result.constructor-impl(kotlin.g.a(th));
                }
                Throwable th2 = Result.exceptionOrNull-impl(obj2);
                if (th2 != null) {
                    TLog.loge("sku", "SkuPageSource", th2.toString());
                    l lVar3 = l.a;
                }
                if (str22 != null) {
                    String str32 = str22.length() > 0 ? str22 : null;
                    if (str32 != null) {
                        linkedHashMap3.put("treeKey", str32);
                        l lVar4 = l.a;
                    }
                }
                if (str8 != null) {
                    String str33 = str8.length() > 0 ? str8 : null;
                    if (str33 != null) {
                        linkedHashMap3.put(obj, str33);
                        l lVar5 = l.a;
                    }
                }
                linkedHashMap.put("pdp_ext_f", URLEncoder.encode(URLEncoder.encode(JSON.toJSONString(linkedHashMap3), "UTF-8"), "UTF-8"));
                Result.constructor-impl(l.a);
            } catch (Throwable th3) {
                Result.constructor-impl(kotlin.g.a(th3));
            }
        }
        try {
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            linkedHashMap4.put("fromPdp", String.valueOf(z2));
            if (z) {
                int i2 = gVar.N + 1;
                gVar.N = i2;
                linkedHashMap4.put("requestId", String.valueOf(i2));
            }
            if (str23 != null) {
                linkedHashMap4.put("sizeCountry", str23);
                l lVar6 = l.a;
            }
            z zVar = z.a;
            linkedHashMap4.put("skuOptimize", String.valueOf(zVar.h1()));
            linkedHashMap4.put("newPdp", String.valueOf(zVar.O0(str6)));
            linkedHashMap4.put("galaxyDetail", "true");
            if (zVar.d()) {
                linkedHashMap4.put("newBottomBar", "1");
            }
            linkedHashMap4.put("longImageExp", String.valueOf(kotlin.jvm.internal.i.a(zVar.D0(), "true")));
            linkedHashMap4.put("wideAspectRatioDevice", String.valueOf(false));
            if (str31 != null) {
                linkedHashMap4.put("pdp2pdpParam", str31);
                l lVar7 = l.a;
            }
            if (str30 != null) {
                linkedHashMap4.put("subChannel", str30);
                l lVar8 = l.a;
            }
            String jSONString = JSON.toJSONString(linkedHashMap4);
            kotlin.jvm.internal.i.e(jSONString, "toJSONString(extMap)");
            if (!TextUtils.isEmpty(jSONString)) {
                linkedHashMap.put(LoginRefererHolder.EXT_PARAM, jSONString);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th4) {
            Result.constructor-impl(kotlin.g.a(th4));
        }
        linkedHashMap.put("productId", str3);
        linkedHashMap.put("remindMeForClient", String.valueOf(z7));
        if (str13 != null) {
            linkedHashMap.put("localSelectedSkuId", str13);
            l lVar9 = l.a;
        }
        if (str14 != null) {
            linkedHashMap.put("selectedSkuIds", str14);
            l lVar10 = l.a;
        }
        if (str15 != null) {
            linkedHashMap.put("selectedDeliveryOptionCode", str15);
            l lVar11 = l.a;
        }
        if (str4 != null) {
            linkedHashMap.put("quantity", str4);
            l lVar12 = l.a;
        }
        if (str5 != null) {
            linkedHashMap.put("promotionId", str5);
            l lVar13 = l.a;
        }
        if (str6 != null) {
            linkedHashMap.put("sourceType", str6);
            l lVar14 = l.a;
        }
        if (str7 != null) {
            linkedHashMap.put("channel", str7);
            l lVar15 = l.a;
        }
        if (str8 != null) {
            linkedHashMap.put(obj, str8);
            l lVar16 = l.a;
        }
        if (str2 != null) {
            linkedHashMap.put("pdpNPI", str2);
            l lVar17 = l.a;
        }
        if (str9 != null) {
            linkedHashMap.put("preselectLogisticsCompany", str9);
            l lVar18 = l.a;
        }
        if (str10 != null) {
            linkedHashMap.put("preselectLogisticsGroup", str10);
            l lVar19 = l.a;
        }
        linkedHashMap.put("clientType", "android");
        if (str11 != null) {
            linkedHashMap.put("bottomBarType", str11);
            l lVar20 = l.a;
        }
        if (str18 != null) {
            linkedHashMap.put("_kr_coin_update_time", str18);
            l lVar21 = l.a;
        }
        if (!TextUtils.isEmpty(str12)) {
            linkedHashMap.put("fromType", str12);
        }
        try {
            linkedHashMap.put("hideQuantity", String.valueOf(z3));
            linkedHashMap.put("disableAddWhenInvalid", String.valueOf(z4));
            linkedHashMap.put("hideShipping", String.valueOf(z5));
            Result.constructor-impl(l.a);
        } catch (Throwable th5) {
            Result.constructor-impl(kotlin.g.a(th5));
        }
        linkedHashMap.put("timeZone", ug0.j.f());
        String strN = ib0.a.c().n("outside_original_url", InitSecurityBridge.BLANK_STRING);
        if (!TextUtils.isEmpty(strN)) {
            linkedHashMap.put("originalUrl", strN);
        }
        linkedHashMap.put("isTrafficSessionValid", String.valueOf(gg0.h.c()));
        linkedHashMap.putAll(com.aliexpress.android.moduleaisku.util.c.a.b(str28, null, str29));
        return linkedHashMap;
    }

    public static void U(g gVar, AISkuLocalSyncTrackInfo aISkuLocalSyncTrackInfo, Set set, int i) {
        if ((i & 1) != 0) {
            aISkuLocalSyncTrackInfo = null;
        }
        if ((i & 2) != 0) {
            set = EmptySet.INSTANCE;
        }
        gVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-483186560")) {
            iSurgeon.surgeon$dispatch("-483186560", new Object[]{gVar, aISkuLocalSyncTrackInfo, set});
            return;
        }
        j jVar = gVar.A;
        if (jVar != null) {
            JSONObject jSONObject = gVar.C;
            ArrayList arrayList = gVar.B;
            AISkuPanelFragment$createViewModel$2 aISkuPanelFragment$createViewModel$2 = gVar.y;
            jt.a aVarC = jVar.c(jSONObject, arrayList, (AISkuPanelViewModel) aISkuPanelFragment$createViewModel$2.invoke());
            if (aVarC != null) {
                if (aISkuLocalSyncTrackInfo != null) {
                    DataSourceCallbackManager dataSourceCallbackManagerU = gVar.u();
                    dataSourceCallbackManagerU.e(new h(dataSourceCallbackManagerU, aISkuLocalSyncTrackInfo));
                }
                gVar.z(aVarC.c(), aVarC.e(), aVarC.d());
                if (set.isEmpty()) {
                    return;
                }
                ((AISkuPanelViewModel) aISkuPanelFragment$createViewModel$2.invoke()).x3(set);
            }
        }
    }

    public static void W(final g gVar, final e0 e0Var, final e0 e0Var2, final e0 e0Var3, String str, final e0 e0Var4, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, final e0 e0Var5, boolean z, String str13, boolean z2, boolean z3, boolean z4, String str14, String str15, boolean z5, String str16, String str17, String str18, String str19, String str20, String str21) throws Throwable {
        gVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-98148519")) {
            iSurgeon.surgeon$dispatch("-98148519", new Object[]{gVar, e0Var, e0Var2, e0Var3, str, e0Var4, str2, str3, str4, str5, str6, str7, str8, null, str9, str10, str11, str12, e0Var5, Boolean.valueOf(z), str13, Boolean.valueOf(z2), Boolean.valueOf(z3), Boolean.valueOf(z4), str14, str15, Boolean.valueOf(z5), str16, str17, str18, null, str19, str20, false, str21});
            return;
        }
        kotlin.jvm.internal.i.f(e0Var, "globalData");
        kotlin.jvm.internal.i.f(e0Var2, "skuPropertyDTOList");
        kotlin.jvm.internal.i.f(e0Var3, "skuPriceDTOList");
        kotlin.jvm.internal.i.f(str, "productId");
        kotlin.jvm.internal.i.f(e0Var4, "skuMainPriceInfo");
        kotlin.jvm.internal.i.f(e0Var5, "networkState");
        c.a aVar = gVar.u;
        if (!aVar.s()) {
            gd0.e.a.a().p("SKU", false);
        }
        gVar.H = System.currentTimeMillis();
        e0Var5.m(com.alibaba.arch.h.e);
        Map<String, String> mapP = P(gVar, false, z, str11, str12, str, str4, str5, str6, str7, str8, str9, str10, str13, z2, z3, z4, str14, str2, str3, str15, z5, str16, str17, str18, str19, str20, null, str21, 536870912);
        String strD = AISkuPanelFlashCache.a.d(aVar);
        if (strD == null) {
            gVar.t.f(mapP, new b61.b() { // from class: i70.e
                public final void onBusinessResult(BusinessResult businessResult) throws Throwable {
                    e0 e0Var6 = e0Var5;
                    e0 e0Var7 = e0Var4;
                    g.G(this.a, e0Var, e0Var2, e0Var3, e0Var6, e0Var7, businessResult);
                }
            });
            return;
        }
        BusinessResult businessResult = new BusinessResult(0);
        businessResult.mResultCode = 0;
        businessResult.setData(strD);
        gVar.T(businessResult, e0Var, e0Var2, e0Var3, gVar.A, e0Var5, e0Var4);
        com.aliexpress.android.moduleaisku.util.l.a(businessResult);
        gVar.J();
    }

    public final void J() {
        JSONObject jSONObject;
        String string;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1598364542")) {
            iSurgeon.surgeon$dispatch("-1598364542", new Object[]{this});
            return;
        }
        ArrayList arrayList = this.B;
        ArrayList<IDMComponent> arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            JSONObject fields = ((IDMComponent) obj2).getFields();
            if (fields != null && fields.containsKey("async")) {
                arrayList2.add(obj2);
            }
        }
        for (IDMComponent iDMComponent : arrayList2) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1358506047")) {
                iSurgeon2.surgeon$dispatch("1358506047", new Object[]{this, iDMComponent});
            } else {
                JSONObject fields2 = iDMComponent.getFields();
                JSONObject jSONObject2 = fields2 != null ? fields2.getJSONObject("async") : null;
                if (jSONObject2 != null) {
                    try {
                        AISkuAsyncRequestInfo aISkuAsyncRequestInfo = (AISkuAsyncRequestInfo) JSON.toJavaObject(jSONObject2, AISkuAsyncRequestInfo.class);
                        if (aISkuAsyncRequestInfo != null) {
                            JSONObject jSONObject3 = jSONObject2.getJSONObject("configParams");
                            if (jSONObject3 == null) {
                                jSONObject3 = new JSONObject();
                            }
                            aISkuAsyncRequestInfo.setConfigParams(jSONObject3);
                            if (aISkuAsyncRequestInfo.isHttp() && (jSONObject = aISkuAsyncRequestInfo.params) != null && (string = jSONObject.getString("nativeDescUrl")) != null && string.length() > 0) {
                                f70.a aVar = new f70.a(null);
                                JSONObject jSONObject4 = aISkuAsyncRequestInfo.params;
                                aVar.setCustomUrl(jSONObject4 != null ? jSONObject4.getString("nativeDescUrl") : null);
                                int iHashCode = aISkuAsyncRequestInfo.hashCode();
                                this.K.put(Integer.valueOf(iHashCode), aISkuAsyncRequestInfo);
                                try {
                                    obj = Result.constructor-impl(iDMComponent.getKey());
                                } catch (Throwable th) {
                                    obj = Result.constructor-impl(kotlin.g.a(th));
                                }
                                if (Result.isFailure-impl(obj)) {
                                    obj = null;
                                }
                                String str = (String) obj;
                                if (str != null) {
                                    String str2 = w.E(str) ? null : str;
                                    if (str2 != null) {
                                        this.L.put(Integer.valueOf(iHashCode), str2);
                                    }
                                }
                                fb0.a aVarA = fb0.a.a();
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                aVarA.executeRequest(iHashCode, InstrumentAPI.support(iSurgeon3, "-1215897979") ? (com.aliexpress.service.task.task.async.a) iSurgeon3.surgeon$dispatch("-1215897979", new Object[]{this}) : (com.aliexpress.service.task.task.async.a) this.M.getValue(), aVar, this);
                            }
                        }
                        Result.constructor-impl(l.a);
                    } catch (Throwable th2) {
                        Result.constructor-impl(kotlin.g.a(th2));
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [i70.f] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void L(@NotNull String str, @NotNull AISkuLinkParamsStub aISkuLinkParamsStub, @NotNull final e0<JSONObject> e0Var, @NotNull final e0<List<GalaxyProductDetail.GalaxySkuProperty>> e0Var2, @NotNull final e0<List<GalaxySKUPrice>> e0Var3, @NotNull final e0<com.alibaba.arch.h> e0Var4, @NotNull final e0<JSONObject> e0Var5, boolean z, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1224095457")) {
            iSurgeon.surgeon$dispatch("-1224095457", new Object[]{this, str, aISkuLinkParamsStub, e0Var, e0Var2, e0Var3, e0Var4, e0Var5, Boolean.valueOf(z), str2});
            return;
        }
        kotlin.jvm.internal.i.f(e0Var, "globalData");
        kotlin.jvm.internal.i.f(e0Var2, "skuPropertyDTOList");
        kotlin.jvm.internal.i.f(e0Var3, "skuPriceDTOList");
        kotlin.jvm.internal.i.f(e0Var4, "networkState");
        kotlin.jvm.internal.i.f(e0Var5, "skuMainPriceInfo");
        Map<String, String> mapS = S(aISkuLinkParamsStub, false, z, str2, "1", null, null);
        this.O = aISkuLinkParamsStub;
        e0Var4.m(com.alibaba.arch.h.e);
        this.t.g(mapS, new b61.b() { // from class: i70.f
            public final void onBusinessResult(BusinessResult businessResult) {
                e0 e0Var6 = e0Var4;
                e0 e0Var7 = e0Var5;
                g.H(this.a, e0Var, e0Var2, e0Var3, e0Var6, e0Var7, businessResult);
            }
        });
    }

    @NotNull
    public final LiveData<List<AHETemplateItem>> M() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2124523170") ? (LiveData) iSurgeon.surgeon$dispatch("-2124523170", new Object[]{this}) : this.E;
    }

    public final boolean N() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1688289647") ? ((Boolean) iSurgeon.surgeon$dispatch("-1688289647", new Object[]{this})).booleanValue() : this.J;
    }

    @NotNull
    public final e0<String> O() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "273736983") ? (e0) iSurgeon.surgeon$dispatch("273736983", new Object[]{this}) : this.F;
    }

    @Nullable
    public final j Q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1247930221") ? (j) iSurgeon.surgeon$dispatch("1247930221", new Object[]{this}) : this.A;
    }

    public final long R() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "398159553") ? ((Long) iSurgeon.surgeon$dispatch("398159553", new Object[]{this})).longValue() : this.I;
    }

    public final Map<String, String> S(AISkuLinkParamsStub aISkuLinkParamsStub, boolean z, boolean z2, String str, String str2, String str3, String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-926446726")) {
            return (Map) iSurgeon.surgeon$dispatch("-926446726", new Object[]{this, aISkuLinkParamsStub, Boolean.valueOf(z), Boolean.valueOf(z2), str, str2, str3, str4});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("timeZone", ug0.j.f());
        linkedHashMap.put("clientType", "android");
        String productId = aISkuLinkParamsStub.getProductId();
        if (productId == null) {
            productId = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMap.put("productId", productId);
        String pdp_ext_f = aISkuLinkParamsStub.getPdp_ext_f();
        if (pdp_ext_f == null) {
            pdp_ext_f = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMap.put("pdp_ext_f", pdp_ext_f);
        String sourceType = aISkuLinkParamsStub.getSourceType();
        if (sourceType == null) {
            sourceType = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMap.put("sourceType", sourceType);
        try {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("fromPdp", String.valueOf(z2));
            if (z) {
                int i = this.N + 1;
                this.N = i;
                linkedHashMap2.put("requestId", String.valueOf(i));
                if (str != null) {
                    linkedHashMap2.put("sizeCountry", str);
                }
            }
            z zVar = z.a;
            linkedHashMap2.put("skuOptimize", String.valueOf(zVar.h1()));
            linkedHashMap2.put("newPdp", String.valueOf(zVar.O0(this.u.R())));
            linkedHashMap2.put("galaxyDetail", "true");
            if (zVar.d()) {
                linkedHashMap2.put("newBottomBar", "1");
            }
            linkedHashMap2.put("longImageExp", String.valueOf(kotlin.jvm.internal.i.a(zVar.D0(), "true")));
            linkedHashMap2.put("wideAspectRatioDevice", "false");
            String jSONString = JSON.toJSONString(linkedHashMap2);
            if (!TextUtils.isEmpty(jSONString)) {
                linkedHashMap.put(LoginRefererHolder.EXT_PARAM, jSONString);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        if (z) {
            if (str2 != null) {
                linkedHashMap.put("quantity", str2);
            }
            if (str3 != null) {
                linkedHashMap.put("selectedDeliveryOptionCode", str3);
            }
            String strN = ib0.a.c().n("outside_original_url", InitSecurityBridge.BLANK_STRING);
            if (!TextUtils.isEmpty(strN)) {
                linkedHashMap.put("originalUrl", strN);
            }
            linkedHashMap.put("isTrafficSessionValid", String.valueOf(gg0.h.c()));
            linkedHashMap.put("selectedSkuIds", str4);
        }
        try {
            Iterator<T> it = aISkuLinkParamsStub.getLevelOneExtF().entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                String str5 = (String) entry.getValue();
                if (str5 == null) {
                    str5 = InitSecurityBridge.BLANK_STRING;
                }
                linkedHashMap.put(key, str5);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:226:0x03dd A[Catch: all -> 0x03db, TryCatch #9 {all -> 0x03db, blocks: (B:218:0x03cc, B:221:0x03d4, B:227:0x03e0, B:226:0x03dd), top: B:264:0x03cc }] */
    /* JADX WARN: Code duplicated, block: B:235:0x03f7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:241:0x0402 A[Catch: all -> 0x0400, TryCatch #1 {all -> 0x0400, blocks: (B:233:0x03f1, B:236:0x03f9, B:242:0x0405, B:241:0x0402), top: B:248:0x03f1 }] */
    public final void T(BusinessResult businessResult, e0<JSONObject> e0Var, e0<List<GalaxyProductDetail.GalaxySkuProperty>> e0Var2, e0<List<GalaxySKUPrice>> e0Var3, j jVar, e0<com.alibaba.arch.h> e0Var4, e0<JSONObject> e0Var5) throws Throwable {
        String str;
        Throwable th;
        String string;
        Object obj;
        String string2;
        String str2;
        c.a aVar;
        Object obj2;
        Object obj3;
        ArrayList arrayList;
        AHETemplateItem aHETemplateItem;
        String string3;
        String string4;
        Long lI;
        JSONObject engineInfo;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        JSONObject jSONObject6;
        JSONObject jSONObject7;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1358589720")) {
            iSurgeon.surgeon$dispatch("-1358589720", new Object[]{this, businessResult, e0Var, e0Var2, e0Var3, jVar, e0Var4, e0Var5});
            return;
        }
        try {
            boolean zIsSuccessful = businessResult.isSuccessful();
            e0<String> e0Var6 = this.F;
            if (!zIsSuccessful || !(businessResult.getData() instanceof String)) {
                str = null;
                try {
                    com.alibaba.arch.h hVar = com.alibaba.arch.h.d;
                    e0Var4.m(com.alibaba.arch.h.a.a(businessResult.getResultMsg(), businessResult.getException()));
                    StringBuilder sb = new StringBuilder("network error: msg:");
                    String resultMsg = businessResult.getResultMsg();
                    if (resultMsg == null) {
                        resultMsg = InitSecurityBridge.BLANK_STRING;
                    }
                    sb.append(resultMsg);
                    sb.append(" | exception: ");
                    try {
                        obj = Result.constructor-impl(JSON.toJSONString(businessResult.getException()));
                    } catch (Throwable th2) {
                        obj = Result.constructor-impl(kotlin.g.a(th2));
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    String string5 = (String) obj;
                    if (string5 == null) {
                        Exception exception = businessResult.getException();
                        string5 = exception != null ? exception.toString() : null;
                        if (string5 == null) {
                            string5 = InitSecurityBridge.BLANK_STRING;
                        }
                    }
                    sb.append(string5);
                    string = sb.toString();
                    try {
                        k.a("SKU", "LoadPage", "networkError", null, (String) e0Var6.d(), null, 40);
                        this.J = true;
                        string2 = string;
                        try {
                            if (e0Var.d() != null || (string2 != null && string2.length() != 0)) {
                                X(string2);
                            }
                            Result.constructor-impl(l.a);
                            return;
                        } catch (Throwable th3) {
                            Result.constructor-impl(kotlin.g.a(th3));
                            return;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        th = th;
                        if (e0Var.d() != null) {
                            X(string);
                        } else {
                            X(string);
                        }
                        Result.constructor-impl(l.a);
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    th = th;
                    string = str;
                    if (e0Var.d() != null) {
                        X(string);
                    } else {
                        X(string);
                    }
                    Result.constructor-impl(l.a);
                    throw th;
                }
            }
            boolean zA0 = a0(false, businessResult);
            Object data = businessResult.getData();
            if (data instanceof String) {
                try {
                    str2 = (String) data;
                } catch (Throwable th6) {
                    th = th6;
                    string = null;
                }
            } else {
                str2 = null;
            }
            gd0.e eVar = gd0.e.a;
            c.a aVar2 = this.u;
            if (str2 != null) {
                aVar = aVar2;
                try {
                    Object object = JSON.parseObject(str2, JSONObject.class, new Feature[0]);
                    kotlin.jvm.internal.i.d(object, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                    JSONObject jSONObject8 = (JSONObject) object;
                    this.D = jSONObject8;
                    JSONObject jSONObject9 = jSONObject8.getJSONObject("result");
                    this.C = (jSONObject9 == null || (jSONObject7 = jSONObject9.getJSONObject("global")) == null) ? null : jSONObject7.getJSONObject("bizContext");
                    JSONObject jSONObject10 = this.D;
                    b0((jSONObject10 == null || (jSONObject6 = jSONObject10.getJSONObject("result")) == null) ? null : jSONObject6.getJSONObject(AHEWrapperView.DATA), e0Var2);
                    e0Var.m(this.C);
                    if (!zA0) {
                        JSONObject jSONObject11 = this.C;
                        if ((jSONObject11 != null ? jSONObject11.getJSONObject("extraInfo") : null) != null) {
                            JSONObject jSONObject12 = this.C;
                            if (((jSONObject12 == null || (jSONObject5 = jSONObject12.getJSONObject("extraInfo")) == null) ? null : jSONObject5.getString("traceId")) != null) {
                                JSONObject jSONObject13 = this.C;
                                e0Var6.m((jSONObject13 == null || (jSONObject4 = jSONObject13.getJSONObject("extraInfo")) == null) ? null : jSONObject4.getString("traceId"));
                            }
                        }
                    }
                    JSONObject jSONObject14 = this.C;
                    String string6 = (jSONObject14 == null || (jSONObject3 = jSONObject14.getJSONObject("localSyncInfo")) == null) ? null : jSONObject3.getString("priceList");
                    if (string6 != null) {
                        try {
                            e0Var3.m(JSON.parseArray(string6, GalaxySKUPrice.class));
                            obj3 = Result.constructor-impl(l.a);
                        } catch (Throwable th7) {
                            obj3 = Result.constructor-impl(kotlin.g.a(th7));
                        }
                        Throwable th8 = Result.exceptionOrNull-impl(obj3);
                        if (th8 != null) {
                            th8.toString();
                            l lVar = l.a;
                        }
                    }
                    JSONObject jSONObject15 = this.C;
                    if ((jSONObject15 != null ? jSONObject15.getJSONObject("localSyncInfo") : null) != null) {
                        JSONObject jSONObject16 = this.C;
                        e0Var5.m(jSONObject16 != null ? jSONObject16.getJSONObject("localSyncInfo") : null);
                    }
                    if (this.C != null && jVar != null) {
                        if (!aVar.s()) {
                            eVar.a().q("SKU");
                        }
                        JSONObject jSONObject17 = this.D;
                        JSONObject jSONObject18 = (jSONObject17 == null || (jSONObject = jSONObject17.getJSONObject("result")) == null || (jSONObject2 = jSONObject.getJSONObject("global")) == null) ? null : jSONObject2.getJSONObject("_extend_");
                        if (jSONObject18 != null) {
                            F(jSONObject18);
                        }
                        AISkuPanelViewModel aISkuPanelViewModel = (AISkuPanelViewModel) invoke();
                        long jNanoTime = System.nanoTime();
                        jt.a aVarE = jVar.e(this.D, aISkuPanelViewModel);
                        kt.a.a.a(System.nanoTime() - jNanoTime, "sku", "galaxy");
                        l lVar2 = l.a;
                        List<GalaxyTemplate> listF = aVarE.f();
                        e0<List<AHETemplateItem>> e0Var7 = this.E;
                        if (listF != null && !listF.isEmpty()) {
                            e0Var7.m(com.aliexpress.android.moduleaisku.util.h.a.a(listF));
                        } else if (z.a.m1()) {
                            List<jt.b> listB = aVarE.b();
                            if (listB != null) {
                                arrayList = new ArrayList();
                                Iterator<T> it = listB.iterator();
                                while (it.hasNext()) {
                                    IGalaxyComponent data2 = ((jt.b) it.next()).getData();
                                    JSONObject jSONObject19 = (data2 == null || (engineInfo = data2.getEngineInfo()) == null) ? null : engineInfo.getJSONObject("extension");
                                    if (jSONObject19 == null || (string3 = jSONObject19.getString("aheName")) == null || string3.length() <= 0 || (string4 = jSONObject19.getString("aheUrl")) == null || string4.length() <= 0) {
                                        aHETemplateItem = null;
                                    } else {
                                        aHETemplateItem = new AHETemplateItem();
                                        String string7 = jSONObject19.getString("aheName");
                                        if (string7 == null) {
                                            string7 = InitSecurityBridge.BLANK_STRING;
                                        }
                                        aHETemplateItem.name = string7;
                                        String string8 = jSONObject19.getString("aheVersion");
                                        aHETemplateItem.version = (string8 == null || (lI = s.i(string8)) == null) ? 1L : lI.longValue();
                                        String string9 = jSONObject19.getString("aheUrl");
                                        if (string9 == null) {
                                            string9 = InitSecurityBridge.BLANK_STRING;
                                        }
                                        aHETemplateItem.templateUrl = string9;
                                        l lVar3 = l.a;
                                    }
                                    if (aHETemplateItem != null) {
                                        arrayList.add(aHETemplateItem);
                                    }
                                }
                            } else {
                                arrayList = null;
                            }
                            e0Var7.m(arrayList);
                        }
                        l lVar4 = l.a;
                        Y(aVarE);
                        if (this.z < 0) {
                            long j = this.w;
                            if (j > 0) {
                                this.z = System.currentTimeMillis() - j;
                                HashMap map = new HashMap();
                                map.put("TTI", String.valueOf(this.z));
                                map.put("fromPdp", String.valueOf(kotlin.jvm.internal.i.a(aVar.x(), "from_detail")));
                                if (!aVar.s()) {
                                    gd0.a aVarA = eVar.a();
                                    String str3 = (String) e0Var6.d();
                                    if (str3 == null) {
                                        str3 = InitSecurityBridge.BLANK_STRING;
                                    }
                                    aVarA.l("SKU", str3, map);
                                }
                            }
                        }
                        obj2 = Result.constructor-impl(l.a);
                        if (Result.isFailure-impl(obj2)) {
                            try {
                                StringWriter stringWriter = new StringWriter();
                                PrintWriter printWriter = new PrintWriter(stringWriter);
                                Throwable th9 = Result.exceptionOrNull-impl(obj2);
                                if (th9 != null) {
                                    th9.printStackTrace(printWriter);
                                    l lVar5 = l.a;
                                }
                                string2 = stringWriter.toString();
                                try {
                                    Result.constructor-impl(l.a);
                                } catch (Throwable th10) {
                                    th = th10;
                                    try {
                                        Result.constructor-impl(kotlin.g.a(th));
                                    } catch (Throwable th11) {
                                        th = th11;
                                        string = string2;
                                        th = th;
                                        if (e0Var.d() != null) {
                                            X(string);
                                        } else {
                                            X(string);
                                        }
                                        Result.constructor-impl(l.a);
                                        throw th;
                                    }
                                }
                            } catch (Throwable th12) {
                                th = th12;
                                string2 = null;
                            }
                        } else {
                            string2 = null;
                        }
                        l lVar6 = l.a;
                    }
                    X("sku parsed json error");
                    Result.constructor-impl(l.a);
                    return;
                } catch (Throwable th13) {
                    obj2 = Result.constructor-impl(kotlin.g.a(th13));
                }
            } else {
                aVar = aVar2;
                string2 = null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - this.H;
            this.I = jCurrentTimeMillis;
            if (jCurrentTimeMillis > 0) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("standAloneLoadCost", String.valueOf(this.I));
                ke.i.t("Page_SKUSelecting", "New_SKU_Alone_CostStatistics", linkedHashMap);
            }
            if (!aVar.s()) {
                gd0.a.C0119a.a(eVar.a(), "SKU", null, 6);
            }
            e0Var4.m(com.alibaba.arch.h.d);
            if (e0Var.d() != null) {
                X(string2);
            } else {
                X(string2);
            }
            Result.constructor-impl(l.a);
            return;
        } catch (Throwable th14) {
            th = th14;
            str = null;
        }
        try {
            if (e0Var.d() != null || (string != null && string.length() != 0)) {
                X(string);
            }
            Result.constructor-impl(l.a);
            throw th;
        } catch (Throwable th15) {
            Result.constructor-impl(kotlin.g.a(th15));
            throw th;
        }
    }

    public final void V(@NotNull f2 f2Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1680811173")) {
            iSurgeon.surgeon$dispatch("1680811173", new Object[]{this, f2Var});
            return;
        }
        List<? extends jt.b> list = (List) getBody().d();
        if (list != null) {
            z(f2Var.a(list), v().d(), t().d());
        }
    }

    public final void X(String str) {
        Intent intent;
        Uri data;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "787455495")) {
            iSurgeon.surgeon$dispatch("787455495", new Object[]{this, str});
            return;
        }
        e0<String> e0Var = this.F;
        try {
            Pair pair = new Pair("traceId", String.valueOf(e0Var.d()));
            if (str == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            Pair pair2 = new Pair("error", str);
            Context context = this.v;
            String string = null;
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null && (intent = activity.getIntent()) != null && (data = intent.getData()) != null) {
                string = data.toString();
            }
            ke.i.u("SKU_PARSE_DATA_ERROR", i0.i(new Pair[]{pair, pair2, new Pair(DialogData.ActionBtn.ACTION_URL, string)}));
            k.a("SKU", "LoadPage", "USER_ACTION_RENDER_ERROR_CLIENT", null, (String) e0Var.d(), null, 40);
            this.J = true;
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void Y(jt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1465674567")) {
            iSurgeon.surgeon$dispatch("1465674567", new Object[]{this, aVar});
            return;
        }
        ArrayList arrayList = this.B;
        arrayList.clear();
        j jVar = this.A;
        List<IDMComponent> listD = jVar != null ? jVar.d() : null;
        if (listD != null) {
            arrayList.addAll(listD);
        }
        z(aVar.c(), aVar.e(), aVar.d());
    }

    public final void Z(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-509309560")) {
            iSurgeon.surgeon$dispatch("-509309560", new Object[]{this, Boolean.TRUE});
        }
    }

    public final boolean a0(boolean z, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1519620293")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1519620293", new Object[]{this, Boolean.valueOf(z), businessResult})).booleanValue();
        }
        Object obj = businessResult != null ? businessResult.get("StatisticData") : null;
        ec.l lVar = obj instanceof ec.l ? (ec.l) obj : null;
        if (TextUtils.isEmpty(lVar != null ? lVar.n : null)) {
            return false;
        }
        if (z) {
            e0<String> e0Var = this.G;
            kotlin.jvm.internal.i.c(lVar);
            e0Var.m(lVar.n);
        } else {
            e0<String> e0Var2 = this.F;
            kotlin.jvm.internal.i.c(lVar);
            e0Var2.m(lVar.n);
        }
        return true;
    }

    public final void b0(JSONObject jSONObject, e0<List<GalaxyProductDetail.GalaxySkuProperty>> e0Var) {
        String string;
        Object obj;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-142112973")) {
            iSurgeon.surgeon$dispatch("-142112973", new Object[]{this, jSONObject, e0Var});
            return;
        }
        if (jSONObject == null) {
            return;
        }
        List array = null;
        loop0: while (true) {
            string = null;
            for (String str : P) {
                Map innerMap = jSONObject.getInnerMap();
                kotlin.jvm.internal.i.e(innerMap, "dataJson.innerMap");
                Iterator it = innerMap.entrySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        Object key = entry.getKey();
                        kotlin.jvm.internal.i.e(key, "entry.key");
                        if (w.u((CharSequence) key, str, false)) {
                            Object value = entry.getValue();
                            JSONObject jSONObject3 = value instanceof JSONObject ? (JSONObject) value : null;
                            if (jSONObject3 != null && (jSONObject2 = jSONObject3.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS)) != null) {
                                string = jSONObject2.getString("skuProperties");
                            }
                        }
                    }
                }
            }
            break loop0;
        }
        if (string != null) {
            try {
                array = JSON.parseArray(string, GalaxyProductDetail.GalaxySkuProperty.class);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
        }
        e0Var.m(array);
        obj = Result.constructor-impl(l.a);
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.toString();
        }
    }

    public final void c0(@NotNull String str, @Nullable JSONObject jSONObject, @Nullable AISkuLocalSyncTrackInfo aISkuLocalSyncTrackInfo) {
        Object obj;
        Object objPut;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1593444949")) {
            iSurgeon.surgeon$dispatch("-1593444949", new Object[]{this, str, jSONObject, aISkuLocalSyncTrackInfo});
            return;
        }
        try {
            List listM = w.M(str, new String[]{"."}, 0, 6);
            if (listM.size() == 1) {
                JSONObject jSONObject2 = this.C;
                objPut = jSONObject2 != null ? jSONObject2.put(str, jSONObject) : null;
            } else {
                JSONObject jSONObject3 = this.C;
                for (Object obj2 : listM) {
                    int i2 = i + 1;
                    if (i < 0) {
                        r.l();
                        throw null;
                    }
                    String str2 = (String) obj2;
                    if (i != r.f(listM)) {
                        jSONObject3 = jSONObject3 != null ? jSONObject3.getJSONObject(str2) : null;
                    } else if (jSONObject3 != null) {
                        jSONObject3.put(str2, jSONObject);
                    }
                    i = i2;
                }
                objPut = l.a;
            }
            obj = Result.constructor-impl(objPut);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.toString();
        }
        if (Result.isSuccess-impl(obj)) {
            U(this, aISkuLocalSyncTrackInfo, null, 2);
        }
    }

    public final void onBusinessResult(@Nullable BusinessResult businessResult) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1514062057")) {
            iSurgeon.surgeon$dispatch("1514062057", new Object[]{this, businessResult});
            return;
        }
        if (businessResult == null || businessResult.mResultCode != 0 || businessResult.getData() == null) {
            return;
        }
        AISkuAsyncRequestInfo aISkuAsyncRequestInfo = (AISkuAsyncRequestInfo) this.K.get(Integer.valueOf(businessResult.id));
        String str = aISkuAsyncRequestInfo != null ? aISkuAsyncRequestInfo.mountedKey : null;
        if (aISkuAsyncRequestInfo == null || str == null || str.length() == 0) {
            return;
        }
        if (aISkuAsyncRequestInfo.isHttp() && (businessResult.getData() instanceof String)) {
            try {
                Object data = businessResult.getData();
                kotlin.jvm.internal.i.d(data, "null cannot be cast to non-null type kotlin.String");
                obj = Result.constructor-impl(JSON.parseObject((String) data));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            jSONObject = (JSONObject) obj;
        } else {
            jSONObject = null;
        }
        if (jSONObject != null && (jSONObject2 = this.C) != null) {
            jSONObject2.put(str, jSONObject);
        }
        String str2 = (String) this.L.get(Integer.valueOf(businessResult.id));
        U(this, null, (jSONObject == null || !(jSONObject.isEmpty() ^ true) || str2 == null || w.E(str2)) ? EmptySet.INSTANCE : o0.e(str2), 1);
    }
}
