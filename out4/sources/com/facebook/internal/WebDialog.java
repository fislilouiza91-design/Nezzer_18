package com.facebook.internal;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.net.http.SslError;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.autofill.AutofillManager;
import android.webkit.SslErrorHandler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.FragmentActivity;
import com.facebook.AccessToken;
import com.facebook.FacebookDialogException;
import com.facebook.FacebookException;
import com.facebook.FacebookGraphResponseException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.result.LoginTargetApp;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Pattern;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class WebDialog extends Dialog {
    public static volatile int m;

    @Nullable
    public String a;

    @NotNull
    public String b;

    @Nullable
    public b c;

    @Nullable
    public WebDialog$setUpWebView$1 d;

    @Nullable
    public ProgressDialog e;

    @Nullable
    public ImageView f;

    @Nullable
    public FrameLayout g;

    @Nullable
    public final c h;
    public boolean i;
    public boolean j;
    public boolean k;

    @Nullable
    public WindowManager.LayoutParams l;

    public final class a extends WebViewClient {
        public final /* synthetic */ WebDialog a;

        public a(WebDialog webDialog) {
            kotlin.jvm.internal.i.f(webDialog, "this$0");
            this.a = webDialog;
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(@NotNull WebView webView, @NotNull String str) {
            ProgressDialog progressDialog;
            kotlin.jvm.internal.i.f(webView, AKPopConfig.ATTACH_MODE_VIEW);
            kotlin.jvm.internal.i.f(str, "url");
            super.onPageFinished(webView, str);
            WebDialog webDialog = this.a;
            if (!webDialog.j && (progressDialog = webDialog.e) != null) {
                progressDialog.dismiss();
            }
            FrameLayout frameLayout = webDialog.g;
            if (frameLayout != null) {
                frameLayout.setBackgroundColor(0);
            }
            WebDialog$setUpWebView$1 webDialog$setUpWebView$1 = webDialog.d;
            if (webDialog$setUpWebView$1 != null) {
                webDialog$setUpWebView$1.setVisibility(0);
            }
            ImageView imageView = webDialog.f;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            webDialog.k = true;
        }

        @Override // android.webkit.WebViewClient
        public final void onPageStarted(@NotNull WebView webView, @NotNull String str, @Nullable Bitmap bitmap) {
            ProgressDialog progressDialog;
            kotlin.jvm.internal.i.f(webView, AKPopConfig.ATTACH_MODE_VIEW);
            kotlin.jvm.internal.i.f(str, "url");
            p0 p0Var = p0.a;
            kotlin.jvm.internal.i.l(str, "Webview loading URL: ");
            com.facebook.p pVar = com.facebook.p.a;
            super.onPageStarted(webView, str, bitmap);
            WebDialog webDialog = this.a;
            if (webDialog.j || (progressDialog = webDialog.e) == null) {
                return;
            }
            progressDialog.show();
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedError(@NotNull WebView webView, int i, @NotNull String str, @NotNull String str2) {
            kotlin.jvm.internal.i.f(webView, AKPopConfig.ATTACH_MODE_VIEW);
            kotlin.jvm.internal.i.f(str, "description");
            kotlin.jvm.internal.i.f(str2, "failingUrl");
            super.onReceivedError(webView, i, str, str2);
            this.a.e(new FacebookDialogException(str, i, str2));
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedSslError(@NotNull WebView webView, @NotNull SslErrorHandler sslErrorHandler, @NotNull SslError sslError) {
            kotlin.jvm.internal.i.f(webView, AKPopConfig.ATTACH_MODE_VIEW);
            kotlin.jvm.internal.i.f(sslErrorHandler, "handler");
            kotlin.jvm.internal.i.f(sslError, "error");
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            sslErrorHandler.cancel();
            this.a.e(new FacebookDialogException(null, -11, null));
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(@NotNull WebView webView, @NotNull String str) {
            int i;
            kotlin.jvm.internal.i.f(webView, AKPopConfig.ATTACH_MODE_VIEW);
            kotlin.jvm.internal.i.f(str, "url");
            p0 p0Var = p0.a;
            kotlin.jvm.internal.i.l(str, "Redirect URL: ");
            com.facebook.p pVar = com.facebook.p.a;
            Uri uri = Uri.parse(str);
            boolean z = uri.getPath() != null && Pattern.matches("^/(v\\d+\\.\\d+/)??dialog/.*", uri.getPath());
            WebDialog webDialog = this.a;
            if (!kotlin.text.t.t(str, webDialog.b, false)) {
                if (kotlin.text.t.t(str, "fbconnect://cancel", false)) {
                    webDialog.cancel();
                    return true;
                }
                if (!z && !kotlin.text.w.u(str, "touch", false)) {
                    try {
                        webDialog.getContext().startActivity(new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse(str)));
                        return true;
                    } catch (ActivityNotFoundException unused) {
                    }
                }
                return false;
            }
            Bundle bundleC = webDialog.c(str);
            String string = bundleC.getString("error");
            if (string == null) {
                string = bundleC.getString("error_type");
            }
            String string2 = bundleC.getString("error_msg");
            if (string2 == null) {
                string2 = bundleC.getString("error_message");
            }
            if (string2 == null) {
                string2 = bundleC.getString("error_description");
            }
            String string3 = bundleC.getString("error_code");
            if (string3 == null || p0.A(string3)) {
                i = -1;
            } else {
                try {
                    i = Integer.parseInt(string3);
                } catch (NumberFormatException unused2) {
                    i = -1;
                }
            }
            if (p0.A(string) && p0.A(string2) && i == -1) {
                b bVar = webDialog.c;
                if (bVar != null && !webDialog.i) {
                    webDialog.i = true;
                    bVar.a(bundleC, null);
                    webDialog.dismiss();
                }
            } else if ((string == null || !(string.equals("access_denied") || string.equals("OAuthAccessDeniedException"))) && i != 4201) {
                webDialog.e(new FacebookServiceException(new FacebookRequestError(i, string, string2), string2));
            } else {
                webDialog.cancel();
            }
            return true;
        }
    }

    public interface b {
        void a(@Nullable Bundle bundle, @Nullable FacebookException facebookException);
    }

    public final class c extends AsyncTask<Void, Void, String[]> {

        @NotNull
        public final String a;

        @NotNull
        public final Bundle b;

        @NotNull
        public Exception[] c;
        public final /* synthetic */ WebDialog d;

        public c(@NotNull WebDialog webDialog, @NotNull String str, Bundle bundle) {
            kotlin.jvm.internal.i.f(webDialog, "this$0");
            this.d = webDialog;
            this.a = str;
            this.b = bundle;
            this.c = new Exception[0];
        }

        /* JADX WARN: Type inference failed for: r10v1, types: [com.facebook.internal.t0] */
        @Nullable
        public final String[] a(@NotNull Void... voidArr) {
            if (!dh1.a.b(this)) {
                try {
                    if (!dh1.a.b(this)) {
                        try {
                            kotlin.jvm.internal.i.f(voidArr, "p0");
                            String[] stringArray = this.b.getStringArray("media");
                            if (stringArray != null) {
                                final String[] strArr = new String[stringArray.length];
                                this.c = new Exception[stringArray.length];
                                final CountDownLatch countDownLatch = new CountDownLatch(stringArray.length);
                                ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
                                AccessToken.INSTANCE.getClass();
                                AccessToken accessTokenD = AccessToken.Companion.d();
                                try {
                                    int length = stringArray.length - 1;
                                    if (length >= 0) {
                                        final int i = 0;
                                        while (true) {
                                            int i2 = i + 1;
                                            if (isCancelled()) {
                                                Iterator it = concurrentLinkedQueue.iterator();
                                                while (it.hasNext()) {
                                                    ((com.facebook.s) it.next()).cancel(true);
                                                }
                                                break;
                                            }
                                            Uri uri = Uri.parse(stringArray[i]);
                                            if (p0.B(uri)) {
                                                strArr[i] = uri.toString();
                                                countDownLatch.countDown();
                                            } else {
                                                ?? r10 = new GraphRequest.b() { // from class: com.facebook.internal.t0
                                                    @Override // com.facebook.GraphRequest.b
                                                    public final void a(GraphResponse graphResponse) {
                                                        int i3 = i;
                                                        String[] strArr2 = strArr;
                                                        WebDialog.c cVar = this;
                                                        kotlin.jvm.internal.i.f(cVar, "this$0");
                                                        CountDownLatch countDownLatch2 = countDownLatch;
                                                        try {
                                                            FacebookRequestError facebookRequestError = graphResponse.c;
                                                            String str = "Error staging photo.";
                                                            if (facebookRequestError != null) {
                                                                String errorMessage = facebookRequestError.getErrorMessage();
                                                                if (errorMessage != null) {
                                                                    str = errorMessage;
                                                                }
                                                                throw new FacebookGraphResponseException(graphResponse, str);
                                                            }
                                                            JSONObject jSONObject = graphResponse.b;
                                                            if (jSONObject == null) {
                                                                throw new FacebookException("Error staging photo.");
                                                            }
                                                            String strOptString = jSONObject.optString("uri");
                                                            if (strOptString == null) {
                                                                throw new FacebookException("Error staging photo.");
                                                            }
                                                            strArr2[i3] = strOptString;
                                                            countDownLatch2.countDown();
                                                        } catch (Exception e) {
                                                            cVar.c[i3] = e;
                                                        }
                                                    }
                                                };
                                                kotlin.jvm.internal.i.e(uri, "uri");
                                                concurrentLinkedQueue.add(ih1.h.e(accessTokenD, uri, r10).d());
                                            }
                                            if (i2 <= length) {
                                                i = i2;
                                            }
                                        }
                                    }
                                    countDownLatch.await();
                                    return strArr;
                                } catch (Exception unused) {
                                    Iterator it2 = concurrentLinkedQueue.iterator();
                                    while (it2.hasNext()) {
                                        ((com.facebook.s) it2.next()).cancel(true);
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            dh1.a.a(this, th);
                        }
                    }
                } catch (Throwable th2) {
                    dh1.a.a(this, th2);
                    return null;
                }
            }
            return null;
        }

        public final void b(@Nullable String[] strArr) {
            Bundle bundle = this.b;
            WebDialog webDialog = this.d;
            if (dh1.a.b(this)) {
                return;
            }
            try {
                if (dh1.a.b(this)) {
                    return;
                }
                try {
                    ProgressDialog progressDialog = webDialog.e;
                    if (progressDialog != null) {
                        progressDialog.dismiss();
                    }
                    Exception[] excArr = this.c;
                    int length = excArr.length;
                    int i = 0;
                    while (i < length) {
                        Exception exc = excArr[i];
                        i++;
                        if (exc != null) {
                            webDialog.e(exc);
                            return;
                        }
                    }
                    if (strArr == null) {
                        webDialog.e(new FacebookException("Failed to stage photos for web dialog"));
                        return;
                    }
                    List listA = kotlin.collections.l.a(strArr);
                    if (listA.contains(null)) {
                        webDialog.e(new FacebookException("Failed to stage photos for web dialog"));
                        return;
                    }
                    p0 p0Var = p0.a;
                    p0.G(bundle, new JSONArray((Collection) listA));
                    webDialog.a = p0.a(bundle, j0.a(), com.facebook.p.e() + "/dialog/" + this.a).toString();
                    ImageView imageView = webDialog.f;
                    if (imageView == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    webDialog.f((imageView.getDrawable().getIntrinsicWidth() / 2) + 1);
                } catch (Throwable th) {
                    dh1.a.a(this, th);
                }
            } catch (Throwable th2) {
                dh1.a.a(this, th2);
            }
        }

        @Override // android.os.AsyncTask
        public final /* bridge */ /* synthetic */ String[] doInBackground(Void[] voidArr) {
            if (!dh1.a.b(this)) {
                try {
                    if (!dh1.a.b(this)) {
                        try {
                            return a(voidArr);
                        } catch (Throwable th) {
                            dh1.a.a(this, th);
                            return null;
                        }
                    }
                } catch (Throwable th2) {
                    dh1.a.a(this, th2);
                    return null;
                }
            }
            return null;
        }

        @Override // android.os.AsyncTask
        public final /* bridge */ /* synthetic */ void onPostExecute(String[] strArr) {
            if (dh1.a.b(this)) {
                return;
            }
            try {
                if (dh1.a.b(this)) {
                    return;
                }
                try {
                    b(strArr);
                } catch (Throwable th) {
                    dh1.a.a(this, th);
                }
            } catch (Throwable th2) {
                dh1.a.a(this, th2);
            }
        }
    }

    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LoginTargetApp.valuesCustom().length];
            iArr[LoginTargetApp.INSTAGRAM.ordinal()] = 1;
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebDialog(FragmentActivity fragmentActivity, String str, Bundle bundle, LoginTargetApp loginTargetApp, b bVar) {
        Uri uriA;
        super(fragmentActivity, m);
        q0.g();
        this.b = "fbconnect://success";
        bundle = bundle == null ? new Bundle() : bundle;
        String str2 = p0.x(fragmentActivity) ? "fbconnect://chrome_os_success" : "fbconnect://success";
        this.b = str2;
        bundle.putString(CommonConstant.ReqAccessTokenParam.REDIRECT_URI, str2);
        bundle.putString("display", "touch");
        bundle.putString(CommonConstant.ReqAccessTokenParam.CLIENT_ID, com.facebook.p.b());
        bundle.putString("sdk", String.format(Locale.ROOT, "android-%s", Arrays.copyOf(new Object[]{"17.0.2"}, 1)));
        this.c = bVar;
        if (str.equals(FirebaseAnalytics.Event.SHARE) && bundle.containsKey("media")) {
            this.h = new c(this, str, bundle);
            return;
        }
        if (d.a[loginTargetApp.ordinal()] == 1) {
            uriA = p0.a(bundle, j0.b(), "oauth/authorize");
        } else {
            uriA = p0.a(bundle, j0.a(), com.facebook.p.e() + "/dialog/" + ((Object) str));
        }
        this.a = uriA.toString();
    }

    public static int a(int i, float f, int i2, int i3) {
        double d2;
        int i4 = (int) (i / f);
        if (i4 <= i2) {
            d2 = 1.0d;
        } else {
            d2 = i4 >= i3 ? 0.5d : ((((double) (i3 - i4)) / ((double) (i3 - i2))) * 0.5d) + 0.5d;
        }
        return (int) (((double) i) * d2);
    }

    @JvmStatic
    public static final void b(@Nullable FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return;
        }
        try {
            ApplicationInfo applicationInfo = fragmentActivity.getPackageManager().getApplicationInfo(fragmentActivity.getPackageName(), 128);
            if ((applicationInfo == null ? null : applicationInfo.metaData) != null && m == 0) {
                int i = applicationInfo.metaData.getInt("com.facebook.sdk.WebDialogTheme");
                if (i == 0) {
                    i = 2131953021;
                }
                m = i;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    @VisibleForTesting(otherwise = 4)
    @NotNull
    public Bundle c(@Nullable String str) {
        Uri uri = Uri.parse(str);
        p0 p0Var = p0.a;
        Bundle bundleF = p0.F(uri.getQuery());
        bundleF.putAll(p0.F(uri.getFragment()));
        return bundleF;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        if (this.c == null || this.i) {
            return;
        }
        e(new FacebookOperationCanceledException());
    }

    public final void d() {
        Object systemService = getContext().getSystemService(AKPopConfig.ATTACH_MODE_WINDOW);
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
        }
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        int i3 = i < i2 ? i : i2;
        if (i < i2) {
            i = i2;
        }
        int iMin = Math.min(a(i3, displayMetrics.density, 480, 800), displayMetrics.widthPixels);
        int iMin2 = Math.min(a(i, displayMetrics.density, 800, 1280), displayMetrics.heightPixels);
        Window window = getWindow();
        if (window == null) {
            return;
        }
        window.setLayout(iMin, iMin2);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        ProgressDialog progressDialog;
        WebDialog$setUpWebView$1 webDialog$setUpWebView$1 = this.d;
        if (webDialog$setUpWebView$1 != null) {
            webDialog$setUpWebView$1.stopLoading();
        }
        if (!this.j && (progressDialog = this.e) != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
        }
        super.dismiss();
    }

    public final void e(@Nullable Exception exc) {
        if (this.c == null || this.i) {
            return;
        }
        this.i = true;
        FacebookException facebookException = exc instanceof FacebookException ? (FacebookException) exc : new FacebookException(exc);
        b bVar = this.c;
        if (bVar != null) {
            bVar.a(null, facebookException);
        }
        dismiss();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [android.view.View, com.facebook.internal.WebDialog$setUpWebView$1] */
    @SuppressLint({"SetJavaScriptEnabled"})
    public final void f(int i) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        final Context context = getContext();
        ?? r2 = new WebView(context) { // from class: com.facebook.internal.WebDialog$setUpWebView$1
            @Override // android.webkit.WebView, android.view.View
            public void onWindowFocusChanged(boolean hasWindowFocus) {
                try {
                    super.onWindowFocusChanged(hasWindowFocus);
                } catch (NullPointerException unused) {
                }
            }
        };
        this.d = r2;
        r2.setVerticalScrollBarEnabled(false);
        WebDialog$setUpWebView$1 webDialog$setUpWebView$1 = this.d;
        if (webDialog$setUpWebView$1 != null) {
            webDialog$setUpWebView$1.setHorizontalScrollBarEnabled(false);
        }
        WebDialog$setUpWebView$1 webDialog$setUpWebView$2 = this.d;
        if (webDialog$setUpWebView$2 != null) {
            webDialog$setUpWebView$2.setWebViewClient(new a(this));
        }
        WebDialog$setUpWebView$1 webDialog$setUpWebView$3 = this.d;
        WebSettings settings = webDialog$setUpWebView$3 == null ? null : webDialog$setUpWebView$3.getSettings();
        if (settings != null) {
            settings.setJavaScriptEnabled(true);
        }
        WebDialog$setUpWebView$1 webDialog$setUpWebView$4 = this.d;
        if (webDialog$setUpWebView$4 != null) {
            String str = this.a;
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            webDialog$setUpWebView$4.loadUrl(str);
        }
        WebDialog$setUpWebView$1 webDialog$setUpWebView$5 = this.d;
        if (webDialog$setUpWebView$5 != null) {
            webDialog$setUpWebView$5.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
        WebDialog$setUpWebView$1 webDialog$setUpWebView$6 = this.d;
        if (webDialog$setUpWebView$6 != null) {
            webDialog$setUpWebView$6.setVisibility(4);
        }
        WebDialog$setUpWebView$1 webDialog$setUpWebView$7 = this.d;
        WebSettings settings2 = webDialog$setUpWebView$7 == null ? null : webDialog$setUpWebView$7.getSettings();
        if (settings2 != null) {
            settings2.setSavePassword(false);
        }
        WebDialog$setUpWebView$1 webDialog$setUpWebView$8 = this.d;
        WebSettings settings3 = webDialog$setUpWebView$8 != null ? webDialog$setUpWebView$8.getSettings() : null;
        if (settings3 != null) {
            settings3.setSaveFormData(false);
        }
        WebDialog$setUpWebView$1 webDialog$setUpWebView$9 = this.d;
        if (webDialog$setUpWebView$9 != null) {
            webDialog$setUpWebView$9.setFocusable(true);
        }
        WebDialog$setUpWebView$1 webDialog$setUpWebView$10 = this.d;
        if (webDialog$setUpWebView$10 != null) {
            webDialog$setUpWebView$10.setFocusableInTouchMode(true);
        }
        WebDialog$setUpWebView$1 webDialog$setUpWebView$11 = this.d;
        if (webDialog$setUpWebView$11 != null) {
            webDialog$setUpWebView$11.setOnTouchListener(new r0());
        }
        linearLayout.setPadding(i, i, i, i);
        linearLayout.addView(this.d);
        linearLayout.setBackgroundColor(-872415232);
        FrameLayout frameLayout = this.g;
        if (frameLayout == null) {
            return;
        }
        frameLayout.addView(linearLayout);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        AutofillManager autofillManagerA;
        WindowManager.LayoutParams layoutParams;
        WindowManager.LayoutParams attributes;
        this.j = false;
        p0 p0Var = p0.a;
        Context context = getContext();
        kotlin.jvm.internal.i.e(context, "context");
        if (Build.VERSION.SDK_INT >= 26 && (autofillManagerA = com.alibaba.wireless.security.open.middletier.fc.ui.a.a(m1.p0.a(context, l0.a()))) != null && autofillManagerA.isAutofillSupported() && c51.h.b(autofillManagerA) && (layoutParams = this.l) != null && layoutParams.token == null) {
            Activity ownerActivity = getOwnerActivity();
            Window window = ownerActivity == null ? null : ownerActivity.getWindow();
            layoutParams.token = (window == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
            WindowManager.LayoutParams layoutParams2 = this.l;
            kotlin.jvm.internal.i.l(layoutParams2 != null ? layoutParams2.token : null, "Set token on onAttachedToWindow(): ");
            com.facebook.p pVar = com.facebook.p.a;
        }
        super.onAttachedToWindow();
    }

    @Override // android.app.Dialog
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        ProgressDialog progressDialog = new ProgressDialog(getContext());
        this.e = progressDialog;
        progressDialog.requestWindowFeature(1);
        ProgressDialog progressDialog2 = this.e;
        if (progressDialog2 != null) {
            progressDialog2.setMessage(getContext().getString(2131887277));
        }
        ProgressDialog progressDialog3 = this.e;
        if (progressDialog3 != null) {
            progressDialog3.setCanceledOnTouchOutside(false);
        }
        ProgressDialog progressDialog4 = this.e;
        if (progressDialog4 != null) {
            progressDialog4.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.facebook.internal.s0
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    WebDialog webDialog = this.a;
                    kotlin.jvm.internal.i.f(webDialog, "this$0");
                    webDialog.cancel();
                }
            });
        }
        requestWindowFeature(1);
        this.g = new FrameLayout(getContext());
        d();
        Window window = getWindow();
        if (window != null) {
            window.setGravity(17);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(16);
        }
        ImageView imageView = new ImageView(getContext());
        this.f = imageView;
        imageView.setOnClickListener(new com.alibaba.global.payment.ui.widgets.s(this, 5));
        Drawable drawable = getContext().getResources().getDrawable(2131231587);
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
        ImageView imageView3 = this.f;
        if (imageView3 != null) {
            imageView3.setVisibility(4);
        }
        if (this.a != null) {
            ImageView imageView4 = this.f;
            if (imageView4 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            f((imageView4.getDrawable().getIntrinsicWidth() / 2) + 1);
        }
        FrameLayout frameLayout = this.g;
        if (frameLayout != null) {
            frameLayout.addView(this.f, new ViewGroup.LayoutParams(-2, -2));
        }
        FrameLayout frameLayout2 = this.g;
        if (frameLayout2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        setContentView(frameLayout2);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.j = true;
        super.onDetachedFromWindow();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, @NotNull KeyEvent keyEvent) {
        kotlin.jvm.internal.i.f(keyEvent, "event");
        if (i == 4) {
            WebDialog$setUpWebView$1 webDialog$setUpWebView$1 = this.d;
            if (webDialog$setUpWebView$1 != null && kotlin.jvm.internal.i.a(Boolean.valueOf(webDialog$setUpWebView$1.canGoBack()), Boolean.TRUE)) {
                WebDialog$setUpWebView$1 webDialog$setUpWebView$2 = this.d;
                if (webDialog$setUpWebView$2 == null) {
                    return true;
                }
                webDialog$setUpWebView$2.goBack();
                return true;
            }
            cancel();
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        c cVar = this.h;
        if (cVar != null) {
            if ((cVar == null ? null : cVar.getStatus()) == AsyncTask.Status.PENDING) {
                if (cVar != null) {
                    cVar.execute(new Void[0]);
                }
                ProgressDialog progressDialog = this.e;
                if (progressDialog == null) {
                    return;
                }
                progressDialog.show();
                return;
            }
        }
        d();
    }

    @Override // android.app.Dialog
    public final void onStop() {
        c cVar = this.h;
        if (cVar != null) {
            cVar.cancel(true);
            ProgressDialog progressDialog = this.e;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
        }
        super.onStop();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onWindowAttributesChanged(@NotNull WindowManager.LayoutParams layoutParams) {
        kotlin.jvm.internal.i.f(layoutParams, "params");
        if (layoutParams.token == null) {
            this.l = layoutParams;
        }
        super.onWindowAttributesChanged(layoutParams);
    }
}
