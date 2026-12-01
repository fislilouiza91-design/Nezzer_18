package android.taobao.windvane.jsbridge.api;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.view.View;
import c1.i;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class ScreenCaptureUtil {
    private static final int IMAGE_SAVE_REQUEST_CODE = 1553;

    public static final class BackFragment extends Fragment {
        private Bitmap bmp;

        public BackFragment() {
        }

        @Override // android.app.Fragment
        public void onActivityResult(int i10, int i11, Intent intent) {
            super.onActivityResult(i10, i11, intent);
            if (i10 == ScreenCaptureUtil.IMAGE_SAVE_REQUEST_CODE && i11 == -1) {
                try {
                    if (this.bmp == null) {
                        return;
                    }
                    ScreenCaptureUtil.saveBitmapToPath(getActivity(), this.bmp, intent.getData());
                    ScreenCaptureUtil.notifyNewMedia(intent.getData(), getActivity());
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }

        public void updateBitmap(Bitmap bitmap) {
            this.bmp = bitmap;
        }

        public BackFragment(Bitmap bitmap) {
            this.bmp = bitmap;
        }
    }

    private ScreenCaptureUtil() {
    }

    public static long capture(View view, boolean z10, long j10, long j11, long j12, boolean z11) throws Throwable {
        Bitmap bitmapFromView = getBitmapFromView(view);
        if (bitmapFromView == null) {
            throw new RuntimeException("can't get bitmap from the view");
        }
        android.taobao.windvane.cache.a.b().a(true);
        long jSaveBitmapToCache = WVUtils.saveBitmapToCache(z11 ? i.h(bitmapFromView, j11, j12) : bitmapFromView);
        if (!z10) {
            return jSaveBitmapToCache;
        }
        i.e(view.getContext(), bitmapFromView);
        return jSaveBitmapToCache;
    }

    public static long captureByActivty(Activity activity, boolean z10, long j10, long j11, long j12, boolean z11) throws Throwable {
        activity.getWindow().getDecorView().setDrawingCacheEnabled(true);
        Bitmap drawingCache = activity.getWindow().getDecorView().getDrawingCache();
        if (drawingCache == null) {
            throw new RuntimeException("can't get bitmap from the view");
        }
        android.taobao.windvane.cache.a.b().a(true);
        if (z11) {
            drawingCache = i.h(drawingCache, j11, j12);
        }
        long jSaveBitmapToCache = WVUtils.saveBitmapToCache(drawingCache);
        if (!z10) {
            return jSaveBitmapToCache;
        }
        i.e(activity, drawingCache);
        return jSaveBitmapToCache;
    }

    private static String generateFileName() {
        return "SHOUTAO_" + new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss", Locale.US).format(new Date()) + ".jpg";
    }

    private static Bitmap getBitmapFromView(View view) {
        view.setDrawingCacheEnabled(true);
        view.destroyDrawingCache();
        view.buildDrawingCache();
        return view.getDrawingCache();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void notifyNewMedia(Uri uri, Context context) {
        Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        intent.setData(uri);
        context.sendBroadcast(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void saveBitmapToPath(Context context, Bitmap bitmap, Uri uri) throws IOException {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        FileOutputStream fileOutputStream = null;
        try {
            parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, AHESnapshotModel.KEY_W);
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream2);
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    try {
                        th.printStackTrace();
                    } finally {
                        if (fileOutputStream != null) {
                            fileOutputStream.flush();
                            fileOutputStream.close();
                        }
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            parcelFileDescriptorOpenFileDescriptor = null;
        }
    }
}
