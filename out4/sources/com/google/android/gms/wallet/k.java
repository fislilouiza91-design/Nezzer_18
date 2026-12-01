package com.google.android.gms.wallet;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.internal.d0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k extends com.google.android.gms.common.api.a.AbstractC0023a<com.google.android.gms.internal.wallet.a, e.a> {
    @Override // com.google.android.gms.common.api.a.AbstractC0023a
    public final /* synthetic */ com.google.android.gms.common.api.a.f a(Context context, Looper looper, com.google.android.gms.common.internal.c cVar, e.a aVar, com.google.android.gms.common.api.e.a aVar2, com.google.android.gms.common.api.e.b bVar) {
        e.a aVar3 = aVar;
        if (aVar3 == null) {
            aVar3 = new e.a();
        }
        return new com.google.android.gms.internal.wallet.a(context, looper, cVar, (d0) aVar2, (d0) bVar, aVar3.a, aVar3.b, aVar3.c);
    }
}
