package ct0;

import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class b implements b61.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f50451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.aliexpress.module.myae.floors.ahewaterfall.a.AbstractC0278a.C0279a f50452b;

    public /* synthetic */ b(e eVar, com.aliexpress.module.myae.floors.ahewaterfall.a.AbstractC0278a.C0279a c0279a) {
        this.f50451a = eVar;
        this.f50452b = c0279a;
    }

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        e.c(this.f50452b, businessResult, this.f50451a);
    }
}
