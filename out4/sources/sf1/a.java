package sf1;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class a<R> implements g<R> {
    public final c a;

    /* JADX INFO: renamed from: sf1.a$a, reason: collision with other inner class name */
    public final class C0125a implements f<R> {
        public final f<Drawable> a;

        public C0125a(f<Drawable> fVar) {
            this.a = fVar;
        }

        @Override // sf1.f
        public final boolean a(Object obj, rf1.g gVar) {
            Resources resources = gVar.b.getResources();
            ((b) a.this).getClass();
            return this.a.a(new BitmapDrawable(resources, (Bitmap) obj), gVar);
        }
    }

    public a(c cVar) {
        this.a = cVar;
    }

    @Override // sf1.g
    public final f<R> a(DataSource dataSource, boolean z) {
        return new C0125a(this.a.a(dataSource, z));
    }
}
