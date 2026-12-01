package com.aliexpress.android.globalhouyiadapter.view;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebView;
import c40.l;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.service.nav.Nav;
import dh0.c0;
import dh0.n;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j implements oe.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ PopLayerWebView a;

    public j(PopLayerWebView popLayerWebView) {
        this.a = popLayerWebView;
    }

    public final void a(WebView webView, String str, Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1228796892")) {
            iSurgeon.surgeon$dispatch("-1228796892", new Object[]{this, webView, str, bitmap});
            return;
        }
        LogUtil.d("PopLayerWebView", android.taobao.windvane.embed.a.c("onPageStarted:", str), new Object[0]);
        PopLayerWebView popLayerWebView = this.a;
        popLayerWebView.loadingFinished = false;
        popLayerWebView.z = "Started";
        b40.f.f(((PopLayerBaseView) popLayerWebView).mPopRequest, "AEPLStarted", null);
    }

    public final boolean b(WebView webView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "403626153")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("403626153", new Object[]{this, webView, str, null})).booleanValue();
        }
        LogUtil.d("PopLayerWebView", android.taobao.windvane.embed.a.c("shouldOverrideUrlLoading:", str), new Object[0]);
        PopLayerWebView popLayerWebView = this.a;
        if (!popLayerWebView.loadingFinished) {
            popLayerWebView.redirect = true;
        }
        popLayerWebView.loadingFinished = false;
        popLayerWebView.z = "redirect";
        try {
            b40.f.f(((PopLayerBaseView) popLayerWebView).mPopRequest, "AEPLOverrideUrlLoading", null);
            Context context = webView.getContext();
            if (context instanceof Activity) {
                if (!TextUtils.isEmpty(str) && !n.a(str)) {
                    if (!str.startsWith("aliexpress")) {
                        if (!str.startsWith("aecmd")) {
                            if (str.startsWith("ugccmd")) {
                            }
                        }
                    }
                    Nav.d(context).G(c0.c(webView)).z(str);
                    return true;
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            LogUtil.e("PopLayerWebView", "On Try Nav: ", th, new Object[0]);
            l.b("PopLayerWebView_shouldOverrideUrlLoading", th);
            return true;
        }
    }

    public final void d(WebView webView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "745118097")) {
            iSurgeon.surgeon$dispatch("745118097", new Object[]{this, webView, str, null});
            return;
        }
        StringBuilder sbA = androidx.appcompat.view.a.a("onPageFinished:", str, ", redirect: ");
        PopLayerWebView popLayerWebView = this.a;
        sbA.append(popLayerWebView.redirect);
        LogUtil.d("PopLayerWebView", sbA.toString(), new Object[0]);
        if (!popLayerWebView.redirect) {
            popLayerWebView.loadingFinished = true;
            popLayerWebView.z = "finished";
        }
        if (!popLayerWebView.loadingFinished || popLayerWebView.redirect) {
            popLayerWebView.redirect = false;
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() - popLayerWebView.B;
            HashMap map = new HashMap();
            map.put("time", String.valueOf(jCurrentTimeMillis));
            b40.f.f(((PopLayerBaseView) popLayerWebView).mPopRequest, "AEPLFinished", map);
            HashMap map2 = new HashMap();
            map2.put("loadType", IGlobalHouyiService.Constant.TYPE_WEBVIEW);
            b40.f.f(((PopLayerBaseView) popLayerWebView).mPopRequest, "AEPLContentLoadSuccess", map2);
        } catch (Throwable th) {
            l.b("PopLayerWebView_onPageFinished", th);
            LogUtil.e("PopLayerWebView", th, new Object[0]);
        }
    }

    public final void g(WebView webView, int i, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "860260661")) {
            iSurgeon.surgeon$dispatch("860260661", new Object[]{this, webView, Integer.valueOf(i), str, str2, null});
            return;
        }
        HashMap map = new HashMap();
        map.put(INoCaptchaComponent.errorCode, String.valueOf(i));
        map.put(DialogData.ActionBtn.ACTION_URL, str2);
        map.put("description", String.valueOf(str));
        map.put("reason", i + "_" + str);
        b40.f.f(((PopLayerBaseView) this.a).mPopRequest, "AEPLLoadFailed", map);
    }

    public final void h(WebView webView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1110219555")) {
            iSurgeon.surgeon$dispatch("-1110219555", new Object[]{this, webView, str, null});
        }
    }
}
