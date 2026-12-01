package c1;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.media.ExifInterface;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.util.AndroidRuntimeException;
import android.util.Base64;
import android.webkit.URLUtil;
import androidx.annotation.RequiresApi;
import aq0.a0;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {

    public static class a extends android.taobao.windvane.connect.c<android.taobao.windvane.connect.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f6257a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ b f6258b;

        public a(Context context, b bVar) {
            this.f6257a = context;
            this.f6258b = bVar;
        }

        @Override // android.taobao.windvane.connect.c
        public final void onError(int i12, String str) {
            b bVar = this.f6258b;
            if (bVar != null) {
                bVar.error("error get resource, code=[" + i12 + "],msg=[" + str + "]");
            }
        }

        @Override // android.taobao.windvane.connect.c
        public final void onFinish(android.taobao.windvane.connect.e eVar, int i12) {
            android.taobao.windvane.connect.e eVar2 = eVar;
            b bVar = this.f6258b;
            try {
                if ((eVar2.f797a == 200) && "mounted".equals(Environment.getExternalStorageState())) {
                    if (i.e(this.f6257a, BitmapFactory.decodeStream(new ByteArrayInputStream(eVar2.f799c)))) {
                        bVar.success();
                        return;
                    }
                }
                bVar.error("bad resource");
            } catch (Exception e12) {
                bVar.error(e12.getMessage());
            } catch (OutOfMemoryError e13) {
                bVar.error(e13.getMessage());
            }
        }
    }

    public interface b {
        void error(String str);

        void success();
    }

    public static int a(ExifInterface exifInterface) {
        int attributeInt = exifInterface.getAttributeInt("Orientation", 1);
        if (attributeInt == 3) {
            return 180;
        }
        if (attributeInt != 6) {
            return attributeInt != 8 ? 0 : 270;
        }
        return 90;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0072 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:? A[SYNTHETIC] */
    @RequiresApi(api = 29)
    public static int b(Context context, Uri uri) throws Throwable {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        FileInputStream fileInputStream;
        Exception e12;
        int iA = 0;
        if (context == null) {
            return 0;
        }
        try {
            return a(h.a(context.getContentResolver().openInputStream(MediaStore.setRequireOriginal(uri))));
        } catch (Exception unused) {
            FileInputStream fileInputStream2 = null;
            try {
                try {
                    parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
                    try {
                        fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                        try {
                            try {
                                iA = a(g.a(fileInputStream));
                                try {
                                    fileInputStream.close();
                                } catch (Exception e13) {
                                    e13.printStackTrace();
                                }
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Exception e14) {
                                e12 = e14;
                                e12.printStackTrace();
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                    } catch (Exception e15) {
                                        e15.printStackTrace();
                                    }
                                }
                                if (parcelFileDescriptorOpenFileDescriptor != null) {
                                    parcelFileDescriptorOpenFileDescriptor.close();
                                }
                                return iA;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream2 = fileInputStream;
                            if (fileInputStream2 != null) {
                                try {
                                    fileInputStream2.close();
                                } catch (Exception e16) {
                                    e16.printStackTrace();
                                }
                            }
                            if (parcelFileDescriptorOpenFileDescriptor != null) {
                                throw th;
                            }
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                                throw th;
                            } catch (Exception e17) {
                                e17.printStackTrace();
                                throw th;
                            }
                        }
                    } catch (Exception e18) {
                        e12 = e18;
                        fileInputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                        if (fileInputStream2 != null) {
                            fileInputStream2.close();
                        }
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                            throw th;
                        }
                        parcelFileDescriptorOpenFileDescriptor.close();
                        throw th;
                    }
                } catch (Exception e19) {
                    e19.printStackTrace();
                    return iA;
                }
            } catch (Exception e22) {
                fileInputStream = null;
                e12 = e22;
                parcelFileDescriptorOpenFileDescriptor = null;
            } catch (Throwable th4) {
                th = th4;
                parcelFileDescriptorOpenFileDescriptor = null;
            }
            return iA;
        }
    }

    public static Bitmap c(int i12, String str) {
        if (i12 > 10240) {
            i12 = 10240;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        int i13 = options.outHeight;
        int i14 = options.outWidth;
        if (i13 <= i14) {
            i13 = i14;
        }
        int iRound = Math.round(i13 / i12);
        options.inSampleSize = iRound >= 1 ? iRound : 1;
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(str, options);
    }

    public static Bitmap d(Context context, Uri uri, int i12) {
        if (context != null) {
            if (i12 > 10240) {
                i12 = 10240;
            }
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                int i13 = 1;
                options.inJustDecodeBounds = true;
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
                BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
                int iRound = Math.round(Math.max(options.outHeight, options.outWidth) / i12);
                if (iRound >= 1) {
                    i13 = iRound;
                }
                options.inSampleSize = i13;
                options.inJustDecodeBounds = false;
                return BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00e5 A[Catch: IOException -> 0x00e1, TRY_LEAVE, TryCatch #5 {IOException -> 0x00e1, blocks: (B:41:0x00da, B:45:0x00e5), top: B:62:0x00da }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v8, types: [android.os.ParcelFileDescriptor] */
    public static boolean e(Context context, Bitmap bitmap) throws Throwable {
        FileOutputStream fileOutputStream;
        AssetFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = 0;
        autoCloseOutputStream = 0;
        if (Build.VERSION.SDK_INT >= 29) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Environment.DIRECTORY_PICTURES);
            String strB = a0.b(sb2, File.separator, "wv_save_image");
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", String.valueOf(System.currentTimeMillis()));
            contentValues.put("mime_type", "image/jpeg");
            contentValues.put("is_pending", (Integer) 1);
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = "relative_path";
            contentValues.put("relative_path", strB);
            Uri contentUri = MediaStore.Images.Media.getContentUri("external_primary");
            ContentResolver contentResolver = context.getContentResolver();
            Uri uriInsert = contentResolver.insert(contentUri, contentValues);
            try {
                try {
                    try {
                        if (uriInsert == null) {
                            new AndroidRuntimeException("android Q: save image error for uri is null").printStackTrace();
                            contentResolver = contentResolver;
                        } else {
                            parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uriInsert, "w", null);
                            try {
                                fileOutputStream = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                                try {
                                    if (bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream)) {
                                        contentValues.clear();
                                        contentValues.put("is_pending", (Integer) 0);
                                        contentResolver.update(uriInsert, contentValues, null, null);
                                        try {
                                            fileOutputStream.flush();
                                            fileOutputStream.close();
                                            parcelFileDescriptorOpenFileDescriptor.close();
                                            return true;
                                        } catch (IOException e12) {
                                            e12.printStackTrace();
                                            return true;
                                        }
                                    }
                                    new AndroidRuntimeException("android Q: save image failed").printStackTrace();
                                    fileOutputStream.flush();
                                    fileOutputStream.close();
                                    parcelFileDescriptorOpenFileDescriptor.close();
                                    contentResolver = contentResolver;
                                } catch (IOException e13) {
                                    e = e13;
                                    e.printStackTrace();
                                    contentResolver.delete(uriInsert, null, null);
                                    if (fileOutputStream != null) {
                                        fileOutputStream.flush();
                                        fileOutputStream.close();
                                    }
                                    if (parcelFileDescriptorOpenFileDescriptor != 0) {
                                        parcelFileDescriptorOpenFileDescriptor.close();
                                    }
                                }
                            } catch (IOException e14) {
                                e = e14;
                                fileOutputStream = null;
                            } catch (Throwable th2) {
                                th = th2;
                                if (autoCloseOutputStream != 0) {
                                    try {
                                        autoCloseOutputStream.flush();
                                        autoCloseOutputStream.close();
                                        if (parcelFileDescriptorOpenFileDescriptor != 0) {
                                            parcelFileDescriptorOpenFileDescriptor.close();
                                        }
                                    } catch (IOException e15) {
                                        e15.printStackTrace();
                                        throw th;
                                    }
                                } else if (parcelFileDescriptorOpenFileDescriptor != 0) {
                                    parcelFileDescriptorOpenFileDescriptor.close();
                                }
                                throw th;
                            }
                        }
                    } catch (IOException e16) {
                        e16.printStackTrace();
                        contentResolver = e16;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    autoCloseOutputStream = "_display_name";
                }
            } catch (IOException e17) {
                e = e17;
                parcelFileDescriptorOpenFileDescriptor = 0;
                fileOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                parcelFileDescriptorOpenFileDescriptor = 0;
            }
            n.g();
        } else {
            File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), String.valueOf(System.currentTimeMillis()));
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream2);
                fileOutputStream2.close();
                MediaScannerConnection.scanFile(context, new String[]{file.getAbsolutePath()}, new String[]{"image/jpeg"}, null);
                return true;
            } catch (FileNotFoundException e18) {
                e18.printStackTrace();
            } catch (IOException e19) {
                e19.printStackTrace();
            }
        }
        return false;
    }

    public static void f(Context context, String str, b bVar) {
        if (URLUtil.isHttpUrl(str) || URLUtil.isHttpsUrl(str)) {
            android.taobao.windvane.connect.b bVarC = android.taobao.windvane.connect.b.c();
            a aVar = new a(context, bVar);
            bVarC.getClass();
            if (str == null) {
                return;
            }
            a1.b.b().a(new android.taobao.windvane.connect.a(str, aVar));
            return;
        }
        if (str.startsWith("data:")) {
            try {
                byte[] bArrDecode = Base64.decode(str.substring(str.indexOf(",") + 1).getBytes(), 0);
                if (e(context, BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length))) {
                    bVar.success();
                }
            } catch (Throwable th2) {
                bVar.error(th2.getMessage());
            }
        }
    }

    public static BitmapDrawable g(Resources resources, String str) {
        try {
            try {
                return new BitmapDrawable(resources, BitmapFactory.decodeStream(new ByteArrayInputStream(Base64.decode(str, 0))));
            } catch (OutOfMemoryError e12) {
                e12.printStackTrace();
                return null;
            }
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static Bitmap h(Bitmap bitmap, long j12, long j13) {
        int i12;
        int i13;
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width > height) {
            i13 = width;
            i12 = height;
        } else {
            i12 = width;
            i13 = height;
        }
        if (i13 <= j12 && i12 <= j13) {
            return bitmap;
        }
        float f12 = j12 / i13;
        float f13 = j13 / i12;
        if (f12 >= f13) {
            f12 = f13;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(f12, f12);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }
}
