package kotlin.reflect.jvm.internal;

import java.lang.ref.SoftReference;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class t2 {

    public static class a<T> extends b<T> implements kv1.a<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final kv1.a<T> f59665b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile SoftReference<Object> f59666c;

        public a(@Nullable CallableMemberDescriptor callableMemberDescriptor, @NotNull kv1.a aVar) {
            if (aVar == null) {
                throw new IllegalArgumentException("Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal.<init> must not be null");
            }
            this.f59666c = null;
            this.f59665b = aVar;
            if (callableMemberDescriptor != null) {
                this.f59666c = new SoftReference<>(callableMemberDescriptor);
            }
        }

        @Override // kv1.a
        public final T invoke() {
            T t7;
            SoftReference<Object> softReference = this.f59666c;
            Object obj = b.f59667a;
            if (softReference != null && (t7 = (T) softReference.get()) != null) {
                if (t7 == obj) {
                    return null;
                }
                return t7;
            }
            T tInvoke = this.f59665b.invoke();
            if (tInvoke != null) {
                obj = tInvoke;
            }
            this.f59666c = new SoftReference<>(obj);
            return tInvoke;
        }
    }

    public static abstract class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f59667a = new a();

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
