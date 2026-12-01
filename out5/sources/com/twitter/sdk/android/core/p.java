package com.twitter.sdk.android.core;

import android.text.TextUtils;
import com.braintreepayments.api.l0;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p extends h<TwitterAuthToken> {

    @SerializedName("user_name")
    public final String c;

    public static class a implements vs1.c<p> {
        public final Gson a = new Gson();

        @Override // vs1.c
        public final String a(h hVar) {
            p pVar = (p) hVar;
            if (pVar == null || pVar.a == 0) {
                return "";
            }
            try {
                return this.a.toJson(pVar);
            } catch (Exception e) {
                l0 l0VarB = i.b();
                e.getMessage();
                l0VarB.getClass();
                return "";
            }
        }

        @Override // vs1.c
        public final p b(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                return (p) this.a.fromJson(str, p.class);
            } catch (Exception e) {
                l0 l0VarB = i.b();
                e.getMessage();
                l0VarB.getClass();
                return null;
            }
        }
    }

    public p(TwitterAuthToken twitterAuthToken, String str, long j) {
        super(twitterAuthToken, j);
        this.c = str;
    }

    @Override // com.twitter.sdk.android.core.h
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        String str = ((p) obj).c;
        String str2 = this.c;
        if (str2 != null) {
            return str2.equals(str);
        }
        return str == null;
    }

    @Override // com.twitter.sdk.android.core.h
    public final int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.c;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
