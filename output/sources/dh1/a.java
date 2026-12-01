package dh1;

import ah1.b;
import com.facebook.d0;
import com.facebook.internal.instrument.InstrumentData;
import com.facebook.p;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set<Object> f51358a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f51359b;

    @JvmStatic
    public static final void a(@NotNull Object o11, @Nullable Throwable th2) {
        i.f(o11, "o");
        if (f51359b) {
            f51358a.add(o11);
            p pVar = p.f42882a;
            if (d0.c()) {
                b.a(th2);
                InstrumentData.a.b(th2, InstrumentData.Type.CrashShield).b();
            }
        }
    }

    @JvmStatic
    public static final boolean b(@NotNull Object o11) {
        i.f(o11, "o");
        return f51358a.contains(o11);
    }
}
