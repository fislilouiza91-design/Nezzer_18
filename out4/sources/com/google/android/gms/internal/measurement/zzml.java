package com.google.android.gms.internal.measurement;

import ag0.i;
import android.taobao.windvane.embed.a;
import com.alibaba.aliexpresshd.home.ui.j;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.huawei.hms.framework.common.NetworkUtil;
import com.taobao.accs.data.Message;
import com.taobao.alivfssdk.cache.IAVFSCache;
import com.taobao.aranger.exception.ErrorCodes;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzml<T> implements zzmt<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zznu.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzmi zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzlw zzm;
    private final zznk zzn;
    private final zzko zzo;
    private final zzmn zzp;
    private final zzmd zzq;

    private zzml(int[] iArr, Object[] objArr, int i, int i2, zzmi zzmiVar, boolean z, boolean z2, int[] iArr2, int i3, int i4, zzmn zzmnVar, zzlw zzlwVar, zznk zznkVar, zzko zzkoVar, zzmd zzmdVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = z;
        boolean z3 = false;
        if (zzkoVar != null && zzkoVar.zzc(zzmiVar)) {
            z3 = true;
        }
        this.zzh = z3;
        this.zzj = iArr2;
        this.zzk = i3;
        this.zzl = i4;
        this.zzp = zzmnVar;
        this.zzm = zzlwVar;
        this.zzn = zznkVar;
        this.zzo = zzkoVar;
        this.zzg = zzmiVar;
        this.zzq = zzmdVar;
    }

    private final zzlf zzA(int i) {
        int i2 = i / 3;
        return (zzlf) this.zzd[i2 + i2 + 1];
    }

    private final zzmt zzB(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzmt zzmtVar = (zzmt) this.zzd[i3];
        if (zzmtVar != null) {
            return zzmtVar;
        }
        zzmt zzmtVarZzb = zzmq.zza().zzb((Class) this.zzd[i3 + 1]);
        this.zzd[i3] = zzmtVarZzb;
        return zzmtVarZzb;
    }

    private final Object zzC(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private final Object zzD(Object obj, int i) {
        zzmt zzmtVarZzB = zzB(i);
        int iZzy = zzy(i) & 1048575;
        if (!zzP(obj, i)) {
            return zzmtVarZzB.zze();
        }
        Object object = zzb.getObject(obj, iZzy);
        if (zzS(object)) {
            return object;
        }
        Object objZze = zzmtVarZzB.zze();
        if (object != null) {
            zzmtVarZzB.zzg(objZze, object);
        }
        return objZze;
    }

    private final Object zzE(Object obj, int i, int i2) {
        zzmt zzmtVarZzB = zzB(i2);
        if (!zzT(obj, i, i2)) {
            return zzmtVarZzB.zze();
        }
        Object object = zzb.getObject(obj, zzy(i2) & 1048575);
        if (zzS(object)) {
            return object;
        }
        Object objZze = zzmtVarZzB.zze();
        if (object != null) {
            zzmtVarZzB.zzg(objZze, object);
        }
        return objZze;
    }

    private static Field zzF(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sbC = i.c("Field ", str, " for ", name, " not found. Known fields are ");
            sbC.append(string);
            throw new RuntimeException(sbC.toString());
        }
    }

    private static void zzG(Object obj) {
        if (!zzS(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zzH(Object obj, Object obj2, int i) {
        if (zzP(obj2, i)) {
            int iZzy = zzy(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzy;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzmt zzmtVarZzB = zzB(i);
            if (!zzP(obj, i)) {
                if (zzS(object)) {
                    Object objZze = zzmtVarZzB.zze();
                    zzmtVarZzB.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzJ(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzS(object2)) {
                Object objZze2 = zzmtVarZzB.zze();
                zzmtVarZzB.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzmtVarZzB.zzg(object2, object);
        }
    }

    private final void zzI(Object obj, Object obj2, int i) {
        int i2 = this.zzc[i];
        if (zzT(obj2, i2, i)) {
            int iZzy = zzy(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzy;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzmt zzmtVarZzB = zzB(i);
            if (!zzT(obj, i2, i)) {
                if (zzS(object)) {
                    Object objZze = zzmtVarZzB.zze();
                    zzmtVarZzB.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzK(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzS(object2)) {
                Object objZze2 = zzmtVarZzB.zze();
                zzmtVarZzB.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzmtVarZzB.zzg(object2, object);
        }
    }

    private final void zzJ(Object obj, int i) {
        int iZzv = zzv(i);
        long j = 1048575 & iZzv;
        if (j == 1048575) {
            return;
        }
        zznu.zzq(obj, j, (1 << (iZzv >>> 20)) | zznu.zzc(obj, j));
    }

    private final void zzK(Object obj, int i, int i2) {
        zznu.zzq(obj, zzv(i2) & 1048575, i);
    }

    private final void zzL(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzy(i) & 1048575, obj2);
        zzJ(obj, i);
    }

    private final void zzM(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzy(i2) & 1048575, obj2);
        zzK(obj, i, i2);
    }

    private final void zzN(zzoc zzocVar, int i, Object obj, int i2) throws IOException {
        if (obj == null) {
            return;
        }
        throw null;
    }

    private final boolean zzO(Object obj, Object obj2, int i) {
        return zzP(obj, i) == zzP(obj2, i);
    }

    private final boolean zzP(Object obj, int i) {
        int iZzv = zzv(i);
        long j = iZzv & 1048575;
        if (j != 1048575) {
            return (zznu.zzc(obj, j) & (1 << (iZzv >>> 20))) != 0;
        }
        int iZzy = zzy(i);
        long j2 = iZzy & 1048575;
        switch (zzx(iZzy)) {
            case 0:
                return Double.doubleToRawLongBits(zznu.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zznu.zzb(obj, j2)) != 0;
            case 2:
                return zznu.zzd(obj, j2) != 0;
            case 3:
                return zznu.zzd(obj, j2) != 0;
            case 4:
                return zznu.zzc(obj, j2) != 0;
            case 5:
                return zznu.zzd(obj, j2) != 0;
            case 6:
                return zznu.zzc(obj, j2) != 0;
            case 7:
                return zznu.zzw(obj, j2);
            case 8:
                Object objZzf = zznu.zzf(obj, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzka) {
                    return !zzka.zzb.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zznu.zzf(obj, j2) != null;
            case 10:
                return !zzka.zzb.equals(zznu.zzf(obj, j2));
            case 11:
                return zznu.zzc(obj, j2) != 0;
            case 12:
                return zznu.zzc(obj, j2) != 0;
            case 13:
                return zznu.zzc(obj, j2) != 0;
            case 14:
                return zznu.zzd(obj, j2) != 0;
            case 15:
                return zznu.zzc(obj, j2) != 0;
            case 16:
                return zznu.zzd(obj, j2) != 0;
            case 17:
                return zznu.zzf(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzQ(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzP(obj, i);
        }
        return (i3 & i4) != 0;
    }

    private static boolean zzR(Object obj, int i, zzmt zzmtVar) {
        return zzmtVar.zzk(zznu.zzf(obj, i & 1048575));
    }

    private static boolean zzS(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzlb) {
            return ((zzlb) obj).zzbR();
        }
        return true;
    }

    private final boolean zzT(Object obj, int i, int i2) {
        return zznu.zzc(obj, (long) (zzv(i2) & 1048575)) == i;
    }

    private static boolean zzU(Object obj, long j) {
        return ((Boolean) zznu.zzf(obj, j)).booleanValue();
    }

    private static final void zzV(int i, Object obj, zzoc zzocVar) throws IOException {
        if (obj instanceof String) {
            zzocVar.zzF(i, (String) obj);
        } else {
            zzocVar.zzd(i, (zzka) obj);
        }
    }

    public static zznl zzd(Object obj) {
        zzlb zzlbVar = (zzlb) obj;
        zznl zznlVar = zzlbVar.zzc;
        if (zznlVar != zznl.zzc()) {
            return zznlVar;
        }
        zznl zznlVarZzf = zznl.zzf();
        zzlbVar.zzc = zznlVarZzf;
        return zznlVarZzf;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0277  */
    /* JADX WARN: Code duplicated, block: B:125:0x027a  */
    /* JADX WARN: Code duplicated, block: B:128:0x0291  */
    /* JADX WARN: Code duplicated, block: B:129:0x0294  */
    /* JADX WARN: Code duplicated, block: B:178:0x038f  */
    public static zzml zzl(Class cls, zzmf zzmfVar, zzmn zzmnVar, zzlw zzlwVar, zznk zznkVar, zzko zzkoVar, zzmd zzmdVar) {
        int i;
        int iCharAt;
        int[] iArr;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        char cCharAt;
        int i8;
        char cCharAt2;
        int i9;
        char cCharAt3;
        int i10;
        char cCharAt4;
        int i11;
        char cCharAt5;
        int i12;
        char cCharAt6;
        int i13;
        char cCharAt7;
        int i14;
        char cCharAt8;
        zzms zzmsVar;
        int i15;
        int i16;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i17;
        int i18;
        int i19;
        int i20;
        Field fieldZzF;
        char cCharAt9;
        int i21;
        int i22;
        int i23;
        Object obj;
        Field fieldZzF2;
        int i24;
        Object obj2;
        Field fieldZzF3;
        int i25;
        char cCharAt10;
        int i26;
        char cCharAt11;
        int i27;
        char cCharAt12;
        int i28;
        char cCharAt13;
        if (!(zzmfVar instanceof zzms)) {
            throw null;
        }
        zzms zzmsVar2 = (zzms) zzmfVar;
        int iZzc = zzmsVar2.zzc();
        String strZzd = zzmsVar2.zzd();
        int length = strZzd.length();
        int i29 = 0;
        int i30 = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i31 = 1;
            while (true) {
                i = i31 + 1;
                if (strZzd.charAt(i31) < 55296) {
                    break;
                }
                i31 = i;
            }
        } else {
            i = 1;
        }
        int i32 = i + 1;
        int iCharAt2 = strZzd.charAt(i);
        if (iCharAt2 >= 55296) {
            int i33 = iCharAt2 & 8191;
            int i34 = 13;
            while (true) {
                i28 = i32 + 1;
                cCharAt13 = strZzd.charAt(i32);
                if (cCharAt13 < 55296) {
                    break;
                }
                i33 |= (cCharAt13 & 8191) << i34;
                i34 += 13;
                i32 = i28;
            }
            iCharAt2 = i33 | (cCharAt13 << i34);
            i32 = i28;
        }
        if (iCharAt2 == 0) {
            iArr = zza;
            i2 = 0;
            i5 = 0;
            iCharAt = 0;
            i4 = 0;
            i6 = 0;
            i3 = 0;
        } else {
            int i35 = i32 + 1;
            int iCharAt3 = strZzd.charAt(i32);
            if (iCharAt3 >= 55296) {
                int i36 = iCharAt3 & 8191;
                int i37 = 13;
                while (true) {
                    i14 = i35 + 1;
                    cCharAt8 = strZzd.charAt(i35);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i36 |= (cCharAt8 & 8191) << i37;
                    i37 += 13;
                    i35 = i14;
                }
                iCharAt3 = i36 | (cCharAt8 << i37);
                i35 = i14;
            }
            int i38 = i35 + 1;
            int iCharAt4 = strZzd.charAt(i35);
            if (iCharAt4 >= 55296) {
                int i39 = iCharAt4 & 8191;
                int i40 = 13;
                while (true) {
                    i13 = i38 + 1;
                    cCharAt7 = strZzd.charAt(i38);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i39 |= (cCharAt7 & 8191) << i40;
                    i40 += 13;
                    i38 = i13;
                }
                iCharAt4 = i39 | (cCharAt7 << i40);
                i38 = i13;
            }
            int i41 = i38 + 1;
            int iCharAt5 = strZzd.charAt(i38);
            if (iCharAt5 >= 55296) {
                int i42 = iCharAt5 & 8191;
                int i43 = 13;
                while (true) {
                    i12 = i41 + 1;
                    cCharAt6 = strZzd.charAt(i41);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt6 & 8191) << i43;
                    i43 += 13;
                    i41 = i12;
                }
                iCharAt5 = i42 | (cCharAt6 << i43);
                i41 = i12;
            }
            int i44 = i41 + 1;
            int iCharAt6 = strZzd.charAt(i41);
            if (iCharAt6 >= 55296) {
                int i45 = iCharAt6 & 8191;
                int i46 = 13;
                while (true) {
                    i11 = i44 + 1;
                    cCharAt5 = strZzd.charAt(i44);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt5 & 8191) << i46;
                    i46 += 13;
                    i44 = i11;
                }
                iCharAt6 = i45 | (cCharAt5 << i46);
                i44 = i11;
            }
            int i47 = i44 + 1;
            iCharAt = strZzd.charAt(i44);
            if (iCharAt >= 55296) {
                int i48 = iCharAt & 8191;
                int i49 = 13;
                while (true) {
                    i10 = i47 + 1;
                    cCharAt4 = strZzd.charAt(i47);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt4 & 8191) << i49;
                    i49 += 13;
                    i47 = i10;
                }
                iCharAt = i48 | (cCharAt4 << i49);
                i47 = i10;
            }
            int i50 = i47 + 1;
            int iCharAt7 = strZzd.charAt(i47);
            if (iCharAt7 >= 55296) {
                int i51 = iCharAt7 & 8191;
                int i52 = 13;
                while (true) {
                    i9 = i50 + 1;
                    cCharAt3 = strZzd.charAt(i50);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt3 & 8191) << i52;
                    i52 += 13;
                    i50 = i9;
                }
                iCharAt7 = i51 | (cCharAt3 << i52);
                i50 = i9;
            }
            int i53 = i50 + 1;
            int iCharAt8 = strZzd.charAt(i50);
            if (iCharAt8 >= 55296) {
                int i54 = iCharAt8 & 8191;
                int i55 = 13;
                while (true) {
                    i8 = i53 + 1;
                    cCharAt2 = strZzd.charAt(i53);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt2 & 8191) << i55;
                    i55 += 13;
                    i53 = i8;
                }
                iCharAt8 = i54 | (cCharAt2 << i55);
                i53 = i8;
            }
            int i56 = i53 + 1;
            int iCharAt9 = strZzd.charAt(i53);
            if (iCharAt9 >= 55296) {
                int i57 = iCharAt9 & 8191;
                int i58 = i56;
                int i59 = 13;
                while (true) {
                    i7 = i58 + 1;
                    cCharAt = strZzd.charAt(i58);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i57 |= (cCharAt & 8191) << i59;
                    i59 += 13;
                    i58 = i7;
                }
                iCharAt9 = i57 | (cCharAt << i59);
                i56 = i7;
            }
            int i60 = iCharAt9 + iCharAt7 + iCharAt8;
            int i61 = iCharAt3 + iCharAt3 + iCharAt4;
            int[] iArr2 = new int[i60];
            i29 = iCharAt3;
            iArr = iArr2;
            i2 = iCharAt7;
            i3 = iCharAt9;
            i32 = i56;
            i4 = iCharAt5;
            i5 = i61;
            i6 = iCharAt6;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zzmsVar2.zze();
        Class<?> cls2 = zzmsVar2.zza().getClass();
        int i62 = i3 + i2;
        int i63 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i63];
        int i64 = i3;
        int i65 = i62;
        int i66 = 0;
        int i67 = 0;
        while (true) {
            boolean z = iZzc == 2;
            if (i32 >= length) {
                return new zzml(iArr3, objArr, i4, i6, zzmsVar2.zza(), z, false, iArr, i3, i62, zzmnVar, zzlwVar, zznkVar, zzkoVar, zzmdVar);
            }
            int i68 = i32 + 1;
            int iCharAt10 = strZzd.charAt(i32);
            if (iCharAt10 >= i30) {
                int i69 = iCharAt10 & 8191;
                int i70 = i68;
                int i72 = 13;
                while (true) {
                    i27 = i70 + 1;
                    cCharAt12 = strZzd.charAt(i70);
                    zzmsVar = zzmsVar2;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i69 |= (cCharAt12 & 8191) << i72;
                    i72 += 13;
                    i70 = i27;
                    zzmsVar2 = zzmsVar;
                }
                iCharAt10 = i69 | (cCharAt12 << i72);
                i15 = i27;
            } else {
                zzmsVar = zzmsVar2;
                i15 = i68;
            }
            int i73 = i15 + 1;
            int iCharAt11 = strZzd.charAt(i15);
            int i74 = iZzc;
            char c = 55296;
            if (iCharAt11 >= 55296) {
                int i75 = iCharAt11 & 8191;
                int i76 = 13;
                while (true) {
                    i26 = i73 + 1;
                    cCharAt11 = strZzd.charAt(i73);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i75 |= (cCharAt11 & 8191) << i76;
                    i76 += 13;
                    i73 = i26;
                    c = 55296;
                }
                iCharAt11 = i75 | (cCharAt11 << i76);
                i73 = i26;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i66] = i67;
                i66++;
            }
            int i77 = iCharAt11 & 255;
            int i78 = length;
            if (i77 >= 51) {
                int i79 = i73 + 1;
                int iCharAt12 = strZzd.charAt(i73);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i80 = iCharAt12 & 8191;
                    int i81 = i79;
                    int i82 = 13;
                    while (true) {
                        i25 = i81 + 1;
                        cCharAt10 = strZzd.charAt(i81);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i80 |= (cCharAt10 & 8191) << i82;
                        i82 += 13;
                        i81 = i25;
                        c2 = 55296;
                    }
                    iCharAt12 = i80 | (cCharAt10 << i82);
                    i21 = i25;
                } else {
                    i21 = i79;
                }
                int i83 = i21;
                int i84 = i77 - 51;
                i16 = i29;
                if (i84 == 9 || i84 == 17) {
                    int i85 = i67 / 3;
                    i22 = i5 + 1;
                    objArr[i85 + i85 + 1] = objArrZze[i5];
                } else {
                    if (i84 == 12 && !z) {
                        int i86 = i67 / 3;
                        i22 = i5 + 1;
                        objArr[i86 + i86 + 1] = objArrZze[i5];
                    }
                    i23 = iCharAt12 + iCharAt12;
                    obj = objArrZze[i23];
                    if (obj instanceof Field) {
                        fieldZzF2 = (Field) obj;
                    } else {
                        fieldZzF2 = zzF(cls2, (String) obj);
                        objArrZze[i23] = fieldZzF2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzF2);
                    i24 = i23 + 1;
                    obj2 = objArrZze[i24];
                    if (obj2 instanceof Field) {
                        fieldZzF3 = (Field) obj2;
                    } else {
                        fieldZzF3 = zzF(cls2, (String) obj2);
                        objArrZze[i24] = fieldZzF3;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzF3);
                    i19 = iObjectFieldOffset3;
                    strZzd = strZzd;
                    i73 = i83;
                    i18 = 0;
                }
                i5 = i22;
                i23 = iCharAt12 + iCharAt12;
                obj = objArrZze[i23];
                if (obj instanceof Field) {
                    fieldZzF2 = (Field) obj;
                } else {
                    fieldZzF2 = zzF(cls2, (String) obj);
                    objArrZze[i23] = fieldZzF2;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzF2);
                i24 = i23 + 1;
                obj2 = objArrZze[i24];
                if (obj2 instanceof Field) {
                    fieldZzF3 = (Field) obj2;
                } else {
                    fieldZzF3 = zzF(cls2, (String) obj2);
                    objArrZze[i24] = fieldZzF3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzF3);
                i19 = iObjectFieldOffset4;
                strZzd = strZzd;
                i73 = i83;
                i18 = 0;
            } else {
                i16 = i29;
                int i87 = i5 + 1;
                Field fieldZzF4 = zzF(cls2, (String) objArrZze[i5]);
                if (i77 == 9 || i77 == 17) {
                    int i88 = i67 / 3;
                    objArr[i88 + i88 + 1] = fieldZzF4.getType();
                } else {
                    if (i77 == 27 || i77 == 49) {
                        int i89 = i67 / 3;
                        i5 += 2;
                        objArr[i89 + i89 + 1] = objArrZze[i87];
                    } else if (i77 == 12 || i77 == 30 || i77 == 44) {
                        if (!z) {
                            int i90 = i67 / 3;
                            i5 += 2;
                            objArr[i90 + i90 + 1] = objArrZze[i87];
                        }
                    } else if (i77 == 50) {
                        int i91 = i64 + 1;
                        iArr[i64] = i67;
                        int i92 = i67 / 3;
                        int i93 = i5 + 2;
                        int i94 = i92 + i92;
                        objArr[i94] = objArrZze[i87];
                        if ((iCharAt11 & Message.FLAG_RET) != 0) {
                            objArr[i94 + 1] = objArrZze[i93];
                            i5 += 3;
                        } else {
                            i5 = i93;
                        }
                        i64 = i91;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzF4);
                    iObjectFieldOffset2 = 1048575;
                    if ((iCharAt11 & Message.FLAG_ERR) == 4096 || i77 > 17) {
                        i17 = 0;
                    } else {
                        int i95 = i73 + 1;
                        int iCharAt13 = strZzd.charAt(i73);
                        if (iCharAt13 >= 55296) {
                            int i96 = iCharAt13 & 8191;
                            int i97 = 13;
                            while (true) {
                                i20 = i95 + 1;
                                cCharAt9 = strZzd.charAt(i95);
                                if (cCharAt9 < 55296) {
                                    break;
                                }
                                i96 |= (cCharAt9 & 8191) << i97;
                                i97 += 13;
                                i95 = i20;
                            }
                            iCharAt13 = i96 | (cCharAt9 << i97);
                        } else {
                            i20 = i95;
                        }
                        int i98 = (iCharAt13 / 32) + i16 + i16;
                        Object obj3 = objArrZze[i98];
                        if (obj3 instanceof Field) {
                            fieldZzF = (Field) obj3;
                        } else {
                            fieldZzF = zzF(cls2, (String) obj3);
                            objArrZze[i98] = fieldZzF;
                        }
                        i17 = iCharAt13 % 32;
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzF);
                        i73 = i20;
                    }
                    if (i77 >= 18 && i77 <= 49) {
                        iArr[i65] = iObjectFieldOffset;
                        i65++;
                    }
                    i18 = i17;
                    i19 = iObjectFieldOffset;
                }
                i5 = i87;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzF4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt11 & Message.FLAG_ERR) == 4096) {
                    i17 = 0;
                } else {
                    i17 = 0;
                }
                if (i77 >= 18) {
                    iArr[i65] = iObjectFieldOffset;
                    i65++;
                }
                i18 = i17;
                i19 = iObjectFieldOffset;
            }
            int i99 = i67 + 1;
            iArr3[i67] = iCharAt10;
            int i100 = i67 + 2;
            iArr3[i99] = ((iCharAt11 & 256) != 0 ? IAVFSCache.CACHE_KEY_NO_ENCRYPTION : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | (i77 << 20) | i19;
            i67 += 3;
            iArr3[i100] = (i18 << 20) | iObjectFieldOffset2;
            i32 = i73;
            i66 = i66;
            iZzc = i74;
            length = i78;
            zzmsVar2 = zzmsVar;
            strZzd = strZzd;
            i29 = i16;
            i30 = 55296;
        }
    }

    private static double zzm(Object obj, long j) {
        return ((Double) zznu.zzf(obj, j)).doubleValue();
    }

    private static float zzn(Object obj, long j) {
        return ((Float) zznu.zzf(obj, j)).floatValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final int zzo(Object obj) {
        int i;
        int iZzn;
        int iZzy;
        int iZzt;
        int iZzy2;
        Unsafe unsafe = zzb;
        int i2 = 1048575;
        int i3 = 0;
        int iA = 0;
        int i4 = 1048575;
        int i5 = 0;
        while (i3 < this.zzc.length) {
            int iZzy3 = zzy(i3);
            int[] iArr = this.zzc;
            int i6 = iArr[i3];
            int iZzx = zzx(iZzy3);
            if (iZzx <= 17) {
                int i7 = iArr[i3 + 2];
                int i8 = i7 & i2;
                int i9 = i7 >>> 20;
                if (i8 != i4) {
                    i5 = unsafe.getInt(obj, i8);
                    i4 = i8;
                }
                i = 1 << i9;
            } else {
                i = 0;
            }
            long j = iZzy3 & i2;
            switch (iZzx) {
                case 0:
                    if ((i5 & i) != 0) {
                        iA = j.a(i6 << 3, 8, iA);
                    }
                    break;
                case 1:
                    if ((i5 & i) != 0) {
                        iA = j.a(i6 << 3, 4, iA);
                    }
                    break;
                case 2:
                    if ((i5 & i) != 0) {
                        iA = j.a(i6 << 3, zzki.zzy(unsafe.getLong(obj, j)), iA);
                    }
                    break;
                case 3:
                    if ((i5 & i) != 0) {
                        iA = j.a(i6 << 3, zzki.zzy(unsafe.getLong(obj, j)), iA);
                    }
                    break;
                case 4:
                    if ((i5 & i) != 0) {
                        iA = j.a(i6 << 3, zzki.zzu(unsafe.getInt(obj, j)), iA);
                    }
                    break;
                case 5:
                    if ((i5 & i) != 0) {
                        iA = j.a(i6 << 3, 8, iA);
                    }
                    break;
                case 6:
                    if ((i5 & i) != 0) {
                        iA = j.a(i6 << 3, 4, iA);
                    }
                    break;
                case 7:
                    if ((i5 & i) != 0) {
                        iA = j.a(i6 << 3, 1, iA);
                    }
                    break;
                case 8:
                    if ((i5 & i) != 0) {
                        Object object = unsafe.getObject(obj, j);
                        if (!(object instanceof zzka)) {
                            iA = j.a(i6 << 3, zzki.zzw((String) object), iA);
                        } else {
                            int i10 = zzki.zzb;
                            int iZzd = ((zzka) object).zzd();
                            iA = j.a(i6 << 3, zzki.zzx(iZzd) + iZzd, iA);
                        }
                    }
                    break;
                case 9:
                    if ((i5 & i) != 0) {
                        iZzn = zzmv.zzn(i6, unsafe.getObject(obj, j), zzB(i3));
                        iA += iZzn;
                    }
                    break;
                case 10:
                    if ((i5 & i) != 0) {
                        zzka zzkaVar = (zzka) unsafe.getObject(obj, j);
                        int i11 = zzki.zzb;
                        int iZzd2 = zzkaVar.zzd();
                        iA = j.a(i6 << 3, zzki.zzx(iZzd2) + iZzd2, iA);
                    }
                    break;
                case 11:
                    if ((i5 & i) != 0) {
                        iA = j.a(i6 << 3, zzki.zzx(unsafe.getInt(obj, j)), iA);
                    }
                    break;
                case 12:
                    if ((i5 & i) != 0) {
                        iA = j.a(i6 << 3, zzki.zzu(unsafe.getInt(obj, j)), iA);
                    }
                    break;
                case 13:
                    if ((i5 & i) != 0) {
                        iA = j.a(i6 << 3, 4, iA);
                    }
                    break;
                case 14:
                    if ((i5 & i) != 0) {
                        iA = j.a(i6 << 3, 8, iA);
                    }
                    break;
                case 15:
                    if ((i5 & i) != 0) {
                        int i12 = unsafe.getInt(obj, j);
                        iA = j.a((i12 >> 31) ^ (i12 + i12), zzki.zzx(i6 << 3), iA);
                    }
                    break;
                case 16:
                    if ((i5 & i) != 0) {
                        long j2 = unsafe.getLong(obj, j);
                        iZzy = zzki.zzy((j2 >> 63) ^ (j2 + j2)) + zzki.zzx(i6 << 3);
                        iA += iZzy;
                    }
                    break;
                case 17:
                    if ((i5 & i) != 0) {
                        iZzy = zzki.zzt(i6, (zzmi) unsafe.getObject(obj, j), zzB(i3));
                        iA += iZzy;
                    }
                    break;
                case 18:
                    iZzn = zzmv.zzg(i6, (List) unsafe.getObject(obj, j), false);
                    iA += iZzn;
                    break;
                case 19:
                    iZzn = zzmv.zze(i6, (List) unsafe.getObject(obj, j), false);
                    iA += iZzn;
                    break;
                case 20:
                    iZzn = zzmv.zzl(i6, (List) unsafe.getObject(obj, j), false);
                    iA += iZzn;
                    break;
                case 21:
                    iZzn = zzmv.zzw(i6, (List) unsafe.getObject(obj, j), false);
                    iA += iZzn;
                    break;
                case 22:
                    iZzn = zzmv.zzj(i6, (List) unsafe.getObject(obj, j), false);
                    iA += iZzn;
                    break;
                case 23:
                    iZzn = zzmv.zzg(i6, (List) unsafe.getObject(obj, j), false);
                    iA += iZzn;
                    break;
                case 24:
                    iZzn = zzmv.zze(i6, (List) unsafe.getObject(obj, j), false);
                    iA += iZzn;
                    break;
                case 25:
                    iZzn = zzmv.zza(i6, (List) unsafe.getObject(obj, j), false);
                    iA += iZzn;
                    break;
                case 26:
                    iZzt = zzmv.zzt(i6, (List) unsafe.getObject(obj, j));
                    iA += iZzt;
                    break;
                case 27:
                    iZzt = zzmv.zzo(i6, (List) unsafe.getObject(obj, j), zzB(i3));
                    iA += iZzt;
                    break;
                case 28:
                    iZzt = zzmv.zzb(i6, (List) unsafe.getObject(obj, j));
                    iA += iZzt;
                    break;
                case 29:
                    iZzt = zzmv.zzu(i6, (List) unsafe.getObject(obj, j), false);
                    iA += iZzt;
                    break;
                case 30:
                    iZzt = zzmv.zzc(i6, (List) unsafe.getObject(obj, j), false);
                    iA += iZzt;
                    break;
                case 31:
                    iZzt = zzmv.zze(i6, (List) unsafe.getObject(obj, j), false);
                    iA += iZzt;
                    break;
                case 32:
                    iZzt = zzmv.zzg(i6, (List) unsafe.getObject(obj, j), false);
                    iA += iZzt;
                    break;
                case ErrorCodes.DECODE_DEFAULT_REMOTE_ERROR /* 33 */:
                    iZzt = zzmv.zzp(i6, (List) unsafe.getObject(obj, j), false);
                    iA += iZzt;
                    break;
                case 34:
                    iZzt = zzmv.zzr(i6, (List) unsafe.getObject(obj, j), false);
                    iA += iZzt;
                    break;
                case ErrorCodes.TOO_MANY_MATCHING_METHODS_FOR_GETTING_INSTANCE /* 35 */:
                    int iZzh = zzmv.zzh((List) unsafe.getObject(obj, j));
                    if (iZzh > 0) {
                        iA = a.a(i6 << 3, zzki.zzx(iZzh), iZzh, iA);
                    }
                    break;
                case ErrorCodes.GETTING_INSTANCE_RETURN_TYPE_ERROR /* 36 */:
                    int iZzf = zzmv.zzf((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iA = a.a(i6 << 3, zzki.zzx(iZzf), iZzf, iA);
                    }
                    break;
                case ErrorCodes.GETTING_INSTANCE_METHOD_NOT_FOUND /* 37 */:
                    int iZzm = zzmv.zzm((List) unsafe.getObject(obj, j));
                    if (iZzm > 0) {
                        iA = a.a(i6 << 3, zzki.zzx(iZzm), iZzm, iA);
                    }
                    break;
                case ErrorCodes.METHOD_GET_INSTANCE_NOT_STATIC /* 38 */:
                    int iZzx2 = zzmv.zzx((List) unsafe.getObject(obj, j));
                    if (iZzx2 > 0) {
                        iA = a.a(i6 << 3, zzki.zzx(iZzx2), iZzx2, iA);
                    }
                    break;
                case ErrorCodes.ILLEGAL_PARAMETER_VALUE /* 39 */:
                    int iZzk = zzmv.zzk((List) unsafe.getObject(obj, j));
                    if (iZzk > 0) {
                        iA = a.a(i6 << 3, zzki.zzx(iZzk), iZzk, iA);
                    }
                    break;
                case ErrorCodes.DEFAULT_CALL_METHOD_PARAM_NULL /* 40 */:
                    int iZzh2 = zzmv.zzh((List) unsafe.getObject(obj, j));
                    if (iZzh2 > 0) {
                        iA = a.a(i6 << 3, zzki.zzx(iZzh2), iZzh2, iA);
                    }
                    break;
                case ErrorCodes.DEFAULT_CALL_METHOD_ERROR /* 41 */:
                    int iZzf2 = zzmv.zzf((List) unsafe.getObject(obj, j));
                    if (iZzf2 > 0) {
                        iA = a.a(i6 << 3, zzki.zzx(iZzf2), iZzf2, iA);
                    }
                    break;
                case 42:
                    List list = (List) unsafe.getObject(obj, j);
                    int i13 = zzmv.zza;
                    int size = list.size();
                    if (size > 0) {
                        iA = a.a(i6 << 3, zzki.zzx(size), size, iA);
                    }
                    break;
                case 43:
                    int iZzv = zzmv.zzv((List) unsafe.getObject(obj, j));
                    if (iZzv > 0) {
                        iA = a.a(i6 << 3, zzki.zzx(iZzv), iZzv, iA);
                    }
                    break;
                case 44:
                    int iZzd3 = zzmv.zzd((List) unsafe.getObject(obj, j));
                    if (iZzd3 > 0) {
                        iA = a.a(i6 << 3, zzki.zzx(iZzd3), iZzd3, iA);
                    }
                    break;
                case 45:
                    int iZzf3 = zzmv.zzf((List) unsafe.getObject(obj, j));
                    if (iZzf3 > 0) {
                        iA = a.a(i6 << 3, zzki.zzx(iZzf3), iZzf3, iA);
                    }
                    break;
                case 46:
                    int iZzh3 = zzmv.zzh((List) unsafe.getObject(obj, j));
                    if (iZzh3 > 0) {
                        iA = a.a(i6 << 3, zzki.zzx(iZzh3), iZzh3, iA);
                    }
                    break;
                case 47:
                    int iZzq = zzmv.zzq((List) unsafe.getObject(obj, j));
                    if (iZzq > 0) {
                        iA = a.a(i6 << 3, zzki.zzx(iZzq), iZzq, iA);
                    }
                    break;
                case 48:
                    int iZzs = zzmv.zzs((List) unsafe.getObject(obj, j));
                    if (iZzs > 0) {
                        iA = a.a(i6 << 3, zzki.zzx(iZzs), iZzs, iA);
                    }
                    break;
                case 49:
                    iZzt = zzmv.zzi(i6, (List) unsafe.getObject(obj, j), zzB(i3));
                    iA += iZzt;
                    break;
                case 50:
                    zzmd.zza(i6, unsafe.getObject(obj, j), zzC(i3));
                    break;
                case 51:
                    if (zzT(obj, i6, i3)) {
                        iA = j.a(i6 << 3, 8, iA);
                    }
                    break;
                case 52:
                    if (zzT(obj, i6, i3)) {
                        iA = j.a(i6 << 3, 4, iA);
                    }
                    break;
                case 53:
                    if (zzT(obj, i6, i3)) {
                        iA = j.a(i6 << 3, zzki.zzy(zzz(obj, j)), iA);
                    }
                    break;
                case 54:
                    if (zzT(obj, i6, i3)) {
                        iA = j.a(i6 << 3, zzki.zzy(zzz(obj, j)), iA);
                    }
                    break;
                case 55:
                    if (zzT(obj, i6, i3)) {
                        iA = j.a(i6 << 3, zzki.zzu(zzp(obj, j)), iA);
                    }
                    break;
                case 56:
                    if (zzT(obj, i6, i3)) {
                        iA = j.a(i6 << 3, 8, iA);
                    }
                    break;
                case 57:
                    if (zzT(obj, i6, i3)) {
                        iA = j.a(i6 << 3, 4, iA);
                    }
                    break;
                case 58:
                    if (zzT(obj, i6, i3)) {
                        iA = j.a(i6 << 3, 1, iA);
                    }
                    break;
                case 59:
                    if (zzT(obj, i6, i3)) {
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof zzka) {
                            int i14 = zzki.zzb;
                            int iZzd4 = ((zzka) object2).zzd();
                            iA = j.a(i6 << 3, zzki.zzx(iZzd4) + iZzd4, iA);
                        } else {
                            iA = j.a(i6 << 3, zzki.zzw((String) object2), iA);
                        }
                    }
                    break;
                case 60:
                    if (zzT(obj, i6, i3)) {
                        iZzt = zzmv.zzn(i6, unsafe.getObject(obj, j), zzB(i3));
                        iA += iZzt;
                    }
                    break;
                case 61:
                    if (zzT(obj, i6, i3)) {
                        zzka zzkaVar2 = (zzka) unsafe.getObject(obj, j);
                        int i15 = zzki.zzb;
                        int iZzd5 = zzkaVar2.zzd();
                        iA = j.a(i6 << 3, zzki.zzx(iZzd5) + iZzd5, iA);
                    }
                    break;
                case 62:
                    if (zzT(obj, i6, i3)) {
                        iA = j.a(i6 << 3, zzki.zzx(zzp(obj, j)), iA);
                    }
                    break;
                case 63:
                    if (zzT(obj, i6, i3)) {
                        iA = j.a(i6 << 3, zzki.zzu(zzp(obj, j)), iA);
                    }
                    break;
                case Message.FLAG_BIZ_RET /* 64 */:
                    if (zzT(obj, i6, i3)) {
                        iA = j.a(i6 << 3, 4, iA);
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzT(obj, i6, i3)) {
                        iA = j.a(i6 << 3, 8, iA);
                    }
                    break;
                case 66:
                    if (zzT(obj, i6, i3)) {
                        int iZzp = zzp(obj, j);
                        iA = j.a((iZzp >> 31) ^ (iZzp + iZzp), zzki.zzx(i6 << 3), iA);
                    }
                    break;
                case 67:
                    if (zzT(obj, i6, i3)) {
                        long jZzz = zzz(obj, j);
                        iZzy2 = zzki.zzy((jZzz >> 63) ^ (jZzz + jZzz)) + zzki.zzx(i6 << 3);
                        iA += iZzy2;
                    }
                    break;
                case 68:
                    if (zzT(obj, i6, i3)) {
                        iZzy2 = zzki.zzt(i6, (zzmi) unsafe.getObject(obj, j), zzB(i3));
                        iA += iZzy2;
                    }
                    break;
                default:
                    break;
            }
            i3 += 3;
            i2 = 1048575;
        }
        zznk zznkVar = this.zzn;
        int iZza = iA + zznkVar.zza(zznkVar.zzd(obj));
        if (!this.zzh) {
            return iZza;
        }
        this.zzo.zza(obj);
        throw null;
    }

    private static int zzp(Object obj, long j) {
        return ((Integer) zznu.zzf(obj, j)).intValue();
    }

    private final int zzq(Object obj, byte[] bArr, int i, int i2, int i3, long j, zzjn zzjnVar) throws IOException {
        Unsafe unsafe = zzb;
        Object objZzC = zzC(i3);
        Object object = unsafe.getObject(obj, j);
        if (!((zzmc) object).zze()) {
            zzmc zzmcVarZzb = zzmc.zza().zzb();
            zzmd.zzb(zzmcVarZzb, object);
            unsafe.putObject(obj, j, zzmcVarZzb);
        }
        throw null;
    }

    private final int zzr(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, zzjn zzjnVar) throws IOException {
        Unsafe unsafe = zzb;
        long j2 = this.zzc[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(zzjo.zzp(bArr, i))));
                int i9 = i + 8;
                unsafe.putInt(obj, j2, i4);
                return i9;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(zzjo.zzb(bArr, i))));
                int i10 = i + 4;
                unsafe.putInt(obj, j2, i4);
                return i10;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int iZzm = zzjo.zzm(bArr, i, zzjnVar);
                unsafe.putObject(obj, j, Long.valueOf(zzjnVar.zzb));
                unsafe.putInt(obj, j2, i4);
                return iZzm;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int iZzj = zzjo.zzj(bArr, i, zzjnVar);
                unsafe.putObject(obj, j, Integer.valueOf(zzjnVar.zza));
                unsafe.putInt(obj, j2, i4);
                return iZzj;
            case 56:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Long.valueOf(zzjo.zzp(bArr, i)));
                int i11 = i + 8;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 57:
            case Message.FLAG_BIZ_RET /* 64 */:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Integer.valueOf(zzjo.zzb(bArr, i)));
                int i12 = i + 4;
                unsafe.putInt(obj, j2, i4);
                return i12;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int iZzm2 = zzjo.zzm(bArr, i, zzjnVar);
                unsafe.putObject(obj, j, Boolean.valueOf(zzjnVar.zzb != 0));
                unsafe.putInt(obj, j2, i4);
                return iZzm2;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iZzj2 = zzjo.zzj(bArr, i, zzjnVar);
                int i13 = zzjnVar.zza;
                if (i13 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & 536870912) != 0 && !zznz.zze(bArr, iZzj2, iZzj2 + i13)) {
                        throw zzll.zzc();
                    }
                    unsafe.putObject(obj, j, new String(bArr, iZzj2, i13, zzlj.zzb));
                    iZzj2 += i13;
                }
                unsafe.putInt(obj, j2, i4);
                return iZzj2;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                Object objZzE = zzE(obj, i4, i8);
                int iZzo = zzjo.zzo(objZzE, zzB(i8), bArr, i, i2, zzjnVar);
                zzM(obj, i4, i8, objZzE);
                return iZzo;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                int iZza = zzjo.zza(bArr, i, zzjnVar);
                unsafe.putObject(obj, j, zzjnVar.zzc);
                unsafe.putInt(obj, j2, i4);
                return iZza;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iZzj3 = zzjo.zzj(bArr, i, zzjnVar);
                int i14 = zzjnVar.zza;
                zzlf zzlfVarZzA = zzA(i8);
                if (zzlfVarZzA != null && !zzlfVarZzA.zza(i14)) {
                    zzd(obj).zzj(i3, Long.valueOf(i14));
                    return iZzj3;
                }
                unsafe.putObject(obj, j, Integer.valueOf(i14));
                unsafe.putInt(obj, j2, i4);
                return iZzj3;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                int iZzj4 = zzjo.zzj(bArr, i, zzjnVar);
                unsafe.putObject(obj, j, Integer.valueOf(zzke.zzb(zzjnVar.zza)));
                unsafe.putInt(obj, j2, i4);
                return iZzj4;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                int iZzm3 = zzjo.zzm(bArr, i, zzjnVar);
                unsafe.putObject(obj, j, Long.valueOf(zzke.zzc(zzjnVar.zzb)));
                unsafe.putInt(obj, j2, i4);
                return iZzm3;
            case 68:
                if (i5 == 3) {
                    Object objZzE2 = zzE(obj, i4, i8);
                    int iZzn = zzjo.zzn(objZzE2, zzB(i8), bArr, i, i2, (i3 & (-8)) | 4, zzjnVar);
                    zzM(obj, i4, i8, objZzE2);
                    return iZzn;
                }
                break;
        }
        return i;
    }

    private final int zzs(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, zzjn zzjnVar) throws IOException {
        int i8;
        int i9;
        int iZzl;
        Unsafe unsafe = zzb;
        zzli zzliVarZzd = (zzli) unsafe.getObject(obj, j2);
        if (!zzliVarZzd.zzc()) {
            int size = zzliVarZzd.size();
            zzliVarZzd = zzliVarZzd.zzd(size == 0 ? 10 : size + size);
            unsafe.putObject(obj, j2, zzliVarZzd);
        }
        zzli zzliVar = zzliVarZzd;
        switch (i7) {
            case 18:
            case ErrorCodes.TOO_MANY_MATCHING_METHODS_FOR_GETTING_INSTANCE /* 35 */:
                if (i5 == 2) {
                    zzkk zzkkVar = (zzkk) zzliVar;
                    int iZzj = zzjo.zzj(bArr, i, zzjnVar);
                    int i10 = zzjnVar.zza + iZzj;
                    while (iZzj < i10) {
                        zzkkVar.zze(Double.longBitsToDouble(zzjo.zzp(bArr, iZzj)));
                        iZzj += 8;
                    }
                    if (iZzj == i10) {
                        return iZzj;
                    }
                    throw zzll.zzf();
                }
                if (i5 != 1) {
                    return i;
                }
                zzkk zzkkVar2 = (zzkk) zzliVar;
                zzkkVar2.zze(Double.longBitsToDouble(zzjo.zzp(bArr, i)));
                int i11 = i + 8;
                while (i11 < i2) {
                    int iZzj2 = zzjo.zzj(bArr, i11, zzjnVar);
                    if (i3 != zzjnVar.zza) {
                        return i11;
                    }
                    zzkkVar2.zze(Double.longBitsToDouble(zzjo.zzp(bArr, iZzj2)));
                    i11 = iZzj2 + 8;
                }
                return i11;
            case 19:
            case ErrorCodes.GETTING_INSTANCE_RETURN_TYPE_ERROR /* 36 */:
                if (i5 == 2) {
                    zzku zzkuVar = (zzku) zzliVar;
                    int iZzj3 = zzjo.zzj(bArr, i, zzjnVar);
                    int i12 = zzjnVar.zza + iZzj3;
                    while (iZzj3 < i12) {
                        zzkuVar.zze(Float.intBitsToFloat(zzjo.zzb(bArr, iZzj3)));
                        iZzj3 += 4;
                    }
                    if (iZzj3 == i12) {
                        return iZzj3;
                    }
                    throw zzll.zzf();
                }
                if (i5 != 5) {
                    return i;
                }
                zzku zzkuVar2 = (zzku) zzliVar;
                zzkuVar2.zze(Float.intBitsToFloat(zzjo.zzb(bArr, i)));
                int i13 = i + 4;
                while (i13 < i2) {
                    int iZzj4 = zzjo.zzj(bArr, i13, zzjnVar);
                    if (i3 != zzjnVar.zza) {
                        return i13;
                    }
                    zzkuVar2.zze(Float.intBitsToFloat(zzjo.zzb(bArr, iZzj4)));
                    i13 = iZzj4 + 4;
                }
                return i13;
            case 20:
            case 21:
            case ErrorCodes.GETTING_INSTANCE_METHOD_NOT_FOUND /* 37 */:
            case ErrorCodes.METHOD_GET_INSTANCE_NOT_STATIC /* 38 */:
                if (i5 == 2) {
                    zzlx zzlxVar = (zzlx) zzliVar;
                    int iZzj5 = zzjo.zzj(bArr, i, zzjnVar);
                    int i14 = zzjnVar.zza + iZzj5;
                    while (iZzj5 < i14) {
                        iZzj5 = zzjo.zzm(bArr, iZzj5, zzjnVar);
                        zzlxVar.zzg(zzjnVar.zzb);
                    }
                    if (iZzj5 == i14) {
                        return iZzj5;
                    }
                    throw zzll.zzf();
                }
                if (i5 != 0) {
                    return i;
                }
                zzlx zzlxVar2 = (zzlx) zzliVar;
                int iZzm = zzjo.zzm(bArr, i, zzjnVar);
                zzlxVar2.zzg(zzjnVar.zzb);
                while (iZzm < i2) {
                    int iZzj6 = zzjo.zzj(bArr, iZzm, zzjnVar);
                    if (i3 != zzjnVar.zza) {
                        return iZzm;
                    }
                    iZzm = zzjo.zzm(bArr, iZzj6, zzjnVar);
                    zzlxVar2.zzg(zzjnVar.zzb);
                }
                return iZzm;
            case 22:
            case 29:
            case ErrorCodes.ILLEGAL_PARAMETER_VALUE /* 39 */:
            case 43:
                if (i5 == 2) {
                    return zzjo.zzf(bArr, i, zzliVar, zzjnVar);
                }
                return i5 == 0 ? zzjo.zzl(i3, bArr, i, i2, zzliVar, zzjnVar) : i;
            case 23:
            case 32:
            case ErrorCodes.DEFAULT_CALL_METHOD_PARAM_NULL /* 40 */:
            case 46:
                if (i5 == 2) {
                    zzlx zzlxVar3 = (zzlx) zzliVar;
                    int iZzj7 = zzjo.zzj(bArr, i, zzjnVar);
                    int i15 = zzjnVar.zza + iZzj7;
                    while (iZzj7 < i15) {
                        zzlxVar3.zzg(zzjo.zzp(bArr, iZzj7));
                        iZzj7 += 8;
                    }
                    if (iZzj7 == i15) {
                        return iZzj7;
                    }
                    throw zzll.zzf();
                }
                if (i5 != 1) {
                    return i;
                }
                zzlx zzlxVar4 = (zzlx) zzliVar;
                zzlxVar4.zzg(zzjo.zzp(bArr, i));
                int i16 = i + 8;
                while (i16 < i2) {
                    int iZzj8 = zzjo.zzj(bArr, i16, zzjnVar);
                    if (i3 != zzjnVar.zza) {
                        return i16;
                    }
                    zzlxVar4.zzg(zzjo.zzp(bArr, iZzj8));
                    i16 = iZzj8 + 8;
                }
                return i16;
            case 24:
            case 31:
            case ErrorCodes.DEFAULT_CALL_METHOD_ERROR /* 41 */:
            case 45:
                if (i5 == 2) {
                    zzlc zzlcVar = (zzlc) zzliVar;
                    int iZzj9 = zzjo.zzj(bArr, i, zzjnVar);
                    int i17 = zzjnVar.zza + iZzj9;
                    while (iZzj9 < i17) {
                        zzlcVar.zzh(zzjo.zzb(bArr, iZzj9));
                        iZzj9 += 4;
                    }
                    if (iZzj9 == i17) {
                        return iZzj9;
                    }
                    throw zzll.zzf();
                }
                if (i5 != 5) {
                    return i;
                }
                zzlc zzlcVar2 = (zzlc) zzliVar;
                zzlcVar2.zzh(zzjo.zzb(bArr, i));
                int i18 = i + 4;
                while (i18 < i2) {
                    int iZzj10 = zzjo.zzj(bArr, i18, zzjnVar);
                    if (i3 != zzjnVar.zza) {
                        return i18;
                    }
                    zzlcVar2.zzh(zzjo.zzb(bArr, iZzj10));
                    i18 = iZzj10 + 4;
                }
                return i18;
            case 25:
            case 42:
                if (i5 == 2) {
                    zzjp zzjpVar = (zzjp) zzliVar;
                    int iZzj11 = zzjo.zzj(bArr, i, zzjnVar);
                    int i19 = zzjnVar.zza + iZzj11;
                    while (iZzj11 < i19) {
                        iZzj11 = zzjo.zzm(bArr, iZzj11, zzjnVar);
                        zzjpVar.zze(zzjnVar.zzb != 0);
                    }
                    if (iZzj11 == i19) {
                        return iZzj11;
                    }
                    throw zzll.zzf();
                }
                if (i5 != 0) {
                    return i;
                }
                zzjp zzjpVar2 = (zzjp) zzliVar;
                int iZzm2 = zzjo.zzm(bArr, i, zzjnVar);
                zzjpVar2.zze(zzjnVar.zzb != 0);
                while (iZzm2 < i2) {
                    int iZzj12 = zzjo.zzj(bArr, iZzm2, zzjnVar);
                    if (i3 != zzjnVar.zza) {
                        return iZzm2;
                    }
                    iZzm2 = zzjo.zzm(bArr, iZzj12, zzjnVar);
                    zzjpVar2.zze(zzjnVar.zzb != 0);
                }
                return iZzm2;
            case 26:
                if (i5 != 2) {
                    return i;
                }
                if ((j & 536870912) == 0) {
                    int iZzj13 = zzjo.zzj(bArr, i, zzjnVar);
                    int i20 = zzjnVar.zza;
                    if (i20 < 0) {
                        throw zzll.zzd();
                    }
                    if (i20 == 0) {
                        zzliVar.add("");
                    } else {
                        zzliVar.add(new String(bArr, iZzj13, i20, zzlj.zzb));
                        iZzj13 += i20;
                    }
                    while (iZzj13 < i2) {
                        int iZzj14 = zzjo.zzj(bArr, iZzj13, zzjnVar);
                        if (i3 != zzjnVar.zza) {
                            return iZzj13;
                        }
                        iZzj13 = zzjo.zzj(bArr, iZzj14, zzjnVar);
                        int i21 = zzjnVar.zza;
                        if (i21 < 0) {
                            throw zzll.zzd();
                        }
                        if (i21 == 0) {
                            zzliVar.add("");
                        } else {
                            zzliVar.add(new String(bArr, iZzj13, i21, zzlj.zzb));
                            iZzj13 += i21;
                        }
                    }
                    return iZzj13;
                }
                int iZzj15 = zzjo.zzj(bArr, i, zzjnVar);
                int i22 = zzjnVar.zza;
                if (i22 < 0) {
                    throw zzll.zzd();
                }
                if (i22 == 0) {
                    zzliVar.add("");
                } else {
                    int i23 = iZzj15 + i22;
                    if (!zznz.zze(bArr, iZzj15, i23)) {
                        throw zzll.zzc();
                    }
                    zzliVar.add(new String(bArr, iZzj15, i22, zzlj.zzb));
                    iZzj15 = i23;
                }
                while (iZzj15 < i2) {
                    int iZzj16 = zzjo.zzj(bArr, iZzj15, zzjnVar);
                    if (i3 != zzjnVar.zza) {
                        return iZzj15;
                    }
                    iZzj15 = zzjo.zzj(bArr, iZzj16, zzjnVar);
                    int i24 = zzjnVar.zza;
                    if (i24 < 0) {
                        throw zzll.zzd();
                    }
                    if (i24 == 0) {
                        zzliVar.add("");
                    } else {
                        int i25 = iZzj15 + i24;
                        if (!zznz.zze(bArr, iZzj15, i25)) {
                            throw zzll.zzc();
                        }
                        zzliVar.add(new String(bArr, iZzj15, i24, zzlj.zzb));
                        iZzj15 = i25;
                    }
                }
                return iZzj15;
            case 27:
                i8 = i;
                if (i5 == 2) {
                    return zzjo.zze(zzB(i6), i3, bArr, i8, i2, zzliVar, zzjnVar);
                }
                return i8;
            case 28:
                i8 = i;
                if (i5 == 2) {
                    int iZzj17 = zzjo.zzj(bArr, i8, zzjnVar);
                    int i26 = zzjnVar.zza;
                    if (i26 < 0) {
                        throw zzll.zzd();
                    }
                    if (i26 > bArr.length - iZzj17) {
                        throw zzll.zzf();
                    }
                    if (i26 == 0) {
                        zzliVar.add(zzka.zzb);
                    } else {
                        zzliVar.add(zzka.zzl(bArr, iZzj17, i26));
                        iZzj17 += i26;
                    }
                    while (iZzj17 < i2) {
                        int iZzj18 = zzjo.zzj(bArr, iZzj17, zzjnVar);
                        if (i3 != zzjnVar.zza) {
                            return iZzj17;
                        }
                        iZzj17 = zzjo.zzj(bArr, iZzj18, zzjnVar);
                        int i27 = zzjnVar.zza;
                        if (i27 < 0) {
                            throw zzll.zzd();
                        }
                        if (i27 > bArr.length - iZzj17) {
                            throw zzll.zzf();
                        }
                        if (i27 == 0) {
                            zzliVar.add(zzka.zzb);
                        } else {
                            zzliVar.add(zzka.zzl(bArr, iZzj17, i27));
                            iZzj17 += i27;
                        }
                    }
                    return iZzj17;
                }
                return i8;
            case 30:
            case 44:
                i9 = i;
                if (i5 != 2) {
                    if (i5 == 0) {
                        iZzl = zzjo.zzl(i3, bArr, i9, i2, zzliVar, zzjnVar);
                    }
                    return i9;
                }
                iZzl = zzjo.zzf(bArr, i9, zzliVar, zzjnVar);
                zzlf zzlfVarZzA = zzA(i6);
                zznk zznkVar = this.zzn;
                int i28 = zzmv.zza;
                if (zzlfVarZzA != null) {
                    Object objZzA = null;
                    if (zzliVar != null) {
                        int size2 = zzliVar.size();
                        int i29 = 0;
                        for (int i30 = 0; i30 < size2; i30++) {
                            Integer num = (Integer) zzliVar.get(i30);
                            int iIntValue = num.intValue();
                            if (zzlfVarZzA.zza(iIntValue)) {
                                if (i30 != i29) {
                                    zzliVar.set(i29, num);
                                }
                                i29++;
                            } else {
                                objZzA = zzmv.zzA(obj, i4, iIntValue, objZzA, zznkVar);
                            }
                        }
                        if (i29 != size2) {
                            zzliVar.subList(i29, size2).clear();
                            return iZzl;
                        }
                    } else {
                        Iterator it = zzliVar.iterator();
                        while (it.hasNext()) {
                            int iIntValue2 = ((Integer) it.next()).intValue();
                            if (!zzlfVarZzA.zza(iIntValue2)) {
                                objZzA = zzmv.zzA(obj, i4, iIntValue2, objZzA, zznkVar);
                                it.remove();
                            }
                        }
                    }
                }
                return iZzl;
            case ErrorCodes.DECODE_DEFAULT_REMOTE_ERROR /* 33 */:
            case 47:
                i9 = i;
                if (i5 == 2) {
                    zzlc zzlcVar3 = (zzlc) zzliVar;
                    int iZzj19 = zzjo.zzj(bArr, i9, zzjnVar);
                    int i31 = zzjnVar.zza + iZzj19;
                    while (iZzj19 < i31) {
                        iZzj19 = zzjo.zzj(bArr, iZzj19, zzjnVar);
                        zzlcVar3.zzh(zzke.zzb(zzjnVar.zza));
                    }
                    if (iZzj19 == i31) {
                        return iZzj19;
                    }
                    throw zzll.zzf();
                }
                if (i5 == 0) {
                    zzlc zzlcVar4 = (zzlc) zzliVar;
                    int iZzj20 = zzjo.zzj(bArr, i9, zzjnVar);
                    zzlcVar4.zzh(zzke.zzb(zzjnVar.zza));
                    while (iZzj20 < i2) {
                        int iZzj21 = zzjo.zzj(bArr, iZzj20, zzjnVar);
                        if (i3 != zzjnVar.zza) {
                            return iZzj20;
                        }
                        iZzj20 = zzjo.zzj(bArr, iZzj21, zzjnVar);
                        zzlcVar4.zzh(zzke.zzb(zzjnVar.zza));
                    }
                    return iZzj20;
                }
                return i9;
            case 34:
            case 48:
                i9 = i;
                if (i5 == 2) {
                    zzlx zzlxVar5 = (zzlx) zzliVar;
                    int iZzj22 = zzjo.zzj(bArr, i9, zzjnVar);
                    int i32 = zzjnVar.zza + iZzj22;
                    while (iZzj22 < i32) {
                        iZzj22 = zzjo.zzm(bArr, iZzj22, zzjnVar);
                        zzlxVar5.zzg(zzke.zzc(zzjnVar.zzb));
                    }
                    if (iZzj22 == i32) {
                        return iZzj22;
                    }
                    throw zzll.zzf();
                }
                if (i5 == 0) {
                    zzlx zzlxVar6 = (zzlx) zzliVar;
                    int iZzm3 = zzjo.zzm(bArr, i9, zzjnVar);
                    zzlxVar6.zzg(zzke.zzc(zzjnVar.zzb));
                    while (iZzm3 < i2) {
                        int iZzj23 = zzjo.zzj(bArr, iZzm3, zzjnVar);
                        if (i3 != zzjnVar.zza) {
                            return iZzm3;
                        }
                        iZzm3 = zzjo.zzm(bArr, iZzj23, zzjnVar);
                        zzlxVar6.zzg(zzke.zzc(zzjnVar.zzb));
                    }
                    return iZzm3;
                }
                return i9;
            default:
                if (i5 != 3) {
                    return i;
                }
                zzmt zzmtVarZzB = zzB(i6);
                int i33 = (i3 & (-8)) | 4;
                int iZzc = zzjo.zzc(zzmtVarZzB, bArr, i, i2, i33, zzjnVar);
                zzmt zzmtVar = zzmtVarZzB;
                int i34 = i2;
                zzjn zzjnVar2 = zzjnVar;
                zzliVar.add(zzjnVar2.zzc);
                while (iZzc < i34) {
                    int iZzj24 = zzjo.zzj(bArr, iZzc, zzjnVar2);
                    if (i3 != zzjnVar2.zza) {
                        return iZzc;
                    }
                    zzmt zzmtVar2 = zzmtVar;
                    int i35 = i34;
                    zzjn zzjnVar3 = zzjnVar2;
                    iZzc = zzjo.zzc(zzmtVar2, bArr, iZzj24, i35, i33, zzjnVar3);
                    zzliVar.add(zzjnVar3.zzc);
                    zzmtVar = zzmtVar2;
                    i34 = i35;
                    zzjnVar2 = zzjnVar3;
                }
                return iZzc;
        }
    }

    private final int zzt(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzw(i, 0);
    }

    private final int zzu(int i, int i2) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzw(i, i2);
    }

    private final int zzv(int i) {
        return this.zzc[i + 2];
    }

    private final int zzw(int i, int i2) {
        int length = (this.zzc.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.zzc[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private static int zzx(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzy(int i) {
        return this.zzc[i + 1];
    }

    private static long zzz(Object obj, long j) {
        return ((Long) zznu.zzf(obj, j)).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzmt
    public final int zza(Object obj) {
        int iZzn;
        int iZzx;
        int iZzy;
        int iZzt;
        if (!this.zzi) {
            return zzo(obj);
        }
        Unsafe unsafe = zzb;
        int iA = 0;
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzy2 = zzy(i);
            int iZzx2 = zzx(iZzy2);
            int i2 = this.zzc[i];
            int i3 = iZzy2 & 1048575;
            if (iZzx2 >= zzkt.zzJ.zza() && iZzx2 <= zzkt.zzW.zza()) {
                int i4 = this.zzc[i + 2];
            }
            long j = i3;
            switch (iZzx2) {
                case 0:
                    if (zzP(obj, i)) {
                        iA = j.a(i2 << 3, 8, iA);
                    }
                    break;
                case 1:
                    if (zzP(obj, i)) {
                        iA = j.a(i2 << 3, 4, iA);
                    }
                    break;
                case 2:
                    if (zzP(obj, i)) {
                        iA = j.a(i2 << 3, zzki.zzy(zznu.zzd(obj, j)), iA);
                    }
                    break;
                case 3:
                    if (zzP(obj, i)) {
                        iA = j.a(i2 << 3, zzki.zzy(zznu.zzd(obj, j)), iA);
                    }
                    break;
                case 4:
                    if (zzP(obj, i)) {
                        iA = j.a(i2 << 3, zzki.zzu(zznu.zzc(obj, j)), iA);
                    }
                    break;
                case 5:
                    if (zzP(obj, i)) {
                        iA = j.a(i2 << 3, 8, iA);
                    }
                    break;
                case 6:
                    if (zzP(obj, i)) {
                        iA = j.a(i2 << 3, 4, iA);
                    }
                    break;
                case 7:
                    if (zzP(obj, i)) {
                        iA = j.a(i2 << 3, 1, iA);
                    }
                    break;
                case 8:
                    if (zzP(obj, i)) {
                        Object objZzf = zznu.zzf(obj, j);
                        if (objZzf instanceof zzka) {
                            int i5 = i2 << 3;
                            int i6 = zzki.zzb;
                            int iZzd = ((zzka) objZzf).zzd();
                            iA = j.a(i5, zzki.zzx(iZzd) + iZzd, iA);
                        } else {
                            iA = j.a(i2 << 3, zzki.zzw((String) objZzf), iA);
                        }
                    }
                    break;
                case 9:
                    if (zzP(obj, i)) {
                        iZzn = zzmv.zzn(i2, zznu.zzf(obj, j), zzB(i));
                        iA += iZzn;
                    }
                    break;
                case 10:
                    if (zzP(obj, i)) {
                        zzka zzkaVar = (zzka) zznu.zzf(obj, j);
                        int i7 = i2 << 3;
                        int i8 = zzki.zzb;
                        int iZzd2 = zzkaVar.zzd();
                        iA = j.a(i7, zzki.zzx(iZzd2) + iZzd2, iA);
                    }
                    break;
                case 11:
                    if (zzP(obj, i)) {
                        iA = j.a(i2 << 3, zzki.zzx(zznu.zzc(obj, j)), iA);
                    }
                    break;
                case 12:
                    if (zzP(obj, i)) {
                        iA = j.a(i2 << 3, zzki.zzu(zznu.zzc(obj, j)), iA);
                    }
                    break;
                case 13:
                    if (zzP(obj, i)) {
                        iA = j.a(i2 << 3, 4, iA);
                    }
                    break;
                case 14:
                    if (zzP(obj, i)) {
                        iA = j.a(i2 << 3, 8, iA);
                    }
                    break;
                case 15:
                    if (zzP(obj, i)) {
                        int iZzc = zznu.zzc(obj, j);
                        iA = j.a((iZzc >> 31) ^ (iZzc + iZzc), zzki.zzx(i2 << 3), iA);
                    }
                    break;
                case 16:
                    if (zzP(obj, i)) {
                        long jZzd = zznu.zzd(obj, j);
                        iZzx = zzki.zzx(i2 << 3);
                        iZzy = zzki.zzy((jZzd >> 63) ^ (jZzd + jZzd));
                        iZzt = iZzy + iZzx;
                        iA += iZzt;
                    }
                    break;
                case 17:
                    if (zzP(obj, i)) {
                        iZzt = zzki.zzt(i2, (zzmi) zznu.zzf(obj, j), zzB(i));
                        iA += iZzt;
                    }
                    break;
                case 18:
                    iZzn = zzmv.zzg(i2, (List) zznu.zzf(obj, j), false);
                    iA += iZzn;
                    break;
                case 19:
                    iZzn = zzmv.zze(i2, (List) zznu.zzf(obj, j), false);
                    iA += iZzn;
                    break;
                case 20:
                    iZzn = zzmv.zzl(i2, (List) zznu.zzf(obj, j), false);
                    iA += iZzn;
                    break;
                case 21:
                    iZzn = zzmv.zzw(i2, (List) zznu.zzf(obj, j), false);
                    iA += iZzn;
                    break;
                case 22:
                    iZzn = zzmv.zzj(i2, (List) zznu.zzf(obj, j), false);
                    iA += iZzn;
                    break;
                case 23:
                    iZzn = zzmv.zzg(i2, (List) zznu.zzf(obj, j), false);
                    iA += iZzn;
                    break;
                case 24:
                    iZzn = zzmv.zze(i2, (List) zznu.zzf(obj, j), false);
                    iA += iZzn;
                    break;
                case 25:
                    iZzn = zzmv.zza(i2, (List) zznu.zzf(obj, j), false);
                    iA += iZzn;
                    break;
                case 26:
                    iZzn = zzmv.zzt(i2, (List) zznu.zzf(obj, j));
                    iA += iZzn;
                    break;
                case 27:
                    iZzn = zzmv.zzo(i2, (List) zznu.zzf(obj, j), zzB(i));
                    iA += iZzn;
                    break;
                case 28:
                    iZzn = zzmv.zzb(i2, (List) zznu.zzf(obj, j));
                    iA += iZzn;
                    break;
                case 29:
                    iZzn = zzmv.zzu(i2, (List) zznu.zzf(obj, j), false);
                    iA += iZzn;
                    break;
                case 30:
                    iZzn = zzmv.zzc(i2, (List) zznu.zzf(obj, j), false);
                    iA += iZzn;
                    break;
                case 31:
                    iZzn = zzmv.zze(i2, (List) zznu.zzf(obj, j), false);
                    iA += iZzn;
                    break;
                case 32:
                    iZzn = zzmv.zzg(i2, (List) zznu.zzf(obj, j), false);
                    iA += iZzn;
                    break;
                case ErrorCodes.DECODE_DEFAULT_REMOTE_ERROR /* 33 */:
                    iZzn = zzmv.zzp(i2, (List) zznu.zzf(obj, j), false);
                    iA += iZzn;
                    break;
                case 34:
                    iZzn = zzmv.zzr(i2, (List) zznu.zzf(obj, j), false);
                    iA += iZzn;
                    break;
                case ErrorCodes.TOO_MANY_MATCHING_METHODS_FOR_GETTING_INSTANCE /* 35 */:
                    int iZzh = zzmv.zzh((List) unsafe.getObject(obj, j));
                    if (iZzh > 0) {
                        iA = a.a(i2 << 3, zzki.zzx(iZzh), iZzh, iA);
                    }
                    break;
                case ErrorCodes.GETTING_INSTANCE_RETURN_TYPE_ERROR /* 36 */:
                    int iZzf = zzmv.zzf((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iA = a.a(i2 << 3, zzki.zzx(iZzf), iZzf, iA);
                    }
                    break;
                case ErrorCodes.GETTING_INSTANCE_METHOD_NOT_FOUND /* 37 */:
                    int iZzm = zzmv.zzm((List) unsafe.getObject(obj, j));
                    if (iZzm > 0) {
                        iA = a.a(i2 << 3, zzki.zzx(iZzm), iZzm, iA);
                    }
                    break;
                case ErrorCodes.METHOD_GET_INSTANCE_NOT_STATIC /* 38 */:
                    int iZzx3 = zzmv.zzx((List) unsafe.getObject(obj, j));
                    if (iZzx3 > 0) {
                        iA = a.a(i2 << 3, zzki.zzx(iZzx3), iZzx3, iA);
                    }
                    break;
                case ErrorCodes.ILLEGAL_PARAMETER_VALUE /* 39 */:
                    int iZzk = zzmv.zzk((List) unsafe.getObject(obj, j));
                    if (iZzk > 0) {
                        iA = a.a(i2 << 3, zzki.zzx(iZzk), iZzk, iA);
                    }
                    break;
                case ErrorCodes.DEFAULT_CALL_METHOD_PARAM_NULL /* 40 */:
                    int iZzh2 = zzmv.zzh((List) unsafe.getObject(obj, j));
                    if (iZzh2 > 0) {
                        iA = a.a(i2 << 3, zzki.zzx(iZzh2), iZzh2, iA);
                    }
                    break;
                case ErrorCodes.DEFAULT_CALL_METHOD_ERROR /* 41 */:
                    int iZzf2 = zzmv.zzf((List) unsafe.getObject(obj, j));
                    if (iZzf2 > 0) {
                        iA = a.a(i2 << 3, zzki.zzx(iZzf2), iZzf2, iA);
                    }
                    break;
                case 42:
                    List list = (List) unsafe.getObject(obj, j);
                    int i9 = zzmv.zza;
                    int size = list.size();
                    if (size > 0) {
                        iA = a.a(i2 << 3, zzki.zzx(size), size, iA);
                    }
                    break;
                case 43:
                    int iZzv = zzmv.zzv((List) unsafe.getObject(obj, j));
                    if (iZzv > 0) {
                        iA = a.a(i2 << 3, zzki.zzx(iZzv), iZzv, iA);
                    }
                    break;
                case 44:
                    int iZzd3 = zzmv.zzd((List) unsafe.getObject(obj, j));
                    if (iZzd3 > 0) {
                        iA = a.a(i2 << 3, zzki.zzx(iZzd3), iZzd3, iA);
                    }
                    break;
                case 45:
                    int iZzf3 = zzmv.zzf((List) unsafe.getObject(obj, j));
                    if (iZzf3 > 0) {
                        iA = a.a(i2 << 3, zzki.zzx(iZzf3), iZzf3, iA);
                    }
                    break;
                case 46:
                    int iZzh3 = zzmv.zzh((List) unsafe.getObject(obj, j));
                    if (iZzh3 > 0) {
                        iA = a.a(i2 << 3, zzki.zzx(iZzh3), iZzh3, iA);
                    }
                    break;
                case 47:
                    int iZzq = zzmv.zzq((List) unsafe.getObject(obj, j));
                    if (iZzq > 0) {
                        iA = a.a(i2 << 3, zzki.zzx(iZzq), iZzq, iA);
                    }
                    break;
                case 48:
                    int iZzs = zzmv.zzs((List) unsafe.getObject(obj, j));
                    if (iZzs > 0) {
                        iA = a.a(i2 << 3, zzki.zzx(iZzs), iZzs, iA);
                    }
                    break;
                case 49:
                    iZzn = zzmv.zzi(i2, (List) zznu.zzf(obj, j), zzB(i));
                    iA += iZzn;
                    break;
                case 50:
                    zzmd.zza(i2, zznu.zzf(obj, j), zzC(i));
                    break;
                case 51:
                    if (zzT(obj, i2, i)) {
                        iA = j.a(i2 << 3, 8, iA);
                    }
                    break;
                case 52:
                    if (zzT(obj, i2, i)) {
                        iA = j.a(i2 << 3, 4, iA);
                    }
                    break;
                case 53:
                    if (zzT(obj, i2, i)) {
                        iA = j.a(i2 << 3, zzki.zzy(zzz(obj, j)), iA);
                    }
                    break;
                case 54:
                    if (zzT(obj, i2, i)) {
                        iA = j.a(i2 << 3, zzki.zzy(zzz(obj, j)), iA);
                    }
                    break;
                case 55:
                    if (zzT(obj, i2, i)) {
                        iA = j.a(i2 << 3, zzki.zzu(zzp(obj, j)), iA);
                    }
                    break;
                case 56:
                    if (zzT(obj, i2, i)) {
                        iA = j.a(i2 << 3, 8, iA);
                    }
                    break;
                case 57:
                    if (zzT(obj, i2, i)) {
                        iA = j.a(i2 << 3, 4, iA);
                    }
                    break;
                case 58:
                    if (zzT(obj, i2, i)) {
                        iA = j.a(i2 << 3, 1, iA);
                    }
                    break;
                case 59:
                    if (zzT(obj, i2, i)) {
                        Object objZzf2 = zznu.zzf(obj, j);
                        if (objZzf2 instanceof zzka) {
                            int i10 = i2 << 3;
                            int i11 = zzki.zzb;
                            int iZzd4 = ((zzka) objZzf2).zzd();
                            iA = j.a(i10, zzki.zzx(iZzd4) + iZzd4, iA);
                        } else {
                            iA = j.a(i2 << 3, zzki.zzw((String) objZzf2), iA);
                        }
                    }
                    break;
                case 60:
                    if (zzT(obj, i2, i)) {
                        iZzn = zzmv.zzn(i2, zznu.zzf(obj, j), zzB(i));
                        iA += iZzn;
                    }
                    break;
                case 61:
                    if (zzT(obj, i2, i)) {
                        zzka zzkaVar2 = (zzka) zznu.zzf(obj, j);
                        int i12 = i2 << 3;
                        int i13 = zzki.zzb;
                        int iZzd5 = zzkaVar2.zzd();
                        iA = j.a(i12, zzki.zzx(iZzd5) + iZzd5, iA);
                    }
                    break;
                case 62:
                    if (zzT(obj, i2, i)) {
                        iA = j.a(i2 << 3, zzki.zzx(zzp(obj, j)), iA);
                    }
                    break;
                case 63:
                    if (zzT(obj, i2, i)) {
                        iA = j.a(i2 << 3, zzki.zzu(zzp(obj, j)), iA);
                    }
                    break;
                case Message.FLAG_BIZ_RET /* 64 */:
                    if (zzT(obj, i2, i)) {
                        iA = j.a(i2 << 3, 4, iA);
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzT(obj, i2, i)) {
                        iA = j.a(i2 << 3, 8, iA);
                    }
                    break;
                case 66:
                    if (zzT(obj, i2, i)) {
                        int iZzp = zzp(obj, j);
                        iA = j.a((iZzp >> 31) ^ (iZzp + iZzp), zzki.zzx(i2 << 3), iA);
                    }
                    break;
                case 67:
                    if (zzT(obj, i2, i)) {
                        long jZzz = zzz(obj, j);
                        iZzx = zzki.zzx(i2 << 3);
                        iZzy = zzki.zzy((jZzz >> 63) ^ (jZzz + jZzz));
                        iZzt = iZzy + iZzx;
                        iA += iZzt;
                    }
                    break;
                case 68:
                    if (zzT(obj, i2, i)) {
                        iZzt = zzki.zzt(i2, (zzmi) zznu.zzf(obj, j), zzB(i));
                        iA += iZzt;
                    }
                    break;
            }
        }
        zznk zznkVar = this.zzn;
        return iA + zznkVar.zza(zznkVar.zzd(obj));
    }

    @Override // com.google.android.gms.internal.measurement.zzmt
    public final int zzb(Object obj) {
        int i;
        long jDoubleToLongBits;
        int i2;
        int iFloatToIntBits;
        int i3;
        int iZzc;
        int length = this.zzc.length;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5 += 3) {
            int iZzy = zzy(i5);
            int i6 = this.zzc[i5];
            long j = 1048575 & iZzy;
            int iHashCode = 37;
            switch (zzx(iZzy)) {
                case 0:
                    i = i4 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zznu.zza(obj, j));
                    byte[] bArr = zzlj.zzd;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 1:
                    i2 = i4 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zznu.zzb(obj, j));
                    i4 = iFloatToIntBits + i2;
                    break;
                case 2:
                    i = i4 * 53;
                    jDoubleToLongBits = zznu.zzd(obj, j);
                    byte[] bArr2 = zzlj.zzd;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 3:
                    i = i4 * 53;
                    jDoubleToLongBits = zznu.zzd(obj, j);
                    byte[] bArr3 = zzlj.zzd;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 4:
                    i3 = i4 * 53;
                    iZzc = zznu.zzc(obj, j);
                    i4 = i3 + iZzc;
                    break;
                case 5:
                    i = i4 * 53;
                    jDoubleToLongBits = zznu.zzd(obj, j);
                    byte[] bArr4 = zzlj.zzd;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 6:
                    i3 = i4 * 53;
                    iZzc = zznu.zzc(obj, j);
                    i4 = i3 + iZzc;
                    break;
                case 7:
                    i2 = i4 * 53;
                    iFloatToIntBits = zzlj.zza(zznu.zzw(obj, j));
                    i4 = iFloatToIntBits + i2;
                    break;
                case 8:
                    i2 = i4 * 53;
                    iFloatToIntBits = ((String) zznu.zzf(obj, j)).hashCode();
                    i4 = iFloatToIntBits + i2;
                    break;
                case 9:
                    Object objZzf = zznu.zzf(obj, j);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i4 = (i4 * 53) + iHashCode;
                    break;
                case 10:
                    i2 = i4 * 53;
                    iFloatToIntBits = zznu.zzf(obj, j).hashCode();
                    i4 = iFloatToIntBits + i2;
                    break;
                case 11:
                    i3 = i4 * 53;
                    iZzc = zznu.zzc(obj, j);
                    i4 = i3 + iZzc;
                    break;
                case 12:
                    i3 = i4 * 53;
                    iZzc = zznu.zzc(obj, j);
                    i4 = i3 + iZzc;
                    break;
                case 13:
                    i3 = i4 * 53;
                    iZzc = zznu.zzc(obj, j);
                    i4 = i3 + iZzc;
                    break;
                case 14:
                    i = i4 * 53;
                    jDoubleToLongBits = zznu.zzd(obj, j);
                    byte[] bArr5 = zzlj.zzd;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 15:
                    i3 = i4 * 53;
                    iZzc = zznu.zzc(obj, j);
                    i4 = i3 + iZzc;
                    break;
                case 16:
                    i = i4 * 53;
                    jDoubleToLongBits = zznu.zzd(obj, j);
                    byte[] bArr6 = zzlj.zzd;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 17:
                    Object objZzf2 = zznu.zzf(obj, j);
                    if (objZzf2 != null) {
                        iHashCode = objZzf2.hashCode();
                    }
                    i4 = (i4 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case ErrorCodes.DECODE_DEFAULT_REMOTE_ERROR /* 33 */:
                case 34:
                case ErrorCodes.TOO_MANY_MATCHING_METHODS_FOR_GETTING_INSTANCE /* 35 */:
                case ErrorCodes.GETTING_INSTANCE_RETURN_TYPE_ERROR /* 36 */:
                case ErrorCodes.GETTING_INSTANCE_METHOD_NOT_FOUND /* 37 */:
                case ErrorCodes.METHOD_GET_INSTANCE_NOT_STATIC /* 38 */:
                case ErrorCodes.ILLEGAL_PARAMETER_VALUE /* 39 */:
                case ErrorCodes.DEFAULT_CALL_METHOD_PARAM_NULL /* 40 */:
                case ErrorCodes.DEFAULT_CALL_METHOD_ERROR /* 41 */:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i2 = i4 * 53;
                    iFloatToIntBits = zznu.zzf(obj, j).hashCode();
                    i4 = iFloatToIntBits + i2;
                    break;
                case 50:
                    i2 = i4 * 53;
                    iFloatToIntBits = zznu.zzf(obj, j).hashCode();
                    i4 = iFloatToIntBits + i2;
                    break;
                case 51:
                    if (zzT(obj, i6, i5)) {
                        i = i4 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzm(obj, j));
                        byte[] bArr7 = zzlj.zzd;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 52:
                    if (zzT(obj, i6, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzn(obj, j));
                        i4 = iFloatToIntBits + i2;
                    }
                    break;
                case 53:
                    if (zzT(obj, i6, i5)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzz(obj, j);
                        byte[] bArr8 = zzlj.zzd;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 54:
                    if (zzT(obj, i6, i5)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzz(obj, j);
                        byte[] bArr9 = zzlj.zzd;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 55:
                    if (zzT(obj, i6, i5)) {
                        i3 = i4 * 53;
                        iZzc = zzp(obj, j);
                        i4 = i3 + iZzc;
                    }
                    break;
                case 56:
                    if (zzT(obj, i6, i5)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzz(obj, j);
                        byte[] bArr10 = zzlj.zzd;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 57:
                    if (zzT(obj, i6, i5)) {
                        i3 = i4 * 53;
                        iZzc = zzp(obj, j);
                        i4 = i3 + iZzc;
                    }
                    break;
                case 58:
                    if (zzT(obj, i6, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = zzlj.zza(zzU(obj, j));
                        i4 = iFloatToIntBits + i2;
                    }
                    break;
                case 59:
                    if (zzT(obj, i6, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = ((String) zznu.zzf(obj, j)).hashCode();
                        i4 = iFloatToIntBits + i2;
                    }
                    break;
                case 60:
                    if (zzT(obj, i6, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = zznu.zzf(obj, j).hashCode();
                        i4 = iFloatToIntBits + i2;
                    }
                    break;
                case 61:
                    if (zzT(obj, i6, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = zznu.zzf(obj, j).hashCode();
                        i4 = iFloatToIntBits + i2;
                    }
                    break;
                case 62:
                    if (zzT(obj, i6, i5)) {
                        i3 = i4 * 53;
                        iZzc = zzp(obj, j);
                        i4 = i3 + iZzc;
                    }
                    break;
                case 63:
                    if (zzT(obj, i6, i5)) {
                        i3 = i4 * 53;
                        iZzc = zzp(obj, j);
                        i4 = i3 + iZzc;
                    }
                    break;
                case Message.FLAG_BIZ_RET /* 64 */:
                    if (zzT(obj, i6, i5)) {
                        i3 = i4 * 53;
                        iZzc = zzp(obj, j);
                        i4 = i3 + iZzc;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzT(obj, i6, i5)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzz(obj, j);
                        byte[] bArr11 = zzlj.zzd;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 66:
                    if (zzT(obj, i6, i5)) {
                        i3 = i4 * 53;
                        iZzc = zzp(obj, j);
                        i4 = i3 + iZzc;
                    }
                    break;
                case 67:
                    if (zzT(obj, i6, i5)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzz(obj, j);
                        byte[] bArr12 = zzlj.zzd;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 68:
                    if (zzT(obj, i6, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = zznu.zzf(obj, j).hashCode();
                        i4 = iFloatToIntBits + i2;
                    }
                    break;
            }
        }
        int iHashCode2 = this.zzn.zzd(obj).hashCode() + (i4 * 53);
        if (!this.zzh) {
            return iHashCode2;
        }
        this.zzo.zza(obj);
        throw null;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 12501. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int zzc(java.lang.Object r29, byte[] r30, int r31, int r32, int r33, com.google.android.gms.internal.measurement.zzjn r34) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzml.zzc(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.zzjn):int");
    }

    @Override // com.google.android.gms.internal.measurement.zzmt
    public final Object zze() {
        return ((zzlb) this.zzg).zzbD();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0073  */
    /* JADX WARN: Code duplicated, block: B:40:0x0080 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.zzmt
    public final void zzf(Object obj) {
        if (zzS(obj)) {
            if (obj instanceof zzlb) {
                zzlb zzlbVar = (zzlb) obj;
                zzlbVar.zzbP(NetworkUtil.UNAVAILABLE);
                zzlbVar.zzb = 0;
                zzlbVar.zzbN();
            }
            int length = this.zzc.length;
            for (int i = 0; i < length; i += 3) {
                int iZzy = zzy(i);
                int i2 = 1048575 & iZzy;
                int iZzx = zzx(iZzy);
                long j = i2;
                if (iZzx != 9) {
                    if (iZzx != 60 && iZzx != 68) {
                        switch (iZzx) {
                            case 17:
                                if (zzP(obj, i)) {
                                    zzB(i).zzf(zzb.getObject(obj, j));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case ErrorCodes.DECODE_DEFAULT_REMOTE_ERROR /* 33 */:
                            case 34:
                            case ErrorCodes.TOO_MANY_MATCHING_METHODS_FOR_GETTING_INSTANCE /* 35 */:
                            case ErrorCodes.GETTING_INSTANCE_RETURN_TYPE_ERROR /* 36 */:
                            case ErrorCodes.GETTING_INSTANCE_METHOD_NOT_FOUND /* 37 */:
                            case ErrorCodes.METHOD_GET_INSTANCE_NOT_STATIC /* 38 */:
                            case ErrorCodes.ILLEGAL_PARAMETER_VALUE /* 39 */:
                            case ErrorCodes.DEFAULT_CALL_METHOD_PARAM_NULL /* 40 */:
                            case ErrorCodes.DEFAULT_CALL_METHOD_ERROR /* 41 */:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.zzm.zza(obj, j);
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzmc) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (zzT(obj, this.zzc[i], i)) {
                        zzB(i).zzf(zzb.getObject(obj, j));
                    }
                } else if (zzP(obj, i)) {
                    zzB(i).zzf(zzb.getObject(obj, j));
                }
            }
            this.zzn.zzg(obj);
            if (this.zzh) {
                this.zzo.zzb(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzmt
    public final void zzg(Object obj, Object obj2) {
        zzG(obj);
        obj2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzy = zzy(i);
            int i2 = this.zzc[i];
            long j = 1048575 & iZzy;
            switch (zzx(iZzy)) {
                case 0:
                    if (zzP(obj2, i)) {
                        zznu.zzo(obj, j, zznu.zza(obj2, j));
                        zzJ(obj, i);
                    }
                    break;
                case 1:
                    if (zzP(obj2, i)) {
                        zznu.zzp(obj, j, zznu.zzb(obj2, j));
                        zzJ(obj, i);
                    }
                    break;
                case 2:
                    if (zzP(obj2, i)) {
                        zznu.zzr(obj, j, zznu.zzd(obj2, j));
                        zzJ(obj, i);
                    }
                    break;
                case 3:
                    if (zzP(obj2, i)) {
                        zznu.zzr(obj, j, zznu.zzd(obj2, j));
                        zzJ(obj, i);
                    }
                    break;
                case 4:
                    if (zzP(obj2, i)) {
                        zznu.zzq(obj, j, zznu.zzc(obj2, j));
                        zzJ(obj, i);
                    }
                    break;
                case 5:
                    if (zzP(obj2, i)) {
                        zznu.zzr(obj, j, zznu.zzd(obj2, j));
                        zzJ(obj, i);
                    }
                    break;
                case 6:
                    if (zzP(obj2, i)) {
                        zznu.zzq(obj, j, zznu.zzc(obj2, j));
                        zzJ(obj, i);
                    }
                    break;
                case 7:
                    if (zzP(obj2, i)) {
                        zznu.zzm(obj, j, zznu.zzw(obj2, j));
                        zzJ(obj, i);
                    }
                    break;
                case 8:
                    if (zzP(obj2, i)) {
                        zznu.zzs(obj, j, zznu.zzf(obj2, j));
                        zzJ(obj, i);
                    }
                    break;
                case 9:
                    zzH(obj, obj2, i);
                    break;
                case 10:
                    if (zzP(obj2, i)) {
                        zznu.zzs(obj, j, zznu.zzf(obj2, j));
                        zzJ(obj, i);
                    }
                    break;
                case 11:
                    if (zzP(obj2, i)) {
                        zznu.zzq(obj, j, zznu.zzc(obj2, j));
                        zzJ(obj, i);
                    }
                    break;
                case 12:
                    if (zzP(obj2, i)) {
                        zznu.zzq(obj, j, zznu.zzc(obj2, j));
                        zzJ(obj, i);
                    }
                    break;
                case 13:
                    if (zzP(obj2, i)) {
                        zznu.zzq(obj, j, zznu.zzc(obj2, j));
                        zzJ(obj, i);
                    }
                    break;
                case 14:
                    if (zzP(obj2, i)) {
                        zznu.zzr(obj, j, zznu.zzd(obj2, j));
                        zzJ(obj, i);
                    }
                    break;
                case 15:
                    if (zzP(obj2, i)) {
                        zznu.zzq(obj, j, zznu.zzc(obj2, j));
                        zzJ(obj, i);
                    }
                    break;
                case 16:
                    if (zzP(obj2, i)) {
                        zznu.zzr(obj, j, zznu.zzd(obj2, j));
                        zzJ(obj, i);
                    }
                    break;
                case 17:
                    zzH(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case ErrorCodes.DECODE_DEFAULT_REMOTE_ERROR /* 33 */:
                case 34:
                case ErrorCodes.TOO_MANY_MATCHING_METHODS_FOR_GETTING_INSTANCE /* 35 */:
                case ErrorCodes.GETTING_INSTANCE_RETURN_TYPE_ERROR /* 36 */:
                case ErrorCodes.GETTING_INSTANCE_METHOD_NOT_FOUND /* 37 */:
                case ErrorCodes.METHOD_GET_INSTANCE_NOT_STATIC /* 38 */:
                case ErrorCodes.ILLEGAL_PARAMETER_VALUE /* 39 */:
                case ErrorCodes.DEFAULT_CALL_METHOD_PARAM_NULL /* 40 */:
                case ErrorCodes.DEFAULT_CALL_METHOD_ERROR /* 41 */:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.zzm.zzb(obj, obj2, j);
                    break;
                case 50:
                    int i3 = zzmv.zza;
                    zznu.zzs(obj, j, zzmd.zzb(zznu.zzf(obj, j), zznu.zzf(obj2, j)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzT(obj2, i2, i)) {
                        zznu.zzs(obj, j, zznu.zzf(obj2, j));
                        zzK(obj, i2, i);
                    }
                    break;
                case 60:
                    zzI(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case Message.FLAG_BIZ_RET /* 64 */:
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                case 66:
                case 67:
                    if (zzT(obj2, i2, i)) {
                        zznu.zzs(obj, j, zznu.zzf(obj2, j));
                        zzK(obj, i2, i);
                    }
                    break;
                case 68:
                    zzI(obj, obj2, i);
                    break;
            }
        }
        zzmv.zzB(this.zzn, obj, obj2);
        if (this.zzh) {
            this.zzo.zza(obj2);
            throw null;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x008f. Please report as an issue. */
    @Override // com.google.android.gms.internal.measurement.zzmt
    public final void zzh(Object obj, byte[] bArr, int i, int i2, zzjn zzjnVar) throws IOException {
        Unsafe unsafe;
        int i3;
        int i4;
        int i5;
        int i6;
        Object obj2;
        Unsafe unsafe2;
        int i7;
        Unsafe unsafe3;
        int i8;
        Object obj3;
        int i9;
        Unsafe unsafe4;
        int i10;
        int i11;
        int i12;
        int i13;
        this = this;
        Object obj4 = obj;
        byte[] bArr2 = bArr;
        i2 = i2;
        zzjnVar = zzjnVar;
        if (!this.zzi) {
            zzc(obj4, bArr, i, i2, 0, zzjnVar);
            return;
        }
        zzG(obj4);
        Unsafe unsafe5 = zzb;
        int i14 = -1;
        int iZzm = i;
        int i15 = -1;
        int i16 = 0;
        int i17 = 1048575;
        int i18 = 0;
        while (iZzm < i2) {
            int iZzk = iZzm + 1;
            int i19 = bArr2[iZzm];
            if (i19 < 0) {
                iZzk = zzjo.zzk(i19, bArr2, iZzk, zzjnVar);
                i19 = zzjnVar.zza;
            }
            i15 = i19 >>> 3;
            int iZzu = i15 > i15 ? this.zzu(i15, i16 / 3) : this.zzt(i15);
            if (iZzu == i14) {
                obj = obj4;
                unsafe = unsafe5;
                i3 = i19;
                i4 = iZzk;
                i15 = i15;
                i5 = 0;
            } else {
                int i20 = i19 & 7;
                int[] iArr = this.zzc;
                int i21 = iArr[iZzu + 1];
                int iZzx = zzx(i21);
                int i22 = i19;
                int i23 = iZzu;
                long j = i21 & 1048575;
                if (iZzx <= 17) {
                    int i24 = iArr[i23 + 2];
                    int i25 = 1 << (i24 >>> 20);
                    int i26 = i24 & 1048575;
                    if (i26 != i17) {
                        if (i17 != 1048575) {
                            unsafe5.putInt(obj4, i17, i18);
                        }
                        if (i26 != 1048575) {
                            i18 = unsafe5.getInt(obj4, i26);
                        }
                        i17 = i26;
                    }
                    switch (iZzx) {
                        case 0:
                            i15 = i15;
                            i6 = iZzk;
                            obj2 = obj4;
                            unsafe2 = unsafe5;
                            i7 = i23;
                            if (i20 != 1) {
                                i3 = i22 == true ? 1 : 0;
                                unsafe = unsafe2;
                                i5 = i7;
                                i4 = i6;
                                obj = obj2;
                            } else {
                                zznu.zzo(obj2, j, Double.longBitsToDouble(zzjo.zzp(bArr2, i6)));
                                iZzm = i6 + 8;
                                i18 |= i25;
                                i2 = i2;
                                zzjnVar = zzjnVar;
                                unsafe5 = unsafe2;
                                i16 = i7;
                                obj4 = obj2;
                                i15 = i15;
                                i14 = -1;
                            }
                            break;
                        case 1:
                            i15 = i15;
                            i6 = iZzk;
                            obj2 = obj4;
                            unsafe2 = unsafe5;
                            i7 = i23;
                            if (i20 != 5) {
                                i3 = i22 == true ? 1 : 0;
                                unsafe = unsafe2;
                                i5 = i7;
                                i4 = i6;
                                obj = obj2;
                            } else {
                                zznu.zzp(obj2, j, Float.intBitsToFloat(zzjo.zzb(bArr2, i6)));
                                iZzm = i6 + 4;
                                i18 |= i25;
                                i2 = i2;
                                zzjnVar = zzjnVar;
                                unsafe5 = unsafe2;
                                i16 = i7;
                                obj4 = obj2;
                                i15 = i15;
                                i14 = -1;
                            }
                            break;
                        case 2:
                        case 3:
                            Unsafe unsafe6 = unsafe5;
                            i6 = iZzk;
                            i7 = i23;
                            if (i20 != 0) {
                                obj2 = obj4;
                                unsafe2 = unsafe6;
                                i15 = i15;
                                i3 = i22 == true ? 1 : 0;
                                unsafe = unsafe2;
                                i5 = i7;
                                i4 = i6;
                                obj = obj2;
                            } else {
                                int iZzm2 = zzjo.zzm(bArr2, i6, zzjnVar);
                                Object obj5 = obj4;
                                unsafe6.putLong(obj5, j, zzjnVar.zzb);
                                i18 |= i25;
                                i2 = i2;
                                unsafe5 = unsafe6;
                                i16 = i7;
                                i15 = i15;
                                iZzm = iZzm2;
                                obj4 = obj5;
                                i14 = -1;
                            }
                            break;
                        case 4:
                        case 11:
                            unsafe3 = unsafe5;
                            i6 = iZzk;
                            i7 = i23;
                            if (i20 != 0) {
                                Unsafe unsafe7 = unsafe3;
                                obj2 = obj4;
                                unsafe2 = unsafe7;
                                i15 = i15;
                                i3 = i22 == true ? 1 : 0;
                                unsafe = unsafe2;
                                i5 = i7;
                                i4 = i6;
                                obj = obj2;
                            } else {
                                int iZzj = zzjo.zzj(bArr2, i6, zzjnVar);
                                unsafe3.putInt(obj4, j, zzjnVar.zza);
                                i18 |= i25;
                                iZzm = iZzj;
                                i16 = i7;
                                unsafe5 = unsafe3;
                                i14 = -1;
                            }
                            break;
                        case 5:
                        case 14:
                            int i27 = iZzk;
                            i7 = i23;
                            Object obj6 = obj4;
                            unsafe3 = unsafe5;
                            if (i20 != 1) {
                                obj4 = obj6;
                                i6 = i27;
                                Unsafe unsafe8 = unsafe3;
                                obj2 = obj4;
                                unsafe2 = unsafe8;
                                i15 = i15;
                                i3 = i22 == true ? 1 : 0;
                                unsafe = unsafe2;
                                i5 = i7;
                                i4 = i6;
                                obj = obj2;
                            } else {
                                unsafe3.putLong(obj6, j, zzjo.zzp(bArr2, i27));
                                obj4 = obj6;
                                iZzm = i27 + 8;
                                i18 |= i25;
                                i16 = i7;
                                unsafe5 = unsafe3;
                                i14 = -1;
                            }
                            break;
                        case 6:
                        case 13:
                            i8 = iZzk;
                            i7 = i23;
                            obj3 = obj4;
                            unsafe3 = unsafe5;
                            if (i20 != 5) {
                                i15 = i15;
                                unsafe2 = unsafe3;
                                obj2 = obj3;
                                i6 = i8;
                                i3 = i22 == true ? 1 : 0;
                                unsafe = unsafe2;
                                i5 = i7;
                                i4 = i6;
                                obj = obj2;
                            } else {
                                unsafe3.putInt(obj3, j, zzjo.zzb(bArr2, i8));
                                iZzm = i8 + 4;
                                i18 |= i25;
                                i16 = i7;
                                obj4 = obj3;
                                unsafe5 = unsafe3;
                                i14 = -1;
                            }
                            break;
                        case 7:
                            i8 = iZzk;
                            i7 = i23;
                            obj3 = obj4;
                            unsafe3 = unsafe5;
                            if (i20 != 0) {
                                i15 = i15;
                                unsafe2 = unsafe3;
                                obj2 = obj3;
                                i6 = i8;
                                i3 = i22 == true ? 1 : 0;
                                unsafe = unsafe2;
                                i5 = i7;
                                i4 = i6;
                                obj = obj2;
                            } else {
                                iZzm = zzjo.zzm(bArr2, i8, zzjnVar);
                                zznu.zzm(obj3, j, zzjnVar.zzb != 0);
                                i18 |= i25;
                                i16 = i7;
                                obj4 = obj3;
                                unsafe5 = unsafe3;
                                i14 = -1;
                            }
                            break;
                        case 8:
                            i8 = iZzk;
                            i7 = i23;
                            obj3 = obj4;
                            unsafe3 = unsafe5;
                            if (i20 != 2) {
                                i15 = i15;
                                unsafe2 = unsafe3;
                                obj2 = obj3;
                                i6 = i8;
                                i3 = i22 == true ? 1 : 0;
                                unsafe = unsafe2;
                                i5 = i7;
                                i4 = i6;
                                obj = obj2;
                            } else {
                                iZzm = (i21 & 536870912) == 0 ? zzjo.zzg(bArr2, i8, zzjnVar) : zzjo.zzh(bArr2, i8, zzjnVar);
                                unsafe3.putObject(obj3, j, zzjnVar.zzc);
                                i18 |= i25;
                                i16 = i7;
                                obj4 = obj3;
                                unsafe5 = unsafe3;
                                i14 = -1;
                            }
                            break;
                        case 9:
                            obj3 = obj4;
                            unsafe3 = unsafe5;
                            i9 = iZzk;
                            i7 = i23;
                            if (i20 != 2) {
                                unsafe2 = unsafe3;
                                obj2 = obj3;
                                i6 = i9;
                                i3 = i22 == true ? 1 : 0;
                                unsafe = unsafe2;
                                i5 = i7;
                                i4 = i6;
                                obj = obj2;
                            } else {
                                Object objZzD = this.zzD(obj3, i7);
                                int iZzo = zzjo.zzo(objZzD, this.zzB(i7), bArr2, i9, i2, zzjnVar);
                                this.zzL(obj3, i7, objZzD);
                                i18 |= i25;
                                iZzm = iZzo;
                                i16 = i7;
                                obj4 = obj3;
                                unsafe5 = unsafe3;
                                i14 = -1;
                            }
                            break;
                        case 10:
                            i9 = iZzk;
                            obj3 = obj4;
                            unsafe4 = unsafe5;
                            if (i20 != 2) {
                                unsafe2 = unsafe4;
                                i7 = i23;
                                obj2 = obj3;
                                i6 = i9;
                                i3 = i22 == true ? 1 : 0;
                                unsafe = unsafe2;
                                i5 = i7;
                                i4 = i6;
                                obj = obj2;
                            } else {
                                iZzm = zzjo.zza(bArr2, i9, zzjnVar);
                                unsafe4.putObject(obj3, j, zzjnVar.zzc);
                                i18 |= i25;
                                i15 = i15;
                                obj4 = obj3;
                                unsafe5 = unsafe4;
                                i16 = i23;
                                i14 = -1;
                            }
                            break;
                        case 12:
                            i9 = iZzk;
                            obj3 = obj4;
                            unsafe4 = unsafe5;
                            if (i20 != 0) {
                                unsafe2 = unsafe4;
                                i7 = i23;
                                obj2 = obj3;
                                i6 = i9;
                                i3 = i22 == true ? 1 : 0;
                                unsafe = unsafe2;
                                i5 = i7;
                                i4 = i6;
                                obj = obj2;
                            } else {
                                iZzm = zzjo.zzj(bArr2, i9, zzjnVar);
                                unsafe4.putInt(obj3, j, zzjnVar.zza);
                                i18 |= i25;
                                i15 = i15;
                                obj4 = obj3;
                                unsafe5 = unsafe4;
                                i16 = i23;
                                i14 = -1;
                            }
                            break;
                        case 15:
                            i9 = iZzk;
                            obj3 = obj4;
                            unsafe4 = unsafe5;
                            if (i20 != 0) {
                                unsafe2 = unsafe4;
                                i7 = i23;
                                obj2 = obj3;
                                i6 = i9;
                                i3 = i22 == true ? 1 : 0;
                                unsafe = unsafe2;
                                i5 = i7;
                                i4 = i6;
                                obj = obj2;
                            } else {
                                iZzm = zzjo.zzj(bArr2, i9, zzjnVar);
                                unsafe4.putInt(obj3, j, zzke.zzb(zzjnVar.zza));
                                i18 |= i25;
                                i15 = i15;
                                obj4 = obj3;
                                unsafe5 = unsafe4;
                                i16 = i23;
                                i14 = -1;
                            }
                            break;
                        case 16:
                            if (i20 != 0) {
                                obj2 = obj4;
                                unsafe2 = unsafe5;
                                i6 = iZzk;
                                i7 = i23;
                                i15 = i15;
                                i3 = i22 == true ? 1 : 0;
                                unsafe = unsafe2;
                                i5 = i7;
                                i4 = i6;
                                obj = obj2;
                            } else {
                                int iZzm3 = zzjo.zzm(bArr2, iZzk, zzjnVar);
                                Unsafe unsafe9 = unsafe5;
                                Object obj7 = obj4;
                                unsafe9.putLong(obj7, j, zzke.zzc(zzjnVar.zzb));
                                unsafe4 = unsafe9;
                                obj3 = obj7;
                                i18 |= i25;
                                iZzm = iZzm3;
                                i15 = i15;
                                obj4 = obj3;
                                unsafe5 = unsafe4;
                                i16 = i23;
                                i14 = -1;
                            }
                            break;
                        default:
                            obj2 = obj4;
                            unsafe2 = unsafe5;
                            i6 = iZzk;
                            i7 = i23;
                            i15 = i15;
                            i3 = i22 == true ? 1 : 0;
                            unsafe = unsafe2;
                            i5 = i7;
                            i4 = i6;
                            obj = obj2;
                            break;
                    }
                } else {
                    i15 = i15;
                    Object obj8 = obj4;
                    Unsafe unsafe10 = unsafe5;
                    int i28 = iZzk;
                    if (iZzx != 27) {
                        i13 = i28;
                        if (iZzx <= 49) {
                            i5 = i23;
                            long j2 = i21;
                            i12 = i18;
                            unsafe = unsafe10;
                            i11 = i17;
                            int iZzs = this.zzs(obj8, bArr, i13, i2, i22 == true ? 1 : 0, i15, i20, i5, j2, iZzx, j, zzjnVar);
                            i10 = i22 == true ? 1 : 0;
                            if (iZzs != i13) {
                                obj4 = obj;
                                iZzm = iZzs;
                                i17 = i11;
                                i15 = i15;
                                i16 = i5;
                                i18 = i12;
                                unsafe5 = unsafe;
                                i14 = -1;
                                bArr2 = bArr;
                            } else {
                                i4 = iZzs;
                                i3 = i10;
                                i17 = i11;
                                i18 = i12;
                            }
                        } else {
                            i11 = i17;
                            i12 = i18;
                            unsafe = unsafe10;
                            i10 = i22 == true ? 1 : 0;
                            if (iZzx == 50) {
                                i5 = i23;
                                if (i20 == 2) {
                                    int iZzq = zzq(obj, bArr, i13, i2, i5, j, zzjnVar);
                                    if (iZzq != i13) {
                                        this = this;
                                        obj4 = obj;
                                        bArr2 = bArr;
                                        i2 = i2;
                                        zzjnVar = zzjnVar;
                                        iZzm = iZzq;
                                        i17 = i11;
                                        i15 = i15;
                                        i16 = i5;
                                        i18 = i12;
                                        unsafe5 = unsafe;
                                        i14 = -1;
                                    } else {
                                        i4 = iZzq;
                                    }
                                }
                                i3 = i10;
                            } else {
                                i5 = i23;
                                i3 = i10 == true ? 1 : 0;
                                int iZzr = zzr(obj, bArr, i13, i2, i3 == true ? 1 : 0, i15, i20, i21, iZzx, j, i5, zzjnVar);
                                obj = obj;
                                if (iZzr != i13) {
                                    iZzm = iZzr;
                                    obj4 = obj;
                                    i17 = i11;
                                    i15 = i15;
                                    i16 = i5;
                                    i18 = i12;
                                    unsafe5 = unsafe;
                                    i14 = -1;
                                    bArr2 = bArr;
                                } else {
                                    i4 = iZzr;
                                }
                            }
                            i17 = i11;
                            i18 = i12;
                        }
                    } else if (i20 == 2) {
                        zzli zzliVarZzd = (zzli) unsafe10.getObject(obj8, j);
                        if (!zzliVarZzd.zzc()) {
                            int size = zzliVarZzd.size();
                            zzliVarZzd = zzliVarZzd.zzd(size == 0 ? 10 : size + size);
                            unsafe10.putObject(obj8, j, zzliVarZzd);
                        }
                        zzmt zzmtVarZzB = this.zzB(i23);
                        i23 = i23;
                        byte[] bArr3 = bArr2;
                        bArr2 = bArr;
                        i2 = i2;
                        zzjnVar = zzjnVar;
                        iZzm = zzjo.zze(zzmtVarZzB, i22 == true ? 1 : 0, bArr3, i28, i2, zzliVarZzd, zzjnVar);
                        unsafe5 = unsafe10;
                        obj4 = obj8;
                        i15 = i15;
                        i16 = i23;
                        i14 = -1;
                    } else {
                        i10 = i22 == true ? 1 : 0;
                        unsafe = unsafe10;
                        i5 = i23;
                        i11 = i17;
                        i12 = i18;
                        i13 = i28;
                    }
                    i4 = i13;
                    i3 = i10;
                    i17 = i11;
                    i18 = i12;
                }
            }
            int iZzi = zzjo.zzi(i3 == true ? 1 : 0, bArr, i4, i2, zzd(obj), zzjnVar);
            bArr2 = bArr;
            zzjnVar = zzjnVar;
            i2 = i2;
            obj4 = obj;
            i15 = i15;
            i16 = i5;
            unsafe5 = unsafe;
            i14 = -1;
            iZzm = iZzi;
            this = this;
        }
        Object obj9 = obj4;
        Unsafe unsafe11 = unsafe5;
        int i29 = i2;
        int i30 = i17;
        int i31 = i18;
        if (i30 != 1048575) {
            unsafe11.putInt(obj9, i30, i31);
        }
        if (iZzm != i29) {
            throw zzll.zze();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzmt
    public final void zzi(Object obj, zzoc zzocVar) throws IOException {
        int i;
        int i2 = 1048575;
        if (this.zzi) {
            if (this.zzh) {
                this.zzo.zza(obj);
                throw null;
            }
            int length = this.zzc.length;
            for (int i3 = 0; i3 < length; i3 += 3) {
                int iZzy = zzy(i3);
                int i4 = this.zzc[i3];
                switch (zzx(iZzy)) {
                    case 0:
                        if (zzP(obj, i3)) {
                            zzocVar.zzf(i4, zznu.zza(obj, iZzy & 1048575));
                        }
                        break;
                    case 1:
                        if (zzP(obj, i3)) {
                            zzocVar.zzo(i4, zznu.zzb(obj, iZzy & 1048575));
                        }
                        break;
                    case 2:
                        if (zzP(obj, i3)) {
                            zzocVar.zzt(i4, zznu.zzd(obj, iZzy & 1048575));
                        }
                        break;
                    case 3:
                        if (zzP(obj, i3)) {
                            zzocVar.zzJ(i4, zznu.zzd(obj, iZzy & 1048575));
                        }
                        break;
                    case 4:
                        if (zzP(obj, i3)) {
                            zzocVar.zzr(i4, zznu.zzc(obj, iZzy & 1048575));
                        }
                        break;
                    case 5:
                        if (zzP(obj, i3)) {
                            zzocVar.zzm(i4, zznu.zzd(obj, iZzy & 1048575));
                        }
                        break;
                    case 6:
                        if (zzP(obj, i3)) {
                            zzocVar.zzk(i4, zznu.zzc(obj, iZzy & 1048575));
                        }
                        break;
                    case 7:
                        if (zzP(obj, i3)) {
                            zzocVar.zzb(i4, zznu.zzw(obj, iZzy & 1048575));
                        }
                        break;
                    case 8:
                        if (zzP(obj, i3)) {
                            zzV(i4, zznu.zzf(obj, iZzy & 1048575), zzocVar);
                        }
                        break;
                    case 9:
                        if (zzP(obj, i3)) {
                            zzocVar.zzv(i4, zznu.zzf(obj, iZzy & 1048575), zzB(i3));
                        }
                        break;
                    case 10:
                        if (zzP(obj, i3)) {
                            zzocVar.zzd(i4, (zzka) zznu.zzf(obj, iZzy & 1048575));
                        }
                        break;
                    case 11:
                        if (zzP(obj, i3)) {
                            zzocVar.zzH(i4, zznu.zzc(obj, iZzy & 1048575));
                        }
                        break;
                    case 12:
                        if (zzP(obj, i3)) {
                            zzocVar.zzi(i4, zznu.zzc(obj, iZzy & 1048575));
                        }
                        break;
                    case 13:
                        if (zzP(obj, i3)) {
                            zzocVar.zzw(i4, zznu.zzc(obj, iZzy & 1048575));
                        }
                        break;
                    case 14:
                        if (zzP(obj, i3)) {
                            zzocVar.zzy(i4, zznu.zzd(obj, iZzy & 1048575));
                        }
                        break;
                    case 15:
                        if (zzP(obj, i3)) {
                            zzocVar.zzA(i4, zznu.zzc(obj, iZzy & 1048575));
                        }
                        break;
                    case 16:
                        if (zzP(obj, i3)) {
                            zzocVar.zzC(i4, zznu.zzd(obj, iZzy & 1048575));
                        }
                        break;
                    case 17:
                        if (zzP(obj, i3)) {
                            zzocVar.zzq(i4, zznu.zzf(obj, iZzy & 1048575), zzB(i3));
                        }
                        break;
                    case 18:
                        zzmv.zzF(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, false);
                        break;
                    case 19:
                        zzmv.zzJ(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, false);
                        break;
                    case 20:
                        zzmv.zzM(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, false);
                        break;
                    case 21:
                        zzmv.zzU(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, false);
                        break;
                    case 22:
                        zzmv.zzL(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, false);
                        break;
                    case 23:
                        zzmv.zzI(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, false);
                        break;
                    case 24:
                        zzmv.zzH(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, false);
                        break;
                    case 25:
                        zzmv.zzD(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, false);
                        break;
                    case 26:
                        zzmv.zzS(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar);
                        break;
                    case 27:
                        zzmv.zzN(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, zzB(i3));
                        break;
                    case 28:
                        zzmv.zzE(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar);
                        break;
                    case 29:
                        zzmv.zzT(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, false);
                        break;
                    case 30:
                        zzmv.zzG(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, false);
                        break;
                    case 31:
                        zzmv.zzO(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, false);
                        break;
                    case 32:
                        zzmv.zzP(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, false);
                        break;
                    case ErrorCodes.DECODE_DEFAULT_REMOTE_ERROR /* 33 */:
                        zzmv.zzQ(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, false);
                        break;
                    case 34:
                        zzmv.zzR(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, false);
                        break;
                    case ErrorCodes.TOO_MANY_MATCHING_METHODS_FOR_GETTING_INSTANCE /* 35 */:
                        zzmv.zzF(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, true);
                        break;
                    case ErrorCodes.GETTING_INSTANCE_RETURN_TYPE_ERROR /* 36 */:
                        zzmv.zzJ(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, true);
                        break;
                    case ErrorCodes.GETTING_INSTANCE_METHOD_NOT_FOUND /* 37 */:
                        zzmv.zzM(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, true);
                        break;
                    case ErrorCodes.METHOD_GET_INSTANCE_NOT_STATIC /* 38 */:
                        zzmv.zzU(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, true);
                        break;
                    case ErrorCodes.ILLEGAL_PARAMETER_VALUE /* 39 */:
                        zzmv.zzL(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, true);
                        break;
                    case ErrorCodes.DEFAULT_CALL_METHOD_PARAM_NULL /* 40 */:
                        zzmv.zzI(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, true);
                        break;
                    case ErrorCodes.DEFAULT_CALL_METHOD_ERROR /* 41 */:
                        zzmv.zzH(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, true);
                        break;
                    case 42:
                        zzmv.zzD(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, true);
                        break;
                    case 43:
                        zzmv.zzT(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, true);
                        break;
                    case 44:
                        zzmv.zzG(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, true);
                        break;
                    case 45:
                        zzmv.zzO(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, true);
                        break;
                    case 46:
                        zzmv.zzP(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, true);
                        break;
                    case 47:
                        zzmv.zzQ(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, true);
                        break;
                    case 48:
                        zzmv.zzR(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, true);
                        break;
                    case 49:
                        zzmv.zzK(i4, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, zzB(i3));
                        break;
                    case 50:
                        zzN(zzocVar, i4, zznu.zzf(obj, iZzy & 1048575), i3);
                        break;
                    case 51:
                        if (zzT(obj, i4, i3)) {
                            zzocVar.zzf(i4, zzm(obj, iZzy & 1048575));
                        }
                        break;
                    case 52:
                        if (zzT(obj, i4, i3)) {
                            zzocVar.zzo(i4, zzn(obj, iZzy & 1048575));
                        }
                        break;
                    case 53:
                        if (zzT(obj, i4, i3)) {
                            zzocVar.zzt(i4, zzz(obj, iZzy & 1048575));
                        }
                        break;
                    case 54:
                        if (zzT(obj, i4, i3)) {
                            zzocVar.zzJ(i4, zzz(obj, iZzy & 1048575));
                        }
                        break;
                    case 55:
                        if (zzT(obj, i4, i3)) {
                            zzocVar.zzr(i4, zzp(obj, iZzy & 1048575));
                        }
                        break;
                    case 56:
                        if (zzT(obj, i4, i3)) {
                            zzocVar.zzm(i4, zzz(obj, iZzy & 1048575));
                        }
                        break;
                    case 57:
                        if (zzT(obj, i4, i3)) {
                            zzocVar.zzk(i4, zzp(obj, iZzy & 1048575));
                        }
                        break;
                    case 58:
                        if (zzT(obj, i4, i3)) {
                            zzocVar.zzb(i4, zzU(obj, iZzy & 1048575));
                        }
                        break;
                    case 59:
                        if (zzT(obj, i4, i3)) {
                            zzV(i4, zznu.zzf(obj, iZzy & 1048575), zzocVar);
                        }
                        break;
                    case 60:
                        if (zzT(obj, i4, i3)) {
                            zzocVar.zzv(i4, zznu.zzf(obj, iZzy & 1048575), zzB(i3));
                        }
                        break;
                    case 61:
                        if (zzT(obj, i4, i3)) {
                            zzocVar.zzd(i4, (zzka) zznu.zzf(obj, iZzy & 1048575));
                        }
                        break;
                    case 62:
                        if (zzT(obj, i4, i3)) {
                            zzocVar.zzH(i4, zzp(obj, iZzy & 1048575));
                        }
                        break;
                    case 63:
                        if (zzT(obj, i4, i3)) {
                            zzocVar.zzi(i4, zzp(obj, iZzy & 1048575));
                        }
                        break;
                    case Message.FLAG_BIZ_RET /* 64 */:
                        if (zzT(obj, i4, i3)) {
                            zzocVar.zzw(i4, zzp(obj, iZzy & 1048575));
                        }
                        break;
                    case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                        if (zzT(obj, i4, i3)) {
                            zzocVar.zzy(i4, zzz(obj, iZzy & 1048575));
                        }
                        break;
                    case 66:
                        if (zzT(obj, i4, i3)) {
                            zzocVar.zzA(i4, zzp(obj, iZzy & 1048575));
                        }
                        break;
                    case 67:
                        if (zzT(obj, i4, i3)) {
                            zzocVar.zzC(i4, zzz(obj, iZzy & 1048575));
                        }
                        break;
                    case 68:
                        if (zzT(obj, i4, i3)) {
                            zzocVar.zzq(i4, zznu.zzf(obj, iZzy & 1048575), zzB(i3));
                        }
                        break;
                }
            }
            zznk zznkVar = this.zzn;
            zznkVar.zzi(zznkVar.zzd(obj), zzocVar);
            return;
        }
        if (this.zzh) {
            this.zzo.zza(obj);
            throw null;
        }
        int length2 = this.zzc.length;
        Unsafe unsafe = zzb;
        int i5 = 0;
        int i6 = 1048575;
        int i7 = 0;
        while (i5 < length2) {
            int iZzy2 = zzy(i5);
            int[] iArr = this.zzc;
            int i8 = iArr[i5];
            int iZzx = zzx(iZzy2);
            if (iZzx <= 17) {
                int i9 = iArr[i5 + 2];
                int i10 = i9 & i2;
                if (i10 != i6) {
                    i7 = unsafe.getInt(obj, i10);
                    i6 = i10;
                }
                i = 1 << (i9 >>> 20);
            } else {
                i = 0;
            }
            long j = iZzy2 & i2;
            switch (iZzx) {
                case 0:
                    if ((i7 & i) != 0) {
                        zzocVar.zzf(i8, zznu.zza(obj, j));
                        continue;
                    }
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case 1:
                    if ((i7 & i) != 0) {
                        zzocVar.zzo(i8, zznu.zzb(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case 2:
                    if ((i7 & i) != 0) {
                        zzocVar.zzt(i8, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case 3:
                    if ((i7 & i) != 0) {
                        zzocVar.zzJ(i8, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case 4:
                    if ((i7 & i) != 0) {
                        zzocVar.zzr(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case 5:
                    if ((i7 & i) != 0) {
                        zzocVar.zzm(i8, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case 6:
                    if ((i7 & i) != 0) {
                        zzocVar.zzk(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case 7:
                    if ((i7 & i) != 0) {
                        zzocVar.zzb(i8, zznu.zzw(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case 8:
                    if ((i7 & i) != 0) {
                        zzV(i8, unsafe.getObject(obj, j), zzocVar);
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case 9:
                    if ((i7 & i) != 0) {
                        zzocVar.zzv(i8, unsafe.getObject(obj, j), zzB(i5));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case 10:
                    if ((i7 & i) != 0) {
                        zzocVar.zzd(i8, (zzka) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case 11:
                    if ((i7 & i) != 0) {
                        zzocVar.zzH(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case 12:
                    if ((i7 & i) != 0) {
                        zzocVar.zzi(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case 13:
                    if ((i7 & i) != 0) {
                        zzocVar.zzw(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case 14:
                    if ((i7 & i) != 0) {
                        zzocVar.zzy(i8, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case 15:
                    if ((i7 & i) != 0) {
                        zzocVar.zzA(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case 16:
                    if ((i7 & i) != 0) {
                        zzocVar.zzC(i8, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case 17:
                    if ((i7 & i) != 0) {
                        zzocVar.zzq(i8, unsafe.getObject(obj, j), zzB(i5));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case 18:
                    zzmv.zzF(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, false);
                    continue;
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case 19:
                    zzmv.zzJ(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, false);
                    continue;
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case 20:
                    zzmv.zzM(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, false);
                    continue;
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case 21:
                    zzmv.zzU(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, false);
                    continue;
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case 22:
                    zzmv.zzL(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, false);
                    continue;
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case 23:
                    zzmv.zzI(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, false);
                    continue;
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case 24:
                    zzmv.zzH(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, false);
                    continue;
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case 25:
                    zzmv.zzD(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, false);
                    continue;
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case 26:
                    zzmv.zzS(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar);
                    break;
                case 27:
                    zzmv.zzN(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, zzB(i5));
                    break;
                case 28:
                    zzmv.zzE(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar);
                    break;
                case 29:
                    zzmv.zzT(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, false);
                    break;
                case 30:
                    zzmv.zzG(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, false);
                    continue;
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case 31:
                    zzmv.zzO(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, false);
                    continue;
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case 32:
                    zzmv.zzP(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, false);
                    continue;
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case ErrorCodes.DECODE_DEFAULT_REMOTE_ERROR /* 33 */:
                    zzmv.zzQ(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, false);
                    continue;
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case 34:
                    zzmv.zzR(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, false);
                    continue;
                    i5 += 3;
                    i2 = 1048575;
                    break;
                case ErrorCodes.TOO_MANY_MATCHING_METHODS_FOR_GETTING_INSTANCE /* 35 */:
                    zzmv.zzF(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, true);
                    break;
                case ErrorCodes.GETTING_INSTANCE_RETURN_TYPE_ERROR /* 36 */:
                    zzmv.zzJ(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, true);
                    break;
                case ErrorCodes.GETTING_INSTANCE_METHOD_NOT_FOUND /* 37 */:
                    zzmv.zzM(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, true);
                    break;
                case ErrorCodes.METHOD_GET_INSTANCE_NOT_STATIC /* 38 */:
                    zzmv.zzU(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, true);
                    break;
                case ErrorCodes.ILLEGAL_PARAMETER_VALUE /* 39 */:
                    zzmv.zzL(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, true);
                    break;
                case ErrorCodes.DEFAULT_CALL_METHOD_PARAM_NULL /* 40 */:
                    zzmv.zzI(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, true);
                    break;
                case ErrorCodes.DEFAULT_CALL_METHOD_ERROR /* 41 */:
                    zzmv.zzH(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, true);
                    break;
                case 42:
                    zzmv.zzD(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, true);
                    break;
                case 43:
                    zzmv.zzT(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, true);
                    break;
                case 44:
                    zzmv.zzG(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, true);
                    break;
                case 45:
                    zzmv.zzO(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, true);
                    break;
                case 46:
                    zzmv.zzP(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, true);
                    break;
                case 47:
                    zzmv.zzQ(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, true);
                    break;
                case 48:
                    zzmv.zzR(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, true);
                    break;
                case 49:
                    zzmv.zzK(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, zzB(i5));
                    break;
                case 50:
                    zzN(zzocVar, i8, unsafe.getObject(obj, j), i5);
                    break;
                case 51:
                    if (zzT(obj, i8, i5)) {
                        zzocVar.zzf(i8, zzm(obj, j));
                    }
                    break;
                case 52:
                    if (zzT(obj, i8, i5)) {
                        zzocVar.zzo(i8, zzn(obj, j));
                    }
                    break;
                case 53:
                    if (zzT(obj, i8, i5)) {
                        zzocVar.zzt(i8, zzz(obj, j));
                    }
                    break;
                case 54:
                    if (zzT(obj, i8, i5)) {
                        zzocVar.zzJ(i8, zzz(obj, j));
                    }
                    break;
                case 55:
                    if (zzT(obj, i8, i5)) {
                        zzocVar.zzr(i8, zzp(obj, j));
                    }
                    break;
                case 56:
                    if (zzT(obj, i8, i5)) {
                        zzocVar.zzm(i8, zzz(obj, j));
                    }
                    break;
                case 57:
                    if (zzT(obj, i8, i5)) {
                        zzocVar.zzk(i8, zzp(obj, j));
                    }
                    break;
                case 58:
                    if (zzT(obj, i8, i5)) {
                        zzocVar.zzb(i8, zzU(obj, j));
                    }
                    break;
                case 59:
                    if (zzT(obj, i8, i5)) {
                        zzV(i8, unsafe.getObject(obj, j), zzocVar);
                    }
                    break;
                case 60:
                    if (zzT(obj, i8, i5)) {
                        zzocVar.zzv(i8, unsafe.getObject(obj, j), zzB(i5));
                    }
                    break;
                case 61:
                    if (zzT(obj, i8, i5)) {
                        zzocVar.zzd(i8, (zzka) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (zzT(obj, i8, i5)) {
                        zzocVar.zzH(i8, zzp(obj, j));
                    }
                    break;
                case 63:
                    if (zzT(obj, i8, i5)) {
                        zzocVar.zzi(i8, zzp(obj, j));
                    }
                    break;
                case Message.FLAG_BIZ_RET /* 64 */:
                    if (zzT(obj, i8, i5)) {
                        zzocVar.zzw(i8, zzp(obj, j));
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzT(obj, i8, i5)) {
                        zzocVar.zzy(i8, zzz(obj, j));
                    }
                    break;
                case 66:
                    if (zzT(obj, i8, i5)) {
                        zzocVar.zzA(i8, zzp(obj, j));
                    }
                    break;
                case 67:
                    if (zzT(obj, i8, i5)) {
                        zzocVar.zzC(i8, zzz(obj, j));
                    }
                    break;
                case 68:
                    if (zzT(obj, i8, i5)) {
                        zzocVar.zzq(i8, unsafe.getObject(obj, j), zzB(i5));
                    }
                    break;
            }
            i5 += 3;
            i2 = 1048575;
        }
        zznk zznkVar2 = this.zzn;
        zznkVar2.zzi(zznkVar2.zzd(obj), zzocVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzmt
    public final boolean zzj(Object obj, Object obj2) {
        boolean zZzV;
        int length = this.zzc.length;
        for (int i = 0; i < length; i += 3) {
            int iZzy = zzy(i);
            long j = iZzy & 1048575;
            switch (zzx(iZzy)) {
                case 0:
                    if (!zzO(obj, obj2, i) || Double.doubleToLongBits(zznu.zza(obj, j)) != Double.doubleToLongBits(zznu.zza(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzO(obj, obj2, i) || Float.floatToIntBits(zznu.zzb(obj, j)) != Float.floatToIntBits(zznu.zzb(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzO(obj, obj2, i) || zznu.zzd(obj, j) != zznu.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzO(obj, obj2, i) || zznu.zzd(obj, j) != zznu.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzO(obj, obj2, i) || zznu.zzc(obj, j) != zznu.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzO(obj, obj2, i) || zznu.zzd(obj, j) != zznu.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzO(obj, obj2, i) || zznu.zzc(obj, j) != zznu.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzO(obj, obj2, i) || zznu.zzw(obj, j) != zznu.zzw(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzO(obj, obj2, i) || !zzmv.zzV(zznu.zzf(obj, j), zznu.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzO(obj, obj2, i) || !zzmv.zzV(zznu.zzf(obj, j), zznu.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzO(obj, obj2, i) || !zzmv.zzV(zznu.zzf(obj, j), zznu.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzO(obj, obj2, i) || zznu.zzc(obj, j) != zznu.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzO(obj, obj2, i) || zznu.zzc(obj, j) != zznu.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzO(obj, obj2, i) || zznu.zzc(obj, j) != zznu.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzO(obj, obj2, i) || zznu.zzd(obj, j) != zznu.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzO(obj, obj2, i) || zznu.zzc(obj, j) != zznu.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzO(obj, obj2, i) || zznu.zzd(obj, j) != zznu.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzO(obj, obj2, i) || !zzmv.zzV(zznu.zzf(obj, j), zznu.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case ErrorCodes.DECODE_DEFAULT_REMOTE_ERROR /* 33 */:
                case 34:
                case ErrorCodes.TOO_MANY_MATCHING_METHODS_FOR_GETTING_INSTANCE /* 35 */:
                case ErrorCodes.GETTING_INSTANCE_RETURN_TYPE_ERROR /* 36 */:
                case ErrorCodes.GETTING_INSTANCE_METHOD_NOT_FOUND /* 37 */:
                case ErrorCodes.METHOD_GET_INSTANCE_NOT_STATIC /* 38 */:
                case ErrorCodes.ILLEGAL_PARAMETER_VALUE /* 39 */:
                case ErrorCodes.DEFAULT_CALL_METHOD_PARAM_NULL /* 40 */:
                case ErrorCodes.DEFAULT_CALL_METHOD_ERROR /* 41 */:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zZzV = zzmv.zzV(zznu.zzf(obj, j), zznu.zzf(obj2, j));
                    break;
                case 50:
                    zZzV = zzmv.zzV(zznu.zzf(obj, j), zznu.zzf(obj2, j));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case Message.FLAG_BIZ_RET /* 64 */:
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                case 66:
                case 67:
                case 68:
                    long jZzv = zzv(i) & 1048575;
                    if (zznu.zzc(obj, jZzv) != zznu.zzc(obj2, jZzv) || !zzmv.zzV(zznu.zzf(obj, j), zznu.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZzV) {
                return false;
            }
        }
        if (!this.zzn.zzd(obj).equals(this.zzn.zzd(obj2))) {
            return false;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzo.zza(obj);
        this.zzo.zza(obj2);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0093  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b8 A[LOOP:1: B:46:0x00a7->B:51:0x00b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00cd A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.zzmt
    public final boolean zzk(Object obj) {
        int i;
        int i2;
        int i3;
        List list;
        zzmt zzmtVarZzB;
        int i4;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i7 < this.zzk) {
            int i8 = this.zzj[i7];
            int i9 = this.zzc[i8];
            int iZzy = zzy(i8);
            int i10 = this.zzc[i8 + 2];
            int i11 = i10 & 1048575;
            int i12 = 1 << (i10 >>> 20);
            if (i11 != i5) {
                if (i11 != 1048575) {
                    i6 = zzb.getInt(obj, i11);
                }
                i = i6;
                i5 = i11;
            } else {
                i = i6;
            }
            if ((268435456 & iZzy) != 0) {
                i2 = i8;
                i3 = i5;
                if (!zzQ(obj, i2, i3, i, i12)) {
                    return false;
                }
            } else {
                i2 = i8;
                i3 = i5;
            }
            int iZzx = zzx(iZzy);
            if (iZzx == 9 || iZzx == 17) {
                if (zzQ(obj, i2, i3, i, i12) && !zzR(obj, iZzy, zzB(i2))) {
                    return false;
                }
            } else if (iZzx == 27) {
                list = (List) zznu.zzf(obj, iZzy & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzmtVarZzB = zzB(i2);
                    for (i4 = 0; i4 < list.size(); i4++) {
                        if (!zzmtVarZzB.zzk(list.get(i4))) {
                            return false;
                        }
                    }
                }
            } else if (iZzx == 60 || iZzx == 68) {
                if (zzT(obj, i9, i2) && !zzR(obj, iZzy, zzB(i2))) {
                    return false;
                }
            } else if (iZzx == 49) {
                list = (List) zznu.zzf(obj, iZzy & 1048575);
                if (list.isEmpty()) {
                    zzmtVarZzB = zzB(i2);
                    while (i4 < list.size()) {
                        if (!zzmtVarZzB.zzk(list.get(i4))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzx == 50 && !((zzmc) zznu.zzf(obj, iZzy & 1048575)).isEmpty()) {
                throw null;
            }
            i7++;
            i5 = i3;
            i6 = i;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzo.zza(obj);
        throw null;
    }
}
