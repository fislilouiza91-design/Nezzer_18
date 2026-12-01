package tj1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f69359a;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        com.google.android.play.core.appupdate.e eVar = (com.google.android.play.core.appupdate.e) this.f69359a;
        eVar.getClass();
        if (!context.getPackageName().equals(intent.getStringExtra("package.name"))) {
            eVar.f69360a.a("ListenerRegistryBroadcastReceiver received broadcast for third party app: %s", intent.getStringExtra("package.name"));
            return;
        }
        eVar.f69360a.a("List of extras in received intent:", new Object[0]);
        for (String str : intent.getExtras().keySet()) {
            eVar.f69360a.a("Key: %s; value: %s", str, intent.getExtras().get(str));
        }
        i iVar = eVar.f69360a;
        iVar.a("List of extras in received intent needed by fromUpdateIntent:", new Object[0]);
        iVar.a("Key: %s; value: %s", "install.status", Integer.valueOf(intent.getIntExtra("install.status", 0)));
        iVar.a("Key: %s; value: %s", "error.code", Integer.valueOf(intent.getIntExtra("error.code", 0)));
        uj1.b bVar = new uj1.b(intent.getStringExtra("package.name"), intent.getLongExtra("bytes.downloaded", 0L), intent.getLongExtra("total.bytes.to.download", 0L), intent.getIntExtra("install.status", 0), intent.getIntExtra("error.code", 0));
        eVar.f69360a.a("ListenerRegistryBroadcastReceiver.onReceive: %s", bVar);
        synchronized (eVar) {
            Iterator it = new HashSet(eVar.f69363d).iterator();
            while (it.hasNext()) {
                ((vj1.a) it.next()).a(bVar);
            }
        }
    }
}
