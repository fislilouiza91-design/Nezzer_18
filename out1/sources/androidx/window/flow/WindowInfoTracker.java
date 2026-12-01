package androidx.window.flow;

import androidx.window.core.ConsumerAdapter;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.l;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface WindowInfoTracker {

    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final e<a> f3718a;

        static {
            l.a.getOrCreateKotlinClass(WindowInfoTracker.class).getSimpleName();
            f3718a = f.b(new a<a>() { // from class: androidx.window.layout.WindowInfoTracker$Companion$extensionBackend$2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final a m94invoke() {
                    try {
                        ClassLoader classLoader = WindowInfoTracker.class.getClassLoader();
                        b bVar = classLoader != null ? new b(classLoader, new ConsumerAdapter(classLoader)) : null;
                        if (bVar != null && bVar.b() != null) {
                            i.e(classLoader, "loader");
                            new ConsumerAdapter(classLoader);
                            a aVar = new a();
                            new ReentrantLock();
                            new LinkedHashMap();
                            new LinkedHashMap();
                            new LinkedHashMap();
                            return aVar;
                        }
                    } catch (Throwable unused) {
                        e<a> eVar = WindowInfoTracker.Companion.f3718a;
                    }
                    return null;
                }
            });
        }
    }
}
