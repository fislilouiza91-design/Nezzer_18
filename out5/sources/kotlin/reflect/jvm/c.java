package kotlin.reflect.jvm;

import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.reflect.KFunction;
import kotlin.reflect.jvm.internal.calls.f;
import kotlin.reflect.jvm.internal.e2;
import kotlin.reflect.jvm.internal.y;
import kotlin.reflect.jvm.internal.z2;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@JvmName(name = "ReflectJvmMapping")
@SourceDebugExtension({"SMAP\nReflectJvmMapping.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJvmMapping.kt\nkotlin/reflect/jvm/ReflectJvmMapping\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,179:1\n1#2:180\n295#3,2:181\n*S KotlinDebug\n*F\n+ 1 ReflectJvmMapping.kt\nkotlin/reflect/jvm/ReflectJvmMapping\n*L\n177#1:181,2\n*E\n"})
public final class c {
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, kotlin.e] */
    @Nullable
    public static final Field a(@NotNull l<?> lVar) {
        i.f(lVar, "<this>");
        e2<?> e2VarC = z2.c(lVar);
        if (e2VarC != null) {
            return (Field) e2VarC.k.getValue();
        }
        return null;
    }

    @Nullable
    public static final Method b(@NotNull KFunction<?> kFunction) {
        f<?> fVarF;
        i.f(kFunction, "<this>");
        y yVarA = z2.a(kFunction);
        Member memberB = (yVarA == null || (fVarF = yVarA.f()) == null) ? null : fVarF.b();
        if (memberB instanceof Method) {
            return (Method) memberB;
        }
        return null;
    }
}
