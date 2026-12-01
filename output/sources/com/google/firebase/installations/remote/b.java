package com.google.firebase.installations.remote;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.lazada.msg.ui.data.model.CardType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends TokenResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f46553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f46554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TokenResult.ResponseCode f46555c;

    public static final class a extends TokenResult.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f46556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Long f46557b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public TokenResult.ResponseCode f46558c;

        public final b a() {
            if ("".isEmpty()) {
                return new b(this.f46556a, this.f46557b.longValue(), this.f46558c);
            }
            throw new IllegalStateException("Missing required properties:".concat(""));
        }
    }

    public b(String str, long j12, TokenResult.ResponseCode responseCode) {
        this.f46553a = str;
        this.f46554b = j12;
        this.f46555c = responseCode;
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    @Nullable
    public final TokenResult.ResponseCode b() {
        return this.f46555c;
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    @Nullable
    public final String c() {
        return this.f46553a;
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    @NonNull
    public final long d() {
        return this.f46554b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TokenResult)) {
            return false;
        }
        TokenResult tokenResult = (TokenResult) obj;
        String str = this.f46553a;
        if (str == null) {
            if (tokenResult.c() != null) {
                return false;
            }
        } else if (!str.equals(tokenResult.c())) {
            return false;
        }
        if (this.f46554b != tokenResult.d()) {
            return false;
        }
        TokenResult.ResponseCode responseCode = this.f46555c;
        if (responseCode == null) {
            return tokenResult.b() == null;
        }
        return responseCode.equals(tokenResult.b());
    }

    public final int hashCode() {
        String str = this.f46553a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        long j12 = this.f46554b;
        int i12 = (iHashCode ^ ((int) (j12 ^ (j12 >>> 32)))) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        TokenResult.ResponseCode responseCode = this.f46555c;
        return (responseCode != null ? responseCode.hashCode() : 0) ^ i12;
    }

    public final String toString() {
        return "TokenResult{token=" + this.f46553a + ", tokenExpirationTimestamp=" + this.f46554b + ", responseCode=" + this.f46555c + "}";
    }
}
