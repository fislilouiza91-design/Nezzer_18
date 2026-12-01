package com.bumptech.glide.manager;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class v implements k {
    public final Set<rf1.j<?>> a = Collections.newSetFromMap(new WeakHashMap());

    @Override // com.bumptech.glide.manager.k
    public final void onDestroy() {
        Iterator it = uf1.m.e(this.a).iterator();
        while (it.hasNext()) {
            ((rf1.j) it.next()).onDestroy();
        }
    }

    @Override // com.bumptech.glide.manager.k
    public final void onStart() {
        Iterator it = uf1.m.e(this.a).iterator();
        while (it.hasNext()) {
            ((rf1.j) it.next()).onStart();
        }
    }

    @Override // com.bumptech.glide.manager.k
    public final void onStop() {
        Iterator it = uf1.m.e(this.a).iterator();
        while (it.hasNext()) {
            ((rf1.j) it.next()).onStop();
        }
    }
}
