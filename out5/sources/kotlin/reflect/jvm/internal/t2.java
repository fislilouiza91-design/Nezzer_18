package kotlin.reflect.jvm.internal;

import java.lang.ref.SoftReference;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class t2 {

    public static class a<T> extends b<T> implements kv1.a<T> {
        public final kv1.a<T> b;
        public volatile SoftReference<Object> c;

        public a(@Nullable CallableMemberDescriptor callableMemberDescriptor, @NotNull kv1.a aVar) {
            if (aVar == null) {
                throw new IllegalArgumentException("Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal.<init> must not be null");
            }
            this.c = null;
            this.b = aVar;
            if (callableMemberDescriptor != null) {
                this.c = new SoftReference<>(callableMemberDescriptor);
            }
        }

        @Override // kv1.a
        public final T invoke() {
            T t;
            SoftReference<Object> softReference = this.c;
            Object obj = b.a;
            if (softReference != null && (t = (T) softReference.get()) != null) {
                if (t == obj) {
                    return null;
                }
                return t;
            }
            T tInvoke = this.b.invoke();
            if (tInvoke != null) {
                obj = tInvoke;
            }
            this.c = new SoftReference<>(obj);
            return tInvoke;
        }
    }

    public static abstract class b<T> {
        public static final a a = new a();

        public static class a {
        }
    }

    @NotNull
    public static a a(@Nullable CallableMemberDescriptor callableMemberDescriptor, @NotNull kv1.a aVar) {
        if (aVar != null) {
            return new a(callableMemberDescriptor, aVar);
        }
        throw new IllegalArgumentException("Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties.lazySoft must not be null");
    }
}
