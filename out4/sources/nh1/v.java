package nh1;

import android.content.Context;
import com.google.android.datatransport.runtime.time.Monotonic;
import com.google.android.datatransport.runtime.time.WallTime;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Singleton
public final class v {
    public static volatile k e;
    public final vh1.a a;
    public final vh1.a b;
    public final rh1.d c;
    public final sh1.f d;

    @Inject
    public v(@WallTime vh1.a aVar, @Monotonic vh1.a aVar2, rh1.d dVar, sh1.f fVar, sh1.i iVar) {
        this.a = aVar;
        this.b = aVar2;
        this.c = dVar;
        this.d = fVar;
        iVar.getClass();
        iVar.a.execute(new a5.b(iVar, 7));
    }

    public static v a() {
        k kVar = e;
        if (kVar != null) {
            return (v) kVar.f.get();
        }
        throw new IllegalStateException("Not initialized!");
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (v.class) {
                try {
                    if (e == null) {
                        k.a aVar = new k.a();
                        context.getClass();
                        aVar.a = context;
                        e = aVar.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
