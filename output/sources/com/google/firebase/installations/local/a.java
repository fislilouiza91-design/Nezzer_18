package com.google.firebase.installations.local;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import aq0.a0;
import com.lazada.msg.ui.data.model.CardType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f46533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PersistedInstallation.RegistrationStatus f46534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f46535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f46536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f46537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f46538g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f46539h;

    /* JADX INFO: renamed from: com.google.firebase.installations.local.a$a, reason: collision with other inner class name */
    public static final class C0386a extends b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f46540a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public PersistedInstallation.RegistrationStatus f46541b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f46542c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f46543d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Long f46544e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Long f46545f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f46546g;

        public final a a() {
            String strConcat = this.f46541b == null ? " registrationStatus" : "";
            if (this.f46544e == null) {
                strConcat = strConcat.concat(" expiresInSecs");
            }
            if (strConcat.isEmpty()) {
                return new a(this.f46540a, this.f46541b, this.f46542c, this.f46543d, this.f46544e.longValue(), this.f46545f.longValue(), this.f46546g);
            }
            throw new IllegalStateException("Missing required properties:".concat(strConcat));
        }

        public final C0386a b(PersistedInstallation.RegistrationStatus registrationStatus) {
            if (registrationStatus == null) {
                throw new NullPointerException("Null registrationStatus");
            }
            this.f46541b = registrationStatus;
            return this;
        }
    }

    public a(String str, PersistedInstallation.RegistrationStatus registrationStatus, String str2, String str3, long j12, long j13, String str4) {
        this.f46533b = str;
        this.f46534c = registrationStatus;
        this.f46535d = str2;
        this.f46536e = str3;
        this.f46537f = j12;
        this.f46538g = j13;
        this.f46539h = str4;
    }

    @Override // com.google.firebase.installations.local.b
    @Nullable
    public final String a() {
        return this.f46535d;
    }

    @Override // com.google.firebase.installations.local.b
    public final long b() {
        return this.f46537f;
    }

    @Override // com.google.firebase.installations.local.b
    @Nullable
    public final String c() {
        return this.f46533b;
    }

    @Override // com.google.firebase.installations.local.b
    @Nullable
    public final String d() {
        return this.f46539h;
    }

    @Override // com.google.firebase.installations.local.b
    @Nullable
    public final String e() {
        return this.f46536e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        String str = this.f46533b;
        if (str == null) {
            if (bVar.c() != null) {
                return false;
            }
        } else if (!str.equals(bVar.c())) {
            return false;
        }
        if (!this.f46534c.equals(bVar.f())) {
            return false;
        }
        String str2 = this.f46535d;
        if (str2 == null) {
            if (bVar.a() != null) {
                return false;
            }
        } else if (!str2.equals(bVar.a())) {
            return false;
        }
        String str3 = this.f46536e;
        if (str3 == null) {
            if (bVar.e() != null) {
                return false;
            }
        } else if (!str3.equals(bVar.e())) {
            return false;
        }
        if (this.f46537f != bVar.b() || this.f46538g != bVar.g()) {
            return false;
        }
        String str4 = this.f46539h;
        if (str4 == null) {
            return bVar.d() == null;
        }
        return str4.equals(bVar.d());
    }

    @Override // com.google.firebase.installations.local.b
    @NonNull
    public final PersistedInstallation.RegistrationStatus f() {
        return this.f46534c;
    }

    @Override // com.google.firebase.installations.local.b
    public final long g() {
        return this.f46538g;
    }

    public final C0386a h() {
        C0386a c0386a = new C0386a();
        c0386a.f46540a = this.f46533b;
        c0386a.f46541b = this.f46534c;
        c0386a.f46542c = this.f46535d;
        c0386a.f46543d = this.f46536e;
        c0386a.f46544e = Long.valueOf(this.f46537f);
        c0386a.f46545f = Long.valueOf(this.f46538g);
        c0386a.f46546g = this.f46539h;
        return c0386a;
    }

    public final int hashCode() {
        String str = this.f46533b;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.f46534c.hashCode()) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        String str2 = this.f46535d;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        String str3 = this.f46536e;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        long j12 = this.f46537f;
        int i12 = (iHashCode3 ^ ((int) (j12 ^ (j12 >>> 32)))) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        long j13 = this.f46538g;
        int i13 = (i12 ^ ((int) (j13 ^ (j13 >>> 32)))) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        String str4 = this.f46539h;
        return (str4 != null ? str4.hashCode() : 0) ^ i13;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PersistedInstallationEntry{firebaseInstallationId=");
        sb2.append(this.f46533b);
        sb2.append(", registrationStatus=");
        sb2.append(this.f46534c);
        sb2.append(", authToken=");
        sb2.append(this.f46535d);
        sb2.append(", refreshToken=");
        sb2.append(this.f46536e);
        sb2.append(", expiresInSecs=");
        sb2.append(this.f46537f);
        sb2.append(", tokenCreationEpochInSecs=");
        sb2.append(this.f46538g);
        sb2.append(", fisError=");
        return a0.b(sb2, this.f46539h, "}");
    }
}
