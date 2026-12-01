package kg1;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    /* JADX WARN: Code duplicated, block: B:34:0x0082  */
    /* JADX WARN: Code duplicated, block: B:41:? A[SYNTHETIC] */
    public static Bitmap a(Bitmap bitmap, int i12, int i13) throws Throwable {
        float f12;
        float f13;
        Bitmap bitmap2;
        Throwable th2;
        if (bitmap == null) {
            return null;
        }
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f14 = 1.0f;
        if (width >= height) {
            if (width > i13) {
                f12 = i13 * 1.0f;
                f13 = width;
                f14 = f12 / f13;
            }
        } else if (height > i13) {
            f12 = i13 * 1.0f;
            f13 = height;
            f14 = f12 / f13;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(i12);
        float f15 = 1 * f14;
        matrix.postScale(f15, f15);
        try {
            try {
                bitmap2 = bitmap;
                try {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap2, rect.left, rect.top, rect.right, rect.bottom, matrix, true);
                    if (!bitmap2.isRecycled() && bitmap2 != bitmapCreateBitmap) {
                        bitmap2.recycle();
                    }
                    return bitmapCreateBitmap;
                } catch (OutOfMemoryError unused) {
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmap2, rect.left, rect.top, rect.right / 2, rect.bottom / 2, matrix, true);
                    if (!bitmap2.isRecycled() && bitmap2 != bitmapCreateBitmap2) {
                        bitmap2.recycle();
                    }
                    return bitmapCreateBitmap2;
                }
            } catch (Throwable th3) {
                th = th3;
                th2 = th;
                if (!bitmap.isRecycled()) {
                    throw th2;
                }
                bitmap.recycle();
                throw th2;
            }
        } catch (OutOfMemoryError unused2) {
            bitmap2 = bitmap;
        } catch (Throwable th4) {
            th = th4;
            th2 = th;
            if (!bitmap.isRecycled()) {
                throw th2;
            }
            bitmap.recycle();
            throw th2;
        }
    }

    public static int b(BitmapFactory.Options options, int i12) {
        int i13;
        int i14 = options.outHeight;
        int i15 = options.outWidth;
        if (i15 > i14) {
            i13 = (int) (((i15 * 1.0f) / i14) * 1.0f * i12);
        } else {
            i13 = i12;
            i12 = (int) (((i14 * 1.0f) / i15) * 1.0f * i12);
        }
        int i16 = 1;
        if (i14 <= i12 && i15 <= i13) {
            return 1;
        }
        int i17 = i14 / 2;
        int i18 = i15 / 2;
        while (i17 / i16 > i12 && i18 / i16 > i13) {
            i16 *= 2;
        }
        return i16;
    }

    public static Bitmap c(Context context, Uri uri, int i12, int i13) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        if (uri.getScheme() == null) {
            BitmapFactory.decodeFile(uri.getPath(), options);
            options.inSampleSize = b(options, i12) * i13;
            options.inJustDecodeBounds = false;
            return BitmapFactory.decodeFile(uri.getPath(), options);
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            if (parcelFileDescriptorOpenFileDescriptor != null) {
                FileDescriptor fileDescriptor = parcelFileDescriptorOpenFileDescriptor.getFileDescriptor();
                BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                options.inSampleSize = b(options, i12) * i13;
                options.inJustDecodeBounds = false;
                "ImageSearch-".concat("MediaUtil");
                try {
                    return BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                } catch (OutOfMemoryError unused) {
                    return c(context, uri, i12, 2);
                }
            }
        } catch (FileNotFoundException unused2) {
        }
        return null;
    }
}
