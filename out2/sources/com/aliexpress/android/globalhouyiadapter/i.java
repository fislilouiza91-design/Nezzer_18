package com.aliexpress.android.globalhouyiadapter;

import com.aliexpress.android.globalhouyiadapter.view.h5.plugin.PopLayerWVPlugin;
import com.aliexpress.android.moduleaisku.util.DetailLayoutStateTracker;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.module.myae.floors.elitepopup.ANCElitePopupView;
import com.aliexpress.module.windvane.plugin.AEWVNavigator;
import com.google.gson.GsonBuilder;
import com.twitter.sdk.android.core.TwitterAuthConfig;
import com.twitter.sdk.android.core.models.SafeListAdapter;
import com.twitter.sdk.android.core.models.SafeMapAdapter;
import com.twitter.sdk.android.core.services.AccountService;
import java.io.IOException;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.x;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class i implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                AEHouyiProcessor.c((AEHouyiProcessor) this.b);
                return;
            case 1:
                DetailLayoutStateTracker.e((DetailLayoutStateTracker) this.b);
                return;
            case 2:
                com.aliexpress.android.placeorder.ui.m.b((com.aliexpress.android.placeorder.ui.m) this.b);
                return;
            case 3:
                ANCElitePopupView.a((ANCElitePopupView) this.b);
                return;
            case 4:
                PopLayerWVPlugin.lambda$execute$0((String) this.b);
                return;
            case 5:
                AEWVNavigator.b((AEBasicActivity) this.b);
                return;
            default:
                ts1.f fVar = (ts1.f) this.b;
                com.twitter.sdk.android.core.f fVar2 = fVar.c;
                fVar2.d();
                for (com.twitter.sdk.android.core.p pVar : Collections.unmodifiableMap(fVar2.c).values()) {
                    fVar.e.getClass();
                    com.twitter.sdk.android.core.p pVar2 = pVar;
                    TwitterAuthConfig twitterAuthConfig = com.twitter.sdk.android.core.n.b().d;
                    if (pVar2 == null) {
                        throw new IllegalArgumentException("Session must not be null.");
                    }
                    x.a aVar = new x.a();
                    aVar.a(new us1.d(pVar2, twitterAuthConfig));
                    x xVar = new x(aVar);
                    ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                    Retrofit.a aVar2 = new Retrofit.a();
                    aVar2.b = xVar;
                    aVar2.a("https://api.twitter.com");
                    aVar2.d.add(q12.a.d(new GsonBuilder().registerTypeAdapterFactory(new SafeListAdapter()).registerTypeAdapterFactory(new SafeMapAdapter()).registerTypeAdapter(com.twitter.sdk.android.core.models.c.class, new com.twitter.sdk.android.core.models.d()).create()));
                    Retrofit retrofitB = aVar2.b();
                    if (!concurrentHashMap.contains(AccountService.class)) {
                        concurrentHashMap.putIfAbsent(AccountService.class, retrofitB.b(AccountService.class));
                    }
                    AccountService accountService = (AccountService) concurrentHashMap.get(AccountService.class);
                    try {
                        Boolean bool = Boolean.TRUE;
                        Boolean bool2 = Boolean.FALSE;
                        accountService.verifyCredentials(bool, bool2, bool2).execute();
                    } catch (IOException | RuntimeException unused) {
                    }
                }
                ts1.f.a aVar3 = fVar.a;
                fVar.b.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                synchronized (aVar3) {
                    aVar3.a = false;
                    aVar3.b = jCurrentTimeMillis;
                }
                return;
        }
    }
}
