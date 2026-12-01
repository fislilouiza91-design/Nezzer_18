package bh;

import android.content.Context;
import android.os.Build;
import com.alibaba.aliexpresshd.receiver.SystemBroadcastReceiver;
import com.alibaba.global.verifysdk.VerifyEntryViewModel$refresh$3;
import com.alibaba.global.verifysdk.c;
import com.aliexpress.module.cart.engine.utils.PdpPreloadManager;
import com.aliexpress.module.settings.safefilter.SafetyFilterForBrCpfActivity;
import com.aliexpress.module.settings.safefilter.d;
import d61.f;
import dh.o;
import yu1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements f.a, g, d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4543b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f4542a = i10;
        this.f4543b = obj;
    }

    public void a(String str) {
        SafetyFilterForBrCpfActivity safetyFilterForBrCpfActivity = (SafetyFilterForBrCpfActivity) this.f4543b;
        safetyFilterForBrCpfActivity.h = str;
        safetyFilterForBrCpfActivity.A(safetyFilterForBrCpfActivity.a, safetyFilterForBrCpfActivity.s);
        if (safetyFilterForBrCpfActivity.a.hasFocus()) {
            safetyFilterForBrCpfActivity.w();
        }
    }

    public void accept(Object obj) {
        switch (this.f4542a) {
            case 1:
                c.O0((VerifyEntryViewModel$refresh$3) this.f4543b, obj);
                break;
            default:
                PdpPreloadManager.b((PdpPreloadManager.batchTrigger.2) this.f4543b, obj);
                break;
        }
    }

    public Object run(f.b bVar) {
        int i10 = SystemBroadcastReceiver.f8828a;
        Context context = (Context) this.f4543b;
        xg.g.q(context);
        if (Build.VERSION.SDK_INT < 23 || o.g(context)) {
            return null;
        }
        o.k(context);
        return null;
    }
}
