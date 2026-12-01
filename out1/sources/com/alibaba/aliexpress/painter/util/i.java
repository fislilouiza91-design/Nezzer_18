package com.alibaba.aliexpress.painter.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.taobao.windvane.view.AbstractNaviBar;
import android.util.DisplayMetrics;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Deprecated
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f7994a = true;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f7995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Bitmap f7996b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public File f7997c;
    }

    public static File a(Context context, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1861138812")) {
            return (File) iSurgeon.surgeon$dispatch("1861138812", new Object[]{context, str, str2, 1000, 204800});
        }
        a aVarB = b(context, str, str2, 1000, 204800);
        if (aVarB != null) {
            return aVarB.f7997c;
        }
        return null;
    }

    public static a b(Context context, String str, String str2, int i10, int i11) {
        int i12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-126368746")) {
            return (a) iSurgeon.surgeon$dispatch("-126368746", new Object[]{context, str, str2, Integer.valueOf(i10), Integer.valueOf(i11)});
        }
        try {
            File file = new File(e.j(context), str2);
            File parentFile = file.getParentFile();
            if (!parentFile.exists()) {
                parentFile.mkdirs();
            }
            try {
                file.createNewFile();
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            try {
                int attributeInt = new ExifInterface(str).getAttributeInt("Orientation", 1);
                if (attributeInt == 3) {
                    i12 = 180;
                } else if (attributeInt != 6) {
                    i12 = attributeInt != 8 ? 0 : 270;
                } else {
                    i12 = 90;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            a aVarH = h(i10, i10, str);
            Bitmap bitmap = aVarH.f7996b;
            if (i12 > 0) {
                Matrix matrix = new Matrix();
                matrix.postRotate(i12);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                bitmap.recycle();
                bitmap = bitmapCreateBitmap;
            }
            int i13 = AbstractNaviBar.NAVI_BAR_ID;
            int length = i11;
            while (length >= length && i13 > 0) {
                i13 -= 10;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.JPEG, i13, byteArrayOutputStream);
                length = byteArrayOutputStream.toByteArray().length;
                if (c.d()) {
                    com.aliexpress.service.utils.l.a("ImageUtil", "IMG Size: " + length + "//IMG Quality: " + i13, new Object[0]);
                }
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                bitmap.compress(Bitmap.CompressFormat.JPEG, i13, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (Exception unused) {
                com.aliexpress.service.utils.l.c("ImageUtil", "Error on saving file", new Object[0]);
            }
            aVarH.f7997c = file;
            return aVarH;
        } catch (Exception e12) {
            com.aliexpress.service.utils.l.d("ImageUtil", e12, new Object[0]);
            return null;
        }
    }

    public static File c(AEApp aEApp, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "613599062") ? (File) iSurgeon.surgeon$dispatch("613599062", new Object[]{aEApp, str, str2, 1000, 204800}) : d(aEApp, str, str2, 1000, 204800).f7997c;
    }

    public static a d(AEApp aEApp, String str, String str2, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-300222992")) {
            return (a) iSurgeon.surgeon$dispatch("-300222992", new Object[]{aEApp, str, str2, Integer.valueOf(i10), Integer.valueOf(i11)});
        }
        File file = new File(e.j(aEApp), str2);
        File parentFile = file.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        try {
            file.createNewFile();
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        a aVarH = h(i10, i10, str);
        Bitmap bitmap = aVarH.f7996b;
        int i12 = AbstractNaviBar.NAVI_BAR_ID;
        int length = i11;
        while (length >= i11 && i12 > 0) {
            i12 -= 10;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, i12, byteArrayOutputStream);
            length = byteArrayOutputStream.toByteArray().length;
            if (c.d()) {
                com.aliexpress.service.utils.l.a("ImageUtil", androidx.emoji2.text.flatbuffer.d.a(length, i12, "IMG Size: ", "//IMG Quality: "), new Object[0]);
            }
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.JPEG, i12, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception unused) {
            com.aliexpress.service.utils.l.c("ImageUtil", "Error on saving file", new Object[0]);
        }
        aVarH.f7997c = file;
        return aVarH;
    }

    public static Bitmap e(Context context, String str) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1192254558") ? (Bitmap) iSurgeon.surgeon$dispatch("1192254558", new Object[]{context, str, 0, 0, Float.valueOf(1.0f)}) : f(context, str, 0, 0, Bitmap.Config.ARGB_8888);
    }

    /* JADX WARN: Code duplicated, block: B:171:0x0245  */
    /* JADX WARN: Code duplicated, block: B:180:0x0277 A[Catch: IOException -> 0x01bf, TRY_ENTER, TRY_LEAVE, TryCatch #24 {IOException -> 0x01bf, blocks: (B:101:0x01ba, B:180:0x0277), top: B:213:0x0078 }] */
    /* JADX WARN: Code duplicated, block: B:187:0x0286  */
    /* JADX WARN: Code duplicated, block: B:205:0x026d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x02ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x02b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00f0 A[Catch: IOException -> 0x00ee, all -> 0x020f, Exception -> 0x0213, TRY_ENTER, TRY_LEAVE, TryCatch #15 {IOException -> 0x00ee, blocks: (B:17:0x0087, B:19:0x00a2, B:29:0x00b5, B:28:0x00b2, B:53:0x00f0, B:57:0x00ff), top: B:211:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0131 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0133 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:73:0x013e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0140 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:76:0x014b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x014d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:84:0x0169 A[Catch: all -> 0x01e6, Exception -> 0x01e9, IOException -> 0x01ec, TryCatch #40 {IOException -> 0x01ec, Exception -> 0x01e9, all -> 0x01e6, blocks: (B:60:0x0111, B:81:0x0161, B:82:0x0165, B:84:0x0169, B:87:0x0170), top: B:223:0x0111 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x018c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [java.io.InputStream, qe.d] */
    /* JADX WARN: Type inference failed for: r13v9 */
    public static Bitmap f(Context context, String str, int i10, int i11, Bitmap.Config config) throws IOException {
        Throwable th2;
        FileInputStream fileInputStream;
        ?? r13;
        ?? dVar;
        Bitmap bitmap;
        ?? r14;
        FileInputStream fileInputStream2;
        qe.d dVar2;
        long jCurrentTimeMillis;
        Bitmap bitmap2;
        ?? r15;
        FileInputStream fileInputStream3;
        ?? r16;
        int i12;
        int iMax;
        int iK;
        Bitmap bitmapDecodeStream;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1379752634")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("1379752634", new Object[]{context, str, Integer.valueOf(i10), Integer.valueOf(i11), Float.valueOf(1.0f), config});
        }
        if (c.d()) {
            com.aliexpress.service.utils.l.a("ImageUtil", androidx.room.j.d(i10, "required: ", i11, Constants.Prefix.COLOR_PREFIX, "factor:1.0"), new Object[0]);
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int iMin = displayMetrics != null ? Math.min(Math.max(displayMetrics.heightPixels, displayMetrics.widthPixels), 2048) : 1000;
        int iMin2 = Math.min(i10, iMin);
        int iMin3 = Math.min(i11, iMin);
        Bitmap bitmapA = null;
        bitmapA = null;
        bitmapA = null;
        bitmapA = null;
        bitmapA = null;
        bitmapA = null;
        bitmapA = null;
        bitmapA = null;
        bitmapA = null;
        bitmapA = null;
         = 0;
        bitmapA = null;
        bitmapA = null;
        ?? r11 = 0;
        bitmapA = null;
        bitmapA = null;
        try {
            try {
                fileInputStream = new FileInputStream(new File(str));
                try {
                    try {
                        dVar = new qe.d(fileInputStream);
                        try {
                            try {
                                HashMap map = new HashMap();
                                boolean zI = dVar.i();
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                qe.a aVarF = dVar.f();
                                boolean zH = dVar.h();
                                if (!dVar.i()) {
                                    BitmapFactory.Options options = new BitmapFactory.Options();
                                    options.inJustDecodeBounds = true;
                                    BitmapFactory.decodeStream(dVar, null, options);
                                    dVar.close();
                                    fileInputStream3 = new FileInputStream(new File(str));
                                    dVar2 = new qe.d(fileInputStream3);
                                    int i13 = options.outWidth;
                                    i12 = options.outHeight;
                                    if (iMin2 <= 0) {
                                        if (iMin2 > 0) {
                                            if (iMin2 <= 0) {
                                                if (iMin2 > 0) {
                                                }
                                                iMax = 1;
                                            } else {
                                                if (iMin2 > 0) {
                                                }
                                                iMax = 1;
                                            }
                                        } else if (iMin2 <= 0) {
                                            if (iMin2 > 0) {
                                            }
                                            iMax = 1;
                                        } else {
                                            if (iMin2 > 0) {
                                            }
                                            iMax = 1;
                                        }
                                    } else if (iMin2 > 0) {
                                        if (iMin2 <= 0) {
                                            if (iMin2 > 0) {
                                            }
                                            iMax = 1;
                                        } else {
                                            if (iMin2 > 0) {
                                            }
                                            iMax = 1;
                                        }
                                    } else if (iMin2 <= 0) {
                                        if (iMin2 > 0) {
                                        }
                                        iMax = 1;
                                    } else {
                                        if (iMin2 > 0) {
                                        }
                                        iMax = 1;
                                    }
                                    iK = k(iMax);
                                    while (true) {
                                        if (i12 / iK > 2048) {
                                        }
                                        bitmap = null;
                                        bitmap = null;
                                        bitmap2 = null;
                                        iK = k(iK + 1);
                                    }
                                    options.inJustDecodeBounds = false;
                                    options.inSampleSize = iK;
                                    options.inPreferredConfig = config;
                                    bitmap = null;
                                    bitmap = null;
                                    bitmap2 = null;
                                    bitmapDecodeStream = BitmapFactory.decodeStream(dVar2, null, options);
                                    jCurrentTimeMillis = System.currentTimeMillis();
                                    bitmapA = bitmapDecodeStream;
                                    fileInputStream2 = fileInputStream3;
                                    m(map, zI, jCurrentTimeMillis2, jCurrentTimeMillis, aVarF, zH);
                                    if (bitmapA != null) {
                                        com.aliexpress.service.utils.l.e("ImageUtil", bitmapA.getWidth() + Constants.Prefix.COLOR_PREFIX + bitmapA.getHeight(), new Object[0]);
                                    }
                                    dVar2.close();
                                    fileInputStream2.close();
                                    return bitmapA;
                                }
                                try {
                                    try {
                                        if (f7994a) {
                                            BitmapFactory.Options options2 = new BitmapFactory.Options();
                                            options2.inJustDecodeBounds = true;
                                            BitmapFactory.decodeStream(dVar, null, options2);
                                            try {
                                                dVar.close();
                                            } catch (Exception e10) {
                                                e10.printStackTrace();
                                            }
                                            try {
                                                fileInputStream3 = new FileInputStream(new File(str));
                                                try {
                                                    dVar2 = new qe.d(fileInputStream3);
                                                    try {
                                                        int i14 = options2.outWidth;
                                                        i12 = options2.outHeight;
                                                        try {
                                                            try {
                                                                if (iMin2 <= 0 && iMin3 <= 0) {
                                                                    iMax = Math.max(1, i(i14, iMin2));
                                                                } else if (iMin2 > 0 && iMin3 > 0) {
                                                                    iMax = Math.max(1, i(i12, iMin3));
                                                                } else if (iMin2 <= 0 || iMin3 > 0) {
                                                                    if (iMin2 > 0 || iMin3 <= 0) {
                                                                        iMax = 1;
                                                                    } else {
                                                                        iMax = Math.max(1, Math.max(i(i12, iMin3), i(i14, iMin2)));
                                                                    }
                                                                    iK = k(iMax);
                                                                    while (true) {
                                                                        if (i12 / iK > 2048 && i14 / iK <= 2048) {
                                                                            break;
                                                                        }
                                                                        bitmap = null;
                                                                        bitmap = null;
                                                                        bitmap2 = null;
                                                                        try {
                                                                            iK = k(iK + 1);
                                                                        } catch (IOException e11) {
                                                                            e = e11;
                                                                        } catch (Exception e12) {
                                                                            e = e12;
                                                                            r16 = dVar2;
                                                                            fileInputStream = fileInputStream3;
                                                                            dVar = r16;
                                                                            bitmapA = bitmap2;
                                                                            e.printStackTrace();
                                                                            if (bitmapA != null) {
                                                                                com.aliexpress.service.utils.l.e("ImageUtil", bitmapA.getWidth() + Constants.Prefix.COLOR_PREFIX + bitmapA.getHeight(), new Object[0]);
                                                                            }
                                                                            if (dVar != 0) {
                                                                                dVar.close();
                                                                            }
                                                                            if (fileInputStream != null) {
                                                                                fileInputStream.close();
                                                                            }
                                                                            return bitmapA;
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            r15 = dVar2;
                                                                            fileInputStream = fileInputStream3;
                                                                            th2 = th;
                                                                            r14 = r15;
                                                                            bitmapA = bitmap;
                                                                            r13 = r14;
                                                                            if (bitmapA != null) {
                                                                                com.aliexpress.service.utils.l.e("ImageUtil", bitmapA.getWidth() + Constants.Prefix.COLOR_PREFIX + bitmapA.getHeight(), new Object[0]);
                                                                            }
                                                                            if (r13 != 0) {
                                                                                r13.close();
                                                                            }
                                                                            if (fileInputStream == null) {
                                                                                throw th2;
                                                                            }
                                                                            fileInputStream.close();
                                                                            throw th2;
                                                                        }
                                                                        fileInputStream = fileInputStream3;
                                                                        r11 = dVar2;
                                                                        e.printStackTrace();
                                                                        throw e;
                                                                    }
                                                                    options2.inJustDecodeBounds = false;
                                                                    options2.inSampleSize = iK;
                                                                    options2.inPreferredConfig = config;
                                                                    bitmap = null;
                                                                    bitmap = null;
                                                                    bitmap2 = null;
                                                                    bitmapDecodeStream = BitmapFactory.decodeStream(dVar2, null, options2);
                                                                    jCurrentTimeMillis = System.currentTimeMillis();
                                                                    bitmapA = bitmapDecodeStream;
                                                                    fileInputStream2 = fileInputStream3;
                                                                    m(map, zI, jCurrentTimeMillis2, jCurrentTimeMillis, aVarF, zH);
                                                                    if (bitmapA != null) {
                                                                        com.aliexpress.service.utils.l.e("ImageUtil", bitmapA.getWidth() + Constants.Prefix.COLOR_PREFIX + bitmapA.getHeight(), new Object[0]);
                                                                    }
                                                                    dVar2.close();
                                                                    fileInputStream2.close();
                                                                } else {
                                                                    iMax = Math.max(1, i(i12, iMin));
                                                                }
                                                                jCurrentTimeMillis = System.currentTimeMillis();
                                                                bitmapA = bitmapDecodeStream;
                                                                fileInputStream2 = fileInputStream3;
                                                                m(map, zI, jCurrentTimeMillis2, jCurrentTimeMillis, aVarF, zH);
                                                                if (bitmapA != null) {
                                                                    com.aliexpress.service.utils.l.e("ImageUtil", bitmapA.getWidth() + Constants.Prefix.COLOR_PREFIX + bitmapA.getHeight(), new Object[0]);
                                                                }
                                                                dVar2.close();
                                                                fileInputStream2.close();
                                                            } catch (IOException e13) {
                                                                e = e13;
                                                                bitmap = bitmapDecodeStream;
                                                            } catch (Exception e14) {
                                                                e = e14;
                                                                dVar = dVar2;
                                                                fileInputStream = fileInputStream3;
                                                                bitmapA = bitmapDecodeStream;
                                                                e.printStackTrace();
                                                                if (bitmapA != null) {
                                                                    com.aliexpress.service.utils.l.e("ImageUtil", bitmapA.getWidth() + Constants.Prefix.COLOR_PREFIX + bitmapA.getHeight(), new Object[0]);
                                                                }
                                                                if (dVar != 0) {
                                                                    dVar.close();
                                                                }
                                                                if (fileInputStream != null) {
                                                                    fileInputStream.close();
                                                                }
                                                                return bitmapA;
                                                            } catch (Throwable th4) {
                                                                r13 = dVar2;
                                                                fileInputStream = fileInputStream3;
                                                                th2 = th4;
                                                                bitmapA = bitmapDecodeStream;
                                                            }
                                                            iK = k(iMax);
                                                            while (true) {
                                                                if (i12 / iK > 2048) {
                                                                }
                                                                bitmap = null;
                                                                bitmap = null;
                                                                bitmap2 = null;
                                                                iK = k(iK + 1);
                                                            }
                                                            options2.inJustDecodeBounds = false;
                                                            options2.inSampleSize = iK;
                                                            options2.inPreferredConfig = config;
                                                            bitmap = null;
                                                            bitmap = null;
                                                            bitmap2 = null;
                                                            bitmapDecodeStream = BitmapFactory.decodeStream(dVar2, null, options2);
                                                        } catch (IOException e15) {
                                                            e = e15;
                                                            fileInputStream = fileInputStream3;
                                                            bitmap = null;
                                                            r11 = dVar2;
                                                            e.printStackTrace();
                                                            throw e;
                                                        } catch (Exception e16) {
                                                            e = e16;
                                                            dVar = dVar2;
                                                            fileInputStream = fileInputStream3;
                                                            bitmapA = null;
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            dVar = dVar2;
                                                            fileInputStream = fileInputStream3;
                                                            bitmapA = null;
                                                            th2 = th;
                                                            r13 = dVar;
                                                        }
                                                    } catch (IOException e17) {
                                                        e = e17;
                                                        bitmap = null;
                                                    } catch (Exception e18) {
                                                        e = e18;
                                                        bitmap2 = null;
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        bitmap = null;
                                                    }
                                                } catch (IOException e19) {
                                                    e = e19;
                                                    bitmap = null;
                                                    fileInputStream = fileInputStream3;
                                                    r11 = dVar;
                                                    e.printStackTrace();
                                                    throw e;
                                                } catch (Exception e20) {
                                                    e = e20;
                                                    bitmap2 = null;
                                                    r16 = dVar;
                                                } catch (Throwable th7) {
                                                    bitmap = null;
                                                    th2 = th7;
                                                    fileInputStream = fileInputStream3;
                                                    r14 = dVar;
                                                    bitmapA = bitmap;
                                                    r13 = r14;
                                                }
                                            } catch (IOException e21) {
                                                e = e21;
                                                bitmap = null;
                                            } catch (Exception e22) {
                                                e = e22;
                                                bitmap2 = null;
                                                dVar = dVar;
                                            } catch (Throwable th8) {
                                                th = th8;
                                                bitmap = null;
                                                r15 = dVar;
                                            }
                                        } else {
                                            try {
                                                dVar.close();
                                            } catch (IOException e23) {
                                                e23.printStackTrace();
                                            }
                                            fileInputStream2 = new FileInputStream(new File(str));
                                            try {
                                                dVar2 = new qe.d(fileInputStream2);
                                                try {
                                                    bitmapA = o.a(dVar2);
                                                    jCurrentTimeMillis = System.currentTimeMillis();
                                                    m(map, zI, jCurrentTimeMillis2, jCurrentTimeMillis, aVarF, zH);
                                                    if (bitmapA != null && c.d()) {
                                                        com.aliexpress.service.utils.l.e("ImageUtil", bitmapA.getWidth() + Constants.Prefix.COLOR_PREFIX + bitmapA.getHeight(), new Object[0]);
                                                    }
                                                    try {
                                                        dVar2.close();
                                                    } catch (IOException e24) {
                                                        e24.printStackTrace();
                                                    }
                                                    fileInputStream2.close();
                                                } catch (IOException e25) {
                                                    e = e25;
                                                    fileInputStream = fileInputStream2;
                                                    bitmap = bitmapA;
                                                } catch (Exception e26) {
                                                    e = e26;
                                                    dVar = dVar2;
                                                    fileInputStream = fileInputStream2;
                                                    e.printStackTrace();
                                                    if (bitmapA != null) {
                                                        com.aliexpress.service.utils.l.e("ImageUtil", bitmapA.getWidth() + Constants.Prefix.COLOR_PREFIX + bitmapA.getHeight(), new Object[0]);
                                                    }
                                                    if (dVar != 0) {
                                                        try {
                                                            dVar.close();
                                                        } catch (IOException e27) {
                                                            e27.printStackTrace();
                                                        }
                                                    }
                                                    if (fileInputStream != null) {
                                                        fileInputStream.close();
                                                    }
                                                    return bitmapA;
                                                } catch (Throwable th9) {
                                                    th = th9;
                                                    dVar = dVar2;
                                                    fileInputStream = fileInputStream2;
                                                    th2 = th;
                                                    r13 = dVar;
                                                    if (bitmapA != null) {
                                                        com.aliexpress.service.utils.l.e("ImageUtil", bitmapA.getWidth() + Constants.Prefix.COLOR_PREFIX + bitmapA.getHeight(), new Object[0]);
                                                    }
                                                    if (r13 != 0) {
                                                        try {
                                                            r13.close();
                                                        } catch (IOException e28) {
                                                            e28.printStackTrace();
                                                        }
                                                    }
                                                    if (fileInputStream == null) {
                                                        throw th2;
                                                    }
                                                    try {
                                                        fileInputStream.close();
                                                        throw th2;
                                                    } catch (IOException e29) {
                                                        e29.printStackTrace();
                                                        throw th2;
                                                    }
                                                }
                                            } catch (IOException e30) {
                                                e = e30;
                                                fileInputStream = fileInputStream2;
                                                bitmap = null;
                                                r11 = dVar;
                                                try {
                                                    e.printStackTrace();
                                                    throw e;
                                                } catch (Throwable th10) {
                                                    th2 = th10;
                                                    r14 = r11;
                                                    bitmapA = bitmap;
                                                    r13 = r14;
                                                    if (bitmapA != null) {
                                                        com.aliexpress.service.utils.l.e("ImageUtil", bitmapA.getWidth() + Constants.Prefix.COLOR_PREFIX + bitmapA.getHeight(), new Object[0]);
                                                    }
                                                    if (r13 != 0) {
                                                        r13.close();
                                                    }
                                                    if (fileInputStream == null) {
                                                        throw th2;
                                                    }
                                                    fileInputStream.close();
                                                    throw th2;
                                                }
                                            } catch (Exception e31) {
                                                e = e31;
                                                fileInputStream = fileInputStream2;
                                                e.printStackTrace();
                                                if (bitmapA != null) {
                                                    com.aliexpress.service.utils.l.e("ImageUtil", bitmapA.getWidth() + Constants.Prefix.COLOR_PREFIX + bitmapA.getHeight(), new Object[0]);
                                                }
                                                if (dVar != 0) {
                                                    dVar.close();
                                                }
                                                if (fileInputStream != null) {
                                                    fileInputStream.close();
                                                }
                                                return bitmapA;
                                            } catch (Throwable th11) {
                                                th2 = th11;
                                                fileInputStream = fileInputStream2;
                                                r13 = dVar;
                                            }
                                        }
                                    } catch (Exception e32) {
                                        e = e32;
                                        e.printStackTrace();
                                        if (bitmapA != null && c.d()) {
                                            com.aliexpress.service.utils.l.e("ImageUtil", bitmapA.getWidth() + Constants.Prefix.COLOR_PREFIX + bitmapA.getHeight(), new Object[0]);
                                        }
                                        if (dVar != 0) {
                                            dVar.close();
                                        }
                                        if (fileInputStream != null) {
                                            fileInputStream.close();
                                        }
                                        return bitmapA;
                                    }
                                    return bitmapA;
                                } catch (Throwable th12) {
                                    th = th12;
                                    th2 = th;
                                    r13 = dVar;
                                    if (bitmapA != null) {
                                        com.aliexpress.service.utils.l.e("ImageUtil", bitmapA.getWidth() + Constants.Prefix.COLOR_PREFIX + bitmapA.getHeight(), new Object[0]);
                                    }
                                    if (r13 != 0) {
                                        r13.close();
                                    }
                                    if (fileInputStream == null) {
                                        throw th2;
                                    }
                                    fileInputStream.close();
                                    throw th2;
                                }
                            } catch (IOException e33) {
                                e = e33;
                            }
                        } catch (Exception e34) {
                            e = e34;
                        } catch (Throwable th13) {
                            th = th13;
                        }
                    } catch (IOException e35) {
                        e = e35;
                        bitmap = null;
                        r11 = 0;
                    } catch (Exception e36) {
                        e = e36;
                        bitmapA = null;
                        dVar = bitmapA;
                        e.printStackTrace();
                        if (bitmapA != null) {
                            com.aliexpress.service.utils.l.e("ImageUtil", bitmapA.getWidth() + Constants.Prefix.COLOR_PREFIX + bitmapA.getHeight(), new Object[0]);
                        }
                        if (dVar != 0) {
                            dVar.close();
                        }
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return bitmapA;
                    } catch (Throwable th14) {
                        th2 = th14;
                        bitmapA = null;
                        r13 = bitmapA;
                    }
                } catch (IOException e37) {
                    e = e37;
                    bitmap = null;
                } catch (Exception e38) {
                    e = e38;
                } catch (Throwable th15) {
                    th2 = th15;
                }
            } catch (IOException e39) {
                e39.printStackTrace();
            }
        } catch (IOException e40) {
            e = e40;
            bitmap = null;
            fileInputStream = null;
        } catch (Exception e41) {
            e = e41;
            fileInputStream = null;
            dVar = 0;
        } catch (Throwable th16) {
            th2 = th16;
            fileInputStream = null;
            r13 = 0;
        }
        if (bitmapA != null && c.d()) {
            com.aliexpress.service.utils.l.e("ImageUtil", bitmapA.getWidth() + Constants.Prefix.COLOR_PREFIX + bitmapA.getHeight(), new Object[0]);
        }
        if (r13 != 0) {
            r13.close();
        }
        if (fileInputStream == null) {
            throw th2;
        }
        fileInputStream.close();
        throw th2;
    }

    public static Bitmap g(ByteArrayInputStream byteArrayInputStream) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-531675791")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("-531675791", new Object[]{byteArrayInputStream, Boolean.FALSE});
        }
        Bitmap bitmapDecodeStream = null;
        try {
            try {
                try {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = false;
                        options.inPreferredConfig = Bitmap.Config.RGB_565;
                        bitmapDecodeStream = BitmapFactory.decodeStream(byteArrayInputStream, null, options);
                        if (bitmapDecodeStream != null && c.d()) {
                            com.aliexpress.service.utils.l.e("ImageUtil", bitmapDecodeStream.getWidth() + Constants.Prefix.COLOR_PREFIX + bitmapDecodeStream.getHeight(), new Object[0]);
                        }
                        byteArrayInputStream.close();
                    } catch (Throwable th2) {
                        try {
                            byteArrayInputStream.close();
                        } catch (IOException e10) {
                            e10.printStackTrace();
                        }
                        throw th2;
                    }
                } catch (IOException e11) {
                    e11.printStackTrace();
                    throw e11;
                }
            } catch (Exception e12) {
                e12.printStackTrace();
                byteArrayInputStream.close();
            }
        } catch (IOException e13) {
            e13.printStackTrace();
        }
        return bitmapDecodeStream;
    }

    public static a h(int i10, int i11, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-185880442")) {
            return (a) iSurgeon.surgeon$dispatch("-185880442", new Object[]{str, Integer.valueOf(i10), Integer.valueOf(i11)});
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        int iK = (i10 > 0 || i11 > 0) ? k(Math.max(1, Math.max((options.outWidth / i10) + 1, (options.outHeight / i11) + 1))) : 1;
        options.inJustDecodeBounds = false;
        options.inSampleSize = iK;
        options.inPurgeable = true;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, options);
        a aVar = new a();
        aVar.f7995a = options.inSampleSize;
        aVar.f7996b = bitmapDecodeFile;
        return aVar;
    }

    public static int i(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-240566267") ? ((Integer) iSurgeon.surgeon$dispatch("-240566267", new Object[]{Integer.valueOf(i10), Integer.valueOf(i11)})).intValue() : (int) (((i10 * 1.0f) / i11) + 0.5f);
    }

    public static boolean j(int i10, int i11, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1866393079")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1866393079", new Object[]{str, Integer.valueOf(i10), Integer.valueOf(i11)})).booleanValue();
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        if (Math.max(options.outWidth, options.outHeight) <= i10) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1397294866")) {
                return ((Boolean) iSurgeon2.surgeon$dispatch("1397294866", new Object[]{str, Integer.valueOf(i11)})).booleanValue();
            }
            if ((e.f(new File(str)) * 1000.0d) - ((double) i11) <= 0.0d) {
                return false;
            }
        }
        return true;
    }

    public static int k(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-624610324")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-624610324", new Object[]{Integer.valueOf(i10)})).intValue();
        }
        if (i10 <= 0 || i10 > 1073741824) {
            throw new IllegalArgumentException();
        }
        int i11 = i10 - 1;
        int i12 = i11 | (i11 >> 16);
        int i13 = i12 | (i12 >> 8);
        int i14 = i13 | (i13 >> 4);
        int i15 = i14 | (i14 >> 2);
        return (i15 | (i15 >> 1)) + 1;
    }

    public static void l(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "892688705")) {
            iSurgeon.surgeon$dispatch("892688705", new Object[]{Boolean.valueOf(z10)});
            return;
        }
        f7994a = z10;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "78524124")) {
            iSurgeon2.surgeon$dispatch("78524124", new Object[0]);
        }
    }

    public static void m(HashMap map, boolean z10, long j10, long j11, qe.a aVar, boolean z11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1423345192")) {
            iSurgeon.surgeon$dispatch("1423345192", new Object[]{map, Boolean.valueOf(z10), Long.valueOf(j10), Long.valueOf(j11), aVar, Boolean.valueOf(z11)});
            return;
        }
        if (z11 && ImageRateUtil.b(ImageRateUtil.Rate.IMAGE_RECODE)) {
            if (aVar != null) {
                map.put("url", aVar.f15446a);
            }
            map.put("webp", (z10 ? Boolean.TRUE : Boolean.FALSE).toString());
            map.put(Log.FIELD_NAME_TIME, a50.a.d(new StringBuilder(), j11 - j10, CodeInputView.EMPTY_TEXT));
            map.put("WebpDecodeBySys", Boolean.toString(f7994a));
            te.g.n().r("IMAGE_DECODE_TIME", map);
            if (c.d()) {
                com.aliexpress.service.utils.l.e("imageDecode", map.toString(), new Object[0]);
            }
        }
    }
}
