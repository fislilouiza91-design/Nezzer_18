package com.twitter.sdk.android.core.internal.oauth;

import aa0.z0;
import android.os.Build;
import com.google.gson.Gson;
import com.twitter.sdk.android.core.n;
import java.text.Normalizer;
import okhttp3.d0;
import okhttp3.u;
import okhttp3.x;
import okhttp3.y;
import retrofit2.Retrofit;
import ts1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class f {
    public final n a;
    public final String b;
    public final Retrofit c;

    public f(n nVar, g gVar) {
        this.a = nVar;
        nVar.getClass();
        StringBuilder sb = new StringBuilder("TwitterAndroidSDK/0.0.4-beixiang-SNAPSHOT.dev ");
        String str = Build.MODEL;
        sb.append(str);
        sb.append('/');
        sb.append(Build.VERSION.RELEASE);
        sb.append(" (");
        sb.append(Build.MANUFACTURER);
        sb.append(';');
        sb.append(str);
        sb.append(';');
        sb.append(Build.BRAND);
        sb.append(';');
        String strNormalize = Normalizer.normalize(z0.b(sb, Build.PRODUCT, ')'), Normalizer.Form.NFD);
        StringBuilder sb2 = new StringBuilder(strNormalize.length());
        for (int i = 0; i < strNormalize.length(); i++) {
            char cCharAt = strNormalize.charAt(i);
            if (cCharAt > 31 && cCharAt < 127) {
                sb2.append(cCharAt);
            }
        }
        this.b = sb2.toString();
        x.a aVar = new x.a();
        aVar.a(new u() { // from class: com.twitter.sdk.android.core.internal.oauth.e
            @Override // okhttp3.u
            public final d0 a(yy1.g gVar2) {
                f fVar = this.a;
                fVar.getClass();
                y.a aVarA = gVar2.f.a();
                aVarA.c("User-Agent", fVar.b);
                return gVar2.c(aVarA.b());
            }
        });
        x xVar = new x(aVar);
        Retrofit.a aVar2 = new Retrofit.a();
        aVar2.a("https://api.twitter.com");
        aVar2.b = xVar;
        aVar2.d.add(q12.a.d(new Gson()));
        this.c = aVar2.b();
    }
}
