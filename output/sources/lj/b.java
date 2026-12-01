package lj;

import com.aliexpress.module.share.ui.ShareDialogFragmentV3;
import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class b implements b61.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f61162b;

    public /* synthetic */ b(Object obj, int i12) {
        this.f61161a = i12;
        this.f61162b = obj;
    }

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        switch (this.f61161a) {
            case 0:
                d.a((com.alibaba.global.verifysdk.base.d.a) this.f61162b, businessResult);
                break;
            default:
                ShareDialogFragmentV3.H2((ShareDialogFragmentV3) this.f61162b, businessResult);
                break;
        }
    }
}
