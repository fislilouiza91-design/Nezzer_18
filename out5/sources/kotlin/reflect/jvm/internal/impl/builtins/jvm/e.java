package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.List;
import kotlin.collections.EmptySet;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.z;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import tv1.h0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements kv1.a {
    public final g a;
    public final LockBasedStorageManager b;

    public e(g gVar, LockBasedStorageManager lockBasedStorageManager) {
        this.a = gVar;
        this.b = lockBasedStorageManager;
    }

    @Override // kv1.a
    public final Object invoke() {
        g gVar = this.a;
        kv1.l<z, kotlin.reflect.jvm.internal.impl.descriptors.i> lVar = gVar.b;
        h0 h0Var = gVar.a;
        kotlin.reflect.jvm.internal.impl.descriptors.i iVarInvoke = lVar.invoke(h0Var);
        Modality modality = Modality.ABSTRACT;
        ClassKind classKind = ClassKind.INTERFACE;
        List listB = kotlin.collections.q.b(h0Var.d.e());
        kotlin.reflect.jvm.internal.impl.name.f fVar = g.g;
        LockBasedStorageManager lockBasedStorageManager = this.b;
        tv1.m mVar = new tv1.m(iVarInvoke, fVar, modality, classKind, listB, lockBasedStorageManager);
        mVar.D0(new a(lockBasedStorageManager, mVar), EmptySet.INSTANCE, null);
        return mVar;
    }
}
