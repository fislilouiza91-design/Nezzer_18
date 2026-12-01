package com.braintreepayments.api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h extends androidx.room.f<f> {
    @Override // androidx.room.f
    public final void bind(o2.f fVar, f fVar2) {
        f fVar3 = fVar2;
        String str = fVar3.f41119a;
        if (str == null) {
            fVar.b0(1);
        } else {
            fVar.M(1, str);
        }
        String str2 = fVar3.f41120b;
        if (str2 == null) {
            fVar.b0(2);
        } else {
            fVar.M(2, str2);
        }
        String str3 = fVar3.f41121c;
        if (str3 == null) {
            fVar.b0(3);
        } else {
            fVar.M(3, str3);
        }
        fVar.T(4, fVar3.f41122d);
        fVar.T(5, fVar3.f41123e ? 1L : 0L);
        fVar.T(6, fVar3.f41124f ? 1L : 0L);
        fVar.T(7, fVar3.f41125g);
    }

    @Override // androidx.room.o
    public final String createQuery() {
        return "INSERT OR ABORT INTO `analytics_event` (`name`,`paypal_context_id`,`link_type`,`timestamp`,`venmo_installed`,`is_vault`,`_id`) VALUES (?,?,?,?,?,?,nullif(?, 0))";
    }
}
