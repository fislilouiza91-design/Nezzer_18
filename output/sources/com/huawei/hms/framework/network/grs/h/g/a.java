package com.huawei.hms.framework.network.grs.h.g;

import android.content.Context;
import bm1.c;
import bm1.e;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import com.huawei.hms.framework.network.grs.GrsApp;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HostnameVerifier f47172a = new cm1.a();

    public static HostnameVerifier a() {
        return f47172a;
    }

    public static SSLSocketFactory a(Context context) {
        try {
            return new c(new e(context.getAssets().open(GrsApp.getInstance().getBrand(MMYYInputEditText.Separator) + "grs_sp.bks")));
        } catch (IOException | KeyManagementException | NoSuchAlgorithmException e12) {
            throw new AssertionError(e12);
        }
    }
}
