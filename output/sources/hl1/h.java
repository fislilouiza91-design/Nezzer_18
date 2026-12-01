package hl1;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f55103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f55104b;

    static {
        String strName = Charset.defaultCharset().name();
        f55103a = strName;
        f55104b = "SJIS".equalsIgnoreCase(strName) || "EUC_JP".equalsIgnoreCase(strName);
    }
}
