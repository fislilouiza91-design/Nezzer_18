package uo1;

import androidx.p004lifecycle.f0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import lm1.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements f0<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<j> f70904a;

    public static class a {
    }

    public static class b {
    }

    public e(j jVar) {
        this.f70904a = new WeakReference<>(jVar);
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1630749908")) {
            iSurgeon.surgeon$dispatch("-1630749908", new Object[]{this, obj});
            return;
        }
        j jVar = this.f70904a.get();
        if (jVar == null) {
            return;
        }
        if (obj instanceof Boolean) {
            if (((Boolean) obj).booleanValue()) {
                jVar.showLoading();
                return;
            } else {
                jVar.hideLoading();
                return;
            }
        }
        if (obj instanceof a) {
            ((a) obj).getClass();
            jVar.hideLoading(true);
        } else if (obj instanceof b) {
            ((b) obj).getClass();
            jVar.showLoading(false);
        }
    }
}
