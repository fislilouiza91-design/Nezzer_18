package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeAlias;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirementTable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nDeserializedPackageMemberScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedPackageMemberScope.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedPackageMemberScope\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,81:1\n1374#2:82\n1460#2,5:83\n1761#2,3:88\n*S KotlinDebug\n*F\n+ 1 DeserializedPackageMemberScope.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedPackageMemberScope\n*L\n55#1:82\n55#1:83,5\n58#1:88,3\n*E\n"})
public final class x extends t {

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.d0 g;

    @NotNull
    public final String h;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.c i;

    public x(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d0 packageDescriptor, @NotNull ProtoBuf$Package protoBuf$Package, @NotNull gw1.d nameResolver, @NotNull gw1.a metadataVersion, @Nullable kotlin.reflect.jvm.internal.impl.load.kotlin.q qVar, @NotNull kotlin.reflect.jvm.internal.impl.serialization.deserialization.m components, @NotNull String debugName, @NotNull kv1.a aVar) {
        kotlin.jvm.internal.i.f(packageDescriptor, "packageDescriptor");
        kotlin.jvm.internal.i.f(nameResolver, "nameResolver");
        kotlin.jvm.internal.i.f(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.i.f(components, "components");
        kotlin.jvm.internal.i.f(debugName, "debugName");
        ProtoBuf$TypeTable typeTable = protoBuf$Package.getTypeTable();
        kotlin.jvm.internal.i.e(typeTable, "getTypeTable(...)");
        gw1.h hVar = new gw1.h(typeTable);
        gw1.i iVar = gw1.i.b;
        ProtoBuf$VersionRequirementTable versionRequirementTable = protoBuf$Package.getVersionRequirementTable();
        kotlin.jvm.internal.i.e(versionRequirementTable, "getVersionRequirementTable(...)");
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.o oVarA = components.a(packageDescriptor, nameResolver, hVar, gw1.i.a.a(versionRequirementTable), metadataVersion, qVar);
        List<ProtoBuf$Function> functionList = protoBuf$Package.getFunctionList();
        kotlin.jvm.internal.i.e(functionList, "getFunctionList(...)");
        List<ProtoBuf$Property> propertyList = protoBuf$Package.getPropertyList();
        kotlin.jvm.internal.i.e(propertyList, "getPropertyList(...)");
        List<ProtoBuf$TypeAlias> typeAliasList = protoBuf$Package.getTypeAliasList();
        kotlin.jvm.internal.i.e(typeAliasList, "getTypeAliasList(...)");
        super(oVarA, functionList, propertyList, typeAliasList, aVar);
        this.g = packageDescriptor;
        this.h = debugName;
        this.i = packageDescriptor.c();
    }

    @Override // nw1.k, nw1.m
    public final Collection d(nw1.d kindFilter, kv1.l lVar) {
        kotlin.jvm.internal.i.f(kindFilter, "kindFilter");
        Collection collectionI = i(kindFilter, lVar, NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
        Iterable<sv1.b> iterable = this.b.a.k;
        ArrayList arrayList = new ArrayList();
        Iterator<sv1.b> it = iterable.iterator();
        while (it.hasNext()) {
            kotlin.collections.v.q(arrayList, it.next().a(this.i));
        }
        return kotlin.collections.y.V(collectionI, arrayList);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t, nw1.k, nw1.m
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.f e(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull xv1.b location) {
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(location, "location");
        wv1.a.b(this.b.a.i, location, this.g, name);
        return super.e(name, location);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.b l(@NotNull kotlin.reflect.jvm.internal.impl.name.f name) {
        kotlin.jvm.internal.i.f(name, "name");
        return new kotlin.reflect.jvm.internal.impl.name.b(this.i, name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t
    @Nullable
    public final Set<kotlin.reflect.jvm.internal.impl.name.f> n() {
        return EmptySet.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t
    @NotNull
    public final Set<kotlin.reflect.jvm.internal.impl.name.f> o() {
        return EmptySet.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t
    @NotNull
    public final Set<kotlin.reflect.jvm.internal.impl.name.f> p() {
        return EmptySet.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t
    public final boolean q(@NotNull kotlin.reflect.jvm.internal.impl.name.f name) {
        kotlin.jvm.internal.i.f(name, "name");
        if (super.q(name)) {
            return true;
        }
        Iterable<sv1.b> iterable = this.b.a.k;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return false;
        }
        Iterator<sv1.b> it = iterable.iterator();
        while (it.hasNext()) {
            if (it.next().b(this.i, name)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final String toString() {
        return this.h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t
    public final void h(@NotNull ArrayList arrayList, @NotNull kv1.l lVar) {
    }
}
