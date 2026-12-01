package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import com.taobao.zcache.global.ZCacheGlobal;
import com.uc.webview.export.extension.SettingKeys;
import java.util.List;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.b1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class m {

    @NotNull
    public final LockBasedStorageManager a;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.z b;

    @NotNull
    public final n c;

    @NotNull
    public final i d;

    @NotNull
    public final d<rv1.c, kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>> e;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.i0 f;

    @NotNull
    public final y g;

    @NotNull
    public final u h;

    @NotNull
    public final xv1.c i;

    @NotNull
    public final v j;

    @NotNull
    public final Iterable<sv1.b> k;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.c0 l;

    @NotNull
    public final l.a m;

    @NotNull
    public final sv1.a n;

    @NotNull
    public final sv1.c o;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.protobuf.e p;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.checker.l q;

    @NotNull
    public final List<b1> r;

    @NotNull
    public final t s;

    @NotNull
    public final k t;

    public m(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.z moduleDescriptor, @NotNull i iVar, @NotNull d dVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i0 i0Var, @NotNull u uVar, @NotNull v vVar, @NotNull Iterable fictitiousClassDescriptorFactories, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.c0 c0Var, @NotNull sv1.a additionalClassPartsProvider, @NotNull sv1.c platformDependentDeclarationFilter, @NotNull kotlin.reflect.jvm.internal.impl.protobuf.e extensionRegistryLite, @NotNull kotlin.reflect.jvm.internal.impl.types.checker.l kotlinTypeChecker, @NotNull mw1.a aVar, @NotNull List list, @NotNull t enumEntriesDeserializationSupport) {
        n nVar = n.a;
        y yVar = y.a;
        xv1.c cVar = xv1.c.a;
        l.a aVar2 = l.a;
        kotlin.jvm.internal.i.f(moduleDescriptor, "moduleDescriptor");
        kotlin.jvm.internal.i.f(fictitiousClassDescriptorFactories, "fictitiousClassDescriptorFactories");
        kotlin.jvm.internal.i.f(additionalClassPartsProvider, "additionalClassPartsProvider");
        kotlin.jvm.internal.i.f(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        kotlin.jvm.internal.i.f(extensionRegistryLite, "extensionRegistryLite");
        kotlin.jvm.internal.i.f(kotlinTypeChecker, "kotlinTypeChecker");
        kotlin.jvm.internal.i.f(enumEntriesDeserializationSupport, "enumEntriesDeserializationSupport");
        this.a = lockBasedStorageManager;
        this.b = moduleDescriptor;
        this.c = nVar;
        this.d = iVar;
        this.e = dVar;
        this.f = i0Var;
        this.g = yVar;
        this.h = uVar;
        this.i = cVar;
        this.j = vVar;
        this.k = fictitiousClassDescriptorFactories;
        this.l = c0Var;
        this.m = aVar2;
        this.n = additionalClassPartsProvider;
        this.o = platformDependentDeclarationFilter;
        this.p = extensionRegistryLite;
        this.q = kotlinTypeChecker;
        this.r = list;
        this.s = enumEntriesDeserializationSupport;
        this.t = new k(this);
    }

    @NotNull
    public final o a(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d0 descriptor, @NotNull gw1.d nameResolver, @NotNull gw1.h hVar, @NotNull gw1.i versionRequirementTable, @NotNull gw1.a metadataVersion, @Nullable kotlin.reflect.jvm.internal.impl.load.kotlin.q qVar) {
        kotlin.jvm.internal.i.f(descriptor, "descriptor");
        kotlin.jvm.internal.i.f(nameResolver, "nameResolver");
        kotlin.jvm.internal.i.f(versionRequirementTable, "versionRequirementTable");
        kotlin.jvm.internal.i.f(metadataVersion, "metadataVersion");
        return new o(this, nameResolver, descriptor, hVar, versionRequirementTable, metadataVersion, qVar, null, EmptyList.INSTANCE);
    }

    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.d b(@NotNull kotlin.reflect.jvm.internal.impl.name.b classId) {
        kotlin.jvm.internal.i.f(classId, "classId");
        Set<kotlin.reflect.jvm.internal.impl.name.b> set = k.c;
        return this.t.a(classId, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public m(LockBasedStorageManager lockBasedStorageManager, kotlin.reflect.jvm.internal.impl.descriptors.z zVar, p pVar, e eVar, kotlin.reflect.jvm.internal.impl.descriptors.i0 i0Var, Iterable iterable, kotlin.reflect.jvm.internal.impl.descriptors.c0 c0Var, sv1.a aVar, sv1.c cVar, kotlin.reflect.jvm.internal.impl.protobuf.e eVar2, kotlin.reflect.jvm.internal.impl.types.checker.m mVar, mw1.a aVar2, int i) {
        kotlin.reflect.jvm.internal.impl.types.checker.m mVar2;
        u.a aVar3 = u.a;
        v.a aVar4 = v.a.a;
        t tVar = x.a;
        if ((i & ZCacheGlobal.ZCacheFeatureDisableIncrement) != 0) {
            kotlin.reflect.jvm.internal.impl.types.checker.l.b.getClass();
            mVar2 = kotlin.reflect.jvm.internal.impl.types.checker.l.a.b;
        } else {
            mVar2 = mVar;
        }
        this(lockBasedStorageManager, zVar, pVar, eVar, i0Var, aVar3, aVar4, iterable, c0Var, aVar, cVar, eVar2, mVar2, aVar2, kotlin.collections.q.b(kotlin.reflect.jvm.internal.impl.types.o.a), (i & SettingKeys.CREATE_FLAG_RENDER_STRATEGY_ONLY_VALID_ONCE) != 0 ? t.a.a : tVar);
    }
}
