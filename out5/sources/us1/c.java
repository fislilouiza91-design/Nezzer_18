package us1;

import com.twitter.sdk.android.core.e;
import com.twitter.sdk.android.core.internal.oauth.GuestAuthToken;
import com.twitter.sdk.android.core.internal.oauth.OAuth2Token;
import java.io.IOException;
import okhttp3.d0;
import okhttp3.g0;
import okhttp3.s;
import okhttp3.y;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c implements okhttp3.c {
    public final e b;

    public c(e eVar) {
        this.b = eVar;
    }

    @Override // okhttp3.c
    public final y a(g0 g0Var, d0 d0Var) throws IOException {
        com.twitter.sdk.android.core.d dVar;
        int i = 1;
        d0 d0Var2 = d0Var;
        while (true) {
            d0Var2 = d0Var2.k;
            if (d0Var2 == null) {
                break;
            }
            i++;
        }
        if (i < 2) {
            e eVar = this.b;
            s sVar = d0Var.b.d;
            String strA = sVar.a("Authorization");
            String strA2 = sVar.a(GuestAuthToken.HEADER_GUEST_TOKEN);
            com.twitter.sdk.android.core.d dVar2 = (strA == null || strA2 == null) ? null : new com.twitter.sdk.android.core.d(new GuestAuthToken(OAuth2Token.TOKEN_TYPE_BEARER, strA.replace("bearer ", ""), strA2));
            synchronized (eVar) {
                try {
                    com.twitter.sdk.android.core.d dVar3 = (com.twitter.sdk.android.core.d) eVar.b.b();
                    if (dVar2 != null && dVar2.equals(dVar3)) {
                        eVar.a();
                    }
                    dVar = (com.twitter.sdk.android.core.d) eVar.b.b();
                } catch (Throwable th) {
                    throw th;
                }
            }
            GuestAuthToken guestAuthToken = dVar == null ? null : (GuestAuthToken) dVar.a;
            if (guestAuthToken != null) {
                y.a aVarA = d0Var.b.a();
                a.b(aVarA, guestAuthToken);
                return aVarA.b();
            }
        }
        return null;
    }
}
