package y6;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface e extends c {
    void draw(Canvas canvas, Matrix matrix, int i10);

    void getBounds(RectF rectF, Matrix matrix, boolean z10);
}
