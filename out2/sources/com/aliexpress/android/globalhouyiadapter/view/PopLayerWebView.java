package com.aliexpress.android.globalhouyiadapter.view;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Looper;
import android.taobao.windvane.extra.uc.WVUCWebView;
import android.taobao.windvane.extra.uc.v;
import android.taobao.windvane.util.MimeTypeEnum;
import android.taobao.windvane.webview.WVWebView;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ConsoleMessage;
import android.webkit.SslErrorHandler;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import c40.l;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.factory.PLViewInfo;
import com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView;
import com.aliexpress.android.globalhouyi.info.frequency.FrequencyManager;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.utils.ConsoleLogger$Level;
import com.aliexpress.android.globalhouyiadapter.AEHouyiProcessor;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.PopxCommonParamUtil;
import com.aliexpress.android.globalhouyiadapter.service.track.TrackConst;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.s;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import com.aliexpress.framework.inject.traffic.ITrafficDIService;
import com.aliexpress.module.webview.service.IWebviewService;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.x;
import com.taobao.orange.OrangeConfig;
import com.uc.webview.export.JsPromptResult;
import com.uc.webview.export.JsResult;
import com.uc.webview.export.WebResourceRequest;
import com.uc.webview.export.WebResourceResponse;
import com.uc.webview.export.WebView;
import dh0.c0;
import dh0.n;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Objects;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@PLViewInfo(isDefaultType = true, type = IGlobalHouyiService.Constant.TYPE_WEBVIEW)
public class PopLayerWebView extends AEBasePopLayerView<android.taobao.windvane.webview.h, com.aliexpress.android.globalhouyi.trigger.k> implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static String E;
    public boolean A;
    public long B;
    public JSONObject C;
    public final StringBuilder D;
    boolean loadingFinished;
    boolean redirect;
    public String u;
    public boolean v;
    public boolean w;
    public String x;
    public boolean y;
    public String z;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-72533340")) {
                iSurgeon.surgeon$dispatch("-72533340", new Object[]{this});
            } else {
                PopLayerWebView.this.k();
            }
        }
    }

    public class b implements me.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final void S1(WebView webView, String str, Bitmap bitmap) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1566117993")) {
                iSurgeon.surgeon$dispatch("1566117993", new Object[]{this, webView, str, bitmap});
                return;
            }
            LogUtil.d("PopLayerWebView", android.taobao.windvane.embed.a.c("onPageStarted:", str), new Object[0]);
            PopLayerWebView popLayerWebView = PopLayerWebView.this;
            popLayerWebView.loadingFinished = false;
            popLayerWebView.z = "Started";
            b40.f.f(((PopLayerBaseView) popLayerWebView).mPopRequest, "AEPLStarted", null);
        }

        public final void e1(WebView webView, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "944049482")) {
                iSurgeon.surgeon$dispatch("944049482", new Object[]{this, webView, str, null});
            }
        }

        public final void p1(WebView webView, int i, String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1475211090")) {
                iSurgeon.surgeon$dispatch("1475211090", new Object[]{this, webView, Integer.valueOf(i), str, str2, null});
                return;
            }
            HashMap map = new HashMap();
            map.put(INoCaptchaComponent.errorCode, String.valueOf(i));
            map.put(DialogData.ActionBtn.ACTION_URL, str2);
            map.put("description", String.valueOf(str));
            map.put("reason", i + "_" + str);
            b40.f.f(((PopLayerBaseView) PopLayerWebView.this).mPopRequest, "AEPLLoadFailed", map);
        }

        public final void x0(WebView webView, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1986712170")) {
                iSurgeon.surgeon$dispatch("-1986712170", new Object[]{this, webView, str, null});
                return;
            }
            StringBuilder sbA = androidx.appcompat.view.a.a("onPageFinished:", str, ", redirect: ");
            PopLayerWebView popLayerWebView = PopLayerWebView.this;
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
                l.b("PopLayerWebView_IWVWebView_onPageFinished", th);
                LogUtil.e("PopLayerWebView", th, new Object[0]);
            }
        }

        public final boolean y2(WebView webView, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "877843846")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("877843846", new Object[]{this, webView, str, null})).booleanValue();
            }
            LogUtil.d("PopLayerWebView", android.taobao.windvane.embed.a.c("shouldOverrideUrlLoading:", str), new Object[0]);
            PopLayerWebView popLayerWebView = PopLayerWebView.this;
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
                        Nav.d(context).G(c0.b(webView)).z(str);
                        return true;
                    }
                    return true;
                }
                return false;
            } catch (Throwable th) {
                l.b("PopLayerWebView_IWVWebView_shouldOverrideUrlLoading", th);
                LogUtil.e("PopLayerWebView", "On Try Nav: ", th, new Object[0]);
                return true;
            }
        }
    }

    public class c implements me.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Context a;

        public c(Context context) {
            this.a = context;
        }

        public final boolean C2(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-752783889")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-752783889", new Object[]{this, webView, str, str2, str3, jsPromptResult, null})).booleanValue();
            }
            Context context = this.a;
            if (context instanceof Activity) {
                return c0.o(c0.b(webView), str, str2, str3, jsPromptResult, (Activity) context);
            }
            return false;
        }

        public final void t0(WebView webView, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1873660385")) {
                iSurgeon.surgeon$dispatch("-1873660385", new Object[]{this, webView, Integer.valueOf(i), null});
            }
        }

        public final boolean u1(WebView webView, String str, String str2, JsResult jsResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2132256077")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-2132256077", new Object[]{this, webView, str, str2, jsResult, null})).booleanValue();
            }
            return false;
        }

        public final void w2(WebView webView, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1197864178")) {
                iSurgeon.surgeon$dispatch("1197864178", new Object[]{this, webView, str, null});
            }
        }
    }

    public class d extends me.e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d(c cVar) {
            super(cVar);
        }

        public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1533897153")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1533897153", new Object[]{this, consoleMessage})).booleanValue();
            }
            try {
                PopLayerWebView.access$1400(PopLayerWebView.this, consoleMessage, true);
            } catch (Throwable th) {
                l.b("PopLayerWebView_WVUCWebChromeClient_onConsoleMessage", th);
                t30.f.h("H5 WVUCWebChromeClient onConsoleMessage error", th);
            }
            return super/*android.taobao.windvane.extra.uc.t*/.onConsoleMessage(consoleMessage);
        }
    }

    public class e extends ClickableSpan {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ BaseConfigItem a;

        public e(BaseConfigItem baseConfigItem) {
            this.a = baseConfigItem;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1744063034")) {
                iSurgeon.surgeon$dispatch("-1744063034", new Object[]{this, view});
                return;
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(PopLayerWebView.this.getContext().getApplicationContext(), 3);
            BaseConfigItem baseConfigItem = this.a;
            AlertDialog alertDialogCreate = builder.setMessage(baseConfigItem.toString()).setTitle("Configuration Item for " + baseConfigItem.uuid).create();
            if (alertDialogCreate.getWindow() == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                alertDialogCreate.getWindow().setType(2038);
            } else {
                alertDialogCreate.getWindow().setType(SecExceptionCode.SEC_ERROR_PAGE_TRACK_ERROR_NO_MEMORY);
            }
            alertDialogCreate.show();
        }
    }

    public static class f extends oe.h {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void onReceivedSslError(android.webkit.WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1667802633")) {
                iSurgeon.surgeon$dispatch("-1667802633", new Object[]{this, webView, sslErrorHandler, sslError});
            } else if (AEHouyiProcessor.H()) {
                sslErrorHandler.proceed();
            } else {
                super/*android.taobao.windvane.webview.m*/.onReceivedSslError(webView, sslErrorHandler, sslError);
            }
        }
    }

    public static class g extends me.f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1782291289") ? (WebResourceResponse) iSurgeon.surgeon$dispatch("1782291289", new Object[]{this, webView, str}) : super/*android.taobao.windvane.extra.uc.w*/.shouldInterceptRequest(webView, str);
        }

        public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            File fileE;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-223953505")) {
                return (WebResourceResponse) iSurgeon.surgeon$dispatch("-223953505", new Object[]{this, webView, webResourceRequest});
            }
            Objects.toString(webResourceRequest.getUrl());
            boolean zF = x.f(webResourceRequest.getUrl().toString());
            if (zF && new Random().nextInt(SnsAuthErrorInfo.Huawei.GET_AUTH_FAILED) == 0) {
                HashMap map = new HashMap();
                map.put("remote_url", webResourceRequest.getUrl().toString());
                map.put("popTrackTag", "true");
                aj1.j.e("webPopRemoteUrl", map);
            }
            if (zF) {
                com.aliexpress.android.globalhouyiadapter.preloader.h hVar = com.aliexpress.android.globalhouyiadapter.preloader.h.a;
                if (hVar.h() && (fileE = hVar.e(webResourceRequest.getUrl().toString())) != null) {
                    try {
                        Objects.toString(webResourceRequest.getUrl());
                        WebResourceResponse webResourceResponse = new WebResourceResponse(hVar.f(webResourceRequest.getUrl().toString()), "UTF-8", new FileInputStream(fileE));
                        HashMap map2 = new HashMap();
                        map2.put("Access-Control-Allow-Origin", "*");
                        webResourceResponse.setResponseHeaders(map2);
                        return webResourceResponse;
                    } catch (IOException e) {
                        l.a("UseNativeResourceWindVaneClient_shouldInterceptRequest", e);
                        e.printStackTrace();
                    }
                }
            }
            if (!zF || !c40.g.d(webResourceRequest.getUrl().toString()) || !c40.g.b()) {
                Objects.toString(webResourceRequest.getUrl());
                return super/*android.taobao.windvane.extra.uc.w*/.shouldInterceptRequest(webView, webResourceRequest);
            }
            try {
                Objects.toString(webResourceRequest.getUrl());
                String strA = c40.g.a(webResourceRequest.getUrl().toString());
                if (x.c(strA)) {
                    return super/*android.taobao.windvane.extra.uc.w*/.shouldInterceptRequest(webView, webResourceRequest);
                }
                HashMap map3 = new HashMap();
                map3.put("uuid", PopLayerWebView.E);
                map3.put(DialogData.ActionBtn.ACTION_URL, webResourceRequest.getUrl().toString());
                map3.put("popTrackTag", "true");
                aj1.j.d("WebPop", "AEPLOfflineLoading", map3);
                return new WebResourceResponse(MimeTypeEnum.HTML.getMimeType(), "UTF-8", com.aidc.immortal.a.a.getAssets().open(strA));
            } catch (IOException e2) {
                l.a("PopLayerWebView_UseNativeResource_shouldInterceptRequest", e2);
                Objects.toString(webResourceRequest.getUrl());
                return super/*android.taobao.windvane.extra.uc.w*/.shouldInterceptRequest(webView, webResourceRequest);
            }
        }
    }

    public PopLayerWebView(Context context) {
        super(context);
        this.v = false;
        this.w = false;
        this.y = true;
        this.loadingFinished = true;
        this.z = "None";
        this.redirect = false;
        this.A = false;
        this.B = 0L;
        this.D = new StringBuilder();
        applySafeAreaBottomInset();
    }

    public static void access$1400(PopLayerWebView popLayerWebView, ConsoleMessage consoleMessage, boolean z) {
        popLayerWebView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1455245878")) {
            iSurgeon.surgeon$dispatch("1455245878", new Object[]{popLayerWebView, consoleMessage, Boolean.valueOf(z)});
            return;
        }
        String str = consoleMessage.message() + "\n@source-" + consoleMessage.sourceId() + ":lineNumber-" + consoleMessage.lineNumber();
        if (ConsoleMessage.MessageLevel.ERROR == consoleMessage.messageLevel()) {
            StringBuilder sb = popLayerWebView.D;
            sb.append(str);
            sb.append("\n\n");
        }
        popLayerWebView.consoleLog(str, ConsoleLogger$Level.find(((Character) e40.a.a.get(consoleMessage.messageLevel())).charValue()));
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    private void setWebView(android.taobao.windvane.webview.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "588744501")) {
            iSurgeon.surgeon$dispatch("588744501", new Object[]{this, hVar});
            return;
        }
        if (hVar == this.mInnerView) {
            return;
        }
        hVar.loadUrl("javascript:(function () {Object.defineProperty(window,'_ua_popLayer',{value:" + android.taobao.windvane.extra.uc.i.b("\"PopLayer/", PopLayer.m().p(), "\"") + "});}());");
        LogUtil.d("PopLayerWebView", android.taobao.windvane.embed.a.c("setWebView, ua: ", hVar.getUserAgentString()), new Object[0]);
        InnerView innerview = this.mInnerView;
        if (innerview != 0) {
            removeView((View) innerview);
        }
        removeCloseButton();
        this.mInnerView = hVar;
        try {
            e40.a.a(getContext(), this);
        } catch (Throwable th) {
            l.b("PopLayerWebView_setWebView_initWebViewCompat", th);
            t30.f.h("PopLayerWebView.setWebView.initWebViewCompat.error", th);
        }
        try {
            if (this.y) {
                addView((View) hVar, new FrameLayout.LayoutParams(-1, -1));
            } else {
                t30.f.b("PopLayerWebView try add webview, WebView had destroyed, url:" + this.u);
            }
        } catch (Throwable th2) {
            l.b("PopLayerWebView_setWebView_addView", th2);
            t30.f.h("PopLayerWebView.addView error", th2);
        }
        t30.f.f("%s.setWebView.success", "PopLayerWebView");
    }

    @Override // com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView
    public void destroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1074296477")) {
            iSurgeon.surgeon$dispatch("-1074296477", new Object[]{this});
            return;
        }
        super.destroyView();
        if (Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId()) {
            k();
        } else {
            post(new a());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView
    public SpannableStringBuilder getInfo() {
        String str;
        StringBuilder sb = this.D;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1118860927")) {
            return (SpannableStringBuilder) iSurgeon.surgeon$dispatch("-1118860927", new Object[]{this});
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        try {
            BaseConfigItem baseConfigItemW = ((com.aliexpress.android.globalhouyi.trigger.k) getPopRequest()).w();
            if (sb.length() > 0) {
                a30.a.a(spannableStringBuilder, "JsError", sb.toString(), new ForegroundColorSpan(-65536));
            }
            a30.a.a(spannableStringBuilder, "UUID", baseConfigItemW.uuid, new e(baseConfigItemW));
            a30.a.a(spannableStringBuilder, "ViewObject", "PopLayerWebView@" + Integer.toHexString(hashCode()), null);
            a30.a.a(spannableStringBuilder, "LoadCostTimeMs", "0", null);
            a30.a.a(spannableStringBuilder, "PopTimes", f30.b.d().getPopCountsFor(baseConfigItemW.uuid, -1) + InitSecurityBridge.BLANK_STRING, null);
            FrequencyManager.FrequencyInfo frequencyInfo = com.aliexpress.android.globalhouyi.info.frequency.c.r().getFrequencyInfo(((com.aliexpress.android.globalhouyi.trigger.k) getPopRequest()).w());
            long jIntValue = (frequencyInfo == null || !frequencyInfo.popInfoMap.containsKey(Long.valueOf(frequencyInfo.curFIndex))) ? 0L : frequencyInfo.popInfoMap.get(Long.valueOf(frequencyInfo.curFIndex)).intValue();
            if (frequencyInfo != null) {
                str = "curIndex=" + frequencyInfo.curFIndex + ",curIndexPopTimes=" + jIntValue;
            } else {
                str = "null";
            }
            a30.a.a(spannableStringBuilder, "Frequency", str, null);
            if (getWebView() != null) {
                a30.a.a(spannableStringBuilder, "URL", getWebView().getUrl(), null);
            }
            a30.a.a(spannableStringBuilder, "Event", ((com.aliexpress.android.globalhouyi.trigger.k) getPopRequest()).y().toString(), null);
            return spannableStringBuilder;
        } catch (Throwable th) {
            l.b("DebugUtil_getInfo_error", th);
            a30.a.a(spannableStringBuilder, "Error", "getInfo Error.Message:" + th.getMessage(), null);
            return spannableStringBuilder;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView
    public String getNativeNotifyInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "163588834")) {
            return (String) iSurgeon.surgeon$dispatch("163588834", new Object[]{this});
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (getPopRequest() != 0) {
                BaseConfigItem baseConfigItemW = ((com.aliexpress.android.globalhouyi.trigger.k) getPopRequest()).w();
                jSONObject.put("uuid", baseConfigItemW.uuid);
                jSONObject.put("PopTimes", f30.b.d().getPopCountsFor(baseConfigItemW.uuid, -1) + InitSecurityBridge.BLANK_STRING);
                jSONObject.put("Event", ((com.aliexpress.android.globalhouyi.trigger.k) getPopRequest()).y().toString());
            }
        } catch (Throwable th) {
            l.b("getNativeNotifyInfo_error", th);
            t30.f.h("getNativeNotifyInfo.error.", th);
        }
        return jSONObject.toJSONString();
    }

    public android.taobao.windvane.webview.h getWebView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "610611989") ? (android.taobao.windvane.webview.h) iSurgeon.surgeon$dispatch("610611989", new Object[]{this}) : (android.taobao.windvane.webview.h) this.mInnerView;
    }

    public final android.taobao.windvane.webview.h j(Context context) {
        me.f gVar;
        oe.h fVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-160982193")) {
            return (android.taobao.windvane.webview.h) iSurgeon.surgeon$dispatch("-160982193", new Object[]{this, context});
        }
        if (TextUtils.isEmpty(this.u) || !this.u.contains("poplayer_force_use_native_webkit")) {
            WVUCWebView wVUCWebView = new WVUCWebView(context);
            ITrafficDIService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(ITrafficDIService.class);
            if (serviceInstance != null) {
                wVUCWebView.setUserAgentString(serviceInstance.getUA2(wVUCWebView));
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1717099532")) {
                gVar = (me.f) iSurgeon2.surgeon$dispatch("-1717099532", new Object[]{this, context});
            } else {
                gVar = c40.g.b() ? new g(context) : new me.f(context);
            }
            gVar.b = new b();
            wVUCWebView.setWebViewClient(gVar);
            wVUCWebView.setWebChromeClient(new d(new c(context)));
            t30.f.f("buildWebView, use default UCWebView", new Object[0]);
            return wVUCWebView;
        }
        t30.f.f("buildWebView, use native webkit. contains:poplayer_force_use_native_webkit", new Object[0]);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1725382738")) {
            return (android.taobao.windvane.webview.h) iSurgeon3.surgeon$dispatch("-1725382738", new Object[]{this, context});
        }
        WVWebView wVWebView = new WVWebView(context);
        ITrafficDIService serviceInstance2 = com.alibaba.droid.ripper.c.getServiceInstance(ITrafficDIService.class);
        if (serviceInstance2 != null) {
            wVWebView.setUserAgentString(serviceInstance2.getUA2(wVWebView));
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1125044679")) {
            fVar = (oe.h) iSurgeon4.surgeon$dispatch("-1125044679", new Object[]{this, context});
        } else {
            fVar = AEHouyiProcessor.H() ? new f(context) : new oe.h(context);
        }
        fVar.e = new j(this);
        wVWebView.setWebViewClient(fVar);
        wVWebView.setWebChromeClient(new oe.g(new k(context)));
        return wVWebView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-870964854")) {
            iSurgeon.surgeon$dispatch("-870964854", new Object[]{this});
            return;
        }
        try {
            InnerView innerview = this.mInnerView;
            if (innerview != 0) {
                ((android.taobao.windvane.webview.h) innerview).loadUrl("about:blank");
                InnerView innerview2 = this.mInnerView;
                if (innerview2 instanceof WVWebView) {
                    ((WVWebView) innerview2).setVisibility(8);
                    ((WVWebView) this.mInnerView).removeAllViews();
                } else if (innerview2 instanceof WVUCWebView) {
                    ((WVUCWebView) innerview2).setVisibility(8);
                    ((WVUCWebView) this.mInnerView).removeAllViews();
                }
                InnerView innerview3 = this.mInnerView;
                if ((innerview3 instanceof View) && ((View) innerview3).getParent() != null) {
                    ((ViewGroup) ((View) this.mInnerView).getParent()).removeView((View) this.mInnerView);
                }
                InnerView innerview4 = this.mInnerView;
                if (innerview4 instanceof WVWebView) {
                    ((WVWebView) innerview4).destroy();
                } else if (innerview4 instanceof WVUCWebView) {
                    WVUCWebView wVUCWebView = (WVUCWebView) innerview4;
                    IWebviewService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IWebviewService.class);
                    if (!(serviceInstance != null ? serviceInstance.notInvokeDestroyForSystemWebView() : false) || wVUCWebView.getCurrentViewCoreType() != 2) {
                        wVUCWebView.destroy();
                    }
                }
                this.mInnerView = null;
                destroy();
            }
            this.mPopRequest = null;
            t30.f.f("%s.destroyView.success", "PopLayerWebView");
            this.y = false;
        } catch (Throwable th) {
            try {
                l.b("PopLayerWebView_destroyView", th);
                th.printStackTrace();
                t30.f.h("PopLayerWebView.removeMeOnMainThread", th);
            } finally {
                this.y = false;
            }
        }
    }

    public final void l(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1452201975")) {
            iSurgeon.surgeon$dispatch("1452201975", new Object[]{this, str});
            return;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put("curUrl", PopLayer.m().b(PopLayer.m().r()));
        map2.put("curUri", PopLayer.m().s());
        map.put(PhotoPickerActivity.BIZ_CODE, "ShakePOP");
        map.put("sceneCode", str);
        map.put("params", JSON.toJSONString(map2));
        map.put("popTrackTag", "true");
        aj1.j.e("AEUGBizTriggerEvent", map);
    }

    public void loadUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "198963267")) {
            iSurgeon.surgeon$dispatch("198963267", new Object[]{this, str});
            return;
        }
        if (getWebView() == null || TextUtils.isEmpty(str)) {
            LogUtil.w("PopLayerWebView", "loadUrl, getWebView null or url empty, return", new Object[0]);
            return;
        }
        String strA = s.a(str);
        if (x.f(E)) {
            StringBuilder sbB = v.b(strA, "&activityUuid=");
            sbB.append(E);
            strA = sbB.toString();
        }
        LogUtil.d("PopLayerWebView", "loadUrl, url: %s, targetUrl: %s.", str, strA);
        try {
            getWebView().loadUrl(strA);
        } catch (Throwable th) {
            t30.f.h("loadUrl.error.", th);
            HashMap map = new HashMap();
            map.put("reason", th.getMessage());
            map.put("targetUrl", strA);
            b40.f.f(this.mPopRequest, "AEPLLoadFailed", map);
            l.b("PopLayerWebView_loadUrl", th);
        }
        try {
            HashMap map2 = new HashMap();
            map2.put("srcUrl", str);
            map2.put("targetUrl", strA);
            map2.put("deviceId", ne.a.c(com.aidc.immortal.a.a));
            map2.put("popTrackTag", "true");
            aj1.j.e("EVENT_POPLAYER_REQUEST", map2);
        } catch (Throwable th2) {
            l.b("PopLayerWebView_loadUrl_track", th2);
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.view.AEBasePopLayerView, com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView
    public void onActivityPaused(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1003909336")) {
            iSurgeon.surgeon$dispatch("-1003909336", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        try {
            super.onActivityPaused(z);
            t30.f.a("PopLayerWebView onActivityPaused, isFinishing: %s", Boolean.valueOf(z));
            WVWebView webView = getWebView();
            if (webView != null) {
                if (webView instanceof WVWebView) {
                    webView.onPause();
                } else if (webView instanceof WVUCWebView) {
                    ((WVUCWebView) webView).onPause();
                }
            }
        } catch (Throwable th) {
            l.b("PoplayerWebView_onActivityPaused", th);
            t30.f.h("H5 onActivityPaused error", th);
        }
    }

    @Override // com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView
    public void onActivityResumed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1515736775")) {
            iSurgeon.surgeon$dispatch("-1515736775", new Object[]{this});
            return;
        }
        try {
            super.onActivityResumed();
            t30.f.a("PopLayerWebView onActivityResumed", new Object[0]);
            WVWebView webView = getWebView();
            if (webView != null) {
                if (webView instanceof WVWebView) {
                    webView.onResume();
                } else if (webView instanceof WVUCWebView) {
                    ((WVUCWebView) webView).onResume();
                }
            }
        } catch (Throwable th) {
            l.b("PoplayerWebView_onActivityResumed", th);
            t30.f.h("H5 onActivityResumed error", th);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1419307591")) {
            iSurgeon.surgeon$dispatch("-1419307591", new Object[]{this, view});
        } else {
            close();
            b40.f.f(this.mPopRequest, TrackConst.EVENT_POPLAYER_CLOSE_CLICK, null);
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.view.AEBasePopLayerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "968819869")) {
            iSurgeon.surgeon$dispatch("968819869", new Object[]{this});
            return;
        }
        if (p30.d.b.a(E)) {
            i40.c.a.g();
        }
        super.onDetachedFromWindow();
        c40.h.h(com.aliexpress.android.globalhouyi.trigger.k.D(this.mPopRequest));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aliexpress.android.globalhouyiadapter.view.AEBasePopLayerView, com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView.a
    public void onPopLayerViewDisplayed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "824278373")) {
            iSurgeon.surgeon$dispatch("824278373", new Object[]{this});
            return;
        }
        super.onPopLayerViewDisplayed();
        c40.h.a((com.aliexpress.android.globalhouyi.trigger.k) this.mPopRequest, com.aliexpress.android.globalhouyi.trigger.k.D(this.mPopRequest));
        LogUtil.d("PopLayerWebView", "onPopLayerViewDisplayed, trackUuid: %s", E);
        this.A = true;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.B;
        HashMap map = new HashMap();
        map.put("time", String.valueOf(jCurrentTimeMillis));
        b40.f.f(this.mPopRequest, "AEPLRenderTime", map);
        b40.f.f(this.mPopRequest, "AEPLDisplay", null);
        if ("shake".equals(((com.aliexpress.android.globalhouyi.trigger.k) getPopRequest()).w().bizType)) {
            l("didDisplay");
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.view.AEBasePopLayerView, com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView.a
    public void onPopLayerViewRemoved() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "450110918")) {
            iSurgeon.surgeon$dispatch("450110918", new Object[]{this});
            return;
        }
        super.onPopLayerViewRemoved();
        LogUtil.d("PopLayerWebView", "onPopLayerViewRemoved, loadingFinished: %s, trackUuid: %s", Boolean.valueOf(this.loadingFinished), E);
        if (p30.d.b.a(E)) {
            i40.c.a.g();
        }
        if (this.A) {
            c40.h.h(com.aliexpress.android.globalhouyi.trigger.k.D(this.mPopRequest));
            return;
        }
        HashMap map = new HashMap();
        map.put("loadingStatus", this.z);
        map.put("survivalTime", String.valueOf(System.currentTimeMillis() - this.B));
        map.put("reason", "removed_before_display");
        b40.f.f(this.mPopRequest, "AEPLDontDisplay", map);
    }

    @Override // com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView
    public void onReceiveEvent(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "115130278")) {
            iSurgeon.surgeon$dispatch("115130278", new Object[]{this, str, str2});
        } else if (getWebView() != null) {
            getWebView().fireEvent(str, str2);
        }
    }

    @Override // com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView
    public void onViewAdded(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-750064958")) {
            iSurgeon.surgeon$dispatch("-750064958", new Object[]{this, context});
            return;
        }
        super.onViewAdded(context);
        this.B = System.currentTimeMillis();
        if (this.w) {
            return;
        }
        if (this.v) {
            loadUrl(this.x);
        } else {
            loadUrl(this.u);
        }
    }

    public void setHardwareAccleration(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1805448641")) {
            iSurgeon.surgeon$dispatch("-1805448641", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        View webView = getWebView();
        if (webView == null || z) {
            return;
        }
        webView.setLayerType(1, null);
    }

    @Override // com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView
    public void showCloseButton(boolean z) {
        ImageView imageView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-568963169")) {
            iSurgeon.surgeon$dispatch("-568963169", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        super.showCloseButton(z);
        if (!z || (imageView = this.mBtnClose) == null) {
            return;
        }
        imageView.setOnClickListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView
    public void init(Context context, com.aliexpress.android.globalhouyi.trigger.k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-63789368")) {
            iSurgeon.surgeon$dispatch("-63789368", new Object[]{this, context, kVar});
            return;
        }
        super.init(context, kVar);
        setPopRequest(kVar);
        b40.f.f(kVar, "AEPLShouldDisplay", null);
        if ("shake".equals(kVar.w().bizType)) {
            l("shouldDisplay");
        }
        String strD = com.aliexpress.android.globalhouyi.trigger.k.D(kVar);
        E = strD;
        c40.j.a.f(kVar, strD);
        try {
            BaseConfigItem baseConfigItemW = kVar.w();
            JSONObject object = JSON.parseObject(baseConfigItemW.params);
            setVisibility(4);
            this.u = Uri.decode(object.getString(DialogData.ActionBtn.ACTION_URL));
            try {
                if (object.containsKey("useSsr") && object.getBoolean("useSsr").booleanValue()) {
                    this.v = object.getBoolean("useSsr").booleanValue() && c40.g.c();
                    this.x = Uri.decode(object.getString("ssrUrl"));
                }
            } catch (Exception e2) {
                l.a("PopLayerWebView_init_useSsr", e2);
            }
            PopxCommonParamUtil.saveAsacAndLoginRefferAndExtParam(object);
            try {
                JSONObject jSONObject = object.getJSONObject(AHEWrapperView.DATA);
                this.C = jSONObject;
                if (jSONObject != null && jSONObject.containsKey("webType") && "adc".equals(this.C.getString("webType"))) {
                    this.w = true;
                    this.A = true;
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.B;
                    HashMap map = new HashMap();
                    map.put("time", String.valueOf(jCurrentTimeMillis));
                    b40.f.f(this.mPopRequest, "AEPLRenderTime", map);
                    b40.f.f(this.mPopRequest, "AEPLDisplay", null);
                    String string = this.C.getString("linkUrl");
                    if (x.f(string)) {
                        ((com.aliexpress.android.globalhouyi.trigger.k) getPopRequest()).n();
                        Nav.d(PopLayer.m().r()).z(string);
                        return;
                    }
                    return;
                }
            } catch (Exception e3) {
                l.a("PopLayerWebView_init_webType", e3);
            }
            setWebView(j(context));
            setHardwareAccleration(object.get("enableHardwareAcceleration") == null ? true : object.getBooleanValue("enableHardwareAcceleration"));
            setPenetrateAlpha((int) (baseConfigItemW.modalThreshold * 255.0d));
            String config = OrangeConfig.getInstance().getConfig("ae_android_pop_orange_config", "needShowNativeCloseUUID", InitSecurityBridge.BLANK_STRING);
            if (x.f(E) && x.f(config)) {
                if ("all".equals(config)) {
                    showCloseButton(true);
                    return;
                }
                for (String str : config.split(",")) {
                    if (E.contains(str.trim())) {
                        showCloseButton(true);
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            t30.f.h("PopLayerWebView init fail.", th);
            HashMap map2 = new HashMap();
            map2.put("reason", th.getMessage());
            b40.f.f(this.mPopRequest, "AEPLLoadFailed", map2);
            l.b("PopLayerWebView_init", th);
        }
    }
}
