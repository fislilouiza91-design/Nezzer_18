package io.reactivex.internal.operators.single;

import uu1.l;
import uu1.u;
import yu1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
enum SingleInternalHelper$ToObservable implements h<u, l> {
    INSTANCE;

    @Override // yu1.h
    public l apply(u uVar) {
        return new SingleToObservable(uVar);
    }
}
