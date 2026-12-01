package r0;

import android.taobao.windvane.config.EnvEnum;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static b f66969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static a f66970b;

    public interface a {
        String getPackageZipPrefix(EnvEnum envEnum, boolean z12);
    }

    public static a getPackageZipPrefixAdapter() {
        return f66970b;
    }

    public static b getWvPackageAppConfig() {
        return f66969a;
    }

    public static void registerWvPackageAppConfig(b bVar) {
        f66969a = bVar;
    }
}
