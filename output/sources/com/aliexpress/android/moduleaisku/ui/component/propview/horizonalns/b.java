package com.aliexpress.android.moduleaisku.ui.component.propview.horizonalns;

import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.w.counter.signup.WSignUpCounterRepository;
import kv1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements b61.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22702c;

    public /* synthetic */ b(Object obj, Object obj2, int i12) {
        this.f22700a = i12;
        this.f22701b = obj;
        this.f22702c = obj2;
    }

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        switch (this.f22700a) {
            case 0:
                AISkuNSSKUPropertyValuesViewV2.b((AISkuNSSKUPropertyValuesViewV2) this.f22701b, (String) this.f22702c, businessResult);
                break;
            default:
                WSignUpCounterRepository.WSignUpCounterDatSource.g((l) this.f22701b, (WSignUpCounterRepository.WSignUpCounterDatSource) this.f22702c, businessResult);
                break;
        }
    }
}
