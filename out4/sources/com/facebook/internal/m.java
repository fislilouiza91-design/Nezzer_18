package com.facebook.internal;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m extends WebDialog {
    public static final /* synthetic */ int o = 0;
    public boolean n;

    public static void g(m mVar) {
        super.cancel();
    }

    @Override // com.facebook.internal.WebDialog
    @NotNull
    public final Bundle c(@Nullable String str) {
        Uri uri = Uri.parse(str);
        p0 p0Var = p0.a;
        Bundle bundleF = p0.F(uri.getQuery());
        String string = bundleF.getString("bridge_args");
        bundleF.remove("bridge_args");
        if (!p0.A(string)) {
            try {
                bundleF.putBundle("com.facebook.platform.protocol.BRIDGE_ARGS", b.a(new JSONObject(string)));
            } catch (JSONException unused) {
                p0 p0Var2 = p0.a;
                com.facebook.p pVar = com.facebook.p.a;
            }
        }
        String string2 = bundleF.getString("method_results");
        bundleF.remove("method_results");
        if (!p0.A(string2)) {
            try {
                bundleF.putBundle("com.facebook.platform.protocol.RESULT_ARGS", b.a(new JSONObject(string2)));
            } catch (JSONException unused2) {
                p0 p0Var3 = p0.a;
                com.facebook.p pVar2 = com.facebook.p.a;
            }
        }
        bundleF.remove("version");
        bundleF.putInt("com.facebook.platform.protocol.PROTOCOL_VERSION", g0.l());
        return bundleF;
    }

    @Override // com.facebook.internal.WebDialog, android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        WebDialog$setUpWebView$1 webDialog$setUpWebView$1 = this.d;
        if (!this.k || this.i || webDialog$setUpWebView$1 == null || !webDialog$setUpWebView$1.isShown()) {
            super.cancel();
        } else {
            if (this.n) {
                return;
            }
            this.n = true;
            webDialog$setUpWebView$1.loadUrl(kotlin.jvm.internal.i.l("(function() {  var event = document.createEvent('Event');  event.initEvent('fbPlatformDialogMustClose',true,true);  document.dispatchEvent(event);})();", "javascript:"));
            new Handler(Looper.getMainLooper()).postDelayed(new com.aliexpress.android.aeflash.utils.g(this, 1), 1500L);
        }
    }
}
