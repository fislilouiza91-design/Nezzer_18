package l41;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b implements ue.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // ue.b
    public final Bitmap a(@NonNull bf.a aVar, @NonNull Bitmap bitmap, int i12, int i13) {
        Bitmap.Config config;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "766189023")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("766189023", new Object[]{this, aVar, bitmap, Integer.valueOf(i12), Integer.valueOf(i13)});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-449167506")) {
            return (Bitmap) iSurgeon2.surgeon$dispatch("-449167506", new Object[]{this, aVar, bitmap, Integer.valueOf(i12), Integer.valueOf(i13)});
        }
        if (bitmap.getWidth() > i12 || bitmap.getHeight() > i13) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-310072891")) {
                return (Bitmap) iSurgeon3.surgeon$dispatch("-310072891", new Object[]{this, aVar, bitmap, Integer.valueOf(i12), Integer.valueOf(i13)});
            }
            if ((bitmap.getWidth() != i12 || bitmap.getHeight() != i13) && bitmap.getWidth() != 0 && bitmap.getHeight() != 0) {
                float fMin = Math.min(i12 / bitmap.getWidth(), i13 / bitmap.getHeight());
                int iRound = Math.round(bitmap.getWidth() * fMin);
                int iRound2 = Math.round(bitmap.getHeight() * fMin);
                if (bitmap.getWidth() != iRound || bitmap.getHeight() != iRound2) {
                    int width = (int) (bitmap.getWidth() * fMin);
                    int height = (int) (bitmap.getHeight() * fMin);
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-463162413")) {
                        config = (Bitmap.Config) iSurgeon4.surgeon$dispatch("-463162413", new Object[]{this, bitmap});
                    } else {
                        config = bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888;
                    }
                    Bitmap bitmapC = aVar.c(width, height, config);
                    bitmapC.setHasAlpha(bitmap.hasAlpha());
                    Matrix matrix = new Matrix();
                    matrix.setScale(fMin, fMin);
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "-1840925040")) {
                        iSurgeon5.surgeon$dispatch("-1840925040", new Object[]{this, bitmap, bitmapC, matrix});
                        return bitmapC;
                    }
                    Canvas canvas = new Canvas(bitmapC);
                    canvas.drawBitmap(bitmap, matrix, new Paint(6));
                    canvas.setBitmap(null);
                    return bitmapC;
                }
            }
        }
        return bitmap;
    }

    @Override // ue.b
    @NonNull
    public final String getID() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1386330570") ? (String) iSurgeon.surgeon$dispatch("-1386330570", new Object[]{this}) : "com.aliexpress.module.view.im.toolbar.MenuIconPainterTransformation";
    }
}
