package sf1;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class c implements g<Drawable> {
    public final int a;
    public d b;

    public static class a {
    }

    public c(int i) {
        this.a = i;
    }

    @Override // sf1.g
    public f<Drawable> a(DataSource dataSource, boolean z) {
        if (dataSource == DataSource.MEMORY_CACHE) {
            return e.a;
        }
        if (this.b == null) {
            this.b = new d(this.a);
        }
        return this.b;
    }
}
