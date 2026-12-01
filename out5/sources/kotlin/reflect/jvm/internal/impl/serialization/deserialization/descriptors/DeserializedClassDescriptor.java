package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.h0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.d1;
import kotlin.reflect.jvm.internal.impl.descriptors.q0;
import kotlin.reflect.jvm.internal.impl.descriptors.r0;
import kotlin.reflect.jvm.internal.impl.descriptors.s0;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.descriptors.x0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$EnumEntry;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Modality;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeAlias;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Visibility;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.i0;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.k0;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.l0;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.m0;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.e1;
import kotlin.reflect.jvm.internal.impl.types.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv1.p0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nDeserializedClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedClassDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,429:1\n295#2,2:430\n774#2:432\n865#2,2:433\n1563#2:435\n1634#2,3:436\n1563#2:439\n1634#2,3:440\n1617#2,9:443\n1869#2:452\n1870#2:454\n1626#2:455\n669#2,11:457\n1#3:453\n1#3:456\n*S KotlinDebug\n*F\n+ 1 DeserializedClassDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor\n*L\n141#1:430,2\n153#1:432\n153#1:433,2\n153#1:435\n153#1:436,3\n159#1:439\n159#1:440,3\n190#1:443,9\n190#1:452\n190#1:454\n190#1:455\n220#1:457,11\n190#1:453\n*E\n"})
public final class DeserializedClassDescriptor extends tv1.a implements kotlin.reflect.jvm.internal.impl.descriptors.i {

    @NotNull
    public final ProtoBuf$Class e;

    @NotNull
    public final gw1.a f;

    @NotNull
    public final u0 g;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.b h;

    @NotNull
    public final Modality i;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.n j;

    @NotNull
    public final ClassKind k;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.o l;

    @NotNull
    public final nw1.k m;

    @NotNull
    public final b n;

    @NotNull
    public final s0<a> o;

    @Nullable
    public final c p;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.i q;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.j<kotlin.reflect.jvm.internal.impl.descriptors.c> r;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i<Collection<kotlin.reflect.jvm.internal.impl.descriptors.c>> s;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.j<kotlin.reflect.jvm.internal.impl.descriptors.d> t;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i<Collection<kotlin.reflect.jvm.internal.impl.descriptors.d>> u;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.j<d1<n0>> v;

    @NotNull
    public final k0.a w;

    @NotNull
    public final rv1.g x;

    @SourceDebugExtension({"SMAP\nDeserializedClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedClassDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 addToStdlib.kt\norg/jetbrains/kotlin/utils/addToStdlib/AddToStdlibKt\n*L\n1#1,429:1\n1563#2:430\n1634#2,3:431\n1460#2,5:435\n1460#2,5:440\n1#3:434\n211#4,5:445\n*S KotlinDebug\n*F\n+ 1 DeserializedClassDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope\n*L\n274#1:430\n274#1:431,3\n354#1:435,5\n360#1:440,5\n366#1:445,5\n*E\n"})
    public final class a extends t {

        @NotNull
        public final kotlin.reflect.jvm.internal.impl.types.checker.f g;

        @NotNull
        public final kotlin.reflect.jvm.internal.impl.storage.i<Collection<kotlin.reflect.jvm.internal.impl.descriptors.i>> h;

        @NotNull
        public final kotlin.reflect.jvm.internal.impl.storage.i<Collection<e0>> i;

        public a(kotlin.reflect.jvm.internal.impl.types.checker.f fVar) {
            kotlin.reflect.jvm.internal.impl.serialization.deserialization.o oVar = DeserializedClassDescriptor.this.l;
            ProtoBuf$Class protoBuf$Class = DeserializedClassDescriptor.this.e;
            List<ProtoBuf$Function> functionList = protoBuf$Class.getFunctionList();
            kotlin.jvm.internal.i.e(functionList, "getFunctionList(...)");
            List<ProtoBuf$Property> propertyList = protoBuf$Class.getPropertyList();
            kotlin.jvm.internal.i.e(propertyList, "getPropertyList(...)");
            List<ProtoBuf$TypeAlias> typeAliasList = protoBuf$Class.getTypeAliasList();
            kotlin.jvm.internal.i.e(typeAliasList, "getTypeAliasList(...)");
            List<Integer> nestedClassNameList = protoBuf$Class.getNestedClassNameList();
            kotlin.jvm.internal.i.e(nestedClassNameList, "getNestedClassNameList(...)");
            List<Integer> list = nestedClassNameList;
            gw1.d dVar = DeserializedClassDescriptor.this.l.b;
            ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(i0.b(dVar, ((Number) it.next()).intValue()));
            }
            super(oVar, functionList, propertyList, typeAliasList, new j(arrayList, 0));
            this.g = fVar;
            LockBasedStorageManager lockBasedStorageManager = this.b.a.a;
            k kVar = new k(this);
            lockBasedStorageManager.getClass();
            this.h = new LockBasedStorageManager.h(lockBasedStorageManager, kVar);
            LockBasedStorageManager lockBasedStorageManager2 = this.b.a.a;
            r0 r0Var = new r0(this, 1);
            lockBasedStorageManager2.getClass();
            this.i = new LockBasedStorageManager.h(lockBasedStorageManager2, r0Var);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t, nw1.k, nw1.j
        @NotNull
        public final Collection b(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull NoLookupLocation location) {
            kotlin.jvm.internal.i.f(name, "name");
            kotlin.jvm.internal.i.f(location, "location");
            s(name, location);
            return super.b(name, location);
        }

        @Override // nw1.k, nw1.m
        @NotNull
        public final Collection<kotlin.reflect.jvm.internal.impl.descriptors.i> d(@NotNull nw1.d kindFilter, @NotNull kv1.l<? super kotlin.reflect.jvm.internal.impl.name.f, Boolean> lVar) {
            kotlin.jvm.internal.i.f(kindFilter, "kindFilter");
            return this.h.invoke();
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t, nw1.k, nw1.m
        @Nullable
        public final kotlin.reflect.jvm.internal.impl.descriptors.f e(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull xv1.b location) {
            kotlin.reflect.jvm.internal.impl.descriptors.d dVarInvoke;
            kotlin.jvm.internal.i.f(name, "name");
            kotlin.jvm.internal.i.f(location, "location");
            s(name, location);
            c cVar = DeserializedClassDescriptor.this.p;
            return (cVar == null || (dVarInvoke = cVar.b.invoke(name)) == null) ? super.e(name, location) : dVarInvoke;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t, nw1.k, nw1.j
        @NotNull
        public final Collection<t0> g(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull xv1.b location) {
            kotlin.jvm.internal.i.f(name, "name");
            kotlin.jvm.internal.i.f(location, "location");
            s(name, location);
            return super.g(name, location);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v2, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r1v3, types: [kotlin.collections.EmptyList] */
        /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList] */
        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t
        public final void h(@NotNull ArrayList arrayList, @NotNull kv1.l lVar) {
            ?? arrayList2;
            c cVar = DeserializedClassDescriptor.this.p;
            if (cVar != null) {
                Set<kotlin.reflect.jvm.internal.impl.name.f> setKeySet = cVar.a.keySet();
                arrayList2 = new ArrayList();
                for (kotlin.reflect.jvm.internal.impl.name.f name : setKeySet) {
                    kotlin.jvm.internal.i.f(name, "name");
                    kotlin.reflect.jvm.internal.impl.descriptors.d dVarInvoke = cVar.b.invoke(name);
                    if (dVarInvoke != null) {
                        arrayList2.add(dVarInvoke);
                    }
                }
            } else {
                arrayList2 = 0;
            }
            if (arrayList2 == 0) {
                arrayList2 = EmptyList.INSTANCE;
            }
            arrayList.addAll(arrayList2);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t
        public final void j(@NotNull ArrayList arrayList, @NotNull kotlin.reflect.jvm.internal.impl.name.f name) {
            kotlin.jvm.internal.i.f(name, "name");
            ArrayList arrayList2 = new ArrayList();
            Iterator<e0> it = this.i.invoke().iterator();
            while (it.hasNext()) {
                arrayList2.addAll(it.next().l().g(name, NoLookupLocation.FOR_ALREADY_TRACKED));
            }
            kotlin.reflect.jvm.internal.impl.serialization.deserialization.o oVar = this.b;
            arrayList.addAll(oVar.a.n.a(name, DeserializedClassDescriptor.this));
            ArrayList arrayList3 = new ArrayList(arrayList);
            oVar.a.q.a().h(name, arrayList2, arrayList3, DeserializedClassDescriptor.this, new l(arrayList));
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t
        public final void k(@NotNull ArrayList arrayList, @NotNull kotlin.reflect.jvm.internal.impl.name.f name) {
            kotlin.jvm.internal.i.f(name, "name");
            ArrayList arrayList2 = new ArrayList();
            Iterator<e0> it = this.i.invoke().iterator();
            while (it.hasNext()) {
                arrayList2.addAll(it.next().l().b(name, NoLookupLocation.FOR_ALREADY_TRACKED));
            }
            ArrayList arrayList3 = new ArrayList(arrayList);
            this.b.a.q.a().h(name, arrayList2, arrayList3, DeserializedClassDescriptor.this, new l(arrayList));
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.name.b l(@NotNull kotlin.reflect.jvm.internal.impl.name.f name) {
            kotlin.jvm.internal.i.f(name, "name");
            return DeserializedClassDescriptor.this.h.d(name);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t
        @Nullable
        public final Set<kotlin.reflect.jvm.internal.impl.name.f> n() {
            List<e0> supertypes = DeserializedClassDescriptor.this.n.getSupertypes();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = supertypes.iterator();
            while (it.hasNext()) {
                Set<kotlin.reflect.jvm.internal.impl.name.f> setF = ((e0) it.next()).l().f();
                if (setF == null) {
                    return null;
                }
                kotlin.collections.v.q(linkedHashSet, setF);
            }
            return linkedHashSet;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t
        @NotNull
        public final Set<kotlin.reflect.jvm.internal.impl.name.f> o() {
            DeserializedClassDescriptor deserializedClassDescriptor = DeserializedClassDescriptor.this;
            List<e0> supertypes = deserializedClassDescriptor.n.getSupertypes();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = supertypes.iterator();
            while (it.hasNext()) {
                kotlin.collections.v.q(linkedHashSet, ((e0) it.next()).l().a());
            }
            linkedHashSet.addAll(this.b.a.n.e(deserializedClassDescriptor));
            return linkedHashSet;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t
        @NotNull
        public final Set<kotlin.reflect.jvm.internal.impl.name.f> p() {
            List<e0> supertypes = DeserializedClassDescriptor.this.n.getSupertypes();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = supertypes.iterator();
            while (it.hasNext()) {
                kotlin.collections.v.q(linkedHashSet, ((e0) it.next()).l().c());
            }
            return linkedHashSet;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t
        public final boolean r(@NotNull z zVar) {
            return this.b.a.o.b(DeserializedClassDescriptor.this, zVar);
        }

        public final void s(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull xv1.b location) {
            kotlin.jvm.internal.i.f(name, "name");
            kotlin.jvm.internal.i.f(location, "location");
            wv1.a.a(this.b.a.i, location, DeserializedClassDescriptor.this, name);
        }
    }

    @SourceDebugExtension({"SMAP\nDeserializedClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedClassDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassTypeConstructor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,429:1\n1563#2:430\n1634#2,3:431\n1617#2,9:434\n1869#2:443\n1870#2:445\n1626#2:446\n1563#2:447\n1634#2,3:448\n1#3:444\n*S KotlinDebug\n*F\n+ 1 DeserializedClassDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassTypeConstructor\n*L\n241#1:430\n241#1:431,3\n245#1:434,9\n245#1:443\n245#1:445\n245#1:446\n252#1:447\n252#1:448,3\n245#1:444\n*E\n"})
    public final class b extends kotlin.reflect.jvm.internal.impl.types.b {

        @NotNull
        public final kotlin.reflect.jvm.internal.impl.storage.i<List<z0>> c;

        public b() {
            super(DeserializedClassDescriptor.this.l.a.a);
            LockBasedStorageManager lockBasedStorageManager = DeserializedClassDescriptor.this.l.a.a;
            m mVar = new m(DeserializedClassDescriptor.this);
            lockBasedStorageManager.getClass();
            this.c = new LockBasedStorageManager.h(lockBasedStorageManager, mVar);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.b, kotlin.reflect.jvm.internal.impl.types.e1
        public final kotlin.reflect.jvm.internal.impl.descriptors.f b() {
            return DeserializedClassDescriptor.this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.e1
        public final boolean c() {
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v13, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r4v14 */
        /* JADX WARN: Type inference failed for: r4v15 */
        /* JADX WARN: Type inference failed for: r4v2 */
        /* JADX WARN: Type inference failed for: r4v3 */
        @Override // kotlin.reflect.jvm.internal.impl.types.h
        @NotNull
        public final Collection<e0> e() {
            String strB;
            kotlin.reflect.jvm.internal.impl.name.c cVarA;
            DeserializedClassDescriptor deserializedClassDescriptor = DeserializedClassDescriptor.this;
            ProtoBuf$Class protoBuf$Class = deserializedClassDescriptor.e;
            kotlin.reflect.jvm.internal.impl.serialization.deserialization.o oVar = deserializedClassDescriptor.l;
            gw1.h hVar = oVar.d;
            kotlin.jvm.internal.i.f(protoBuf$Class, "<this>");
            List<ProtoBuf$Type> supertypeList = protoBuf$Class.getSupertypeList();
            boolean zIsEmpty = supertypeList.isEmpty();
            ?? arrayList = supertypeList;
            if (zIsEmpty) {
                arrayList = 0;
            }
            if (arrayList == 0) {
                List<Integer> supertypeIdList = protoBuf$Class.getSupertypeIdList();
                kotlin.jvm.internal.i.e(supertypeIdList, "getSupertypeIdList(...)");
                List<Integer> list = supertypeIdList;
                arrayList = new ArrayList(kotlin.collections.s.m(list));
                for (Integer num : list) {
                    kotlin.jvm.internal.i.c(num);
                    arrayList.add(hVar.a(num.intValue()));
                }
            }
            Iterable iterable = (Iterable) arrayList;
            ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(iterable));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList2.add(oVar.h.g((ProtoBuf$Type) it.next()));
            }
            ArrayList arrayListV = kotlin.collections.y.V(arrayList2, oVar.a.n.d(deserializedClassDescriptor));
            ArrayList<kotlin.reflect.jvm.internal.impl.descriptors.c0.b> arrayList3 = new ArrayList();
            Iterator it2 = arrayListV.iterator();
            while (it2.hasNext()) {
                kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = ((e0) it2.next()).F0().b();
                kotlin.reflect.jvm.internal.impl.descriptors.c0.b bVar = fVarB instanceof kotlin.reflect.jvm.internal.impl.descriptors.c0.b ? (kotlin.reflect.jvm.internal.impl.descriptors.c0.b) fVarB : null;
                if (bVar != null) {
                    arrayList3.add(bVar);
                }
            }
            if (!arrayList3.isEmpty()) {
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.u uVar = oVar.a.h;
                ArrayList arrayList4 = new ArrayList(kotlin.collections.s.m(arrayList3));
                for (kotlin.reflect.jvm.internal.impl.descriptors.c0.b bVar2 : arrayList3) {
                    kotlin.reflect.jvm.internal.impl.name.b bVarF = DescriptorUtilsKt.f(bVar2);
                    if (bVarF == null || (cVarA = bVarF.a()) == null || (strB = cVarA.a.a) == null) {
                        strB = bVar2.getName().b();
                        kotlin.jvm.internal.i.e(strB, "asString(...)");
                    }
                    arrayList4.add(strB);
                }
                uVar.a(deserializedClassDescriptor, arrayList4);
            }
            return kotlin.collections.y.i0(arrayListV);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.e1
        @NotNull
        public final List<z0> getParameters() {
            return this.c.invoke();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.h
        @NotNull
        public final x0 h() {
            return x0.a.a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.b
        /* JADX INFO: renamed from: n */
        public final kotlin.reflect.jvm.internal.impl.descriptors.d b() {
            return DeserializedClassDescriptor.this;
        }

        @NotNull
        public final String toString() {
            String str = DeserializedClassDescriptor.this.getName().a;
            kotlin.jvm.internal.i.e(str, "toString(...)");
            return str;
        }
    }

    @SourceDebugExtension({"SMAP\nDeserializedClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedClassDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,429:1\n1208#2,2:430\n1236#2,4:432\n1634#2,3:436\n1634#2,3:439\n1617#2,9:442\n1869#2:451\n1870#2:453\n1626#2:454\n1#3:452\n*S KotlinDebug\n*F\n+ 1 DeserializedClassDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors\n*L\n389#1:430,2\n389#1:432,4\n421#1:436,3\n422#1:439,3\n426#1:442,9\n426#1:451\n426#1:453\n426#1:454\n426#1:452\n*E\n"})
    public final class c {

        @NotNull
        public final LinkedHashMap a;

        @NotNull
        public final kotlin.reflect.jvm.internal.impl.storage.h<kotlin.reflect.jvm.internal.impl.name.f, kotlin.reflect.jvm.internal.impl.descriptors.d> b;

        @NotNull
        public final kotlin.reflect.jvm.internal.impl.storage.i<Set<kotlin.reflect.jvm.internal.impl.name.f>> c;

        public c() {
            List<ProtoBuf$EnumEntry> enumEntryList = DeserializedClassDescriptor.this.e.getEnumEntryList();
            kotlin.jvm.internal.i.e(enumEntryList, "getEnumEntryList(...)");
            List<ProtoBuf$EnumEntry> list = enumEntryList;
            int iA = h0.a(kotlin.collections.s.m(list));
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA < 16 ? 16 : iA);
            for (Object obj : list) {
                linkedHashMap.put(i0.b(DeserializedClassDescriptor.this.l.b, ((ProtoBuf$EnumEntry) obj).getName()), obj);
            }
            this.a = linkedHashMap;
            DeserializedClassDescriptor deserializedClassDescriptor = DeserializedClassDescriptor.this;
            this.b = deserializedClassDescriptor.l.a.a.f(new dw1.c0(this, deserializedClassDescriptor, 1));
            LockBasedStorageManager lockBasedStorageManager = DeserializedClassDescriptor.this.l.a.a;
            n nVar = new n(this, 0);
            lockBasedStorageManager.getClass();
            this.c = new LockBasedStorageManager.h(lockBasedStorageManager, nVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeserializedClassDescriptor(@NotNull kotlin.reflect.jvm.internal.impl.serialization.deserialization.o outerContext, @NotNull ProtoBuf$Class classProto, @NotNull gw1.d nameResolver, @NotNull gw1.a metadataVersion, @NotNull u0 sourceElement) {
        ClassKind classKind;
        nw1.k oVar;
        super(outerContext.a.a, i0.a(nameResolver, classProto.getFqName()).f());
        kotlin.jvm.internal.i.f(outerContext, "outerContext");
        kotlin.jvm.internal.i.f(classProto, "classProto");
        kotlin.jvm.internal.i.f(nameResolver, "nameResolver");
        kotlin.jvm.internal.i.f(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.i.f(sourceElement, "sourceElement");
        this.e = classProto;
        this.f = metadataVersion;
        this.g = sourceElement;
        this.h = i0.a(nameResolver, classProto.getFqName());
        this.i = l0.a((ProtoBuf$Modality) gw1.b.e.c(classProto.getFlags()));
        this.j = m0.a((ProtoBuf$Visibility) gw1.b.d.c(classProto.getFlags()));
        ProtoBuf$Class.Kind kind = (ProtoBuf$Class.Kind) gw1.b.f.c(classProto.getFlags());
        switch (kind == null ? -1 : l0.a.b[kind.ordinal()]) {
            case 1:
                classKind = ClassKind.CLASS;
                break;
            case 2:
                classKind = ClassKind.INTERFACE;
                break;
            case 3:
                classKind = ClassKind.ENUM_CLASS;
                break;
            case 4:
                classKind = ClassKind.ENUM_ENTRY;
                break;
            case 5:
                classKind = ClassKind.ANNOTATION_CLASS;
                break;
            case 6:
            case 7:
                classKind = ClassKind.OBJECT;
                break;
            default:
                classKind = ClassKind.CLASS;
                break;
        }
        this.k = classKind;
        List<ProtoBuf$TypeParameter> typeParameterList = classProto.getTypeParameterList();
        kotlin.jvm.internal.i.e(typeParameterList, "getTypeParameterList(...)");
        ProtoBuf$TypeTable typeTable = classProto.getTypeTable();
        kotlin.jvm.internal.i.e(typeTable, "getTypeTable(...)");
        gw1.h hVar = new gw1.h(typeTable);
        gw1.i iVar = gw1.i.b;
        ProtoBuf$VersionRequirementTable versionRequirementTable = classProto.getVersionRequirementTable();
        kotlin.jvm.internal.i.e(versionRequirementTable, "getVersionRequirementTable(...)");
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.o oVarA = outerContext.a(this, typeParameterList, nameResolver, hVar, gw1.i.a.a(versionRequirementTable), metadataVersion);
        this.l = oVarA;
        boolean zBooleanValue = gw1.b.m.c(classProto.getFlags()).booleanValue();
        ClassKind classKind2 = ClassKind.ENUM_CLASS;
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.m mVar = oVarA.a;
        if (classKind == classKind2) {
            oVar = new nw1.o(mVar.a, this, zBooleanValue || kotlin.jvm.internal.i.a(mVar.s.a(), Boolean.TRUE));
        } else {
            oVar = nw1.j.b.b;
        }
        this.m = oVar;
        this.n = new b();
        s0.a aVar = s0.e;
        LockBasedStorageManager storageManager = mVar.a;
        kotlin.reflect.jvm.internal.impl.types.checker.f kotlinTypeRefinerForOwnerModule = mVar.q.b();
        DeserializedClassDescriptor$memberScopeHolder$1 deserializedClassDescriptor$memberScopeHolder$1 = new DeserializedClassDescriptor$memberScopeHolder$1(this);
        aVar.getClass();
        kotlin.jvm.internal.i.f(storageManager, "storageManager");
        kotlin.jvm.internal.i.f(kotlinTypeRefinerForOwnerModule, "kotlinTypeRefinerForOwnerModule");
        this.o = new s0<>(this, storageManager, deserializedClassDescriptor$memberScopeHolder$1, kotlinTypeRefinerForOwnerModule);
        this.p = classKind == classKind2 ? new c() : null;
        kotlin.reflect.jvm.internal.impl.descriptors.i iVar2 = outerContext.c;
        this.q = iVar2;
        LockBasedStorageManager lockBasedStorageManager = mVar.a;
        d dVar = new d(this);
        lockBasedStorageManager.getClass();
        this.r = new LockBasedStorageManager.f(lockBasedStorageManager, dVar);
        e eVar = new e(this);
        lockBasedStorageManager.getClass();
        this.s = new LockBasedStorageManager.h(lockBasedStorageManager, eVar);
        f fVar = new f(this);
        lockBasedStorageManager.getClass();
        this.t = new LockBasedStorageManager.f(lockBasedStorageManager, fVar);
        g gVar = new g(this);
        lockBasedStorageManager.getClass();
        this.u = new LockBasedStorageManager.h(lockBasedStorageManager, gVar);
        h hVar2 = new h(this);
        lockBasedStorageManager.getClass();
        this.v = new LockBasedStorageManager.f(lockBasedStorageManager, hVar2);
        DeserializedClassDescriptor deserializedClassDescriptor = iVar2 instanceof DeserializedClassDescriptor ? (DeserializedClassDescriptor) iVar2 : null;
        this.w = new k0.a(classProto, oVarA.b, oVarA.d, sourceElement, deserializedClassDescriptor != null ? deserializedClassDescriptor.w : null);
        this.x = !gw1.b.c.c(classProto.getFlags()).booleanValue() ? rv1.g.a.a : new d0(lockBasedStorageManager, new i(this));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    public final boolean B0() {
        return gw1.b.h.c(this.e.getFlags()).booleanValue();
    }

    public final a D0() {
        return (a) this.o.a(this.l.a.q.b());
    }

    public final n0 E0(kotlin.reflect.jvm.internal.impl.name.f fVar) {
        Iterator it = D0().b(fVar, NoLookupLocation.FROM_DESERIALIZATION).iterator();
        boolean z = false;
        Object obj = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z) {
                    break;
                }
                break;
            }
            Object next = it.next();
            if (((kotlin.reflect.jvm.internal.impl.descriptors.n0) next).J() == null) {
                if (!z) {
                    z = true;
                    obj = next;
                }
            }
            obj = null;
            break;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.n0 n0Var = (kotlin.reflect.jvm.internal.impl.descriptors.n0) obj;
        return (n0) (n0Var != null ? n0Var.getType() : null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    @Nullable
    public final d1<n0> O() {
        return this.v.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.x
    public final boolean R() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    @Override // tv1.a, kotlin.reflect.jvm.internal.impl.descriptors.d
    @NotNull
    public final List<q0> S() {
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.o oVar = this.l;
        gw1.h hVar = oVar.d;
        ProtoBuf$Class protoBuf$Class = this.e;
        kotlin.jvm.internal.i.f(protoBuf$Class, "<this>");
        List<ProtoBuf$Type> contextReceiverTypeList = protoBuf$Class.getContextReceiverTypeList();
        boolean zIsEmpty = contextReceiverTypeList.isEmpty();
        ?? arrayList = contextReceiverTypeList;
        if (zIsEmpty) {
            arrayList = 0;
        }
        if (arrayList == 0) {
            List<Integer> contextReceiverTypeIdList = protoBuf$Class.getContextReceiverTypeIdList();
            kotlin.jvm.internal.i.e(contextReceiverTypeIdList, "getContextReceiverTypeIdList(...)");
            List<Integer> list = contextReceiverTypeIdList;
            arrayList = new ArrayList(kotlin.collections.s.m(list));
            for (Integer num : list) {
                kotlin.jvm.internal.i.c(num);
                arrayList.add(hVar.a(num.intValue()));
            }
        }
        Iterable iterable = (Iterable) arrayList;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(iterable));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList2.add(new p0(C0(), new ow1.b(this, oVar.h.g((ProtoBuf$Type) it.next()), null), rv1.g.a.a));
        }
        return arrayList2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    public final boolean T() {
        return gw1.b.f.c(this.e.getFlags()) == ProtoBuf$Class.Kind.COMPANION_OBJECT;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    public final boolean W() {
        return gw1.b.l.c(this.e.getFlags()).booleanValue();
    }

    @Override // tv1.d0
    @NotNull
    public final nw1.j a0(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.f kotlinTypeRefiner) {
        kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.o.a(kotlinTypeRefiner);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.x
    public final boolean b0() {
        return gw1.b.j.c(this.e.getFlags()).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.i d() {
        return this.q;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    public final nw1.j d0() {
        return this.m;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.d e0() {
        return this.t.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.l
    @NotNull
    public final u0 f() {
        return this.g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.f
    @NotNull
    public final e1 g() {
        return this.n;
    }

    @Override // rv1.a
    @NotNull
    public final rv1.g getAnnotations() {
        return this.x;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    @NotNull
    public final ClassKind getKind() {
        return this.k;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d, kotlin.reflect.jvm.internal.impl.descriptors.x, kotlin.reflect.jvm.internal.impl.descriptors.m
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.q getVisibility() {
        return this.j;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    @NotNull
    public final Collection<kotlin.reflect.jvm.internal.impl.descriptors.c> h() {
        return this.s.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.x
    public final boolean isExternal() {
        return gw1.b.i.c(this.e.getFlags()).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    public final boolean isInline() {
        if (!gw1.b.k.c(this.e.getFlags()).booleanValue()) {
            return false;
        }
        gw1.a aVar = this.f;
        int i = aVar.b;
        if (i >= 1) {
            if (i > 1) {
                return false;
            }
            int i2 = aVar.c;
            if (i2 >= 4 && (i2 > 4 || aVar.d > 1)) {
                return false;
            }
        }
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    public final boolean isValue() {
        return gw1.b.k.c(this.e.getFlags()).booleanValue() && this.f.a(1, 4, 2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d, kotlin.reflect.jvm.internal.impl.descriptors.g
    @NotNull
    public final List<z0> o() {
        return this.l.h.b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d, kotlin.reflect.jvm.internal.impl.descriptors.x
    @NotNull
    public final Modality p() {
        return this.i;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("deserialized ");
        sb.append(b0() ? "expect " : "");
        sb.append("class ");
        sb.append(getName());
        return sb.toString();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    @NotNull
    public final Collection<kotlin.reflect.jvm.internal.impl.descriptors.d> u() {
        return this.u.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.g
    public final boolean w() {
        return gw1.b.g.c(this.e.getFlags()).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.c z() {
        return this.r.invoke();
    }
}
