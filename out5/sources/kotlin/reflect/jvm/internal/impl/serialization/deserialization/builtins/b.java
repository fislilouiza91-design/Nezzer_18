package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.reflect.jvm.internal.impl.descriptors.c0;
import kotlin.reflect.jvm.internal.impl.descriptors.g0;
import kotlin.reflect.jvm.internal.impl.descriptors.z;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.e;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.m;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.p;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;
import qv1.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nBuiltInsLoaderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuiltInsLoaderImpl.kt\norg/jetbrains/kotlin/serialization/deserialization/builtins/BuiltInsLoaderImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,93:1\n1617#2,9:94\n1869#2:103\n1870#2:106\n1626#2:107\n1#3:104\n1#3:105\n*S KotlinDebug\n*F\n+ 1 BuiltInsLoaderImpl.kt\norg/jetbrains/kotlin/serialization/deserialization/builtins/BuiltInsLoaderImpl\n*L\n57#1:94,9\n57#1:103\n57#1:106\n57#1:107\n57#1:105\n*E\n"})
public final class b implements qv1.b {

    @NotNull
    public final d b = new d();

    @Override // qv1.b
    @NotNull
    public final g0 a(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull z builtInsModule, @NotNull Iterable classDescriptorFactories, @NotNull sv1.c platformDependentDeclarationFilter, @NotNull sv1.a additionalClassPartsProvider, boolean z) {
        i.f(builtInsModule, "builtInsModule");
        i.f(classDescriptorFactories, "classDescriptorFactories");
        i.f(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        i.f(additionalClassPartsProvider, "additionalClassPartsProvider");
        Set<kotlin.reflect.jvm.internal.impl.name.c> packageFqNames = n.r;
        BuiltInsLoaderImpl$createPackageFragmentProvider$1 builtInsLoaderImpl$createPackageFragmentProvider$1 = new BuiltInsLoaderImpl$createPackageFragmentProvider$1(this.b);
        i.f(packageFqNames, "packageFqNames");
        ArrayList arrayList = new ArrayList();
        for (kotlin.reflect.jvm.internal.impl.name.c cVar : packageFqNames) {
            a.m.getClass();
            InputStream inputStreamInvoke = builtInsLoaderImpl$createPackageFragmentProvider$1.invoke(a.a(cVar));
            c cVarA = inputStreamInvoke != null ? c.a.a(cVar, lockBasedStorageManager, builtInsModule, inputStreamInvoke) : null;
            if (cVarA != null) {
                arrayList.add(cVarA);
            }
        }
        g0 g0Var = new g0(arrayList);
        c0 c0Var = new c0(lockBasedStorageManager, builtInsModule);
        p pVar = new p(g0Var);
        a aVar = a.m;
        m mVar = new m(lockBasedStorageManager, builtInsModule, pVar, new e(builtInsModule, c0Var, aVar), g0Var, classDescriptorFactories, c0Var, additionalClassPartsProvider, platformDependentDeclarationFilter, aVar.a, null, new mw1.a(lockBasedStorageManager, EmptyList.INSTANCE), 851968);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((c) it.next()).D0(mVar);
        }
        return g0Var;
    }
}
