package sg1;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.facebook.AuthenticationTokenClaims;
import com.facebook.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements ServiceConnection {
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(@NotNull ComponentName componentName, @NotNull IBinder iBinder) {
        kotlin.jvm.internal.i.f(componentName, AuthenticationTokenClaims.JSON_KEY_NAME);
        kotlin.jvm.internal.i.f(iBinder, "service");
        d dVar = d.a;
        g gVar = g.a;
        Context contextA = p.a();
        Object objH = null;
        if (!dh1.a.b(g.class)) {
            try {
                objH = g.a.h(contextA, "com.android.vending.billing.IInAppBillingService$Stub", "asInterface", null, new Object[]{iBinder});
            } catch (Throwable th) {
                dh1.a.a(g.class, th);
            }
        }
        d.h = objH;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(@NotNull ComponentName componentName) {
        kotlin.jvm.internal.i.f(componentName, AuthenticationTokenClaims.JSON_KEY_NAME);
    }
}
