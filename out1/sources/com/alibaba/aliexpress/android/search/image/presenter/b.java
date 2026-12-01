package com.alibaba.aliexpress.android.search.image.presenter;

import android.text.TextUtils;
import android.util.Log;
import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.aliexpress.android.search.core.pop.couponfloor.CouponFloorFatigueManager;
import com.alibaba.aliexpress.android.search.image.viewmore.ImageSearchViewMoreBean;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.aliexpress.android.search.util.utils.SearchDebugUtil;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.pojo.City;
import com.aliexpress.framework.pojo.Province;
import com.ut.device.UTDevice;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.s;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q0.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nImageSearchDataSourceV3.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageSearchDataSourceV3.kt\ncom/alibaba/aliexpress/android/search/image/presenter/ImageSearchDataSourceV3\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,366:1\n24#2,4:367\n23#2,5:374\n24#2,4:379\n24#2,4:383\n766#3:371\n857#3,2:372\n1855#3,2:389\n37#4,2:387\n1#5:391\n*S KotlinDebug\n*F\n+ 1 ImageSearchDataSourceV3.kt\ncom/alibaba/aliexpress/android/search/image/presenter/ImageSearchDataSourceV3\n*L\n104#1:367,4\n125#1:374,5\n180#1:379,4\n184#1:383,4\n110#1:371\n110#1:372,2\n258#1:389,2\n240#1:387,2\n*E\n"})
public final class b extends ia.a<cb.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final l8.b f7237r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f7239t;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f7242w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    public cb.a f7243x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    public cb.a f7244y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    public String f7245z;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f7238s = new LinkedHashMap();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f7240u = 2;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f7241v = -1;

    public b(@NotNull l8.b bVar) {
        this.f7237r = bVar;
        t().setPageSize(10);
    }

    @Override // ia.a
    public final void M(@Nullable HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-250966403")) {
            iSurgeon.surgeon$dispatch("-250966403", new Object[]{this, map});
        } else {
            super.M(map);
        }
    }

    @Override // ia.a
    public final void N(@Nullable HashMap map) {
        String string;
        Map map2;
        Integer numH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-161110834")) {
            iSurgeon.surgeon$dispatch("-161110834", new Object[]{this, map});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1101991418")) {
            map2 = (Map) iSurgeon2.surgeon$dispatch("-1101991418", new Object[]{this});
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(zd0.a.a.a());
            boolean zK = j61.a.b().k();
            String str = CodeInputView.EMPTY_TEXT;
            if (zK) {
                try {
                    LoginInfo loginInfoC = j61.a.b().c();
                    if (loginInfoC == null || (string = Long.valueOf(loginInfoC.memberSeq).toString()) == null) {
                        string = CodeInputView.EMPTY_TEXT;
                    }
                    linkedHashMap.put("userId", string);
                    Result.constructor-impl((String) linkedHashMap.put("userMemberSeq", string));
                } catch (Throwable th2) {
                    Result.constructor-impl(kotlin.g.a(th2));
                }
            }
            linkedHashMap.put("searchBizScene", "imageSearch");
            String utdid = UTDevice.getUtdid(com.aidc.immortal.a.f6247a);
            kotlin.jvm.internal.i.e(utdid, "getUtdid(ApplicationContext.getContext())");
            linkedHashMap.put("utd_id", utdid);
            String strB = wa0.a.b();
            kotlin.jvm.internal.i.e(strB, "getTTID()");
            linkedHashMap.put("ttid", strB);
            String strC = ne.a.c(com.aidc.immortal.a.f6247a);
            kotlin.jvm.internal.i.e(strC, "getWdmDeviceId(ApplicationContext.getContext())");
            linkedHashMap.put("deviceId", strC);
            linkedHashMap.put("appVersion", String.valueOf(wa0.b.b()));
            linkedHashMap.put("clientType", "android");
            String appLanguage = tg0.i.e().getAppLanguage();
            if (appLanguage == null) {
                appLanguage = "en_US";
            }
            linkedHashMap.put("locale", appLanguage);
            String strA = xa.e.a();
            kotlin.jvm.internal.i.e(strA, "getSVersion()");
            linkedHashMap.put("sversion", strA);
            linkedHashMap.put("style", "gallery");
            String strG = tg0.e.q().g();
            kotlin.jvm.internal.i.e(strG, "getInstance().countryCode");
            linkedHashMap.put("shpt_co", strG);
            Province provinceB = tg0.k.a().b();
            String str2 = provinceB != null ? provinceB.code : CodeInputView.EMPTY_TEXT;
            kotlin.jvm.internal.i.e(str2, "provinceCode");
            linkedHashMap.put("_state", str2);
            City cityA = tg0.b.c().a();
            String str3 = cityA != null ? cityA.code : null;
            if (str3 != null) {
                str = str3;
            }
            linkedHashMap.put("_city", str);
            String strA2 = sc.c.a();
            kotlin.jvm.internal.i.e(strA2, "getAppLanguage()");
            linkedHashMap.put("_lang", strA2);
            String strA3 = sc.a.a();
            kotlin.jvm.internal.i.e(strA3, "getAppCurrencyCode()");
            linkedHashMap.put("_currency", strA3);
            String appLanguage2 = tg0.i.e().getAppLanguage();
            if (appLanguage2 != null) {
                String[] strArr = (String[]) w.M(appLanguage2, new String[]{"_"}, 0, 6).toArray(new String[0]);
                if (strArr.length == 0) {
                    linkedHashMap.put("lang", "en");
                } else {
                    linkedHashMap.put("lang", strArr[0]);
                }
            } else {
                linkedHashMap.put("lang", "en");
            }
            linkedHashMap.put("isAENSearch", "true");
            map2 = linkedHashMap;
        }
        map.putAll(map2);
        map.putAll(this.f7238s);
        if (this.f7239t) {
            map.put("page", String.valueOf(this.f7240u));
            map.put("pageSize", q.SECURITY_FAILED);
            map.put("selectedStyleTab", SplashScreen.track.spmD);
        } else {
            map.put("page", String.valueOf(q()));
            map.put("pageSize", String.valueOf(r()));
            if (q() > 1) {
                map.put("selectedStyleTab", "1");
            }
        }
        map.put("supportNJ", "true");
        SearchDebugUtil searchDebugUtil = SearchDebugUtil.f7521a;
        if (searchDebugUtil.e() && searchDebugUtil.a("19587")) {
            for (ub.b bVar : searchDebugUtil.b()) {
                if (!TextUtils.isEmpty(bVar.a()) && !TextUtils.isEmpty(bVar.b())) {
                    map.put(bVar.a(), bVar.b());
                }
            }
        }
        String str4 = (String) map.get("page");
        if (((str4 == null || (numH = s.h(str4)) == null) ? 1 : numH.intValue()) <= 1) {
            map.put("dayFloorFatigue", String.valueOf(CouponFloorFatigueManager.f7081a.a()));
            if (!tb.a.f16105a.a()) {
                Log.isLoggable("SearchFlowLog", 2);
            }
        } else if (!tb.a.f16105a.a()) {
            Log.isLoggable("SearchFlowLog", 2);
        }
        cb.a aVarO = o();
        if (aVarO != null) {
            int iQ = q();
            if (aVarO.u() || iQ == 1 || TextUtils.isEmpty(aVarO.n())) {
                return;
            }
            map.put("streamId", aVarO.n());
        }
    }

    @Override // ia.a
    public final void P(@Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "833747279")) {
            iSurgeon.surgeon$dispatch("833747279", new Object[]{this, map});
            return;
        }
        super.P(map);
        HashMap map2 = (HashMap) map;
        if (map2.isEmpty()) {
            return;
        }
        if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
            JSON.toJSONString(map);
        }
        try {
            List listG = r.g(new String[]{"sversion", "osf"});
            ArrayList arrayList = new ArrayList();
            for (Object obj : listG) {
                if (!map2.containsKey((String) obj)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            HashMap map3 = new HashMap();
            map3.put("missingParams", JSON.toJSONString(arrayList));
            map3.put("appId", "19587");
            map3.put("requestParams", JSON.toJSONString(map));
            sb.a.C0186a.b(20007, 10, this.f7245z, null, map3);
        } catch (Exception e10) {
            if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                e10.getMessage();
            }
        }
    }

    public final void Q(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "484904212")) {
            iSurgeon.surgeon$dispatch("484904212", new Object[]{this, str, str2});
            return;
        }
        kotlin.jvm.internal.i.f(str, "key");
        kotlin.jvm.internal.i.f(str2, "value");
        this.f7238s.put(str, str2);
    }

    @Override // y9.b
    @Nullable
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public final cb.a o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "999950289") ? (cb.a) iSurgeon.surgeon$dispatch("999950289", new Object[]{this}) : this.f7243x;
    }

    @Nullable
    public final String S(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1325679414")) {
            return (String) iSurgeon.surgeon$dispatch("-1325679414", new Object[]{this, str});
        }
        kotlin.jvm.internal.i.f(str, "key");
        return (String) this.f7238s.get(str);
    }

    @Nullable
    public final cb.a T() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1263813529") ? (cb.a) iSurgeon.surgeon$dispatch("1263813529", new Object[]{this}) : this.f7244y;
    }

    public final int U() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "695123251") ? ((Integer) iSurgeon.surgeon$dispatch("695123251", new Object[]{this})).intValue() : this.f7241v;
    }

    public final void V(@NotNull cb.a aVar) {
        int i10;
        List<w9.a> cells;
        int i11;
        List<w9.a> cells2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-357333795")) {
            iSurgeon.surgeon$dispatch("-357333795", new Object[]{this, aVar});
            return;
        }
        if (aVar.v()) {
            this.f7240u = 2;
            this.f7241v = -1;
            this.f7242w = 0;
            this.f7244y = aVar;
            if (aVar.s() <= 0 || aVar.getCells().size() < aVar.s()) {
                return;
            }
            this.f7241v = aVar.s();
            ImageSearchViewMoreBean imageSearchViewMoreBean = new ImageSearchViewMoreBean();
            imageSearchViewMoreBean.getData().put("viewMoreTitle", aVar.t());
            imageSearchViewMoreBean.getData().put("viewMoreFailedTitle", aVar.q());
            imageSearchViewMoreBean.getData().put("extInfo", aVar.b());
            hb.a aVar2 = new hb.a();
            aVar2.O0(imageSearchViewMoreBean);
            aVar.addCell(aVar2, this.f7241v);
            e0(aVar, false, 0);
            f0(aVar);
            return;
        }
        if (kotlin.jvm.internal.i.a(aVar.j(), SplashScreen.track.spmD) && (i11 = this.f7241v) >= 0) {
            e0(aVar, true, i11);
            cb.a aVarT = T();
            if (aVarT != null && (cells2 = aVarT.getCells()) != null) {
                cells2.addAll(this.f7241v, aVar.getCells());
            }
            this.f7241v = aVar.getCells().size() + this.f7241v;
            f0(aVar);
            return;
        }
        if (!kotlin.jvm.internal.i.a(aVar.j(), "1") || (i10 = this.f7241v) < 0) {
            return;
        }
        e0(aVar, false, i10);
        cb.a aVarT2 = T();
        if (aVarT2 == null || (cells = aVarT2.getCells()) == null) {
            return;
        }
        cells.addAll(aVar.getCells());
    }

    public final void W(@Nullable cb.a aVar) {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1091851402")) {
            iSurgeon.surgeon$dispatch("1091851402", new Object[]{this, aVar});
            return;
        }
        if (this.f7239t) {
            HashMap map = new HashMap();
            map.put("click_time", String.valueOf(0));
            map.put("loadTime", String.valueOf(System.currentTimeMillis()));
            JSONObject jSONObjectB = aVar.b();
            if (jSONObjectB != null && (jSONObject = jSONObjectB.getJSONObject("utLogMap")) != null) {
                String string = jSONObject.toString();
                kotlin.jvm.internal.i.e(string, "it.toString()");
                map.put("utLogMap", string);
            }
            if (aVar.isFailed()) {
                this.f7239t = false;
                g0("error");
            }
        }
    }

    public final void X() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "824780187")) {
            iSurgeon.surgeon$dispatch("824780187", new Object[]{this});
        } else if (this.f7239t) {
            this.f7239t = false;
            this.f7240u++;
        }
    }

    public final void Y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-689606431")) {
            iSurgeon.surgeon$dispatch("-689606431", new Object[]{this});
        } else {
            this.f7239t = true;
        }
    }

    public final void Z(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "656246657")) {
            iSurgeon.surgeon$dispatch("656246657", new Object[]{this, str});
        } else {
            kotlin.jvm.internal.i.f(str, "key");
            this.f7238s.remove(str);
        }
    }

    public final void a0(@Nullable cb.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1839124549")) {
            iSurgeon.surgeon$dispatch("1839124549", new Object[]{this, aVar});
        } else {
            this.f7243x = aVar;
        }
    }

    public final void b0(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "561360310")) {
            iSurgeon.surgeon$dispatch("561360310", new Object[]{this, str});
        } else {
            this.f7245z = str;
        }
    }

    public final void c0(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "918593118")) {
            iSurgeon.surgeon$dispatch("918593118", new Object[]{this, str});
        }
    }

    public final void d0(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-536909257")) {
            iSurgeon.surgeon$dispatch("-536909257", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f7241v = i10;
        }
    }

    @Override // y9.b
    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-124535697")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-124535697", new Object[]{this})).booleanValue();
        }
        kv1.l<rb.d, kotlin.l> lVarF = this.f7237r.f();
        if (lVarF != null) {
            lVarF.invoke(new rb.d(SearchEventType.BUS_IMAGE_SEARCH_BEFORE_REQUEST, new db.a(), null, null));
        }
        return super.e();
    }

    public final void e0(cb.a aVar, boolean z10, int i10) {
        List<w9.a> cells;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1535298515")) {
            iSurgeon.surgeon$dispatch("1535298515", new Object[]{this, aVar, Boolean.valueOf(z10), Integer.valueOf(i10)});
            return;
        }
        if (this.f7241v >= 0 && (cells = aVar.getCells()) != null) {
            Iterator<T> it = cells.iterator();
            while (it.hasNext()) {
                BaseSearchBean bean = ((w9.a) it.next()).getBean();
                if (bean instanceof AHEListBean) {
                    if (i10 < this.f7241v || z10) {
                        ((AHEListBean) bean).setImageSearchRealPos(i10);
                    } else {
                        AHEListBean aHEListBean = (AHEListBean) bean;
                        if (aHEListBean.getModel().getString("itemType").equals("productV3")) {
                            aHEListBean.setImageSearchRealPos(this.f7242w);
                            this.f7242w++;
                        }
                    }
                }
                i10++;
            }
        }
    }

    public final void f0(cb.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-476236079")) {
            iSurgeon.surgeon$dispatch("-476236079", new Object[]{this, aVar});
        } else if (aVar.r()) {
            g0("finished");
        } else {
            g0("loaded");
        }
    }

    public final void g0(String str) {
        List<w9.a> cells;
        w9.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "768702217")) {
            iSurgeon.surgeon$dispatch("768702217", new Object[]{this, str});
            return;
        }
        if (T() != null) {
            int i10 = this.f7241v;
            cb.a aVarT = T();
            kotlin.jvm.internal.i.c(aVarT);
            if (i10 >= aVarT.getCells().size() || this.f7241v < 0) {
                return;
            }
            cb.a aVarT2 = T();
            BaseSearchBean bean = (aVarT2 == null || (cells = aVarT2.getCells()) == null || (aVar = cells.get(this.f7241v)) == null) ? null : aVar.getBean();
            if (bean instanceof ImageSearchViewMoreBean) {
                ImageSearchViewMoreBean imageSearchViewMoreBean = (ImageSearchViewMoreBean) bean;
                if (str.equals(imageSearchViewMoreBean.getData().getString("requestStatus"))) {
                    return;
                }
                imageSearchViewMoreBean.getData().put("requestStatus", str);
            }
        }
    }

    @Override // y9.b
    @NotNull
    public final da.d x() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-40409049") ? (da.d) iSurgeon.surgeon$dispatch("-40409049", new Object[]{this}) : new eb.a();
    }
}
