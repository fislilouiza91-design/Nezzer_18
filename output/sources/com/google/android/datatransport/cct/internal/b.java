package com.google.android.datatransport.cct.internal;

import androidx.annotation.Nullable;
import com.lazada.msg.ui.data.model.CardType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends ClientInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClientInfo.ClientType f42992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mh1.b f42993b;

    public b(ClientInfo.ClientType clientType, mh1.b bVar) {
        this.f42992a = clientType;
        this.f42993b = bVar;
    }

    @Override // com.google.android.datatransport.cct.internal.ClientInfo
    @Nullable
    public final mh1.a a() {
        return this.f42993b;
    }

    @Override // com.google.android.datatransport.cct.internal.ClientInfo
    @Nullable
    public final ClientInfo.ClientType b() {
        return this.f42992a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClientInfo)) {
            return false;
        }
        ClientInfo clientInfo = (ClientInfo) obj;
        ClientInfo.ClientType clientType = this.f42992a;
        if (clientType == null) {
            if (clientInfo.b() != null) {
                return false;
            }
        } else if (!clientType.equals(clientInfo.b())) {
            return false;
        }
        mh1.b bVar = this.f42993b;
        if (bVar == null) {
            return clientInfo.a() == null;
        }
        return bVar.equals(clientInfo.a());
    }

    public final int hashCode() {
        ClientInfo.ClientType clientType = this.f42992a;
        int iHashCode = ((clientType == null ? 0 : clientType.hashCode()) ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        mh1.b bVar = this.f42993b;
        return (bVar != null ? bVar.hashCode() : 0) ^ iHashCode;
    }

    public final String toString() {
        return "ClientInfo{clientType=" + this.f42992a + ", androidClientInfo=" + this.f42993b + "}";
    }
}
