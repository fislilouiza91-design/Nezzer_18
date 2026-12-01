package sf1;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class a<R> implements g<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f68113a;

    /* JADX INFO: renamed from: sf1.a$a, reason: collision with other inner class name */
    public final class C0920a implements f<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f<Drawable> f68114a;

        public C0920a(f<Drawable> fVar) {
            this.f68114a = fVar;
        }

        @Override // sf1.f
        public final boolean a(Object obj, rf1.g gVar) {
            Resources resources = gVar.f67405b.getResources();
            ((b) a.this).getClass();
            return this.f68114a.a(new BitmapDrawable(resources, (Bitmap) obj), gVar);
        }
    }

    public a(c cVar) {
        this.f68113a = cVar;
    }

    @Override // sf1.g
    public final f<R> a(DataSource dataSource, boolean z12) {
        return new C0920a(this.f68113a.a(dataSource, z12));
    }
}
