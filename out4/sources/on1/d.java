package on1;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // on1.e
    public final void b(@NonNull androidx.collection.a<String, Object> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1850685484")) {
            iSurgeon.surgeon$dispatch("1850685484", new Object[]{this, aVar});
            return;
        }
        for (int i = 0; i < aVar.size(); i++) {
            Object objValueAt = aVar.valueAt(i);
            if (objValueAt instanceof qe.e) {
                ((qe.e) objValueAt).d();
            }
        }
    }
}
