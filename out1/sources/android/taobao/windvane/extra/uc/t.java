package android.taobao.windvane.extra.uc;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.taobao.windvane.jsbridge.WVJsBridge;
import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.ValueCallback;
import android.widget.EditText;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.uc.webview.export.GeolocationPermissions;
import com.uc.webview.export.JsPromptResult;
import com.uc.webview.export.JsResult;
import com.uc.webview.export.WebChromeClient;
import com.uc.webview.export.WebView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class t extends WebChromeClient {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f438e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f439f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WVUCWebView f441b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ValueCallback<Uri[]> f442c = null;

    public class a implements DialogInterface.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ JsPromptResult f443a;

        public a(JsPromptResult jsPromptResult) {
            this.f443a = jsPromptResult;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1625282352")) {
                iSurgeon.surgeon$dispatch("-1625282352", new Object[]{this, dialogInterface, Integer.valueOf(i10)});
            } else {
                this.f443a.confirm();
            }
        }
    }

    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f444a;

        static {
            int[] iArr = new int[ConsoleMessage.MessageLevel.values().length];
            f444a = iArr;
            try {
                iArr[ConsoleMessage.MessageLevel.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f444a[ConsoleMessage.MessageLevel.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f444a[ConsoleMessage.MessageLevel.WARNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f444a[ConsoleMessage.MessageLevel.LOG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f444a[ConsoleMessage.MessageLevel.TIP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1269263723")) {
                iSurgeon.surgeon$dispatch("-1269263723", new Object[]{this});
            } else {
                c1.n.a();
            }
        }
    }

    public class d implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ValueCallback f445a;

        public d(ValueCallback valueCallback) {
            this.f445a = valueCallback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1218249110")) {
                iSurgeon.surgeon$dispatch("1218249110", new Object[]{this});
            } else {
                c1.n.a();
                t.super.openFileChooser(this.f445a);
            }
        }
    }

    public class e implements DialogInterface.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ JsResult f447a;

        public e(JsResult jsResult) {
            this.f447a = jsResult;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "345221142")) {
                iSurgeon.surgeon$dispatch("345221142", new Object[]{this, dialogInterface, Integer.valueOf(i10)});
            } else {
                this.f447a.confirm();
            }
        }
    }

    public class f implements DialogInterface.OnCancelListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ JsResult f448a;

        public f(JsResult jsResult) {
            this.f448a = jsResult;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-631796136")) {
                iSurgeon.surgeon$dispatch("-631796136", new Object[]{this, dialogInterface});
            } else {
                this.f448a.cancel();
            }
        }
    }

    public class g implements DialogInterface.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ JsResult f449a;

        public g(JsResult jsResult) {
            this.f449a = jsResult;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-7867240")) {
                iSurgeon.surgeon$dispatch("-7867240", new Object[]{this, dialogInterface, Integer.valueOf(i10)});
            } else {
                this.f449a.cancel();
            }
        }
    }

    public class h implements DialogInterface.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ JsResult f450a;

        public h(JsResult jsResult) {
            this.f450a = jsResult;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1963072217")) {
                iSurgeon.surgeon$dispatch("1963072217", new Object[]{this, dialogInterface, Integer.valueOf(i10)});
            } else {
                this.f450a.confirm();
            }
        }
    }

    public class i implements DialogInterface.OnCancelListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ JsResult f451a;

        public i(JsResult jsResult) {
            this.f451a = jsResult;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "986054939")) {
                iSurgeon.surgeon$dispatch("986054939", new Object[]{this, dialogInterface});
            } else {
                this.f451a.cancel();
            }
        }
    }

    public class j implements DialogInterface.OnCancelListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ JsPromptResult f452a;

        public j(JsPromptResult jsPromptResult) {
            this.f452a = jsPromptResult;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1337972900")) {
                iSurgeon.surgeon$dispatch("-1337972900", new Object[]{this, dialogInterface});
            } else {
                this.f452a.cancel();
            }
        }
    }

    public class k implements DialogInterface.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ JsPromptResult f453a;

        public k(JsPromptResult jsPromptResult) {
            this.f453a = jsPromptResult;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-714044004")) {
                iSurgeon.surgeon$dispatch("-714044004", new Object[]{this, dialogInterface, Integer.valueOf(i10)});
            } else {
                this.f453a.cancel();
            }
        }
    }

    static {
        f437d = c1.e.b() ? "来自于：" : "From: ";
        f438e = c1.e.b() ? "确定" : "OK";
        f439f = c1.e.b() ? "取消" : "Cancel";
    }

    public t() {
    }

    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "528882656")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("528882656", new Object[]{this, consoleMessage})).booleanValue();
        }
        if (z0.d.c().d(2001).f17366a) {
            return true;
        }
        String strMessage = consoleMessage.message();
        if (strMessage != null) {
            if (!TextUtils.isEmpty(strMessage) && strMessage.startsWith("hybrid://")) {
                c1.n.a();
                if (this.f441b != null) {
                    WVJsBridge.getInstance().callMethod(this.f441b, strMessage);
                    return true;
                }
            }
            if (strMessage.startsWith("wvNativeCallback")) {
                String strSubstring = strMessage.substring(strMessage.indexOf("/") + 1);
                int iIndexOf = strSubstring.indexOf("/");
                String strSubstring2 = strSubstring.substring(0, iIndexOf);
                String strSubstring3 = strSubstring.substring(iIndexOf + 1);
                ValueCallback<String> valueCallback = c1.o.f4591a.get(strSubstring2);
                if (valueCallback == null) {
                    c1.n.g();
                    return true;
                }
                valueCallback.onReceiveValue(strSubstring3);
                c1.o.f4591a.remove(strSubstring2);
                return true;
            }
        }
        if (c1.n.e()) {
            int i10 = b.f444a[consoleMessage.messageLevel().ordinal()];
            if (i10 == 1) {
                c1.n.b(consoleMessage.message(), consoleMessage.sourceId(), String.valueOf(consoleMessage.lineNumber()));
            } else if (i10 == 2) {
                c1.n.c("onConsoleMessage: %s at %s: %s", consoleMessage.message(), consoleMessage.sourceId(), String.valueOf(consoleMessage.lineNumber()));
            } else if (i10 != 3) {
                c1.n.b(consoleMessage.message(), consoleMessage.sourceId(), String.valueOf(consoleMessage.lineNumber()));
            } else {
                c1.n.j("onConsoleMessage: %s at %s: %s", consoleMessage.message(), consoleMessage.sourceId(), String.valueOf(consoleMessage.lineNumber()));
            }
        }
        return super.onConsoleMessage(consoleMessage);
    }

    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2144541477")) {
            iSurgeon.surgeon$dispatch("2144541477", new Object[]{this, str, callback});
        } else {
            callback.invoke(str, true, false);
            super.onGeolocationPermissionsShowPrompt(str, callback);
        }
    }

    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2123057258")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2123057258", new Object[]{this, webView, str, str2, jsResult})).booleanValue();
        }
        if (webView.isDestroied()) {
            c1.n.g();
            return true;
        }
        Context context_getContext = ((WVUCWebView) webView)._getContext();
        if ((context_getContext instanceof Activity) && ((Activity) context_getContext).isFinishing()) {
            jsResult.confirm();
            return true;
        }
        try {
            AlertDialog.Builder builder = new AlertDialog.Builder(webView.getContext());
            builder.setTitle(f437d + Uri.parse(str).getHost()).setMessage(str2).setPositiveButton(f438e, new e(jsResult));
            builder.setOnCancelListener(new f(jsResult));
            AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.setCanceledOnTouchOutside(false);
            alertDialogCreate.show();
            return true;
        } catch (Throwable th2) {
            th2.getMessage();
            c1.n.g();
            jsResult.confirm();
            return true;
        }
    }

    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-669463474")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-669463474", new Object[]{this, webView, str, str2, jsResult})).booleanValue();
        }
        if (webView.isDestroied()) {
            c1.n.g();
            return true;
        }
        Context context_getContext = ((WVUCWebView) webView)._getContext();
        if ((context_getContext instanceof Activity) && ((Activity) context_getContext).isFinishing()) {
            jsResult.confirm();
            return true;
        }
        try {
            AlertDialog.Builder builder = new AlertDialog.Builder(webView.getContext());
            builder.setTitle(f437d + Uri.parse(str).getHost()).setMessage(str2).setPositiveButton(f438e, new h(jsResult)).setNeutralButton(f439f, new g(jsResult));
            builder.setOnCancelListener(new i(jsResult));
            AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.setCanceledOnTouchOutside(false);
            alertDialogCreate.show();
            return true;
        } catch (Throwable th2) {
            th2.getMessage();
            c1.n.g();
            jsResult.confirm();
            return true;
        }
    }

    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2113888956")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2113888956", new Object[]{this, webView, str, str2, str3, jsPromptResult})).booleanValue();
        }
        if (webView.isDestroied()) {
            c1.n.g();
            return true;
        }
        Context context_getContext = ((WVUCWebView) webView)._getContext();
        if ((context_getContext instanceof Activity) && ((Activity) context_getContext).isFinishing()) {
            jsPromptResult.confirm();
            return true;
        }
        if (str3 != null && str3.equals("wv_hybrid:")) {
            WVJsBridge.getInstance().callMethod((android.taobao.windvane.webview.h) webView, str2);
            jsPromptResult.confirm(CodeInputView.EMPTY_TEXT);
            return true;
        }
        try {
            EditText editText = new EditText(webView.getContext());
            editText.setText(str3);
            String host = Uri.parse(str).getHost();
            AlertDialog alertDialogCreate = new AlertDialog.Builder(webView.getContext()).setTitle(f437d + host).setView(editText).setMessage(str2).setPositiveButton(f438e, new a(jsPromptResult)).setNegativeButton(f439f, new k(jsPromptResult)).setOnCancelListener(new j(jsPromptResult)).create();
            alertDialogCreate.setCanceledOnTouchOutside(false);
            alertDialogCreate.show();
            return true;
        } catch (Throwable th2) {
            th2.getMessage();
            c1.n.g();
            jsPromptResult.confirm();
            return true;
        }
    }

    public void onReceivedTitle(WebView webView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1887053079")) {
            iSurgeon.surgeon$dispatch("-1887053079", new Object[]{this, webView, str});
        } else if (c1.p.a(str)) {
            c1.n.f();
        } else {
            super.onReceivedTitle(webView, str);
        }
    }

    public final boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "535610349")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("535610349", new Object[]{this, webView, valueCallback, fileChooserParams})).booleanValue();
        }
        c1.n.a();
        if (fileChooserParams != null && valueCallback != null) {
            this.f442c = valueCallback;
            try {
                ((Activity) ((WVUCWebView) webView)._getContext()).startActivityForResult(Intent.createChooser(fileChooserParams.createIntent(), "choose"), 15);
                return true;
            } catch (Throwable th2) {
                th2.getMessage();
                c1.n.g();
                th2.printStackTrace();
            }
        }
        return false;
    }

    public final void openFileChooser(ValueCallback<Uri> valueCallback) {
        String[] strArr;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "351877988")) {
            iSurgeon.surgeon$dispatch("351877988", new Object[]{this, valueCallback});
            return;
        }
        c1.n.a();
        Context context = this.f440a;
        if (context == null) {
            c1.n.g();
            return;
        }
        try {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 < 34 || !y.f.f16985a.I) {
                strArr = i10 >= 33 ? new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_AUDIO", "android.permission.CAMERA"} : new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.CAMERA"};
            } else {
                strArr = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_AUDIO", "android.permission.CAMERA"};
            }
            x0.b.a aVarA = x0.b.a(context, strArr);
            aVarA.f16844c = new d(valueCallback);
            aVarA.f16845d = new c();
            aVarA.a();
        } catch (Exception e10) {
            e10.getMessage();
            c1.n.g();
        }
    }

    public t(Context context) {
        this.f440a = context;
    }
}
