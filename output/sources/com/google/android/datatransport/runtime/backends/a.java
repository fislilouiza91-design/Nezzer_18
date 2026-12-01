package com.google.android.datatransport.runtime.backends;

import com.lazada.msg.ui.data.model.CardType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends BackendResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BackendResponse.Status f42996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f42997b;

    public a(BackendResponse.Status status, long j12) {
        if (status == null) {
            throw new NullPointerException("Null status");
        }
        this.f42996a = status;
        this.f42997b = j12;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendResponse
    public final long a() {
        return this.f42997b;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendResponse
    public final BackendResponse.Status b() {
        return this.f42996a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BackendResponse)) {
            return false;
        }
        BackendResponse backendResponse = (BackendResponse) obj;
        return this.f42996a.equals(backendResponse.b()) && this.f42997b == backendResponse.a();
    }

    public final int hashCode() {
        int iHashCode = (this.f42996a.hashCode() ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        long j12 = this.f42997b;
        return iHashCode ^ ((int) (j12 ^ (j12 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BackendResponse{status=");
        sb2.append(this.f42996a);
        sb2.append(", nextRequestWaitMillis=");
        return a50.a.d(sb2, this.f42997b, "}");
    }
}
