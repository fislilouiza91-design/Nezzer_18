package rf1;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends d<Bitmap> {
    public final int[] d;
    public final RemoteViews e;
    public final Context f;
    public final int g;

    public a(Context context, RemoteViews remoteViews, int... iArr) {
        super(0);
        if (iArr.length == 0) {
            throw new IllegalArgumentException("WidgetIds must have length > 0");
        }
        this.f = context;
        this.e = remoteViews;
        this.d = iArr;
        this.g = 2013724698;
    }

    @Override // rf1.j
    public final void d(@NonNull Object obj, @Nullable sf1.f fVar) {
        RemoteViews remoteViews = this.e;
        remoteViews.setImageViewBitmap(this.g, (Bitmap) obj);
        AppWidgetManager.getInstance(this.f).updateAppWidget(this.d, remoteViews);
    }

    @Override // rf1.j
    public final void h(@Nullable Drawable drawable) {
        RemoteViews remoteViews = this.e;
        remoteViews.setImageViewBitmap(this.g, null);
        AppWidgetManager.getInstance(this.f).updateAppWidget(this.d, remoteViews);
    }
}
