package od0;

import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ FragmentActivity a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ c c;

    public d(c cVar, FragmentActivity fragmentActivity, ArrayList arrayList) {
        this.c = cVar;
        this.a = fragmentActivity;
        this.b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "592042812")) {
            iSurgeon.surgeon$dispatch("592042812", new Object[]{this});
        } else {
            if (this.a.isDestroyed()) {
                return;
            }
            c cVar = this.c;
            cVar.i.a(this.b);
            cVar.i = null;
        }
    }
}
