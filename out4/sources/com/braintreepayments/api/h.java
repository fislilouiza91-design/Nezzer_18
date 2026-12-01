package com.braintreepayments.api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h extends androidx.room.f<f> {
    public final void bind(o2.f fVar, Object obj) {
        f fVar2 = (f) obj;
        String str = fVar2.a;
        if (str == null) {
            fVar.b0(1);
        } else {
            fVar.M(1, str);
        }
        String str2 = fVar2.b;
        if (str2 == null) {
            fVar.b0(2);
        } else {
            fVar.M(2, str2);
        }
        String str3 = fVar2.c;
        if (str3 == null) {
            fVar.b0(3);
        } else {
            fVar.M(3, str3);
        }
        fVar.T(4, fVar2.d);
        fVar.T(5, fVar2.e ? 1L : 0L);
        fVar.T(6, fVar2.f ? 1L : 0L);
        fVar.T(7, fVar2.g);
    }

    public final String createQuery() {
        return "INSERT OR ABORT INTO `analytics_event` (`name`,`paypal_context_id`,`link_type`,`timestamp`,`venmo_installed`,`is_vault`,`_id`) VALUES (?,?,?,?,?,?,nullif(?, 0))";
    }
}
