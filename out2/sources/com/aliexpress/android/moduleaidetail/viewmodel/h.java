package com.aliexpress.android.moduleaidetail.viewmodel;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.PageFlashCenter;
import com.aliexpress.aepageflash.model.PageFlashExtParam;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.DefaultFloorTemplate;
import com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.FirstScreenFlashData;
import com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.FirstScreenFloorHelper;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.jvm.internal.Ref;
import kotlin.l;
import kotlin.text.s;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean a;

    @NotNull
    public final i b = new i();

    public static final List a(h hVar, boolean z, List list) {
        List list2;
        hVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-166058956")) {
            return (List) iSurgeon.surgeon$dispatch("-166058956", new Object[]{hVar, Boolean.valueOf(z), list});
        }
        if (!z || (list2 = list) == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof IGalaxyComponent) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public final void b(JSONObject jSONObject, String str) {
        JSONObject jSONObject2;
        String string;
        Long lI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1685272539")) {
            iSurgeon.surgeon$dispatch("1685272539", new Object[]{this, str, jSONObject});
            return;
        }
        FirstScreenFloorHelper firstScreenFloorHelper = FirstScreenFloorHelper.INSTANCE;
        long fSFloorsVersion = firstScreenFloorHelper.getFSFloorsVersion(str);
        JSONObject jSONObject3 = jSONObject.getJSONObject("global");
        long jLongValue = (jSONObject3 == null || (jSONObject2 = jSONObject3.getJSONObject("_extend_")) == null || (string = jSONObject2.getString("flashTemplateVersion")) == null || (lI = s.i(string)) == null) ? 0L : lI.longValue();
        if (fSFloorsVersion < jLongValue) {
            firstScreenFloorHelper.updateFloor(str, jSONObject, jLongValue);
        }
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1996512640") ? ((Boolean) iSurgeon.surgeon$dispatch("1996512640", new Object[]{this})).booleanValue() : this.a;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-378808015")) {
            iSurgeon.surgeon$dispatch("-378808015", new Object[]{this});
        } else {
            DefaultFloorTemplate.INSTANCE.initAll();
            FirstScreenFloorHelper.INSTANCE.initAllFloors();
        }
    }

    public final void e(@NotNull c cVar, @NotNull CacheDataManager$startFindCache$1 cacheDataManager$startFindCache$1) {
        Object next;
        String strA;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1962112484")) {
            iSurgeon.surgeon$dispatch("1962112484", new Object[]{this, cVar, cacheDataManager$startFindCache$1});
            return;
        }
        kotlin.jvm.internal.i.f(cVar, "params");
        z zVar = z.a;
        if (zVar.L(cVar.g()) && zVar.p0()) {
            Iterator<T> it = zVar.M0().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                String str2 = (String) next;
                String strG = cVar.g();
                if (strG != null && w.u(strG, str2, false)) {
                    break;
                }
            }
            if (next != null) {
                return;
            }
            z zVar2 = z.a;
            if (zVar2.M(cVar.g())) {
                if (zVar2.O()) {
                    return;
                }
                strA = zVar2.N() ? InitSecurityBridge.BLANK_STRING : cVar.a();
                str = "L-Detail-local";
            } else {
                if (!zVar2.t1("channelLocalFlash", true)) {
                    return;
                }
                strA = cVar.a();
                str = "C-Detail-local";
            }
            String str3 = str;
            PageFlashExtParam pageFlashExtParam = new PageFlashExtParam();
            pageFlashExtParam.setFromType(strA);
            pageFlashExtParam.setCustomParam(i0.g(new Pair[]{new Pair(FirstScreenFlashData.LOCAL_FLASH_GALAXY, "true"), new Pair(FirstScreenFlashData.LOCAL_FLASH_MINI_DETAIL, Boolean.valueOf(cVar.i()))}));
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            List<IGalaxyComponent> listA = this.b.a(cVar.g(), str3, cVar.e());
            if (listA == null) {
                PageFlashCenter.j.a().l(str3, cVar.e(), new f(cVar, booleanRef, cacheDataManager$startFindCache$1, this, str3), pageFlashExtParam);
                return;
            }
            booleanRef.element = true;
            cacheDataManager$startFindCache$1.invoke(listA);
            i();
        }
    }

    public final void f(@NotNull c cVar, @NotNull CacheDataManager$startFindCache$2 cacheDataManager$startFindCache$2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1286607324")) {
            iSurgeon.surgeon$dispatch("-1286607324", new Object[]{this, cVar, cacheDataManager$startFindCache$2});
            return;
        }
        kotlin.jvm.internal.i.f(cVar, "params");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        PageFlashCenter.j.a().l("C-Detail-local", "cart_" + cVar.e(), new g(this, booleanRef, cacheDataManager$startFindCache$2), null);
    }

    public final void g(@NotNull final JSONObject jSONObject, @Nullable String str) {
        JSONObject jSONObject2;
        JSONArray jSONArray;
        String string;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        String string2;
        JSONObject jSONObject6;
        String string3;
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2035576255")) {
            iSurgeon.surgeon$dispatch("-2035576255", new Object[]{this, jSONObject, str});
            return;
        }
        z zVar = z.a;
        if (zVar.x()) {
            JSONObject jSONObject7 = jSONObject.getJSONObject("page");
            boolean z2 = !((jSONObject7 == null || (jSONObject6 = jSONObject7.getJSONObject("structure")) == null || (string3 = jSONObject6.getString("root_0")) == null || !w.u(string3, "galaxy_main_sku_nonselectable", false)) ? false : true);
            JSONObject jSONObject8 = jSONObject.getJSONObject("page");
            boolean z3 = (jSONObject8 == null || (jSONObject5 = jSONObject8.getJSONObject("structure")) == null || (string2 = jSONObject5.getString("root_0")) == null || (!w.u(string2, "galaxy_sku_clothes_kr", false) && !w.u(string2, "galaxy_main_sku_tile", false))) ? false : true;
            if (zVar.C()) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1239590313")) {
                    iSurgeon2.surgeon$dispatch("-1239590313", new Object[]{this, jSONObject, Boolean.valueOf(z2), Boolean.valueOf(z3)});
                } else {
                    final String strJ = com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.b.a.j(z2, z3);
                    FirstScreenFloorHelper firstScreenFloorHelper = FirstScreenFloorHelper.INSTANCE;
                    if (firstScreenFloorHelper.isFSFloorInited(strJ)) {
                        b(jSONObject, strJ);
                    } else {
                        firstScreenFloorHelper.initFSFloor(strJ, new kv1.a<l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.LocalFlashManager$checkLocalFlashTemplateUpdate$1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m776invoke();
                                return l.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m776invoke() {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-1323257200")) {
                                    iSurgeon3.surgeon$dispatch("-1323257200", new Object[]{this});
                                } else {
                                    this.this$0.b(jSONObject, strJ);
                                }
                            }
                        });
                    }
                }
                com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.b.a aVar = com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.b.a;
                String strL = aVar.l();
                JSONObject jSONObject9 = jSONObject.getJSONObject("global");
                aVar.q(jSONObject9 != null ? jSONObject9.getJSONObject("_extend_") : null, strL, false);
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-130845854")) {
                iSurgeon3.surgeon$dispatch("-130845854", new Object[]{this, jSONObject, str});
                return;
            }
            FirstScreenFloorHelper firstScreenFloorHelper2 = FirstScreenFloorHelper.INSTANCE;
            if (firstScreenFloorHelper2.getFSLocalData() == null) {
                firstScreenFloorHelper2.initFSLocalData();
                return;
            }
            JSONObject jSONObject10 = new JSONObject();
            JSONObject jSONObject11 = jSONObject.getJSONObject(AHEWrapperView.DATA);
            if (jSONObject11 == null) {
                return;
            }
            Set<String> setKeySet = jSONObject11.keySet();
            kotlin.jvm.internal.i.e(setKeySet, "floorData.keys");
            for (String str2 : setKeySet) {
                kotlin.jvm.internal.i.e(str2, "key");
                if (w.u(str2, "ahe$galaxy_main_mind", z)) {
                    JSONObject jSONObject12 = jSONObject11.getJSONObject(str2);
                    JSONObject jSONObject13 = jSONObject12 != null ? jSONObject12.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS) : null;
                    JSONObject jSONObject14 = jSONObject.getJSONObject("global");
                    boolean zA = kotlin.jvm.internal.i.a((jSONObject14 == null || (jSONObject3 = jSONObject14.getJSONObject("bizContext")) == null || (jSONObject4 = jSONObject3.getJSONObject("itemTagInfo")) == null) ? null : jSONObject4.getString("mergeChoice"), "true");
                    if (kotlin.jvm.internal.i.a(str, "brand")) {
                        jSONObject10.put("brandBgImage", jSONObject13 != null ? jSONObject13.getString("bgUrl") : null);
                        jSONObject10.put("brandIcon", jSONObject13 != null ? jSONObject13.getString(AEDetailRichTextBannerItem.TYPE_ICON) : null);
                        jSONObject10.put("brandContent", jSONObject13 != null ? jSONObject13.getString("content") : null);
                        jSONObject10.put("brandTextColor", jSONObject13 != null ? jSONObject13.getString("textColor") : null);
                    } else if (zA) {
                        jSONObject10.put("choiceBgImage", jSONObject13 != null ? jSONObject13.getString("bgUrl") : null);
                        jSONObject10.put("choiceIcon", jSONObject13 != null ? jSONObject13.getString(AEDetailRichTextBannerItem.TYPE_ICON) : null);
                        jSONObject10.put("choiceContent", jSONObject13 != null ? jSONObject13.getString("content") : null);
                        jSONObject10.put("choiceTextColor", jSONObject13 != null ? jSONObject13.getString("textColor") : null);
                    } else {
                        jSONObject10.put("popBgImage", jSONObject13 != null ? jSONObject13.getString("bgUrl") : null);
                        jSONObject10.put("popIcon", jSONObject13 != null ? jSONObject13.getString(AEDetailRichTextBannerItem.TYPE_ICON) : null);
                        jSONObject10.put("popContent", jSONObject13 != null ? jSONObject13.getString("content") : null);
                    }
                } else if (w.u(str2, "galaxy_main_expression", false)) {
                    JSONObject jSONObject15 = jSONObject11.getJSONObject(str2);
                    JSONObject jSONObject16 = jSONObject15 != null ? jSONObject15.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS) : null;
                    jSONObject10.put("shippingIcon", jSONObject16 != null ? jSONObject16.getString(AEDetailRichTextBannerItem.TYPE_ICON) : null);
                }
                if (w.u(str2, "galaxy_price_banner_kr_v2", false) || w.u(str2, "galaxy_main_price_banner", false)) {
                    JSONObject jSONObject17 = jSONObject11.getJSONObject(str2);
                    JSONObject jSONObject18 = jSONObject17 != null ? jSONObject17.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS) : null;
                    if (jSONObject18 != null) {
                        JSONObject jSONObject19 = new JSONObject();
                        String strN = com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.b.a.n(str);
                        jSONObject19.put("aheUrl", com.alibaba.fastjson.serializer.a.a(jSONObject18, "aheName", jSONObject19, "aheName", "aheUrl"));
                        jSONObject19.put("needParse", com.alibaba.fastjson.serializer.a.a(jSONObject18, "aheVersion", jSONObject19, "aheVersion", "needParse"));
                        jSONObject19.put("fromSku", jSONObject18.getString("fromSku"));
                        JSONObject jSONObject20 = jSONObject18.getJSONObject("bannerInfo");
                        if (jSONObject20 == null) {
                            jSONObject20 = new JSONObject();
                        }
                        jSONObject19.put("bannerInfo", jSONObject20);
                        JSONObject jSONObject21 = jSONObject18.getJSONObject("price");
                        if (jSONObject21 == null) {
                            jSONObject21 = new JSONObject();
                        }
                        jSONObject19.put("price", jSONObject21);
                        JSONObject jSONObject22 = new JSONObject();
                        jSONObject22.put(strN, jSONObject19);
                        jSONObject10.put(FirstScreenFloorHelper.PRICE_CACHE_KEY, jSONObject22);
                    }
                }
                if (w.u(str2, "galaxy_bottom_bar", false)) {
                    JSONObject jSONObject23 = jSONObject11.getJSONObject(str2);
                    JSONObject jSONObject24 = jSONObject23 != null ? jSONObject23.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS) : null;
                    if (kotlin.jvm.internal.i.a(jSONObject24 != null ? jSONObject24.getString("bottomBarType") : null, "nn_channel") && (jSONObject2 = jSONObject24.getJSONObject("right")) != null && (jSONArray = jSONObject2.getJSONArray("buttons")) != null) {
                        for (Object obj : jSONArray) {
                            JSONObject jSONObject25 = obj instanceof JSONObject ? (JSONObject) obj : null;
                            if (jSONObject25 != null && kotlin.jvm.internal.i.a(jSONObject25.getString("type"), "addToCart") && (string = jSONObject25.getString(AEDetailRichTextBannerItem.TYPE_TEXT)) != null && string.length() != 0) {
                                jSONObject10.put("nnBtnText", jSONObject25.getString(AEDetailRichTextBannerItem.TYPE_TEXT));
                            }
                        }
                    }
                }
                z = false;
            }
            FirstScreenFloorHelper.INSTANCE.updateFSLocalData(jSONObject10);
        }
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "524379258")) {
            iSurgeon.surgeon$dispatch("524379258", new Object[]{this});
        } else {
            this.a = false;
        }
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "443817411")) {
            iSurgeon.surgeon$dispatch("443817411", new Object[]{this, "localFlash"});
            return;
        }
        if (z.a.t1("toastCacheType", false)) {
            try {
                ToastUtil.b(com.aidc.immortal.a.a, 0, "直开类型：localFlash");
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }
}
