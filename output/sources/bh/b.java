package bh;

import aj1.j;
import com.alibaba.aliexpresshd.receiver.SystemBroadcastReceiver;
import com.alibaba.global.verifysdk.VerifyEntryViewModel$refresh$4;
import com.alibaba.global.verifysdk.c;
import com.aliexpress.module.cart.engine.utils.PdpPreloadManager;
import com.aliexpress.module.cart.engine.utils.PdpPreloadManager$batchTrigger$3;
import com.taobao.accs.utl.UTMini;
import d61.f;
import java.io.Serializable;
import java.util.HashMap;
import yu1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class b implements f.a, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Serializable f5919b;

    public /* synthetic */ b(Serializable serializable, int i12) {
        this.f5918a = i12;
        this.f5919b = serializable;
    }

    @Override // yu1.g
    public void accept(Object obj) {
        switch (this.f5918a) {
            case 1:
                c.P0((VerifyEntryViewModel$refresh$4) this.f5919b, obj);
                break;
            default:
                PdpPreloadManager.c((PdpPreloadManager$batchTrigger$3) this.f5919b, obj);
                break;
        }
    }

    @Override // d61.f.a
    public Object run(f.b bVar) {
        int i12 = SystemBroadcastReceiver.f10935a;
        j.d(UTMini.PAGE_AGOO, "DeviceEventReport", (HashMap) this.f5919b);
        return null;
    }
}
