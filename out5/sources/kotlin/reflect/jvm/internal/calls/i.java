package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class i implements f<Method> {

    @NotNull
    public final Method a;

    @NotNull
    public final List<Type> b;

    @NotNull
    public final Class c;

    public static final class a extends i implements e {

        @Nullable
        public final Object d;

        public a(@NotNull Method method, @Nullable Object obj) {
            super(method, EmptyList.INSTANCE);
            this.d = obj;
        }

        @Override // kotlin.reflect.jvm.internal.calls.f
        @Nullable
        public final Object call(@NotNull Object[] args) {
            kotlin.jvm.internal.i.f(args, "args");
            f.a.a(this, args);
            return this.a.invoke(this.d, Arrays.copyOf(args, args.length));
        }
    }

    @SourceDebugExtension({"SMAP\nInternalUnderlyingValOfInlineClass.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalUnderlyingValOfInlineClass.kt\nkotlin/reflect/jvm/internal/calls/InternalUnderlyingValOfInlineClass$Unbound\n+ 2 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Companion\n*L\n1#1,45:1\n270#2:46\n*S KotlinDebug\n*F\n+ 1 InternalUnderlyingValOfInlineClass.kt\nkotlin/reflect/jvm/internal/calls/InternalUnderlyingValOfInlineClass$Unbound\n*L\n31#1:46\n*E\n"})
    public static final class b extends i {
        @Override // kotlin.reflect.jvm.internal.calls.f
        @Nullable
        public final Object call(@NotNull Object[] args) {
            kotlin.jvm.internal.i.f(args, "args");
            f.a.a(this, args);
            Object obj = args[0];
            Object[] objArrE = args.length <= 1 ? new Object[0] : kotlin.collections.l.e(1, args.length, args);
            return this.a.invoke(obj, Arrays.copyOf(objArrE, objArrE.length));
        }
    }

    public i(Method method, List list) {
        this.a = method;
        this.b = list;
        Class<?> returnType = method.getReturnType();
        kotlin.jvm.internal.i.e(returnType, "getReturnType(...)");
        this.c = returnType;
    }

    @Override // kotlin.reflect.jvm.internal.calls.f
    @NotNull
    public final List<Type> a() {
        return this.b;
    }

    @Override // kotlin.reflect.jvm.internal.calls.f
    public final /* bridge */ /* synthetic */ Member b() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.calls.f
    public final boolean c() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.calls.f
    @NotNull
    public final Type getReturnType() {
        return this.c;
    }
}
