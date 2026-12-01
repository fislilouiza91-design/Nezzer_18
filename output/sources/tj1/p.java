package tj1;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.play.core.appupdate.internal.zze;
import com.google.android.play.core.appupdate.internal.zzf;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IBinder f69374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f69375c;

    public p(r rVar, IBinder iBinder) {
        this.f69375c = rVar;
        this.f69374b = iBinder;
    }

    @Override // tj1.j
    public final void a() {
        r rVar = this.f69375c;
        zzf zzfVarZzb = zze.zzb(this.f69374b);
        s sVar = rVar.f69377a;
        sVar.f69391m = zzfVarZzb;
        sVar.f69380b.c("linkToDeath", new Object[0]);
        try {
            sVar.f69391m.asBinder().linkToDeath(sVar.f69388j, 0);
        } catch (RemoteException e12) {
            sVar.f69380b.b(e12, "linkToDeath failed", new Object[0]);
        }
        sVar.f69385g = false;
        Iterator it = sVar.f69382d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        sVar.f69382d.clear();
    }
}
