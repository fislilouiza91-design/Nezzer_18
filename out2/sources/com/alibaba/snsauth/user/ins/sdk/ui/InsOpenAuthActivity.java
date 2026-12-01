package com.alibaba.snsauth.user.ins.sdk.ui;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import anet.channel.session.h;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.alibaba.snsauth.user.ins.sdk.model.TokenInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import gm.c;
import km.d;
import tm.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class InsOpenAuthActivity extends Activity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int RESULT_CANCEL = 2;
    public static final int RESULT_ERROR = 1;
    public static final int RESULT_OK = 0;
    public String a;
    public WebView b;
    public ProgressBar c;
    public boolean forceShowEnglish = true;
    public final String d = c.a("instagramAuthKey");
    public final String e = c.a("instagramAuthSecret");
    public final String f = c.a("instagramRedirectUrl");

    public class a extends WebViewClient {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: com.alibaba.snsauth.user.ins.sdk.ui.InsOpenAuthActivity$a$a, reason: collision with other inner class name */
        public class C0013a implements lm.a<TokenInfo> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ Intent a;

            public C0013a(Intent intent) {
                this.a = intent;
            }

            @Override // lm.a
            public final void a(mm.a aVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1744593856")) {
                    iSurgeon.surgeon$dispatch("1744593856", new Object[]{this, aVar});
                    return;
                }
                InsOpenAuthActivity insOpenAuthActivity = InsOpenAuthActivity.this;
                int i = aVar.a;
                String str = aVar.b;
                Intent intent = this.a;
                InsOpenAuthActivity.access$500(insOpenAuthActivity, intent, i, str);
                insOpenAuthActivity.setResult(1, intent);
                insOpenAuthActivity.c.setVisibility(8);
                insOpenAuthActivity.finish();
            }

            public final void b(Object obj) {
                TokenInfo tokenInfo = (TokenInfo) obj;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1270528260")) {
                    iSurgeon.surgeon$dispatch("-1270528260", new Object[]{this, tokenInfo});
                    return;
                }
                if (tokenInfo.getAccess_token() == null || tokenInfo.getAccess_token().isEmpty()) {
                    return;
                }
                String access_token = tokenInfo.getAccess_token();
                Intent intent = this.a;
                intent.putExtra(InsAccessToken.ACCESS_TOKEN, access_token);
                if (tokenInfo.getUser() != null) {
                    jm.a.f(access_token, tokenInfo.getUser().getId());
                } else {
                    jm.a.f(access_token, null);
                }
                a aVar = a.this;
                InsOpenAuthActivity.this.setResult(0, intent);
                InsOpenAuthActivity insOpenAuthActivity = InsOpenAuthActivity.this;
                insOpenAuthActivity.c.setVisibility(8);
                insOpenAuthActivity.finish();
            }
        }

        public a() {
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1176526214")) {
                iSurgeon.surgeon$dispatch("-1176526214", new Object[]{this, webView, str});
            } else {
                InsOpenAuthActivity.this.c.setVisibility(8);
            }
        }

        @Override // android.webkit.WebViewClient
        public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1108550167")) {
                iSurgeon.surgeon$dispatch("1108550167", new Object[]{this, webView, str, bitmap});
            } else {
                super.onPageStarted(webView, str, bitmap);
            }
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedError(WebView webView, int i, String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1263315647")) {
                iSurgeon.surgeon$dispatch("1263315647", new Object[]{this, webView, Integer.valueOf(i), str, str2});
                return;
            }
            InsOpenAuthActivity insOpenAuthActivity = InsOpenAuthActivity.this;
            insOpenAuthActivity.c.setVisibility(8);
            Intent intent = new Intent();
            InsOpenAuthActivity.access$500(insOpenAuthActivity, intent, -101, str);
            insOpenAuthActivity.setResult(1, intent);
            insOpenAuthActivity.finish();
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-959157550")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-959157550", new Object[]{this, webView, str})).booleanValue();
            }
            InsOpenAuthActivity insOpenAuthActivity = InsOpenAuthActivity.this;
            if (!str.startsWith(insOpenAuthActivity.f)) {
                if (!str.startsWith("https://play.google.com/store/apps/details?")) {
                    return false;
                }
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.instagram.android"));
                intent.setPackage("com.android.vending");
                intent.addFlags(268435456);
                if (intent.resolveActivityInfo(insOpenAuthActivity.getPackageManager(), 65536) != null) {
                    insOpenAuthActivity.startActivity(intent);
                    return true;
                }
                Intent intent2 = new Intent("android.intent.action.VIEW");
                intent2.setData(Uri.parse("https://play.google.com/store/apps/details?id=com.instagram.android"));
                intent2.addFlags(268435456);
                insOpenAuthActivity.startActivity(intent2);
                return true;
            }
            Intent intent3 = new Intent();
            if (str.contains("code")) {
                String strB = str.split("=")[1];
                if (strB.endsWith("#_")) {
                    strB = h.b(2, 0, strB);
                }
                insOpenAuthActivity.c.setVisibility(0);
                km.c.b(insOpenAuthActivity.d, insOpenAuthActivity.e, insOpenAuthActivity.f, strB, new C0013a(intent3));
                return true;
            }
            if (str.contains("error")) {
                String[] strArrSplit = str.split("=");
                InsOpenAuthActivity.access$500(insOpenAuthActivity, intent3, -101, strArrSplit[strArrSplit.length - 1]);
                insOpenAuthActivity.setResult(1, intent3);
                insOpenAuthActivity.c.setVisibility(8);
                insOpenAuthActivity.finish();
            }
            return true;
        }
    }

    public static void access$500(InsOpenAuthActivity insOpenAuthActivity, Intent intent, int i, String str) {
        insOpenAuthActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1596577953")) {
            iSurgeon.surgeon$dispatch("-1596577953", new Object[]{insOpenAuthActivity, intent, Integer.valueOf(i), str});
        } else {
            intent.putExtra("error_code", i);
            intent.putExtra("error_msg", str);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1235327305")) {
            iSurgeon.surgeon$dispatch("1235327305", new Object[]{this});
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("error_code", -102);
        intent.putExtra("error_msg", "login is canceled");
        setResult(2, intent);
        try {
            super.onBackPressed();
        } catch (Exception e) {
            e.printStackTrace();
            b.c("ins_onBackPressed", e);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "999365098")) {
            iSurgeon.surgeon$dispatch("999365098", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setContentView(2131558501);
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("forceShowEnglish")) {
            this.forceShowEnglish = "true".equals(intent.getStringExtra("forceShowEnglish"));
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1086356835")) {
            iSurgeon2.surgeon$dispatch("1086356835", new Object[]{this});
        } else {
            ProgressBar progressBar = (ProgressBar) findViewById(2131364907);
            this.c = progressBar;
            progressBar.setVisibility(0);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "120513308")) {
            iSurgeon3.surgeon$dispatch("120513308", new Object[]{this});
            return;
        }
        WebView webView = (WebView) findViewById(2131368542);
        this.b = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.b.clearCache(true);
        this.b.setWebViewClient(new a());
        CookieSyncManager.createInstance(this);
        CookieManager.getInstance().removeAllCookie();
        boolean z = this.forceShowEnglish;
        String str = this.f;
        String str2 = this.d;
        if (z) {
            this.a = d.a(str2, str);
        } else {
            this.a = d.b(str2, str);
        }
        this.b.loadUrl(this.a);
    }
}
