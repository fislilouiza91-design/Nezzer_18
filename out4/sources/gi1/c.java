package gi1;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public final class c {
    public static final c b;

    @Nullable
    public b a;

    static {
        c cVar = new c();
        cVar.a = null;
        b = cVar;
    }

    @NonNull
    @KeepForSdk
    public static b a(@NonNull Context context) {
        b bVar;
        c cVar = b;
        synchronized (cVar) {
            try {
                if (cVar.a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    cVar.a = new b(context);
                }
                bVar = cVar.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }
}
