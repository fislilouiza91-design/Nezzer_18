package ng1;

import com.facebook.appevents.AccessTokenAppIdPair;
import com.facebook.appevents.PersistedEvents;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j {
    public static final /* synthetic */ int a = 0;

    static {
        new j();
    }

    @JvmStatic
    public static final synchronized void a(@NotNull AccessTokenAppIdPair accessTokenAppIdPair, @NotNull s sVar) {
        if (dh1.a.b(j.class)) {
            return;
        }
        try {
            int i = com.facebook.appevents.internal.f.a;
            PersistedEvents persistedEventsA = d.a();
            persistedEventsA.addEvents(accessTokenAppIdPair, sVar.c());
            d.b(persistedEventsA);
        } catch (Throwable th) {
            dh1.a.a(j.class, th);
        }
    }

    @JvmStatic
    public static final synchronized void b(@NotNull c cVar) {
        if (dh1.a.b(j.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.i.f(cVar, "eventsToPersist");
            int i = com.facebook.appevents.internal.f.a;
            PersistedEvents persistedEventsA = d.a();
            for (AccessTokenAppIdPair accessTokenAppIdPair : cVar.e()) {
                s sVarB = cVar.b(accessTokenAppIdPair);
                if (sVarB == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                persistedEventsA.addEvents(accessTokenAppIdPair, sVarB.c());
            }
            d.b(persistedEventsA);
        } catch (Throwable th) {
            dh1.a.a(j.class, th);
        }
    }
}
