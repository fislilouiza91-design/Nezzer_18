package xa;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.alibaba.aliexpress.android.search.core.net.datasource.bean.SearchPageParams;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.home.service.IHomeService;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f16888a = {"osf", "domainParams", SearchPageParams.KEY_ST, "extraParams", "prt", "hideSuggestView", "selectedSwitches_placeholder"};

    public static JSONObject a(JSONObject jSONObject, ke.f fVar, long j10, int i10, String str, int i11, String str2, String str3, String str4, JSONObject jSONObject2) {
        String strE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-123578814")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-123578814", new Object[]{jSONObject, fVar, "itemlist", Long.valueOf(j10), Integer.valueOf(i10), str, Integer.valueOf(i11), str2, str3, str4, jSONObject2});
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("utLogMap");
        if (jSONObject3 == null) {
            jSONObject3 = new JSONObject();
        }
        HashMap map = new HashMap();
        if (fVar == null || ke.g.a(fVar) == null || ke.g.a(fVar).getSpmTracker() == null) {
            strE = null;
        } else {
            map.put("real-spm-cnt", ke.g.a(fVar).getSpmTracker().c());
            strE = ke.g.a(fVar).getSpmTracker().e("itemlist", j10 + CodeInputView.EMPTY_TEXT, false);
        }
        if (fVar != null) {
            try {
                map.put("origin-spm-cnt", fVar.getSpmTracker().c());
            } catch (Exception unused) {
            }
        }
        map.put("final-spm-cnt", strE);
        ke.i.F("Page_ProductList", "product_click_spm_cnt", map);
        jSONObject3.put("spm-cnt", (Object) strE);
        jSONObject3.put("x_object_id", (Object) str);
        jSONObject3.put("x_object_type", (Object) str4);
        jSONObject3.put("pageSize", (Object) (CodeInputView.EMPTY_TEXT + i11));
        jSONObject3.put("pagePos", (Object) (CodeInputView.EMPTY_TEXT + str2));
        jSONObject3.put("listno", (Object) (CodeInputView.EMPTY_TEXT + j10));
        jSONObject3.put("pageIndex", (Object) (CodeInputView.EMPTY_TEXT + i10));
        jSONObject3.put("scene", "search");
        if (x.f(str3)) {
            jSONObject3.put("query", (Object) str3);
        }
        jSONObject3.put("countryId", (Object) tg0.e.q().g());
        jSONObject3.put("language", (Object) (tg0.i.e().getAppLanguage() == null ? "en_US" : tg0.i.e().getAppLanguage()));
        if (jSONObject2 != null) {
            jSONObject3.putAll(jSONObject2);
        }
        return jSONObject3;
    }

    public static Map<String, String> b(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-839303662")) {
            return (Map) iSurgeon.surgeon$dispatch("-839303662", new Object[]{context});
        }
        HashMap map = new HashMap();
        if (context instanceof Activity) {
            Intent intent = ((Activity) context).getIntent();
            String[] strArr = f16888a;
            for (int i10 = 0; i10 < 7; i10++) {
                String str = strArr[i10];
                String stringExtra = intent.getStringExtra(str);
                if (x.f(stringExtra)) {
                    map.put(str, stringExtra);
                }
            }
        }
        return map;
    }

    public static boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-638397945")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-638397945", new Object[0])).booleanValue();
        }
        return "MIDDLE_EAST".equals(com.aliexpress.android.countryregion.sdk.a.a().b().a);
    }

    public static boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "145387619")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("145387619", new Object[0])).booleanValue();
        }
        IHomeService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class);
        return serviceInstance != null ? serviceInstance.isNewESHome() : false;
    }

    public static boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "773761052")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("773761052", new Object[0])).booleanValue();
        }
        IHomeService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class);
        if (serviceInstance != null) {
            return serviceInstance.isNewKRHome();
        }
        return true;
    }

    public static boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-263069926")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-263069926", new Object[0])).booleanValue();
        }
        return true;
    }

    public static boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "829842401")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("829842401", new Object[0])).booleanValue();
        }
        return (x.a("en_RU", tg0.i.e().getAppLanguage()) || x.a("ru_RU", tg0.i.e().getAppLanguage())) && x.a(tg0.e.q().g(), "RU");
    }

    public static void h(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "741492055")) {
            iSurgeon.surgeon$dispatch("741492055", new Object[]{context, "search_middle"});
            return;
        }
        if (!(context instanceof Activity)) {
            l.c("SearchUtil", "startPictureChoice context is not activity", new Object[0]);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("isChooseOne", true);
        bundle.putBoolean("isTakePhoto", true);
        bundle.putBoolean("isImageSearch", true);
        bundle.putBoolean("isTakeOnePhotoSave", true);
        Uri.Builder builderBuildUpon = Uri.parse("https://m.aliexpress.com/app/search/imageSearch.html").buildUpon();
        builderBuildUpon.appendQueryParameter("cf", "search_middle");
        Nav.d((Activity) context).C(bundle).y(builderBuildUpon.build());
    }
}
