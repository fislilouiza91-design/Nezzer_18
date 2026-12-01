package gi1;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f53728b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public b f53729a;

    static {
        c cVar = new c();
        cVar.f53729a = null;
        f53728b = cVar;
    }

    @NonNull
    @KeepForSdk
    public static b a(@NonNull Context context) {
        b bVar;
        c cVar = f53728b;
        synchronized (cVar) {
            try {
                if (cVar.f53729a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    cVar.f53729a = new b(context);
                }
                bVar = cVar.f53729a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bVar;
    }
}
