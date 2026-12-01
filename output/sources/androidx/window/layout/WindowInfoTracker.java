package androidx.window.layout;

import androidx.window.core.ConsumerAdapter;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface WindowInfoTracker {

    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final kotlin.e<a> f4246a;

        static {
            l.f58004a.getOrCreateKotlinClass(WindowInfoTracker.class).getSimpleName();
            f4246a = kotlin.f.b(new kv1.a<a>() { // from class: androidx.window.layout.WindowInfoTracker$Companion$extensionBackend$2
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kv1.a
                @Nullable
                public final a invoke() {
                    try {
                        ClassLoader loader = WindowInfoTracker.class.getClassLoader();
                        b bVar = loader != null ? new b(loader, new ConsumerAdapter(loader)) : null;
                        if (bVar != null && bVar.b() != null) {
                            i.e(loader, "loader");
                            new ConsumerAdapter(loader);
                            a aVar = new a();
                            new ReentrantLock();
                            new LinkedHashMap();
                            new LinkedHashMap();
                            new LinkedHashMap();
                            return aVar;
                        }
                    } catch (Throwable unused) {
                        kotlin.e<a> eVar = WindowInfoTracker.Companion.f4246a;
                    }
                    return null;
                }
            });
        }
    }
}
