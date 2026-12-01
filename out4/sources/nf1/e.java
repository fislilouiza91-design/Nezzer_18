package nf1;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.gifdecoder.GifDecoder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e extends lf1.h<c> {
    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public final Class<c> b() {
        return c.class;
    }

    @Override // com.bumptech.glide.load.engine.s
    public final int getSize() {
        return ((c) this.a).getSize();
    }

    @Override // lf1.h, com.bumptech.glide.load.engine.o
    public final void initialize() {
        ((c) this.a).getFirstFrame().prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.s
    public final void recycle() {
        com.bumptech.glide.load.engine.bitmap_recycle.b bVar;
        com.bumptech.glide.load.engine.bitmap_recycle.b bVar2;
        com.bumptech.glide.load.engine.bitmap_recycle.b bVar3;
        c cVar = (c) this.a;
        cVar.stop();
        cVar.d = true;
        g gVar = cVar.a.a;
        gVar.c.clear();
        Bitmap bitmap = gVar.l;
        if (bitmap != null) {
            gVar.e.c(bitmap);
            gVar.l = null;
        }
        gVar.f = false;
        g.a aVar = gVar.i;
        com.bumptech.glide.j jVar = gVar.d;
        if (aVar != null) {
            jVar.m(aVar);
            gVar.i = null;
        }
        g.a aVar2 = gVar.k;
        if (aVar2 != null) {
            jVar.m(aVar2);
            gVar.k = null;
        }
        g.a aVar3 = gVar.n;
        if (aVar3 != null) {
            jVar.m(aVar3);
            gVar.n = null;
        }
        com.bumptech.glide.gifdecoder.a aVar4 = gVar.a;
        aVar4.l = null;
        byte[] bArr = aVar4.i;
        GifDecoder.a aVar5 = aVar4.c;
        if (bArr != null && (bVar3 = ((b) aVar5).b) != null) {
            bVar3.put(bArr);
        }
        int[] iArr = aVar4.j;
        if (iArr != null && (bVar2 = ((b) aVar5).b) != null) {
            bVar2.put(iArr);
        }
        Bitmap bitmap2 = aVar4.m;
        if (bitmap2 != null) {
            ((b) aVar5).a.c(bitmap2);
        }
        aVar4.m = null;
        aVar4.d = null;
        aVar4.s = null;
        byte[] bArr2 = aVar4.e;
        if (bArr2 != null && (bVar = ((b) aVar5).b) != null) {
            bVar.put(bArr2);
        }
        gVar.j = true;
    }
}
