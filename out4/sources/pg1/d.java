package pg1;

import android.hardware.SensorManager;
import androidx.annotation.RestrictTo;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class d {

    @Nullable
    public static SensorManager c;

    @Nullable
    public static h d;

    @Nullable
    public static String e;
    public static volatile boolean h;

    @NotNull
    public static final d a = new d();

    @NotNull
    public static final i b = new i();

    @NotNull
    public static final AtomicBoolean f = new AtomicBoolean(true);

    @NotNull
    public static final AtomicBoolean g = new AtomicBoolean(false);

    @JvmStatic
    @NotNull
    public static final String a() {
        if (dh1.a.b(d.class)) {
            return null;
        }
        try {
            if (e == null) {
                e = UUID.randomUUID().toString();
            }
            String str = e;
            if (str != null) {
                return str;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        } catch (Throwable th) {
            dh1.a.a(d.class, th);
            return null;
        }
    }
}
