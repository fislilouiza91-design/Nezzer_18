package ct0;

import com.aliexpress.module.cart.dynamic_island.data.IslandAtmos;
import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class c implements b61.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f50454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f50455c;

    public /* synthetic */ c(Object obj, Object obj2, int i12) {
        this.f50453a = i12;
        this.f50454b = obj;
        this.f50455c = obj2;
    }

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        switch (this.f50453a) {
            case 0:
                e.b((com.aliexpress.module.myae.floors.ahewaterfall.a.AbstractC0278a.C0279a) this.f50454b, businessResult, (e) this.f50455c);
                break;
            default:
                vl0.a.Q2((vl0.a) this.f50454b, (IslandAtmos) this.f50455c, businessResult);
                break;
        }
    }
}
