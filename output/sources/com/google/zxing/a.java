package com.google.zxing;

import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hl1.f f46624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public hl1.b f46625b;

    public a(hl1.f fVar) {
        this.f46624a = fVar;
    }

    public final hl1.b a() throws NotFoundException {
        int[] iArr;
        if (this.f46625b == null) {
            hl1.f fVar = this.f46624a;
            hl1.b bVar = fVar.f55093d;
            if (bVar == null) {
                c cVar = fVar.f55090a;
                int i12 = cVar.f46626a;
                int i13 = 0;
                int i14 = cVar.f46627b;
                if (i12 < 40 || i14 < 40) {
                    hl1.b bVar2 = new hl1.b(i12, i14);
                    if (fVar.f55091b.length < i12) {
                        fVar.f55091b = new byte[i12];
                    }
                    int i15 = 0;
                    while (true) {
                        iArr = fVar.f55092c;
                        if (i15 >= 32) {
                            break;
                        }
                        iArr[i15] = 0;
                        i15++;
                    }
                    for (int i16 = 1; i16 < 5; i16++) {
                        byte[] bArrB = cVar.b((i14 * i16) / 5, fVar.f55091b);
                        int i17 = (i12 << 2) / 5;
                        for (int i18 = i12 / 5; i18 < i17; i18++) {
                            int i19 = (bArrB[i18] & Draft_75.END_OF_FRAME) >> 3;
                            iArr[i19] = iArr[i19] + 1;
                        }
                    }
                    int length = iArr.length;
                    int i22 = 0;
                    int i23 = 0;
                    int i24 = 0;
                    for (int i25 = 0; i25 < length; i25++) {
                        int i26 = iArr[i25];
                        if (i26 > i22) {
                            i24 = i25;
                            i22 = i26;
                        }
                        if (i26 > i23) {
                            i23 = i26;
                        }
                    }
                    int i27 = 0;
                    int i28 = 0;
                    for (int i29 = 0; i29 < length; i29++) {
                        int i32 = i29 - i24;
                        int i33 = iArr[i29] * i32 * i32;
                        if (i33 > i28) {
                            i27 = i29;
                            i28 = i33;
                        }
                    }
                    if (i24 <= i27) {
                        int i34 = i24;
                        i24 = i27;
                        i27 = i34;
                    }
                    if (i24 - i27 <= length / 16) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                    int i35 = i24 - 1;
                    int i36 = i35;
                    int i37 = -1;
                    while (i35 > i27) {
                        int i38 = i35 - i27;
                        int i39 = (i23 - iArr[i35]) * (i24 - i35) * i38 * i38;
                        if (i39 > i37) {
                            i36 = i35;
                            i37 = i39;
                        }
                        i35--;
                    }
                    int i42 = i36 << 3;
                    byte[] bArrA = cVar.a();
                    for (int i43 = 0; i43 < i14; i43++) {
                        int i44 = i43 * i12;
                        for (int i45 = 0; i45 < i12; i45++) {
                            if ((bArrA[i44 + i45] & Draft_75.END_OF_FRAME) < i42) {
                                bVar2.c(i45, i43);
                            }
                        }
                    }
                    fVar.f55093d = bVar2;
                } else {
                    byte[] bArrA2 = cVar.a();
                    int i46 = i12 >> 3;
                    if ((i12 & 7) != 0) {
                        i46++;
                    }
                    int i47 = i14 >> 3;
                    if ((i14 & 7) != 0) {
                        i47++;
                    }
                    int i48 = i14 - 8;
                    int i49 = i12 - 8;
                    int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i47, i46);
                    int i51 = 0;
                    while (true) {
                        int i52 = 8;
                        if (i51 >= i47) {
                            break;
                        }
                        int i53 = i51 << 3;
                        if (i53 > i48) {
                            i53 = i48;
                        }
                        while (i13 < i46) {
                            int i54 = i13 << 3;
                            if (i54 > i49) {
                                i54 = i49;
                            }
                            int i55 = (i53 * i12) + i54;
                            int i56 = 0;
                            int i57 = 0;
                            int i58 = 0;
                            int i59 = CommonSearchBar.STROKE_ALPHA_OPAQUE;
                            while (i56 < i52) {
                                byte[] bArr = bArrA2;
                                int i60 = i53;
                                int i62 = i58;
                                int i63 = i59;
                                int i64 = 0;
                                while (i64 < i52) {
                                    int i65 = i64;
                                    int i66 = bArr[i55 + i64] & Draft_75.END_OF_FRAME;
                                    i57 += i66;
                                    if (i66 < i63) {
                                        i63 = i66;
                                    }
                                    if (i66 > i62) {
                                        i62 = i66;
                                    }
                                    i64 = i65 + 1;
                                    i52 = 8;
                                }
                                if (i62 - i63 > 24) {
                                    while (true) {
                                        i56++;
                                        i55 += i12;
                                        if (i56 < 8) {
                                            int i67 = 0;
                                            for (int i68 = 8; i67 < i68; i68 = 8) {
                                                i57 += bArr[i55 + i67] & Draft_75.END_OF_FRAME;
                                                i67++;
                                                i63 = i63;
                                            }
                                        }
                                    }
                                }
                                i56++;
                                i55 += i12;
                                i59 = i63;
                                bArrA2 = bArr;
                                i53 = i60;
                                i52 = 8;
                                i58 = i62;
                            }
                            byte[] bArr2 = bArrA2;
                            int i69 = i53;
                            int i72 = i57 >> 6;
                            int i73 = i59;
                            if (i58 - i73 <= 24) {
                                i72 = i73 / 2;
                                if (i51 > 0 && i13 > 0) {
                                    int[] iArr3 = iArr2[i51 - 1];
                                    int i74 = i13 - 1;
                                    int i75 = (((iArr2[i51][i74] * 2) + iArr3[i13]) + iArr3[i74]) / 4;
                                    if (i73 < i75) {
                                        i72 = i75;
                                    }
                                }
                            }
                            iArr2[i51][i13] = i72;
                            i13++;
                            bArrA2 = bArr2;
                            i53 = i69;
                            i52 = 8;
                        }
                        i51++;
                        i13 = 0;
                    }
                    byte[] bArr3 = bArrA2;
                    hl1.b bVar3 = new hl1.b(i12, i14);
                    int i76 = 0;
                    while (i76 < i47) {
                        int i77 = i76 << 3;
                        if (i77 > i48) {
                            i77 = i48;
                        }
                        int i78 = i47 - 3;
                        if (i76 < 2) {
                            i78 = 2;
                        } else if (i76 <= i78) {
                            i78 = i76;
                        }
                        int i79 = 0;
                        while (i79 < i46) {
                            int i81 = i79 << 3;
                            if (i81 > i49) {
                                i81 = i49;
                            }
                            int i82 = i46 - 3;
                            if (i79 < 2) {
                                i82 = 2;
                            } else if (i79 <= i82) {
                                i82 = i79;
                            }
                            int i83 = i76;
                            int i84 = -2;
                            int i85 = 0;
                            for (int i86 = 2; i84 <= i86; i86 = 2) {
                                int[] iArr4 = iArr2[i78 + i84];
                                i85 = iArr4[i82 - 2] + iArr4[i82 - 1] + iArr4[i82] + iArr4[i82 + 1] + iArr4[i82 + 2] + i85;
                                i84++;
                            }
                            int i87 = i85 / 25;
                            int i88 = (i77 * i12) + i81;
                            int i89 = i46;
                            int i91 = 0;
                            while (true) {
                                if (i91 < 8) {
                                    int i92 = i91;
                                    int i93 = 0;
                                    for (int i94 = 8; i93 < i94; i94 = 8) {
                                        int i95 = i93;
                                        if ((bArr3[i88 + i93] & Draft_75.END_OF_FRAME) <= i87) {
                                            bVar3.c(i81 + i95, i77 + i92);
                                        }
                                        i93 = i95 + 1;
                                    }
                                    i91 = i92 + 1;
                                    i88 += i12;
                                }
                            }
                            i79++;
                            i76 = i83;
                            i46 = i89;
                        }
                        i76++;
                    }
                    fVar.f55093d = bVar3;
                }
                bVar = fVar.f55093d;
            }
            this.f46625b = bVar;
        }
        return this.f46625b;
    }

    public final String toString() {
        try {
            return a().toString();
        } catch (NotFoundException unused) {
            return "";
        }
    }
}
