package es;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import c1.n;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k implements android.taobao.windvane.webview.h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final WebView f52420a;

    public k(@NotNull WebView webView) {
        this.f52420a = webView;
    }

    @Override // android.taobao.windvane.webview.h
    @NotNull
    public final Context _getContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-608603250")) {
            return (Context) iSurgeon.surgeon$dispatch("-608603250", new Object[]{this});
        }
        Context context = this.f52420a.getContext();
        if (!(context instanceof MutableContextWrapper)) {
            kotlin.jvm.internal.i.e(context, "{\n            context\n        }");
            return context;
        }
        Context baseContext = ((MutableContextWrapper) context).getBaseContext();
        kotlin.jvm.internal.i.e(baseContext, "{\n            context.baseContext\n        }");
        return baseContext;
    }

    @Override // android.taobao.windvane.webview.h
    public final boolean _post(@Nullable Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1358615919")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1358615919", new Object[]{this, runnable})).booleanValue();
        }
        WebView webView = this.f52420a;
        if (webView.isAttachedToWindow() || Build.VERSION.SDK_INT >= 24) {
            return webView.post(runnable);
        }
        n.a();
        android.taobao.windvane.webview.h.f1115a0.add(runnable);
        return true;
    }

    @Override // android.taobao.windvane.webview.h
    public final void addJsObject(@Nullable String str, @Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "381937419")) {
            iSurgeon.surgeon$dispatch("381937419", new Object[]{this, str, obj});
        }
    }

    @Override // android.taobao.windvane.webview.h
    public final boolean back() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1241611801") ? ((Boolean) iSurgeon.surgeon$dispatch("1241611801", new Object[]{this})).booleanValue() : this.f52420a.canGoBack();
    }

    @Override // android.taobao.windvane.webview.h
    public final void clearCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-322896441")) {
            iSurgeon.surgeon$dispatch("-322896441", new Object[]{this});
        } else {
            this.f52420a.clearCache(true);
        }
    }

    @Override // android.taobao.windvane.webview.h
    public final void evaluateJavascript(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1340338112")) {
            iSurgeon.surgeon$dispatch("1340338112", new Object[]{this, str});
        } else if (str != null) {
            this.f52420a.evaluateJavascript(str, null);
        }
    }

    @Override // android.taobao.windvane.webview.h
    public final void fireEvent(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1346893186")) {
            iSurgeon.surgeon$dispatch("-1346893186", new Object[]{this, str, str2});
        }
    }

    @Override // android.taobao.windvane.webview.h
    @NotNull
    public final Context getContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1362973445")) {
            return (Context) iSurgeon.surgeon$dispatch("-1362973445", new Object[]{this});
        }
        Context context = this.f52420a.getContext();
        kotlin.jvm.internal.i.e(context, "mWebView.context");
        return context;
    }

    @Override // android.taobao.windvane.webview.h
    @NotNull
    public final String getDataOnActive() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1390451785") ? (String) iSurgeon.surgeon$dispatch("-1390451785", new Object[]{this}) : "";
    }

    @Override // android.taobao.windvane.webview.h
    @Nullable
    public final Object getJsObject(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1195024408")) {
            return iSurgeon.surgeon$dispatch("1195024408", new Object[]{this, str});
        }
        return null;
    }

    @Override // android.taobao.windvane.webview.h
    @Nullable
    public final String getUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1008778557") ? (String) iSurgeon.surgeon$dispatch("1008778557", new Object[]{this}) : this.f52420a.getUrl();
    }

    @Override // android.taobao.windvane.webview.h
    @NotNull
    public final String getUserAgentString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-787461127")) {
            return (String) iSurgeon.surgeon$dispatch("-787461127", new Object[]{this});
        }
        String userAgentString = this.f52420a.getSettings().getUserAgentString();
        kotlin.jvm.internal.i.e(userAgentString, "mWebView.settings.userAgentString");
        return userAgentString;
    }

    @Override // android.taobao.windvane.webview.h
    @NotNull
    public final View getView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-200110667") ? (View) iSurgeon.surgeon$dispatch("-200110667", new Object[]{this}) : this.f52420a;
    }

    @Override // android.taobao.windvane.webview.h
    public final void hideLoadingView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1109073809")) {
            iSurgeon.surgeon$dispatch("-1109073809", new Object[]{this});
        }
    }

    @Override // android.taobao.windvane.webview.h
    public final void loadUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "599953519")) {
            iSurgeon.surgeon$dispatch("599953519", new Object[]{this, str});
        } else {
            if (str == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.f52420a.loadUrl(str);
        }
    }

    @Override // android.taobao.windvane.webview.h
    public final void setDataOnActive(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "243548679")) {
            iSurgeon.surgeon$dispatch("243548679", new Object[]{this, null});
        }
    }

    @Override // android.taobao.windvane.webview.h
    public final void setUserAgentString(@Nullable String str) {
        throw null;
    }

    @Override // android.taobao.windvane.webview.h
    public final void showLoadingView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-500057366")) {
            iSurgeon.surgeon$dispatch("-500057366", new Object[]{this});
        }
    }

    @Override // android.taobao.windvane.webview.h
    public final void evaluateJavascript(@Nullable String str, @Nullable ValueCallback<String> valueCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1100298362")) {
            iSurgeon.surgeon$dispatch("-1100298362", new Object[]{this, str, valueCallback});
        } else if (str != null) {
            this.f52420a.evaluateJavascript(str, valueCallback);
        }
    }
}
