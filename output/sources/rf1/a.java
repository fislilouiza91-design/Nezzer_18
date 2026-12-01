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

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f67387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RemoteViews f67388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f67389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f67390g;

    public a(Context context, RemoteViews remoteViews, int... iArr) {
        super(0);
        if (iArr.length == 0) {
            throw new IllegalArgumentException("WidgetIds must have length > 0");
        }
        this.f67389f = context;
        this.f67388e = remoteViews;
        this.f67387d = iArr;
        this.f67390g = 2013724698;
    }

    @Override // rf1.j
    public final void d(@NonNull Object obj, @Nullable sf1.f fVar) {
        RemoteViews remoteViews = this.f67388e;
        remoteViews.setImageViewBitmap(this.f67390g, (Bitmap) obj);
        AppWidgetManager.getInstance(this.f67389f).updateAppWidget(this.f67387d, remoteViews);
    }

    @Override // rf1.j
    public final void h(@Nullable Drawable drawable) {
        RemoteViews remoteViews = this.f67388e;
        remoteViews.setImageViewBitmap(this.f67390g, null);
        AppWidgetManager.getInstance(this.f67389f).updateAppWidget(this.f67387d, remoteViews);
    }
}
