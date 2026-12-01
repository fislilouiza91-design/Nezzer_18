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
    public final String a;
    public final String b;
    public byte[] c = null;
    public File d = null;
    public String e = null;

    public a(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final a a(String str) {
        this.c = str.getBytes(Charset.forName("UTF-8"));
        return this;
    }

    public final String a() {
        BufferedInputStream bufferedInputStream;
        if (TextUtils.isEmpty(this.e)) {
            String str = null;
            if (this.d != null) {
                byte[] bArr = new byte[ZCacheGlobal.ZCacheFeatureUseOldAWPServerAPI];
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance(this.a);
                    bufferedInputStream = new BufferedInputStream(new FileInputStream(this.d));
                    while (true) {
                        try {
                            int i = bufferedInputStream.read(bArr, 0, ZCacheGlobal.ZCacheFeatureUseOldAWPServerAPI);
                            if (i == -1) {
                                break;
                            }
                            messageDigest.update(bArr, 0, i);
                        } catch (Throwable th) {
                            th = th;
                            try {
                                Log.e("c", "fileDigest failed", th);
                                com.uc.webview.base.io.h.a(bufferedInputStream);
                            } catch (Throwable th2) {
                                com.uc.webview.base.io.h.a(bufferedInputStream);
                                throw th2;
                            }
                        }
                    }
                    str = String.format(Locale.CHINA, this.b, new BigInteger(1, messageDigest.digest()));
                    com.uc.webview.base.io.h.a(bufferedInputStream);
                } catch (Throwable th3) {
                    th = th3;
                    bufferedInputStream = null;
                }
            } else {
                try {
                    MessageDigest messageDigest2 = MessageDigest.getInstance(this.a);
                    messageDigest2.update(this.c);
                    str = String.format(Locale.CHINA, this.b, new BigInteger(1, messageDigest2.digest()));
                } catch (Throwable th4) {
                    Log.e("c", "dataDigest failed", th4);
                }
            }
            this.e = str;
        }
        return this.e;
    }
}
