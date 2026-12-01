package v8;

import android.content.Context;
import android.taobao.windvane.extra.uc.v;
import android.view.View;
import androidx.fragment.app.g0;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder$onCreateInitData$extraStatus$1;
import com.alibaba.aliexpress.android.search.core.ahe.holder.f;
import com.alibaba.aliexpress.android.search.core.ahe.holder.q;
import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.aliexpress.android.search.core.net.datasource.ListStyle;
import com.alibaba.aliexpress.android.search.core.pop.PopWindowBean;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vm.n;
import com.aliexpress.module.shopcart.service.IShopCartService;
import com.taobao.search.rainbow.Rainbow;
import com.ut.mini.UTPageHitHelper;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import o6.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xa.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f16656a = new b();

    public final void a(q qVar, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1153909825")) {
            iSurgeon.surgeon$dispatch("1153909825", new Object[]{this, qVar, jSONObject});
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        Boolean boolE = qVar.e();
        Boolean bool = Boolean.FALSE;
        if (i.a(boolE, bool)) {
            jSONObject2.put("confirmDsaImageStatus", (Object) "true");
        }
        jSONObject2.put("showFeedback", (Object) bool);
        jSONObject2.put("feedbackStyle", (Object) CodeInputView.EMPTY_TEXT);
        jSONObject.put("refreshStatus", (Object) jSONObject2);
    }

    public final void b(q qVar, JSONObject jSONObject) {
        IShopCartService serviceInstance;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1032900339")) {
            iSurgeon.surgeon$dispatch("-1032900339", new Object[]{this, qVar, jSONObject});
            return;
        }
        AHEListBean aHEListBeanA = qVar.a();
        View viewF = qVar.f();
        if (c(aHEListBeanA, viewF != null ? viewF.getContext() : null) && (serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShopCartService.class)) != null) {
            try {
                HashMap map = new HashMap();
                map.put("siteType", "island");
                JSONObject floatingbarData = serviceInstance.getFloatingbarData(map);
                if (floatingbarData == null || (jSONObject2 = floatingbarData.getJSONObject("selectedItem")) == null) {
                    return;
                }
                jSONObject.put("shoppingCartData", (Object) jSONObject2);
            } catch (Throwable unused) {
            }
        }
    }

    public final boolean c(@Nullable AHEListBean aHEListBean, @Nullable Context context) {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1981202926")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1981202926", new Object[]{this, aHEListBean, context})).booleanValue();
        }
        y8.a.f17238a.d();
        if ((aHEListBean != null ? aHEListBean.getModel() : null) == null || (jSONObject = aHEListBean.getModel().getJSONObject("moreAction")) == null) {
            return false;
        }
        String string = jSONObject.getString("type");
        JSONArray jSONArray = jSONObject.getJSONArray("actions");
        if (jSONArray != null) {
            int size = jSONArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                if ("shopCart".equals(jSONArray.getJSONObject(i10).getString("actionType"))) {
                    return true;
                }
            }
        }
        return "addCart".equals(string);
    }

    @NotNull
    public final JSONObject d(@NotNull q qVar, @NotNull BaseAHEViewHolder$onCreateInitData$extraStatus$1 baseAHEViewHolder$onCreateInitData$extraStatus$1) {
        String templateName;
        int iA;
        JSONObject jSONObjectP;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1139921484")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1139921484", new Object[]{this, qVar, baseAHEViewHolder$onCreateInitData$extraStatus$1});
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            AHEListBean aHEListBeanA = qVar.a();
            y9.b<?> bVarD = qVar.d();
            if (aHEListBeanA != null && (templateName = aHEListBeanA.getTemplateName()) != null) {
                w9.b bVarK = qVar.k();
                int column = bVarK != null ? bVarK.getColumn() : 2;
                if (column != 0) {
                    boolean zI = i(aHEListBeanA, qVar.g());
                    jSONObject2.put("width", (Object) Integer.valueOf(zI ? n8.a.f14870a.b() : g0.a(qVar.b(), 2, n8.a.f14870a.b(), column)));
                    if (qVar.c() > 0) {
                        iA = qVar.c();
                    } else {
                        f fVar = f.f6870a;
                        RecyclerView recyclerViewJ = qVar.j();
                        iA = fVar.a(recyclerViewJ != null ? recyclerViewJ.getContext() : null, null, qVar.j(), qVar.f(), zI, null);
                    }
                    View viewF = qVar.f();
                    jSONObject2.put("containerWidth", (Object) Integer.valueOf(d.m(iA * 1.0f, viewF != null ? viewF.getContext() : null)));
                    jSONObject2.put("pageNumber", (Object) Integer.valueOf(aHEListBeanA.getPageNo()));
                    jSONObject2.put("layoutStyle", (Object) Integer.valueOf(ListStyle.toNum(qVar.g())));
                    jSONObject2.put("index", (Object) Integer.valueOf(qVar.i()));
                    jSONObject2.put("keyword", (Object) (bVarD != null ? bVarD.i() : null));
                    String rn = aHEListBeanA.getRn();
                    if (rn == null) {
                        rn = CodeInputView.EMPTY_TEXT;
                    }
                    jSONObject2.put("rn", (Object) rn);
                    String abtest = aHEListBeanA.getAbtest();
                    if (abtest == null) {
                        abtest = CodeInputView.EMPTY_TEXT;
                    }
                    jSONObject2.put("buketId", (Object) abtest);
                    if (aHEListBeanA.getMCardModalParams().containsKey("templateType")) {
                        jSONObject2.put("templateType", (Object) aHEListBeanA.getMCardModalParams().get("templateType"));
                    } else if (bVarD == null || (jSONObjectP = bVarD.p()) == null || !jSONObjectP.containsKey("templateType")) {
                        aHEListBeanA.getMCardModalParams().clear();
                    } else {
                        aHEListBeanA.getMCardModalParams().put("templateName", bVarD.p().getString("templateName"));
                        jSONObject2.put("templateType", bVarD.p().get("templateType"));
                    }
                    JSONObject pageInfoExtraStatus = aHEListBeanA.getPageInfoExtraStatus();
                    if (pageInfoExtraStatus != null) {
                        jSONObject2.put("pageInfo", (Object) pageInfoExtraStatus);
                    }
                    String currentPageName = UTPageHitHelper.getInstance().getCurrentPageName();
                    if (currentPageName != null && t.t(currentPageName, "Page_", false)) {
                        currentPageName = "Page_".concat(currentPageName);
                    }
                    String bucketIdsFromCache = Rainbow.getBucketIdsFromCache();
                    if (bucketIdsFromCache == null) {
                        bucketIdsFromCache = CodeInputView.EMPTY_TEXT;
                    }
                    jSONObject2.put("rainbow", (Object) bucketIdsFromCache);
                    jSONObject2.put("onlySPMExposure", (Object) Boolean.TRUE);
                    if (currentPageName != null) {
                        jSONObject2.put("pageName", (Object) currentPageName);
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("businessName", "tbMainSearch");
                    linkedHashMap.put("tItemType", templateName);
                    String strA = e.a();
                    i.e(strA, "getSVersion()");
                    linkedHashMap.put("sversion", strA);
                    try {
                        String testBucketIDFromCache = Rainbow.getTestBucketIDFromCache(String.format("tbAndroid%sEnableLT", Arrays.copyOf(new Object[]{templateName}, 1)));
                        i.e(testBucketIDFromCache, "getTestBucketIDFromCache…EnableLT\", templateName))");
                        Result.constructor-impl((String) linkedHashMap.put("rainbow", testBucketIDFromCache));
                    } catch (Throwable th2) {
                        Result.constructor-impl(g.a(th2));
                    }
                    jSONObject2.put("hubbleInfo", (Object) linkedHashMap);
                    w9.b bVarK2 = qVar.k();
                    if (!(bVarK2 != null)) {
                        bVarK2 = null;
                    }
                    Map<String, String> pageTraceArgs = bVarK2 != null ? bVarK2.getPageTraceArgs() : null;
                    if (pageTraceArgs != null) {
                        String str = pageTraceArgs.get("spm-cnt");
                        if (str == null) {
                            str = CodeInputView.EMPTY_TEXT;
                        }
                        jSONObject2.put("spm", (Object) str);
                    }
                    jSONObject2.put("srp_seq", (Object) String.valueOf(aHEListBeanA.getPageNo()));
                    jSONObject2.put("srp_pos", (Object) String.valueOf(aHEListBeanA.getPagePos()));
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1923654634")) {
                        iSurgeon2.surgeon$dispatch("-1923654634", new Object[]{this, jSONObject2});
                    } else {
                        jSONObject2.put("wishList", (Object) y8.b.f17242a.a());
                    }
                    b(qVar, jSONObject2);
                    a(qVar, jSONObject2);
                    jSONObject.put("__nxType__", (Object) aHEListBeanA.getType());
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.putAll(aHEListBeanA.getModel());
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.putAll(aHEListBeanA.getMStorage());
                    baseAHEViewHolder$onCreateInitData$extraStatus$1.invoke(qVar, jSONObject2, jSONObject3);
                    jSONObject.put("model", (Object) jSONObject3);
                    jSONObject.put(AHEScrollableLayout.MSG_PROPERTY_status, (Object) jSONObject2);
                    jSONObject.put("storage", (Object) jSONObject4);
                }
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public final void e(@NotNull q qVar, @NotNull JSONObject jSONObject, @NotNull JSONObject jSONObject2, @Nullable w9.b bVar) {
        y9.b<?> dataSource;
        ke.f fVarS;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "937392112")) {
            iSurgeon.surgeon$dispatch("937392112", new Object[]{this, qVar, jSONObject, jSONObject2, bVar});
            return;
        }
        String spm_b = (bVar == null || (dataSource = bVar.getDataSource()) == null || (fVarS = dataSource.s()) == null) ? null : fVarS.getSPM_B();
        if (spm_b == null || spm_b.length() == 0) {
            if ("ImageSearchSimilar".equals(qVar.h())) {
                spm_b = "imagesearchsimilar";
            } else {
                spm_b = "ImageSearch_ProductList".equals(qVar.h()) ? "imagesearchproductlist" : "imagesearchproductsimilar";
            }
        }
        jSONObject.put("spmB", spm_b);
        String strH = qVar.h();
        if (!t.t(strH, "Page_", false)) {
            strH = "Page_".concat(strH);
        }
        jSONObject.put("pageName", strH);
    }

    public final void f(@NotNull JSONObject jSONObject, @NotNull JSONObject jSONObject2, @Nullable ia.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-716130683")) {
            iSurgeon.surgeon$dispatch("-716130683", new Object[]{this, jSONObject, jSONObject2, dVar});
            return;
        }
        String currentPageName = UTPageHitHelper.getInstance().getCurrentPageName();
        if (currentPageName == null) {
            currentPageName = dVar != null ? dVar.getPageName() : null;
        }
        if (currentPageName != null && !t.t(currentPageName, "Page_", false)) {
            currentPageName = "Page_".concat(currentPageName);
        }
        jSONObject.put("pageName", currentPageName);
        jSONObject.put("isCache", (Object) String.valueOf(dVar != null ? dVar.j() : false));
        y9.b<?> dataSource = dVar != null ? dVar.getDataSource() : null;
        ia.c cVar = dataSource instanceof ia.c ? (ia.c) dataSource : null;
        String strC0 = cVar != null ? cVar.c0() : null;
        if (strC0 != null && !SplashScreen.track.spmD.equals(strC0)) {
            jSONObject.put("spmB", strC0);
        }
        jSONObject2.put("similarNewPath", "true");
    }

    public final void g(@NotNull q qVar, @NotNull JSONObject jSONObject, @NotNull JSONObject jSONObject2, @Nullable la.a aVar, @Nullable Boolean bool) {
        String pageName;
        PopWindowBean popWindowBeanN0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "120335882")) {
            iSurgeon.surgeon$dispatch("120335882", new Object[]{this, qVar, jSONObject, jSONObject2, aVar, bool});
            return;
        }
        String strConcat = "StoreProductList";
        if ("StoreProductList".equals(qVar.h())) {
            jSONObject.put("spmB", "storeproductlist");
        } else {
            jSONObject.put("spmB", "productlist");
        }
        jSONObject.put("countryId", tg0.e.q().g());
        jSONObject.put("language", tg0.i.e().getAppLanguage());
        JSONObject jSONObject3 = jSONObject.getJSONObject("refreshStatus");
        JSONObject jSONObject4 = null;
        if (jSONObject3 != null) {
            jSONObject3.put("showFeedback", (Object) String.valueOf(bool));
            jSONObject3.put("feedbackStyle", (Object) (aVar != null ? aVar.getFeedbackStyle() : null));
        } else {
            jSONObject3 = null;
        }
        JSONObject jSONObject5 = jSONObject.getJSONObject("pageInfo");
        if (jSONObject5 != null) {
            n nVarB = aVar != null ? aVar.b() : null;
            PopWindowBean.b bVar = nVarB instanceof PopWindowBean.b ? (PopWindowBean.b) nVarB : null;
            if (bVar != null && (popWindowBeanN0 = bVar.N0()) != null) {
                jSONObject4 = popWindowBeanN0.originData;
            }
            jSONObject5.put("feedback2", (Object) jSONObject4);
        }
        jSONObject.put("refreshStatus", jSONObject3);
        w9.b bVarK = qVar.k();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "423725610")) {
            strConcat = (String) iSurgeon2.surgeon$dispatch("423725610", new Object[]{this, bVarK});
        } else if (bVarK == null || (pageName = bVarK.getPageName()) == null || !"StoreProductList".equals(pageName)) {
            strConcat = "ProductList";
        }
        if (t.t(strConcat, "Page_", false)) {
            strConcat = "Page_".concat(strConcat);
        }
        jSONObject.put("pageName", strConcat);
    }

    @Nullable
    public final AHETemplateItem h(@Nullable x0 x0Var, @Nullable String str, @Nullable w9.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-555300626")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("-555300626", new Object[]{this, x0Var, str, bVar});
        }
        if (str != null && bVar != null && x0Var != null) {
            AHETemplateItem aHETemplateItem = bVar.getAheTemplateMap().get(str);
            if (aHETemplateItem != null) {
                AHETemplateItem aHETemplateItemM = x0Var.h().m(aHETemplateItem);
                if (aHETemplateItemM != null) {
                    return aHETemplateItemM;
                }
                AHETemplateItem aHETemplateItemL = x0Var.h().l(aHETemplateItem);
                if (aHETemplateItemL != null) {
                    return aHETemplateItemL;
                }
                String pageName = bVar.getPageName();
                StringBuilder sbB = v.b(str, " ,aheTemplateMap = ");
                sbB.append(bVar.getAheTemplateMap());
                sb.a.C0186a.b(30003, 2, pageName, sbB.toString(), i0.g(new Pair[]{new Pair("scenario", bVar.getBizType()), new Pair("message", str)}));
                return aHETemplateItem;
            }
            String pageName2 = bVar.getPageName();
            StringBuilder sbB2 = v.b(str, " ,aheTemplateMap = ");
            sbB2.append(bVar.getAheTemplateMap());
            sbB2.append(" , originTemplates = ");
            sbB2.append(bVar.getTemplates());
            sb.a.C0186a.b(10006, 2, pageName2, sbB2.toString(), i0.g(new Pair[]{new Pair("scenario", bVar.getBizType()), new Pair("traceId", bVar.getTraceId())}));
        }
        return null;
    }

    public final boolean i(@NotNull AHEListBean aHEListBean, @NotNull ListStyle listStyle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1392548295")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1392548295", new Object[]{this, aHEListBean, listStyle})).booleanValue();
        }
        i.f(aHEListBean, "aheListBean");
        i.f(listStyle, "listStyle");
        return aHEListBean.needFullSpan() || listStyle == ListStyle.LIST || aHEListBean.isSection() || aHEListBean.isFullspan();
    }
}
