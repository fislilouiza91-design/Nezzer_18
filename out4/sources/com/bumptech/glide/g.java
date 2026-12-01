package com.bumptech.glide;

import android.os.Trace;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements uf1.g<Registry> {
    public boolean a;
    public final /* synthetic */ Glide b;
    public final /* synthetic */ List c;
    public final /* synthetic */ pf1.a d;

    public g(Glide glide, List list, pf1.a aVar) {
        this.b = glide;
        this.c = list;
        this.d = aVar;
    }

    @Override // uf1.g
    public final Registry get() {
        if (this.a) {
            throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
        }
        Trace.beginSection("Glide registry");
        this.a = true;
        try {
            return h.a(this.b, this.c, this.d);
        } finally {
            this.a = false;
            Trace.endSection();
        }
    }
}
