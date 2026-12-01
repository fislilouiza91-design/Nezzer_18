package androidx.media;

import android.support.v4.media.MediaBrowserCompat;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f extends MediaBrowserServiceCompat.l<MediaBrowserCompat.MediaItem> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.m f3053e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str, MediaBrowserServiceCompat.m mVar) {
        super(str);
        this.f3053e = mVar;
    }

    @Override // androidx.media.MediaBrowserServiceCompat.l
    public final void c() {
        this.f3053e.a(null);
    }
}
