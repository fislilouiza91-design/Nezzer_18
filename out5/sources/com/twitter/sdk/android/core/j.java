package com.twitter.sdk.android.core;

import com.google.gson.GsonBuilder;
import com.twitter.sdk.android.core.models.SafeListAdapter;
import com.twitter.sdk.android.core.models.SafeMapAdapter;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.x;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j {
    public final ConcurrentHashMap<Class, Object> a;
    public final Retrofit b;

    public j() {
        e eVarA = n.b().a();
        x.a aVar = new x.a();
        aVar.g = new us1.c(eVarA);
        aVar.a(new us1.a(eVarA));
        aVar.d.add(new us1.b());
        this(new x(aVar), new ts1.g());
    }

    public j(x xVar, ts1.g gVar) {
        this.a = new ConcurrentHashMap<>();
        Retrofit.a aVar = new Retrofit.a();
        aVar.b = xVar;
        aVar.a("https://api.twitter.com");
        aVar.d.add(q12.a.d(new GsonBuilder().registerTypeAdapterFactory(new SafeListAdapter()).registerTypeAdapterFactory(new SafeMapAdapter()).registerTypeAdapter(com.twitter.sdk.android.core.models.c.class, new com.twitter.sdk.android.core.models.d()).create()));
        this.b = aVar.b();
    }
}
