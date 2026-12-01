package fs;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.taobao.windvane.extra.uc.w;
import android.text.TextUtils;
import android.view.KeyEvent;
import as.h;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.utils.x;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.uc.webview.export.SslErrorHandler;
import com.uc.webview.export.WebResourceError;
import com.uc.webview.export.WebResourceRequest;
import com.uc.webview.export.WebResourceResponse;
import com.uc.webview.export.WebView;
import com.uc.webview.export.extension.RenderProcessGoneDetail;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nUCWebviewClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UCWebviewClient.kt\ncom/aliexpress/adc/webview/impl/uc/UCWebviewClient\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,221:1\n766#2:222\n857#2,2:223\n1747#2,3:225\n*S KotlinDebug\n*F\n+ 1 UCWebviewClient.kt\ncom/aliexpress/adc/webview/impl/uc/UCWebviewClient\n*L\n122#1:222\n122#1:223,2\n131#1:225,3\n*E\n"})
public final class g extends w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final h b;

    @NotNull
    public final as.g c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@NotNull Context context, @NotNull h hVar, @NotNull as.g gVar) {
        super(context);
        i.f(context, "context");
        i.f(hVar, "mDelegate");
        i.f(gVar, "mWebView");
        this.b = hVar;
        this.c = gVar;
    }

    public final void onLoadResource(@Nullable WebView webView, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1257857563")) {
            iSurgeon.surgeon$dispatch("-1257857563", new Object[]{this, webView, str});
        } else {
            super/*com.uc.webview.export.WebViewClient*/.onLoadResource(webView, str);
            this.b.n(this.c, str);
        }
    }

    public final void onPageFinished(@NotNull WebView webView, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-260963726")) {
            iSurgeon.surgeon$dispatch("-260963726", new Object[]{this, webView, str});
            return;
        }
        i.f(webView, "view");
        super.onPageFinished(webView, str);
        this.b.k(this.c, str);
    }

    public final void onPageStarted(@NotNull WebView webView, @Nullable String str, @Nullable Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1357799951")) {
            iSurgeon.surgeon$dispatch("1357799951", new Object[]{this, webView, str, bitmap});
            return;
        }
        i.f(webView, "view");
        super.onPageStarted(webView, str, bitmap);
        this.b.f(this.c, str, bitmap);
    }

    public final void onReceivedError(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest, @Nullable WebResourceError webResourceError) {
        int errorCode;
        String string;
        Uri url;
        String string2;
        CharSequence description;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "320171441")) {
            iSurgeon.surgeon$dispatch("320171441", new Object[]{this, webView, webResourceRequest, webResourceError});
            return;
        }
        super/*com.uc.webview.export.WebViewClient*/.onReceivedError(webView, webResourceRequest, webResourceError);
        if (webResourceError != null) {
            try {
                errorCode = webResourceError.getErrorCode();
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                return;
            }
        } else {
            errorCode = -1;
        }
        String str = InitSecurityBridge.BLANK_STRING;
        if (webResourceError == null || (description = webResourceError.getDescription()) == null || (string = description.toString()) == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        if (webResourceRequest != null && (url = webResourceRequest.getUrl()) != null && (string2 = url.toString()) != null) {
            str = string2;
        }
        this.b.l(this.c, errorCode, string, str);
        Result.constructor-impl(l.a);
    }

    public final void onReceivedHttpError(@Nullable WebView webView, @NotNull WebResourceRequest webResourceRequest, @NotNull WebResourceResponse webResourceResponse) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "947558014")) {
            iSurgeon.surgeon$dispatch("947558014", new Object[]{this, webView, webResourceRequest, webResourceResponse});
            return;
        }
        i.f(webResourceRequest, "webResourceRequest");
        i.f(webResourceResponse, "webResourceResponse");
        super/*com.uc.webview.export.WebViewClient*/.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        f.a aVar = f.a;
        this.b.g(this.c, aVar.c(webResourceRequest), aVar.d(webResourceResponse));
    }

    public final void onReceivedSslError(@Nullable WebView webView, @Nullable SslErrorHandler sslErrorHandler, @Nullable SslError sslError) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-405074737")) {
            iSurgeon.surgeon$dispatch("-405074737", new Object[]{this, webView, sslErrorHandler, sslError});
            return;
        }
        as.g gVar = this.c;
        if (gVar.isUCWeb()) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }
        this.b.p(gVar);
    }

    public final boolean onRenderProcessGone(@Nullable WebView webView, @Nullable RenderProcessGoneDetail renderProcessGoneDetail) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1717986755")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1717986755", new Object[]{this, webView, renderProcessGoneDetail})).booleanValue();
        }
        this.b.h(this.c, renderProcessGoneDetail != null ? Boolean.valueOf(renderProcessGoneDetail.didCrash()) : null);
        if (!AdcConfigManager.a.e("enable_process_render_process", true)) {
            return super.onRenderProcessGone(webView, renderProcessGoneDetail);
        }
        if (!super.onRenderProcessGone(webView, renderProcessGoneDetail)) {
            try {
                com.aliexpress.adc.monitor.i.a.h(webView != null ? webView.getUrl() : null);
                Result.constructor-impl(l.a);
                return true;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        return true;
    }

    @Nullable
    public final WebResourceResponse shouldInterceptRequest(@Nullable WebView webView, @NotNull WebResourceRequest webResourceRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-709169448")) {
            return (WebResourceResponse) iSurgeon.surgeon$dispatch("-709169448", new Object[]{this, webView, webResourceRequest});
        }
        i.f(webResourceRequest, "request");
        try {
            f.a aVar = f.a;
            as.f fVarJ = this.b.j(this.c, aVar.c(webResourceRequest));
            if (fVarJ != null) {
                return aVar.a(fVarJ);
            }
            Result.constructor-impl(l.a);
            return super.shouldInterceptRequest(webView, webResourceRequest);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final boolean shouldOverrideKeyEvent(@Nullable WebView webView, @Nullable KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "935552446")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("935552446", new Object[]{this, webView, keyEvent})).booleanValue();
        }
        if (this.b.e(this.c, keyEvent)) {
            return true;
        }
        return super/*com.uc.webview.export.WebViewClient*/.shouldOverrideKeyEvent(webView, keyEvent);
    }

    public final boolean shouldOverrideUrlLoading(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest) {
        Context context;
        boolean zBooleanValue;
        Context context2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-508972888")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-508972888", new Object[]{this, webView, webResourceRequest})).booleanValue();
        }
        if (webResourceRequest != null) {
            String string = webResourceRequest.getUrl().toString();
            i.e(string, "request.url.toString()");
            com.aliexpress.adc.utils.d.s("UCWebviewClient shouldOverrideUrlLoading, url=".concat(string));
            boolean zIsRedirect = webResourceRequest.isRedirect();
            as.g gVar = this.c;
            if (zIsRedirect) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1518251845")) {
                    zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1518251845", new Object[]{this, string})).booleanValue();
                } else {
                    try {
                        List<String> listJ = AdcConfigManager.a.j("redirect_white_list", EmptyList.INSTANCE);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listJ) {
                            if (!kotlin.text.w.E((String) obj)) {
                                arrayList.add(obj);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            Uri uriB = x.b(string);
                            String host = uriB.getHost();
                            String path = uriB.getPath();
                            if (TextUtils.isEmpty(host) || TextUtils.isEmpty(path)) {
                                Result.constructor-impl(l.a);
                            } else {
                                String str = host + path;
                                if (!arrayList.isEmpty()) {
                                    Iterator it = arrayList.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (t.t(str, (String) it.next(), false)) {
                                                zBooleanValue = true;
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            zBooleanValue = false;
                            break;
                        }
                        zBooleanValue = false;
                        break;
                    } catch (Throwable th) {
                        Result.constructor-impl(kotlin.g.a(th));
                    }
                }
                if (!zBooleanValue) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "1275434746")) {
                        return ((Boolean) iSurgeon3.surgeon$dispatch("1275434746", new Object[]{this, webView, string})).booleanValue();
                    }
                    if ((webView != null && (context2 = webView.getContext()) != null) || (context2 = (Context) ((w) this).mContext.get()) != null) {
                        lr.a aVarT = ir.c.a().t();
                        if (aVarT != null && aVarT.a(context2, string)) {
                            com.aliexpress.adc.utils.d.s("UCWebviewClient redirect nav to home, url=".concat(string));
                            return true;
                        }
                        try {
                            if (er.a.r(string)) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put(INoCaptchaComponent.errorCode, Integer.valueOf(SecExceptionCode.SEC_ERROR_DYN_ENC_GET_DATA_FILE_KEY_FAILED));
                                String url = gVar.getUrl();
                                if (!TextUtils.isEmpty(url)) {
                                    jSONObject.put("pageUrl", url);
                                }
                                EventCenter.b().d(EventBean.build(EventType.build("adc_page_error_event", 267390993), jSONObject));
                                com.aliexpress.adc.utils.d.s("UCWebviewClient redirect 404 intercept, url=" + string);
                                return true;
                            }
                            Result.constructor-impl(l.a);
                            com.aliexpress.adc.utils.d.s("UCWebviewClient redirect not intercept, url=".concat(string));
                        } catch (Throwable th2) {
                            Result.constructor-impl(kotlin.g.a(th2));
                        }
                    }
                    return false;
                }
                com.aliexpress.adc.utils.d.s("UCWebviewClient redirect hit white list, url=".concat(string));
            }
            try {
                if (this.b.o(gVar, string)) {
                    com.aliexpress.adc.utils.d.s("UCWebviewClient delegate intercept, url=" + string);
                    return true;
                }
                if (webView == null || (context = webView.getContext()) == null) {
                    context = (Context) ((w) this).mContext.get();
                }
                if (webView == null || context == null || !(webView instanceof android.taobao.windvane.webview.h)) {
                    Result.constructor-impl(l.a);
                    return super.shouldOverrideUrlLoading(webView, string);
                }
                lr.a aVarT2 = ir.c.a().t();
                if (aVarT2 != null) {
                    boolean zB = aVarT2.b(context, string, gVar.getUrl(), gVar.getWebviewMonitorInfo());
                    com.aliexpress.adc.utils.d.s("UCWebviewClient interceptor result=" + zB + ", url=" + string);
                    return zB;
                }
                com.aliexpress.adc.utils.d.s("UCWebviewClient interceptor is null, url=" + string);
            } catch (Throwable th3) {
                Result.constructor-impl(kotlin.g.a(th3));
            }
        }
        return false;
    }

    @Nullable
    public final WebResourceResponse shouldInterceptRequest(@Nullable WebView webView, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1879922798") ? (WebResourceResponse) iSurgeon.surgeon$dispatch("-1879922798", new Object[]{this, webView, str}) : shouldInterceptRequest(webView, new WebResourceRequest(NetType.GET, str, new TreeMap()));
    }
}
