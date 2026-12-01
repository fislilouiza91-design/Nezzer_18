package com.google.android.gms.common.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AvailabilityException extends Exception {
    private final androidx.collection.a zaa;

    public AvailabilityException(@NonNull androidx.collection.a aVar) {
        this.zaa = aVar;
    }

    @NonNull
    public ConnectionResult getConnectionResult(@NonNull d<? extends a.d> dVar) {
        androidx.collection.a aVar = this.zaa;
        com.google.android.gms.common.api.internal.b bVar = dVar.e;
        com.google.android.gms.common.internal.g.a(android.taobao.windvane.extra.uc.i.b("The given API (", bVar.b.b, ") was not part of the availability request."), aVar.get(bVar) != null);
        ConnectionResult connectionResult = (ConnectionResult) this.zaa.get(bVar);
        com.google.android.gms.common.internal.g.i(connectionResult);
        return connectionResult;
    }

    @Override // java.lang.Throwable
    @NonNull
    public String getMessage() {
        ArrayList arrayList = new ArrayList();
        boolean z = true;
        for (com.google.android.gms.common.api.internal.b bVar : this.zaa.keySet()) {
            ConnectionResult connectionResult = (ConnectionResult) this.zaa.get(bVar);
            com.google.android.gms.common.internal.g.i(connectionResult);
            z &= !connectionResult.isSuccess();
            arrayList.add(bVar.b.b + ": " + String.valueOf(connectionResult));
        }
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("None of the queried APIs are available. ");
        } else {
            sb.append("Some of the queried APIs are unavailable. ");
        }
        sb.append(TextUtils.join("; ", arrayList));
        return sb.toString();
    }

    @NonNull
    public ConnectionResult getConnectionResult(@NonNull f<? extends a.d> fVar) {
        androidx.collection.a aVar = this.zaa;
        com.google.android.gms.common.api.internal.b bVar = ((d) fVar).e;
        com.google.android.gms.common.internal.g.a(android.taobao.windvane.extra.uc.i.b("The given API (", bVar.b.b, ") was not part of the availability request."), aVar.get(bVar) != null);
        ConnectionResult connectionResult = (ConnectionResult) this.zaa.get(bVar);
        com.google.android.gms.common.internal.g.i(connectionResult);
        return connectionResult;
    }
}
