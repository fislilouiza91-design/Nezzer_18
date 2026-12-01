package ug1;

import androidx.annotation.RestrictTo;
import com.facebook.appevents.ondeviceprocessing.RemoteServiceWrapper;
import com.facebook.internal.p0;
import com.facebook.p;
import java.util.Set;
import kotlin.collections.o;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class a {

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final Set<String> b = o.A(new String[]{"fb_mobile_purchase", "StartTrial", "Subscribe"});

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Class<ug1.a>, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    @JvmStatic
    public static final boolean a() {
        ?? r0;
        ?? BooleanValue = a.class;
        if (dh1.a.b(BooleanValue)) {
            return false;
        }
        try {
            if (p.g(p.a()) || p0.y()) {
                return false;
            }
            RemoteServiceWrapper remoteServiceWrapper = RemoteServiceWrapper.a;
            if (dh1.a.b(RemoteServiceWrapper.class)) {
                r0 = 0;
            } else {
                try {
                    if (RemoteServiceWrapper.b == null) {
                        RemoteServiceWrapper.b = Boolean.valueOf(RemoteServiceWrapper.a.a(p.a()) != null);
                    }
                    Boolean bool = RemoteServiceWrapper.b;
                    if (bool == null) {
                        r0 = 0;
                    } else {
                        BooleanValue = bool.booleanValue();
                    }
                } catch (Throwable th) {
                    dh1.a.a(RemoteServiceWrapper.class, th);
                }
            }
            if (r0 != 0) {
                r0 = BooleanValue;
                return true;
            }
            r0 = BooleanValue;
            return false;
        } catch (Throwable th2) {
            dh1.a.a(BooleanValue, th2);
            return false;
        }
    }
}
