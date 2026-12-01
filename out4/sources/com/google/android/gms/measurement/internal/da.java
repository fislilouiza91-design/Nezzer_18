package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzem;
import com.google.android.gms.internal.measurement.zzer;
import com.google.android.gms.internal.measurement.zzet;
import com.google.android.gms.internal.measurement.zzey;
import com.google.android.gms.internal.measurement.zzgm;
import com.google.android.gms.internal.measurement.zzoy;
import java.math.BigDecimal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class da extends ca {
    public final zzet g;
    public final /* synthetic */ b h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da(b bVar, String str, int i, zzet zzetVar) {
        super(str, i);
        this.h = bVar;
        this.g = zzetVar;
    }

    @Override // com.google.android.gms.measurement.internal.ca
    public final int a() {
        return this.g.zza();
    }

    @Override // com.google.android.gms.measurement.internal.ca
    public final boolean b() {
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.ca
    public final boolean c() {
        return true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean h(Long l, Long l2, zzgm zzgmVar, boolean z) {
        zzoy.zzc();
        b bVar = this.h;
        boolean zO = bVar.a.g.o(this.a, g3.W);
        zzet zzetVar = this.g;
        boolean zZzg = zzetVar.zzg();
        boolean zZzh = zzetVar.zzh();
        boolean zZzi = zzetVar.zzi();
        boolean z2 = zZzg || zZzh || zZzi;
        Boolean boolG = null;
        boolD = null;
        Boolean boolD = null;
        boolG = null;
        boolG = null;
        boolG = null;
        Boolean boolD2 = null;
        boolG = null;
        x4 x4Var = bVar.a;
        if (z && !z2) {
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.n.c(Integer.valueOf(this.b), zzetVar.zzj() ? Integer.valueOf(zzetVar.zza()) : null, "Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID");
            return true;
        }
        zzem zzemVarZzb = zzetVar.zzb();
        boolean zZzg2 = zzemVarZzb.zzg();
        if (zzgmVar.zzr()) {
            if (zzemVarZzb.zzi()) {
                boolG = ca.g(ca.f(zzgmVar.zzb(), zzemVarZzb.zzc()), zZzg2);
            } else {
                p3 p3Var2 = x4Var.i;
                x4.k(p3Var2);
                p3Var2.i.b(x4Var.m.f(zzgmVar.zzf()), "No number filter for long property. property");
            }
        } else if (zzgmVar.zzq()) {
            if (zzemVarZzb.zzi()) {
                double dZza = zzgmVar.zza();
                try {
                    boolD = ca.d(new BigDecimal(dZza), zzemVarZzb.zzc(), Math.ulp(dZza));
                } catch (NumberFormatException unused) {
                }
                boolG = ca.g(boolD, zZzg2);
            } else {
                p3 p3Var3 = x4Var.i;
                x4.k(p3Var3);
                p3Var3.i.b(x4Var.m.f(zzgmVar.zzf()), "No number filter for double property. property");
            }
        } else if (!zzgmVar.zzt()) {
            p3 p3Var4 = x4Var.i;
            x4.k(p3Var4);
            p3Var4.i.b(x4Var.m.f(zzgmVar.zzf()), "User property has no value, property");
        } else if (zzemVarZzb.zzk()) {
            String strZzg = zzgmVar.zzg();
            zzey zzeyVarZzd = zzemVarZzb.zzd();
            p3 p3Var5 = x4Var.i;
            x4.k(p3Var5);
            boolG = ca.g(ca.e(strZzg, zzeyVarZzd, p3Var5), zZzg2);
        } else if (!zzemVarZzb.zzi()) {
            p3 p3Var6 = x4Var.i;
            x4.k(p3Var6);
            p3Var6.i.b(x4Var.m.f(zzgmVar.zzf()), "No string or number filter defined. property");
        } else if (o9.K(zzgmVar.zzg())) {
            String strZzg2 = zzgmVar.zzg();
            zzer zzerVarZzc = zzemVarZzb.zzc();
            if (o9.K(strZzg2)) {
                try {
                    boolD2 = ca.d(new BigDecimal(strZzg2), zzerVarZzc, 0.0d);
                } catch (NumberFormatException unused2) {
                }
            }
            boolG = ca.g(boolD2, zZzg2);
        } else {
            p3 p3Var7 = x4Var.i;
            x4.k(p3Var7);
            p3Var7.i.c(x4Var.m.f(zzgmVar.zzf()), zzgmVar.zzg(), "Invalid user property value for Numeric number filter. property, value");
        }
        p3 p3Var8 = x4Var.i;
        x4.k(p3Var8);
        p3Var8.n.b(boolG == null ? "null" : boolG, "Property filter result");
        if (boolG == null) {
            return false;
        }
        this.c = Boolean.TRUE;
        if (!zZzi || boolG.booleanValue()) {
            if (!z || zzetVar.zzg()) {
                this.d = boolG;
            }
            if (boolG.booleanValue() && z2 && zzgmVar.zzs()) {
                long jZzc = zzgmVar.zzc();
                if (l != null) {
                    jZzc = l.longValue();
                }
                if (zO && zzetVar.zzg() && !zzetVar.zzh() && l2 != null) {
                    jZzc = l2.longValue();
                }
                if (zzetVar.zzh()) {
                    this.f = Long.valueOf(jZzc);
                } else {
                    this.e = Long.valueOf(jZzc);
                }
            }
        }
        return true;
    }
}
