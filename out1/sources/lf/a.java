package lf;

import android.app.NotificationChannel;
import android.content.Context;
import android.widget.RemoteViews;
import androidx.core.app.v;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface a {
    void setCustomSound(@NotNull Context context, @Nullable v vVar, @Nullable NotificationChannel notificationChannel);

    void setRemoteViewLocalGifResource(int i10, @NotNull RemoteViews remoteViews, @Nullable String str);
}
