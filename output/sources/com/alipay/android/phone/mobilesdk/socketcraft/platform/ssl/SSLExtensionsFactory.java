package com.alipay.android.phone.mobilesdk.socketcraft.platform.ssl;

import com.alipay.android.phone.mobilesdk.socketcraft.integrated.ssl.MPaaSSSLExtensions;
import com.alipay.android.phone.mobilesdk.socketcraft.platform.PlatformUtil;
import com.alipay.android.phone.mobilesdk.socketcraft.platform.logcat.SCLogCatUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SSLExtensionsFactory {
    private static final String MPAAS_SSL_EXTENSIONS_IMPL = "com.alipay.android.phone.mobilesdk.socketcraft.integrated.ssl.MPaaSSSLExtensions";
    private static final String TAG = "SSLExtensionsFactory";
    private static SSLExtensions sslExtensions;

    public static final SSLExtensions getInstance() {
        SSLExtensions sSLExtensions = sslExtensions;
        if (sSLExtensions != null) {
            return sSLExtensions;
        }
        synchronized (SSLExtensions.class) {
            try {
                if (PlatformUtil.isAndroidMPaaSPlatform()) {
                    try {
                        sslExtensions = (SSLExtensions) MPaaSSSLExtensions.class.newInstance();
                        SCLogCatUtil.info(TAG, "New instance ok, class: com.alipay.android.phone.mobilesdk.socketcraft.integrated.ssl.MPaaSSSLExtensions");
                    } catch (Throwable th2) {
                        SCLogCatUtil.warn(TAG, "New instance error, class: com.alipay.android.phone.mobilesdk.socketcraft.integrated.ssl.MPaaSSSLExtensions", th2);
                    }
                }
                if (sslExtensions == null) {
                    sslExtensions = new DefaultSSLExtensions();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return sslExtensions;
    }
}
