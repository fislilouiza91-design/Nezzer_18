package a10;

import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.media.session.MediaSessionManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class d {
    public static /* bridge */ /* synthetic */ AnimatedImageDrawable b(Drawable drawable) {
        return (AnimatedImageDrawable) drawable;
    }

    public static /* synthetic */ void d(int i12, int i13, String str) {
        new MediaSessionManager.RemoteUserInfo(str, i12, i13);
    }
}
