package androidx.media;

import android.os.Bundle;
import android.support.v4.media.MediaBrowserCompat;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i extends MediaBrowserServiceCompat.l<List<MediaBrowserCompat.MediaItem>> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.m f3054e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(MediaBrowserServiceCompat.j jVar, String str, MediaBrowserServiceCompat.m mVar, Bundle bundle) {
        super(str);
        this.f3054e = mVar;
    }

    @Override // androidx.media.MediaBrowserServiceCompat.l
    public final void c() {
        this.f3054e.a(null);
    }
}
