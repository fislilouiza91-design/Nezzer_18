package com.uc.webview.base.io;

import com.uc.webview.base.Log;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d {
    public static final /* synthetic */ int g = 0;
    public final File a;
    public final long b;
    public final e c;
    public final a d;
    public b e = null;
    public c f = null;

    public d(File file, long j, a aVar) {
        this.a = file;
        this.b = j;
        e eVar = new e(file, true, null);
        this.c = eVar;
        this.d = aVar;
        eVar.a();
    }

    public final void a() {
        b bVar = this.e;
        if (bVar != null) {
            h.a(bVar.b);
            h.a(bVar.a);
            this.e = null;
        }
        c cVar = this.f;
        if (cVar != null) {
            h.a(cVar.c);
            h.a(cVar.b);
            this.f = null;
        }
        e eVar = this.c;
        if (eVar != null) {
            eVar.b();
        }
    }

    public final void b() {
        try {
            this.a.getAbsolutePath();
            this.a.exists();
            if (this.a.exists()) {
                this.a.length();
            }
        } catch (Throwable unused) {
        }
    }

    public final boolean c() {
        try {
            if (!this.a.exists()) {
                return false;
            }
            long length = this.a.length();
            return length > 0 && length <= this.b;
        } catch (Throwable unused) {
            return false;
        }
    }

    public final String d() {
        String line;
        if (this.e == null) {
            this.e = new b(this.a);
        }
        b bVar = this.e;
        bVar.getClass();
        try {
            line = bVar.b.readLine();
        } catch (Throwable th) {
            Log.w("d", "readLine failed", th);
            line = null;
        }
        return (this.d == null || line == null) ? line : com.uc.webview.base.b.a(line);
    }
}
