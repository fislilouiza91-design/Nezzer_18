package androidx.browser.customtabs;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.support.customtabs.ICustomTabsService;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class e implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public Context f1303a;

    public class a extends c {
    }

    public abstract void a(@NonNull ComponentName componentName, @NonNull a aVar);

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(@NonNull ComponentName componentName, @NonNull IBinder iBinder) {
        if (this.f1303a == null) {
            throw new IllegalStateException("Custom Tabs Service connected before an applicationcontext has been provided.");
        }
        a(componentName, new a(ICustomTabsService.Stub.asInterface(iBinder), componentName));
    }
}
