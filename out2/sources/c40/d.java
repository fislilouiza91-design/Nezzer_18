package c40;

import android.content.Context;
import android.widget.Toast;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1110840854")) {
            iSurgeon.surgeon$dispatch("1110840854", new Object[]{this});
        } else {
            Toast.makeText((Context) com.aidc.immortal.a.a, (CharSequence) "ae_global_houyi config update", 1).show();
        }
    }
}
