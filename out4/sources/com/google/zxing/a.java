package com.google.zxing;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public final hl1.f a;
    public hl1.b b;

    public a(hl1.f fVar) {
        this.a = fVar;
    }

    public final hl1.b a() throws NotFoundException {
        int[] iArr;
        if (this.b == null) {
            hl1.f fVar = this.a;
            hl1.b bVar = fVar.d;
            if (bVar == null) {
                c cVar = fVar.a;
                int i = cVar.a;
                int i2 = 0;
                int i3 = cVar.b;
                if (i < 40 || i3 < 40) {
                    hl1.b bVar2 = new hl1.b(i, i3);
                    if (fVar.b.length < i) {
                        fVar.b = new byte[i];
                    }
                    int i4 = 0;
                    while (true) {
                        iArr = fVar.c;
                        if (i4 >= 32) {
                            break;
                        }
                        iArr[i4] = 0;
                        i4++;
                    }
                    for (int i5 = 1; i5 < 5; i5++) {
                        byte[] bArrB = cVar.b((i3 * i5) / 5, fVar.b);
                        int i6 = (i << 2) / 5;
                        for (int i7 = i / 5; i7 < i6; i7++) {
                            int i8 = (bArrB[i7] & Draft_75.END_OF_FRAME) >> 3;
                            iArr[i8] = iArr[i8] + 1;
                        }
                    }
                    int length = iArr.length;
                    int i9 = 0;
                    int i10 = 0;
                    int i11 = 0;
                    for (int i12 = 0; i12 < length; i12++) {
                        int i13 = iArr[i12];
                        if (i13 > i9) {
                            i11 = i12;
                            i9 = i13;
                        }
                        if (i13 > i10) {
                            i10 = i13;
                        }
                    }
                    int i14 = 0;
                    int i15 = 0;
                    for (int i16 = 0; i16 < length; i16++) {
                        int i17 = i16 - i11;
                        int i18 = iArr[i16] * i17 * i17;
                        if (i18 > i15) {
                            i14 = i16;
                            i15 = i18;
                        }
                    }
                    if (i11 <= i14) {
                        int i19 = i11;
                        i11 = i14;
                        i14 = i19;
                    }
                    if (i11 - i14 <= length / 16) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                    int i20 = i11 - 1;
                    int i21 = i20;
                    int i22 = -1;
                    while (i20 > i14) {
                        int i23 = i20 - i14;
                        int i24 = (i10 - iArr[i20]) * (i11 - i20) * i23 * i23;
                        if (i24 > i22) {
                            i21 = i20;
                            i22 = i24;
                        }
                        i20--;
                    }
                    int i25 = i21 << 3;
                    byte[] bArrA = cVar.a();
                    for (int i26 = 0; i26 < i3; i26++) {
                        int i27 = i26 * i;
                        for (int i28 = 0; i28 < i; i28++) {
                            if ((bArrA[i27 + i28] & Draft_75.END_OF_FRAME) < i25) {
                                bVar2.c(i28, i26);
                            }
                        }
                    }
                    fVar.d = bVar2;
                } else {
                    byte[] bArrA2 = cVar.a();
                    int i29 = i >> 3;
                    if ((i & 7) != 0) {
                        i29++;
                    }
                    int i30 = i3 >> 3;
                    if ((i3 & 7) != 0) {
                        i30++;
                    }
                    int i31 = i3 - 8;
                    int i32 = i - 8;
                    int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i30, i29);
                    int i33 = 0;
                    while (true) {
                        int i34 = 8;
                        if (i33 >= i30) {
                            break;
                        }
                        int i35 = i33 << 3;
                        if (i35 > i31) {
                            i35 = i31;
                        }
                        while (i2 < i29) {
                            int i36 = i2 << 3;
                            if (i36 > i32) {
                                i36 = i32;
                            }
                            int i37 = (i35 * i) + i36;
                            int i38 = 0;
                            int i39 = 0;
                            int i40 = 0;
                            int i41 = 255;
                            while (i38 < i34) {
                                byte[] bArr = bArrA2;
                                int i42 = i35;
                                int i43 = i40;
                                int i44 = i41;
                                int i45 = 0;
                                while (i45 < i34) {
                                    int i46 = i45;
                                    int i47 = bArr[i37 + i45] & Draft_75.END_OF_FRAME;
                                    i39 += i47;
                                    if (i47 < i44) {
                                        i44 = i47;
                                    }
                                    if (i47 > i43) {
                                        i43 = i47;
                                    }
                                    i45 = i46 + 1;
                                    i34 = 8;
                                }
                                if (i43 - i44 > 24) {
                                    while (true) {
                                        i38++;
                                        i37 += i;
                                        if (i38 < 8) {
                                            int i48 = 0;
                                            for (int i49 = 8; i48 < i49; i49 = 8) {
                                                i39 += bArr[i37 + i48] & Draft_75.END_OF_FRAME;
                                                i48++;
                                                i44 = i44;
                                            }
                                        }
                                    }
                                }
                                i38++;
                                i37 += i;
                                i41 = i44;
                                bArrA2 = bArr;
                                i35 = i42;
                                i34 = 8;
                                i40 = i43;
                            }
                            byte[] bArr2 = bArrA2;
                            int i50 = i35;
                            int i51 = i39 >> 6;
                            int i52 = i41;
                            if (i40 - i52 <= 24) {
                                i51 = i52 / 2;
                                if (i33 > 0 && i2 > 0) {
                                    int[] iArr3 = iArr2[i33 - 1];
                                    int i53 = i2 - 1;
                                    int i54 = (((iArr2[i33][i53] * 2) + iArr3[i2]) + iArr3[i53]) / 4;
                                    if (i52 < i54) {
                                        i51 = i54;
                                    }
                                }
                            }
                            iArr2[i33][i2] = i51;
                            i2++;
                            bArrA2 = bArr2;
                            i35 = i50;
                            i34 = 8;
                        }
                        i33++;
                        i2 = 0;
                    }
                    byte[] bArr3 = bArrA2;
                    hl1.b bVar3 = new hl1.b(i, i3);
                    int i55 = 0;
                    while (i55 < i30) {
                        int i56 = i55 << 3;
                        if (i56 > i31) {
                            i56 = i31;
                        }
                        int i57 = i30 - 3;
                        if (i55 < 2) {
                            i57 = 2;
                        } else if (i55 <= i57) {
                            i57 = i55;
                        }
                        int i58 = 0;
                        while (i58 < i29) {
                            int i59 = i58 << 3;
                            if (i59 > i32) {
                                i59 = i32;
                            }
                            int i60 = i29 - 3;
                            if (i58 < 2) {
                                i60 = 2;
                            } else if (i58 <= i60) {
                                i60 = i58;
                            }
                            int i61 = i55;
                            int i62 = -2;
                            int i63 = 0;
                            for (int i64 = 2; i62 <= i64; i64 = 2) {
                                int[] iArr4 = iArr2[i57 + i62];
                                i63 = iArr4[i60 - 2] + iArr4[i60 - 1] + iArr4[i60] + iArr4[i60 + 1] + iArr4[i60 + 2] + i63;
                                i62++;
                            }
                            int i65 = i63 / 25;
                            int i66 = (i56 * i) + i59;
                            int i67 = i29;
                            int i68 = 0;
                            while (true) {
                                if (i68 < 8) {
                                    int i69 = i68;
                                    int i70 = 0;
                                    for (int i72 = 8; i70 < i72; i72 = 8) {
                                        int i73 = i70;
                                        if ((bArr3[i66 + i70] & Draft_75.END_OF_FRAME) <= i65) {
                                            bVar3.c(i59 + i73, i56 + i69);
                                        }
                                        i70 = i73 + 1;
                                    }
                                    i68 = i69 + 1;
                                    i66 += i;
                                }
                            }
                            i58++;
                            i55 = i61;
                            i29 = i67;
                        }
                        i55++;
                    }
                    fVar.d = bVar3;
                }
                bVar = fVar.d;
            }
            this.b = bVar;
        }
        return this.b;
    }

    public final String toString() {
        try {
            return a().toString();
        } catch (NotFoundException unused) {
            return "";
        }
    }
}
