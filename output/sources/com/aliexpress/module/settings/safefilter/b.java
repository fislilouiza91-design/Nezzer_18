package com.aliexpress.module.settings.safefilter;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.settings.privacy.pojo.MinorVerificationStatusResult;
import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b implements b61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.aliexpress.module.settings.r f35231a;

    public b(com.aliexpress.module.settings.r rVar) {
        this.f35231a = rVar;
    }

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        boolean zIsVerifiedValid = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "312500543")) {
            iSurgeon.surgeon$dispatch("312500543", new Object[]{this, businessResult});
            return;
        }
        if (businessResult != null && businessResult.isSuccessful() && (businessResult.getData() instanceof MinorVerificationStatusResult)) {
            zIsVerifiedValid = ((MinorVerificationStatusResult) businessResult.getData()).isVerifiedValid();
        }
        StringBuilder sbA = sf.g.a("onBusinessResult, verifiedValid: ", ", result getData: ", zIsVerifiedValid);
        sbA.append(businessResult == null ? null : businessResult.getData());
        u.a("MinorVerificationStatusHelper", sbA.toString());
        this.f35231a.a(zIsVerifiedValid);
    }
}
