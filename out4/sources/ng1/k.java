package ng1;

import android.content.Context;
import java.util.UUID;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k {
    @JvmStatic
    @NotNull
    public static String a(@NotNull Context context) {
        kotlin.jvm.internal.i.f(context, "context");
        if (l.a() == null) {
            synchronized (l.c()) {
                try {
                    if (l.a() == null) {
                        String string = context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString("anonymousAppDeviceGUID", null);
                        if (!dh1.a.b(l.class)) {
                            try {
                                l.f = string;
                            } catch (Throwable th) {
                                dh1.a.a(l.class, th);
                            }
                        }
                        if (l.a() == null) {
                            UUID uuidRandomUUID = UUID.randomUUID();
                            kotlin.jvm.internal.i.e(uuidRandomUUID, "randomUUID()");
                            String strL = kotlin.jvm.internal.i.l(uuidRandomUUID, "XZ");
                            if (!dh1.a.b(l.class)) {
                                try {
                                    l.f = strL;
                                } catch (Throwable th2) {
                                    dh1.a.a(l.class, th2);
                                }
                            }
                            context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putString("anonymousAppDeviceGUID", l.a()).apply();
                        }
                    }
                    kotlin.l lVar = kotlin.l.a;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        String strA = l.a();
        if (strA != null) {
            return strA;
        }
        throw new IllegalStateException("Required value was null.");
    }
}
