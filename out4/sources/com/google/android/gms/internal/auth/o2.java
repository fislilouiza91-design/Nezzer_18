package com.google.android.gms.internal.auth;

import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.taobao.accs.data.Message;
import com.taobao.alivfssdk.cache.IAVFSCache;
import com.taobao.aranger.exception.ErrorCodes;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o2<T> implements w2<T> {
    public static final int[] k = new int[0];
    public static final Unsafe l = s3.e();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final y3 e;
    public final int[] f;
    public final int g;
    public final int h;
    public final b2 i;
    public final i3 j;

    public o2(int[] iArr, Object[] objArr, int i, int i2, y3 y3Var, int[] iArr2, int i3, int i4, b2 b2Var, i3 i3Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = iArr2;
        this.g = i3;
        this.h = i4;
        this.i = b2Var;
        this.j = i3Var;
        this.e = y3Var;
    }

    public static boolean k(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof s1) {
            return ((s1) obj).g();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0246  */
    /* JADX WARN: Code duplicated, block: B:126:0x024b  */
    /* JADX WARN: Code duplicated, block: B:129:0x0263  */
    /* JADX WARN: Code duplicated, block: B:130:0x0266  */
    /* JADX WARN: Code duplicated, block: B:167:0x0323  */
    /* JADX WARN: Code duplicated, block: B:182:0x0375  */
    /* JADX WARN: Code duplicated, block: B:185:0x0382  */
    public static o2 n(j2 j2Var, b2 b2Var, i3 i3Var) {
        int i;
        int iCharAt;
        int i2;
        int[] iArr;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        char cCharAt;
        int i9;
        char cCharAt2;
        int i10;
        char cCharAt3;
        int i11;
        char cCharAt4;
        int i12;
        char cCharAt5;
        int i13;
        char cCharAt6;
        int i14;
        char cCharAt7;
        int i15;
        char cCharAt8;
        int i16;
        int i17;
        Object[] objArr;
        int i18;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i19;
        int i20;
        int i21;
        int i22;
        Field fieldW;
        int i23;
        char cCharAt9;
        int i24;
        int i25;
        int i26;
        Object obj;
        Field fieldW2;
        int i27;
        Object obj2;
        Field fieldW3;
        int i28;
        char cCharAt10;
        int i29;
        char cCharAt11;
        int i30;
        char cCharAt12;
        int i31;
        char cCharAt13;
        if (!(j2Var instanceof v2)) {
            throw null;
        }
        v2 v2Var = (v2) j2Var;
        String str = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a";
        char c = 55296;
        if ("\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(0) >= 55296) {
            int i32 = 1;
            while (true) {
                i = i32 + 1;
                if ("\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i32) < 55296) {
                    break;
                }
                i32 = i;
            }
        } else {
            i = 1;
        }
        int i33 = i + 1;
        int iCharAt2 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i);
        if (iCharAt2 >= 55296) {
            int i34 = iCharAt2 & 8191;
            int i35 = 13;
            while (true) {
                i31 = i33 + 1;
                cCharAt13 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i33);
                if (cCharAt13 < 55296) {
                    break;
                }
                i34 |= (cCharAt13 & 8191) << i35;
                i35 += 13;
                i33 = i31;
            }
            iCharAt2 = i34 | (cCharAt13 << i35);
            i33 = i31;
        }
        if (iCharAt2 == 0) {
            iArr = k;
            i2 = 0;
            i4 = 0;
            i6 = 0;
            iCharAt = 0;
            i3 = 0;
            i5 = 0;
            i7 = 0;
        } else {
            int i36 = i33 + 1;
            int iCharAt3 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i33);
            if (iCharAt3 >= 55296) {
                int i37 = iCharAt3 & 8191;
                int i38 = 13;
                while (true) {
                    i15 = i36 + 1;
                    cCharAt8 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i36);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i37 |= (cCharAt8 & 8191) << i38;
                    i38 += 13;
                    i36 = i15;
                }
                iCharAt3 = i37 | (cCharAt8 << i38);
                i36 = i15;
            }
            int i39 = i36 + 1;
            int iCharAt4 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i36);
            if (iCharAt4 >= 55296) {
                int i40 = iCharAt4 & 8191;
                int i41 = 13;
                while (true) {
                    i14 = i39 + 1;
                    cCharAt7 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i39);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt7 & 8191) << i41;
                    i41 += 13;
                    i39 = i14;
                }
                iCharAt4 = i40 | (cCharAt7 << i41);
                i39 = i14;
            }
            int i42 = i39 + 1;
            int iCharAt5 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i39);
            if (iCharAt5 >= 55296) {
                int i43 = iCharAt5 & 8191;
                int i44 = 13;
                while (true) {
                    i13 = i42 + 1;
                    cCharAt6 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i42);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt6 & 8191) << i44;
                    i44 += 13;
                    i42 = i13;
                }
                iCharAt5 = i43 | (cCharAt6 << i44);
                i42 = i13;
            }
            int i45 = i42 + 1;
            int iCharAt6 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i42);
            if (iCharAt6 >= 55296) {
                int i46 = iCharAt6 & 8191;
                int i47 = 13;
                while (true) {
                    i12 = i45 + 1;
                    cCharAt5 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i45);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt5 & 8191) << i47;
                    i47 += 13;
                    i45 = i12;
                }
                iCharAt6 = i46 | (cCharAt5 << i47);
                i45 = i12;
            }
            int i48 = i45 + 1;
            iCharAt = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i45);
            if (iCharAt >= 55296) {
                int i49 = iCharAt & 8191;
                int i50 = 13;
                while (true) {
                    i11 = i48 + 1;
                    cCharAt4 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i48);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt4 & 8191) << i50;
                    i50 += 13;
                    i48 = i11;
                }
                iCharAt = i49 | (cCharAt4 << i50);
                i48 = i11;
            }
            int i51 = i48 + 1;
            int iCharAt7 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i48);
            if (iCharAt7 >= 55296) {
                int i52 = iCharAt7 & 8191;
                int i53 = 13;
                while (true) {
                    i10 = i51 + 1;
                    cCharAt3 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i51);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt3 & 8191) << i53;
                    i53 += 13;
                    i51 = i10;
                }
                iCharAt7 = i52 | (cCharAt3 << i53);
                i51 = i10;
            }
            int i54 = i51 + 1;
            int iCharAt8 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i51);
            if (iCharAt8 >= 55296) {
                int i55 = iCharAt8 & 8191;
                int i56 = 13;
                while (true) {
                    i9 = i54 + 1;
                    cCharAt2 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i54);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt2 & 8191) << i56;
                    i56 += 13;
                    i54 = i9;
                }
                iCharAt8 = i55 | (cCharAt2 << i56);
                i54 = i9;
            }
            int i57 = i54 + 1;
            int iCharAt9 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i54);
            if (iCharAt9 >= 55296) {
                int i58 = iCharAt9 & 8191;
                int i59 = 13;
                while (true) {
                    i8 = i57 + 1;
                    cCharAt = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i57);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i58 |= (cCharAt & 8191) << i59;
                    i59 += 13;
                    i57 = i8;
                }
                iCharAt9 = i58 | (cCharAt << i59);
                i57 = i8;
            }
            int i60 = iCharAt9 + iCharAt7 + iCharAt8;
            int i61 = iCharAt3 + iCharAt3 + iCharAt4;
            i2 = iCharAt3;
            i33 = i57;
            iArr = new int[i60];
            int i62 = iCharAt7;
            i3 = iCharAt5;
            i4 = i62;
            i5 = iCharAt6;
            i6 = i61;
            i7 = iCharAt9;
        }
        Unsafe unsafe = l;
        Class<?> cls = v2Var.a.getClass();
        int i63 = i7 + i4;
        int i64 = iCharAt + iCharAt;
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[i64];
        int i65 = i7;
        int i66 = i63;
        int i67 = 0;
        int i68 = 0;
        while (i33 < 12) {
            int i69 = i33 + 1;
            int iCharAt10 = str.charAt(i33);
            if (iCharAt10 >= c) {
                int i70 = iCharAt10 & 8191;
                int i72 = i69;
                int i73 = 13;
                while (true) {
                    i30 = i72 + 1;
                    cCharAt12 = str.charAt(i72);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i70 |= (cCharAt12 & 8191) << i73;
                    i73 += 13;
                    i72 = i30;
                }
                iCharAt10 = i70 | (cCharAt12 << i73);
                i16 = i30;
            } else {
                i16 = i69;
            }
            int i74 = i16 + 1;
            int iCharAt11 = str.charAt(i16);
            if (iCharAt11 >= c) {
                int i75 = iCharAt11 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i29 = i76 + 1;
                    cCharAt11 = str.charAt(i76);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i75 |= (cCharAt11 & 8191) << i77;
                    i77 += 13;
                    i76 = i29;
                }
                iCharAt11 = i75 | (cCharAt11 << i77);
                i17 = i29;
            } else {
                i17 = i74;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i67] = i68;
                i67++;
            }
            int i78 = iCharAt11 & 255;
            int i79 = iCharAt10;
            Object[] objArr3 = v2Var.b;
            int i80 = i2;
            if (i78 >= 51) {
                int i81 = i17 + 1;
                int iCharAt12 = str.charAt(i17);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i82 = iCharAt12 & 8191;
                    int i83 = 13;
                    while (true) {
                        i28 = i81 + 1;
                        cCharAt10 = str.charAt(i81);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i82 |= (cCharAt10 & 8191) << i83;
                        i83 += 13;
                        i81 = i28;
                        c2 = 55296;
                    }
                    iCharAt12 = i82 | (cCharAt10 << i83);
                    i81 = i28;
                }
                int i84 = i78 - 51;
                int i85 = i81;
                if (i84 == 9 || i84 == 17) {
                    int i86 = i68 / 3;
                    i25 = i6 + 1;
                    objArr2[i86 + i86 + 1] = objArr3[i6];
                } else {
                    if (i84 == 12 && (v2Var.zzc() == 1 || (iCharAt11 & Message.FLAG_RET) != 0)) {
                        int i87 = i68 / 3;
                        i25 = i6 + 1;
                        objArr2[i87 + i87 + 1] = objArr3[i6];
                    }
                    i26 = iCharAt12 + iCharAt12;
                    obj = objArr3[i26];
                    if (obj instanceof Field) {
                        fieldW2 = (Field) obj;
                    } else {
                        fieldW2 = w(cls, (String) obj);
                        objArr3[i26] = fieldW2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldW2);
                    i27 = i26 + 1;
                    obj2 = objArr3[i27];
                    if (obj2 instanceof Field) {
                        fieldW3 = (Field) obj2;
                    } else {
                        fieldW3 = w(cls, (String) obj2);
                        objArr3[i27] = fieldW3;
                    }
                    str = str;
                    cls = cls;
                    i21 = i6;
                    i20 = 0;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldW3);
                    i22 = iObjectFieldOffset3;
                    objArr = objArr2;
                    i19 = i85;
                }
                i6 = i25;
                i26 = iCharAt12 + iCharAt12;
                obj = objArr3[i26];
                if (obj instanceof Field) {
                    fieldW2 = (Field) obj;
                } else {
                    fieldW2 = w(cls, (String) obj);
                    objArr3[i26] = fieldW2;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldW2);
                i27 = i26 + 1;
                obj2 = objArr3[i27];
                if (obj2 instanceof Field) {
                    fieldW3 = (Field) obj2;
                } else {
                    fieldW3 = w(cls, (String) obj2);
                    objArr3[i27] = fieldW3;
                }
                str = str;
                cls = cls;
                i21 = i6;
                i20 = 0;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldW3);
                i22 = iObjectFieldOffset4;
                objArr = objArr2;
                i19 = i85;
            } else {
                int i88 = i6 + 1;
                Field fieldW4 = w(cls, (String) objArr3[i6]);
                if (i78 == 9 || i78 == 17) {
                    objArr = objArr2;
                    int i89 = i68 / 3;
                    objArr[i89 + i89 + 1] = fieldW4.getType();
                } else {
                    if (i78 == 27 || i78 == 49) {
                        objArr = objArr2;
                        int i90 = i68 / 3;
                        i24 = i6 + 2;
                        objArr[i90 + i90 + 1] = objArr3[i88];
                    } else if (i78 == 12 || i78 == 30 || i78 == 44) {
                        objArr = objArr2;
                        if (v2Var.zzc() == 1 || (iCharAt11 & Message.FLAG_RET) != 0) {
                            int i91 = i68 / 3;
                            i24 = i6 + 2;
                            objArr[i91 + i91 + 1] = objArr3[i88];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldW4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt11 & Message.FLAG_ERR) != 0 || i78 > 17) {
                            i19 = i17;
                            i20 = 0;
                        } else {
                            i19 = i17 + 1;
                            int iCharAt13 = str.charAt(i17);
                            if (iCharAt13 >= 55296) {
                                int i92 = iCharAt13 & 8191;
                                int i93 = 13;
                                while (true) {
                                    i23 = i19 + 1;
                                    cCharAt9 = str.charAt(i19);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i92 |= (cCharAt9 & 8191) << i93;
                                    i93 += 13;
                                    i19 = i23;
                                }
                                iCharAt13 = i92 | (cCharAt9 << i93);
                                i19 = i23;
                            }
                            int i94 = (iCharAt13 / 32) + i80 + i80;
                            Object obj3 = objArr3[i94];
                            if (obj3 instanceof Field) {
                                fieldW = (Field) obj3;
                            } else {
                                fieldW = w(cls, (String) obj3);
                                objArr3[i94] = fieldW;
                            }
                            i20 = iCharAt13 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldW);
                        }
                        if (i78 >= 18 && i78 <= 49) {
                            iArr[i66] = iObjectFieldOffset;
                            i66++;
                        }
                        i21 = i18;
                        i22 = iObjectFieldOffset;
                    } else {
                        if (i78 == 50) {
                            int i95 = i65 + 1;
                            iArr[i65] = i68;
                            int i96 = i68 / 3;
                            int i97 = i6 + 2;
                            int i98 = i96 + i96;
                            objArr2[i98] = objArr3[i88];
                            if ((iCharAt11 & Message.FLAG_RET) != 0) {
                                i18 = i6 + 3;
                                objArr2[i98 + 1] = objArr3[i97];
                                objArr = objArr2;
                                i65 = i95;
                            } else {
                                i18 = i97;
                                i65 = i95;
                                objArr = objArr2;
                            }
                        } else {
                            objArr = objArr2;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldW4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt11 & Message.FLAG_ERR) != 0) {
                            i19 = i17;
                            i20 = 0;
                        } else {
                            i19 = i17;
                            i20 = 0;
                        }
                        if (i78 >= 18) {
                            iArr[i66] = iObjectFieldOffset;
                            i66++;
                        }
                        i21 = i18;
                        i22 = iObjectFieldOffset;
                    }
                    i18 = i24;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldW4);
                    iObjectFieldOffset2 = 1048575;
                    if ((iCharAt11 & Message.FLAG_ERR) != 0) {
                        i19 = i17;
                        i20 = 0;
                    } else {
                        i19 = i17;
                        i20 = 0;
                    }
                    if (i78 >= 18) {
                        iArr[i66] = iObjectFieldOffset;
                        i66++;
                    }
                    i21 = i18;
                    i22 = iObjectFieldOffset;
                }
                i18 = i88;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldW4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt11 & Message.FLAG_ERR) != 0) {
                    i19 = i17;
                    i20 = 0;
                } else {
                    i19 = i17;
                    i20 = 0;
                }
                if (i78 >= 18) {
                    iArr[i66] = iObjectFieldOffset;
                    i66++;
                }
                i21 = i18;
                i22 = iObjectFieldOffset;
            }
            int i99 = i68 + 1;
            iArr2[i68] = i79;
            int i100 = i68 + 2;
            int i101 = i21;
            iArr2[i99] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? IAVFSCache.CACHE_KEY_NO_ENCRYPTION : 0) | ((iCharAt11 & Message.FLAG_RET) != 0 ? Integer.MIN_VALUE : 0) | (i78 << 20) | i22;
            i68 += 3;
            iArr2[i100] = (i20 << 20) | iObjectFieldOffset2;
            i33 = i19;
            objArr2 = objArr;
            i6 = i101;
            cls = cls;
            i2 = i80;
            str = str;
            c = 55296;
        }
        return new o2(iArr2, objArr2, i3, i5, v2Var.a, iArr, i7, i63, b2Var, i3Var);
    }

    public static int o(s1 s1Var, long j) {
        return ((Integer) s3.d(s1Var, j)).intValue();
    }

    public static int q(int i) {
        return (i >>> 20) & 255;
    }

    public static Field w(Class cls, String str) {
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
            StringBuilder sbC = ag0.i.c("Field ", str, " for ", name, " not found. Known fields are ");
            sbC.append(string);
            throw new RuntimeException(sbC.toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0067  */
    /* JADX WARN: Code duplicated, block: B:27:0x006d  */
    /* JADX WARN: Code duplicated, block: B:38:0x007a A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.auth.w2
    public final void a(Object obj) {
        if (k(obj)) {
            if (obj instanceof s1) {
                s1 s1Var = (s1) obj;
                s1Var.f();
                s1Var.zza = 0;
                s1Var.d();
            }
            int[] iArr = this.a;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int iR = r(i);
                int i2 = 1048575 & iR;
                int iQ = q(iR);
                long j = i2;
                if (iQ != 9) {
                    if (iQ != 60 && iQ != 68) {
                        switch (iQ) {
                            case 17:
                                if (j(i, obj)) {
                                    t(i).a(l.getObject(obj, j));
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
                                this.i.a(obj, j);
                                break;
                            case 50:
                                Unsafe unsafe = l;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzfr) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (l(iArr[i], i, obj)) {
                        t(i).a(l.getObject(obj, j));
                    }
                } else if (j(i, obj)) {
                    t(i).a(l.getObject(obj, j));
                }
            }
            this.j.e(obj);
        }
    }

    @Override // com.google.android.gms.internal.auth.w2
    public final boolean b(s1 s1Var, s1 s1Var2) {
        boolean zA;
        int[] iArr = this.a;
        int length = iArr.length;
        for (int i = 0; i < length; i += 3) {
            int iR = r(i);
            long j = iR & 1048575;
            switch (q(iR)) {
                case 0:
                    if (i(s1Var, s1Var2, i)) {
                        r3 r3Var = s3.c;
                        if (Double.doubleToLongBits(r3Var.a(s1Var, j)) == Double.doubleToLongBits(r3Var.a(s1Var2, j))) {
                            continue;
                            break;
                        }
                    }
                case 1:
                    if (i(s1Var, s1Var2, i)) {
                        r3 r3Var2 = s3.c;
                        if (Float.floatToIntBits(r3Var2.b(s1Var, j)) == Float.floatToIntBits(r3Var2.b(s1Var2, j))) {
                            continue;
                            break;
                        }
                    }
                case 2:
                    if (i(s1Var, s1Var2, i) && s3.b(s1Var, j) == s3.b(s1Var2, j)) {
                        continue;
                        break;
                    }
                    break;
                case 3:
                    if (i(s1Var, s1Var2, i) && s3.b(s1Var, j) == s3.b(s1Var2, j)) {
                        continue;
                        break;
                    }
                    break;
                case 4:
                    if (i(s1Var, s1Var2, i) && s3.a(s1Var, j) == s3.a(s1Var2, j)) {
                        continue;
                        break;
                    }
                    break;
                case 5:
                    if (i(s1Var, s1Var2, i) && s3.b(s1Var, j) == s3.b(s1Var2, j)) {
                        continue;
                        break;
                    }
                    break;
                case 6:
                    if (i(s1Var, s1Var2, i) && s3.a(s1Var, j) == s3.a(s1Var2, j)) {
                        continue;
                        break;
                    }
                    break;
                case 7:
                    if (i(s1Var, s1Var2, i)) {
                        r3 r3Var3 = s3.c;
                        if (r3Var3.f(j, s1Var) == r3Var3.f(j, s1Var2)) {
                            continue;
                            break;
                        }
                    }
                case 8:
                    if (i(s1Var, s1Var2, i) && x2.a(s3.d(s1Var, j), s3.d(s1Var2, j))) {
                        continue;
                        break;
                    }
                    break;
                case 9:
                    if (i(s1Var, s1Var2, i) && x2.a(s3.d(s1Var, j), s3.d(s1Var2, j))) {
                        continue;
                        break;
                    }
                    break;
                case 10:
                    if (i(s1Var, s1Var2, i) && x2.a(s3.d(s1Var, j), s3.d(s1Var2, j))) {
                        continue;
                        break;
                    }
                    break;
                case 11:
                    if (i(s1Var, s1Var2, i) && s3.a(s1Var, j) == s3.a(s1Var2, j)) {
                        continue;
                        break;
                    }
                    break;
                case 12:
                    if (i(s1Var, s1Var2, i) && s3.a(s1Var, j) == s3.a(s1Var2, j)) {
                        continue;
                        break;
                    }
                    break;
                case 13:
                    if (i(s1Var, s1Var2, i) && s3.a(s1Var, j) == s3.a(s1Var2, j)) {
                        continue;
                        break;
                    }
                    break;
                case 14:
                    if (i(s1Var, s1Var2, i) && s3.b(s1Var, j) == s3.b(s1Var2, j)) {
                        continue;
                        break;
                    }
                    break;
                case 15:
                    if (i(s1Var, s1Var2, i) && s3.a(s1Var, j) == s3.a(s1Var2, j)) {
                        continue;
                        break;
                    }
                    break;
                case 16:
                    if (i(s1Var, s1Var2, i) && s3.b(s1Var, j) == s3.b(s1Var2, j)) {
                        continue;
                        break;
                    }
                    break;
                case 17:
                    if (i(s1Var, s1Var2, i) && x2.a(s3.d(s1Var, j), s3.d(s1Var2, j))) {
                        continue;
                        break;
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
                    zA = x2.a(s3.d(s1Var, j), s3.d(s1Var2, j));
                    break;
                case 50:
                    zA = x2.a(s3.d(s1Var, j), s3.d(s1Var2, j));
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
                    long j2 = iArr[i + 2] & 1048575;
                    if (s3.a(s1Var, j2) == s3.a(s1Var2, j2) && x2.a(s3.d(s1Var, j), s3.d(s1Var2, j))) {
                        continue;
                        break;
                    }
                    break;
                default:
                    continue;
                    break;
            }
            if (zA) {
            }
        }
        i3 i3Var = this.j;
        return i3Var.b(s1Var).equals(i3Var.b(s1Var2));
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00e8 A[PHI: r3
      0x00e8: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:84:0x0208, B:42:0x00e6] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.auth.w2
    public final int c(s1 s1Var) {
        int i;
        long jDoubleToLongBits;
        int i2;
        int iFloatToIntBits;
        int i3;
        int[] iArr = this.a;
        int length = iArr.length;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5 += 3) {
            int iR = r(i5);
            int i6 = iArr[i5];
            long j = 1048575 & iR;
            int i7 = 1237;
            int iHashCode = 37;
            switch (q(iR)) {
                case 0:
                    i = i4 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(s3.c.a(s1Var, j));
                    Charset charset = w1.a;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 1:
                    i2 = i4 * 53;
                    iFloatToIntBits = Float.floatToIntBits(s3.c.b(s1Var, j));
                    i4 = iFloatToIntBits + i2;
                    break;
                case 2:
                    i = i4 * 53;
                    jDoubleToLongBits = s3.b(s1Var, j);
                    Charset charset2 = w1.a;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 3:
                    i = i4 * 53;
                    jDoubleToLongBits = s3.b(s1Var, j);
                    Charset charset3 = w1.a;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 4:
                    i2 = i4 * 53;
                    iFloatToIntBits = s3.a(s1Var, j);
                    i4 = iFloatToIntBits + i2;
                    break;
                case 5:
                    i = i4 * 53;
                    jDoubleToLongBits = s3.b(s1Var, j);
                    Charset charset4 = w1.a;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 6:
                    i2 = i4 * 53;
                    iFloatToIntBits = s3.a(s1Var, j);
                    i4 = iFloatToIntBits + i2;
                    break;
                case 7:
                    i3 = i4 * 53;
                    boolean zF = s3.c.f(j, s1Var);
                    Charset charset5 = w1.a;
                    if (zF) {
                        i7 = 1231;
                    }
                    i4 = i7 + i3;
                    break;
                case 8:
                    i2 = i4 * 53;
                    iFloatToIntBits = ((String) s3.d(s1Var, j)).hashCode();
                    i4 = iFloatToIntBits + i2;
                    break;
                case 9:
                    Object objD = s3.d(s1Var, j);
                    if (objD != null) {
                        iHashCode = objD.hashCode();
                    }
                    i4 = (i4 * 53) + iHashCode;
                    break;
                case 10:
                    i2 = i4 * 53;
                    iFloatToIntBits = s3.d(s1Var, j).hashCode();
                    i4 = iFloatToIntBits + i2;
                    break;
                case 11:
                    i2 = i4 * 53;
                    iFloatToIntBits = s3.a(s1Var, j);
                    i4 = iFloatToIntBits + i2;
                    break;
                case 12:
                    i2 = i4 * 53;
                    iFloatToIntBits = s3.a(s1Var, j);
                    i4 = iFloatToIntBits + i2;
                    break;
                case 13:
                    i2 = i4 * 53;
                    iFloatToIntBits = s3.a(s1Var, j);
                    i4 = iFloatToIntBits + i2;
                    break;
                case 14:
                    i = i4 * 53;
                    jDoubleToLongBits = s3.b(s1Var, j);
                    Charset charset6 = w1.a;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 15:
                    i2 = i4 * 53;
                    iFloatToIntBits = s3.a(s1Var, j);
                    i4 = iFloatToIntBits + i2;
                    break;
                case 16:
                    i = i4 * 53;
                    jDoubleToLongBits = s3.b(s1Var, j);
                    Charset charset7 = w1.a;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 17:
                    Object objD2 = s3.d(s1Var, j);
                    if (objD2 != null) {
                        iHashCode = objD2.hashCode();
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
                    iFloatToIntBits = s3.d(s1Var, j).hashCode();
                    i4 = iFloatToIntBits + i2;
                    break;
                case 50:
                    i2 = i4 * 53;
                    iFloatToIntBits = s3.d(s1Var, j).hashCode();
                    i4 = iFloatToIntBits + i2;
                    break;
                case 51:
                    if (l(i6, i5, s1Var)) {
                        i = i4 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(((Double) s3.d(s1Var, j)).doubleValue());
                        Charset charset8 = w1.a;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 52:
                    if (l(i6, i5, s1Var)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = Float.floatToIntBits(((Float) s3.d(s1Var, j)).floatValue());
                        i4 = iFloatToIntBits + i2;
                    }
                    break;
                case 53:
                    if (l(i6, i5, s1Var)) {
                        i = i4 * 53;
                        jDoubleToLongBits = ((Long) s3.d(s1Var, j)).longValue();
                        Charset charset9 = w1.a;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 54:
                    if (l(i6, i5, s1Var)) {
                        i = i4 * 53;
                        jDoubleToLongBits = ((Long) s3.d(s1Var, j)).longValue();
                        Charset charset10 = w1.a;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 55:
                    if (l(i6, i5, s1Var)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = o(s1Var, j);
                        i4 = iFloatToIntBits + i2;
                    }
                    break;
                case 56:
                    if (l(i6, i5, s1Var)) {
                        i = i4 * 53;
                        jDoubleToLongBits = ((Long) s3.d(s1Var, j)).longValue();
                        Charset charset11 = w1.a;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 57:
                    if (l(i6, i5, s1Var)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = o(s1Var, j);
                        i4 = iFloatToIntBits + i2;
                    }
                    break;
                case 58:
                    if (l(i6, i5, s1Var)) {
                        i3 = i4 * 53;
                        boolean zBooleanValue = ((Boolean) s3.d(s1Var, j)).booleanValue();
                        Charset charset12 = w1.a;
                        if (zBooleanValue) {
                            i7 = 1231;
                        }
                        i4 = i7 + i3;
                    }
                    break;
                case 59:
                    if (l(i6, i5, s1Var)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = ((String) s3.d(s1Var, j)).hashCode();
                        i4 = iFloatToIntBits + i2;
                    }
                    break;
                case 60:
                    if (l(i6, i5, s1Var)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = s3.d(s1Var, j).hashCode();
                        i4 = iFloatToIntBits + i2;
                    }
                    break;
                case 61:
                    if (l(i6, i5, s1Var)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = s3.d(s1Var, j).hashCode();
                        i4 = iFloatToIntBits + i2;
                    }
                    break;
                case 62:
                    if (l(i6, i5, s1Var)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = o(s1Var, j);
                        i4 = iFloatToIntBits + i2;
                    }
                    break;
                case 63:
                    if (l(i6, i5, s1Var)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = o(s1Var, j);
                        i4 = iFloatToIntBits + i2;
                    }
                    break;
                case Message.FLAG_BIZ_RET /* 64 */:
                    if (l(i6, i5, s1Var)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = o(s1Var, j);
                        i4 = iFloatToIntBits + i2;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (l(i6, i5, s1Var)) {
                        i = i4 * 53;
                        jDoubleToLongBits = ((Long) s3.d(s1Var, j)).longValue();
                        Charset charset13 = w1.a;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 66:
                    if (l(i6, i5, s1Var)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = o(s1Var, j);
                        i4 = iFloatToIntBits + i2;
                    }
                    break;
                case 67:
                    if (l(i6, i5, s1Var)) {
                        i = i4 * 53;
                        jDoubleToLongBits = ((Long) s3.d(s1Var, j)).longValue();
                        Charset charset14 = w1.a;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 68:
                    if (l(i6, i5, s1Var)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = s3.d(s1Var, j).hashCode();
                        i4 = iFloatToIntBits + i2;
                    }
                    break;
            }
        }
        return this.j.b(s1Var).hashCode() + (i4 * 53);
    }

    @Override // com.google.android.gms.internal.auth.w2
    public final void d(Object obj, byte[] bArr, int i, int i2, a1 a1Var) throws IOException {
        m(obj, bArr, i, i2, 0, a1Var);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // com.google.android.gms.internal.auth.w2
    public final void e(Object obj, Object obj2) {
        Object obj3;
        if (!k(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                Object obj4 = obj;
                Class cls = x2.a;
                i3 i3Var = this.j;
                i3Var.f(obj4, i3Var.c(i3Var.b(obj4), i3Var.b(obj2)));
                return;
            }
            int iR = r(i);
            int i2 = iArr[i];
            long j = iR & 1048575;
            switch (q(iR)) {
                case 0:
                    if (!j(i, obj2)) {
                        obj3 = obj;
                    } else {
                        r3 r3Var = s3.c;
                        obj3 = obj;
                        r3Var.d(obj3, j, r3Var.a(obj2, j));
                        z(i, obj3);
                    }
                    break;
                case 1:
                    if (j(i, obj2)) {
                        r3 r3Var2 = s3.c;
                        r3Var2.e(obj, j, r3Var2.b(obj2, j));
                        z(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (j(i, obj2)) {
                        s3.i(obj, j, s3.b(obj2, j));
                        z(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (j(i, obj2)) {
                        s3.i(obj, j, s3.b(obj2, j));
                        z(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (j(i, obj2)) {
                        s3.h(obj, s3.a(obj2, j), j);
                        z(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (j(i, obj2)) {
                        s3.i(obj, j, s3.b(obj2, j));
                        z(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (j(i, obj2)) {
                        s3.h(obj, s3.a(obj2, j), j);
                        z(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (j(i, obj2)) {
                        r3 r3Var3 = s3.c;
                        r3Var3.c(obj, j, r3Var3.f(j, obj2));
                        z(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (j(i, obj2)) {
                        s3.j(j, obj, s3.d(obj2, j));
                        z(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    x(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (j(i, obj2)) {
                        s3.j(j, obj, s3.d(obj2, j));
                        z(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (j(i, obj2)) {
                        s3.h(obj, s3.a(obj2, j), j);
                        z(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (j(i, obj2)) {
                        s3.h(obj, s3.a(obj2, j), j);
                        z(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (j(i, obj2)) {
                        s3.h(obj, s3.a(obj2, j), j);
                        z(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (j(i, obj2)) {
                        s3.i(obj, j, s3.b(obj2, j));
                        z(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (j(i, obj2)) {
                        s3.h(obj, s3.a(obj2, j), j);
                        z(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (j(i, obj2)) {
                        s3.i(obj, j, s3.b(obj2, j));
                        z(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    x(i, obj, obj2);
                    obj3 = obj;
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
                    this.i.b(obj, obj2, j);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls2 = x2.a;
                    zzfr zzfrVarZzb = (zzfr) s3.d(obj, j);
                    zzfr zzfrVar = (zzfr) s3.d(obj2, j);
                    if (!zzfrVar.isEmpty()) {
                        if (!zzfrVarZzb.zze()) {
                            zzfrVarZzb = zzfrVarZzb.zzb();
                        }
                        zzfrVarZzb.zzd(zzfrVar);
                    }
                    s3.j(j, obj, zzfrVarZzb);
                    obj3 = obj;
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
                    if (l(i2, i, obj2)) {
                        s3.j(j, obj, s3.d(obj2, j));
                        s3.h(obj, i2, iArr[i + 2] & 1048575);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    y(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case Message.FLAG_BIZ_RET /* 64 */:
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                case 66:
                case 67:
                    if (l(i2, i, obj2)) {
                        s3.j(j, obj, s3.d(obj2, j));
                        s3.h(obj, i2, iArr[i + 2] & 1048575);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    y(i, obj, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i += 3;
            obj = obj3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0045  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ce  */
    @Override // com.google.android.gms.internal.auth.w2
    public final boolean f(Object obj) {
        int iQ;
        int i = 0;
        int i2 = 1048575;
        int i3 = 0;
        while (true) {
            boolean zJ = true;
            if (i >= this.g) {
                return true;
            }
            int i4 = this.f[i];
            int[] iArr = this.a;
            int i5 = iArr[i4];
            int iR = r(i4);
            int i6 = iArr[i4 + 2];
            int i7 = i6 & 1048575;
            int i8 = 1 << (i6 >>> 20);
            if (i7 != i2) {
                if (i7 != 1048575) {
                    i3 = l.getInt(obj, i7);
                }
                i2 = i7;
            }
            if ((268435456 & iR) == 0) {
                iQ = q(iR);
                if (iQ != 9 || iQ == 17) {
                    if (i2 == 1048575) {
                        zJ = j(i4, obj);
                    } else if ((i8 & i3) == 0) {
                        zJ = false;
                    }
                    if (!zJ || t(i4).f(s3.d(obj, iR & 1048575))) {
                        i++;
                    }
                } else {
                    if (iQ != 27) {
                        if (iQ == 60 || iQ == 68) {
                            if (!l(i5, i4, obj) || t(i4).f(s3.d(obj, iR & 1048575))) {
                            }
                        } else if (iQ != 49) {
                            if (iQ == 50 && !((zzfr) s3.d(obj, iR & 1048575)).isEmpty()) {
                                int i9 = i4 / 3;
                                throw null;
                            }
                        }
                        i++;
                    }
                    List list = (List) s3.d(obj, iR & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        w2 w2VarT = t(i4);
                        for (int i10 = 0; i10 < list.size(); i10++) {
                            if (w2VarT.f(list.get(i10))) {
                            }
                        }
                    }
                    i++;
                }
            } else {
                if (i2 == 1048575 ? j(i4, obj) : (i3 & i8) != 0) {
                    iQ = q(iR);
                    if (iQ != 9) {
                    }
                    if (i2 == 1048575) {
                        zJ = j(i4, obj);
                    } else if ((i8 & i3) == 0) {
                        zJ = false;
                    }
                    if (!zJ) {
                        continue;
                    }
                    i++;
                }
            }
            return false;
        }
    }

    public final void g(int i, Object obj, Object obj2) {
        l.putObject(obj, r(i) & 1048575, obj2);
        z(i, obj);
    }

    public final void h(Object obj, int i, int i2, Object obj2) {
        l.putObject(obj, r(i2) & 1048575, obj2);
        s3.h(obj, i, this.a[i2 + 2] & 1048575);
    }

    public final boolean i(s1 s1Var, s1 s1Var2, int i) {
        return j(i, s1Var) == j(i, s1Var2);
    }

    public final boolean j(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j == 1048575) {
            int iR = r(i);
            long j2 = iR & 1048575;
            switch (q(iR)) {
                case 0:
                    if (Double.doubleToRawLongBits(s3.c.a(obj, j2)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(s3.c.b(obj, j2)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (s3.b(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (s3.b(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (s3.a(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (s3.b(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (s3.a(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return s3.c.f(j2, obj);
                case 8:
                    Object objD = s3.d(obj, j2);
                    if (objD instanceof String) {
                        if (((String) objD).isEmpty()) {
                            return false;
                        }
                    } else {
                        if (!(objD instanceof zzef)) {
                            throw new IllegalArgumentException();
                        }
                        if (zzef.zzb.equals(objD)) {
                            return false;
                        }
                    }
                case 9:
                    if (s3.d(obj, j2) == null) {
                        return false;
                    }
                    break;
                case 10:
                    if (zzef.zzb.equals(s3.d(obj, j2))) {
                        return false;
                    }
                    break;
                case 11:
                    if (s3.a(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (s3.a(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (s3.a(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (s3.b(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (s3.a(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (s3.b(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (s3.d(obj, j2) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i2 >>> 20)) & s3.a(obj, j)) == 0) {
            return false;
        }
        return true;
    }

    public final boolean l(int i, int i2, Object obj) {
        return s3.a(obj, (long) (this.a[i2 + 2] & 1048575)) == i;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:103:0x02d2 A[LOOP:28: B:100:0x02cc->B:103:0x02d2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x02e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:117:0x030f  */
    /* JADX WARN: Code duplicated, block: B:119:0x0313  */
    /* JADX WARN: Code duplicated, block: B:121:0x0319  */
    /* JADX WARN: Code duplicated, block: B:123:0x032d  */
    /* JADX WARN: Code duplicated, block: B:125:0x0337 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x0339  */
    /* JADX WARN: Code duplicated, block: B:127:0x033b A[PHI: r14
      0x033b: PHI (r14v15 byte) = (r14v8 byte), (r14v18 byte) binds: [B:124:0x0335, B:126:0x0339] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:129:0x033f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x0341  */
    /* JADX WARN: Code duplicated, block: B:131:0x0343 A[PHI: r14
      0x0343: PHI (r14v16 byte) = (r14v15 byte), (r14v17 byte) binds: [B:128:0x033d, B:130:0x0341] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:133:0x0349  */
    /* JADX WARN: Code duplicated, block: B:138:0x0367  */
    /* JADX WARN: Code duplicated, block: B:140:0x036d  */
    /* JADX WARN: Code duplicated, block: B:501:0x0c2f A[PHI: r1 r2 r5 r12 r13 r14 r25 r33 r34
      0x0c2f: PHI (r1v174 com.google.android.gms.internal.auth.a1) = 
      (r1v77 com.google.android.gms.internal.auth.a1)
      (r1v79 com.google.android.gms.internal.auth.a1)
      (r1v81 com.google.android.gms.internal.auth.a1)
      (r1v109 com.google.android.gms.internal.auth.a1)
      (r1v135 com.google.android.gms.internal.auth.a1)
      (r1v140 com.google.android.gms.internal.auth.a1)
      (r1v163 com.google.android.gms.internal.auth.a1)
      (r1v177 com.google.android.gms.internal.auth.a1)
     binds: [B:495:0x0c06, B:479:0x0ba9, B:463:0x0b55, B:381:0x09d7, B:331:0x0902, B:326:0x08d1, B:251:0x0744, B:235:0x06d1] A[DONT_GENERATE, DONT_INLINE]
      0x0c2f: PHI (r2v145 byte[]) = 
      (r2v104 byte[])
      (r2v105 byte[])
      (r2v106 byte[])
      (r2v113 byte[])
      (r2v117 byte[])
      (r2v120 byte[])
      (r2v136 byte[])
      (r2v148 byte[])
     binds: [B:495:0x0c06, B:479:0x0ba9, B:463:0x0b55, B:381:0x09d7, B:331:0x0902, B:326:0x08d1, B:251:0x0744, B:235:0x06d1] A[DONT_GENERATE, DONT_INLINE]
      0x0c2f: PHI (r5v117 int) = (r5v91 int), (r5v92 int), (r5v93 int), (r5v103 int), (r5v107 int), (r5v108 int), (r5v114 int), (r5v119 int) binds: [B:495:0x0c06, B:479:0x0ba9, B:463:0x0b55, B:381:0x09d7, B:331:0x0902, B:326:0x08d1, B:251:0x0744, B:235:0x06d1] A[DONT_GENERATE, DONT_INLINE]
      0x0c2f: PHI (r12v13 int) = (r12v3 int), (r12v3 int), (r12v3 int), (r12v3 int), (r12v5 int), (r12v7 int), (r12v3 int), (r12v3 int) binds: [B:495:0x0c06, B:479:0x0ba9, B:463:0x0b55, B:381:0x09d7, B:331:0x0902, B:326:0x08d1, B:251:0x0744, B:235:0x06d1] A[DONT_GENERATE, DONT_INLINE]
      0x0c2f: PHI (r13v96 int) = (r13v57 int), (r13v58 int), (r13v59 int), (r13v73 int), (r13v86 int), (r13v89 int), (r13v94 int), (r13v99 int) binds: [B:495:0x0c06, B:479:0x0ba9, B:463:0x0b55, B:381:0x09d7, B:331:0x0902, B:326:0x08d1, B:251:0x0744, B:235:0x06d1] A[DONT_GENERATE, DONT_INLINE]
      0x0c2f: PHI (r14v45 int) = (r14v25 int), (r14v25 int), (r14v25 int), (r14v25 int), (r14v27 int), (r14v29 int), (r14v41 int), (r14v25 int) binds: [B:495:0x0c06, B:479:0x0ba9, B:463:0x0b55, B:381:0x09d7, B:331:0x0902, B:326:0x08d1, B:251:0x0744, B:235:0x06d1] A[DONT_GENERATE, DONT_INLINE]
      0x0c2f: PHI (r25v32 java.lang.Object[]) = 
      (r25v12 java.lang.Object[])
      (r25v13 java.lang.Object[])
      (r25v14 java.lang.Object[])
      (r25v21 java.lang.Object[])
      (r25v25 java.lang.Object[])
      (r25v26 java.lang.Object[])
      (r25v29 java.lang.Object[])
      (r25v34 java.lang.Object[])
     binds: [B:495:0x0c06, B:479:0x0ba9, B:463:0x0b55, B:381:0x09d7, B:331:0x0902, B:326:0x08d1, B:251:0x0744, B:235:0x06d1] A[DONT_GENERATE, DONT_INLINE]
      0x0c2f: PHI (r33v24 int) = (r33v4 int), (r33v5 int), (r33v6 int), (r33v13 int), (r33v17 int), (r33v18 int), (r33v21 int), (r33v26 int) binds: [B:495:0x0c06, B:479:0x0ba9, B:463:0x0b55, B:381:0x09d7, B:331:0x0902, B:326:0x08d1, B:251:0x0744, B:235:0x06d1] A[DONT_GENERATE, DONT_INLINE]
      0x0c2f: PHI (r34v28 sun.misc.Unsafe) = 
      (r34v8 sun.misc.Unsafe)
      (r34v9 sun.misc.Unsafe)
      (r34v10 sun.misc.Unsafe)
      (r34v17 sun.misc.Unsafe)
      (r34v21 sun.misc.Unsafe)
      (r34v22 sun.misc.Unsafe)
      (r34v25 sun.misc.Unsafe)
      (r34v30 sun.misc.Unsafe)
     binds: [B:495:0x0c06, B:479:0x0ba9, B:463:0x0b55, B:381:0x09d7, B:331:0x0902, B:326:0x08d1, B:251:0x0744, B:235:0x06d1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:503:0x0c32  */
    /* JADX WARN: Code duplicated, block: B:603:0x0efd A[PHI: r2 r6 r9 r13 r19 r32
      0x0efd: PHI (r2v189 com.google.android.gms.internal.auth.a1) = 
      (r2v163 com.google.android.gms.internal.auth.a1)
      (r2v164 com.google.android.gms.internal.auth.a1)
      (r2v165 com.google.android.gms.internal.auth.a1)
      (r2v166 com.google.android.gms.internal.auth.a1)
      (r2v167 com.google.android.gms.internal.auth.a1)
      (r2v168 com.google.android.gms.internal.auth.a1)
      (r2v177 com.google.android.gms.internal.auth.a1)
      (r2v181 com.google.android.gms.internal.auth.a1)
      (r2v183 com.google.android.gms.internal.auth.a1)
      (r2v190 com.google.android.gms.internal.auth.a1)
     binds: [B:601:0x0ee5, B:598:0x0ec5, B:595:0x0eaa, B:592:0x0e90, B:589:0x0e76, B:586:0x0e5b, B:557:0x0db2, B:538:0x0d41, B:534:0x0d1a, B:526:0x0cbf] A[DONT_GENERATE, DONT_INLINE]
      0x0efd: PHI (r6v101 int) = 
      (r6v69 int)
      (r6v70 int)
      (r6v71 int)
      (r6v72 int)
      (r6v73 int)
      (r6v74 int)
      (r6v83 int)
      (r6v89 int)
      (r6v94 int)
      (r6v102 int)
     binds: [B:601:0x0ee5, B:598:0x0ec5, B:595:0x0eaa, B:592:0x0e90, B:589:0x0e76, B:586:0x0e5b, B:557:0x0db2, B:538:0x0d41, B:534:0x0d1a, B:526:0x0cbf] A[DONT_GENERATE, DONT_INLINE]
      0x0efd: PHI (r9v122 int) = 
      (r9v89 int)
      (r9v90 int)
      (r9v91 int)
      (r9v92 int)
      (r9v93 int)
      (r9v94 int)
      (r9v102 int)
      (r9v110 int)
      (r9v116 int)
      (r9v123 int)
     binds: [B:601:0x0ee5, B:598:0x0ec5, B:595:0x0eaa, B:592:0x0e90, B:589:0x0e76, B:586:0x0e5b, B:557:0x0db2, B:538:0x0d41, B:534:0x0d1a, B:526:0x0cbf] A[DONT_GENERATE, DONT_INLINE]
      0x0efd: PHI (r13v123 byte[]) = 
      (r13v102 byte[])
      (r13v103 byte[])
      (r13v104 byte[])
      (r13v105 byte[])
      (r13v106 byte[])
      (r13v107 byte[])
      (r13v114 byte[])
      (r13v118 byte[])
      (r13v120 byte[])
      (r13v124 byte[])
     binds: [B:601:0x0ee5, B:598:0x0ec5, B:595:0x0eaa, B:592:0x0e90, B:589:0x0e76, B:586:0x0e5b, B:557:0x0db2, B:538:0x0d41, B:534:0x0d1a, B:526:0x0cbf] A[DONT_GENERATE, DONT_INLINE]
      0x0efd: PHI (r19v82 int) = 
      (r19v55 int)
      (r19v56 int)
      (r19v57 int)
      (r19v58 int)
      (r19v59 int)
      (r19v60 int)
      (r19v67 int)
      (r19v73 int)
      (r19v77 int)
      (r19v83 int)
     binds: [B:601:0x0ee5, B:598:0x0ec5, B:595:0x0eaa, B:592:0x0e90, B:589:0x0e76, B:586:0x0e5b, B:557:0x0db2, B:538:0x0d41, B:534:0x0d1a, B:526:0x0cbf] A[DONT_GENERATE, DONT_INLINE]
      0x0efd: PHI (r32v31 com.google.android.gms.internal.auth.j3) = 
      (r32v20 com.google.android.gms.internal.auth.j3)
      (r32v20 com.google.android.gms.internal.auth.j3)
      (r32v20 com.google.android.gms.internal.auth.j3)
      (r32v20 com.google.android.gms.internal.auth.j3)
      (r32v20 com.google.android.gms.internal.auth.j3)
      (r32v20 com.google.android.gms.internal.auth.j3)
      (r32v26 com.google.android.gms.internal.auth.j3)
      (r32v20 com.google.android.gms.internal.auth.j3)
      (r32v20 com.google.android.gms.internal.auth.j3)
      (r32v20 com.google.android.gms.internal.auth.j3)
     binds: [B:601:0x0ee5, B:598:0x0ec5, B:595:0x0eaa, B:592:0x0e90, B:589:0x0e76, B:586:0x0e5b, B:557:0x0db2, B:538:0x0d41, B:534:0x0d1a, B:526:0x0cbf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:605:0x0f00  */
    /* JADX WARN: Code duplicated, block: B:652:0x030a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:655:0x0362 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:656:0x035d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:657:0x035d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:658:0x035d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:659:0x035d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:660:0x03ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:705:0x0c48 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:707:0x0f1a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:789:0x02da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:790:0x02c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:794:0x02bd A[EDGE_INSN: B:794:0x02bd->B:791:0x02bd BREAK  A[LOOP:28: B:100:0x02cc->B:103:0x02d2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x02bf  */
    /* JADX WARN: Multi-variable type inference failed */
    public final int m(Object obj, byte[] bArr, int i, int i2, int i3, a1 a1Var) throws IOException {
        Unsafe unsafe;
        Object obj2;
        Object[] objArr;
        int[] iArr;
        int i4;
        a1 a1Var2;
        int i5;
        int i6;
        byte[] bArr2;
        int i7;
        Unsafe unsafe2;
        Object obj3;
        byte[] bArr3;
        a1 a1Var3;
        int i8;
        int i9;
        int i10;
        int i11;
        int iE;
        int iE2;
        a1 a1Var4;
        Unsafe unsafe3;
        Object obj4;
        int i12;
        byte[] bArr4;
        int iH;
        int i13;
        byte b;
        byte b2;
        byte b3;
        byte b4;
        int i14;
        byte b5;
        int i15;
        byte[] bArr5;
        int i16;
        int i17;
        byte[] bArr6;
        int i18;
        int i19;
        int iE3;
        a1 a1Var5;
        int i20;
        int iE4;
        int i21;
        byte[] bArr7;
        a1 a1Var6;
        int i22;
        int i23;
        int i24;
        int iG;
        int i25;
        int i26;
        int i27;
        j3 j3Var;
        int iE5;
        int i28;
        int i29;
        int i30;
        int i31;
        int iH2;
        int i32;
        j3 j3Var2;
        a1 a1Var7;
        j3 j3Var3;
        int iA;
        int i33;
        int iE6;
        o2<T> o2Var = this;
        Object obj5 = obj;
        byte[] bArr8 = bArr;
        i2 = i2;
        a1 a1Var8 = a1Var;
        if (!k(obj5)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj5)));
        }
        int i34 = 1;
        Unsafe unsafe4 = l;
        int iD = i;
        int i35 = -1;
        int iP = 0;
        int i36 = 1048575;
        int i37 = 0;
        int i38 = 0;
        while (true) {
            while (true) {
                int[] iArr2 = o2Var.a;
                Object[] objArr2 = o2Var.b;
                if (iD < i2) {
                    int iF = iD + 1;
                    int i39 = bArr8[iD];
                    if (i39 < 0) {
                        iF = b1.f(i39, bArr8, iF, a1Var8);
                        i39 = a1Var8.a;
                    }
                    int i40 = i39;
                    int i41 = (i40 == true ? 1 : 0) >>> 3;
                    int i42 = o2Var.d;
                    int i43 = o2Var.c;
                    iP = i41 > i35 ? (i41 < i43 || i41 > i42) ? -1 : o2Var.p(i41, iP / 3) : (i41 < i43 || i41 > i42) ? -1 : o2Var.p(i41, 0);
                    j3 j3Var4 = j3.e;
                    if (iP == -1) {
                        i3 = i3;
                        unsafe = unsafe4;
                        obj2 = obj5;
                        objArr = objArr2;
                        a1Var2 = a1Var8;
                        j3Var4 = j3Var4;
                        i5 = i36;
                        i6 = iF;
                        iArr = iArr2;
                        i4 = i40 == true ? 1 : 0;
                        iP = 0;
                        bArr2 = bArr;
                        i7 = i41;
                    } else {
                        boolean z = (i40 == true ? 1 : 0) & 7;
                        int i44 = iArr2[iP + 1];
                        int iQ = q(i44);
                        long j = i44 & 1048575;
                        if (iQ <= 17) {
                            int i45 = iArr2[iP + 2];
                            int i46 = i34 << (i45 >>> 20);
                            int i47 = i45 & 1048575;
                            if (i47 != i36) {
                                int i48 = 1048575;
                                if (i36 != 1048575) {
                                    unsafe4.putInt(obj5, i36, i37);
                                    i48 = 1048575;
                                }
                                i36 = i47;
                                i37 = i47 == i48 ? 0 : unsafe4.getInt(obj5, i47);
                            }
                            switch (iQ) {
                                case 0:
                                    bArr3 = bArr;
                                    a1Var3 = a1Var;
                                    i11 = i40 == true ? 1 : 0;
                                    i10 = i36;
                                    i7 = i41;
                                    if (z == 1) {
                                        s3.c.d(obj5, j, Double.longBitsToDouble(b1.j(iF, bArr3)));
                                        i37 |= i46;
                                        i2 = i2;
                                        bArr8 = bArr3;
                                        a1Var8 = a1Var3;
                                        i35 = i7;
                                        iP = iP;
                                        i36 = i10;
                                        i38 = i11 == true ? 1 : 0;
                                        i34 = 1;
                                        iD = iF + 8;
                                        obj5 = obj5;
                                        unsafe4 = unsafe4;
                                    } else {
                                        Object obj6 = obj5;
                                        unsafe2 = unsafe4;
                                        obj3 = obj6;
                                        int i49 = i11;
                                        iArr = iArr2;
                                        i4 = i49 == true ? 1 : 0;
                                        objArr = objArr2;
                                        i3 = i3;
                                        obj2 = obj3;
                                        unsafe = unsafe2;
                                        a1Var2 = a1Var3;
                                        iP = iP;
                                        i6 = iF;
                                        i5 = i10;
                                        bArr2 = bArr3;
                                    }
                                    break;
                                case 1:
                                    bArr3 = bArr;
                                    a1Var3 = a1Var;
                                    i11 = i40 == true ? 1 : 0;
                                    i10 = i36;
                                    i7 = i41;
                                    if (z == 5) {
                                        s3.c.e(obj5, j, Float.intBitsToFloat(b1.b(bArr3, iF)));
                                        iE2 = iF + 4;
                                        i37 |= i46;
                                        byte[] bArr9 = bArr3;
                                        iD = iE2;
                                        bArr8 = bArr9;
                                        a1Var8 = a1Var3;
                                        i35 = i7;
                                        i36 = i10;
                                        i38 = i11;
                                        i34 = 1;
                                    }
                                    Object obj7 = obj5;
                                    unsafe2 = unsafe4;
                                    obj3 = obj7;
                                    int i410 = i11;
                                    iArr = iArr2;
                                    i4 = i410 == true ? 1 : 0;
                                    objArr = objArr2;
                                    i3 = i3;
                                    obj2 = obj3;
                                    unsafe = unsafe2;
                                    a1Var2 = a1Var3;
                                    iP = iP;
                                    i6 = iF;
                                    i5 = i10;
                                    bArr2 = bArr3;
                                    break;
                                case 2:
                                case 3:
                                    bArr3 = bArr;
                                    a1Var3 = a1Var;
                                    i11 = i40 == true ? 1 : 0;
                                    i10 = i36;
                                    i7 = i41;
                                    if (z == 0) {
                                        int iH3 = b1.h(bArr3, iF, a1Var3);
                                        unsafe4.putLong(obj5, j, a1Var3.b);
                                        i37 |= i46;
                                        bArr8 = bArr3;
                                        a1Var8 = a1Var3;
                                        i35 = i7;
                                        iD = iH3;
                                        i36 = i10;
                                        i38 = i11;
                                        i34 = 1;
                                    }
                                    Object obj8 = obj5;
                                    unsafe2 = unsafe4;
                                    obj3 = obj8;
                                    int i411 = i11;
                                    iArr = iArr2;
                                    i4 = i411 == true ? 1 : 0;
                                    objArr = objArr2;
                                    i3 = i3;
                                    obj2 = obj3;
                                    unsafe = unsafe2;
                                    a1Var2 = a1Var3;
                                    iP = iP;
                                    i6 = iF;
                                    i5 = i10;
                                    bArr2 = bArr3;
                                    break;
                                case 4:
                                case 11:
                                    bArr3 = bArr;
                                    a1Var3 = a1Var;
                                    i11 = i40 == true ? 1 : 0;
                                    i10 = i36;
                                    i7 = i41;
                                    if (z == 0) {
                                        iE2 = b1.e(bArr3, iF, a1Var3);
                                        unsafe4.putInt(obj5, j, a1Var3.a);
                                        i37 |= i46;
                                        byte[] bArr10 = bArr3;
                                        iD = iE2;
                                        bArr8 = bArr10;
                                        a1Var8 = a1Var3;
                                        i35 = i7;
                                        i36 = i10;
                                        i38 = i11;
                                        i34 = 1;
                                    }
                                    Object obj9 = obj5;
                                    unsafe2 = unsafe4;
                                    obj3 = obj9;
                                    int i412 = i11;
                                    iArr = iArr2;
                                    i4 = i412 == true ? 1 : 0;
                                    objArr = objArr2;
                                    i3 = i3;
                                    obj2 = obj3;
                                    unsafe = unsafe2;
                                    a1Var2 = a1Var3;
                                    iP = iP;
                                    i6 = iF;
                                    i5 = i10;
                                    bArr2 = bArr3;
                                    break;
                                case 5:
                                case 14:
                                    Unsafe unsafe5 = unsafe4;
                                    Object obj10 = obj5;
                                    int i50 = iF;
                                    i11 = i40 == true ? 1 : 0;
                                    i10 = i36;
                                    i7 = i41;
                                    if (z == 1) {
                                        long j2 = b1.j(i50, bArr);
                                        obj5 = obj10;
                                        bArr3 = bArr;
                                        unsafe4 = unsafe5;
                                        a1Var3 = a1Var;
                                        unsafe4.putLong(obj5, j, j2);
                                        iE2 = i50 + 8;
                                        i37 |= i46;
                                        byte[] bArr11 = bArr3;
                                        iD = iE2;
                                        bArr8 = bArr11;
                                        a1Var8 = a1Var3;
                                        i35 = i7;
                                        i36 = i10;
                                        i38 = i11;
                                        i34 = 1;
                                    } else {
                                        iF = i50;
                                        obj5 = obj10;
                                        bArr3 = bArr;
                                        unsafe4 = unsafe5;
                                        a1Var3 = a1Var;
                                        Object obj11 = obj5;
                                        unsafe2 = unsafe4;
                                        obj3 = obj11;
                                        int i413 = i11;
                                        iArr = iArr2;
                                        i4 = i413 == true ? 1 : 0;
                                        objArr = objArr2;
                                        i3 = i3;
                                        obj2 = obj3;
                                        unsafe = unsafe2;
                                        a1Var2 = a1Var3;
                                        iP = iP;
                                        i6 = iF;
                                        i5 = i10;
                                        bArr2 = bArr3;
                                    }
                                    break;
                                case 6:
                                case 13:
                                    a1Var4 = a1Var;
                                    unsafe3 = unsafe4;
                                    obj4 = obj5;
                                    i12 = iF;
                                    bArr4 = bArr;
                                    i11 = i40 == true ? 1 : 0;
                                    i10 = i36;
                                    i7 = i41;
                                    if (z == 5) {
                                        unsafe3.putInt(obj4, j, b1.b(bArr4, i12));
                                        iH = i12 + 4;
                                        i37 |= i46;
                                        Object obj12 = obj4;
                                        iD = iH;
                                        obj5 = obj12;
                                        i2 = i2;
                                        bArr8 = bArr4;
                                        a1Var8 = a1Var4;
                                        unsafe4 = unsafe3;
                                        i35 = i7;
                                        iP = iP;
                                        i36 = i10;
                                        i38 = i11;
                                    }
                                    Object obj13 = obj4;
                                    bArr3 = bArr4;
                                    obj3 = obj13;
                                    iF = i12;
                                    unsafe2 = unsafe3;
                                    a1Var3 = a1Var4;
                                    int i414 = i11;
                                    iArr = iArr2;
                                    i4 = i414 == true ? 1 : 0;
                                    objArr = objArr2;
                                    i3 = i3;
                                    obj2 = obj3;
                                    unsafe = unsafe2;
                                    a1Var2 = a1Var3;
                                    iP = iP;
                                    i6 = iF;
                                    i5 = i10;
                                    bArr2 = bArr3;
                                    break;
                                case 7:
                                    a1Var4 = a1Var;
                                    unsafe3 = unsafe4;
                                    obj4 = obj5;
                                    i12 = iF;
                                    bArr4 = bArr;
                                    i11 = i40 == true ? 1 : 0;
                                    i10 = i36;
                                    i7 = i41;
                                    if (z == 0) {
                                        iH = b1.h(bArr4, i12, a1Var4);
                                        s3.c.c(obj4, j, a1Var4.b != 0);
                                        i37 |= i46;
                                        Object obj14 = obj4;
                                        iD = iH;
                                        obj5 = obj14;
                                        i2 = i2;
                                        bArr8 = bArr4;
                                        a1Var8 = a1Var4;
                                        unsafe4 = unsafe3;
                                        i35 = i7;
                                        iP = iP;
                                        i36 = i10;
                                        i38 = i11;
                                    }
                                    Object obj15 = obj4;
                                    bArr3 = bArr4;
                                    obj3 = obj15;
                                    iF = i12;
                                    unsafe2 = unsafe3;
                                    a1Var3 = a1Var4;
                                    int i415 = i11;
                                    iArr = iArr2;
                                    i4 = i415 == true ? 1 : 0;
                                    objArr = objArr2;
                                    i3 = i3;
                                    obj2 = obj3;
                                    unsafe = unsafe2;
                                    a1Var2 = a1Var3;
                                    iP = iP;
                                    i6 = iF;
                                    i5 = i10;
                                    bArr2 = bArr3;
                                    break;
                                case 8:
                                    a1Var4 = a1Var;
                                    unsafe3 = unsafe4;
                                    obj4 = obj5;
                                    i12 = iF;
                                    int i51 = 1;
                                    bArr4 = bArr;
                                    i11 = i40 == true ? 1 : 0;
                                    i10 = i36;
                                    i7 = i41;
                                    if (z == 2) {
                                        if ((i44 & 536870912) != 0) {
                                            iH = b1.e(bArr4, i12, a1Var4);
                                            int i52 = a1Var4.a;
                                            if (i52 < 0) {
                                                throw zzfb.zzc();
                                            }
                                            if (i52 == 0) {
                                                a1Var4.c = "";
                                                i34 = 1;
                                            } else {
                                                v3 v3Var = w3.a;
                                                int length = bArr4.length;
                                                if ((((length - iH) - i52) | iH | i52) < 0) {
                                                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iH), Integer.valueOf(i52)));
                                                }
                                                int i53 = iH + i52;
                                                char[] cArr = new char[i52];
                                                int i54 = 0;
                                                while (iH < i53) {
                                                    byte b6 = bArr4[iH];
                                                    if (b6 >= 0) {
                                                        iH++;
                                                        cArr[i54] = (char) b6;
                                                        i54++;
                                                    } else {
                                                        while (iH < i53) {
                                                            i13 = iH + 1;
                                                            b = bArr4[iH];
                                                            if (b >= 0) {
                                                                cArr[i54] = (char) b;
                                                                i54++;
                                                                iH = i13;
                                                                while (iH < i53) {
                                                                    b2 = bArr4[iH];
                                                                    if (b2 >= 0) {
                                                                    }
                                                                    iH += i51;
                                                                    cArr[i54] = (char) b2;
                                                                    i54++;
                                                                }
                                                            } else {
                                                                if (b < -32) {
                                                                    if (i13 < i53) {
                                                                        throw zzfb.zzb();
                                                                    }
                                                                    int i55 = iH + 2;
                                                                    byte b7 = bArr4[i13];
                                                                    int i56 = i54 + 1;
                                                                    if (b >= -62 || t3.g(b7)) {
                                                                        throw zzfb.zzb();
                                                                    }
                                                                    cArr[i54] = (char) (((b & 31) << 6) | (b7 & 63));
                                                                    iH = i55;
                                                                    i54 = i56;
                                                                } else {
                                                                    if (b >= -16) {
                                                                        if (i13 < i53 - 1) {
                                                                            throw zzfb.zzb();
                                                                        }
                                                                        int i57 = iH + 2;
                                                                        b4 = bArr4[i13];
                                                                        i14 = iH + 3;
                                                                        b5 = bArr4[i57];
                                                                        i15 = i54 + 1;
                                                                        if (t3.g(b4)) {
                                                                            if (b != -32) {
                                                                                if (b != -19) {
                                                                                    if (!t3.g(b5)) {
                                                                                        cArr[i54] = (char) (((b & 15) << 12) | ((b4 & 63) << 6) | (b5 & 63));
                                                                                        i54 = i15;
                                                                                        iH = i14;
                                                                                    }
                                                                                } else if (b4 < -96) {
                                                                                    b = -19;
                                                                                    if (!t3.g(b5)) {
                                                                                        cArr[i54] = (char) (((b & 15) << 12) | ((b4 & 63) << 6) | (b5 & 63));
                                                                                        i54 = i15;
                                                                                        iH = i14;
                                                                                    }
                                                                                }
                                                                            } else if (b4 >= -96) {
                                                                                b = -32;
                                                                                if (b != -19) {
                                                                                    if (!t3.g(b5)) {
                                                                                        cArr[i54] = (char) (((b & 15) << 12) | ((b4 & 63) << 6) | (b5 & 63));
                                                                                        i54 = i15;
                                                                                        iH = i14;
                                                                                    }
                                                                                } else if (b4 < -96) {
                                                                                    b = -19;
                                                                                    if (!t3.g(b5)) {
                                                                                        cArr[i54] = (char) (((b & 15) << 12) | ((b4 & 63) << 6) | (b5 & 63));
                                                                                        i54 = i15;
                                                                                        iH = i14;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        throw zzfb.zzb();
                                                                    }
                                                                    if (i13 < i53 - 2) {
                                                                        throw zzfb.zzb();
                                                                    }
                                                                    b3 = bArr4[i13];
                                                                    int i58 = iH + 3;
                                                                    byte b8 = bArr4[iH + 2];
                                                                    iH += 4;
                                                                    byte b9 = bArr4[i58];
                                                                    if (!t3.g(b3) || (((b3 + 112) + (b << 28)) >> 30) != 0 || t3.g(b8) || t3.g(b9)) {
                                                                        throw zzfb.zzb();
                                                                    }
                                                                    int i59 = ((b8 & 63) << 6) | ((b3 & 63) << 12) | ((b & 7) << 18) | (b9 & 63);
                                                                    cArr[i54] = (char) ((i59 >>> 10) + 55232);
                                                                    cArr[i54 + 1] = (char) ((i59 & Message.EXT_HEADER_VALUE_MAX_LEN) + 56320);
                                                                    i54 += 2;
                                                                }
                                                                i51 = 1;
                                                            }
                                                            break;
                                                        }
                                                        i34 = 1;
                                                        a1Var4.c = new String(cArr, 0, i54);
                                                        iH = i53;
                                                    }
                                                }
                                                while (iH < i53) {
                                                    i13 = iH + 1;
                                                    b = bArr4[iH];
                                                    if (b >= 0) {
                                                        cArr[i54] = (char) b;
                                                        i54++;
                                                        iH = i13;
                                                        while (iH < i53) {
                                                            b2 = bArr4[iH];
                                                            if (b2 >= 0) {
                                                            }
                                                            iH += i51;
                                                            cArr[i54] = (char) b2;
                                                            i54++;
                                                        }
                                                    } else {
                                                        if (b < -32) {
                                                            if (i13 < i53) {
                                                                throw zzfb.zzb();
                                                            }
                                                            int i510 = iH + 2;
                                                            byte b10 = bArr4[i13];
                                                            int i511 = i54 + 1;
                                                            if (b >= -62) {
                                                            }
                                                            throw zzfb.zzb();
                                                        }
                                                        if (b >= -16) {
                                                            if (i13 < i53 - 2) {
                                                                throw zzfb.zzb();
                                                            }
                                                            b3 = bArr4[i13];
                                                            int i512 = iH + 3;
                                                            byte b11 = bArr4[iH + 2];
                                                            iH += 4;
                                                            byte b12 = bArr4[i512];
                                                            if (t3.g(b3)) {
                                                            }
                                                            throw zzfb.zzb();
                                                        }
                                                        if (i13 < i53 - 1) {
                                                            throw zzfb.zzb();
                                                        }
                                                        int i513 = iH + 2;
                                                        b4 = bArr4[i13];
                                                        i14 = iH + 3;
                                                        b5 = bArr4[i513];
                                                        i15 = i54 + 1;
                                                        if (t3.g(b4)) {
                                                            if (b != -32) {
                                                                if (b != -19) {
                                                                    if (!t3.g(b5)) {
                                                                        cArr[i54] = (char) (((b & 15) << 12) | ((b4 & 63) << 6) | (b5 & 63));
                                                                        i54 = i15;
                                                                        iH = i14;
                                                                    }
                                                                } else if (b4 < -96) {
                                                                    b = -19;
                                                                    if (!t3.g(b5)) {
                                                                        cArr[i54] = (char) (((b & 15) << 12) | ((b4 & 63) << 6) | (b5 & 63));
                                                                        i54 = i15;
                                                                        iH = i14;
                                                                    }
                                                                }
                                                            } else if (b4 >= -96) {
                                                                b = -32;
                                                                if (b != -19) {
                                                                    if (!t3.g(b5)) {
                                                                        cArr[i54] = (char) (((b & 15) << 12) | ((b4 & 63) << 6) | (b5 & 63));
                                                                        i54 = i15;
                                                                        iH = i14;
                                                                    }
                                                                } else if (b4 < -96) {
                                                                    b = -19;
                                                                    if (!t3.g(b5)) {
                                                                        cArr[i54] = (char) (((b & 15) << 12) | ((b4 & 63) << 6) | (b5 & 63));
                                                                        i54 = i15;
                                                                        iH = i14;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        throw zzfb.zzb();
                                                        i51 = 1;
                                                    }
                                                    break;
                                                }
                                                i34 = 1;
                                                a1Var4.c = new String(cArr, 0, i54);
                                                iH = i53;
                                            }
                                        } else {
                                            i34 = 1;
                                            iH = b1.e(bArr4, i12, a1Var4);
                                            int i60 = a1Var4.a;
                                            if (i60 < 0) {
                                                throw zzfb.zzc();
                                            }
                                            if (i60 == 0) {
                                                a1Var4.c = "";
                                            } else {
                                                a1Var4.c = new String(bArr4, iH, i60, w1.a);
                                                iH += i60;
                                            }
                                        }
                                        unsafe3.putObject(obj4, j, a1Var4.c);
                                        i37 |= i46;
                                        Object obj16 = obj4;
                                        iD = iH;
                                        obj5 = obj16;
                                        i2 = i2;
                                        bArr8 = bArr4;
                                        a1Var8 = a1Var4;
                                        unsafe4 = unsafe3;
                                        i35 = i7;
                                        iP = iP;
                                        i36 = i10;
                                        i38 = i11;
                                    } else {
                                        Object obj17 = obj4;
                                        bArr3 = bArr4;
                                        obj3 = obj17;
                                        iF = i12;
                                        unsafe2 = unsafe3;
                                        a1Var3 = a1Var4;
                                        int i416 = i11;
                                        iArr = iArr2;
                                        i4 = i416 == true ? 1 : 0;
                                        objArr = objArr2;
                                        i3 = i3;
                                        obj2 = obj3;
                                        unsafe = unsafe2;
                                        a1Var2 = a1Var3;
                                        iP = iP;
                                        i6 = iF;
                                        i5 = i10;
                                        bArr2 = bArr3;
                                    }
                                    break;
                                case 9:
                                    Object obj18 = obj5;
                                    Unsafe unsafe6 = unsafe4;
                                    int i61 = iF;
                                    i11 = i40 == true ? 1 : 0;
                                    i10 = i36;
                                    i7 = i41;
                                    if (z == 2) {
                                        Object objU = o2Var.u(iP, obj18);
                                        a1Var8 = a1Var;
                                        unsafe3 = unsafe6;
                                        i2 = i2;
                                        int i62 = b1.i(objU, o2Var.t(iP), bArr, i61, i2, a1Var8);
                                        o2Var.g(iP, obj18, objU);
                                        i37 |= i46;
                                        iD = i62;
                                        obj5 = obj18;
                                        bArr8 = bArr;
                                        unsafe4 = unsafe3;
                                        i35 = i7;
                                        iP = iP;
                                        i36 = i10;
                                        i38 = i11;
                                    } else {
                                        a1Var4 = a1Var;
                                        bArr3 = bArr;
                                        obj3 = obj18;
                                        iF = i61;
                                        unsafe2 = unsafe6;
                                        j3Var4 = j3Var4;
                                        a1Var3 = a1Var4;
                                        int i417 = i11;
                                        iArr = iArr2;
                                        i4 = i417 == true ? 1 : 0;
                                        objArr = objArr2;
                                        i3 = i3;
                                        obj2 = obj3;
                                        unsafe = unsafe2;
                                        a1Var2 = a1Var3;
                                        iP = iP;
                                        i6 = iF;
                                        i5 = i10;
                                        bArr2 = bArr3;
                                    }
                                    break;
                                case 10:
                                    Object obj19 = obj5;
                                    unsafe2 = unsafe4;
                                    obj3 = obj19;
                                    bArr3 = bArr;
                                    a1Var3 = a1Var;
                                    int i63 = iF;
                                    i11 = i40 == true ? 1 : 0;
                                    i10 = i36;
                                    i7 = i41;
                                    if (z == 2) {
                                        int iA2 = b1.a(bArr3, i63, a1Var3);
                                        unsafe2.putObject(obj3, j, a1Var3.c);
                                        i37 |= i46;
                                        obj5 = obj3;
                                        unsafe4 = unsafe2;
                                        iD = iA2;
                                        bArr8 = bArr3;
                                        i2 = i2;
                                        a1Var8 = a1Var3;
                                        i35 = i7;
                                        iP = iP;
                                        i36 = i10;
                                        i38 = i11;
                                    } else {
                                        iF = i63;
                                        j3Var4 = j3Var4;
                                        int i418 = i11;
                                        iArr = iArr2;
                                        i4 = i418 == true ? 1 : 0;
                                        objArr = objArr2;
                                        i3 = i3;
                                        obj2 = obj3;
                                        unsafe = unsafe2;
                                        a1Var2 = a1Var3;
                                        iP = iP;
                                        i6 = iF;
                                        i5 = i10;
                                        bArr2 = bArr3;
                                    }
                                    break;
                                case 12:
                                    Object obj20 = obj5;
                                    unsafe2 = unsafe4;
                                    obj3 = obj20;
                                    bArr3 = bArr;
                                    a1Var3 = a1Var;
                                    i8 = iF;
                                    i9 = i40 == true ? 1 : 0;
                                    i10 = i36;
                                    i7 = i41;
                                    if (z == 0) {
                                        int iE7 = b1.e(bArr3, i8, a1Var3);
                                        int i64 = a1Var3.a;
                                        u1 u1VarS = o2Var.s(iP);
                                        if ((i44 & Integer.MIN_VALUE) == 0 || u1VarS == null || u1VarS.zza()) {
                                            unsafe2.putInt(obj3, j, i64);
                                            i37 |= i46;
                                        } else {
                                            s1 s1Var = (s1) obj3;
                                            j3 j3VarA = s1Var.zzc;
                                            if (j3VarA == j3Var4) {
                                                j3VarA = j3.a();
                                                s1Var.zzc = j3VarA;
                                            }
                                            j3VarA.b(i9 == true ? 1 : 0, Long.valueOf(i64));
                                        }
                                        obj5 = obj3;
                                        unsafe4 = unsafe2;
                                        iD = iE7;
                                        bArr8 = bArr3;
                                        i2 = i2;
                                        a1Var8 = a1Var3;
                                        i35 = i7;
                                        iP = iP;
                                        i36 = i10;
                                        i38 = i9 == true ? 1 : 0;
                                    } else {
                                        i11 = i9;
                                        iF = i8;
                                        int i419 = i11;
                                        iArr = iArr2;
                                        i4 = i419 == true ? 1 : 0;
                                        objArr = objArr2;
                                        i3 = i3;
                                        obj2 = obj3;
                                        unsafe = unsafe2;
                                        a1Var2 = a1Var3;
                                        iP = iP;
                                        i6 = iF;
                                        i5 = i10;
                                        bArr2 = bArr3;
                                    }
                                    break;
                                case 15:
                                    Object obj21 = obj5;
                                    unsafe2 = unsafe4;
                                    obj3 = obj21;
                                    bArr3 = bArr;
                                    a1Var3 = a1Var;
                                    i8 = iF;
                                    i9 = i40 == true ? 1 : 0;
                                    if (z == 0) {
                                        iE = b1.e(bArr3, i8, a1Var3);
                                        int i65 = a1Var3.a;
                                        unsafe2.putInt(obj3, j, (i65 >>> 1) ^ (-(i65 & 1)));
                                        i37 |= i46;
                                        obj5 = obj3;
                                        unsafe4 = unsafe2;
                                        byte[] bArr12 = bArr3;
                                        iD = iE;
                                        bArr8 = bArr12;
                                        a1Var8 = a1Var3;
                                        iP = iP;
                                        i38 = i9;
                                        i35 = i41;
                                    } else {
                                        i10 = i36;
                                        i7 = i41;
                                        i11 = i9;
                                        iF = i8;
                                        int i4110 = i11;
                                        iArr = iArr2;
                                        i4 = i4110 == true ? 1 : 0;
                                        objArr = objArr2;
                                        i3 = i3;
                                        obj2 = obj3;
                                        unsafe = unsafe2;
                                        a1Var2 = a1Var3;
                                        iP = iP;
                                        i6 = iF;
                                        i5 = i10;
                                        bArr2 = bArr3;
                                    }
                                    break;
                                case 16:
                                    bArr3 = bArr;
                                    a1Var3 = a1Var;
                                    i8 = iF;
                                    i9 = i40 == true ? 1 : 0;
                                    if (z == 0) {
                                        int iH4 = b1.h(bArr3, i8, a1Var3);
                                        unsafe4.putLong(obj5, j, g1.a(a1Var3.b));
                                        i37 |= i46;
                                        obj5 = obj5;
                                        unsafe4 = unsafe4;
                                        bArr8 = bArr3;
                                        a1Var8 = a1Var3;
                                        iD = iH4;
                                        iP = iP;
                                        i38 = i9;
                                        i35 = i41;
                                    } else {
                                        Object obj22 = obj5;
                                        unsafe2 = unsafe4;
                                        obj3 = obj22;
                                        i10 = i36;
                                        i7 = i41;
                                        i11 = i9;
                                        iF = i8;
                                        int i4111 = i11;
                                        iArr = iArr2;
                                        i4 = i4111 == true ? 1 : 0;
                                        objArr = objArr2;
                                        i3 = i3;
                                        obj2 = obj3;
                                        unsafe = unsafe2;
                                        a1Var2 = a1Var3;
                                        iP = iP;
                                        i6 = iF;
                                        i5 = i10;
                                        bArr2 = bArr3;
                                    }
                                    break;
                                default:
                                    if (z == 3) {
                                        Object objU2 = o2Var.u(iP, obj5);
                                        o2 o2Var2 = (o2) o2Var.t(iP);
                                        int i66 = iF;
                                        i9 = i40 == true ? 1 : 0;
                                        iE = o2Var2.m(objU2, bArr, i66, i2, (i41 << 3) | 4, a1Var);
                                        bArr3 = bArr;
                                        a1Var3 = a1Var;
                                        a1Var3.c = objU2;
                                        o2Var.g(iP, obj5, objU2);
                                        i37 |= i46;
                                        byte[] bArr13 = bArr3;
                                        iD = iE;
                                        bArr8 = bArr13;
                                        a1Var8 = a1Var3;
                                        iP = iP;
                                        i38 = i9;
                                        i35 = i41;
                                    } else {
                                        Object obj23 = obj5;
                                        unsafe2 = unsafe4;
                                        obj3 = obj23;
                                        bArr3 = bArr;
                                        a1Var3 = a1Var;
                                        j3Var4 = j3Var4;
                                        i11 = i40 == true ? 1 : 0;
                                        i10 = i36;
                                        i7 = i41;
                                        int i4112 = i11;
                                        iArr = iArr2;
                                        i4 = i4112 == true ? 1 : 0;
                                        objArr = objArr2;
                                        i3 = i3;
                                        obj2 = obj3;
                                        unsafe = unsafe2;
                                        a1Var2 = a1Var3;
                                        iP = iP;
                                        i6 = iF;
                                        i5 = i10;
                                        bArr2 = bArr3;
                                    }
                                    break;
                            }
                        } else {
                            Object obj24 = obj5;
                            Unsafe unsafe7 = unsafe4;
                            j3Var4 = j3Var4;
                            i5 = i36;
                            i7 = i41;
                            if (iQ != 27) {
                                int i67 = iF;
                                Object obj25 = obj24;
                                iArr = iArr2;
                                if (iQ <= 49) {
                                    i4 = i40 == true ? 1 : 0;
                                    long j3 = i44;
                                    Unsafe unsafe8 = l;
                                    v1 v1VarZzd = (v1) unsafe8.getObject(obj25, j);
                                    if (!v1VarZzd.zzc()) {
                                        int size = v1VarZzd.size();
                                        v1VarZzd = v1VarZzd.zzd(size == 0 ? 10 : size + size);
                                        unsafe8.putObject(obj25, j, v1VarZzd);
                                    }
                                    v1 v1Var = v1VarZzd;
                                    switch (iQ) {
                                        case 18:
                                        case ErrorCodes.TOO_MANY_MATCHING_METHODS_FOR_GETTING_INSTANCE /* 35 */:
                                            bArr6 = bArr;
                                            objArr = objArr2;
                                            a1Var = a1Var;
                                            unsafe = unsafe7;
                                            i18 = i37;
                                            i19 = i67;
                                            i2 = i2;
                                            if (z != 2) {
                                                if (z == 1) {
                                                    h1 h1Var = (h1) v1Var;
                                                    h1Var.b(Double.longBitsToDouble(b1.j(i19, bArr6)));
                                                    iE3 = i19 + 8;
                                                    while (iE3 < i2) {
                                                        int iE8 = b1.e(bArr6, iE3, a1Var);
                                                        if (i4 == a1Var.a) {
                                                            h1Var.b(Double.longBitsToDouble(b1.j(iE8, bArr6)));
                                                            iE3 = iE8 + 8;
                                                        }
                                                    }
                                                } else {
                                                    iD = i19;
                                                }
                                                if (iD != i19) {
                                                    a1Var8 = a1Var;
                                                    bArr8 = bArr6;
                                                    i35 = i7;
                                                    iP = iP;
                                                    i38 = i4 == true ? 1 : 0;
                                                    i36 = i5;
                                                    i37 = i18;
                                                    unsafe4 = unsafe;
                                                    i34 = 1;
                                                    obj5 = obj;
                                                } else {
                                                    obj2 = obj;
                                                    bArr2 = bArr6;
                                                    i6 = iD;
                                                    iP = iP;
                                                    i37 = i18;
                                                    a1Var2 = a1Var;
                                                }
                                            } else {
                                                h1 h1Var2 = (h1) v1Var;
                                                iE3 = b1.e(bArr6, i19, a1Var);
                                                int i68 = a1Var.a + iE3;
                                                while (iE3 < i68) {
                                                    h1Var2.b(Double.longBitsToDouble(b1.j(iE3, bArr6)));
                                                    iE3 += 8;
                                                }
                                                if (iE3 != i68) {
                                                    throw zzfb.zzf();
                                                }
                                            }
                                            iD = iE3;
                                            if (iD != i19) {
                                                a1Var8 = a1Var;
                                                bArr8 = bArr6;
                                                i35 = i7;
                                                iP = iP;
                                                i38 = i4 == true ? 1 : 0;
                                                i36 = i5;
                                                i37 = i18;
                                                unsafe4 = unsafe;
                                                i34 = 1;
                                                obj5 = obj;
                                            } else {
                                                obj2 = obj;
                                                bArr2 = bArr6;
                                                i6 = iD;
                                                iP = iP;
                                                i37 = i18;
                                                a1Var2 = a1Var;
                                            }
                                            break;
                                        case 19:
                                        case ErrorCodes.GETTING_INSTANCE_RETURN_TYPE_ERROR /* 36 */:
                                            bArr6 = bArr;
                                            objArr = objArr2;
                                            a1Var = a1Var;
                                            unsafe = unsafe7;
                                            i18 = i37;
                                            i19 = i67;
                                            i2 = i2;
                                            if (z != 2) {
                                                if (z == 5) {
                                                    o1 o1Var = (o1) v1Var;
                                                    o1Var.b(Float.intBitsToFloat(b1.b(bArr6, i19)));
                                                    iE3 = i19 + 4;
                                                    while (iE3 < i2) {
                                                        int iE9 = b1.e(bArr6, iE3, a1Var);
                                                        if (i4 == a1Var.a) {
                                                            o1Var.b(Float.intBitsToFloat(b1.b(bArr6, iE9)));
                                                            iE3 = iE9 + 4;
                                                        }
                                                    }
                                                } else {
                                                    iD = i19;
                                                }
                                                if (iD != i19) {
                                                    a1Var8 = a1Var;
                                                    bArr8 = bArr6;
                                                    i35 = i7;
                                                    iP = iP;
                                                    i38 = i4 == true ? 1 : 0;
                                                    i36 = i5;
                                                    i37 = i18;
                                                    unsafe4 = unsafe;
                                                    i34 = 1;
                                                    obj5 = obj;
                                                } else {
                                                    obj2 = obj;
                                                    bArr2 = bArr6;
                                                    i6 = iD;
                                                    iP = iP;
                                                    i37 = i18;
                                                    a1Var2 = a1Var;
                                                }
                                            } else {
                                                o1 o1Var2 = (o1) v1Var;
                                                iE3 = b1.e(bArr6, i19, a1Var);
                                                int i69 = a1Var.a + iE3;
                                                while (iE3 < i69) {
                                                    o1Var2.b(Float.intBitsToFloat(b1.b(bArr6, iE3)));
                                                    iE3 += 4;
                                                }
                                                if (iE3 != i69) {
                                                    throw zzfb.zzf();
                                                }
                                            }
                                            iD = iE3;
                                            if (iD != i19) {
                                                a1Var8 = a1Var;
                                                bArr8 = bArr6;
                                                i35 = i7;
                                                iP = iP;
                                                i38 = i4 == true ? 1 : 0;
                                                i36 = i5;
                                                i37 = i18;
                                                unsafe4 = unsafe;
                                                i34 = 1;
                                                obj5 = obj;
                                            } else {
                                                obj2 = obj;
                                                bArr2 = bArr6;
                                                i6 = iD;
                                                iP = iP;
                                                i37 = i18;
                                                a1Var2 = a1Var;
                                            }
                                            break;
                                        case 20:
                                        case 21:
                                        case ErrorCodes.GETTING_INSTANCE_METHOD_NOT_FOUND /* 37 */:
                                        case ErrorCodes.METHOD_GET_INSTANCE_NOT_STATIC /* 38 */:
                                            bArr6 = bArr;
                                            objArr = objArr2;
                                            a1Var = a1Var;
                                            unsafe = unsafe7;
                                            i18 = i37;
                                            i19 = i67;
                                            i2 = i2;
                                            if (z != 2) {
                                                if (z == 0) {
                                                    c2 c2Var = (c2) v1Var;
                                                    iE3 = b1.h(bArr6, i19, a1Var);
                                                    c2Var.b(a1Var.b);
                                                    while (iE3 < i2) {
                                                        int iE10 = b1.e(bArr6, iE3, a1Var);
                                                        if (i4 == a1Var.a) {
                                                            iE3 = b1.h(bArr6, iE10, a1Var);
                                                            c2Var.b(a1Var.b);
                                                        }
                                                    }
                                                } else {
                                                    iD = i19;
                                                }
                                                if (iD != i19) {
                                                    a1Var8 = a1Var;
                                                    bArr8 = bArr6;
                                                    i35 = i7;
                                                    iP = iP;
                                                    i38 = i4 == true ? 1 : 0;
                                                    i36 = i5;
                                                    i37 = i18;
                                                    unsafe4 = unsafe;
                                                    i34 = 1;
                                                    obj5 = obj;
                                                } else {
                                                    obj2 = obj;
                                                    bArr2 = bArr6;
                                                    i6 = iD;
                                                    iP = iP;
                                                    i37 = i18;
                                                    a1Var2 = a1Var;
                                                }
                                            } else {
                                                c2 c2Var2 = (c2) v1Var;
                                                iE3 = b1.e(bArr6, i19, a1Var);
                                                int i70 = a1Var.a + iE3;
                                                while (iE3 < i70) {
                                                    iE3 = b1.h(bArr6, iE3, a1Var);
                                                    c2Var2.b(a1Var.b);
                                                }
                                                if (iE3 != i70) {
                                                    throw zzfb.zzf();
                                                }
                                            }
                                            iD = iE3;
                                            if (iD != i19) {
                                                a1Var8 = a1Var;
                                                bArr8 = bArr6;
                                                i35 = i7;
                                                iP = iP;
                                                i38 = i4 == true ? 1 : 0;
                                                i36 = i5;
                                                i37 = i18;
                                                unsafe4 = unsafe;
                                                i34 = 1;
                                                obj5 = obj;
                                            } else {
                                                obj2 = obj;
                                                bArr2 = bArr6;
                                                i6 = iD;
                                                iP = iP;
                                                i37 = i18;
                                                a1Var2 = a1Var;
                                            }
                                            break;
                                        case 22:
                                        case 29:
                                        case ErrorCodes.ILLEGAL_PARAMETER_VALUE /* 39 */:
                                        case 43:
                                            bArr6 = bArr;
                                            objArr = objArr2;
                                            a1Var5 = a1Var;
                                            unsafe = unsafe7;
                                            i18 = i37;
                                            i20 = i67;
                                            i2 = i2;
                                            if (z != 2) {
                                                if (z == 0) {
                                                    i19 = i20;
                                                    iE3 = b1.g(i4 == true ? 1 : 0, bArr6, i20, i2, v1Var, a1Var5);
                                                    a1Var = a1Var5;
                                                    i2 = i2;
                                                    iD = iE3;
                                                    if (iD != i19) {
                                                        a1Var8 = a1Var;
                                                        bArr8 = bArr6;
                                                        i35 = i7;
                                                        iP = iP;
                                                        i38 = i4 == true ? 1 : 0;
                                                        i36 = i5;
                                                        i37 = i18;
                                                        unsafe4 = unsafe;
                                                        i34 = 1;
                                                        obj5 = obj;
                                                    } else {
                                                        obj2 = obj;
                                                        bArr2 = bArr6;
                                                        i6 = iD;
                                                        iP = iP;
                                                        i37 = i18;
                                                        a1Var2 = a1Var;
                                                    }
                                                }
                                                i19 = i20;
                                                a1Var = a1Var5;
                                                iD = i19;
                                                if (iD != i19) {
                                                    a1Var8 = a1Var;
                                                    bArr8 = bArr6;
                                                    i35 = i7;
                                                    iP = iP;
                                                    i38 = i4 == true ? 1 : 0;
                                                    i36 = i5;
                                                    i37 = i18;
                                                    unsafe4 = unsafe;
                                                    i34 = 1;
                                                    obj5 = obj;
                                                } else {
                                                    obj2 = obj;
                                                    bArr2 = bArr6;
                                                    i6 = iD;
                                                    iP = iP;
                                                    i37 = i18;
                                                    a1Var2 = a1Var;
                                                }
                                                break;
                                            } else {
                                                t1 t1Var = (t1) v1Var;
                                                iE4 = b1.e(bArr6, i20, a1Var5);
                                                int i72 = a1Var5.a + iE4;
                                                while (iE4 < i72) {
                                                    iE4 = b1.e(bArr6, iE4, a1Var5);
                                                    t1Var.b(a1Var5.a);
                                                }
                                                if (iE4 != i72) {
                                                    throw zzfb.zzf();
                                                }
                                                a1 a1Var9 = a1Var5;
                                                iD = iE4;
                                                a1Var = a1Var9;
                                                i19 = i20;
                                                if (iD != i19) {
                                                    a1Var8 = a1Var;
                                                    bArr8 = bArr6;
                                                    i35 = i7;
                                                    iP = iP;
                                                    i38 = i4 == true ? 1 : 0;
                                                    i36 = i5;
                                                    i37 = i18;
                                                    unsafe4 = unsafe;
                                                    i34 = 1;
                                                    obj5 = obj;
                                                } else {
                                                    obj2 = obj;
                                                    bArr2 = bArr6;
                                                    i6 = iD;
                                                    iP = iP;
                                                    i37 = i18;
                                                    a1Var2 = a1Var;
                                                }
                                            }
                                            break;
                                        case 23:
                                        case 32:
                                        case ErrorCodes.DEFAULT_CALL_METHOD_PARAM_NULL /* 40 */:
                                        case 46:
                                            bArr6 = bArr;
                                            objArr = objArr2;
                                            a1Var5 = a1Var;
                                            unsafe = unsafe7;
                                            i18 = i37;
                                            i20 = i67;
                                            i2 = i2;
                                            if (z != 2) {
                                                if (z == 1) {
                                                    c2 c2Var3 = (c2) v1Var;
                                                    c2Var3.b(b1.j(i20, bArr6));
                                                    i21 = i20 + 8;
                                                    while (i21 < i2) {
                                                        int iE11 = b1.e(bArr6, i21, a1Var5);
                                                        if (i4 != a1Var5.a) {
                                                            a1Var = a1Var5;
                                                            iD = i21;
                                                            i19 = i20;
                                                            if (iD != i19) {
                                                                a1Var8 = a1Var;
                                                                bArr8 = bArr6;
                                                                i35 = i7;
                                                                iP = iP;
                                                                i38 = i4 == true ? 1 : 0;
                                                                i36 = i5;
                                                                i37 = i18;
                                                                unsafe4 = unsafe;
                                                                i34 = 1;
                                                                obj5 = obj;
                                                            } else {
                                                                obj2 = obj;
                                                                bArr2 = bArr6;
                                                                i6 = iD;
                                                                iP = iP;
                                                                i37 = i18;
                                                                a1Var2 = a1Var;
                                                            }
                                                        } else {
                                                            c2Var3.b(b1.j(iE11, bArr6));
                                                            i21 = iE11 + 8;
                                                        }
                                                        break;
                                                    }
                                                    a1Var = a1Var5;
                                                    iD = i21;
                                                    i19 = i20;
                                                    if (iD != i19) {
                                                        a1Var8 = a1Var;
                                                        bArr8 = bArr6;
                                                        i35 = i7;
                                                        iP = iP;
                                                        i38 = i4 == true ? 1 : 0;
                                                        i36 = i5;
                                                        i37 = i18;
                                                        unsafe4 = unsafe;
                                                        i34 = 1;
                                                        obj5 = obj;
                                                    } else {
                                                        obj2 = obj;
                                                        bArr2 = bArr6;
                                                        i6 = iD;
                                                        iP = iP;
                                                        i37 = i18;
                                                        a1Var2 = a1Var;
                                                    }
                                                }
                                                i19 = i20;
                                                a1Var = a1Var5;
                                                iD = i19;
                                                if (iD != i19) {
                                                    a1Var8 = a1Var;
                                                    bArr8 = bArr6;
                                                    i35 = i7;
                                                    iP = iP;
                                                    i38 = i4 == true ? 1 : 0;
                                                    i36 = i5;
                                                    i37 = i18;
                                                    unsafe4 = unsafe;
                                                    i34 = 1;
                                                    obj5 = obj;
                                                } else {
                                                    obj2 = obj;
                                                    bArr2 = bArr6;
                                                    i6 = iD;
                                                    iP = iP;
                                                    i37 = i18;
                                                    a1Var2 = a1Var;
                                                }
                                                break;
                                            } else {
                                                c2 c2Var4 = (c2) v1Var;
                                                iE4 = b1.e(bArr6, i20, a1Var5);
                                                int i73 = a1Var5.a + iE4;
                                                while (iE4 < i73) {
                                                    c2Var4.b(b1.j(iE4, bArr6));
                                                    iE4 += 8;
                                                }
                                                if (iE4 != i73) {
                                                    throw zzfb.zzf();
                                                }
                                                a1 a1Var10 = a1Var5;
                                                iD = iE4;
                                                a1Var = a1Var10;
                                                i19 = i20;
                                                if (iD != i19) {
                                                    a1Var8 = a1Var;
                                                    bArr8 = bArr6;
                                                    i35 = i7;
                                                    iP = iP;
                                                    i38 = i4 == true ? 1 : 0;
                                                    i36 = i5;
                                                    i37 = i18;
                                                    unsafe4 = unsafe;
                                                    i34 = 1;
                                                    obj5 = obj;
                                                } else {
                                                    obj2 = obj;
                                                    bArr2 = bArr6;
                                                    i6 = iD;
                                                    iP = iP;
                                                    i37 = i18;
                                                    a1Var2 = a1Var;
                                                }
                                            }
                                            break;
                                        case 24:
                                        case 31:
                                        case ErrorCodes.DEFAULT_CALL_METHOD_ERROR /* 41 */:
                                        case 45:
                                            bArr6 = bArr;
                                            objArr = objArr2;
                                            a1Var5 = a1Var;
                                            unsafe = unsafe7;
                                            i18 = i37;
                                            i20 = i67;
                                            i2 = i2;
                                            if (z != 2) {
                                                if (z == 5) {
                                                    t1 t1Var2 = (t1) v1Var;
                                                    t1Var2.b(b1.b(bArr6, i20));
                                                    i21 = i20 + 4;
                                                    while (i21 < i2) {
                                                        int iE12 = b1.e(bArr6, i21, a1Var5);
                                                        if (i4 != a1Var5.a) {
                                                            a1Var = a1Var5;
                                                            iD = i21;
                                                            i19 = i20;
                                                            if (iD != i19) {
                                                                a1Var8 = a1Var;
                                                                bArr8 = bArr6;
                                                                i35 = i7;
                                                                iP = iP;
                                                                i38 = i4 == true ? 1 : 0;
                                                                i36 = i5;
                                                                i37 = i18;
                                                                unsafe4 = unsafe;
                                                                i34 = 1;
                                                                obj5 = obj;
                                                            } else {
                                                                obj2 = obj;
                                                                bArr2 = bArr6;
                                                                i6 = iD;
                                                                iP = iP;
                                                                i37 = i18;
                                                                a1Var2 = a1Var;
                                                            }
                                                        } else {
                                                            t1Var2.b(b1.b(bArr6, iE12));
                                                            i21 = iE12 + 4;
                                                        }
                                                        break;
                                                    }
                                                    a1Var = a1Var5;
                                                    iD = i21;
                                                    i19 = i20;
                                                    if (iD != i19) {
                                                        a1Var8 = a1Var;
                                                        bArr8 = bArr6;
                                                        i35 = i7;
                                                        iP = iP;
                                                        i38 = i4 == true ? 1 : 0;
                                                        i36 = i5;
                                                        i37 = i18;
                                                        unsafe4 = unsafe;
                                                        i34 = 1;
                                                        obj5 = obj;
                                                    } else {
                                                        obj2 = obj;
                                                        bArr2 = bArr6;
                                                        i6 = iD;
                                                        iP = iP;
                                                        i37 = i18;
                                                        a1Var2 = a1Var;
                                                    }
                                                }
                                                i19 = i20;
                                                a1Var = a1Var5;
                                                iD = i19;
                                                if (iD != i19) {
                                                    a1Var8 = a1Var;
                                                    bArr8 = bArr6;
                                                    i35 = i7;
                                                    iP = iP;
                                                    i38 = i4 == true ? 1 : 0;
                                                    i36 = i5;
                                                    i37 = i18;
                                                    unsafe4 = unsafe;
                                                    i34 = 1;
                                                    obj5 = obj;
                                                } else {
                                                    obj2 = obj;
                                                    bArr2 = bArr6;
                                                    i6 = iD;
                                                    iP = iP;
                                                    i37 = i18;
                                                    a1Var2 = a1Var;
                                                }
                                                break;
                                            } else {
                                                t1 t1Var3 = (t1) v1Var;
                                                iE4 = b1.e(bArr6, i20, a1Var5);
                                                int i74 = a1Var5.a + iE4;
                                                while (iE4 < i74) {
                                                    t1Var3.b(b1.b(bArr6, iE4));
                                                    iE4 += 4;
                                                }
                                                if (iE4 != i74) {
                                                    throw zzfb.zzf();
                                                }
                                                a1 a1Var11 = a1Var5;
                                                iD = iE4;
                                                a1Var = a1Var11;
                                                i19 = i20;
                                                if (iD != i19) {
                                                    a1Var8 = a1Var;
                                                    bArr8 = bArr6;
                                                    i35 = i7;
                                                    iP = iP;
                                                    i38 = i4 == true ? 1 : 0;
                                                    i36 = i5;
                                                    i37 = i18;
                                                    unsafe4 = unsafe;
                                                    i34 = 1;
                                                    obj5 = obj;
                                                } else {
                                                    obj2 = obj;
                                                    bArr2 = bArr6;
                                                    i6 = iD;
                                                    iP = iP;
                                                    i37 = i18;
                                                    a1Var2 = a1Var;
                                                }
                                            }
                                            break;
                                        case 25:
                                        case 42:
                                            bArr6 = bArr;
                                            objArr = objArr2;
                                            a1Var5 = a1Var;
                                            unsafe = unsafe7;
                                            i18 = i37;
                                            i20 = i67;
                                            i2 = i2;
                                            if (z != 2) {
                                                if (z == 0) {
                                                    c1 c1Var = (c1) v1Var;
                                                    iE4 = b1.h(bArr6, i20, a1Var5);
                                                    c1Var.b(a1Var5.b != 0);
                                                    while (iE4 < i2) {
                                                        int iE13 = b1.e(bArr6, iE4, a1Var5);
                                                        if (i4 == a1Var5.a) {
                                                            iE4 = b1.h(bArr6, iE13, a1Var5);
                                                            c1Var.b(a1Var5.b != 0);
                                                        }
                                                    }
                                                }
                                                i19 = i20;
                                                a1Var = a1Var5;
                                                iD = i19;
                                                if (iD != i19) {
                                                    a1Var8 = a1Var;
                                                    bArr8 = bArr6;
                                                    i35 = i7;
                                                    iP = iP;
                                                    i38 = i4 == true ? 1 : 0;
                                                    i36 = i5;
                                                    i37 = i18;
                                                    unsafe4 = unsafe;
                                                    i34 = 1;
                                                    obj5 = obj;
                                                } else {
                                                    obj2 = obj;
                                                    bArr2 = bArr6;
                                                    i6 = iD;
                                                    iP = iP;
                                                    i37 = i18;
                                                    a1Var2 = a1Var;
                                                }
                                            } else {
                                                c1 c1Var2 = (c1) v1Var;
                                                iE4 = b1.e(bArr6, i20, a1Var5);
                                                int i75 = a1Var5.a + iE4;
                                                while (iE4 < i75) {
                                                    iE4 = b1.h(bArr6, iE4, a1Var5);
                                                    c1Var2.b(a1Var5.b != 0);
                                                }
                                                if (iE4 != i75) {
                                                    throw zzfb.zzf();
                                                }
                                            }
                                            a1 a1Var12 = a1Var5;
                                            iD = iE4;
                                            a1Var = a1Var12;
                                            i19 = i20;
                                            if (iD != i19) {
                                                a1Var8 = a1Var;
                                                bArr8 = bArr6;
                                                i35 = i7;
                                                iP = iP;
                                                i38 = i4 == true ? 1 : 0;
                                                i36 = i5;
                                                i37 = i18;
                                                unsafe4 = unsafe;
                                                i34 = 1;
                                                obj5 = obj;
                                            } else {
                                                obj2 = obj;
                                                bArr2 = bArr6;
                                                i6 = iD;
                                                iP = iP;
                                                i37 = i18;
                                                a1Var2 = a1Var;
                                            }
                                            break;
                                        case 26:
                                            bArr6 = bArr;
                                            objArr = objArr2;
                                            a1Var5 = a1Var;
                                            unsafe = unsafe7;
                                            i18 = i37;
                                            i20 = i67;
                                            i2 = i2;
                                            if (z == 2) {
                                                if ((j3 & 536870912) == 0) {
                                                    iE4 = b1.e(bArr6, i20, a1Var5);
                                                    int i76 = a1Var5.a;
                                                    if (i76 < 0) {
                                                        throw zzfb.zzc();
                                                    }
                                                    if (i76 == 0) {
                                                        v1Var.add("");
                                                    } else {
                                                        v1Var.add(new String(bArr6, iE4, i76, w1.a));
                                                        iE4 += i76;
                                                    }
                                                    while (iE4 < i2) {
                                                        int iE14 = b1.e(bArr6, iE4, a1Var5);
                                                        if (i4 == a1Var5.a) {
                                                            iE4 = b1.e(bArr6, iE14, a1Var5);
                                                            int i77 = a1Var5.a;
                                                            if (i77 < 0) {
                                                                throw zzfb.zzc();
                                                            }
                                                            if (i77 == 0) {
                                                                v1Var.add("");
                                                            } else {
                                                                v1Var.add(new String(bArr6, iE4, i77, w1.a));
                                                                iE4 += i77;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    iE4 = b1.e(bArr6, i20, a1Var5);
                                                    int i78 = a1Var5.a;
                                                    if (i78 < 0) {
                                                        throw zzfb.zzc();
                                                    }
                                                    if (i78 == 0) {
                                                        v1Var.add("");
                                                    } else {
                                                        int i79 = iE4 + i78;
                                                        w3.a.getClass();
                                                        if (!u3.a(bArr6, iE4, i79)) {
                                                            throw zzfb.zzb();
                                                        }
                                                        v1Var.add(new String(bArr6, iE4, i78, w1.a));
                                                        iE4 = i79;
                                                    }
                                                    while (iE4 < i2) {
                                                        int iE15 = b1.e(bArr6, iE4, a1Var5);
                                                        if (i4 == a1Var5.a) {
                                                            iE4 = b1.e(bArr6, iE15, a1Var5);
                                                            int i80 = a1Var5.a;
                                                            if (i80 < 0) {
                                                                throw zzfb.zzc();
                                                            }
                                                            if (i80 == 0) {
                                                                v1Var.add("");
                                                            } else {
                                                                int i81 = iE4 + i80;
                                                                w3.a.getClass();
                                                                if (!u3.a(bArr6, iE4, i81)) {
                                                                    throw zzfb.zzb();
                                                                }
                                                                v1Var.add(new String(bArr6, iE4, i80, w1.a));
                                                                iE4 = i81;
                                                            }
                                                        }
                                                    }
                                                }
                                                a1 a1Var13 = a1Var5;
                                                iD = iE4;
                                                a1Var = a1Var13;
                                                i19 = i20;
                                                if (iD != i19) {
                                                    a1Var8 = a1Var;
                                                    bArr8 = bArr6;
                                                    i35 = i7;
                                                    iP = iP;
                                                    i38 = i4 == true ? 1 : 0;
                                                    i36 = i5;
                                                    i37 = i18;
                                                    unsafe4 = unsafe;
                                                    i34 = 1;
                                                    obj5 = obj;
                                                } else {
                                                    obj2 = obj;
                                                    bArr2 = bArr6;
                                                    i6 = iD;
                                                    iP = iP;
                                                    i37 = i18;
                                                    a1Var2 = a1Var;
                                                }
                                            }
                                            i19 = i20;
                                            a1Var = a1Var5;
                                            iD = i19;
                                            if (iD != i19) {
                                                a1Var8 = a1Var;
                                                bArr8 = bArr6;
                                                i35 = i7;
                                                iP = iP;
                                                i38 = i4 == true ? 1 : 0;
                                                i36 = i5;
                                                i37 = i18;
                                                unsafe4 = unsafe;
                                                i34 = 1;
                                                obj5 = obj;
                                            } else {
                                                obj2 = obj;
                                                bArr2 = bArr6;
                                                i6 = iD;
                                                iP = iP;
                                                i37 = i18;
                                                a1Var2 = a1Var;
                                            }
                                            break;
                                        case 27:
                                            bArr6 = bArr;
                                            objArr = objArr2;
                                            unsafe = unsafe7;
                                            i18 = i37;
                                            i20 = i67;
                                            i2 = i2;
                                            int i82 = iP;
                                            if (z == 2) {
                                                i4 = i4 == true ? 1 : 0;
                                                iP = i82;
                                                iD = b1.c(o2Var.t(iP), i4 == true ? 1 : 0, bArr6, i20, i2, v1Var, a1Var);
                                                a1Var = a1Var;
                                                bArr6 = bArr6;
                                                i19 = i20;
                                                if (iD != i19) {
                                                    a1Var8 = a1Var;
                                                    bArr8 = bArr6;
                                                    i35 = i7;
                                                    iP = iP;
                                                    i38 = i4 == true ? 1 : 0;
                                                    i36 = i5;
                                                    i37 = i18;
                                                    unsafe4 = unsafe;
                                                    i34 = 1;
                                                    obj5 = obj;
                                                } else {
                                                    obj2 = obj;
                                                    bArr2 = bArr6;
                                                    i6 = iD;
                                                    iP = iP;
                                                    i37 = i18;
                                                    a1Var2 = a1Var;
                                                }
                                            } else {
                                                iP = i82;
                                                i4 = i4 == true ? 1 : 0;
                                                i19 = i20;
                                                a1Var = a1Var;
                                                iD = i19;
                                                if (iD != i19) {
                                                    a1Var8 = a1Var;
                                                    bArr8 = bArr6;
                                                    i35 = i7;
                                                    iP = iP;
                                                    i38 = i4 == true ? 1 : 0;
                                                    i36 = i5;
                                                    i37 = i18;
                                                    unsafe4 = unsafe;
                                                    i34 = 1;
                                                    obj5 = obj;
                                                } else {
                                                    obj2 = obj;
                                                    bArr2 = bArr6;
                                                    i6 = iD;
                                                    iP = iP;
                                                    i37 = i18;
                                                    a1Var2 = a1Var;
                                                }
                                            }
                                            break;
                                        case 28:
                                            bArr6 = bArr;
                                            objArr = objArr2;
                                            unsafe = unsafe7;
                                            i18 = i37;
                                            i2 = i2;
                                            int i83 = iP;
                                            if (z == 2) {
                                                int iE16 = b1.e(bArr6, i67, a1Var);
                                                int i84 = a1Var.a;
                                                if (i84 < 0) {
                                                    throw zzfb.zzc();
                                                }
                                                if (i84 > bArr6.length - iE16) {
                                                    throw zzfb.zzf();
                                                }
                                                if (i84 == 0) {
                                                    v1Var.add(zzef.zzb);
                                                } else {
                                                    v1Var.add(zzef.zzk(bArr6, iE16, i84));
                                                    iE16 += i84;
                                                }
                                                while (iE16 < i2) {
                                                    int iE17 = b1.e(bArr6, iE16, a1Var);
                                                    if (i4 == a1Var.a) {
                                                        iE16 = b1.e(bArr6, iE17, a1Var);
                                                        int i85 = a1Var.a;
                                                        if (i85 < 0) {
                                                            throw zzfb.zzc();
                                                        }
                                                        if (i85 > bArr6.length - iE16) {
                                                            throw zzfb.zzf();
                                                        }
                                                        if (i85 == 0) {
                                                            v1Var.add(zzef.zzb);
                                                        } else {
                                                            v1Var.add(zzef.zzk(bArr6, iE16, i85));
                                                            iE16 += i85;
                                                        }
                                                    } else {
                                                        i4 = i4 == true ? 1 : 0;
                                                        iD = iE16;
                                                        i19 = i67;
                                                        a1Var = a1Var;
                                                        iP = i83;
                                                    }
                                                }
                                                i4 = i4 == true ? 1 : 0;
                                                iD = iE16;
                                                i19 = i67;
                                                a1Var = a1Var;
                                                iP = i83;
                                            } else {
                                                i4 = i4 == true ? 1 : 0;
                                                i19 = i67;
                                                a1Var = a1Var;
                                                iP = i83;
                                                iD = i19;
                                            }
                                            if (iD != i19) {
                                                a1Var8 = a1Var;
                                                bArr8 = bArr6;
                                                i35 = i7;
                                                iP = iP;
                                                i38 = i4 == true ? 1 : 0;
                                                i36 = i5;
                                                i37 = i18;
                                                unsafe4 = unsafe;
                                                i34 = 1;
                                                obj5 = obj;
                                            } else {
                                                obj2 = obj;
                                                bArr2 = bArr6;
                                                i6 = iD;
                                                iP = iP;
                                                i37 = i18;
                                                a1Var2 = a1Var;
                                            }
                                            break;
                                        case 30:
                                        case 44:
                                            bArr7 = bArr;
                                            objArr = objArr2;
                                            a1Var6 = a1Var;
                                            unsafe = unsafe7;
                                            i18 = i37;
                                            i2 = i2;
                                            i22 = i4 == true ? 1 : 0;
                                            i23 = i67;
                                            if (z != 2) {
                                                if (z == 0) {
                                                    bArr6 = bArr7;
                                                    i24 = i22 == true ? 1 : 0;
                                                    iG = b1.g(i24 == true ? 1 : 0, bArr6, i23, i2, v1Var, a1Var6);
                                                    i2 = i2;
                                                    i25 = i23;
                                                }
                                                a1Var = a1Var6;
                                                bArr6 = bArr7;
                                                i19 = i23;
                                                i4 = i22;
                                                iD = i19;
                                                if (iD != i19) {
                                                    a1Var8 = a1Var;
                                                    bArr8 = bArr6;
                                                    i35 = i7;
                                                    iP = iP;
                                                    i38 = i4 == true ? 1 : 0;
                                                    i36 = i5;
                                                    i37 = i18;
                                                    unsafe4 = unsafe;
                                                    i34 = 1;
                                                    obj5 = obj;
                                                } else {
                                                    obj2 = obj;
                                                    bArr2 = bArr6;
                                                    i6 = iD;
                                                    iP = iP;
                                                    i37 = i18;
                                                    a1Var2 = a1Var;
                                                }
                                            } else {
                                                t1 t1Var4 = (t1) v1Var;
                                                int iE18 = b1.e(bArr7, i23, a1Var6);
                                                int i86 = a1Var6.a + iE18;
                                                while (iE18 < i86) {
                                                    iE18 = b1.e(bArr7, iE18, a1Var6);
                                                    t1Var4.b(a1Var6.a);
                                                }
                                                if (iE18 != i86) {
                                                    throw zzfb.zzf();
                                                }
                                                iG = iE18;
                                                bArr6 = bArr7;
                                                i25 = i23;
                                                i24 = i22 == true ? 1 : 0;
                                            }
                                            u1 u1VarS2 = o2Var.s(iP);
                                            Class cls = x2.a;
                                            if (u1VarS2 != null) {
                                                int size2 = v1Var.size();
                                                j3 j3VarA2 = null;
                                                int i87 = 0;
                                                int i88 = 0;
                                                while (i87 < size2) {
                                                    u1 u1Var = u1VarS2;
                                                    Integer num = (Integer) v1Var.get(i87);
                                                    int i89 = iG;
                                                    int iIntValue = num.intValue();
                                                    if (u1Var.zza()) {
                                                        if (i87 != i88) {
                                                            v1Var.set(i88, num);
                                                        }
                                                        i88++;
                                                        j3Var = j3VarA2;
                                                    } else {
                                                        i3 i3Var = o2Var.j;
                                                        if (j3VarA2 == null) {
                                                            j3VarA2 = i3Var.a(obj25);
                                                        }
                                                        j3Var = j3VarA2;
                                                        i3Var.d(j3Var, i7, iIntValue);
                                                    }
                                                    obj25 = obj;
                                                    iP = iP;
                                                    iG = i89;
                                                    j3VarA2 = j3Var;
                                                    i87++;
                                                    u1VarS2 = u1Var;
                                                }
                                                i26 = iG;
                                                i27 = iP;
                                                if (i88 != size2) {
                                                    v1Var.subList(i88, size2).clear();
                                                }
                                            } else {
                                                i26 = iG;
                                                i27 = iP;
                                            }
                                            i4 = i24;
                                            i19 = i25;
                                            a1Var = a1Var6;
                                            iP = i27;
                                            iD = i26;
                                            if (iD != i19) {
                                                a1Var8 = a1Var;
                                                bArr8 = bArr6;
                                                i35 = i7;
                                                iP = iP;
                                                i38 = i4 == true ? 1 : 0;
                                                i36 = i5;
                                                i37 = i18;
                                                unsafe4 = unsafe;
                                                i34 = 1;
                                                obj5 = obj;
                                            } else {
                                                obj2 = obj;
                                                bArr2 = bArr6;
                                                i6 = iD;
                                                iP = iP;
                                                i37 = i18;
                                                a1Var2 = a1Var;
                                            }
                                            break;
                                        case ErrorCodes.DECODE_DEFAULT_REMOTE_ERROR /* 33 */:
                                        case 47:
                                            bArr7 = bArr;
                                            objArr = objArr2;
                                            a1Var6 = a1Var;
                                            unsafe = unsafe7;
                                            i18 = i37;
                                            i2 = i2;
                                            i22 = i4 == true ? 1 : 0;
                                            i23 = i67;
                                            if (z != 2) {
                                                if (z == 0) {
                                                    t1 t1Var5 = (t1) v1Var;
                                                    iE5 = b1.e(bArr7, i23, a1Var6);
                                                    int i90 = a1Var6.a;
                                                    t1Var5.b((i90 >>> 1) ^ (-(i90 & 1)));
                                                    while (iE5 < i2) {
                                                        int iE19 = b1.e(bArr7, iE5, a1Var6);
                                                        if (i22 == a1Var6.a) {
                                                            iE5 = b1.e(bArr7, iE19, a1Var6);
                                                            int i91 = a1Var6.a;
                                                            t1Var5.b((i91 >>> 1) ^ (-(i91 & 1)));
                                                        }
                                                    }
                                                }
                                                a1Var = a1Var6;
                                                bArr6 = bArr7;
                                                i19 = i23;
                                                i4 = i22;
                                                iD = i19;
                                                if (iD != i19) {
                                                    a1Var8 = a1Var;
                                                    bArr8 = bArr6;
                                                    i35 = i7;
                                                    iP = iP;
                                                    i38 = i4 == true ? 1 : 0;
                                                    i36 = i5;
                                                    i37 = i18;
                                                    unsafe4 = unsafe;
                                                    i34 = 1;
                                                    obj5 = obj;
                                                } else {
                                                    obj2 = obj;
                                                    bArr2 = bArr6;
                                                    i6 = iD;
                                                    iP = iP;
                                                    i37 = i18;
                                                    a1Var2 = a1Var;
                                                }
                                            } else {
                                                t1 t1Var6 = (t1) v1Var;
                                                iE5 = b1.e(bArr7, i23, a1Var6);
                                                int i92 = a1Var6.a + iE5;
                                                while (iE5 < i92) {
                                                    iE5 = b1.e(bArr7, iE5, a1Var6);
                                                    int i93 = a1Var6.a;
                                                    t1Var6.b((i93 >>> 1) ^ (-(i93 & 1)));
                                                }
                                                if (iE5 != i92) {
                                                    throw zzfb.zzf();
                                                }
                                            }
                                            bArr6 = bArr7;
                                            i19 = i23;
                                            i4 = i22;
                                            iD = iE5;
                                            a1Var = a1Var6;
                                            if (iD != i19) {
                                                a1Var8 = a1Var;
                                                bArr8 = bArr6;
                                                i35 = i7;
                                                iP = iP;
                                                i38 = i4 == true ? 1 : 0;
                                                i36 = i5;
                                                i37 = i18;
                                                unsafe4 = unsafe;
                                                i34 = 1;
                                                obj5 = obj;
                                            } else {
                                                obj2 = obj;
                                                bArr2 = bArr6;
                                                i6 = iD;
                                                iP = iP;
                                                i37 = i18;
                                                a1Var2 = a1Var;
                                            }
                                            break;
                                        case 34:
                                        case 48:
                                            bArr7 = bArr;
                                            objArr = objArr2;
                                            a1Var6 = a1Var;
                                            unsafe = unsafe7;
                                            i18 = i37;
                                            i2 = i2;
                                            i22 = i4 == true ? 1 : 0;
                                            i23 = i67;
                                            if (z != 2) {
                                                if (z == 0) {
                                                    c2 c2Var5 = (c2) v1Var;
                                                    iE5 = b1.h(bArr7, i23, a1Var6);
                                                    c2Var5.b(g1.a(a1Var6.b));
                                                    while (iE5 < i2) {
                                                        int iE20 = b1.e(bArr7, iE5, a1Var6);
                                                        if (i22 == a1Var6.a) {
                                                            iE5 = b1.h(bArr7, iE20, a1Var6);
                                                            c2Var5.b(g1.a(a1Var6.b));
                                                        }
                                                    }
                                                }
                                                a1Var = a1Var6;
                                                bArr6 = bArr7;
                                                i19 = i23;
                                                i4 = i22;
                                                iD = i19;
                                                if (iD != i19) {
                                                    a1Var8 = a1Var;
                                                    bArr8 = bArr6;
                                                    i35 = i7;
                                                    iP = iP;
                                                    i38 = i4 == true ? 1 : 0;
                                                    i36 = i5;
                                                    i37 = i18;
                                                    unsafe4 = unsafe;
                                                    i34 = 1;
                                                    obj5 = obj;
                                                } else {
                                                    obj2 = obj;
                                                    bArr2 = bArr6;
                                                    i6 = iD;
                                                    iP = iP;
                                                    i37 = i18;
                                                    a1Var2 = a1Var;
                                                }
                                            } else {
                                                c2 c2Var6 = (c2) v1Var;
                                                iE5 = b1.e(bArr7, i23, a1Var6);
                                                int i94 = a1Var6.a + iE5;
                                                while (iE5 < i94) {
                                                    iE5 = b1.h(bArr7, iE5, a1Var6);
                                                    c2Var6.b(g1.a(a1Var6.b));
                                                }
                                                if (iE5 != i94) {
                                                    throw zzfb.zzf();
                                                }
                                            }
                                            bArr6 = bArr7;
                                            i19 = i23;
                                            i4 = i22;
                                            iD = iE5;
                                            a1Var = a1Var6;
                                            if (iD != i19) {
                                                a1Var8 = a1Var;
                                                bArr8 = bArr6;
                                                i35 = i7;
                                                iP = iP;
                                                i38 = i4 == true ? 1 : 0;
                                                i36 = i5;
                                                i37 = i18;
                                                unsafe4 = unsafe;
                                                i34 = 1;
                                                obj5 = obj;
                                            } else {
                                                obj2 = obj;
                                                bArr2 = bArr6;
                                                i6 = iD;
                                                iP = iP;
                                                i37 = i18;
                                                a1Var2 = a1Var;
                                            }
                                            break;
                                        default:
                                            if (z == 3) {
                                                w2 w2VarT = o2Var.t(iP);
                                                int i95 = ((i4 == true ? 1 : 0) & (-8)) | 4;
                                                s1 s1VarZzd = w2VarT.zzd();
                                                o2 o2Var3 = (o2) w2VarT;
                                                byte[] bArr14 = bArr;
                                                objArr = objArr2;
                                                i18 = i37;
                                                int i96 = i67;
                                                unsafe = unsafe7;
                                                i2 = i2;
                                                int iM = o2Var3.m(s1VarZzd, bArr14, i96, i2, i95, a1Var);
                                                o2 o2Var4 = o2Var3;
                                                int i97 = i95;
                                                a1 a1Var14 = a1Var;
                                                a1Var14.c = s1VarZzd;
                                                w2VarT.a(s1VarZzd);
                                                a1Var14.c = s1VarZzd;
                                                v1Var.add(s1VarZzd);
                                                int i98 = iM;
                                                while (true) {
                                                    if (i98 < i2) {
                                                        int i99 = i96;
                                                        int iE21 = b1.e(bArr14, i98, a1Var14);
                                                        int i100 = i97;
                                                        if (i4 == a1Var14.a) {
                                                            s1 s1VarZzd2 = w2VarT.zzd();
                                                            o2 o2Var5 = o2Var4;
                                                            a1 a1Var15 = a1Var14;
                                                            int iM2 = o2Var5.m(s1VarZzd2, bArr14, iE21, i2, i100, a1Var15);
                                                            i97 = i100;
                                                            a1Var14 = a1Var15;
                                                            a1Var14.c = s1VarZzd2;
                                                            w2VarT.a(s1VarZzd2);
                                                            a1Var14.c = s1VarZzd2;
                                                            v1Var.add(s1VarZzd2);
                                                            o2Var4 = o2Var5;
                                                            bArr14 = bArr14;
                                                            i98 = iM2;
                                                            i96 = i99;
                                                            unsafe = unsafe;
                                                        } else {
                                                            i28 = i99;
                                                        }
                                                    } else {
                                                        i28 = i96;
                                                    }
                                                }
                                                iD = i98;
                                                bArr6 = bArr14;
                                                a1Var = a1Var14;
                                                i19 = i28;
                                                i4 = i4 == true ? 1 : 0;
                                            } else {
                                                objArr = objArr2;
                                                unsafe = unsafe7;
                                                i18 = i37;
                                                bArr6 = bArr;
                                                i2 = i2;
                                                a1Var = a1Var;
                                                i19 = i67;
                                                iD = i19;
                                            }
                                            if (iD != i19) {
                                                a1Var8 = a1Var;
                                                bArr8 = bArr6;
                                                i35 = i7;
                                                iP = iP;
                                                i38 = i4 == true ? 1 : 0;
                                                i36 = i5;
                                                i37 = i18;
                                                unsafe4 = unsafe;
                                                i34 = 1;
                                                obj5 = obj;
                                            } else {
                                                obj2 = obj;
                                                bArr2 = bArr6;
                                                i6 = iD;
                                                iP = iP;
                                                i37 = i18;
                                                a1Var2 = a1Var;
                                            }
                                            break;
                                    }
                                } else {
                                    objArr = objArr2;
                                    i17 = i67;
                                    i4 = i40 == true ? 1 : 0;
                                    unsafe = unsafe7;
                                    i16 = i37;
                                    bArr5 = bArr;
                                    if (iQ != 50) {
                                        obj2 = obj;
                                        Unsafe unsafe9 = l;
                                        long j4 = iArr[iP + 2] & 1048575;
                                        switch (iQ) {
                                            case 51:
                                                i29 = iP;
                                                i30 = i17;
                                                i31 = i4 == true ? 1 : 0;
                                                bArr2 = bArr5;
                                                a1Var2 = a1Var;
                                                if (z == 1) {
                                                    unsafe9.putObject(obj2, j, Double.valueOf(Double.longBitsToDouble(b1.j(i30, bArr2))));
                                                    iH2 = i30 + 8;
                                                    unsafe9.putInt(obj2, j4, i7);
                                                    iD = iH2;
                                                } else {
                                                    iD = i30;
                                                }
                                                if (iD == i30) {
                                                    o2Var = this;
                                                    i2 = i2;
                                                    i35 = i7;
                                                    bArr8 = bArr2;
                                                    i36 = i5;
                                                    iP = i29;
                                                    i37 = i16;
                                                    unsafe4 = unsafe;
                                                    i34 = 1;
                                                    i38 = i31;
                                                    a1Var8 = a1Var2;
                                                    obj5 = obj2;
                                                } else {
                                                    i3 = i3;
                                                    i4 = i31;
                                                    i6 = iD;
                                                    iP = i29;
                                                    i37 = i16;
                                                }
                                                break;
                                            case 52:
                                                i29 = iP;
                                                i30 = i17;
                                                i31 = i4 == true ? 1 : 0;
                                                bArr2 = bArr5;
                                                a1Var2 = a1Var;
                                                if (z == 5) {
                                                    unsafe9.putObject(obj2, j, Float.valueOf(Float.intBitsToFloat(b1.b(bArr2, i30))));
                                                    iH2 = i30 + 4;
                                                    unsafe9.putInt(obj2, j4, i7);
                                                    iD = iH2;
                                                } else {
                                                    iD = i30;
                                                }
                                                if (iD == i30) {
                                                    o2Var = this;
                                                    i2 = i2;
                                                    i35 = i7;
                                                    bArr8 = bArr2;
                                                    i36 = i5;
                                                    iP = i29;
                                                    i37 = i16;
                                                    unsafe4 = unsafe;
                                                    i34 = 1;
                                                    i38 = i31;
                                                    a1Var8 = a1Var2;
                                                    obj5 = obj2;
                                                } else {
                                                    i3 = i3;
                                                    i4 = i31;
                                                    i6 = iD;
                                                    iP = i29;
                                                    i37 = i16;
                                                }
                                                break;
                                            case 53:
                                            case 54:
                                                i29 = iP;
                                                i30 = i17;
                                                i31 = i4 == true ? 1 : 0;
                                                bArr2 = bArr5;
                                                a1Var2 = a1Var;
                                                if (z == 0) {
                                                    iH2 = b1.h(bArr2, i30, a1Var2);
                                                    unsafe9.putObject(obj2, j, Long.valueOf(a1Var2.b));
                                                    unsafe9.putInt(obj2, j4, i7);
                                                    iD = iH2;
                                                } else {
                                                    iD = i30;
                                                }
                                                if (iD == i30) {
                                                    o2Var = this;
                                                    i2 = i2;
                                                    i35 = i7;
                                                    bArr8 = bArr2;
                                                    i36 = i5;
                                                    iP = i29;
                                                    i37 = i16;
                                                    unsafe4 = unsafe;
                                                    i34 = 1;
                                                    i38 = i31;
                                                    a1Var8 = a1Var2;
                                                    obj5 = obj2;
                                                } else {
                                                    i3 = i3;
                                                    i4 = i31;
                                                    i6 = iD;
                                                    iP = i29;
                                                    i37 = i16;
                                                }
                                                break;
                                            case 55:
                                            case 62:
                                                i29 = iP;
                                                i30 = i17;
                                                i31 = i4 == true ? 1 : 0;
                                                bArr2 = bArr5;
                                                a1Var2 = a1Var;
                                                if (z == 0) {
                                                    iH2 = b1.e(bArr2, i30, a1Var2);
                                                    unsafe9.putObject(obj2, j, Integer.valueOf(a1Var2.a));
                                                    unsafe9.putInt(obj2, j4, i7);
                                                    iD = iH2;
                                                } else {
                                                    iD = i30;
                                                }
                                                if (iD == i30) {
                                                    o2Var = this;
                                                    i2 = i2;
                                                    i35 = i7;
                                                    bArr8 = bArr2;
                                                    i36 = i5;
                                                    iP = i29;
                                                    i37 = i16;
                                                    unsafe4 = unsafe;
                                                    i34 = 1;
                                                    i38 = i31;
                                                    a1Var8 = a1Var2;
                                                    obj5 = obj2;
                                                } else {
                                                    i3 = i3;
                                                    i4 = i31;
                                                    i6 = iD;
                                                    iP = i29;
                                                    i37 = i16;
                                                }
                                                break;
                                            case 56:
                                            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                                i29 = iP;
                                                i30 = i17;
                                                i31 = i4 == true ? 1 : 0;
                                                bArr2 = bArr5;
                                                a1Var2 = a1Var;
                                                if (z == 1) {
                                                    unsafe9.putObject(obj2, j, Long.valueOf(b1.j(i30, bArr2)));
                                                    iH2 = i30 + 8;
                                                    unsafe9.putInt(obj2, j4, i7);
                                                    iD = iH2;
                                                } else {
                                                    iD = i30;
                                                }
                                                if (iD == i30) {
                                                    o2Var = this;
                                                    i2 = i2;
                                                    i35 = i7;
                                                    bArr8 = bArr2;
                                                    i36 = i5;
                                                    iP = i29;
                                                    i37 = i16;
                                                    unsafe4 = unsafe;
                                                    i34 = 1;
                                                    i38 = i31;
                                                    a1Var8 = a1Var2;
                                                    obj5 = obj2;
                                                } else {
                                                    i3 = i3;
                                                    i4 = i31;
                                                    i6 = iD;
                                                    iP = i29;
                                                    i37 = i16;
                                                }
                                                break;
                                            case 57:
                                            case Message.FLAG_BIZ_RET /* 64 */:
                                                i29 = iP;
                                                i30 = i17;
                                                i31 = i4 == true ? 1 : 0;
                                                bArr2 = bArr5;
                                                a1Var2 = a1Var;
                                                if (z == 5) {
                                                    unsafe9.putObject(obj2, j, Integer.valueOf(b1.b(bArr2, i30)));
                                                    iH2 = i30 + 4;
                                                    unsafe9.putInt(obj2, j4, i7);
                                                    iD = iH2;
                                                } else {
                                                    iD = i30;
                                                }
                                                if (iD == i30) {
                                                    o2Var = this;
                                                    i2 = i2;
                                                    i35 = i7;
                                                    bArr8 = bArr2;
                                                    i36 = i5;
                                                    iP = i29;
                                                    i37 = i16;
                                                    unsafe4 = unsafe;
                                                    i34 = 1;
                                                    i38 = i31;
                                                    a1Var8 = a1Var2;
                                                    obj5 = obj2;
                                                } else {
                                                    i3 = i3;
                                                    i4 = i31;
                                                    i6 = iD;
                                                    iP = i29;
                                                    i37 = i16;
                                                }
                                                break;
                                            case 58:
                                                i29 = iP;
                                                i30 = i17;
                                                i32 = i4 == true ? 1 : 0;
                                                j3Var2 = j3Var4;
                                                bArr2 = bArr5;
                                                a1Var2 = a1Var;
                                                if (z == 0) {
                                                    iH2 = b1.h(bArr2, i30, a1Var2);
                                                    j3Var4 = j3Var2;
                                                    i31 = i32 == true ? 1 : 0;
                                                    unsafe9.putObject(obj2, j, Boolean.valueOf(a1Var2.b != 0));
                                                    unsafe9.putInt(obj2, j4, i7);
                                                    iD = iH2;
                                                    if (iD == i30) {
                                                        o2Var = this;
                                                        i2 = i2;
                                                        i35 = i7;
                                                        bArr8 = bArr2;
                                                        i36 = i5;
                                                        iP = i29;
                                                        i37 = i16;
                                                        unsafe4 = unsafe;
                                                        i34 = 1;
                                                        i38 = i31;
                                                        a1Var8 = a1Var2;
                                                        obj5 = obj2;
                                                    } else {
                                                        i3 = i3;
                                                        i4 = i31;
                                                        i6 = iD;
                                                        iP = i29;
                                                        i37 = i16;
                                                    }
                                                }
                                                j3Var4 = j3Var2;
                                                i31 = i32;
                                                iD = i30;
                                                if (iD == i30) {
                                                    o2Var = this;
                                                    i2 = i2;
                                                    i35 = i7;
                                                    bArr8 = bArr2;
                                                    i36 = i5;
                                                    iP = i29;
                                                    i37 = i16;
                                                    unsafe4 = unsafe;
                                                    i34 = 1;
                                                    i38 = i31;
                                                    a1Var8 = a1Var2;
                                                    obj5 = obj2;
                                                } else {
                                                    i3 = i3;
                                                    i4 = i31;
                                                    i6 = iD;
                                                    iP = i29;
                                                    i37 = i16;
                                                }
                                                break;
                                            case 59:
                                                i29 = iP;
                                                i30 = i17;
                                                i32 = i4 == true ? 1 : 0;
                                                j3Var2 = j3Var4;
                                                bArr2 = bArr5;
                                                a1Var2 = a1Var;
                                                if (z == 2) {
                                                    int iE22 = b1.e(bArr2, i30, a1Var2);
                                                    int i101 = a1Var2.a;
                                                    if (i101 == 0) {
                                                        unsafe9.putObject(obj2, j, "");
                                                    } else {
                                                        if ((i44 & 536870912) != 0) {
                                                            w3.a.getClass();
                                                            if (!u3.a(bArr2, iE22, iE22 + i101)) {
                                                                throw zzfb.zzb();
                                                            }
                                                        }
                                                        unsafe9.putObject(obj2, j, new String(bArr2, iE22, i101, w1.a));
                                                        iE22 += i101;
                                                    }
                                                    unsafe9.putInt(obj2, j4, i7);
                                                    iD = iE22;
                                                    j3Var4 = j3Var2;
                                                    i31 = i32;
                                                    if (iD == i30) {
                                                        o2Var = this;
                                                        i2 = i2;
                                                        i35 = i7;
                                                        bArr8 = bArr2;
                                                        i36 = i5;
                                                        iP = i29;
                                                        i37 = i16;
                                                        unsafe4 = unsafe;
                                                        i34 = 1;
                                                        i38 = i31;
                                                        a1Var8 = a1Var2;
                                                        obj5 = obj2;
                                                    } else {
                                                        i3 = i3;
                                                        i4 = i31;
                                                        i6 = iD;
                                                        iP = i29;
                                                        i37 = i16;
                                                    }
                                                }
                                                j3Var4 = j3Var2;
                                                i31 = i32;
                                                iD = i30;
                                                if (iD == i30) {
                                                    o2Var = this;
                                                    i2 = i2;
                                                    i35 = i7;
                                                    bArr8 = bArr2;
                                                    i36 = i5;
                                                    iP = i29;
                                                    i37 = i16;
                                                    unsafe4 = unsafe;
                                                    i34 = 1;
                                                    i38 = i31;
                                                    a1Var8 = a1Var2;
                                                    obj5 = obj2;
                                                } else {
                                                    i3 = i3;
                                                    i4 = i31;
                                                    i6 = iD;
                                                    iP = i29;
                                                    i37 = i16;
                                                }
                                                break;
                                            case 60:
                                                i32 = i4 == true ? 1 : 0;
                                                j3Var2 = j3Var4;
                                                if (z == 2) {
                                                    Object objV = o2Var.v(i7, iP, obj2);
                                                    int i102 = b1.i(objV, o2Var.t(iP), bArr, i17, i2, a1Var);
                                                    bArr2 = bArr;
                                                    o2Var.h(obj2, i7, iP, objV);
                                                    iD = i102;
                                                    i30 = i17;
                                                    i29 = iP;
                                                    j3Var4 = j3Var2;
                                                    i31 = i32 == true ? 1 : 0;
                                                    a1Var2 = a1Var;
                                                } else {
                                                    bArr2 = bArr5;
                                                    a1Var2 = a1Var;
                                                    i30 = i17;
                                                    i29 = iP;
                                                    j3Var4 = j3Var2;
                                                    i31 = i32;
                                                    iD = i30;
                                                }
                                                if (iD == i30) {
                                                    o2Var = this;
                                                    i2 = i2;
                                                    i35 = i7;
                                                    bArr8 = bArr2;
                                                    i36 = i5;
                                                    iP = i29;
                                                    i37 = i16;
                                                    unsafe4 = unsafe;
                                                    i34 = 1;
                                                    i38 = i31;
                                                    a1Var8 = a1Var2;
                                                    obj5 = obj2;
                                                } else {
                                                    i3 = i3;
                                                    i4 = i31;
                                                    i6 = iD;
                                                    iP = i29;
                                                    i37 = i16;
                                                }
                                                break;
                                            case 61:
                                                a1Var7 = a1Var;
                                                i32 = i4 == true ? 1 : 0;
                                                j3Var3 = j3Var4;
                                                if (z == 2) {
                                                    iA = b1.a(bArr5, i17, a1Var7);
                                                    unsafe9.putObject(obj2, j, a1Var7.c);
                                                    unsafe9.putInt(obj2, j4, i7);
                                                    iD = iA;
                                                    i29 = iP;
                                                    i30 = i17;
                                                    j3Var4 = j3Var3;
                                                    bArr2 = bArr5;
                                                    a1Var2 = a1Var7;
                                                    i31 = i32;
                                                    if (iD == i30) {
                                                        o2Var = this;
                                                        i2 = i2;
                                                        i35 = i7;
                                                        bArr8 = bArr2;
                                                        i36 = i5;
                                                        iP = i29;
                                                        i37 = i16;
                                                        unsafe4 = unsafe;
                                                        i34 = 1;
                                                        i38 = i31;
                                                        a1Var8 = a1Var2;
                                                        obj5 = obj2;
                                                    } else {
                                                        i3 = i3;
                                                        i4 = i31;
                                                        i6 = iD;
                                                        iP = i29;
                                                        i37 = i16;
                                                    }
                                                } else {
                                                    i29 = iP;
                                                    i30 = i17;
                                                    j3Var4 = j3Var3;
                                                    bArr2 = bArr5;
                                                    a1Var2 = a1Var7;
                                                    i31 = i32;
                                                    iD = i30;
                                                    if (iD == i30) {
                                                        o2Var = this;
                                                        i2 = i2;
                                                        i35 = i7;
                                                        bArr8 = bArr2;
                                                        i36 = i5;
                                                        iP = i29;
                                                        i37 = i16;
                                                        unsafe4 = unsafe;
                                                        i34 = 1;
                                                        i38 = i31;
                                                        a1Var8 = a1Var2;
                                                        obj5 = obj2;
                                                    } else {
                                                        i3 = i3;
                                                        i4 = i31;
                                                        i6 = iD;
                                                        iP = i29;
                                                        i37 = i16;
                                                    }
                                                }
                                                break;
                                            case 63:
                                                a1Var7 = a1Var;
                                                i33 = i4 == true ? 1 : 0;
                                                if (z == 0) {
                                                    iA = b1.e(bArr5, i17, a1Var7);
                                                    int i103 = a1Var7.a;
                                                    u1 u1VarS3 = o2Var.s(iP);
                                                    if (u1VarS3 == null || u1VarS3.zza()) {
                                                        i32 = i33 == true ? 1 : 0;
                                                        j3Var3 = j3Var4;
                                                        unsafe9.putObject(obj2, j, Integer.valueOf(i103));
                                                        unsafe9.putInt(obj2, j4, i7);
                                                    } else {
                                                        s1 s1Var2 = (s1) obj2;
                                                        j3 j3VarA3 = s1Var2.zzc;
                                                        j3Var3 = j3Var4;
                                                        if (j3VarA3 == j3Var3) {
                                                            j3VarA3 = j3.a();
                                                            s1Var2.zzc = j3VarA3;
                                                        }
                                                        Long lValueOf = Long.valueOf(i103);
                                                        i32 = i33 == true ? 1 : 0;
                                                        j3VarA3.b(i32 == true ? 1 : 0, lValueOf);
                                                    }
                                                    iD = iA;
                                                    i29 = iP;
                                                    i30 = i17;
                                                    j3Var4 = j3Var3;
                                                    bArr2 = bArr5;
                                                    a1Var2 = a1Var7;
                                                    i31 = i32;
                                                    if (iD == i30) {
                                                        o2Var = this;
                                                        i2 = i2;
                                                        i35 = i7;
                                                        bArr8 = bArr2;
                                                        i36 = i5;
                                                        iP = i29;
                                                        i37 = i16;
                                                        unsafe4 = unsafe;
                                                        i34 = 1;
                                                        i38 = i31;
                                                        a1Var8 = a1Var2;
                                                        obj5 = obj2;
                                                    } else {
                                                        i3 = i3;
                                                        i4 = i31;
                                                        i6 = iD;
                                                        iP = i29;
                                                        i37 = i16;
                                                    }
                                                }
                                                i30 = i17;
                                                bArr2 = bArr5;
                                                a1Var2 = a1Var7;
                                                i31 = i33;
                                                i29 = iP;
                                                iD = i30;
                                                if (iD == i30) {
                                                    o2Var = this;
                                                    i2 = i2;
                                                    i35 = i7;
                                                    bArr8 = bArr2;
                                                    i36 = i5;
                                                    iP = i29;
                                                    i37 = i16;
                                                    unsafe4 = unsafe;
                                                    i34 = 1;
                                                    i38 = i31;
                                                    a1Var8 = a1Var2;
                                                    obj5 = obj2;
                                                } else {
                                                    i3 = i3;
                                                    i4 = i31;
                                                    i6 = iD;
                                                    iP = i29;
                                                    i37 = i16;
                                                }
                                                break;
                                            case 66:
                                                a1Var7 = a1Var;
                                                i33 = i4 == true ? 1 : 0;
                                                if (z == 0) {
                                                    iE6 = b1.e(bArr5, i17, a1Var7);
                                                    int i104 = a1Var7.a;
                                                    unsafe9.putObject(obj2, j, Integer.valueOf((i104 >>> 1) ^ (-(i104 & 1))));
                                                    unsafe9.putInt(obj2, j4, i7);
                                                    iD = iE6;
                                                    i30 = i17;
                                                    bArr2 = bArr5;
                                                    a1Var2 = a1Var7;
                                                    i31 = i33;
                                                    i29 = iP;
                                                    if (iD == i30) {
                                                        o2Var = this;
                                                        i2 = i2;
                                                        i35 = i7;
                                                        bArr8 = bArr2;
                                                        i36 = i5;
                                                        iP = i29;
                                                        i37 = i16;
                                                        unsafe4 = unsafe;
                                                        i34 = 1;
                                                        i38 = i31;
                                                        a1Var8 = a1Var2;
                                                        obj5 = obj2;
                                                    } else {
                                                        i3 = i3;
                                                        i4 = i31;
                                                        i6 = iD;
                                                        iP = i29;
                                                        i37 = i16;
                                                    }
                                                }
                                                i30 = i17;
                                                bArr2 = bArr5;
                                                a1Var2 = a1Var7;
                                                i31 = i33;
                                                i29 = iP;
                                                iD = i30;
                                                if (iD == i30) {
                                                    o2Var = this;
                                                    i2 = i2;
                                                    i35 = i7;
                                                    bArr8 = bArr2;
                                                    i36 = i5;
                                                    iP = i29;
                                                    i37 = i16;
                                                    unsafe4 = unsafe;
                                                    i34 = 1;
                                                    i38 = i31;
                                                    a1Var8 = a1Var2;
                                                    obj5 = obj2;
                                                } else {
                                                    i3 = i3;
                                                    i4 = i31;
                                                    i6 = iD;
                                                    iP = i29;
                                                    i37 = i16;
                                                }
                                                break;
                                            case 67:
                                                a1Var7 = a1Var;
                                                if (z == 0) {
                                                    iE6 = b1.h(bArr5, i17, a1Var7);
                                                    i33 = i4 == true ? 1 : 0;
                                                    unsafe9.putObject(obj2, j, Long.valueOf(g1.a(a1Var7.b)));
                                                    unsafe9.putInt(obj2, j4, i7);
                                                    iD = iE6;
                                                    i30 = i17;
                                                    bArr2 = bArr5;
                                                    a1Var2 = a1Var7;
                                                    i31 = i33;
                                                    i29 = iP;
                                                    if (iD == i30) {
                                                        o2Var = this;
                                                        i2 = i2;
                                                        i35 = i7;
                                                        bArr8 = bArr2;
                                                        i36 = i5;
                                                        iP = i29;
                                                        i37 = i16;
                                                        unsafe4 = unsafe;
                                                        i34 = 1;
                                                        i38 = i31;
                                                        a1Var8 = a1Var2;
                                                        obj5 = obj2;
                                                    } else {
                                                        i3 = i3;
                                                        i4 = i31;
                                                        i6 = iD;
                                                        iP = i29;
                                                        i37 = i16;
                                                    }
                                                } else {
                                                    i29 = iP;
                                                    i30 = i17;
                                                    bArr2 = bArr5;
                                                    a1Var2 = a1Var7;
                                                    i31 = i4 == true ? 1 : 0;
                                                    iD = i30;
                                                    if (iD == i30) {
                                                        o2Var = this;
                                                        i2 = i2;
                                                        i35 = i7;
                                                        bArr8 = bArr2;
                                                        i36 = i5;
                                                        iP = i29;
                                                        i37 = i16;
                                                        unsafe4 = unsafe;
                                                        i34 = 1;
                                                        i38 = i31;
                                                        a1Var8 = a1Var2;
                                                        obj5 = obj2;
                                                    } else {
                                                        i3 = i3;
                                                        i4 = i31;
                                                        i6 = iD;
                                                        iP = i29;
                                                        i37 = i16;
                                                    }
                                                }
                                                break;
                                            case 68:
                                                if (z == 3) {
                                                    Object objV2 = o2Var.v(i7, iP, obj2);
                                                    int iM3 = ((o2) o2Var.t(iP)).m(objV2, bArr, i17, i2, ((i4 == true ? 1 : 0) & (-8)) | 4, a1Var);
                                                    a1Var.c = objV2;
                                                    o2Var.h(obj2, i7, iP, objV2);
                                                    iD = iM3;
                                                    i29 = iP;
                                                    i30 = i17;
                                                    bArr2 = bArr;
                                                    a1Var2 = a1Var;
                                                    i31 = i4 == true ? 1 : 0;
                                                }
                                                if (iD == i30) {
                                                    i3 = i3;
                                                    i4 = i31;
                                                    i6 = iD;
                                                    iP = i29;
                                                    i37 = i16;
                                                    break;
                                                } else {
                                                    o2Var = this;
                                                    i2 = i2;
                                                    i35 = i7;
                                                    bArr8 = bArr2;
                                                    i36 = i5;
                                                    iP = i29;
                                                    i37 = i16;
                                                    unsafe4 = unsafe;
                                                    i34 = 1;
                                                    i38 = i31;
                                                    a1Var8 = a1Var2;
                                                    obj5 = obj2;
                                                    break;
                                                }
                                            default:
                                                i29 = iP;
                                                i30 = i17;
                                                i31 = i4 == true ? 1 : 0;
                                                bArr2 = bArr5;
                                                a1Var2 = a1Var;
                                                iD = i30;
                                                if (iD == i30) {
                                                    o2Var = this;
                                                    i2 = i2;
                                                    i35 = i7;
                                                    bArr8 = bArr2;
                                                    i36 = i5;
                                                    iP = i29;
                                                    i37 = i16;
                                                    unsafe4 = unsafe;
                                                    i34 = 1;
                                                    i38 = i31;
                                                    a1Var8 = a1Var2;
                                                    obj5 = obj2;
                                                } else {
                                                    i3 = i3;
                                                    i4 = i31;
                                                    i6 = iD;
                                                    iP = i29;
                                                    i37 = i16;
                                                }
                                                break;
                                        }
                                    } else {
                                        if (z == 2) {
                                            Unsafe unsafe10 = l;
                                            int i105 = iP / 3;
                                            Object obj26 = objArr[i105 + i105];
                                            zzfr zzfrVar = (zzfr) unsafe10.getObject(obj, j);
                                            if (!zzfrVar.zze()) {
                                                zzfr zzfrVarZzb = zzfr.zza().zzb();
                                                if (!zzfrVar.isEmpty()) {
                                                    (!zzfrVarZzb.zze() ? zzfrVarZzb.zzb() : zzfrVarZzb).zzd(zzfrVar);
                                                }
                                                unsafe10.putObject(obj, j, zzfrVarZzb);
                                            }
                                            throw null;
                                        }
                                        obj2 = obj;
                                    }
                                }
                            } else {
                                if (z == 2) {
                                    v1 v1VarZzd2 = (v1) unsafe7.getObject(obj24, j);
                                    if (!v1VarZzd2.zzc()) {
                                        int size3 = v1VarZzd2.size();
                                        v1VarZzd2 = v1VarZzd2.zzd(size3 == 0 ? 10 : size3 + size3);
                                        unsafe7.putObject(obj24, j, v1VarZzd2);
                                    }
                                    v1 v1Var2 = v1VarZzd2;
                                    bArr8 = bArr;
                                    i2 = i2;
                                    int iC = b1.c(o2Var.t(iP), i40 == true ? 1 : 0, bArr8, iF, i2, v1Var2, a1Var);
                                    a1Var8 = a1Var;
                                    iD = iC;
                                    i38 = i40 == true ? 1 : 0;
                                    unsafe4 = unsafe7;
                                    i35 = i7;
                                    iP = iP;
                                    obj5 = obj;
                                    i36 = i5;
                                } else {
                                    iArr = iArr2;
                                    i4 = i40 == true ? 1 : 0;
                                    bArr5 = bArr;
                                    objArr = objArr2;
                                    unsafe = unsafe7;
                                    obj2 = obj24;
                                    i16 = i37;
                                    i17 = iF;
                                }
                                i34 = 1;
                            }
                            iP = iP;
                            i6 = i17;
                            i37 = i16;
                            bArr2 = bArr5;
                            a1Var2 = a1Var;
                        }
                    }
                    if (i4 != i3 || i3 == 0) {
                        s1 s1Var3 = (s1) obj2;
                        j3 j3VarA4 = s1Var3.zzc;
                        if (j3VarA4 == j3Var4) {
                            j3VarA4 = j3.a();
                            s1Var3.zzc = j3VarA4;
                        }
                        Object[] objArr3 = i4 == true ? 1 : 0;
                        iD = b1.d(objArr3 == true ? 1 : 0, bArr2, i6, i2, j3VarA4, a1Var2);
                        o2Var = this;
                        bArr8 = bArr;
                        a1Var8 = a1Var;
                        i2 = i2;
                        obj5 = obj2;
                        i35 = i7;
                        i38 = objArr3 == true ? 1 : 0;
                        i36 = i5;
                        unsafe4 = unsafe;
                        i34 = 1;
                    } else {
                        i2 = i2;
                        iD = i6;
                        i36 = i5;
                    }
                } else {
                    i3 = i3;
                    unsafe = unsafe4;
                    obj2 = obj5;
                    objArr = objArr2;
                    iArr = iArr2;
                    i4 = i38;
                }
            }
        }
        if (i36 != 1048575) {
            unsafe.putInt(obj2, i36, i37);
        }
        for (int i106 = this.g; i106 < this.h; i106++) {
            int i107 = this.f[i106];
            int i108 = iArr[i107];
            Object objD = s3.d(obj2, r(i107) & 1048575);
            if (objD != null && s(i107) != null) {
                int i109 = i107 / 3;
                throw null;
            }
        }
        if (i3 == 0) {
            if (iD != i2) {
                throw zzfb.zzd();
            }
        } else if (iD > i2 || i4 != i3) {
            throw zzfb.zzd();
        }
        return iD;
    }

    public final int p(int i, int i2) {
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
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

    public final int r(int i) {
        return this.a[i + 1];
    }

    public final u1 s(int i) {
        int i2 = i / 3;
        return (u1) this.b[i2 + i2 + 1];
    }

    public final w2 t(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        Object[] objArr = this.b;
        w2 w2Var = (w2) objArr[i3];
        if (w2Var != null) {
            return w2Var;
        }
        w2 w2VarA = t2.c.a((Class) objArr[i3 + 1]);
        objArr[i3] = w2VarA;
        return w2VarA;
    }

    public final Object u(int i, Object obj) {
        w2 w2VarT = t(i);
        int iR = r(i) & 1048575;
        if (!j(i, obj)) {
            return w2VarT.zzd();
        }
        Object object = l.getObject(obj, iR);
        if (k(object)) {
            return object;
        }
        s1 s1VarZzd = w2VarT.zzd();
        if (object != null) {
            w2VarT.e(s1VarZzd, object);
        }
        return s1VarZzd;
    }

    public final Object v(int i, int i2, Object obj) {
        w2 w2VarT = t(i2);
        if (!l(i, i2, obj)) {
            return w2VarT.zzd();
        }
        Object object = l.getObject(obj, r(i2) & 1048575);
        if (k(object)) {
            return object;
        }
        s1 s1VarZzd = w2VarT.zzd();
        if (object != null) {
            w2VarT.e(s1VarZzd, object);
        }
        return s1VarZzd;
    }

    public final void x(int i, Object obj, Object obj2) {
        if (j(i, obj2)) {
            int iR = r(i) & 1048575;
            Unsafe unsafe = l;
            long j = iR;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.a[i] + " is present but null: " + obj2.toString());
            }
            w2 w2VarT = t(i);
            if (!j(i, obj)) {
                if (k(object)) {
                    s1 s1VarZzd = w2VarT.zzd();
                    w2VarT.e(s1VarZzd, object);
                    unsafe.putObject(obj, j, s1VarZzd);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                z(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!k(object2)) {
                s1 s1VarZzd2 = w2VarT.zzd();
                w2VarT.e(s1VarZzd2, object2);
                unsafe.putObject(obj, j, s1VarZzd2);
                object2 = s1VarZzd2;
            }
            w2VarT.e(object2, object);
        }
    }

    public final void y(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (l(i2, i, obj2)) {
            int iR = r(i) & 1048575;
            Unsafe unsafe = l;
            long j = iR;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i] + " is present but null: " + obj2.toString());
            }
            w2 w2VarT = t(i);
            if (!l(i2, i, obj)) {
                if (k(object)) {
                    s1 s1VarZzd = w2VarT.zzd();
                    w2VarT.e(s1VarZzd, object);
                    unsafe.putObject(obj, j, s1VarZzd);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                s3.h(obj, i2, iArr[i + 2] & 1048575);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!k(object2)) {
                s1 s1VarZzd2 = w2VarT.zzd();
                w2VarT.e(s1VarZzd2, object2);
                unsafe.putObject(obj, j, s1VarZzd2);
                object2 = s1VarZzd2;
            }
            w2VarT.e(object2, object);
        }
    }

    public final void z(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        s3.h(obj, (1 << (i2 >>> 20)) | s3.a(obj, j), j);
    }

    @Override // com.google.android.gms.internal.auth.w2
    public final s1 zzd() {
        return this.e.b();
    }
}
