package com.squareup.picasso;

import android.content.Context;
import android.content.res.AssetManager;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends q {
    public final Context a;
    public final Object b = new Object();
    public AssetManager c;

    public b(Context context) {
        this.a = context;
    }

    @Override // com.squareup.picasso.q
    public final boolean b(o oVar) {
        throw null;
    }

    @Override // com.squareup.picasso.q
    public final q.a e(o oVar, int i) throws IOException {
        if (this.c == null) {
            synchronized (this.b) {
                try {
                    if (this.c == null) {
                        this.c = this.a.getAssets();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        oVar.getClass();
        throw null;
    }
}
