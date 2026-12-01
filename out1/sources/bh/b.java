package bh;

import aj1.j;
import com.alibaba.aliexpresshd.receiver.SystemBroadcastReceiver;
import com.alibaba.global.verifysdk.VerifyEntryViewModel$refresh$4;
import com.alibaba.global.verifysdk.c;
import com.aliexpress.module.cart.engine.utils.PdpPreloadManager;
import d61.f;
import java.io.Serializable;
import java.util.HashMap;
import yu1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class b implements f.a, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Serializable f4545b;

    public /* synthetic */ b(Serializable serializable, int i10) {
        this.f4544a = i10;
        this.f4545b = serializable;
    }

    public void accept(Object obj) {
        switch (this.f4544a) {
            case 1:
                c.P0((VerifyEntryViewModel$refresh$4) this.f4545b, obj);
                break;
            default:
                PdpPreloadManager.c(this.f4545b, obj);
                break;
        }
    }

    public Object run(f.b bVar) {
        int i10 = SystemBroadcastReceiver.f8828a;
        j.d("Page_Push", "DeviceEventReport", (HashMap) this.f4545b);
        return null;
    }
}
