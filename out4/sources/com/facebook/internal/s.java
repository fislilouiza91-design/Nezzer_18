package com.facebook.internal;

import java.io.File;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s {
    public final /* synthetic */ long a;
    public final /* synthetic */ r b;
    public final /* synthetic */ File c;
    public final /* synthetic */ String d;

    public s(long j, r rVar, File file, String str) {
        this.a = j;
        this.b = rVar;
        this.c = file;
        this.d = str;
    }

    public final void a() {
        r rVar = this.b;
        long j = rVar.f.get();
        File file = this.c;
        if (this.a < j) {
            file.delete();
            return;
        }
        File file2 = rVar.b;
        String str = this.d;
        p0.a.getClass();
        byte[] bytes = str.getBytes(kotlin.text.d.b);
        kotlin.jvm.internal.i.e(bytes, "(this as java.lang.String).getBytes(charset)");
        if (!file.renameTo(new File(file2, p0.u("MD5", bytes)))) {
            file.delete();
        }
        ReentrantLock reentrantLock = rVar.d;
        reentrantLock.lock();
        try {
            if (!rVar.c) {
                rVar.c = true;
                com.facebook.p.d().execute(new androidx.lifecycle.e(rVar, 4));
            }
            kotlin.l lVar = kotlin.l.a;
        } finally {
            reentrantLock.unlock();
        }
    }
}
