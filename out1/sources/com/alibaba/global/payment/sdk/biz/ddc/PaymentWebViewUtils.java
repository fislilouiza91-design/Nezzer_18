package com.alibaba.global.payment.sdk.biz.ddc;

import android.content.Context;
import android.net.Uri;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.RequiresApi;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONToken;
import com.alibaba.global.payment.sdk.util.p;
import com.alibaba.global.payment.sdk.util.v;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nPaymentWebViewUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentWebViewUtils.kt\ncom/alibaba/global/payment/sdk/biz/ddc/PaymentWebViewUtils\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,104:1\n215#2,2:105\n*S KotlinDebug\n*F\n+ 1 PaymentWebViewUtils.kt\ncom/alibaba/global/payment/sdk/biz/ddc/PaymentWebViewUtils\n*L\n62#1:105,2\n*E\n"})
public final class PaymentWebViewUtils {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final PaymentWebViewUtils f11038a = new PaymentWebViewUtils();

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/alibaba/global/payment/sdk/biz/ddc/PaymentWebViewUtils$CompatWebView;", "Landroid/webkit/WebView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", CodeInputView.EMPTY_TEXT, "mode", "Lkotlin/l;", "setOverScrollMode", "(I)V", "global-payment-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class CompatWebView extends WebView {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CompatWebView(@NotNull Context context) {
            super(context);
            i.f(context, "context");
        }

        @Override // android.webkit.WebView, android.view.View
        public void setOverScrollMode(int mode) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "196217248")) {
                iSurgeon.surgeon$dispatch("196217248", new Object[]{this, Integer.valueOf(mode)});
                return;
            }
            try {
                super.setOverScrollMode(mode);
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th2) {
                obj = Result.constructor-impl(g.a(th2));
            }
            if (Result.exceptionOrNull-impl(obj) != null) {
                p.e("PaymentWebView-setOverScrollMode-Error", null);
            }
        }
    }

    public static final class a extends WebViewClient {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(@Nullable WebView webView, @Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "700166067")) {
                iSurgeon.surgeon$dispatch("700166067", new Object[]{this, webView, str});
            } else {
                p.e("PaymentWebViewUtilsOnPageFinished", h0.b(new Pair("url", str)));
                super.onPageFinished(webView, str);
            }
        }

        @Override // android.webkit.WebViewClient
        @RequiresApi(JSONToken.SET)
        public final boolean shouldOverrideUrlLoading(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest) {
            Uri url;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-332440434")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-332440434", new Object[]{this, webView, webResourceRequest})).booleanValue();
            }
            p.e("PaymentWebViewUtilsUrlLoading", h0.b(new Pair("url", (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null) ? null : url.toString())));
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
    }

    @NotNull
    public final WebView a(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-63458686")) {
            return (WebView) iSurgeon.surgeon$dispatch("-63458686", new Object[]{this, context});
        }
        CompatWebView compatWebView = new CompatWebView(context);
        compatWebView.setWebChromeClient(new WebChromeClient());
        compatWebView.getSettings().setSavePassword(false);
        compatWebView.getSettings().setAllowFileAccess(true);
        compatWebView.getSettings().setSaveFormData(false);
        compatWebView.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        compatWebView.setVerticalScrollbarOverlay(true);
        compatWebView.getSettings().setDomStorageEnabled(true);
        compatWebView.getSettings().setCacheMode(-1);
        compatWebView.getSettings().setJavaScriptEnabled(true);
        compatWebView.setWebViewClient(new a());
        return compatWebView;
    }

    public final void b(@NotNull WebView webView, @NotNull String str, @NotNull String str2, @Nullable JSONObject jSONObject) {
        Map map;
        byte[] bytes;
        byte[] bArr;
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1759049717")) {
            iSurgeon.surgeon$dispatch("-1759049717", new Object[]{this, webView, str, str2, jSONObject});
            return;
        }
        if (!"POST".equals(str)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1427208538")) {
                str2 = (String) iSurgeon2.surgeon$dispatch("1427208538", new Object[]{this, str2, jSONObject});
            } else if (jSONObject != null && (map = (Map) JSON.parseObject(jSONObject.toJSONString(), new TypeReference<Map<String, ? extends String>>() { // from class: com.alibaba.global.payment.sdk.biz.ddc.PaymentWebViewUtils$toGetUrl$params$1
            }, new Feature[0])) != null) {
                for (Map.Entry entry : map.entrySet()) {
                    if (entry.getKey() != null && entry.getValue() != null) {
                        str2 = v.a(str2, (String) entry.getKey(), (String) entry.getValue());
                        i.e(str2, "addParam(finalUrl, entry.key, entry.value)");
                    }
                }
            }
            webView.loadUrl(str2);
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1322827196")) {
            bArr = (byte[]) iSurgeon3.surgeon$dispatch("1322827196", new Object[]{this, jSONObject});
        } else {
            if (jSONObject == null) {
                bytes = CodeInputView.EMPTY_TEXT.getBytes(d.b);
                i.e(bytes, "this as java.lang.String).getBytes(charset)");
            } else {
                StringBuilder sb2 = new StringBuilder();
                Map map2 = (Map) JSON.parseObject(jSONObject.toJSONString(), new TypeReference<Map<String, ? extends String>>() { // from class: com.alibaba.global.payment.sdk.biz.ddc.PaymentWebViewUtils$toPostData$params$1
                }, new Feature[0]);
                if (map2 != null) {
                    int size = map2.size();
                    for (Map.Entry entry2 : map2.entrySet()) {
                        String str3 = (String) entry2.getKey();
                        String strEncode = (String) entry2.getValue();
                        try {
                            strEncode = URLEncoder.encode(strEncode, "UTF-8");
                        } catch (Exception unused) {
                        }
                        sb2.append(str3);
                        sb2.append("=");
                        sb2.append(strEncode);
                        if (i10 < size - 1) {
                            sb2.append("&");
                        }
                        i10++;
                    }
                }
                String string = sb2.toString();
                i.e(string, "builder.toString()");
                Charset charsetDefaultCharset = Charset.defaultCharset();
                i.e(charsetDefaultCharset, "defaultCharset()");
                bytes = string.getBytes(charsetDefaultCharset);
                i.e(bytes, "this as java.lang.String).getBytes(charset)");
            }
            bArr = bytes;
        }
        webView.postUrl(str2, bArr);
    }
}
