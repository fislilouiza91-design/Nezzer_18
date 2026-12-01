package kotlin.reflect.jvm.internal;

import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer;
import kotlin.reflect.jvm.internal.impl.load.java.JavaTypeEnhancementState;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nmoduleByClassLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 moduleByClassLoader.kt\nkotlin/reflect/jvm/internal/ModuleByClassLoaderKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
public final class s2 {

    @NotNull
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    @NotNull
    public static final vv1.j a(@NotNull Class<?> cls) {
        sv1.a aVarK;
        sv1.c cVarK;
        kotlin.jvm.internal.i.f(cls, "<this>");
        ClassLoader classLoaderD = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.d(cls);
        a3 a3Var = new a3(classLoaderD);
        ConcurrentHashMap concurrentHashMap = a;
        WeakReference weakReference = (WeakReference) concurrentHashMap.get(a3Var);
        if (weakReference != null) {
            vv1.j jVar = (vv1.j) weakReference.get();
            if (jVar != null) {
                return jVar;
            }
            concurrentHashMap.remove(a3Var, weakReference);
        }
        vv1.g gVar = new vv1.g(classLoaderD);
        ClassLoader classLoader = kotlin.l.class.getClassLoader();
        kotlin.jvm.internal.i.e(classLoader, "getClassLoader(...)");
        vv1.g gVar2 = new vv1.g(classLoader);
        vv1.d dVar = new vv1.d(classLoaderD);
        String moduleName = "runtime module for " + classLoaderD;
        vv1.i iVar = vv1.i.b;
        vv1.k kVar = vv1.k.a;
        kotlin.jvm.internal.i.f(moduleName, "moduleName");
        LockBasedStorageManager lockBasedStorageManager = new LockBasedStorageManager("DeserializationComponentsForJava.ModuleData");
        JvmBuiltIns jvmBuiltIns = new JvmBuiltIns(lockBasedStorageManager, JvmBuiltIns.Kind.FROM_DEPENDENCIES);
        tv1.h0 h0Var = new tv1.h0(kotlin.reflect.jvm.internal.impl.name.f.k("<" + moduleName + '>'), lockBasedStorageManager, jvmBuiltIns, 56);
        kotlin.reflect.jvm.internal.impl.storage.k kVar2 = lockBasedStorageManager.a;
        kVar2.lock();
        try {
            if (jvmBuiltIns.a != null) {
                throw new AssertionError("Built-ins module is already set: " + jvmBuiltIns.a + " (attempting to reset to " + h0Var + ")");
            }
            jvmBuiltIns.a = h0Var;
            kVar2.unlock();
            jvmBuiltIns.f = new kotlin.reflect.jvm.internal.impl.builtins.jvm.i(h0Var);
            kotlin.reflect.jvm.internal.impl.load.kotlin.n nVar = new kotlin.reflect.jvm.internal.impl.load.kotlin.n();
            zv1.n nVar2 = new zv1.n();
            kotlin.reflect.jvm.internal.impl.descriptors.c0 c0Var = new kotlin.reflect.jvm.internal.impl.descriptors.c0(lockBasedStorageManager, h0Var);
            kotlin.reflect.jvm.internal.impl.load.kotlin.b0.a aVar = kotlin.reflect.jvm.internal.impl.load.kotlin.b0.a.a;
            yv1.n.a aVar2 = yv1.n.a;
            yv1.j jVar2 = yv1.j.a;
            EmptyList emptyList = EmptyList.INSTANCE;
            mw1.a aVar3 = new mw1.a(lockBasedStorageManager, emptyList);
            kotlin.reflect.jvm.internal.impl.descriptors.x0.a aVar4 = kotlin.reflect.jvm.internal.impl.descriptors.x0.a.a;
            xv1.c cVar = xv1.c.a;
            qv1.m mVar = new qv1.m(h0Var, c0Var);
            JavaTypeEnhancementState javaTypeEnhancementState = JavaTypeEnhancementState.d;
            kotlin.jvm.internal.i.f(javaTypeEnhancementState, "javaTypeEnhancementState");
            kotlin.reflect.jvm.internal.impl.load.java.b bVar = new kotlin.reflect.jvm.internal.impl.load.java.b(javaTypeEnhancementState);
            zv1.e eVar = zv1.e.a;
            dw1.j1 j1Var = new dw1.j1();
            kotlin.reflect.jvm.internal.impl.load.java.p pVar = kotlin.reflect.jvm.internal.impl.load.java.p.a;
            kotlin.reflect.jvm.internal.impl.types.checker.l.b.getClass();
            kotlin.reflect.jvm.internal.impl.types.checker.m mVar2 = kotlin.reflect.jvm.internal.impl.types.checker.l.a.b;
            zv1.j jVar3 = new zv1.j(new zv1.d(lockBasedStorageManager, dVar, gVar, nVar, aVar2, iVar, jVar2, aVar3, kVar, nVar2, aVar, aVar4, cVar, h0Var, mVar, bVar, j1Var, pVar, eVar, mVar2, javaTypeEnhancementState, new kotlin.reflect.jvm.internal.impl.load.kotlin.l()));
            gw1.c metadataVersion = gw1.c.g;
            kotlin.jvm.internal.i.f(metadataVersion, "metadataVersion");
            kotlin.reflect.jvm.internal.impl.load.kotlin.o oVar = new kotlin.reflect.jvm.internal.impl.load.kotlin.o(nVar, gVar);
            kotlin.reflect.jvm.internal.impl.load.kotlin.i iVar2 = new kotlin.reflect.jvm.internal.impl.load.kotlin.i(h0Var, c0Var, lockBasedStorageManager, gVar);
            iVar2.f = metadataVersion;
            List listB = kotlin.collections.q.b(kotlin.reflect.jvm.internal.impl.types.o.a);
            qv1.l lVar = h0Var.d;
            JvmBuiltIns jvmBuiltIns2 = lVar instanceof JvmBuiltIns ? (JvmBuiltIns) lVar : null;
            kotlin.reflect.jvm.internal.impl.load.kotlin.p pVar2 = kotlin.reflect.jvm.internal.impl.load.kotlin.p.a;
            if (jvmBuiltIns2 == null || (aVarK = jvmBuiltIns2.K()) == null) {
                aVarK = sv1.a.C0155a.a;
            }
            sv1.a aVar5 = aVarK;
            if (jvmBuiltIns2 == null || (cVarK = jvmBuiltIns2.K()) == null) {
                cVarK = sv1.c.b.a;
            }
            kotlin.reflect.jvm.internal.impl.serialization.deserialization.m mVar3 = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.m(lockBasedStorageManager, h0Var, oVar, iVar2, jVar3, iVar, pVar2, emptyList, c0Var, aVar5, cVarK, hw1.g.a, mVar2, new mw1.a(lockBasedStorageManager, emptyList), listB, kotlin.reflect.jvm.internal.impl.serialization.deserialization.x.a);
            nVar.a = mVar3;
            nVar2.a = new lw1.c(jVar3);
            JvmBuiltInsCustomizer additionalClassPartsProvider = jvmBuiltIns.K();
            JvmBuiltInsCustomizer platformDependentDeclarationFilter = jvmBuiltIns.K();
            mw1.a aVar6 = new mw1.a(lockBasedStorageManager, emptyList);
            kotlin.jvm.internal.i.f(additionalClassPartsProvider, "additionalClassPartsProvider");
            kotlin.jvm.internal.i.f(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
            kotlin.reflect.jvm.internal.impl.builtins.jvm.s sVar = new kotlin.reflect.jvm.internal.impl.builtins.jvm.s(lockBasedStorageManager, gVar2, h0Var);
            kotlin.reflect.jvm.internal.impl.serialization.deserialization.p pVar3 = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.p(sVar);
            kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.a aVar7 = kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.a.m;
            sVar.d = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.m(lockBasedStorageManager, h0Var, pVar3, new kotlin.reflect.jvm.internal.impl.serialization.deserialization.e(h0Var, c0Var, aVar7), sVar, kotlin.collections.r.g(new kotlin.reflect.jvm.internal.impl.builtins.functions.a(lockBasedStorageManager, h0Var), new kotlin.reflect.jvm.internal.impl.builtins.jvm.g(lockBasedStorageManager, h0Var)), c0Var, additionalClassPartsProvider, platformDependentDeclarationFilter, aVar7.a, mVar2, aVar6, 262144);
            List descriptors = kotlin.collections.o.z(new tv1.h0[]{h0Var});
            kotlin.jvm.internal.i.f(descriptors, "descriptors");
            EmptySet friends = EmptySet.INSTANCE;
            kotlin.jvm.internal.i.f(friends, "friends");
            h0Var.g = new tv1.e0(descriptors, friends, emptyList, friends);
            h0Var.h = new tv1.n(kotlin.collections.r.g(jVar3, sVar), "CompositeProvider@RuntimeModuleData for " + h0Var);
            vv1.j jVar4 = new vv1.j(mVar3, new vv1.a(nVar, gVar));
            while (true) {
                WeakReference weakReference2 = (WeakReference) concurrentHashMap.putIfAbsent(a3Var, new WeakReference(jVar4));
                if (weakReference2 == null) {
                    return jVar4;
                }
                vv1.j jVar5 = (vv1.j) weakReference2.get();
                if (jVar5 != null) {
                    return jVar5;
                }
                concurrentHashMap.remove(a3Var, weakReference2);
            }
        } catch (Throwable th) {
            try {
                lockBasedStorageManager.b.getClass();
                throw th;
            } catch (Throwable th2) {
                kVar2.unlock();
                throw th2;
            }
        }
    }
}
