package u70;

import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b<T> implements f0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ d0<com.alibaba.arch.lifecycle.b<Object>> a;

    public b(d0<com.alibaba.arch.lifecycle.b<Object>> d0Var) {
        this.a = d0Var;
    }

    public final void onChanged(Object obj) {
        com.alibaba.arch.lifecycle.b bVar = (com.alibaba.arch.lifecycle.b) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1200537770")) {
            iSurgeon.surgeon$dispatch("1200537770", new Object[]{this, bVar});
        } else {
            this.a.m(bVar);
        }
    }
}
