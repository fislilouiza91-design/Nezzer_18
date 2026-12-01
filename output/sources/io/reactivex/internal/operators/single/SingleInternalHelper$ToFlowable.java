package io.reactivex.internal.operators.single;

import uu1.u;
import yu1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
enum SingleInternalHelper$ToFlowable implements h<u, oz1.b> {
    INSTANCE;

    @Override // yu1.h
    public oz1.b apply(u uVar) {
        return new SingleToFlowable(uVar);
    }
}
