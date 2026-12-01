package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import dw1.u0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nDeclaredMemberIndex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeclaredMemberIndex.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/ClassDeclaredMemberIndex\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,66:1\n996#2:67\n1025#2,3:68\n1028#2,3:78\n682#2:81\n712#2,4:82\n1163#2,3:95\n1163#2,3:98\n384#3,7:71\n774#4:86\n865#4,2:87\n1208#4,2:89\n1236#4,4:91\n*S KotlinDebug\n*F\n+ 1 DeclaredMemberIndex.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/ClassDeclaredMemberIndex\n*L\n52#1:67\n52#1:68,3\n52#1:78,3\n53#1:81\n53#1:82,4\n57#1:95,3\n60#1:98,3\n52#1:71,7\n54#1:86\n54#1:87,2\n54#1:89,2\n54#1:91,4\n*E\n"})
public final class a implements b {

    @NotNull
    public final cw1.g a;

    @NotNull
    public final kv1.l<cw1.p, Boolean> b;

    @NotNull
    public final u0 c;

    @NotNull
    public final LinkedHashMap d;

    @NotNull
    public final LinkedHashMap e;

    @NotNull
    public final LinkedHashMap f;

    /* JADX WARN: Multi-variable type inference failed */
    public a(@NotNull cw1.g jClass, @NotNull kv1.l<? super cw1.p, Boolean> lVar) {
        kotlin.jvm.internal.i.f(jClass, "jClass");
        this.a = jClass;
        this.b = lVar;
        u0 u0Var = new u0(this, 1);
        this.c = u0Var;
        kotlin.sequences.e eVarF = kotlin.sequences.v.f(kotlin.collections.y.y(jClass.w()), u0Var);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        kotlin.sequences.e.a aVar = new kotlin.sequences.e.a(eVarF);
        while (aVar.hasNext()) {
            Object next = aVar.next();
            kotlin.reflect.jvm.internal.impl.name.f name = ((cw1.q) next).getName();
            Object arrayList = linkedHashMap.get(name);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(name, arrayList);
            }
            ((List) arrayList).add(next);
        }
        this.d = linkedHashMap;
        kotlin.sequences.e eVarF2 = kotlin.sequences.v.f(kotlin.collections.y.y(this.a.getFields()), this.b);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        kotlin.sequences.e.a aVar2 = new kotlin.sequences.e.a(eVarF2);
        while (aVar2.hasNext()) {
            Object next2 = aVar2.next();
            linkedHashMap2.put(((cw1.n) next2).getName(), next2);
        }
        this.e = linkedHashMap2;
        ArrayList arrayListJ = this.a.j();
        kv1.l<cw1.p, Boolean> lVar2 = this.b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayListJ) {
            if (lVar2.invoke((cw1.p) obj).booleanValue()) {
                arrayList2.add(obj);
            }
        }
        int iA = kotlin.collections.h0.a(kotlin.collections.s.m(arrayList2));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iA < 16 ? 16 : iA);
        for (Object obj2 : arrayList2) {
            linkedHashMap3.put(((cw1.v) obj2).getName(), obj2);
        }
        this.f = linkedHashMap3;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.b
    @NotNull
    public final Set<kotlin.reflect.jvm.internal.impl.name.f> a() {
        kotlin.sequences.e eVarF = kotlin.sequences.v.f(kotlin.collections.y.y(this.a.w()), this.c);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        kotlin.sequences.e.a aVar = new kotlin.sequences.e.a(eVarF);
        while (aVar.hasNext()) {
            linkedHashSet.add(((cw1.q) aVar.next()).getName());
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.b
    @NotNull
    public final Set<kotlin.reflect.jvm.internal.impl.name.f> b() {
        return this.f.keySet();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.b
    @NotNull
    public final Set<kotlin.reflect.jvm.internal.impl.name.f> c() {
        kotlin.sequences.e eVarF = kotlin.sequences.v.f(kotlin.collections.y.y(this.a.getFields()), this.b);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        kotlin.sequences.e.a aVar = new kotlin.sequences.e.a(eVarF);
        while (aVar.hasNext()) {
            linkedHashSet.add(((cw1.n) aVar.next()).getName());
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.b
    @NotNull
    public final Collection<cw1.q> d(@NotNull kotlin.reflect.jvm.internal.impl.name.f name) {
        kotlin.jvm.internal.i.f(name, "name");
        List list = (List) this.d.get(name);
        return list != null ? list : EmptyList.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.b
    @Nullable
    public final cw1.v e(@NotNull kotlin.reflect.jvm.internal.impl.name.f name) {
        kotlin.jvm.internal.i.f(name, "name");
        return (cw1.v) this.f.get(name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.b
    @Nullable
    public final cw1.n f(@NotNull kotlin.reflect.jvm.internal.impl.name.f name) {
        kotlin.jvm.internal.i.f(name, "name");
        return (cw1.n) this.e.get(name);
    }
}
