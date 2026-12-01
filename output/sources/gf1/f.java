package gf1;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f53660a;

    public f(Context context) {
        this.f53660a = context;
    }

    @Override // gf1.d.a
    public final File a() {
        File cacheDir = this.f53660a.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        return new File(cacheDir, "image_manager_disk_cache");
    }
}
