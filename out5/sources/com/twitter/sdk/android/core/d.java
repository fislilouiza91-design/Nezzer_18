package com.twitter.sdk.android.core;

import android.text.TextUtils;
import com.braintreepayments.api.l0;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.twitter.sdk.android.core.internal.oauth.GuestAuthToken;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d extends h<GuestAuthToken> {

    public static class a implements vs1.c<d> {
        public final Gson a = new GsonBuilder().registerTypeAdapter(GuestAuthToken.class, new b()).create();

        @Override // vs1.c
        public final String a(h hVar) {
            d dVar = (d) hVar;
            if (dVar == null || dVar.a == 0) {
                return "";
            }
            try {
                return this.a.toJson(dVar);
            } catch (Exception e) {
                l0 l0VarB = i.b();
                e.getMessage();
                l0VarB.getClass();
                return "";
            }
        }

        @Override // vs1.c
        public final d b(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                return (d) this.a.fromJson(str, d.class);
            } catch (Exception e) {
                l0 l0VarB = i.b();
                e.getMessage();
                l0VarB.getClass();
                return null;
            }
        }
    }

    public d(GuestAuthToken guestAuthToken) {
        super(guestAuthToken, 0L);
    }
}
