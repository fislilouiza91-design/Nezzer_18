package com.alibaba.aliexpresshd.home.manager;

import android.util.Pair;
import android.widget.ImageView;
import com.ahe.android.hybridengine.AHERootView;
import com.aliexpress.android.aeaicart.repo.requestqueue.CartRequestQueueManager;
import com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideFragmentV3;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10399c;

    public /* synthetic */ q(Object obj, Object obj2, int i12) {
        this.f10397a = i12;
        this.f10398b = obj;
        this.f10399c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10397a) {
            case 0:
                r.c((p) this.f10398b, (ImageView) this.f10399c);
                break;
            case 1:
                CartRequestQueueManager.b((CartRequestQueueManager) this.f10398b, (com.aliexpress.android.aeaicart.repo.requestqueue.c) this.f10399c);
                break;
            case 2:
                ArrayList<Pair> arrayList = (ArrayList) this.f10398b;
                com.facebook.t requests = (com.facebook.t) this.f10399c;
                kotlin.jvm.internal.i.f(requests, "$requests");
                for (Pair pair : arrayList) {
                    GraphRequest.b bVar = (GraphRequest.b) pair.first;
                    Object obj = pair.second;
                    kotlin.jvm.internal.i.e(obj, "pair.second");
                    bVar.a((GraphResponse) obj);
                }
                Iterator it = requests.f42927d.iterator();
                while (it.hasNext()) {
                    ((com.facebook.t.a) it.next()).a(requests);
                }
                break;
            case 3:
                hs0.g.a((hs0.g) this.f10398b, (String) this.f10399c);
                break;
            default:
                s61.i.d((AHERootView) this.f10398b, (SkyLoginRegisterGuideFragmentV3) this.f10399c);
                break;
        }
    }
}
