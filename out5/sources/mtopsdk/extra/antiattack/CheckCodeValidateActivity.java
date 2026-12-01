package mtopsdk.extra.antiattack;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.taobao.windvane.extra.uc.WVUCWebView;
import android.taobao.windvane.extra.uc.w;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.aliexpress.service.utils.e;
import com.taobao.process.interaction.utils.MonitorContants;
import com.uc.webview.export.WebView;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CheckCodeValidateActivity extends Activity {
    WVUCWebView webView = null;
    String httpReferValue = "";

    public class a extends w {
        public a(CheckCodeValidateActivity checkCodeValidateActivity) {
            super(checkCodeValidateActivity);
        }

        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (!TextUtils.isEmpty(str)) {
                CheckCodeValidateActivity checkCodeValidateActivity = CheckCodeValidateActivity.this;
                if (str.equalsIgnoreCase(checkCodeValidateActivity.httpReferValue)) {
                    checkCodeValidateActivity.b("success");
                    checkCodeValidateActivity.finish();
                    return true;
                }
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    public final String a(String str) throws MalformedURLException {
        String query = new URL(str).getQuery();
        StringBuilder sb = new StringBuilder(32);
        if (TextUtils.isEmpty(query)) {
            sb.append(str);
            if (!str.endsWith("?")) {
                sb.append("?");
            }
            sb.append("tmd_nc=1");
            return sb.toString();
        }
        String str2 = null;
        for (String str3 : query.split("&")) {
            if (str3.startsWith("http_referer=")) {
                this.httpReferValue = str3.substring(13);
                str2 = str3;
            } else if (!str3.equalsIgnoreCase("native=1")) {
                sb.append(str3);
                sb.append("&");
            }
        }
        sb.append("tmd_nc=1");
        if (str2 != null) {
            sb.append("&");
            sb.append(str2);
        }
        return str.replace(query, sb.toString());
    }

    public final void b(String str) {
        e.c("sendResult: " + str, (Exception) null);
        Intent intent = new Intent("mtopsdk.extra.antiattack.result.notify.action");
        intent.setPackage(getApplicationContext().getPackageName());
        intent.putExtra("Result", str);
        sendBroadcast(intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        b("cancel");
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(1);
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
            setContentView(linearLayout);
            WVUCWebView wVUCWebView = new WVUCWebView(this);
            this.webView = wVUCWebView;
            linearLayout.addView((View) wVUCWebView, new ViewGroup.LayoutParams(-1, -1));
            this.webView.setWebViewClient(new a(this));
            String stringExtra = getIntent().getStringExtra("Location");
            e.c("origin load url. " + stringExtra, (Exception) null);
            String strA = a(stringExtra);
            e.c("load url. " + strA, (Exception) null);
            this.webView.loadUrl(strA);
        } catch (Exception e) {
            e.c("onCreate failed.", e);
            b(MonitorContants.IpcPhaseFail);
            finish();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        WVUCWebView wVUCWebView = this.webView;
        if (wVUCWebView != null) {
            try {
                wVUCWebView.setVisibility(8);
                this.webView.removeAllViews();
                this.webView.coreDestroy();
                this.webView = null;
            } catch (Exception e) {
                e.c("WVUCWebView onDestroy error.", e);
            }
        }
    }
}
