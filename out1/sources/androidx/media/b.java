package androidx.media;

import android.media.session.MediaSession;
import android.os.Bundle;
import android.support.v4.media.session.IMediaSession;
import android.support.v4.media.session.MediaSessionCompat;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaSessionCompat.Token f3043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.h f3044b;

    public b(MediaBrowserServiceCompat.h hVar, MediaSessionCompat.Token token) {
        this.f3044b = hVar;
        this.f3043a = token;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaBrowserServiceCompat.h hVar = this.f3044b;
        ArrayList arrayList = hVar.f3025a;
        boolean zIsEmpty = arrayList.isEmpty();
        MediaSessionCompat.Token token = this.f3043a;
        if (!zIsEmpty) {
            IMediaSession extraBinder = token.getExtraBinder();
            if (extraBinder != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    androidx.core.app.j.b((Bundle) it.next(), "extra_session_binder", extraBinder.asBinder());
                }
            }
            arrayList.clear();
        }
        hVar.f3026b.setSessionToken((MediaSession.Token) token.getToken());
    }
}
