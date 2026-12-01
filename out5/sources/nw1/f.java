package nw1;

import java.util.Collection;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.n0;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nGivenFunctionsMemberScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GivenFunctionsMemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/GivenFunctionsMemberScope\n+ 2 CollectionUtil.kt\norg/jetbrains/kotlin/utils/CollectionUtilKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,91:1\n32#2,2:92\n9#2,6:94\n32#2,2:100\n9#2,6:102\n1374#3:108\n1460#3,5:109\n808#3,11:114\n1491#3:125\n1516#3,3:126\n1519#3,3:136\n1491#3:139\n1516#3,3:140\n1519#3,3:150\n774#3:153\n865#3,2:154\n384#4,7:129\n384#4,7:143\n*S KotlinDebug\n*F\n+ 1 GivenFunctionsMemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/GivenFunctionsMemberScope\n*L\n51#1:92,2\n51#1:94,6\n55#1:100,2\n55#1:102,6\n61#1:108\n61#1:109,5\n62#1:114,11\n63#1:125\n63#1:126,3\n63#1:136,3\n64#1:139\n64#1:140,3\n64#1:150,3\n68#1:153\n68#1:154,2\n63#1:129,7\n64#1:143,7\n*E\n"})
public abstract class f extends k {
    public static final /* synthetic */ kotlin.reflect.l<Object>[] d = {kotlin.jvm.internal.l.a.property1(new PropertyReference1Impl(f.class, "allDescriptors", "getAllDescriptors()Ljava/util/List;", 0))};

    @NotNull
    public final tv1.a b;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i c;

    public f(@NotNull LockBasedStorageManager storageManager, @NotNull tv1.a aVar) {
        kotlin.jvm.internal.i.f(storageManager, "storageManager");
        this.b = aVar;
        this.c = new LockBasedStorageManager.h(storageManager, new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j(this, 1));
    }

    @Override // nw1.k, nw1.j
    @NotNull
    public final Collection b(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull NoLookupLocation location) {
        Collection collection;
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(location, "location");
        List list = (List) kotlin.reflect.jvm.internal.impl.storage.m.a(this.c, d[0]);
        if (list.isEmpty()) {
            collection = EmptyList.INSTANCE;
        } else {
            xw1.f fVar = new xw1.f();
            for (Object obj : list) {
                if ((obj instanceof n0) && kotlin.jvm.internal.i.a(((n0) obj).getName(), name)) {
                    fVar.add(obj);
                }
            }
            collection = fVar;
        }
        return collection;
    }

    @Override // nw1.k, nw1.m
    @NotNull
    public final Collection<kotlin.reflect.jvm.internal.impl.descriptors.i> d(@NotNull d kindFilter, @NotNull kv1.l<? super kotlin.reflect.jvm.internal.impl.name.f, Boolean> lVar) {
        kotlin.jvm.internal.i.f(kindFilter, "kindFilter");
        if (!kindFilter.a(d.n.b)) {
            return EmptyList.INSTANCE;
        }
        return (List) kotlin.reflect.jvm.internal.impl.storage.m.a(this.c, d[0]);
    }

    @Override // nw1.k, nw1.j
    @NotNull
    public final Collection<t0> g(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull xv1.b location) {
        Collection<t0> collection;
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(location, "location");
        List list = (List) kotlin.reflect.jvm.internal.impl.storage.m.a(this.c, d[0]);
        if (list.isEmpty()) {
            collection = EmptyList.INSTANCE;
        } else {
            xw1.f fVar = new xw1.f();
            for (Object obj : list) {
                if ((obj instanceof t0) && kotlin.jvm.internal.i.a(((t0) obj).getName(), name)) {
                    fVar.add(obj);
                }
            }
            collection = fVar;
        }
        return collection;
    }

    @NotNull
    public abstract List<kotlin.reflect.jvm.internal.impl.descriptors.t> h();
}
