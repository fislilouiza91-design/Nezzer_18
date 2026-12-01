package uo1;

import androidx.p004lifecycle.f0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.ToastUtil;
import java.lang.ref.WeakReference;
import lm1.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i implements f0<h> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<k> f70913a;

    public i(k kVar) {
        this.f70913a = new WeakReference<>(kVar);
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(h hVar) {
        h hVar2 = hVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1283041313")) {
            iSurgeon.surgeon$dispatch("-1283041313", new Object[]{this, hVar2});
            return;
        }
        k kVar = this.f70913a.get();
        if (kVar == null) {
            return;
        }
        boolean z12 = hVar2.f70911c;
        ToastUtil.ToastType toastType = hVar2.f70912d;
        if (z12) {
            kVar.showToast(hVar2.f70910b, 0, toastType);
        } else {
            kVar.showToast(hVar2.f70909a, 0, toastType);
        }
    }
}
