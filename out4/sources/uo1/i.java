package uo1;

import androidx.lifecycle.f0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.ToastUtil;
import java.lang.ref.WeakReference;
import lm1.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i implements f0<h> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final WeakReference<k> a;

    public i(k kVar) {
        this.a = new WeakReference<>(kVar);
    }

    public final void onChanged(Object obj) {
        h hVar = (h) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1283041313")) {
            iSurgeon.surgeon$dispatch("-1283041313", new Object[]{this, hVar});
            return;
        }
        k kVar = this.a.get();
        if (kVar == null) {
            return;
        }
        boolean z = hVar.c;
        ToastUtil.ToastType toastType = hVar.d;
        if (z) {
            kVar.showToast(hVar.b, 0, toastType);
        } else {
            kVar.showToast(hVar.a, 0, toastType);
        }
    }
}
