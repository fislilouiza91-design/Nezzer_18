package od0;

import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.bean.ImageSet;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ FragmentActivity a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ ImageSet c;
    public final /* synthetic */ c d;

    public e(c cVar, FragmentActivity fragmentActivity, ArrayList arrayList, ImageSet imageSet) {
        this.d = cVar;
        this.a = fragmentActivity;
        this.b = arrayList;
        this.c = imageSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1215411651")) {
            iSurgeon.surgeon$dispatch("-1215411651", new Object[]{this});
            return;
        }
        if (this.a.isDestroyed()) {
            return;
        }
        c cVar = this.d;
        c.b bVar = cVar.c;
        if (bVar != null) {
            bVar.providerMediaItems(this.b, this.c);
        }
        j2.a aVar = cVar.b;
        if (aVar != null) {
            aVar.a(2);
        }
    }
}
