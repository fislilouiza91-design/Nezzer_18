package com.bumptech.glide.gifdecoder;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import com.taobao.accs.data.Message;
import df1.b;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements GifDecoder {

    @ColorInt
    public int[] a;
    public final GifDecoder.a c;
    public ByteBuffer d;
    public byte[] e;
    public short[] f;
    public byte[] g;
    public byte[] h;
    public byte[] i;

    @ColorInt
    public final int[] j;
    public int k;
    public b l;
    public Bitmap m;
    public final boolean n;
    public int o;
    public final int p;
    public final int q;
    public final int r;

    @Nullable
    public Boolean s;

    @ColorInt
    public final int[] b = new int[256];

    @NonNull
    public Bitmap.Config t = Bitmap.Config.ARGB_8888;

    public a(@NonNull GifDecoder.a aVar, b bVar, ByteBuffer byteBuffer, int i) {
        this.c = aVar;
        this.l = new b();
        synchronized (this) {
            try {
                if (i <= 0) {
                    throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
                }
                int iHighestOneBit = Integer.highestOneBit(i);
                this.o = 0;
                this.l = bVar;
                this.k = -1;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                this.d = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                this.d.order(ByteOrder.LITTLE_ENDIAN);
                this.n = false;
                Iterator it = bVar.e.iterator();
                while (it.hasNext()) {
                    if (((df1.a) it.next()).g == 3) {
                        this.n = true;
                        break;
                    }
                }
                this.p = iHighestOneBit;
                int i2 = bVar.f;
                this.r = i2 / iHighestOneBit;
                int i3 = bVar.g;
                this.q = i3 / iHighestOneBit;
                int i4 = i2 * i3;
                com.bumptech.glide.load.engine.bitmap_recycle.b bVar2 = ((nf1.b) this.c).b;
                this.i = bVar2 == null ? new byte[i4] : (byte[]) bVar2.b(i4, byte[].class);
                GifDecoder.a aVar2 = this.c;
                int i5 = this.r * this.q;
                com.bumptech.glide.load.engine.bitmap_recycle.b bVar3 = ((nf1.b) aVar2).b;
                this.j = bVar3 == null ? new int[i5] : (int[]) bVar3.b(i5, int[].class);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    @Nullable
    public final synchronized Bitmap a() {
        try {
            if (this.l.c <= 0 || this.k < 0) {
                if (Log.isLoggable("a", 3)) {
                    int i = this.l.c;
                }
                this.o = 1;
            }
            int i2 = this.o;
            if (i2 != 1 && i2 != 2) {
                this.o = 0;
                if (this.e == null) {
                    com.bumptech.glide.load.engine.bitmap_recycle.b bVar = ((nf1.b) this.c).b;
                    this.e = bVar == null ? new byte[255] : (byte[]) bVar.b(255, byte[].class);
                }
                df1.a aVar = (df1.a) this.l.e.get(this.k);
                int i3 = this.k - 1;
                df1.a aVar2 = i3 >= 0 ? (df1.a) this.l.e.get(i3) : null;
                int[] iArr = aVar.k;
                if (iArr == null) {
                    iArr = this.l.a;
                }
                this.a = iArr;
                if (iArr == null) {
                    this.o = 1;
                    return null;
                }
                if (aVar.f) {
                    System.arraycopy(iArr, 0, this.b, 0, iArr.length);
                    int[] iArr2 = this.b;
                    this.a = iArr2;
                    iArr2[aVar.h] = 0;
                    if (aVar.g == 2 && this.k == 0) {
                        this.s = Boolean.TRUE;
                    }
                }
                return e(aVar, aVar2);
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void b() {
        this.k = (this.k + 1) % this.l.c;
    }

    public final Bitmap c() {
        Boolean bool = this.s;
        Bitmap bitmapB = ((nf1.b) this.c).a.b(this.r, this.q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.t);
        bitmapB.setHasAlpha(true);
        return bitmapB;
    }

    public final void d(@NonNull Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v19, types: [short] */
    /* JADX WARN: Type inference failed for: r6v21 */
    public final Bitmap e(df1.a aVar, df1.a aVar2) {
        int i;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        short s;
        int i6;
        Bitmap bitmap;
        int i7;
        int[] iArr2 = this.j;
        GifDecoder.a aVar3 = this.c;
        if (aVar2 == null) {
            Bitmap bitmap2 = this.m;
            if (bitmap2 != null) {
                ((nf1.b) aVar3).a.c(bitmap2);
            }
            this.m = null;
            Arrays.fill(iArr2, 0);
        }
        if (aVar2 != null && aVar2.g == 3 && this.m == null) {
            Arrays.fill(iArr2, 0);
        }
        if (aVar2 != null && (i6 = aVar2.g) > 0) {
            if (i6 == 2) {
                if (aVar.f) {
                    i7 = 0;
                } else {
                    b bVar = this.l;
                    i7 = bVar.k;
                    if (aVar.k != null && bVar.j == aVar.h) {
                        i7 = 0;
                    }
                }
                int i8 = aVar2.d;
                int i9 = this.p;
                int i10 = i8 / i9;
                int i11 = aVar2.b / i9;
                int i12 = aVar2.c / i9;
                int i13 = aVar2.a / i9;
                int i14 = this.r;
                int i15 = (i11 * i14) + i13;
                int i16 = (i10 * i14) + i15;
                while (i15 < i16) {
                    int i17 = i15 + i12;
                    for (int i18 = i15; i18 < i17; i18++) {
                        iArr2[i18] = i7;
                    }
                    i15 += this.r;
                }
            } else if (i6 == 3 && (bitmap = this.m) != null) {
                int i19 = this.r;
                bitmap.getPixels(iArr2, 0, i19, 0, 0, i19, this.q);
            }
        }
        int[] iArr3 = iArr2;
        this.d.position(aVar.j);
        int i20 = aVar.c * aVar.d;
        byte[] bArr = this.i;
        if (bArr == null || bArr.length < i20) {
            com.bumptech.glide.load.engine.bitmap_recycle.b bVar2 = ((nf1.b) aVar3).b;
            this.i = bVar2 == null ? new byte[i20] : (byte[]) bVar2.b(i20, byte[].class);
        }
        byte[] bArr2 = this.i;
        if (this.f == null) {
            this.f = new short[Message.FLAG_ERR];
        }
        short[] sArr = this.f;
        if (this.g == null) {
            this.g = new byte[Message.FLAG_ERR];
        }
        byte[] bArr3 = this.g;
        if (this.h == null) {
            this.h = new byte[4097];
        }
        byte[] bArr4 = this.h;
        int i21 = this.d.get() & Draft_75.END_OF_FRAME;
        int i22 = 1 << i21;
        int i23 = i22 + 1;
        int i24 = i22 + 2;
        int i25 = i21 + 1;
        int i26 = (1 << i25) - 1;
        for (int i27 = 0; i27 < i22; i27++) {
            sArr[i27] = 0;
            bArr3[i27] = (byte) i27;
        }
        byte[] bArr5 = this.e;
        int i28 = i25;
        int i29 = i24;
        int i30 = i26;
        int i31 = 0;
        int i32 = 0;
        int i33 = 0;
        int i34 = 0;
        int i35 = 0;
        int i36 = 0;
        int i37 = -1;
        int i38 = 0;
        int i39 = 0;
        while (true) {
            if (i31 >= i20) {
                iArr3 = iArr3;
                break;
            }
            if (i32 == 0) {
                int i40 = this.d.get() & Draft_75.END_OF_FRAME;
                if (i40 > 0) {
                    ByteBuffer byteBuffer = this.d;
                    byteBuffer.get(this.e, 0, Math.min(i40, byteBuffer.remaining()));
                }
                if (i40 <= 0) {
                    this.o = 3;
                    break;
                }
                i32 = i40;
                i33 = 0;
            } else {
                iArr3 = iArr3;
                sArr = sArr;
            }
            i35 += (bArr5[i33] & Draft_75.END_OF_FRAME) << i34;
            i33++;
            i32--;
            i34 += 8;
            i29 = i29;
            i28 = i28;
            i37 = i37;
            i38 = i38;
            while (true) {
                i34 = i34;
                if (i34 < i28) {
                    break;
                }
                int i41 = i35 & i30;
                i35 >>= i28;
                i34 -= i28;
                if (i41 == i22) {
                    i28 = i25;
                    i29 = i24;
                    i30 = i26;
                    i34 = i34;
                    i37 = -1;
                } else {
                    if (i41 == i23) {
                        break;
                    }
                    int i42 = i31;
                    if (i37 == -1) {
                        bArr2[i36] = bArr3[i41];
                        i36++;
                        i31 = i42 + 1;
                        i37 = i41;
                        i38 = i37;
                    } else {
                        if (i41 >= i29) {
                            bArr4[i39] = (byte) i38;
                            i39++;
                            s = i37;
                        } else {
                            s = i41;
                        }
                        while (s >= i22) {
                            bArr4[i39] = bArr3[s];
                            i39++;
                            s = sArr[s];
                        }
                        i38 = bArr3[s] & Draft_75.END_OF_FRAME;
                        byte b = (byte) i38;
                        bArr2[i36] = b;
                        while (true) {
                            i36++;
                            i42++;
                            if (i39 <= 0) {
                                break;
                            }
                            i39--;
                            bArr2[i36] = bArr4[i39];
                        }
                        if (i29 < 4096) {
                            sArr[i29] = (short) i37;
                            bArr3[i29] = b;
                            i29++;
                            if ((i29 & i30) == 0 && i29 < 4096) {
                                i28++;
                                i30 += i29;
                            }
                        }
                        i31 = i42;
                        i37 = i41;
                    }
                }
            }
        }
        Arrays.fill(bArr2, i36, i20, (byte) 0);
        if (aVar.e || this.p != 1) {
            int[] iArr4 = this.j;
            int i43 = aVar.d;
            int i44 = this.p;
            int i45 = i43 / i44;
            int i46 = aVar.b / i44;
            int i47 = aVar.c / i44;
            int i48 = aVar.a / i44;
            boolean z = this.k == 0;
            int i49 = this.r;
            int i50 = this.q;
            byte[] bArr6 = this.i;
            int[] iArr5 = this.a;
            Boolean bool = this.s;
            int i51 = 0;
            int i52 = 1;
            int i53 = 0;
            int i54 = 8;
            while (i53 < i45) {
                int[] iArr6 = iArr4;
                if (aVar.e) {
                    if (i51 >= i45) {
                        i52++;
                        if (i52 == 2) {
                            i51 = 4;
                        } else if (i52 == 3) {
                            i51 = 2;
                            i54 = 4;
                        } else if (i52 == 4) {
                            i51 = 1;
                            i54 = 2;
                        }
                    }
                    i = i51 + i54;
                } else {
                    i = i51;
                    i51 = i53;
                }
                int i55 = i51 + i46;
                int i56 = i;
                boolean z2 = i44 == 1;
                if (i55 < i50) {
                    int i57 = i55 * i49;
                    int i58 = i57 + i48;
                    boolean z3 = z2;
                    int i59 = i58 + i47;
                    int i60 = i57 + i49;
                    if (i60 < i59) {
                        i59 = i60;
                    }
                    i2 = i45;
                    int i61 = i53 * i44 * aVar.c;
                    if (z3) {
                        int i62 = i58;
                        while (i62 < i59) {
                            int i63 = i62;
                            int i64 = iArr5[bArr6[i61] & Draft_75.END_OF_FRAME];
                            if (i64 != 0) {
                                iArr6[i63] = i64;
                            } else if (z && bool == null) {
                                bool = Boolean.TRUE;
                            }
                            i61 += i44;
                            i62 = i63 + 1;
                        }
                    } else {
                        int i65 = ((i59 - i58) * i44) + i61;
                        i3 = i44;
                        int i66 = i58;
                        while (i66 < i59) {
                            int i67 = i59;
                            int i68 = aVar.c;
                            int i69 = i66;
                            int i70 = i61;
                            int i72 = 0;
                            int i73 = 0;
                            int i74 = 0;
                            int i75 = 0;
                            int i76 = 0;
                            while (true) {
                                if (i70 >= this.p + i61) {
                                    i4 = i46;
                                    break;
                                }
                                byte[] bArr7 = this.i;
                                i4 = i46;
                                if (i70 >= bArr7.length || i70 >= i65) {
                                    break;
                                }
                                int i77 = this.a[bArr7[i70] & Draft_75.END_OF_FRAME];
                                if (i77 != 0) {
                                    i72 += (i77 >> 24) & 255;
                                    i73 += (i77 >> 16) & 255;
                                    i74 += (i77 >> 8) & 255;
                                    i75 += i77 & 255;
                                    i76++;
                                }
                                i70++;
                                i46 = i4;
                            }
                            int i78 = i61 + i68;
                            int i79 = i78;
                            while (i79 < this.p + i78) {
                                byte[] bArr8 = this.i;
                                int i80 = i78;
                                if (i79 >= bArr8.length || i79 >= i65) {
                                    break;
                                }
                                int i81 = this.a[bArr8[i79] & Draft_75.END_OF_FRAME];
                                if (i81 != 0) {
                                    i72 += (i81 >> 24) & 255;
                                    i73 += (i81 >> 16) & 255;
                                    i74 += (i81 >> 8) & 255;
                                    i75 += i81 & 255;
                                    i76++;
                                }
                                i79++;
                                i78 = i80;
                            }
                            int i82 = i76 == 0 ? 0 : ((i72 / i76) << 24) | ((i73 / i76) << 16) | ((i74 / i76) << 8) | (i75 / i76);
                            if (i82 != 0) {
                                iArr6[i69] = i82;
                            } else if (z && bool == null) {
                                bool = Boolean.TRUE;
                            }
                            i61 += i3;
                            i66 = i69 + 1;
                            i59 = i67;
                            i46 = i4;
                        }
                    }
                    i53++;
                    iArr4 = iArr6;
                    i51 = i56;
                    i44 = i3;
                    i45 = i2;
                    i46 = i46;
                } else {
                    i2 = i45;
                }
                i3 = i44;
                i53++;
                iArr4 = iArr6;
                i51 = i56;
                i44 = i3;
                i45 = i2;
                i46 = i46;
            }
            if (this.s == null) {
                this.s = Boolean.valueOf(bool == null ? false : bool.booleanValue());
            }
        } else {
            int[] iArr7 = this.j;
            int i83 = aVar.d;
            int i84 = aVar.b;
            int i85 = aVar.c;
            int i86 = aVar.a;
            boolean z4 = this.k == 0;
            int i87 = this.r;
            byte[] bArr9 = this.i;
            int[] iArr8 = this.a;
            byte b2 = -1;
            for (int i88 = 0; i88 < i83; i88++) {
                int i89 = (i88 + i84) * i87;
                int i90 = i89 + i86;
                int i91 = i90 + i85;
                int i92 = i89 + i87;
                if (i92 < i91) {
                    i91 = i92;
                }
                int i93 = aVar.c * i88;
                while (i90 < i91) {
                    int[] iArr9 = iArr7;
                    byte b3 = bArr9[i93];
                    int i94 = i83;
                    int i95 = b3 & Draft_75.END_OF_FRAME;
                    if (i95 != b2) {
                        int i96 = iArr8[i95];
                        if (i96 != 0) {
                            iArr9[i90] = i96;
                        } else {
                            b2 = b3;
                        }
                    }
                    i93++;
                    i90++;
                    iArr7 = iArr9;
                    i83 = i94;
                }
            }
            Boolean bool2 = this.s;
            this.s = Boolean.valueOf((bool2 != null && bool2.booleanValue()) || (this.s == null && z4 && b2 != -1));
        }
        if (this.n && ((i5 = aVar.g) == 0 || i5 == 1)) {
            if (this.m == null) {
                this.m = c();
            }
            Bitmap bitmap3 = this.m;
            int i97 = this.r;
            iArr = iArr3;
            bitmap3.setPixels(iArr, 0, i97, 0, 0, i97, this.q);
        } else {
            iArr = iArr3;
        }
        Bitmap bitmapC = c();
        int i98 = this.r;
        bitmapC.setPixels(iArr, 0, i98, 0, 0, i98, this.q);
        return bitmapC;
    }
}
