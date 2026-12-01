package gx0;

import com.aliexpress.module.placeorder.service.internal.AECmdPlaceOrderSemiDisplay;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class a implements b61.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HashMap f54085a;

    public /* synthetic */ a(HashMap map) {
        this.f54085a = map;
    }

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        AECmdPlaceOrderSemiDisplay.run$lambda$2$lambda$1(this.f54085a, businessResult);
    }
}
