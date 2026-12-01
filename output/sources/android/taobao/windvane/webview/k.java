package android.taobao.windvane.webview;

import android.annotation.TargetApi;
import android.taobao.windvane.jsbridge.WVJsBridge;
import android.taobao.windvane.util.log.ILog$LogLevelEnum;
import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import c1.o;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class k extends WebChromeClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WebChromeClient f1124a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WVWebView f1125b = null;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1126a;

        static {
            int[] iArr = new int[ConsoleMessage.MessageLevel.values().length];
            f1126a = iArr;
            try {
                iArr[ConsoleMessage.MessageLevel.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1126a[ConsoleMessage.MessageLevel.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1126a[ConsoleMessage.MessageLevel.WARNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1126a[ConsoleMessage.MessageLevel.LOG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1126a[ConsoleMessage.MessageLevel.TIP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        if (z0.d.c().d(2001).f75008a) {
            return true;
        }
        String strMessage = consoleMessage.message();
        if (!TextUtils.isEmpty(strMessage) && strMessage.startsWith("hybrid://")) {
            c1.n.a();
            if (this.f1125b != null) {
                WVJsBridge.getInstance().callMethod(this.f1125b, strMessage);
                return true;
            }
        }
        if (strMessage == null || !strMessage.startsWith("wvNativeCallback")) {
            if (c1.n.e()) {
                int i12 = a.f1126a[consoleMessage.messageLevel().ordinal()];
                if (i12 == 1) {
                    c1.n.b(consoleMessage.message(), consoleMessage.sourceId(), String.valueOf(consoleMessage.lineNumber()));
                } else if (i12 == 2) {
                    c1.n.c("onConsoleMessage: %s at %s: %s", consoleMessage.message(), consoleMessage.sourceId(), String.valueOf(consoleMessage.lineNumber()));
                } else if (i12 != 3) {
                    c1.n.b(consoleMessage.message(), consoleMessage.sourceId(), String.valueOf(consoleMessage.lineNumber()));
                } else {
                    c1.n.j("onConsoleMessage: %s at %s: %s", consoleMessage.message(), consoleMessage.sourceId(), String.valueOf(consoleMessage.lineNumber()));
                }
            }
            WebChromeClient webChromeClient = this.f1124a;
            return webChromeClient != null ? webChromeClient.onConsoleMessage(consoleMessage) : super.onConsoleMessage(consoleMessage);
        }
        String strSubstring = strMessage.substring(strMessage.indexOf(MMYYInputEditText.Separator) + 1);
        int iIndexOf = strSubstring.indexOf(MMYYInputEditText.Separator);
        String strSubstring2 = strSubstring.substring(0, iIndexOf);
        String strSubstring3 = strSubstring.substring(iIndexOf + 1);
        ValueCallback<String> valueCallback = o.f6263a.get(strSubstring2);
        if (valueCallback == null) {
            c1.n.g();
            return true;
        }
        valueCallback.onReceiveValue(strSubstring3);
        o.f6263a.remove(strSubstring2);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    @TargetApi(5)
    public final void onExceededDatabaseQuota(String str, String str2, long j12, long j13, long j14, WebStorage.QuotaUpdater quotaUpdater) {
        if (j13 < 20971520) {
            quotaUpdater.updateQuota(j13);
        } else {
            quotaUpdater.updateQuota(j12);
        }
    }

    @Override // android.webkit.WebChromeClient
    @TargetApi(5)
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        super.onGeolocationPermissionsShowPrompt(str, callback);
        callback.invoke(str, true, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        if (c1.n.e()) {
            Object[] objArr = {str2, str3, str};
            if (c1.n.e()) {
                d1.a aVar = c1.n.f6262b;
                ILog$LogLevelEnum.INFO.getLogLevel();
                aVar.getClass();
                if (c1.n.f6262b != null) {
                    c1.n.d("onJsPrompt: %s; defaultValue: %s; url: %s", objArr);
                }
            }
        }
        if ((webView instanceof h) && z0.d.c().e(2003, (h) webView, str, str2, str3, jsPromptResult).f75008a) {
            return true;
        }
        if (str3 != null && str3.equals("wv_hybrid:")) {
            WVJsBridge.getInstance().callMethod((WVWebView) webView, str2);
            jsPromptResult.confirm("");
            return true;
        }
        WebChromeClient webChromeClient = this.f1124a;
        if (webChromeClient != null) {
            return webChromeClient.onJsPrompt(webView, str, str2, str3, jsPromptResult);
        }
        return false;
    }
}
