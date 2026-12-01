package ct0;

import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class a implements b61.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f50449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.aliexpress.module.myae.floors.ahewaterfall.a.AbstractC0278a.C0279a f50450b;

    public /* synthetic */ a(e eVar, com.aliexpress.module.myae.floors.ahewaterfall.a.AbstractC0278a.C0279a c0279a) {
        this.f50449a = eVar;
        this.f50450b = c0279a;
    }

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        e.a(this.f50450b, businessResult, this.f50449a);
    }
}
