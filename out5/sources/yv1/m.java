package yv1;

import java.util.Map;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.l0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nJavaAnnotationMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JavaAnnotationMapper.kt\norg/jetbrains/kotlin/load/java/components/JavaTargetAnnotationDescriptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n1#2:183\n*E\n"})
public final class m extends d {
    public static final /* synthetic */ kotlin.reflect.l<Object>[] h = {kotlin.jvm.internal.l.a.property1(new PropertyReference1Impl(m.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0))};

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(@NotNull cw1.a annotation, @NotNull zv1.k c) {
        super(c, annotation, qv1.n.a.t);
        kotlin.jvm.internal.i.f(annotation, "annotation");
        kotlin.jvm.internal.i.f(c, "c");
        LockBasedStorageManager lockBasedStorageManager = c.a.a;
        l0 l0Var = new l0(this, 1);
        lockBasedStorageManager.getClass();
        this.g = new LockBasedStorageManager.h(lockBasedStorageManager, l0Var);
    }

    @Override // yv1.d, rv1.c
    @NotNull
    public final Map<kotlin.reflect.jvm.internal.impl.name.f, kotlin.reflect.jvm.internal.impl.resolve.constants.g<Object>> a() {
        return (Map) kotlin.reflect.jvm.internal.impl.storage.m.a(this.g, h[0]);
    }
}
