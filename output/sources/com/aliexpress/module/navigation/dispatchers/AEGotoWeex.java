package com.aliexpress.module.navigation.dispatchers;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.taobao.windvane.webview.h;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.j;
import com.aliexpress.module.navigation.annotation.InnerAndOuterSupport;
import com.aliexpress.module.navigation.dispatchers.AEGotoWeex;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import com.taobao.orange.OConstant;
import eu0.e;
import eu0.i;
import java.net.URLDecoder;
import java.util.HashMap;
import wa0.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@InnerAndOuterSupport(path = "router/weex")
public class AEGotoWeex extends com.aliexpress.module.navigation.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f33093a = 0;

    public final void a(h hVar, Activity activity, String str) {
        String strDecode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1962195439")) {
            iSurgeon.surgeon$dispatch("1962195439", new Object[]{this, hVar, activity, str});
            return;
        }
        try {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-2089830240")) {
                strDecode = (String) iSurgeon2.surgeon$dispatch("-2089830240", new Object[]{this, str});
            } else {
                HashMap<String, String> mapC = j.c(str);
                strDecode = (mapC == null || !mapC.containsKey("url")) ? null : mapC.get("url");
            }
            if (TextUtils.isEmpty(strDecode)) {
                return;
            }
            try {
                strDecode = URLDecoder.decode(strDecode, OConstant.UTF_8);
            } catch (Exception e12) {
                i.a("AEGotoWeex_getSrcUrl_error", e12);
                l.d(com.aliexpress.module.navigation.a.TAG, e12, new Object[0]);
            }
            if (!c.f() && !e.c()) {
                Nav.d(activity).z(strDecode);
                return;
            }
            b(activity, strDecode);
        } catch (Exception e13) {
            l.d(com.aliexpress.module.navigation.a.TAG, e13, new Object[0]);
        }
    }

    public final void b(Activity activity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "523813213")) {
            iSurgeon.surgeon$dispatch("523813213", new Object[]{this, activity, str});
            return;
        }
        Bundle bundle = new Bundle();
        HashMap<String, String> mapC = j.c(str);
        try {
            bundle.putString("url", URLDecoder.decode(str, OConstant.UTF_8));
        } catch (Exception e12) {
            l.d("AEGotoH5", e12, new Object[0]);
            i.a("AEGotoWeex_gotoWebView_cusUrl_error", e12);
            bundle.putString("url", str);
        }
        bundle.putString("_fullscreenMode", mapC.get("_fullscreenMode"));
        bundle.putString("_browser", mapC.get("_browser"));
        bundle.putString("_itao", mapC.get("_itao"));
        bundle.putString("_shakeMode", mapC.get("_shakeMode"));
        bundle.putString("_fullscreenMode", mapC.get("_fullscreenMode"));
        bundle.putString("header_color", mapC.get("header_color"));
        bundle.putString("hasShadow", mapC.get("hasShadow"));
        bundle.putString("_landscape", mapC.get("_landscape"));
        bundle.putString("_scrollHiden", mapC.get("_scrollHiden"));
        bundle.putString("_usePullRefresh", mapC.get("_usePullRefresh"));
        bundle.putString("nav", mapC.get("nav"));
        bundle.putString("_subscribeType", mapC.get("_subscribeType"));
        bundle.putString("_needAppear", mapC.get("_needAppear"));
        Bundle bundleAddSpmBundle = com.aliexpress.module.navigation.a.addSpmBundle(mapC, bundle);
        try {
            String str2 = mapC.get("_ssoLogin");
            if (x.f(str2) && (com.aliexpress.service.utils.c.b(str2) || com.aliexpress.service.utils.c.b(str2))) {
                bundleAddSpmBundle.putString("url", ag0.j.c(activity, URLDecoder.decode(mapC.get("url"), "UTF-8"), j61.a.b().c().accessToken));
                bundleAddSpmBundle.putString("page", "GameWebView");
            }
        } catch (Exception e13) {
            i.a("AEGotoWeex_gotoWebView_ssoLoginFlag_error", e13);
            l.d("", e13, new Object[0]);
        }
        if (activity != null) {
            androidx.credentials.e.c(activity, bundleAddSpmBundle, "https://m.aliexpress.com/app/web_view.htm");
        }
    }

    @Override // com.aliexpress.module.navigation.a
    public final void run(final h hVar, final Activity activity, final String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1433169780")) {
            iSurgeon.surgeon$dispatch("-1433169780", new Object[]{this, hVar, activity, str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HashMap<String, String> mapC = j.c(str);
        if (mapC.get("_login") == null || !com.aliexpress.service.utils.c.b(mapC.get("_login"))) {
            a(hVar, activity, str);
        } else if (j61.a.b().k()) {
            a(hVar, activity, str);
        } else {
            new Handler().post(new Runnable() { // from class: xt0.e
                @Override // java.lang.Runnable
                public final void run() {
                    int i12 = AEGotoWeex.f33093a;
                    AEGotoWeex aEGotoWeex = this;
                    String str2 = str;
                    h hVar2 = hVar;
                    Activity activity2 = activity;
                    bg0.a.b(activity2, new f(activity2, hVar2, aEGotoWeex, str2));
                }
            });
        }
    }
}
