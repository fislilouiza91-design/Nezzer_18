package r0;

import android.taobao.windvane.config.EnvEnum;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static b f15560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static a f15561b;

    public interface a {
        String getPackageZipPrefix(EnvEnum envEnum, boolean z10);
    }

    public static a getPackageZipPrefixAdapter() {
        return f15561b;
    }

    public static b getWvPackageAppConfig() {
        return f15560a;
    }

    public static void registerWvPackageAppConfig(b bVar) {
        f15560a = bVar;
    }
}
