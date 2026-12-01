package com.bumptech.glide;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements Glide.a {
    public final /* synthetic */ com.bumptech.glide.request.g a;

    public d(com.bumptech.glide.request.g gVar) {
        this.a = gVar;
    }

    @Override // com.bumptech.glide.Glide.a
    @NonNull
    public final com.bumptech.glide.request.g build() {
        com.bumptech.glide.request.g gVar = this.a;
        return gVar != null ? gVar : new com.bumptech.glide.request.g();
    }
}
