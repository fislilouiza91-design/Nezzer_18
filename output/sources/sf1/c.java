package sf1;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class c implements g<Drawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f68116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f68117b;

    public static class a {
    }

    public c(int i12) {
        this.f68116a = i12;
    }

    @Override // sf1.g
    public f<Drawable> a(DataSource dataSource, boolean z12) {
        if (dataSource == DataSource.MEMORY_CACHE) {
            return e.f68119a;
        }
        if (this.f68117b == null) {
            this.f68117b = new d(this.f68116a);
        }
        return this.f68117b;
    }
}
