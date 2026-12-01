package tp;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.taobao.windvane.extra.uc.w;
import android.taobao.windvane.webview.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.error.ADCError;
import com.aliexpress.adc.bridge.error.ADCErrorType;
import com.aliexpress.adc.offlineresource.ResourceCacheInterceptor;
import com.aliexpress.adc.sdk.monitor.ErrorCode;
import com.aliexpress.adc.utils.d;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.uc.webview.export.SslErrorHandler;
import com.uc.webview.export.WebResourceError;
import com.uc.webview.export.WebResourceRequest;
import com.uc.webview.export.WebResourceResponse;
import com.uc.webview.export.WebView;
import cs.c;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final bs.a b;

    @NotNull
    public final e c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull bs.a aVar, @NotNull AEApp aEApp) {
        super(aEApp);
        i.f(aEApp, "context");
        this.b = aVar;
        this.c = f.b(new kv1.a<c>() { // from class: com.aliexpress.adc.adapter.prerender.opt.PreRenderWebViewClient$mInterceptor$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final c m4invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-382397912") ? (c) iSurgeon.surgeon$dispatch("-382397912", new Object[]{this}) : new c(new ResourceCacheInterceptor());
            }
        });
    }

    public final void onLoadResource(@Nullable WebView webView, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1686314698")) {
            iSurgeon.surgeon$dispatch("1686314698", new Object[]{this, webView, str});
        } else {
            super/*com.uc.webview.export.WebViewClient*/.onLoadResource(webView, str);
        }
    }

    public final void onPageFinished(@NotNull WebView webView, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1611758761")) {
            iSurgeon.surgeon$dispatch("-1611758761", new Object[]{this, webView, str});
        } else {
            i.f(webView, "view");
            super.onPageFinished(webView, str);
        }
    }

    public final void onPageStarted(@NotNull WebView webView, @Nullable String str, @Nullable Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1306541068")) {
            iSurgeon.surgeon$dispatch("-1306541068", new Object[]{this, webView, str, bitmap});
        } else {
            i.f(webView, "view");
            super.onPageStarted(webView, str, bitmap);
        }
    }

    public final void onReceivedError(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest, @Nullable WebResourceError webResourceError) {
        int errorCode;
        String string;
        Uri url;
        String string2;
        CharSequence description;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-206720660")) {
            iSurgeon.surgeon$dispatch("-206720660", new Object[]{this, webView, webResourceRequest, webResourceError});
            return;
        }
        super/*com.uc.webview.export.WebViewClient*/.onReceivedError(webView, webResourceRequest, webResourceError);
        if (webResourceError != null) {
            try {
                errorCode = webResourceError.getErrorCode();
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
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
        ADCError aDCError = new ADCError(ADCErrorType.WEBVIEW_LOAD_ERROR, "onReceivedError:" + string + ';' + str, ErrorCode.ERROR_JS_LOAD.getCode());
        aDCError.subCode = errorCode;
        if (webView instanceof bs.b) {
            ((bs.b) webView).getPreRenderInfo().b(aDCError);
        }
        Result.constructor-impl(l.a);
    }

    public final void onReceivedHttpError(@Nullable WebView webView, @NotNull WebResourceRequest webResourceRequest, @NotNull WebResourceResponse webResourceResponse) {
        bs.c preRenderInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-853755293")) {
            iSurgeon.surgeon$dispatch("-853755293", new Object[]{this, webView, webResourceRequest, webResourceResponse});
            return;
        }
        i.f(webResourceRequest, "webResourceRequest");
        i.f(webResourceResponse, "webResourceResponse");
        super/*com.uc.webview.export.WebViewClient*/.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        try {
            np.a.C0169a c0169a = np.a.a;
            as.e eVarA = c0169a.a(webResourceRequest);
            as.f fVarB = c0169a.b(webResourceResponse);
            ADCError aDCError = new ADCError(ADCErrorType.WEBVIEW_LOAD_ERROR, "onReceivedHttpError:" + eVarA.getUrl(), ErrorCode.ERROR_JS_LOAD.getCode());
            aDCError.subCode = fVarB.getStatusCode();
            l lVar = null;
            bs.b bVar = webView instanceof bs.b ? (bs.b) webView : null;
            if (bVar != null && (preRenderInfo = bVar.getPreRenderInfo()) != null) {
                preRenderInfo.b(aDCError);
                lVar = l.a;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void onReceivedSslError(@Nullable WebView webView, @Nullable SslErrorHandler sslErrorHandler, @Nullable SslError sslError) {
        bs.c preRenderInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1080535756")) {
            iSurgeon.surgeon$dispatch("-1080535756", new Object[]{this, webView, sslErrorHandler, sslError});
            return;
        }
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        try {
            ADCError aDCError = new ADCError(ADCErrorType.WEBVIEW_LOAD_ERROR, "onReceivedSslError", ErrorCode.ERROR_JS_LOAD.getCode());
            aDCError.subCode = 0;
            l lVar = null;
            bs.b bVar = webView instanceof bs.b ? (bs.b) webView : null;
            if (bVar != null && (preRenderInfo = bVar.getPreRenderInfo()) != null) {
                preRenderInfo.b(aDCError);
                lVar = l.a;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @Nullable
    public final WebResourceResponse shouldInterceptRequest(@Nullable WebView webView, @NotNull WebResourceRequest webResourceRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-899437187")) {
            return (WebResourceResponse) iSurgeon.surgeon$dispatch("-899437187", new Object[]{this, webView, webResourceRequest});
        }
        i.f(webResourceRequest, "request");
        fs.f.a aVar = fs.f.a;
        as.e eVarC = aVar.c(webResourceRequest);
        ISurgeon iSurgeon2 = $surgeonFlag;
        as.f fVarB = (InstrumentAPI.support(iSurgeon2, "680653726") ? (c) iSurgeon2.surgeon$dispatch("680653726", new Object[]{this}) : (c) this.c.getValue()).b(this.b, eVarC);
        if (fVarB != null) {
            return aVar.a(fVarB);
        }
        return null;
    }

    public final boolean shouldOverrideUrlLoading(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest) {
        Context context;
        bs.a aVar = this.b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "300529741")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("300529741", new Object[]{this, webView, webResourceRequest})).booleanValue();
        }
        if (webResourceRequest == null) {
            return false;
        }
        try {
            String string = webResourceRequest.getUrl().toString();
            i.e(string, "request.url.toString()");
            if (webResourceRequest.isRedirect()) {
                d.s("PreRenderWebViewClient redirect skip, url=".concat(string));
                return false;
            }
            if (webView == null || (context = webView.getContext()) == null) {
                context = (Context) ((w) this).mContext.get();
            }
            if (webView == null || context == null || !(webView instanceof h)) {
                Result.constructor-impl(l.a);
                return super/*com.uc.webview.export.WebViewClient*/.shouldOverrideUrlLoading(webView, webResourceRequest);
            }
            lr.a aVarT = ir.c.a().t();
            if (aVarT != null) {
                return aVarT.b(context, string, aVar.getUrl(), aVar.getWebviewMonitorInfo());
            }
            d.s("PreRenderWebViewClient interceptor is null, url=".concat(string));
            return false;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
