package td0;

import android.graphics.Bitmap;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a<T> implements d61.f.a<kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ b a;
    public final /* synthetic */ Bitmap b;

    public a(b bVar, Bitmap bitmap) {
        this.a = bVar;
        this.b = bitmap;
    }

    public final Object run(d61.f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "515341559")) {
            iSurgeon.surgeon$dispatch("515341559", new Object[]{this, bVar});
        } else {
            b bVar2 = this.a;
            String strA = c.a.a(bVar2.d, this.b, String.valueOf(bVar2.e.hashCode()));
            com.aliexpress.component.photopickerv2.activity.d.a aVar = bVar2.f;
            if (strA != null) {
                aVar.b(strA);
            } else {
                aVar.a();
            }
        }
        return kotlin.l.a;
    }
}
