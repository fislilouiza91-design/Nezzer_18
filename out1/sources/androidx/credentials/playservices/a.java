package androidx.credentials.playservices;

import com.alibaba.global.verifysdk.password.PasswordViewModel;
import com.alibaba.global.verifysdk.password.PasswordViewModel$submit$4;
import com.aliexpress.android.aeaicart.service.AiCartDIServiceImpl;
import com.aliexpress.module.shippingmethod.v2.engine.ShipTrackingSource;
import java.util.Map;
import kv1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements xi1.e, yu1.g, zg0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2095b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f2094a = i10;
        this.f2095b = obj;
    }

    public void accept(Object obj) {
        switch (this.f2094a) {
            case 1:
                PasswordViewModel.S0((PasswordViewModel$submit$4) this.f2095b, obj);
                break;
            default:
                com.aliexpress.module.shippingmethod.v2.engine.g.M((ShipTrackingSource.loadData.1) this.f2095b, obj);
                break;
        }
    }

    public void onConfigUpdate(String str, Map map) {
        AiCartDIServiceImpl.a((AiCartDIServiceImpl) this.f2095b, str, map);
    }

    public void onSuccess(Object obj) {
        CredentialProviderPlayServicesImpl.onClearCredential$lambda$0((l) this.f2095b, obj);
    }
}
