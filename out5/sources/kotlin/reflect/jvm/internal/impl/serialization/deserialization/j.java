package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j implements kv1.l {
    public final k a;

    public j(k kVar) {
        this.a = kVar;
    }

    @Override // kv1.l
    public final Object invoke(Object obj) {
        h hVarA;
        Object next;
        o oVarA;
        q qVar;
        kotlin.reflect.jvm.internal.impl.name.f fVarF;
        kotlin.reflect.jvm.internal.impl.descriptors.d dVarC;
        k.a key = (k.a) obj;
        kotlin.jvm.internal.i.f(key, "key");
        k kVar = this.a;
        kVar.getClass();
        m mVar = kVar.a;
        Iterator<sv1.b> it = mVar.k.iterator();
        do {
            boolean zHasNext = it.hasNext();
            kotlin.reflect.jvm.internal.impl.name.b bVar = key.a;
            if (!zHasNext) {
                if (!k.c.contains(bVar) && ((hVarA = key.b) != null || (hVarA = mVar.d.a(bVar)) != null)) {
                    kotlin.reflect.jvm.internal.impl.name.b bVarE = bVar.e();
                    gw1.d dVar = hVarA.a;
                    ProtoBuf$Class protoBuf$Class = hVarA.b;
                    gw1.a aVar = hVarA.c;
                    if (bVarE != null) {
                        kotlin.reflect.jvm.internal.impl.descriptors.d dVarA = kVar.a(bVarE, null);
                        DeserializedClassDescriptor deserializedClassDescriptor = dVarA instanceof DeserializedClassDescriptor ? (DeserializedClassDescriptor) dVarA : null;
                        if (deserializedClassDescriptor != null) {
                            if (deserializedClassDescriptor.D0().m().contains(bVar.f())) {
                                oVarA = deserializedClassDescriptor.l;
                                return new DeserializedClassDescriptor(oVarA, protoBuf$Class, dVar, aVar, hVarA.d);
                            }
                        }
                    } else {
                        Iterator it2 = kotlin.reflect.jvm.internal.impl.descriptors.h0.c(mVar.f, bVar.a).iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                            kotlin.reflect.jvm.internal.impl.descriptors.d0 d0Var = (kotlin.reflect.jvm.internal.impl.descriptors.d0) next;
                            if (!(d0Var instanceof q)) {
                                break;
                            }
                            qVar = (q) d0Var;
                            fVarF = bVar.f();
                            qVar.getClass();
                        } while (!((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t) ((s) qVar).l()).m().contains(fVarF));
                        kotlin.reflect.jvm.internal.impl.descriptors.d0 d0Var2 = (kotlin.reflect.jvm.internal.impl.descriptors.d0) next;
                        if (d0Var2 != null) {
                            ProtoBuf$TypeTable typeTable = protoBuf$Class.getTypeTable();
                            kotlin.jvm.internal.i.e(typeTable, "getTypeTable(...)");
                            gw1.h hVar = new gw1.h(typeTable);
                            gw1.i iVar = gw1.i.b;
                            ProtoBuf$VersionRequirementTable versionRequirementTable = protoBuf$Class.getVersionRequirementTable();
                            kotlin.jvm.internal.i.e(versionRequirementTable, "getVersionRequirementTable(...)");
                            oVarA = kVar.a.a(d0Var2, dVar, hVar, gw1.i.a.a(versionRequirementTable), aVar, null);
                            aVar = aVar;
                            return new DeserializedClassDescriptor(oVarA, protoBuf$Class, dVar, aVar, hVarA.d);
                        }
                    }
                }
                return null;
            }
            dVarC = it.next().c(bVar);
        } while (dVarC == null);
        return dVarC;
    }
}
