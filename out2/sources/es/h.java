package es;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.taobao.windvane.webview.m;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.RequiresApi;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.middletier.fc.ui.IUIBridge;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.webview.impl.system.BaseSystemWebview;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h extends m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final as.h e;

    @NotNull
    public final BaseSystemWebview f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(@NotNull Context context, @NotNull as.h hVar, @NotNull BaseSystemWebview baseSystemWebview) {
        super(context);
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(hVar, "mDelegate");
        kotlin.jvm.internal.i.f(baseSystemWebview, "mWebView");
        this.e = hVar;
        this.f = baseSystemWebview;
    }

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
    public final void onLoadResource(@Nullable WebView webView, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1718416076")) {
            iSurgeon.surgeon$dispatch("1718416076", new Object[]{this, webView, str});
        } else {
            super/*android.webkit.WebViewClient*/.onLoadResource(webView, str);
            this.e.n(this.f, str);
        }
    }

    public final void onPageFinished(@NotNull WebView webView, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "189391583")) {
            iSurgeon.surgeon$dispatch("189391583", new Object[]{this, webView, str});
            return;
        }
        kotlin.jvm.internal.i.f(webView, "view");
        super.onPageFinished(webView, str);
        this.e.k(this.f, str);
    }

    public final void onPageStarted(@NotNull WebView webView, @Nullable String str, @Nullable Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1345600644")) {
            iSurgeon.surgeon$dispatch("-1345600644", new Object[]{this, webView, str, bitmap});
            return;
        }
        kotlin.jvm.internal.i.f(webView, "view");
        super.onPageStarted(webView, str, bitmap);
        this.e.f(this.f, str, bitmap);
    }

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
    @RequiresApi(IUIBridge.UI_INFO_23_FinishActivity)
    public final void onReceivedError(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest, @Nullable WebResourceError webResourceError) {
        int errorCode;
        String string;
        Uri url;
        String string2;
        CharSequence description;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "646619290")) {
            iSurgeon.surgeon$dispatch("646619290", new Object[]{this, webView, webResourceRequest, webResourceError});
            return;
        }
        super/*android.webkit.WebViewClient*/.onReceivedError(webView, webResourceRequest, webResourceError);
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
        this.e.l(this.f, errorCode, string, str);
        Result.constructor-impl(l.a);
    }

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
    public final void onReceivedHttpError(@Nullable WebView webView, @NotNull WebResourceRequest webResourceRequest, @NotNull WebResourceResponse webResourceResponse) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "113563557")) {
            iSurgeon.surgeon$dispatch("113563557", new Object[]{this, webView, webResourceRequest, webResourceResponse});
            return;
        }
        kotlin.jvm.internal.i.f(webResourceRequest, "webResourceRequest");
        kotlin.jvm.internal.i.f(webResourceResponse, "webResourceResponse");
        super/*android.webkit.WebViewClient*/.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        j.a aVar = j.a;
        this.e.g(this.f, aVar.b(webResourceRequest), aVar.c(webResourceResponse));
    }

    public final void onReceivedSslError(@Nullable WebView webView, @Nullable SslErrorHandler sslErrorHandler, @Nullable SslError sslError) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1568798711")) {
            iSurgeon.surgeon$dispatch("-1568798711", new Object[]{this, webView, sslErrorHandler, sslError});
        } else {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            this.e.p(this.f);
        }
    }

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
    public final boolean onRenderProcessGone(@Nullable WebView webView, @Nullable RenderProcessGoneDetail renderProcessGoneDetail) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1056463175")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1056463175", new Object[]{this, webView, renderProcessGoneDetail})).booleanValue();
        }
        this.e.h(this.f, (Build.VERSION.SDK_INT < 26 || renderProcessGoneDetail == null) ? null : Boolean.valueOf(renderProcessGoneDetail.didCrash()));
        if (!AdcConfigManager.a.e("enable_process_render_process", true)) {
            return super/*android.webkit.WebViewClient*/.onRenderProcessGone(webView, renderProcessGoneDetail);
        }
        try {
            com.aliexpress.adc.monitor.i.a.h(webView != null ? webView.getUrl() : null);
            Result.constructor-impl(l.a);
            return true;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return true;
        }
    }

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
    @Nullable
    public final WebResourceResponse shouldInterceptRequest(@Nullable WebView webView, @NotNull WebResourceRequest webResourceRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1699998435")) {
            return (WebResourceResponse) iSurgeon.surgeon$dispatch("-1699998435", new Object[]{this, webView, webResourceRequest});
        }
        kotlin.jvm.internal.i.f(webResourceRequest, "request");
        try {
            j.a aVar = j.a;
            as.f fVarJ = this.e.j(this.f, aVar.b(webResourceRequest));
            if (fVarJ != null) {
                return aVar.a(fVarJ);
            }
            Result.constructor-impl(l.a);
            return super/*android.webkit.WebViewClient*/.shouldInterceptRequest(webView, webResourceRequest);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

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
    public final boolean shouldOverrideKeyEvent(@Nullable WebView webView, @Nullable KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1894698725")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1894698725", new Object[]{this, webView, keyEvent})).booleanValue();
        }
        if (this.e.e(this.f, keyEvent)) {
            return true;
        }
        return super/*android.webkit.WebViewClient*/.shouldOverrideKeyEvent(webView, keyEvent);
    }

    public final boolean shouldOverrideUrlLoading(@Nullable WebView webView, @Nullable String str) {
        Context context;
        BaseSystemWebview baseSystemWebview = this.f;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-961990409")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-961990409", new Object[]{this, webView, str})).booleanValue();
        }
        com.aliexpress.adc.utils.d.s("SystemWebviewClient shouldOverrideUrlLoading, url=" + str);
        try {
            if (this.e.o(baseSystemWebview, str)) {
                com.aliexpress.adc.utils.d.s("SystemWebviewClient delegate intercept, url=" + str);
                return true;
            }
            if (webView == null || (context = webView.getContext()) == null) {
                context = ((m) this).a;
            }
            if (str == null || webView == null || context == null || !(webView instanceof android.taobao.windvane.webview.h)) {
                Result.constructor-impl(l.a);
                return super.shouldOverrideUrlLoading(webView, str);
            }
            lr.a aVarT = ir.c.a().t();
            if (aVarT == null) {
                com.aliexpress.adc.utils.d.s("SystemWebviewClient interceptor is null, url=".concat(str));
                return false;
            }
            boolean zB = aVarT.b(context, str, baseSystemWebview.getUrl(), baseSystemWebview.getWebviewMonitorInfo());
            com.aliexpress.adc.utils.d.s("SystemWebviewClient interceptor result=" + zB + ", url=" + str);
            return zB;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Nullable
    public final WebResourceResponse shouldInterceptRequest(@Nullable WebView webView, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "726606288")) {
            return (WebResourceResponse) iSurgeon.surgeon$dispatch("726606288", new Object[]{this, webView, str});
        }
        if (str == null || !TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return shouldInterceptRequest(webView, j.a.d(str));
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return null;
        }
    }
}
