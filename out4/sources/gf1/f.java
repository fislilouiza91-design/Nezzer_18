package gf1;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements d.a {
    public final /* synthetic */ Context a;

    public f(Context context) {
        this.a = context;
    }

    @Override // gf1.d.a
    public final File a() {
        File cacheDir = this.a.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        return new File(cacheDir, "image_manager_disk_cache");
    }
}
