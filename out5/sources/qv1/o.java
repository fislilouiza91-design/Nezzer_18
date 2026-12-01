package qv1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.t;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;
import tv1.i0;
import tv1.q;
import tv1.v0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nsuspendFunctionTypes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 suspendFunctionTypes.kt\norg/jetbrains/kotlin/builtins/SuspendFunctionTypesKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n1563#2:66\n1634#2,3:67\n1#3:70\n*S KotlinDebug\n*F\n+ 1 suspendFunctionTypes.kt\norg/jetbrains/kotlin/builtins/SuspendFunctionTypesKt\n*L\n54#1:66\n54#1:67,3\n*E\n"})
public final class o {

    @NotNull
    public static final i0 a;

    static {
        qw1.i iVar = qw1.i.a;
        q qVar = new q(qw1.i.b, n.f);
        ClassKind classKind = ClassKind.INTERFACE;
        kotlin.reflect.jvm.internal.impl.name.f fVarF = n.g.a.f();
        LockBasedStorageManager.a aVar = LockBasedStorageManager.e;
        i0 i0Var = new i0(qVar, classKind, fVarF, aVar);
        Modality modality = Modality.ABSTRACT;
        if (modality == null) {
            i0.w0(6);
            throw null;
        }
        i0Var.h = modality;
        kotlin.reflect.jvm.internal.impl.descriptors.p.h hVar = kotlin.reflect.jvm.internal.impl.descriptors.p.e;
        if (hVar == null) {
            i0.w0(9);
            throw null;
        }
        i0Var.i = hVar;
        List listB = kotlin.collections.q.b(v0.G0(i0Var, Variance.IN_VARIANCE, kotlin.reflect.jvm.internal.impl.name.f.i("T"), 0, aVar));
        if (i0Var.k != null) {
            throw new IllegalStateException("Type parameters are already set for " + i0Var.getName());
        }
        ArrayList arrayList = new ArrayList(listB);
        i0Var.k = arrayList;
        i0Var.j = new kotlin.reflect.jvm.internal.impl.types.l(i0Var, arrayList, i0Var.l, i0Var.m);
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            i0.w0(13);
            throw null;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((tv1.k) ((t) it.next())).L0(i0Var.n());
        }
        a = i0Var;
    }
}
