package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g0 implements ef1.g<InputStream, Bitmap> {
    public final u a;
    public final com.bumptech.glide.load.engine.bitmap_recycle.b b;

    public static class a implements u.b {
        public final RecyclableBufferedInputStream a;
        public final uf1.d b;

        public a(RecyclableBufferedInputStream recyclableBufferedInputStream, uf1.d dVar) {
            this.a = recyclableBufferedInputStream;
            this.b = dVar;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.u.b
        public final void a(Bitmap bitmap, com.bumptech.glide.load.engine.bitmap_recycle.d dVar) throws IOException {
            IOException iOException = this.b.b;
            if (iOException != null) {
                if (bitmap == null) {
                    throw iOException;
                }
                dVar.c(bitmap);
                throw iOException;
            }
        }

        @Override // com.bumptech.glide.load.resource.bitmap.u.b
        public final void b() {
            RecyclableBufferedInputStream recyclableBufferedInputStream = this.a;
            synchronized (recyclableBufferedInputStream) {
                recyclableBufferedInputStream.c = recyclableBufferedInputStream.a.length;
            }
        }
    }

    public g0(u uVar, com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        this.a = uVar;
        this.b = bVar;
    }

    @Override // ef1.g
    public final boolean a(@NonNull InputStream inputStream, @NonNull ef1.f fVar) throws IOException {
        this.a.getClass();
        return true;
    }

    @Override // ef1.g
    public final com.bumptech.glide.load.engine.s<Bitmap> b(@NonNull InputStream inputStream, int i, int i2, @NonNull ef1.f fVar) throws IOException {
        RecyclableBufferedInputStream recyclableBufferedInputStream;
        boolean z;
        uf1.d dVar;
        InputStream inputStream2 = inputStream;
        if (inputStream2 instanceof RecyclableBufferedInputStream) {
            recyclableBufferedInputStream = (RecyclableBufferedInputStream) inputStream2;
            z = false;
        } else {
            recyclableBufferedInputStream = new RecyclableBufferedInputStream(inputStream2, this.b);
            z = true;
        }
        ArrayDeque arrayDeque = uf1.d.c;
        synchronized (arrayDeque) {
            dVar = (uf1.d) arrayDeque.poll();
        }
        if (dVar == null) {
            dVar = new uf1.d();
        }
        uf1.d dVar2 = dVar;
        dVar2.a = recyclableBufferedInputStream;
        uf1.j jVar = new uf1.j(dVar2);
        a aVar = new a(recyclableBufferedInputStream, dVar2);
        try {
            u uVar = this.a;
            return uVar.a(new a0.b(jVar, uVar.d, uVar.c), i, i2, fVar, aVar);
        } finally {
            dVar2.f();
            if (z) {
                recyclableBufferedInputStream.h();
            }
        }
    }
}
