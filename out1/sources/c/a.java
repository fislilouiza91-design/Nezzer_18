package c;

import com.alipay.apmobilesecuritysdk.face.Configuration;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Configuration f4572a;

    public static Configuration a() {
        Configuration configuration = f4572a;
        if (configuration != null) {
            return configuration;
        }
        throw new IllegalArgumentException("please invoke GlobalConfig.setConfiguration() method first");
    }
}
