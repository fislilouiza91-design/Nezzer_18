package uw1;

import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.q0;
import kotlin.reflect.jvm.internal.impl.descriptors.y0;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.e0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class u implements kv1.l {
    public static final u a = new u();

    /* JADX WARN: Code duplicated, block: B:14:0x0040  */
    /* JADX WARN: Code duplicated, block: B:31:0x0077  */
    @Override // kv1.l
    public final Object invoke(Object obj) {
        boolean zI;
        kotlin.reflect.jvm.internal.impl.name.b bVarF;
        e0 returnType;
        boolean zI2;
        kotlin.reflect.jvm.internal.impl.descriptors.t Checks = (kotlin.reflect.jvm.internal.impl.descriptors.t) obj;
        v vVar = v.a;
        kotlin.jvm.internal.i.f(Checks, "$this$Checks");
        q0 q0VarG = Checks.G();
        if (q0VarG == null) {
            q0VarG = Checks.J();
        }
        boolean z = false;
        if (q0VarG != null) {
            e0 returnType2 = Checks.getReturnType();
            if (returnType2 != null) {
                e0 type = q0VarG.getType();
                kotlin.jvm.internal.i.e(type, "getType(...)");
                zI = sw1.c.i(returnType2, type);
            } else {
                zI = false;
            }
            if (zI) {
                z = true;
            } else {
                v.a.getClass();
                ow1.g value = q0VarG.getValue();
                kotlin.jvm.internal.i.e(value, "getValue(...)");
                if (value instanceof ow1.e) {
                    kotlin.reflect.jvm.internal.impl.descriptors.d dVar = ((ow1.e) value).a;
                    if (dVar.b0() && (bVarF = DescriptorUtilsKt.f(dVar)) != null) {
                        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = FindClassInModuleKt.b(DescriptorUtilsKt.j(dVar), bVarF);
                        y0 y0Var = fVarB instanceof y0 ? (y0) fVarB : null;
                        if (y0Var == null || (returnType = Checks.getReturnType()) == null) {
                            zI2 = false;
                        } else {
                            zI2 = sw1.c.i(returnType, y0Var.C());
                        }
                    } else {
                        zI2 = false;
                    }
                } else {
                    zI2 = false;
                }
                if (zI2) {
                    z = true;
                }
            }
        }
        if (z) {
            return null;
        }
        return "receiver must be a supertype of the return type";
    }
}
