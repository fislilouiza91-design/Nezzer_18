package xd0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import ug0.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements d61.f.a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ i b;

    public d(i iVar, ArrayList arrayList) {
        this.b = iVar;
        this.a = arrayList;
    }

    public final Object run(d61.f.b bVar) {
        ArrayList arrayList = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "642900060")) {
            return (String) iSurgeon.surgeon$dispatch("642900060", new Object[]{this, bVar});
        }
        try {
            d61.f.e eVar = (d61.f.e) bVar;
            if (eVar.isCancelled()) {
                return null;
            }
            CountDownLatch countDownLatch = new CountDownLatch(arrayList.size());
            for (int i = 0; i < arrayList.size() && !eVar.isCancelled(); i++) {
                i iVar = this.b;
                if (i < 0 || i >= arrayList.size()) {
                    i.b(iVar, countDownLatch);
                } else {
                    String str = (String) arrayList.get(i);
                    if (m.f(str) || !new File(str).exists()) {
                        i.b(iVar, countDownLatch);
                        i.c(iVar, str, "-20002");
                    } else if (iVar.a(str)) {
                        i.b(iVar, countDownLatch);
                    } else {
                        i.g(iVar, str, new c(this, str, countDownLatch));
                    }
                }
            }
            return null;
        } catch (Exception e) {
            l.c("UploadMutliPhotoTaskWithNSUpload3", ah1.d.a(e, new StringBuilder("upload failed submit task ")), new Object[0]);
            return e.getMessage();
        }
    }
}
