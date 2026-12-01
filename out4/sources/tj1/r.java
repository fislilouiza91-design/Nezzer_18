package tj1;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r implements ServiceConnection {
    public final /* synthetic */ s a;

    public /* synthetic */ r(s sVar) {
        this.a = sVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        s sVar = this.a;
        sVar.b.c("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        sVar.a().post(new p(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        s sVar = this.a;
        sVar.b.c("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        sVar.a().post(new q(this));
    }
}
