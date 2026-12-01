package qv1;

import java.util.ServiceLoader;
import kotlin.collections.y;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements kv1.a {
    public static final a a = new a();

    @Override // kv1.a
    public final Object invoke() {
        b.a aVar = b.a.a;
        ServiceLoader serviceLoaderLoad = ServiceLoader.load(b.class, b.class.getClassLoader());
        kotlin.jvm.internal.i.c(serviceLoaderLoad);
        b bVar = (b) y.H(serviceLoaderLoad);
        if (bVar != null) {
            return bVar;
        }
        throw new IllegalStateException("No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
    }
}
