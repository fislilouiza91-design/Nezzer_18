package com.google.android.gms.measurement.internal;

import android.util.Log;
import com.google.android.gms.internal.measurement.zzek;
import com.google.android.gms.internal.measurement.zzem;
import com.google.android.gms.internal.measurement.zzer;
import com.google.android.gms.internal.measurement.zzey;
import com.google.android.gms.internal.measurement.zzft;
import com.google.android.gms.internal.measurement.zzfx;
import com.google.android.gms.internal.measurement.zzoy;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class ba extends ca {
    public final zzek g;
    public final /* synthetic */ b h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba(b bVar, String str, int i, zzek zzekVar) {
        super(str, i);
        this.h = bVar;
        this.g = zzekVar;
    }

    @Override // com.google.android.gms.measurement.internal.ca
    public final int a() {
        return this.g.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.ca
    public final boolean b() {
        return this.g.zzo();
    }

    @Override // com.google.android.gms.measurement.internal.ca
    public final boolean c() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x029f  */
    /* JADX WARN: Code duplicated, block: B:105:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:113:0x02df  */
    /* JADX WARN: Code duplicated, block: B:119:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:124:0x030b  */
    /* JADX WARN: Code duplicated, block: B:126:0x0311  */
    /* JADX WARN: Code duplicated, block: B:127:0x0321  */
    /* JADX WARN: Code duplicated, block: B:129:0x0327  */
    /* JADX WARN: Code duplicated, block: B:131:0x032f  */
    /* JADX WARN: Code duplicated, block: B:133:0x0339  */
    /* JADX WARN: Code duplicated, block: B:139:0x034d  */
    /* JADX WARN: Code duplicated, block: B:145:0x038c A[EDGE_INSN: B:145:0x038c->B:148:0x03c3 BREAK  A[LOOP:1: B:56:0x0176->B:61:0x019f]] */
    /* JADX WARN: Code duplicated, block: B:146:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:183:0x033b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x01a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x018c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x0236 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x01ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x01e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:0x01d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x0206 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x01ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x0218 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x01b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x02bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x0285 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x015c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x02b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x03c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x0263 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x027f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x0307 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x02c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x015c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x0303 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x0370 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x0356 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x015c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x0353 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x02bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x038a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x023e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x023e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x023e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0169  */
    /* JADX WARN: Code duplicated, block: B:58:0x017c  */
    /* JADX WARN: Code duplicated, block: B:61:0x019f A[LOOP:1: B:56:0x0176->B:61:0x019f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:65:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:71:0x01da  */
    /* JADX WARN: Code duplicated, block: B:72:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:78:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:79:0x0201  */
    /* JADX WARN: Code duplicated, block: B:83:0x020c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0244  */
    /* JADX WARN: Code duplicated, block: B:93:0x0258  */
    /* JADX WARN: Code duplicated, block: B:97:0x0277  */
    public final boolean h(Long l, Long l2, zzft zzftVar, long j, p pVar, boolean z) {
        HashSet hashSet;
        Iterator it;
        androidx.collection.a aVar;
        Iterator it2;
        Iterator it3;
        Boolean bool;
        zzem zzemVar;
        boolean z2;
        String strZze;
        Object obj;
        Boolean boolF;
        Boolean boolD;
        String str;
        zzer zzerVarZzc;
        Boolean boolD2;
        zzfx zzfxVar;
        Long lValueOf;
        Double dValueOf;
        zzem zzemVar2;
        zzoy.zzc();
        b bVar = this.h;
        f fVar = bVar.a.g;
        f3 f3Var = g3.Y;
        String str2 = this.a;
        boolean zO = fVar.o(str2, f3Var);
        zzek zzekVar = this.g;
        long j2 = zzekVar.zzn() ? pVar.e : j;
        x4 x4Var = bVar.a;
        p3 p3Var = x4Var.i;
        x4.k(p3Var);
        boolean zIsLoggable = Log.isLoggable(p3Var.r(), 2);
        int i = this.b;
        if (zIsLoggable) {
            p3 p3Var2 = x4Var.i;
            x4.k(p3Var2);
            p3Var2.n.d("Evaluating filter. audience, filter, event", Integer.valueOf(i), zzekVar.zzp() ? Integer.valueOf(zzekVar.zzb()) : null, x4Var.m.d(zzekVar.zzg()));
            p3 p3Var3 = x4Var.i;
            x4.k(p3Var3);
            o9 o9Var = bVar.b.g;
            m9.I(o9Var);
            StringBuilder sb = new StringBuilder();
            sb.append("\nevent_filter {\n");
            if (zzekVar.zzp()) {
                o9.s(sb, 0, "filter_id", Integer.valueOf(zzekVar.zzb()));
            }
            o9.s(sb, 0, "event_name", o9Var.a.m.d(zzekVar.zzg()));
            String strQ = o9.q(zzekVar.zzk(), zzekVar.zzm(), zzekVar.zzn());
            if (!strQ.isEmpty()) {
                o9.s(sb, 0, "filter_type", strQ);
            }
            if (zzekVar.zzo()) {
                o9.t(sb, 1, "event_count_filter", zzekVar.zzf());
            }
            if (zzekVar.zza() > 0) {
                sb.append("  filters {\n");
                Iterator it4 = zzekVar.zzh().iterator();
                while (it4.hasNext()) {
                    o9Var.o(sb, 2, (zzem) it4.next());
                }
            }
            o9.p(1, sb);
            sb.append("}\n}\n");
            p3Var3.n.b(sb.toString(), "Filter definition");
        }
        if (!zzekVar.zzp() || zzekVar.zzb() > 256) {
            p3 p3Var4 = x4Var.i;
            x4.k(p3Var4);
            p3Var4.i.c(p3.n(str2), String.valueOf(zzekVar.zzp() ? Integer.valueOf(zzekVar.zzb()) : null), "Invalid event filter ID. appId, id");
            return false;
        }
        boolean z3 = zzekVar.zzk() || zzekVar.zzm() || zzekVar.zzn();
        if (z && !z3) {
            p3 p3Var5 = x4Var.i;
            x4.k(p3Var5);
            p3Var5.n.c(Integer.valueOf(i), zzekVar.zzp() ? Integer.valueOf(zzekVar.zzb()) : null, "Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID");
            return true;
        }
        String strZzh = zzftVar.zzh();
        if (!zzekVar.zzo()) {
            hashSet = new HashSet();
            it = zzekVar.zzh().iterator();
            while (true) {
                if (it.hasNext()) {
                    aVar = new androidx.collection.a();
                    it2 = zzftVar.zzi().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            it3 = zzekVar.zzh().iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    bool = Boolean.TRUE;
                                    break;
                                }
                                zzemVar = (zzem) it3.next();
                                if (zzemVar.zzh() || !zzemVar.zzg()) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                strZze = zzemVar.zze();
                                if (strZze.isEmpty()) {
                                    p3 p3Var6 = x4Var.i;
                                    x4.k(p3Var6);
                                    p3Var6.i.b(x4Var.m.d(strZzh), "Event has empty param name. event");
                                } else {
                                    obj = aVar.get(strZze);
                                    if (obj instanceof Long) {
                                        if (zzemVar.zzi()) {
                                            boolF = ca.f(((Long) obj).longValue(), zzemVar.zzc());
                                            if (boolF == null) {
                                                if (boolF.booleanValue() == z2) {
                                                    bool = Boolean.FALSE;
                                                    break;
                                                }
                                            }
                                        } else {
                                            p3 p3Var7 = x4Var.i;
                                            x4.k(p3Var7);
                                            p3Var7.i.c(x4Var.m.d(strZzh), x4Var.m.e(strZze), "No number filter for long param. event, param");
                                        }
                                    } else if (obj instanceof Double) {
                                        if (zzemVar.zzi()) {
                                            double dDoubleValue = ((Double) obj).doubleValue();
                                            try {
                                                boolD = ca.d(new BigDecimal(dDoubleValue), zzemVar.zzc(), Math.ulp(dDoubleValue));
                                            } catch (NumberFormatException unused) {
                                                boolD = null;
                                            }
                                            if (boolD == null) {
                                                if (boolD.booleanValue() == z2) {
                                                    bool = Boolean.FALSE;
                                                    break;
                                                }
                                            }
                                        } else {
                                            p3 p3Var8 = x4Var.i;
                                            x4.k(p3Var8);
                                            p3Var8.i.c(x4Var.m.d(strZzh), x4Var.m.e(strZze), "No number filter for double param. event, param");
                                        }
                                    } else if (obj instanceof String) {
                                        if (zzemVar.zzk()) {
                                            zzey zzeyVarZzd = zzemVar.zzd();
                                            p3 p3Var9 = x4Var.i;
                                            x4.k(p3Var9);
                                            boolD2 = ca.e((String) obj, zzeyVarZzd, p3Var9);
                                        } else if (zzemVar.zzi()) {
                                            str = (String) obj;
                                            if (o9.K(str)) {
                                                zzerVarZzc = zzemVar.zzc();
                                                if (o9.K(str)) {
                                                    try {
                                                        boolD2 = ca.d(new BigDecimal(str), zzerVarZzc, 0.0d);
                                                    } catch (NumberFormatException unused2) {
                                                        boolD2 = null;
                                                    }
                                                } else {
                                                    boolD2 = null;
                                                }
                                            } else {
                                                p3 p3Var10 = x4Var.i;
                                                x4.k(p3Var10);
                                                p3Var10.i.c(x4Var.m.d(strZzh), x4Var.m.e(strZze), "Invalid param value for number filter. event, param");
                                            }
                                        } else {
                                            p3 p3Var11 = x4Var.i;
                                            x4.k(p3Var11);
                                            p3Var11.i.c(x4Var.m.d(strZzh), x4Var.m.e(strZze), "No filter for String param. event, param");
                                        }
                                        if (boolD2 == null) {
                                            if (boolD2.booleanValue() == z2) {
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                        }
                                    } else {
                                        if (obj == null) {
                                            p3 p3Var12 = x4Var.i;
                                            x4.k(p3Var12);
                                            p3Var12.n.c(x4Var.m.d(strZzh), x4Var.m.e(strZze), "Missing param for filter. event, param");
                                            bool = Boolean.FALSE;
                                            break;
                                        }
                                        p3 p3Var13 = x4Var.i;
                                        x4.k(p3Var13);
                                        p3Var13.i.c(x4Var.m.d(strZzh), x4Var.m.e(strZze), "Unknown param type. event, param");
                                    }
                                }
                            }
                        } else {
                            zzfxVar = (zzfx) it2.next();
                            if (!hashSet.contains(zzfxVar.zzg())) {
                                if (zzfxVar.zzw()) {
                                    String strZzg = zzfxVar.zzg();
                                    if (zzfxVar.zzw()) {
                                        lValueOf = Long.valueOf(zzfxVar.zzd());
                                    } else {
                                        lValueOf = null;
                                    }
                                    aVar.put(strZzg, lValueOf);
                                } else if (zzfxVar.zzu()) {
                                    String strZzg2 = zzfxVar.zzg();
                                    if (zzfxVar.zzu()) {
                                        dValueOf = Double.valueOf(zzfxVar.zza());
                                    } else {
                                        dValueOf = null;
                                    }
                                    aVar.put(strZzg2, dValueOf);
                                } else if (zzfxVar.zzy()) {
                                    aVar.put(zzfxVar.zzg(), zzfxVar.zzh());
                                } else {
                                    p3 p3Var14 = x4Var.i;
                                    x4.k(p3Var14);
                                    p3Var14.i.c(x4Var.m.d(strZzh), x4Var.m.e(zzfxVar.zzg()), "Unknown value for param. event, param");
                                }
                            }
                        }
                    }
                } else {
                    zzemVar2 = (zzem) it.next();
                    if (zzemVar2.zze().isEmpty()) {
                        p3 p3Var15 = x4Var.i;
                        x4.k(p3Var15);
                        p3Var15.i.b(x4Var.m.d(strZzh), "null or empty param name in filter. event");
                    } else {
                        hashSet.add(zzemVar2.zze());
                    }
                }
                bool = null;
                break;
            }
        }
        Boolean boolF2 = ca.f(j2, zzekVar.zzf());
        if (boolF2 == null) {
            bool = null;
            break;
        }
        if (boolF2.booleanValue()) {
            hashSet = new HashSet();
            it = zzekVar.zzh().iterator();
            while (true) {
                if (it.hasNext()) {
                    aVar = new androidx.collection.a();
                    it2 = zzftVar.zzi().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            it3 = zzekVar.zzh().iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    bool = Boolean.TRUE;
                                    break;
                                }
                                zzemVar = (zzem) it3.next();
                                if (zzemVar.zzh()) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                strZze = zzemVar.zze();
                                if (strZze.isEmpty()) {
                                    p3 p3Var16 = x4Var.i;
                                    x4.k(p3Var16);
                                    p3Var16.i.b(x4Var.m.d(strZzh), "Event has empty param name. event");
                                } else {
                                    obj = aVar.get(strZze);
                                    if (obj instanceof Long) {
                                        if (zzemVar.zzi()) {
                                            p3 p3Var17 = x4Var.i;
                                            x4.k(p3Var17);
                                            p3Var17.i.c(x4Var.m.d(strZzh), x4Var.m.e(strZze), "No number filter for long param. event, param");
                                        } else {
                                            boolF = ca.f(((Long) obj).longValue(), zzemVar.zzc());
                                            if (boolF == null) {
                                                if (boolF.booleanValue() == z2) {
                                                    bool = Boolean.FALSE;
                                                    break;
                                                }
                                            }
                                        }
                                    } else if (obj instanceof Double) {
                                        if (zzemVar.zzi()) {
                                            p3 p3Var18 = x4Var.i;
                                            x4.k(p3Var18);
                                            p3Var18.i.c(x4Var.m.d(strZzh), x4Var.m.e(strZze), "No number filter for double param. event, param");
                                        } else {
                                            double dDoubleValue2 = ((Double) obj).doubleValue();
                                            boolD = ca.d(new BigDecimal(dDoubleValue2), zzemVar.zzc(), Math.ulp(dDoubleValue2));
                                            if (boolD == null) {
                                                if (boolD.booleanValue() == z2) {
                                                    bool = Boolean.FALSE;
                                                    break;
                                                }
                                            }
                                        }
                                    } else if (obj instanceof String) {
                                        if (zzemVar.zzk()) {
                                            zzey zzeyVarZzd2 = zzemVar.zzd();
                                            p3 p3Var19 = x4Var.i;
                                            x4.k(p3Var19);
                                            boolD2 = ca.e((String) obj, zzeyVarZzd2, p3Var19);
                                        } else if (zzemVar.zzi()) {
                                            str = (String) obj;
                                            if (o9.K(str)) {
                                                zzerVarZzc = zzemVar.zzc();
                                                if (o9.K(str)) {
                                                    boolD2 = null;
                                                } else {
                                                    boolD2 = ca.d(new BigDecimal(str), zzerVarZzc, 0.0d);
                                                }
                                            } else {
                                                p3 p3Var110 = x4Var.i;
                                                x4.k(p3Var110);
                                                p3Var110.i.c(x4Var.m.d(strZzh), x4Var.m.e(strZze), "Invalid param value for number filter. event, param");
                                            }
                                        } else {
                                            p3 p3Var111 = x4Var.i;
                                            x4.k(p3Var111);
                                            p3Var111.i.c(x4Var.m.d(strZzh), x4Var.m.e(strZze), "No filter for String param. event, param");
                                        }
                                        if (boolD2 == null) {
                                            if (boolD2.booleanValue() == z2) {
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                        }
                                    } else {
                                        if (obj == null) {
                                            p3 p3Var112 = x4Var.i;
                                            x4.k(p3Var112);
                                            p3Var112.n.c(x4Var.m.d(strZzh), x4Var.m.e(strZze), "Missing param for filter. event, param");
                                            bool = Boolean.FALSE;
                                            break;
                                        }
                                        p3 p3Var113 = x4Var.i;
                                        x4.k(p3Var113);
                                        p3Var113.i.c(x4Var.m.d(strZzh), x4Var.m.e(strZze), "Unknown param type. event, param");
                                    }
                                }
                            }
                        } else {
                            zzfxVar = (zzfx) it2.next();
                            if (!hashSet.contains(zzfxVar.zzg())) {
                                if (zzfxVar.zzw()) {
                                    String strZzg3 = zzfxVar.zzg();
                                    if (zzfxVar.zzw()) {
                                        lValueOf = Long.valueOf(zzfxVar.zzd());
                                    } else {
                                        lValueOf = null;
                                    }
                                    aVar.put(strZzg3, lValueOf);
                                } else if (zzfxVar.zzu()) {
                                    String strZzg4 = zzfxVar.zzg();
                                    if (zzfxVar.zzu()) {
                                        dValueOf = Double.valueOf(zzfxVar.zza());
                                    } else {
                                        dValueOf = null;
                                    }
                                    aVar.put(strZzg4, dValueOf);
                                } else if (zzfxVar.zzy()) {
                                    aVar.put(zzfxVar.zzg(), zzfxVar.zzh());
                                } else {
                                    p3 p3Var114 = x4Var.i;
                                    x4.k(p3Var114);
                                    p3Var114.i.c(x4Var.m.d(strZzh), x4Var.m.e(zzfxVar.zzg()), "Unknown value for param. event, param");
                                }
                            }
                        }
                    }
                } else {
                    zzemVar2 = (zzem) it.next();
                    if (zzemVar2.zze().isEmpty()) {
                        p3 p3Var115 = x4Var.i;
                        x4.k(p3Var115);
                        p3Var115.i.b(x4Var.m.d(strZzh), "null or empty param name in filter. event");
                    } else {
                        hashSet.add(zzemVar2.zze());
                    }
                }
                bool = null;
                break;
            }
        }
        bool = Boolean.FALSE;
        p3 p3Var20 = x4Var.i;
        x4.k(p3Var20);
        p3Var20.n.b(bool == null ? "null" : bool, "Event filter result");
        if (bool == null) {
            return false;
        }
        Boolean bool2 = Boolean.TRUE;
        this.c = bool2;
        if (bool.booleanValue()) {
            this.d = bool2;
            if (z3 && zzftVar.zzu()) {
                Long lValueOf2 = Long.valueOf(zzftVar.zzd());
                if (zzekVar.zzm()) {
                    if (zO && zzekVar.zzo()) {
                        lValueOf2 = l;
                    }
                    this.f = lValueOf2;
                } else {
                    if (zO && zzekVar.zzo()) {
                        lValueOf2 = l2;
                    }
                    this.e = lValueOf2;
                }
            }
        }
        return true;
    }
}
