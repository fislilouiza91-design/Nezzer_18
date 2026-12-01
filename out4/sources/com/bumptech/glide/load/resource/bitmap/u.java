package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.PreferredColorSpace;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u {
    public static final ef1.e<DecodeFormat> f = ef1.e.a(DecodeFormat.DEFAULT, "com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat");
    public static final ef1.e<PreferredColorSpace> g = new ef1.e<>("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", null, ef1.e.e);
    public static final ef1.e<Boolean> h;
    public static final ef1.e<Boolean> i;
    public static final Set<String> j;
    public static final a k;
    public static final ArrayDeque l;
    public final com.bumptech.glide.load.engine.bitmap_recycle.d a;
    public final DisplayMetrics b;
    public final com.bumptech.glide.load.engine.bitmap_recycle.b c;
    public final ArrayList d;
    public final z e = z.a();

    public interface b {
        void a(Bitmap bitmap, com.bumptech.glide.load.engine.bitmap_recycle.d dVar) throws IOException;

        void b();
    }

    static {
        DownsampleStrategy.e eVar = DownsampleStrategy.a;
        Boolean bool = Boolean.FALSE;
        h = ef1.e.a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize");
        i = ef1.e.a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode");
        j = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        k = new a();
        Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        char[] cArr = uf1.m.a;
        l = new ArrayDeque(0);
    }

    public u(ArrayList arrayList, DisplayMetrics displayMetrics, com.bumptech.glide.load.engine.bitmap_recycle.d dVar, com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        this.d = arrayList;
        uf1.l.c(displayMetrics, "Argument must not be null");
        this.b = displayMetrics;
        uf1.l.c(dVar, "Argument must not be null");
        this.a = dVar;
        uf1.l.c(bVar, "Argument must not be null");
        this.c = bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:?, code lost:
    
        throw r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap c(com.bumptech.glide.load.resource.bitmap.a0 r8, android.graphics.BitmapFactory.Options r9, com.bumptech.glide.load.resource.bitmap.u.b r10, com.bumptech.glide.load.engine.bitmap_recycle.d r11) throws java.io.IOException {
        /*
            boolean r0 = r9.inJustDecodeBounds
            if (r0 != 0) goto La
            r10.b()
            r8.b()
        La:
            int r0 = r9.outWidth
            int r1 = r9.outHeight
            java.lang.String r2 = r9.outMimeType
            java.util.concurrent.locks.Lock r3 = com.bumptech.glide.load.resource.bitmap.h0.b
            r3.lock()
            android.graphics.Bitmap r8 = r8.a(r9)     // Catch: java.lang.IllegalArgumentException -> L1d java.lang.Throwable -> L58
            r3.unlock()
            return r8
        L1d:
            r3 = move-exception
            java.io.IOException r4 = new java.io.IOException     // Catch: java.lang.Throwable -> L58
            java.lang.String r5 = "Exception decoding bitmap, outWidth: "
            java.lang.String r6 = ", outHeight: "
            java.lang.String r7 = ", outMimeType: "
            java.lang.StringBuilder r0 = androidx.recyclerview.widget.b.b(r0, r5, r1, r6, r7)     // Catch: java.lang.Throwable -> L58
            r0.append(r2)     // Catch: java.lang.Throwable -> L58
            java.lang.String r1 = ", inBitmap: "
            r0.append(r1)     // Catch: java.lang.Throwable -> L58
            android.graphics.Bitmap r1 = r9.inBitmap     // Catch: java.lang.Throwable -> L58
            java.lang.String r1 = d(r1)     // Catch: java.lang.Throwable -> L58
            r0.append(r1)     // Catch: java.lang.Throwable -> L58
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L58
            r4.<init>(r0, r3)     // Catch: java.lang.Throwable -> L58
            android.graphics.Bitmap r0 = r9.inBitmap     // Catch: java.lang.Throwable -> L58
            if (r0 == 0) goto L57
            r11.c(r0)     // Catch: java.io.IOException -> L56 java.lang.Throwable -> L58
            r0 = 0
            r9.inBitmap = r0     // Catch: java.io.IOException -> L56 java.lang.Throwable -> L58
            android.graphics.Bitmap r8 = c(r8, r9, r10, r11)     // Catch: java.io.IOException -> L56 java.lang.Throwable -> L58
            java.util.concurrent.locks.Lock r9 = com.bumptech.glide.load.resource.bitmap.h0.b
            r9.unlock()
            return r8
        L56:
            throw r4     // Catch: java.lang.Throwable -> L58
        L57:
            throw r4     // Catch: java.lang.Throwable -> L58
        L58:
            r8 = move-exception
            java.util.concurrent.locks.Lock r9 = com.bumptech.glide.load.resource.bitmap.h0.b
            r9.unlock()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.u.c(com.bumptech.glide.load.resource.bitmap.a0, android.graphics.BitmapFactory$Options, com.bumptech.glide.load.resource.bitmap.u$b, com.bumptech.glide.load.engine.bitmap_recycle.d):android.graphics.Bitmap");
    }

    @Nullable
    @TargetApi(19)
    public static String d(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    public static void e(BitmapFactory.Options options) {
        f(options);
        ArrayDeque arrayDeque = l;
        synchronized (arrayDeque) {
            arrayDeque.offer(options);
        }
    }

    public static void f(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public final h a(a0 a0Var, int i2, int i3, ef1.f fVar, b bVar) throws IOException {
        BitmapFactory.Options options;
        BitmapFactory.Options options2;
        byte[] bArr = (byte[]) this.c.b(65536, byte[].class);
        synchronized (u.class) {
            ArrayDeque arrayDeque = l;
            synchronized (arrayDeque) {
                options = (BitmapFactory.Options) arrayDeque.poll();
            }
            if (options == null) {
                options = new BitmapFactory.Options();
                f(options);
            }
            options2 = options;
        }
        options2.inTempStorage = bArr;
        DecodeFormat decodeFormat = (DecodeFormat) fVar.b(f);
        PreferredColorSpace preferredColorSpace = (PreferredColorSpace) fVar.b(g);
        DownsampleStrategy downsampleStrategy = (DownsampleStrategy) fVar.b(DownsampleStrategy.f);
        boolean zBooleanValue = ((Boolean) fVar.b(h)).booleanValue();
        ef1.e<Boolean> eVar = i;
        try {
            return h.a(b(a0Var, options2, downsampleStrategy, decodeFormat, preferredColorSpace, fVar.b(eVar) != null && ((Boolean) fVar.b(eVar)).booleanValue(), i2, i3, zBooleanValue, bVar), this.a);
        } finally {
            e(options2);
            this.c.put(bArr);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:116:0x024f  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:66:0x0118  */
    /* JADX WARN: Code duplicated, block: B:67:0x011b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0172  */
    /* JADX WARN: Code duplicated, block: B:89:0x018e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0191  */
    /* JADX WARN: Code duplicated, block: B:93:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:94:0x01bc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.graphics.Bitmap, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r40v0, types: [com.bumptech.glide.load.resource.bitmap.u$b] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.bumptech.glide.load.engine.bitmap_recycle.d] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Bitmap b(a0 a0Var, BitmapFactory.Options options, DownsampleStrategy downsampleStrategy, DecodeFormat decodeFormat, PreferredColorSpace preferredColorSpace, boolean z, int i2, int i3, boolean z2, b bVar) throws IOException {
        char c;
        boolean z3;
        boolean zHasAlpha;
        int i4;
        Bitmap.Config config;
        int i5;
        int i6;
        int i7;
        int iMax;
        int iFloor;
        double dFloor;
        int iRound;
        double dB;
        double d;
        double d2;
        int i8;
        int i9;
        int i10 = uf1.h.a;
        SystemClock.elapsedRealtimeNanos();
        options.inJustDecodeBounds = true;
        ?? r7 = this.a;
        c(a0Var, options, bVar, r7);
        options.inJustDecodeBounds = false;
        int[] iArr = {options.outWidth, options.outHeight};
        int i11 = iArr[0];
        int i12 = iArr[1];
        boolean z4 = (i11 == -1 || i12 == -1) ? false : z;
        int iC = a0Var.c();
        switch (iC) {
            case 3:
            case 4:
                c = 180;
                break;
            case 5:
            case 6:
                c = 'Z';
                break;
            case 7:
            case 8:
                c = 270;
                break;
            default:
                c = 0;
                break;
        }
        switch (iC) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                z3 = true;
                break;
            default:
                z3 = false;
                break;
        }
        int i13 = i2;
        if (i13 == Integer.MIN_VALUE) {
            i13 = (c == 'Z' || c == 270) ? i12 : i11;
        }
        if (i3 == -2147483648) {
            i3 = (c == 'Z' || c == 270) ? i11 : i12;
        }
        ImageHeaderParser.ImageType imageTypeD = a0Var.d();
        String str = "Downsampler";
        if (i11 <= 0 || i12 <= 0) {
            int i14 = 3;
            if (Log.isLoggable(str, i14)) {
                Objects.toString(imageTypeD);
            }
        } else {
            if (c == 'Z' || c == 270) {
                i5 = i12;
                i6 = i11;
            } else {
                i6 = i12;
                i5 = i11;
            }
            float fB = downsampleStrategy.b(i5, i6, i13, i3);
            if (fB <= BitmapDescriptorFactory.HUE_RED) {
                throw new IllegalArgumentException("Cannot scale with factor: " + fB + " from: " + downsampleStrategy + ", source: [" + i11 + "x" + i12 + "], target: [" + i13 + "x" + i3 + "]");
            }
            z4 = z4;
            DownsampleStrategy.SampleSizeRounding sampleSizeRoundingA = downsampleStrategy.a(i5, i6, i13, i3);
            if (sampleSizeRoundingA == null) {
                throw new IllegalArgumentException("Cannot round with null rounding");
            }
            float f2 = i5;
            int i15 = i5;
            float f3 = i6;
            int i16 = i15 / ((int) (((double) (fB * f2)) + 0.5d));
            int i17 = i6 / ((int) (((double) (fB * f3)) + 0.5d));
            DownsampleStrategy.SampleSizeRounding sampleSizeRounding = DownsampleStrategy.SampleSizeRounding.MEMORY;
            int iMax2 = sampleSizeRoundingA == sampleSizeRounding ? Math.max(i16, i17) : Math.min(i16, i17);
            int i18 = Build.VERSION.SDK_INT;
            int i19 = iMax2;
            if (i18 <= 23) {
                i7 = i6;
                if (j.contains(options.outMimeType)) {
                    iMax = 1;
                }
                options.inSampleSize = iMax;
                if (imageTypeD == ImageHeaderParser.ImageType.JPEG) {
                    float fMin = Math.min(iMax, 8);
                    iFloor = (int) Math.ceil(f2 / fMin);
                    iRound = (int) Math.ceil(f3 / fMin);
                    i9 = iMax / 8;
                    if (i9 > 0) {
                        iFloor /= i9;
                        iRound /= i9;
                    }
                } else {
                    if (imageTypeD != ImageHeaderParser.ImageType.PNG || imageTypeD == ImageHeaderParser.ImageType.PNG_A) {
                        float f4 = iMax;
                        iFloor = (int) Math.floor(f2 / f4);
                        dFloor = Math.floor(f3 / f4);
                    } else if (imageTypeD.isWebp()) {
                        if (i18 >= 24) {
                            float f5 = iMax;
                            iFloor = Math.round(f2 / f5);
                            iRound = Math.round(f3 / f5);
                        } else {
                            float f6 = iMax;
                            iFloor = (int) Math.floor(f2 / f6);
                            dFloor = Math.floor(f3 / f6);
                        }
                    } else if (i15 % iMax == 0 && i7 % iMax == 0) {
                        iFloor = i15 / iMax;
                        iRound = i7 / iMax;
                    } else {
                        options.inJustDecodeBounds = true;
                        c(a0Var, options, bVar, r7);
                        options.inJustDecodeBounds = false;
                        int[] iArr2 = {options.outWidth, options.outHeight};
                        iFloor = iArr2[0];
                        iRound = iArr2[1];
                    }
                    iRound = (int) dFloor;
                }
                dB = downsampleStrategy.b(iFloor, iRound, i13, i3);
                if (dB <= 1.0d) {
                    d = dB;
                } else {
                    d = 1.0d / dB;
                }
                int iRound2 = (int) Math.round(d * 2.147483647E9d);
                int i20 = (int) ((((double) iRound2) * dB) + 0.5d);
                options.inTargetDensity = (int) (((dB / ((double) (i20 / iRound2))) * ((double) i20)) + 0.5d);
                if (dB <= 1.0d) {
                    d2 = dB;
                } else {
                    d2 = 1.0d / dB;
                }
                int iRound3 = (int) Math.round(d2 * 2.147483647E9d);
                options.inDensity = iRound3;
                i8 = options.inTargetDensity;
                if (i8 > 0 || iRound3 <= 0 || i8 == iRound3) {
                    options.inTargetDensity = 0;
                    options.inDensity = 0;
                } else {
                    options.inScaled = true;
                }
                str = "Downsampler";
            } else {
                i7 = i6;
            }
            iMax = Math.max(1, Integer.highestOneBit(i19));
            if (sampleSizeRoundingA == sampleSizeRounding && iMax < 1.0f / fB) {
                iMax <<= 1;
            }
            options.inSampleSize = iMax;
            if (imageTypeD == ImageHeaderParser.ImageType.JPEG) {
                float fMin2 = Math.min(iMax, 8);
                iFloor = (int) Math.ceil(f2 / fMin2);
                iRound = (int) Math.ceil(f3 / fMin2);
                i9 = iMax / 8;
                if (i9 > 0) {
                    iFloor /= i9;
                    iRound /= i9;
                }
            } else if (imageTypeD != ImageHeaderParser.ImageType.PNG) {
                float f7 = iMax;
                iFloor = (int) Math.floor(f2 / f7);
                dFloor = Math.floor(f3 / f7);
                iRound = (int) dFloor;
            } else {
                float f8 = iMax;
                iFloor = (int) Math.floor(f2 / f8);
                dFloor = Math.floor(f3 / f8);
                iRound = (int) dFloor;
            }
            dB = downsampleStrategy.b(iFloor, iRound, i13, i3);
            if (dB <= 1.0d) {
                d = dB;
            } else {
                d = 1.0d / dB;
            }
            int iRound4 = (int) Math.round(d * 2.147483647E9d);
            int i21 = (int) ((((double) iRound4) * dB) + 0.5d);
            options.inTargetDensity = (int) (((dB / ((double) (i21 / iRound4))) * ((double) i21)) + 0.5d);
            if (dB <= 1.0d) {
                d2 = dB;
            } else {
                d2 = 1.0d / dB;
            }
            int iRound5 = (int) Math.round(d2 * 2.147483647E9d);
            options.inDensity = iRound5;
            i8 = options.inTargetDensity;
            if (i8 > 0) {
                options.inTargetDensity = 0;
                options.inDensity = 0;
            } else {
                options.inTargetDensity = 0;
                options.inDensity = 0;
            }
            str = "Downsampler";
        }
        boolean zC = this.e.c(i13, i3, z4, z3);
        if (zC) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        if (!zC) {
            if (decodeFormat != DecodeFormat.PREFER_ARGB_8888) {
                try {
                    zHasAlpha = a0Var.d().hasAlpha();
                } catch (IOException unused) {
                    if (Log.isLoggable(str, 3)) {
                        Objects.toString(decodeFormat);
                    }
                    zHasAlpha = false;
                }
                Bitmap.Config config2 = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
                options.inPreferredConfig = config2;
                if (config2 == Bitmap.Config.RGB_565) {
                    options.inDither = true;
                }
            } else {
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            }
        }
        int i22 = Build.VERSION.SDK_INT;
        if (i11 < 0 || i12 < 0 || !z2) {
            int i23 = options.inTargetDensity;
            float f9 = i23 > 0 && (i4 = options.inDensity) > 0 && i23 != i4 ? i23 / options.inDensity : 1.0f;
            float f10 = options.inSampleSize;
            int iCeil = (int) Math.ceil(i11 / f10);
            int iCeil2 = (int) Math.ceil(i12 / f10);
            int iRound6 = Math.round(iCeil * f9);
            i3 = Math.round(iCeil2 * f9);
            i13 = iRound6;
        }
        ?? r9 = 0;
        if (i13 > 0 && i3 > 0) {
            if (i22 < 26) {
                config = null;
            } else if (options.inPreferredConfig != Bitmap.Config.HARDWARE) {
                config = options.outConfig;
            }
            if (config == null) {
                config = options.inPreferredConfig;
            }
            options.inBitmap = r7.b(i13, i3, config);
        }
        if (preferredColorSpace != null) {
            if (i22 >= 28) {
                options.inPreferredColorSpace = ColorSpace.get(preferredColorSpace == PreferredColorSpace.DISPLAY_P3 && options.outColorSpace != null && options.outColorSpace.isWideGamut() ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
            } else if (i22 >= 26) {
                ColorSpace.Named unused2 = ColorSpace.Named.SRGB;
                options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
        }
        ?? C = c(a0Var, options, bVar, r7);
        bVar.a(C, r7);
        if (Log.isLoggable(str, 2)) {
            d(C);
            d(options.inBitmap);
            Thread.currentThread().getName();
            SystemClock.elapsedRealtimeNanos();
        }
        if (C != 0) {
            C.setDensity(this.b.densityDpi);
            switch (iC) {
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    Matrix matrix = new Matrix();
                    switch (iC) {
                        case 2:
                            matrix.setScale(-1.0f, 1.0f);
                            break;
                        case 3:
                            matrix.setRotate(180.0f);
                            break;
                        case 4:
                            matrix.setRotate(180.0f);
                            matrix.postScale(-1.0f, 1.0f);
                            break;
                        case 5:
                            matrix.setRotate(90.0f);
                            matrix.postScale(-1.0f, 1.0f);
                            break;
                        case 6:
                            matrix.setRotate(90.0f);
                            break;
                        case 7:
                            matrix.setRotate(-90.0f);
                            matrix.postScale(-1.0f, 1.0f);
                            break;
                        case 8:
                            matrix.setRotate(-90.0f);
                            break;
                    }
                    RectF rectF = new RectF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, C.getWidth(), C.getHeight());
                    matrix.mapRect(rectF);
                    Bitmap bitmap = r7.get(Math.round(rectF.width()), Math.round(rectF.height()), C.getConfig() != null ? C.getConfig() : Bitmap.Config.ARGB_8888);
                    matrix.postTranslate(-rectF.left, -rectF.top);
                    bitmap.setHasAlpha(C.hasAlpha());
                    h0.a(C, bitmap, matrix);
                    r9 = bitmap;
                    break;
                default:
                    r9 = C;
                    break;
            }
            if (!C.equals(r9)) {
                r7.c(C);
            }
        }
        return r9;
    }

    public class a implements b {
        @Override // com.bumptech.glide.load.resource.bitmap.u.b
        public final void b() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.u.b
        public final void a(Bitmap bitmap, com.bumptech.glide.load.engine.bitmap_recycle.d dVar) {
        }
    }
}
