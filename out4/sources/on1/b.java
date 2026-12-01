package on1;

import android.view.View;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.Glide;
import com.bumptech.glide.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // on1.e
    public final void b(@NonNull androidx.collection.a<String, Object> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1396474898")) {
            iSurgeon.surgeon$dispatch("1396474898", new Object[]{this, aVar});
            return;
        }
        j jVarWith = Glide.with((View) this.a);
        for (int i = 0; i < aVar.size(); i++) {
            Object objValueAt = aVar.valueAt(i);
            if (objValueAt instanceof com.bumptech.glide.request.d) {
                qn1.b bVar = new qn1.b();
                bVar.i((com.bumptech.glide.request.d) objValueAt);
                jVarWith.m(bVar);
            }
        }
    }
}
