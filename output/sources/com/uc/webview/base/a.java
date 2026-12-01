package com.uc.webview.base;

import android.text.TextUtils;
import com.taobao.zcache.global.ZCacheGlobal;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f49152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f49153c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public File f49154d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f49155e = null;

    public a(String str, String str2) {
        this.f49151a = str;
        this.f49152b = str2;
    }

    public final a a(String str) {
        this.f49153c = str.getBytes(Charset.forName("UTF-8"));
        return this;
    }

    public final String a() {
        BufferedInputStream bufferedInputStream;
        if (TextUtils.isEmpty(this.f49155e)) {
            String str = null;
            if (this.f49154d != null) {
                byte[] bArr = new byte[ZCacheGlobal.ZCacheFeatureUseOldAWPServerAPI];
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance(this.f49151a);
                    bufferedInputStream = new BufferedInputStream(new FileInputStream(this.f49154d));
                    while (true) {
                        try {
                            int i12 = bufferedInputStream.read(bArr, 0, ZCacheGlobal.ZCacheFeatureUseOldAWPServerAPI);
                            if (i12 == -1) {
                                break;
                            }
                            messageDigest.update(bArr, 0, i12);
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                Log.e("c", "fileDigest failed", th);
                                com.uc.webview.base.io.h.a(bufferedInputStream);
                            } catch (Throwable th3) {
                                com.uc.webview.base.io.h.a(bufferedInputStream);
                                throw th3;
                            }
                        }
                    }
                    str = String.format(Locale.CHINA, this.f49152b, new BigInteger(1, messageDigest.digest()));
                    com.uc.webview.base.io.h.a(bufferedInputStream);
                } catch (Throwable th4) {
                    th = th4;
                    bufferedInputStream = null;
                }
            } else {
                try {
                    MessageDigest messageDigest2 = MessageDigest.getInstance(this.f49151a);
                    messageDigest2.update(this.f49153c);
                    str = String.format(Locale.CHINA, this.f49152b, new BigInteger(1, messageDigest2.digest()));
                } catch (Throwable th5) {
                    Log.e("c", "dataDigest failed", th5);
                }
            }
            this.f49155e = str;
        }
        return this.f49155e;
    }
}
