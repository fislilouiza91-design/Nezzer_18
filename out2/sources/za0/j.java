package za0;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.j0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // za0.a
    public final boolean G() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1768277795")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1768277795", new Object[]{this})).booleanValue();
        }
        Lifecycle.State state = j0.i.f.d;
        boolean zIsAtLeast = state.isAtLeast(Lifecycle.State.STARTED);
        state.toString();
        return zIsAtLeast;
    }

    @Override // za0.c
    public final /* synthetic */ Context getApplication() {
        throw null;
    }
}
