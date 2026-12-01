package com.uc.webview.base.io;

import com.uc.webview.base.Log;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f49181g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f49182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f49183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f49184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f49185d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f49186e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f49187f = null;

    public d(File file, long j12, a aVar) {
        this.f49182a = file;
        this.f49183b = j12;
        e eVar = new e(file, true, null);
        this.f49184c = eVar;
        this.f49185d = aVar;
        eVar.a();
    }

    public final void a() {
        b bVar = this.f49186e;
        if (bVar != null) {
            h.a(bVar.f49176b);
            h.a(bVar.f49175a);
            this.f49186e = null;
        }
        c cVar = this.f49187f;
        if (cVar != null) {
            h.a(cVar.f49179c);
            h.a(cVar.f49178b);
            this.f49187f = null;
        }
        e eVar = this.f49184c;
        if (eVar != null) {
            eVar.b();
        }
    }

    public final void b() {
        try {
            this.f49182a.getAbsolutePath();
            this.f49182a.exists();
            if (this.f49182a.exists()) {
                this.f49182a.length();
            }
        } catch (Throwable unused) {
        }
    }

    public final boolean c() {
        try {
            if (!this.f49182a.exists()) {
                return false;
            }
            long length = this.f49182a.length();
            return length > 0 && length <= this.f49183b;
        } catch (Throwable unused) {
            return false;
        }
    }

    public final String d() {
        String line;
        if (this.f49186e == null) {
            this.f49186e = new b(this.f49182a);
        }
        b bVar = this.f49186e;
        bVar.getClass();
        try {
            line = bVar.f49176b.readLine();
        } catch (Throwable th2) {
            Log.w("d", "readLine failed", th2);
            line = null;
        }
        return (this.f49185d == null || line == null) ? line : com.uc.webview.base.b.a(line);
    }
}
