package es;

import android.annotation.SuppressLint;
import android.content.Context;
import android.taobao.windvane.extra.uc.v;
import android.text.TextUtils;
import android.webkit.WebSettings;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.webview.impl.system.BaseSystemWebview;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @NotNull
    public final BaseSystemWebview b;

    public c(@NotNull Context context, @NotNull BaseSystemWebview baseSystemWebview) {
        kotlin.jvm.internal.i.f(context, "context");
        this.a = context;
        this.b = baseSystemWebview;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1091240885")) {
            iSurgeon.surgeon$dispatch("-1091240885", new Object[]{this});
            return;
        }
        WebSettings settings = this.b.getSettings();
        kotlin.jvm.internal.i.e(settings, "webview.getSettings()");
        settings.setMixedContentMode(0);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(false);
        settings.setDatabasePath(this.a.getApplicationInfo().dataDir + "/localstorage");
        settings.setGeolocationEnabled(true);
        String str = y.a.a().c;
        String str2 = y.a.a().d;
        String userAgentString = settings.getUserAgentString();
        if (userAgentString != null) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                userAgentString = userAgentString + " AliApp(" + str + '/' + str2 + ')';
            }
            kotlin.jvm.internal.i.e(userAgentString, "ua");
            if (!w.u(userAgentString, "TTID/", false) && !TextUtils.isEmpty(y.a.a().a)) {
                StringBuilder sbB = v.b(userAgentString, " TTID/");
                sbB.append(y.a.a().a);
                userAgentString = sbB.toString();
            }
        }
        settings.setUserAgentString(userAgentString + " WindVane/8.5.0");
        settings.setCacheMode(-1);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setTextZoom(WebSettings.TextSize.NORMAL.ordinal());
    }
}
