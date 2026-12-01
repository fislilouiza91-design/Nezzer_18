package com.google.android.gms.internal.fido;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static gr0.a.c f43785a;

    public static int a(int i12, int i13, int i14) {
        if (i12 < i13) {
            return i13;
        }
        return i12 > i14 ? i14 : i12;
    }

    public static String b(z.a aVar) {
        try {
            return ((z.c) d0.a.class.newInstance()).b(aVar);
        } catch (IllegalAccessException e12) {
            e12.printStackTrace();
            return "";
        } catch (InstantiationException e13) {
            e13.printStackTrace();
            return "";
        }
    }

    public static String c(z.a aVar) {
        try {
            return ((z.c) d0.a.class.newInstance()).a(aVar);
        } catch (IllegalAccessException e12) {
            e12.printStackTrace();
            return "";
        } catch (InstantiationException e13) {
            e13.printStackTrace();
            return "";
        }
    }

    public static int d(int i12, int i13) {
        if (i12 > -12 || i13 > -65) {
            return -1;
        }
        return i12 ^ (i13 << 8);
    }

    public static int e(int i12, int i13, byte[] bArr) {
        byte b12 = bArr[i12 - 1];
        int i14 = i13 - i12;
        if (i14 == 0) {
            if (b12 > -12) {
                return -1;
            }
            return b12;
        }
        if (i14 == 1) {
            return d(b12, bArr[i12]);
        }
        if (i14 != 2) {
            throw new AssertionError();
        }
        byte b13 = bArr[i12];
        byte b14 = bArr[i12 + 1];
        if (b12 > -12 || b13 > -65 || b14 > -65) {
            return -1;
        }
        return (b14 << 16) ^ ((b13 << 8) ^ b12);
    }

    public static int f(int i12, int i13, byte[] bArr) {
        while (i12 < i13 && bArr[i12] >= 0) {
            i12++;
        }
        if (i12 >= i13) {
            return 0;
        }
        while (i12 < i13) {
            int i14 = i12 + 1;
            byte b12 = bArr[i12];
            if (b12 >= 0) {
                i12 = i14;
            } else if (b12 < -32) {
                if (i14 >= i13) {
                    return b12;
                }
                if (b12 < -62) {
                    return -1;
                }
                i12 += 2;
                if (bArr[i14] > -65) {
                    return -1;
                }
            } else if (b12 < -16) {
                if (i14 >= i13 - 1) {
                    return e(i14, i13, bArr);
                }
                int i15 = i12 + 2;
                byte b13 = bArr[i14];
                if (b13 > -65) {
                    return -1;
                }
                if (b12 == -32 && b13 < -96) {
                    return -1;
                }
                if (b12 == -19 && b13 >= -96) {
                    return -1;
                }
                i12 += 3;
                if (bArr[i15] > -65) {
                    return -1;
                }
            } else {
                if (i14 >= i13 - 2) {
                    return e(i14, i13, bArr);
                }
                int i16 = i12 + 2;
                byte b14 = bArr[i14];
                if (b14 > -65) {
                    return -1;
                }
                if ((((b14 + 112) + (b12 << 28)) >> 30) != 0) {
                    return -1;
                }
                int i17 = i12 + 3;
                if (bArr[i16] > -65) {
                    return -1;
                }
                i12 += 4;
                if (bArr[i17] > -65) {
                    return -1;
                }
            }
        }
        return 0;
    }

    public static byte[] g(byte[]... bArr) {
        int i12 = 0;
        int length = 0;
        while (true) {
            if (i12 >= bArr.length) {
                break;
            }
            length += bArr[i12].length;
            i12++;
        }
        byte[] bArr2 = new byte[length];
        int i13 = 0;
        for (byte[] bArr3 : bArr) {
            int length2 = bArr3.length;
            System.arraycopy(bArr3, 0, bArr2, i13, length2);
            i13 += length2;
        }
        return bArr2;
    }
}
