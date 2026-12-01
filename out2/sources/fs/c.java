package fs;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.Bitmap;
import android.net.Uri;
import android.taobao.windvane.extra.uc.t;
import android.webkit.ConsoleMessage;
import android.webkit.PermissionRequest;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.uc.webview.export.JsPromptResult;
import com.uc.webview.export.WebView;
import dh0.c0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends t {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final as.d g;

    @NotNull
    public final as.g h;

    public static final class a extends PermissionRequest {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ com.uc.webview.export.PermissionRequest a;

        public a(com.uc.webview.export.PermissionRequest permissionRequest) {
            this.a = permissionRequest;
        }

        @Override // android.webkit.PermissionRequest
        public final void deny() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1726364983")) {
                iSurgeon.surgeon$dispatch("1726364983", new Object[]{this});
                return;
            }
            com.uc.webview.export.PermissionRequest permissionRequest = this.a;
            if (permissionRequest != null) {
                permissionRequest.deny();
            }
        }

        @Override // android.webkit.PermissionRequest
        @Nullable
        public final Uri getOrigin() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1778125954")) {
                return (Uri) iSurgeon.surgeon$dispatch("1778125954", new Object[]{this});
            }
            com.uc.webview.export.PermissionRequest permissionRequest = this.a;
            if (permissionRequest != null) {
                return permissionRequest.getOrigin();
            }
            return null;
        }

        @Override // android.webkit.PermissionRequest
        @Nullable
        public final String[] getResources() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-611402301")) {
                return (String[]) iSurgeon.surgeon$dispatch("-611402301", new Object[]{this});
            }
            com.uc.webview.export.PermissionRequest permissionRequest = this.a;
            if (permissionRequest != null) {
                return permissionRequest.getResources();
            }
            return null;
        }

        @Override // android.webkit.PermissionRequest
        public final void grant(@Nullable String[] strArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-891830284")) {
                iSurgeon.surgeon$dispatch("-891830284", new Object[]{this, strArr});
                return;
            }
            com.uc.webview.export.PermissionRequest permissionRequest = this.a;
            if (permissionRequest != null) {
                permissionRequest.grant(strArr);
            }
        }
    }

    public c(@Nullable as.d dVar, @NotNull as.g gVar) {
        i.f(gVar, "mDelegateWebview");
        this.g = dVar;
        this.h = gVar;
    }

    public final boolean onConsoleMessage(@Nullable ConsoleMessage consoleMessage) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1676424074")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1676424074", new Object[]{this, consoleMessage})).booleanValue();
        }
        if (consoleMessage == null) {
            return false;
        }
        as.d dVar = this.g;
        if (i.a(dVar != null ? Boolean.valueOf(dVar.d(consoleMessage)) : null, Boolean.TRUE)) {
            return true;
        }
        return super.onConsoleMessage(consoleMessage);
    }

    public final boolean onJsPrompt(@Nullable WebView webView, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable JsPromptResult jsPromptResult) {
        Context context;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "774170990")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("774170990", new Object[]{this, webView, str, str2, str3, jsPromptResult})).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1023352222")) {
            context = (Context) iSurgeon2.surgeon$dispatch("1023352222", new Object[]{this, webView});
        } else {
            context = webView != null ? webView.getContext() : null;
            if (context instanceof MutableContextWrapper) {
                context = ((MutableContextWrapper) context).getBaseContext();
            }
        }
        if (!(context instanceof Activity)) {
            return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
        }
        if (c0.o(c0.b(webView), str, str2, str3, jsPromptResult, (Activity) context)) {
            return true;
        }
        return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
    }

    public final void onPermissionRequest(@Nullable com.uc.webview.export.PermissionRequest permissionRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "485355063")) {
            iSurgeon.surgeon$dispatch("485355063", new Object[]{this, permissionRequest});
            return;
        }
        as.d dVar = this.g;
        if (dVar != null) {
            dVar.b(new a(permissionRequest));
        } else {
            super/*com.uc.webview.export.WebChromeClient*/.onPermissionRequest(permissionRequest);
        }
    }

    public final void onProgressChanged(@Nullable WebView webView, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1073152738")) {
            iSurgeon.surgeon$dispatch("-1073152738", new Object[]{this, webView, Integer.valueOf(i)});
            return;
        }
        super/*com.uc.webview.export.WebChromeClient*/.onProgressChanged(webView, i);
        as.d dVar = this.g;
        if (dVar != null) {
            dVar.m(this.h, i);
        }
    }

    public final void onReceivedIcon(@Nullable WebView webView, @Nullable Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-662206392")) {
            iSurgeon.surgeon$dispatch("-662206392", new Object[]{this, webView, bitmap});
            return;
        }
        super/*com.uc.webview.export.WebChromeClient*/.onReceivedIcon(webView, bitmap);
        as.d dVar = this.g;
        if (dVar != null) {
            dVar.c(this.h, bitmap);
        }
    }

    public final void onReceivedTitle(@Nullable WebView webView, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2012164993")) {
            iSurgeon.surgeon$dispatch("-2012164993", new Object[]{this, webView, str});
            return;
        }
        super.onReceivedTitle(webView, str);
        as.d dVar = this.g;
        if (dVar != null) {
            dVar.a(this.h, str);
        }
    }
}
