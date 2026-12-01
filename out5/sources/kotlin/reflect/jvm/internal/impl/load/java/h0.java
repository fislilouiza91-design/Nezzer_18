package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h0 implements kv1.l {
    public static final h0 a = new h0();

    /* JADX WARN: Code duplicated, block: B:21:0x004c  */
    @Override // kv1.l
    public final Object invoke(Object obj) {
        boolean z;
        CallableMemberDescriptor callableMemberDescriptorB;
        String strB;
        CallableMemberDescriptor it = (CallableMemberDescriptor) obj;
        kotlin.jvm.internal.i.f(it, "it");
        if (qv1.l.z(it)) {
            int i = f.l;
            SpecialGenericSignatures.SpecialSignatureInfo specialSignatureInfo = null;
            if (SpecialGenericSignatures.e.contains(it.getName()) && (callableMemberDescriptorB = DescriptorUtilsKt.b(it, e.a)) != null && (strB = kotlin.reflect.jvm.internal.impl.load.kotlin.a0.b(callableMemberDescriptorB)) != null) {
                if (SpecialGenericSignatures.b.contains(strB)) {
                    specialSignatureInfo = SpecialGenericSignatures.SpecialSignatureInfo.ONE_COLLECTION_PARAMETER;
                } else {
                    specialSignatureInfo = ((SpecialGenericSignatures.TypeSafeBarrierDescription) kotlin.collections.i0.f(SpecialGenericSignatures.d, strB)) == SpecialGenericSignatures.TypeSafeBarrierDescription.NULL ? SpecialGenericSignatures.SpecialSignatureInfo.OBJECT_PARAMETER_GENERIC : SpecialGenericSignatures.SpecialSignatureInfo.OBJECT_PARAMETER_NON_GENERIC;
                }
            }
            if (specialSignatureInfo != null) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
