package com.braintreepayments.api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i extends androidx.room.e<f> {
    @Override // androidx.room.e
    public final void bind(o2.f fVar, f fVar2) {
        fVar.T(1, fVar2.f41125g);
    }

    @Override // androidx.room.e, androidx.room.o
    public final String createQuery() {
        return "DELETE FROM `analytics_event` WHERE `_id` = ?";
    }
}
