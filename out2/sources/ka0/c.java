package ka0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;
import ha0.h;
import java.util.Map;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends ha0.a<d> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // ha0.a
    public final void a(ha0.b bVar, h hVar) {
        d dVar = (d) bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1910853925")) {
            iSurgeon.surgeon$dispatch("1910853925", new Object[]{this, dVar, hVar});
            return;
        }
        i.g(dVar, "input");
        b bVar2 = new b(dVar.f(), dVar.f(), "1.0", NetType.POST);
        Map<String, String> mapC = dVar.c();
        if (mapC != null) {
            for (Map.Entry<String, String> entry : mapC.entrySet()) {
                bVar2.putRequest(entry.getKey(), entry.getValue());
            }
        }
        bVar2.asyncRequest(new a(hVar));
    }
}
