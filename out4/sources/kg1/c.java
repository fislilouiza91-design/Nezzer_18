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
    public static Bitmap a(Bitmap bitmap, int i, int i2) throws Throwable {
        float f;
        float f2;
        Bitmap bitmap2;
        Throwable th;
        if (bitmap == null) {
            return null;
        }
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f3 = 1.0f;
        if (width >= height) {
            if (width > i2) {
                f = i2 * 1.0f;
                f2 = width;
                f3 = f / f2;
            }
        } else if (height > i2) {
            f = i2 * 1.0f;
            f2 = height;
            f3 = f / f2;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        float f4 = 1 * f3;
        matrix.postScale(f4, f4);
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
            } catch (Throwable th2) {
                th = th2;
                th = th;
                if (!bitmap.isRecycled()) {
                    throw th;
                }
                bitmap.recycle();
                throw th;
            }
        } catch (OutOfMemoryError unused2) {
            bitmap2 = bitmap;
        } catch (Throwable th3) {
            th = th3;
            th = th;
            if (!bitmap.isRecycled()) {
                throw th;
            }
            bitmap.recycle();
            throw th;
        }
    }

    public static int b(BitmapFactory.Options options, int i) {
        int i2;
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        if (i4 > i3) {
            i2 = (int) (((i4 * 1.0f) / i3) * 1.0f * i);
        } else {
            i2 = i;
            i = (int) (((i3 * 1.0f) / i4) * 1.0f * i);
        }
        int i5 = 1;
        if (i3 <= i && i4 <= i2) {
            return 1;
        }
        int i6 = i3 / 2;
        int i7 = i4 / 2;
        while (i6 / i5 > i && i7 / i5 > i2) {
            i5 *= 2;
        }
        return i5;
    }

    public static Bitmap c(Context context, Uri uri, int i, int i2) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        if (uri.getScheme() == null) {
            BitmapFactory.decodeFile(uri.getPath(), options);
            options.inSampleSize = b(options, i) * i2;
            options.inJustDecodeBounds = false;
            return BitmapFactory.decodeFile(uri.getPath(), options);
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            if (parcelFileDescriptorOpenFileDescriptor != null) {
                FileDescriptor fileDescriptor = parcelFileDescriptorOpenFileDescriptor.getFileDescriptor();
                BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                options.inSampleSize = b(options, i) * i2;
                options.inJustDecodeBounds = false;
                "ImageSearch-".concat("MediaUtil");
                try {
                    return BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                } catch (OutOfMemoryError unused) {
                    return c(context, uri, i, 2);
                }
            }
        } catch (FileNotFoundException unused2) {
        }
        return null;
    }
}
