package com.squareup.picasso;

import android.content.Context;
import android.content.res.AssetManager;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f48733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f48734b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AssetManager f48735c;

    public b(Context context) {
        this.f48733a = context;
    }

    @Override // com.squareup.picasso.q
    public final boolean b(o oVar) {
        throw null;
    }

    @Override // com.squareup.picasso.q
    public final q.a e(o oVar, int i12) throws IOException {
        if (this.f48735c == null) {
            synchronized (this.f48734b) {
                try {
                    if (this.f48735c == null) {
                        this.f48735c = this.f48733a.getAssets();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        oVar.getClass();
        throw null;
    }
}
