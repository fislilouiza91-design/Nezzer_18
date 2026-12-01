package com.squareup.picasso;

import android.content.ContentResolver;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h extends e {
    @Override // com.squareup.picasso.e, com.squareup.picasso.q
    public final boolean b(o oVar) {
        throw null;
    }

    @Override // com.squareup.picasso.e, com.squareup.picasso.q
    public final q.a e(o oVar, int i) throws IOException {
        ContentResolver contentResolver = this.a.getContentResolver();
        oVar.getClass();
        gz1.s.f(contentResolver.openInputStream(null));
        Picasso.LoadedFrom loadedFrom = Picasso.LoadedFrom.MEMORY;
        throw null;
    }
}
