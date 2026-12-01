package androidx.browser.customtabs;

import android.content.ComponentName;
import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f1298b;

    public b(Context context) {
        this.f1298b = context;
    }

    @Override // androidx.browser.customtabs.e
    public final void a(@NonNull ComponentName componentName, @NonNull e.a aVar) {
        try {
            aVar.f1299a.warmup(0L);
        } catch (RemoteException unused) {
        }
        this.f1298b.unbindService(this);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
