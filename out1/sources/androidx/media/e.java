package androidx.media;

import android.os.Bundle;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f3049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f3050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bundle f3051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.h f3052d;

    public e(MediaBrowserServiceCompat.h hVar, s sVar, String str, Bundle bundle) {
        this.f3052d = hVar;
        this.f3049a = sVar;
        this.f3050b = str;
        this.f3051c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = 0;
        while (true) {
            MediaBrowserServiceCompat.h hVar = this.f3052d;
            if (i10 >= MediaBrowserServiceCompat.this.mConnections.size()) {
                return;
            }
            MediaBrowserServiceCompat.f fVarValueAt = MediaBrowserServiceCompat.this.mConnections.valueAt(i10);
            if (fVarValueAt.f3019d.equals(this.f3049a)) {
                hVar.c(fVarValueAt, this.f3050b, this.f3051c);
            }
            i10++;
        }
    }
}
