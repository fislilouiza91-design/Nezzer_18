package us1;

import com.google.android.gms.internal.fido.h;
import com.twitter.sdk.android.core.TwitterAuthConfig;
import com.twitter.sdk.android.core.TwitterAuthToken;
import com.twitter.sdk.android.core.p;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import kotlin.jvm.internal.i;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.r;
import okhttp3.t;
import okhttp3.u;
import okhttp3.y;
import yy1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements u {
    public final p a;
    public final TwitterAuthConfig b;

    public d(p pVar, TwitterAuthConfig twitterAuthConfig) {
        this.a = pVar;
        this.b = twitterAuthConfig;
    }

    @Override // okhttp3.u
    public final d0 a(g gVar) throws IOException {
        y yVar = gVar.f;
        y.a aVarA = yVar.a();
        t tVar = yVar.b;
        t.a aVarF = tVar.f();
        aVarF.g = null;
        ArrayList arrayList = tVar.h;
        int size = arrayList != null ? arrayList.size() / 2 : 0;
        for (int i = 0; i < size; i++) {
            if (arrayList == null) {
                throw new IndexOutOfBoundsException();
            }
            int i2 = i * 2;
            Object obj = arrayList.get(i2);
            i.c(obj);
            aVarF.a(com.google.android.play.core.splitinstall.internal.g.b((String) obj), com.google.android.play.core.splitinstall.internal.g.b((String) arrayList.get(i2 + 1)));
        }
        aVarA.a = aVarF.b();
        y yVarB = aVarA.b();
        y.a aVarA2 = yVarB.a();
        TwitterAuthToken twitterAuthToken = (TwitterAuthToken) this.a.a;
        String str = yVarB.b.j;
        HashMap map = new HashMap();
        if ("POST".equals(yVarB.c.toUpperCase(Locale.US))) {
            c0 c0Var = yVarB.e;
            if (c0Var instanceof r) {
                r rVar = (r) c0Var;
                for (int i3 = 0; i3 < rVar.b.size(); i3++) {
                    map.put(rVar.b.get(i3), t.b.d(t.l, rVar.c.get(i3), 0, 0, 3));
                }
            }
        }
        aVarA2.c("Authorization", h.a(this.b, twitterAuthToken, (String) null, yVarB.c, str, map));
        return gVar.c(aVarA2.b());
    }
}
