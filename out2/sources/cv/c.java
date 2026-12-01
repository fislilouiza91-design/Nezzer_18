package cv;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.AESreFlash;
import com.aliexpress.android.aeflash.utils.i;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    @NotNull
    public static final ArrayList<b> b = new ArrayList<>();

    public final void a(@NotNull a aVar) {
        b next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1148709806")) {
            iSurgeon.surgeon$dispatch("1148709806", new Object[]{this, aVar});
            return;
        }
        aVar.h(i.a.d());
        ArrayList<b> arrayList = b;
        Iterator<b> it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!next.e(aVar));
        b bVar = next;
        if (bVar == null) {
            bVar = new b(aVar.b());
        }
        arrayList.add(bVar);
        bVar.a(aVar);
        AESreFlash.f.a().c(bVar);
    }
}
