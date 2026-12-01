package us1;

import com.twitter.sdk.android.core.e;
import com.twitter.sdk.android.core.internal.oauth.GuestAuthToken;
import java.io.IOException;
import okhttp3.d0;
import okhttp3.u;
import okhttp3.y;
import yy1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements u {
    public final e a;

    public a(e eVar) {
        this.a = eVar;
    }

    public static void b(y.a aVar, GuestAuthToken guestAuthToken) {
        aVar.c("Authorization", guestAuthToken.getTokenType() + " " + guestAuthToken.getAccessToken());
        aVar.c(GuestAuthToken.HEADER_GUEST_TOKEN, guestAuthToken.getGuestToken());
    }

    @Override // okhttp3.u
    public final d0 a(g gVar) throws IOException {
        com.twitter.sdk.android.core.d dVar;
        T t;
        y yVar = gVar.f;
        e eVar = this.a;
        synchronized (eVar) {
            dVar = (com.twitter.sdk.android.core.d) eVar.b.b();
            if (dVar == null || (t = dVar.a) == 0 || ((GuestAuthToken) t).isExpired()) {
                eVar.a();
                dVar = (com.twitter.sdk.android.core.d) eVar.b.b();
            }
        }
        GuestAuthToken guestAuthToken = dVar == null ? null : (GuestAuthToken) dVar.a;
        if (guestAuthToken == null) {
            return gVar.c(yVar);
        }
        y.a aVarA = yVar.a();
        b(aVarA, guestAuthToken);
        return gVar.c(aVarA.b());
    }
}
