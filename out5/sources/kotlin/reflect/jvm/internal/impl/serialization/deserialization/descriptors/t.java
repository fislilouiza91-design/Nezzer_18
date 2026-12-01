package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import dw1.h0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.n0;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.descriptors.y0;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeAlias;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.i0;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class t extends nw1.k {
    public static final /* synthetic */ kotlin.reflect.l<Object>[] f;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.o b;

    @NotNull
    public final a c;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i d;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.j e;

    public interface a {
        @NotNull
        Set<kotlin.reflect.jvm.internal.impl.name.f> a();

        @NotNull
        Collection b(@NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull NoLookupLocation noLookupLocation);

        @NotNull
        Set<kotlin.reflect.jvm.internal.impl.name.f> c();

        @NotNull
        Set<kotlin.reflect.jvm.internal.impl.name.f> d();

        @NotNull
        Collection e(@NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull NoLookupLocation noLookupLocation);

        @Nullable
        y0 f(@NotNull kotlin.reflect.jvm.internal.impl.name.f fVar);

        void g(@NotNull ArrayList arrayList, @NotNull nw1.d dVar, @NotNull kv1.l lVar, @NotNull NoLookupLocation noLookupLocation);
    }

    @SourceDebugExtension({"SMAP\nDeserializedMemberScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedMemberScope.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,512:1\n269#1:513\n269#1:528\n269#1:543\n287#1,17:581\n305#1,2:604\n296#1:606\n303#1:607\n305#1,2:613\n287#1,17:620\n305#1,2:642\n296#1:644\n370#1,11:645\n370#1,11:656\n1491#2:514\n1516#2,3:515\n1519#2,3:525\n1491#2:529\n1516#2,3:530\n1519#2,3:540\n1491#2:544\n1516#2,3:545\n1519#2,3:555\n1252#2,2:560\n1563#2:562\n1634#2,3:563\n1255#2:566\n1491#2:567\n1516#2,3:568\n1519#2,3:578\n1625#2:598\n1869#2:599\n1870#2:602\n1626#2:603\n1625#2:608\n1869#2:609\n1870#2:611\n1626#2:612\n1625#2:615\n1869#2:616\n1870#2:618\n1626#2:619\n1625#2:637\n1869#2:638\n1870#2:640\n1626#2:641\n384#3,7:518\n384#3,7:533\n384#3,7:548\n465#3:558\n415#3:559\n384#3,7:571\n1#4:600\n1#4:601\n1#4:610\n1#4:617\n1#4:639\n*S KotlinDebug\n*F\n+ 1 DeserializedMemberScope.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedMemberScope$OptimizedImplementation\n*L\n233#1:513\n235#1:528\n239#1:543\n272#1:581,17\n272#1:604,2\n272#1:606\n287#1:607\n287#1:613,2\n310#1:620,17\n310#1:642,2\n310#1:644\n348#1:645,11\n356#1:656,11\n233#1:514\n233#1:515,3\n233#1:525,3\n235#1:529\n235#1:530,3\n235#1:540,3\n239#1:544\n239#1:545,3\n239#1:555,3\n244#1:560,2\n246#1:562\n246#1:563,3\n244#1:566\n269#1:567\n269#1:568,3\n269#1:578,3\n272#1:598\n272#1:599\n272#1:602\n272#1:603\n287#1:608\n287#1:609\n287#1:611\n287#1:612\n303#1:615\n303#1:616\n303#1:618\n303#1:619\n310#1:637\n310#1:638\n310#1:640\n310#1:641\n233#1:518,7\n235#1:533,7\n239#1:548,7\n244#1:558\n244#1:559\n269#1:571,7\n272#1:601\n287#1:610\n303#1:617\n310#1:639\n*E\n"})
    public final class b implements a {
        public static final /* synthetic */ kotlin.reflect.l<Object>[] j;

        @NotNull
        public final LinkedHashMap a;

        @NotNull
        public final LinkedHashMap b;

        @NotNull
        public final Object c;

        @NotNull
        public final kotlin.reflect.jvm.internal.impl.storage.g<kotlin.reflect.jvm.internal.impl.name.f, Collection<t0>> d;

        @NotNull
        public final kotlin.reflect.jvm.internal.impl.storage.g<kotlin.reflect.jvm.internal.impl.name.f, Collection<n0>> e;

        @NotNull
        public final kotlin.reflect.jvm.internal.impl.storage.h<kotlin.reflect.jvm.internal.impl.name.f, y0> f;

        @NotNull
        public final kotlin.reflect.jvm.internal.impl.storage.i g;

        @NotNull
        public final kotlin.reflect.jvm.internal.impl.storage.i h;

        public static final class a implements kv1.a {
            public final /* synthetic */ kotlin.reflect.jvm.internal.impl.protobuf.o a;
            public final /* synthetic */ ByteArrayInputStream b;
            public final /* synthetic */ t c;

            public a(kotlin.reflect.jvm.internal.impl.protobuf.o oVar, ByteArrayInputStream byteArrayInputStream, t tVar) {
                this.a = oVar;
                this.b = byteArrayInputStream;
                this.c = tVar;
            }

            @Override // kv1.a
            public final Object invoke() {
                return ((kotlin.reflect.jvm.internal.impl.protobuf.b) this.a).c(this.b, this.c.b.a.p);
            }
        }

        static {
            PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(b.class, "functionNames", "getFunctionNames()Ljava/util/Set;", 0);
            kotlin.jvm.internal.m mVar = kotlin.jvm.internal.l.a;
            j = new kotlin.reflect.l[]{mVar.property1(propertyReference1Impl), androidx.core.app.q.c(b.class, "variableNames", "getVariableNames()Ljava/util/Set;", 0, mVar)};
        }

        public b(@NotNull List<ProtoBuf$Function> list, @NotNull List<ProtoBuf$Property> list2, List<ProtoBuf$TypeAlias> list3) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : list) {
                kotlin.reflect.jvm.internal.impl.name.f fVarB = i0.b(t.this.b.b, ((ProtoBuf$Function) ((kotlin.reflect.jvm.internal.impl.protobuf.m) obj)).getName());
                Object arrayList = linkedHashMap.get(fVarB);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(fVarB, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            this.a = h(linkedHashMap);
            t tVar = t.this;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj2 : list2) {
                kotlin.reflect.jvm.internal.impl.name.f fVarB2 = i0.b(tVar.b.b, ((ProtoBuf$Property) ((kotlin.reflect.jvm.internal.impl.protobuf.m) obj2)).getName());
                Object arrayList2 = linkedHashMap2.get(fVarB2);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap2.put(fVarB2, arrayList2);
                }
                ((List) arrayList2).add(obj2);
            }
            this.b = h(linkedHashMap2);
            t.this.b.a.c.getClass();
            t tVar2 = t.this;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Object obj3 : list3) {
                kotlin.reflect.jvm.internal.impl.name.f fVarB3 = i0.b(tVar2.b.b, ((ProtoBuf$TypeAlias) ((kotlin.reflect.jvm.internal.impl.protobuf.m) obj3)).getName());
                Object arrayList3 = linkedHashMap3.get(fVarB3);
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                    linkedHashMap3.put(fVarB3, arrayList3);
                }
                ((List) arrayList3).add(obj3);
            }
            this.c = h(linkedHashMap3);
            this.d = t.this.b.a.a.e(new h0(this, 2));
            this.e = t.this.b.a.a.e(new dw1.i0(this, 2));
            this.f = t.this.b.a.a.f(new u(this));
            t tVar3 = t.this;
            LockBasedStorageManager lockBasedStorageManager = tVar3.b.a.a;
            v vVar = new v(this, tVar3);
            lockBasedStorageManager.getClass();
            this.g = new LockBasedStorageManager.h(lockBasedStorageManager, vVar);
            t tVar4 = t.this;
            LockBasedStorageManager lockBasedStorageManager2 = tVar4.b.a.a;
            w wVar = new w(this, tVar4);
            lockBasedStorageManager2.getClass();
            this.h = new LockBasedStorageManager.h(lockBasedStorageManager2, wVar);
        }

        public static LinkedHashMap h(LinkedHashMap linkedHashMap) throws IOException {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(kotlin.collections.h0.a(linkedHashMap.size()));
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                Object key = entry.getKey();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Iterable iterable = (Iterable) entry.getValue();
                ArrayList arrayList = new ArrayList(kotlin.collections.s.m(iterable));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    ((kotlin.reflect.jvm.internal.impl.protobuf.a) it.next()).writeDelimitedTo(byteArrayOutputStream);
                    arrayList.add(kotlin.l.a);
                }
                linkedHashMap2.put(key, byteArrayOutputStream.toByteArray());
            }
            return linkedHashMap2;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t.a
        @NotNull
        public final Set<kotlin.reflect.jvm.internal.impl.name.f> a() {
            return (Set) kotlin.reflect.jvm.internal.impl.storage.m.a(this.g, j[0]);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t.a
        @NotNull
        public final Collection b(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull NoLookupLocation location) {
            kotlin.jvm.internal.i.f(name, "name");
            kotlin.jvm.internal.i.f(location, "location");
            return !c().contains(name) ? EmptyList.INSTANCE : (Collection) ((LockBasedStorageManager.k) this.e).invoke(name);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t.a
        @NotNull
        public final Set<kotlin.reflect.jvm.internal.impl.name.f> c() {
            return (Set) kotlin.reflect.jvm.internal.impl.storage.m.a(this.h, j[1]);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t.a
        @NotNull
        public final Set<kotlin.reflect.jvm.internal.impl.name.f> d() {
            return this.c.keySet();
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t.a
        @NotNull
        public final Collection e(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull NoLookupLocation location) {
            kotlin.jvm.internal.i.f(name, "name");
            kotlin.jvm.internal.i.f(location, "location");
            return !a().contains(name) ? EmptyList.INSTANCE : (Collection) ((LockBasedStorageManager.k) this.d).invoke(name);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t.a
        @Nullable
        public final y0 f(@NotNull kotlin.reflect.jvm.internal.impl.name.f name) {
            kotlin.jvm.internal.i.f(name, "name");
            return this.f.invoke(name);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t.a
        public final void g(@NotNull ArrayList arrayList, @NotNull nw1.d kindFilter, @NotNull kv1.l lVar, @NotNull NoLookupLocation location) {
            kotlin.jvm.internal.i.f(kindFilter, "kindFilter");
            kotlin.jvm.internal.i.f(location, "location");
            boolean zA = kindFilter.a(nw1.d.j);
            iw1.j jVar = iw1.j.a;
            if (zA) {
                Set<kotlin.reflect.jvm.internal.impl.name.f> setC = c();
                ArrayList arrayList2 = new ArrayList();
                for (kotlin.reflect.jvm.internal.impl.name.f fVar : setC) {
                    if (((Boolean) lVar.invoke(fVar)).booleanValue()) {
                        arrayList2.addAll(b(fVar, location));
                    }
                }
                kotlin.collections.v.x(arrayList2, jVar);
                arrayList.addAll(arrayList2);
            }
            if (kindFilter.a(nw1.d.i)) {
                Set<kotlin.reflect.jvm.internal.impl.name.f> setA = a();
                ArrayList arrayList3 = new ArrayList();
                for (kotlin.reflect.jvm.internal.impl.name.f fVar2 : setA) {
                    if (((Boolean) lVar.invoke(fVar2)).booleanValue()) {
                        arrayList3.addAll(e(fVar2, location));
                    }
                }
                kotlin.collections.v.x(arrayList3, jVar);
                arrayList.addAll(arrayList3);
            }
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(t.class, "classNames", "getClassNames$deserialization()Ljava/util/Set;", 0);
        kotlin.jvm.internal.m mVar = kotlin.jvm.internal.l.a;
        f = new kotlin.reflect.l[]{mVar.property1(propertyReference1Impl), androidx.core.app.q.c(t.class, "classifierNamesLazy", "getClassifierNamesLazy()Ljava/util/Set;", 0, mVar)};
    }

    public t(@NotNull kotlin.reflect.jvm.internal.impl.serialization.deserialization.o c, @NotNull List<ProtoBuf$Function> list, @NotNull List<ProtoBuf$Property> list2, @NotNull List<ProtoBuf$TypeAlias> list3, @NotNull kv1.a<? extends Collection<kotlin.reflect.jvm.internal.impl.name.f>> aVar) {
        kotlin.jvm.internal.i.f(c, "c");
        this.b = c;
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.m mVar = c.a;
        mVar.c.getClass();
        this.c = new b(list, list2, list3);
        LockBasedStorageManager lockBasedStorageManager = mVar.a;
        r rVar = new r(aVar, 0);
        lockBasedStorageManager.getClass();
        this.d = new LockBasedStorageManager.h(lockBasedStorageManager, rVar);
        s sVar = new s(this);
        lockBasedStorageManager.getClass();
        this.e = new LockBasedStorageManager.f(lockBasedStorageManager, sVar);
    }

    @Override // nw1.k, nw1.j
    @NotNull
    public final Set<kotlin.reflect.jvm.internal.impl.name.f> a() {
        return this.c.a();
    }

    @Override // nw1.k, nw1.j
    @NotNull
    public Collection b(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull NoLookupLocation location) {
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(location, "location");
        return this.c.b(name, location);
    }

    @Override // nw1.k, nw1.j
    @NotNull
    public final Set<kotlin.reflect.jvm.internal.impl.name.f> c() {
        return this.c.c();
    }

    @Override // nw1.k, nw1.m
    @Nullable
    public kotlin.reflect.jvm.internal.impl.descriptors.f e(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull xv1.b location) {
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(location, "location");
        if (q(name)) {
            return this.b.a.b(l(name));
        }
        a aVar = this.c;
        if (aVar.d().contains(name)) {
            return aVar.f(name);
        }
        return null;
    }

    @Override // nw1.k, nw1.j
    @Nullable
    public final Set<kotlin.reflect.jvm.internal.impl.name.f> f() {
        kotlin.reflect.l<Object> p = f[1];
        kotlin.reflect.jvm.internal.impl.storage.j jVar = this.e;
        kotlin.jvm.internal.i.f(jVar, "<this>");
        kotlin.jvm.internal.i.f(p, "p");
        return (Set) jVar.invoke();
    }

    @Override // nw1.k, nw1.j
    @NotNull
    public Collection<t0> g(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull xv1.b location) {
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(location, "location");
        return this.c.e(name, (NoLookupLocation) location);
    }

    public abstract void h(@NotNull ArrayList arrayList, @NotNull kv1.l lVar);

    @NotNull
    public final Collection i(@NotNull nw1.d kindFilter, @NotNull kv1.l lVar, @NotNull NoLookupLocation location) {
        kotlin.jvm.internal.i.f(kindFilter, "kindFilter");
        kotlin.jvm.internal.i.f(location, "location");
        ArrayList arrayList = new ArrayList(0);
        if (kindFilter.a(nw1.d.f)) {
            h(arrayList, lVar);
        }
        a aVar = this.c;
        aVar.g(arrayList, kindFilter, lVar, location);
        if (kindFilter.a(nw1.d.l)) {
            for (kotlin.reflect.jvm.internal.impl.name.f fVar : m()) {
                if (((Boolean) lVar.invoke(fVar)).booleanValue()) {
                    xw1.a.a(arrayList, this.b.a.b(l(fVar)));
                }
            }
        }
        if (kindFilter.a(nw1.d.g)) {
            for (kotlin.reflect.jvm.internal.impl.name.f fVar2 : aVar.d()) {
                if (((Boolean) lVar.invoke(fVar2)).booleanValue()) {
                    xw1.a.a(arrayList, aVar.f(fVar2));
                }
            }
        }
        return xw1.a.b(arrayList);
    }

    public void j(@NotNull ArrayList arrayList, @NotNull kotlin.reflect.jvm.internal.impl.name.f name) {
        kotlin.jvm.internal.i.f(name, "name");
    }

    public void k(@NotNull ArrayList arrayList, @NotNull kotlin.reflect.jvm.internal.impl.name.f name) {
        kotlin.jvm.internal.i.f(name, "name");
    }

    @NotNull
    public abstract kotlin.reflect.jvm.internal.impl.name.b l(@NotNull kotlin.reflect.jvm.internal.impl.name.f fVar);

    @NotNull
    public final Set<kotlin.reflect.jvm.internal.impl.name.f> m() {
        return (Set) kotlin.reflect.jvm.internal.impl.storage.m.a(this.d, f[0]);
    }

    @Nullable
    public abstract Set<kotlin.reflect.jvm.internal.impl.name.f> n();

    @NotNull
    public abstract Set<kotlin.reflect.jvm.internal.impl.name.f> o();

    @NotNull
    public abstract Set<kotlin.reflect.jvm.internal.impl.name.f> p();

    public boolean q(@NotNull kotlin.reflect.jvm.internal.impl.name.f name) {
        kotlin.jvm.internal.i.f(name, "name");
        return m().contains(name);
    }

    public boolean r(@NotNull z zVar) {
        return true;
    }
}
