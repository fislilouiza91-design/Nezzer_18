package com.aliexpress.android.abtest.v2;

import android.app.Application;
import com.aliexpress.android.abtest.v2.model.NewExperimentItem;
import com.aliexpress.android.aeflash.health.HealthWatcher;
import com.aliexpress.android.aesearch.recommend.common.testhost.CommonRecommendTestHostFragment;
import com.aliexpress.module.home.v4.viewholder.ANCVenueEntranceViewHolderV2;
import com.aliexpress.sky.user.manager.z;
import java.util.LinkedHashMap;
import tu.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16417b;

    public /* synthetic */ d(Object obj, int i12) {
        this.f16416a = i12;
        this.f16417b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f16416a) {
            case 0:
                e.b((NewExperimentItem) this.f16417b);
                break;
            case 1:
                HealthWatcher.a.c((LinkedHashMap) this.f16417b);
                break;
            case 2:
                ((CommonRecommendTestHostFragment) this.f16417b).K2();
                break;
            case 3:
                ANCVenueEntranceViewHolderV2.k0((ANCVenueEntranceViewHolderV2) this.f16417b);
                break;
            case 4:
                super/*com.aliexpress.framework.AlgBaseActivity*/.finish();
                break;
            case 5:
                z.h((Application) this.f16417b);
                break;
            case 6:
                hs0.d.b((hs0.d.c) this.f16417b);
                break;
            default:
                i.a((i) this.f16417b);
                break;
        }
    }
}
