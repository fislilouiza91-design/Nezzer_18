package com.google.firebase.installations.remote;

import androidx.annotation.Nullable;
import com.lazada.msg.ui.data.model.CardType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends InstallationResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f46548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f46549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f46550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f46551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InstallationResponse.ResponseCode f46552e;

    public a(String str, String str2, String str3, b bVar, InstallationResponse.ResponseCode responseCode) {
        this.f46548a = str;
        this.f46549b = str2;
        this.f46550c = str3;
        this.f46551d = bVar;
        this.f46552e = responseCode;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    @Nullable
    public final TokenResult a() {
        return this.f46551d;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    @Nullable
    public final String b() {
        return this.f46549b;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    @Nullable
    public final String c() {
        return this.f46550c;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    @Nullable
    public final InstallationResponse.ResponseCode d() {
        return this.f46552e;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    @Nullable
    public final String e() {
        return this.f46548a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InstallationResponse)) {
            return false;
        }
        InstallationResponse installationResponse = (InstallationResponse) obj;
        String str = this.f46548a;
        if (str == null) {
            if (installationResponse.e() != null) {
                return false;
            }
        } else if (!str.equals(installationResponse.e())) {
            return false;
        }
        String str2 = this.f46549b;
        if (str2 == null) {
            if (installationResponse.b() != null) {
                return false;
            }
        } else if (!str2.equals(installationResponse.b())) {
            return false;
        }
        String str3 = this.f46550c;
        if (str3 == null) {
            if (installationResponse.c() != null) {
                return false;
            }
        } else if (!str3.equals(installationResponse.c())) {
            return false;
        }
        b bVar = this.f46551d;
        if (bVar == null) {
            if (installationResponse.a() != null) {
                return false;
            }
        } else if (!bVar.equals(installationResponse.a())) {
            return false;
        }
        InstallationResponse.ResponseCode responseCode = this.f46552e;
        if (responseCode == null) {
            return installationResponse.d() == null;
        }
        return responseCode.equals(installationResponse.d());
    }

    public final int hashCode() {
        String str = this.f46548a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        String str2 = this.f46549b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        String str3 = this.f46550c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        b bVar = this.f46551d;
        int iHashCode4 = (iHashCode3 ^ (bVar == null ? 0 : bVar.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        InstallationResponse.ResponseCode responseCode = this.f46552e;
        return (responseCode != null ? responseCode.hashCode() : 0) ^ iHashCode4;
    }

    public final String toString() {
        return "InstallationResponse{uri=" + this.f46548a + ", fid=" + this.f46549b + ", refreshToken=" + this.f46550c + ", authToken=" + this.f46551d + ", responseCode=" + this.f46552e + "}";
    }
}
