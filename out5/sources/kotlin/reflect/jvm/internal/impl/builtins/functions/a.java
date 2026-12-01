package kotlin.reflect.jvm.internal.impl.builtins.functions;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.EmptySet;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.reflect.jvm.internal.impl.descriptors.d0;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qv1.h;
import tv1.h0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nBuiltInFictitiousFunctionClassFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuiltInFictitiousFunctionClassFactory.kt\norg/jetbrains/kotlin/builtins/functions/BuiltInFictitiousFunctionClassFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,70:1\n808#2,11:71\n808#2,11:82\n*S KotlinDebug\n*F\n+ 1 BuiltInFictitiousFunctionClassFactory.kt\norg/jetbrains/kotlin/builtins/functions/BuiltInFictitiousFunctionClassFactory\n*L\n55#1:71,11\n59#1:82,11\n*E\n"})
public final class a implements sv1.b {

    @NotNull
    public final LockBasedStorageManager a;

    @NotNull
    public final h0 b;

    public a(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull h0 module) {
        i.f(module, "module");
        this.a = lockBasedStorageManager;
        this.b = module;
    }

    @Override // sv1.b
    @NotNull
    public final Collection<kotlin.reflect.jvm.internal.impl.descriptors.d> a(@NotNull kotlin.reflect.jvm.internal.impl.name.c packageFqName) {
        i.f(packageFqName, "packageFqName");
        return EmptySet.INSTANCE;
    }

    @Override // sv1.b
    public final boolean b(@NotNull kotlin.reflect.jvm.internal.impl.name.c packageFqName, @NotNull kotlin.reflect.jvm.internal.impl.name.f name) {
        i.f(packageFqName, "packageFqName");
        i.f(name, "name");
        String strB = name.b();
        i.e(strB, "asString(...)");
        return (t.t(strB, "Function", false) || t.t(strB, "KFunction", false) || t.t(strB, "SuspendFunction", false) || t.t(strB, "KSuspendFunction", false)) && f.c.a(strB, packageFqName) != null;
    }

    @Override // sv1.b
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.d c(@NotNull kotlin.reflect.jvm.internal.impl.name.b classId) {
        i.f(classId, "classId");
        if (classId.c || classId.g()) {
            return null;
        }
        String str = classId.b.a.a;
        if (!w.u(str, "Function", false)) {
            return null;
        }
        f fVar = f.c;
        kotlin.reflect.jvm.internal.impl.name.c cVar = classId.a;
        f.a aVarA = fVar.a(str, cVar);
        if (aVarA == null) {
            return null;
        }
        List<d0> listQ = this.b.c0(cVar).q();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listQ) {
            if (obj instanceof qv1.c) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (obj2 instanceof h) {
                arrayList2.add(obj2);
            }
        }
        qv1.c cVar2 = (h) y.I(arrayList2);
        if (cVar2 == null) {
            cVar2 = (qv1.c) y.G(arrayList);
        }
        return new b(this.a, cVar2, aVarA.a, aVarA.b);
    }
}
