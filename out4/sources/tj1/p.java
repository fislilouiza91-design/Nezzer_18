package tj1;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.play.core.appupdate.internal.zze;
import com.google.android.play.core.appupdate.internal.zzf;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p extends j {
    public final /* synthetic */ IBinder b;
    public final /* synthetic */ r c;

    public p(r rVar, IBinder iBinder) {
        this.c = rVar;
        this.b = iBinder;
    }

    @Override // tj1.j
    public final void a() {
        r rVar = this.c;
        zzf zzfVarZzb = zze.zzb(this.b);
        s sVar = rVar.a;
        sVar.m = zzfVarZzb;
        sVar.b.c("linkToDeath", new Object[0]);
        try {
            sVar.m.asBinder().linkToDeath(sVar.j, 0);
        } catch (RemoteException e) {
            sVar.b.b(e, "linkToDeath failed", new Object[0]);
        }
        sVar.g = false;
        Iterator it = sVar.d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        sVar.d.clear();
    }
}
