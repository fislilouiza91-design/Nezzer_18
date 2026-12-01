package com.squareup.picasso;

import android.content.ContentResolver;
import android.content.Context;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class e extends q {
    public final Context a;

    public e(Context context) {
        this.a = context;
    }

    @Override // com.squareup.picasso.q
    public boolean b(o oVar) {
        throw null;
    }

    @Override // com.squareup.picasso.q
    public q.a e(o oVar, int i) throws IOException {
        ContentResolver contentResolver = this.a.getContentResolver();
        oVar.getClass();
        return new q.a(gz1.s.f(contentResolver.openInputStream(null)), Picasso.LoadedFrom.DISK);
    }
}
