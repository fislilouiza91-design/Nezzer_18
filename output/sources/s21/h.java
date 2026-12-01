package s21;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.log.TLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static Bitmap a(Bitmap bitmap, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1600647326")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("1600647326", new Object[]{bitmap, Integer.valueOf(i12)});
        }
        try {
            int height = bitmap.getHeight();
            int width = bitmap.getWidth();
            Matrix matrix = new Matrix();
            matrix.postScale(((i12 * width) / height) / width, i12 / height);
            return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, false);
        } catch (Throwable th2) {
            TLog.loge("ImageUtils", th2.toString());
            return null;
        }
    }
}
