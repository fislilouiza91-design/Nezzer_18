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
    public static final Set<Object> a = Collections.newSetFromMap(new WeakHashMap());
    public static boolean b;

    @JvmStatic
    public static final void a(@NotNull Object obj, @Nullable Throwable th) {
        i.f(obj, "o");
        if (b) {
            a.add(obj);
            p pVar = p.a;
            if (d0.c()) {
                b.a(th);
                InstrumentData.a.b(th, InstrumentData.Type.CrashShield).b();
            }
        }
    }

    @JvmStatic
    public static final boolean b(@NotNull Object obj) {
        i.f(obj, "o");
        return a.contains(obj);
    }
}
