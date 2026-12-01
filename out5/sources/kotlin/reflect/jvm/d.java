package kotlin.reflect.jvm;

import gw1.h;
import java.io.ByteArrayInputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.i;
import kotlin.reflect.jvm.internal.d1;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeTable;
import kotlin.reflect.jvm.internal.impl.protobuf.e;
import kotlin.reflect.jvm.internal.j;
import kotlin.reflect.jvm.internal.z2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nreflectLambda.kt\nKotlin\n*S Kotlin\n*F\n+ 1 reflectLambda.kt\nkotlin/reflect/jvm/ReflectLambdaKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n1#2:80\n*E\n"})
public final class d {
    @ExperimentalReflectionOnLambdas
    @Nullable
    public static final d1 a(@NotNull g gVar) {
        i.f(gVar, "<this>");
        Metadata metadata = (Metadata) gVar.getClass().getAnnotation(Metadata.class);
        if (metadata != null) {
            String[] strArrD1 = metadata.d1();
            if (strArrD1.length == 0) {
                strArrD1 = null;
            }
            if (strArrD1 != null) {
                String[] strings = metadata.d2();
                e eVar = hw1.g.a;
                i.f(strings, "strings");
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(hw1.a.a(strArrD1));
                e eVar2 = hw1.g.a;
                Pair pair = new Pair(hw1.g.g(byteArrayInputStream, strings), ProtoBuf$Function.parseFrom(byteArrayInputStream, hw1.g.a));
                hw1.e eVar3 = (hw1.e) pair.component1();
                ProtoBuf$Function protoBuf$Function = (ProtoBuf$Function) pair.component2();
                gw1.c cVar = new gw1.c(metadata.mv(), (metadata.xi() & 8) != 0);
                Class<?> cls = gVar.getClass();
                ProtoBuf$TypeTable typeTable = protoBuf$Function.getTypeTable();
                i.e(typeTable, "getTypeTable(...)");
                return new d1(j.a, (t0) z2.f(cls, protoBuf$Function, eVar3, new h(typeTable), cVar, ReflectLambdaKt$reflect$descriptor$1.INSTANCE));
            }
        }
        return null;
    }
}
