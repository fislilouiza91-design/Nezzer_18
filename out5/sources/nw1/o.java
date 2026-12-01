package nw1;

import java.util.Collection;
import java.util.List;
import kotlin.collections.y;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.n0;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nStaticScopeForKotlinEnum.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StaticScopeForKotlinEnum.kt\norg/jetbrains/kotlin/resolve/scopes/StaticScopeForKotlinEnum\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,68:1\n1#2:69\n865#3,2:70\n865#3,2:72\n*S KotlinDebug\n*F\n+ 1 StaticScopeForKotlinEnum.kt\norg/jetbrains/kotlin/resolve/scopes/StaticScopeForKotlinEnum\n*L\n59#1:70,2\n62#1:72,2\n*E\n"})
public final class o extends k {
    public static final /* synthetic */ kotlin.reflect.l<Object>[] f;

    @NotNull
    public final DeserializedClassDescriptor b;
    public final boolean c;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i d;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i e;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(o.class, "functions", "getFunctions()Ljava/util/List;", 0);
        kotlin.jvm.internal.m mVar = kotlin.jvm.internal.l.a;
        f = new kotlin.reflect.l[]{mVar.property1(propertyReference1Impl), androidx.core.app.q.c(o.class, "properties", "getProperties()Ljava/util/List;", 0, mVar)};
    }

    public o(@NotNull LockBasedStorageManager storageManager, @NotNull DeserializedClassDescriptor deserializedClassDescriptor, boolean z) {
        kotlin.jvm.internal.i.f(storageManager, "storageManager");
        this.b = deserializedClassDescriptor;
        this.c = z;
        ClassKind classKind = ClassKind.CLASS;
        this.d = new LockBasedStorageManager.h(storageManager, new n(this));
        this.e = new LockBasedStorageManager.h(storageManager, new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.n(this, 1));
    }

    @Override // nw1.k, nw1.j
    @NotNull
    public final Collection b(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull NoLookupLocation location) {
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(location, "location");
        List list = (List) kotlin.reflect.jvm.internal.impl.storage.m.a(this.e, f[1]);
        xw1.f fVar = new xw1.f();
        for (Object obj : list) {
            if (kotlin.jvm.internal.i.a(((n0) obj).getName(), name)) {
                fVar.add(obj);
            }
        }
        return fVar;
    }

    @Override // nw1.k, nw1.m
    public final Collection d(d kindFilter, kv1.l lVar) {
        kotlin.jvm.internal.i.f(kindFilter, "kindFilter");
        kotlin.reflect.l<Object>[] lVarArr = f;
        return y.V((List) kotlin.reflect.jvm.internal.impl.storage.m.a(this.d, lVarArr[0]), (List) kotlin.reflect.jvm.internal.impl.storage.m.a(this.e, lVarArr[1]));
    }

    @Override // nw1.k, nw1.m
    public final kotlin.reflect.jvm.internal.impl.descriptors.f e(kotlin.reflect.jvm.internal.impl.name.f name, xv1.b location) {
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(location, "location");
        return null;
    }

    @Override // nw1.k, nw1.j
    public final Collection g(kotlin.reflect.jvm.internal.impl.name.f name, xv1.b location) {
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(location, "location");
        List list = (List) kotlin.reflect.jvm.internal.impl.storage.m.a(this.d, f[0]);
        xw1.f fVar = new xw1.f();
        for (Object obj : list) {
            if (kotlin.jvm.internal.i.a(((t0) obj).getName(), name)) {
                fVar.add(obj);
            }
        }
        return fVar;
    }
}
