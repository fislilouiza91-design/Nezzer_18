package com.alibaba.global.payment.ui.viewholder2;

import com.aliexpress.w.library.page.setting.rep.SettingRepository;
import com.aliexpress.w.library.page.setting.rep.SettingRepository$getStartData$1$1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class q0 implements androidx.p004lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13752b;

    public /* synthetic */ q0(Object obj, int i12) {
        this.f13751a = i12;
        this.f13752b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f13751a) {
            case 0:
                PaymentResultFooterOperationViewHolder.W((PaymentResultFooterOperationViewHolder) this.f13752b, (String) obj);
                break;
            default:
                SettingRepository.a((SettingRepository$getStartData$1$1) this.f13752b, obj);
                break;
        }
    }
}
