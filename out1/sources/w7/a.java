package w7;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.aliexpress.android.search.core.net.datasource.constant.SearchPageParams;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.x;
import java.util.Map;
import ph.e;
import xa.f;
import xa.g;
import xa.j;
import y9.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(Bundle bundle, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "543484041")) {
            iSurgeon.surgeon$dispatch("543484041", new Object[]{bundle, str});
            return;
        }
        String string = bundle.getString(str);
        if (x.f(string)) {
            try {
                bundle.putString(str, j.a(string));
            } catch (Exception e10) {
                t30.j.b("AEDispatcher_AEDispatcherProductList_decodeParam", e10);
            }
        }
    }

    public static void b(Activity activity, String str, String str2, String str3, String str4, Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-75958155")) {
            iSurgeon.surgeon$dispatch("-75958155", new Object[]{activity, str, str2, str3, str4, CodeInputView.EMPTY_TEXT, bundle});
        } else {
            c(activity, str, str2, str3, str4, bundle, true);
        }
    }

    public static void c(Context context, String str, String str2, String str3, String str4, Bundle bundle, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1940310271")) {
            iSurgeon.surgeon$dispatch("1940310271", new Object[]{context, str, str2, str3, str4, CodeInputView.EMPTY_TEXT, bundle, Boolean.valueOf(z10)});
            return;
        }
        Bundle bundle2 = new Bundle();
        Map<String, String> mapB = g.b(context);
        for (String str5 : mapB.keySet()) {
            bundle2.putString(str5, mapB.get(str5));
        }
        bundle2.putAll(bundle);
        bundle2.putString("keywords", str);
        bundle2.putString("cateId", str3);
        bundle2.putString("cateName", str2);
        if (x.f(str4)) {
            bundle2.putString("guideModule", str4);
        }
        if (!TextUtils.isEmpty(CodeInputView.EMPTY_TEXT)) {
            bundle2.putString("guidePage", CodeInputView.EMPTY_TEXT);
        }
        j8.a.f14219a.b(context, bundle2);
        d.a(bundle2);
        f.d();
        if (z10) {
            Nav.d(context).F(true).C(bundle2).z("https://m.aliexpress.com/search.htm");
        }
    }

    public static void d(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1194559316")) {
            iSurgeon.surgeon$dispatch("-1194559316", new Object[]{context, str});
            return;
        }
        if (context == null || str == null) {
            return;
        }
        Bundle bundleH = com.aliexpress.common.util.j.h(str);
        if (!x.e(bundleH.getString("cateName"))) {
            try {
                bundleH.putString("cateName", j.a(bundleH.getString("cateName")));
            } catch (Exception unused) {
            }
        }
        String string = bundleH.getString("selectedSwitches");
        if (x.f(string)) {
            try {
                bundleH.putString("selectedSwitches", j.a(string));
            } catch (Exception unused2) {
            }
        }
        pb.a.f15295a.a(bundleH, str);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-980659452")) {
            iSurgeon2.surgeon$dispatch("-980659452", new Object[]{context, bundleH});
            return;
        }
        a(bundleH, "keywords");
        a(bundleH, "orig_q");
        a(bundleH, SearchPageParams.KEY_QUERY);
        a(bundleH, "query");
        a(bundleH, "SearchText");
        String string2 = bundleH.getString("keywords");
        if (string2 == null) {
            string2 = bundleH.getString("orig_q");
        }
        if (string2 == null) {
            string2 = bundleH.getString(SearchPageParams.KEY_QUERY);
        }
        if (string2 == null) {
            string2 = bundleH.getString("query");
        }
        if (string2 == null) {
            string2 = bundleH.getString("SearchText");
        }
        String str2 = string2;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            c(context, str2, bundleH.getString("cateName"), bundleH.getString("cateId"), bundleH.getString("scene"), bundleH, false);
        } catch (Exception e10) {
            e.i("SearchDoorUtil", CodeInputView.EMPTY_TEXT, e10);
            e10.printStackTrace();
        }
    }
}
