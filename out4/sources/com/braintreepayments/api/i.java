package com.braintreepayments.api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i extends androidx.room.e<f> {
    public final void bind(o2.f fVar, Object obj) {
        fVar.T(1, ((f) obj).g);
    }

    public final String createQuery() {
        return "DELETE FROM `analytics_event` WHERE `_id` = ?";
    }
}
