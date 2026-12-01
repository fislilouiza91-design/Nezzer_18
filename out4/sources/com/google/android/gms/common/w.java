package com.google.android.gms.common;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class w extends x {
    public final q d;

    public /* synthetic */ w(q qVar) {
        super(null, null, false);
        this.d = qVar;
    }

    @Override // com.google.android.gms.common.x
    public final void a() {
        try {
            this.d.call();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
