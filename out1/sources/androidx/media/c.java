package androidx.media;

import android.support.v4.media.MediaBrowserCompat;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends MediaBrowserServiceCompat.l<List<MediaBrowserCompat.MediaItem>> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.m f3045e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, MediaBrowserServiceCompat.m mVar) {
        super(str);
        this.f3045e = mVar;
    }

    @Override // androidx.media.MediaBrowserServiceCompat.l
    public final void c() {
        this.f3045e.a(null);
    }
}
