package com.alibaba.sdk.android.media.upload;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ long b;
    public final /* synthetic */ j c;

    public class a implements h {
        public a() {
        }

        @Override // com.alibaba.sdk.android.media.upload.h
        public final h.a getResult() {
            return null;
        }

        @Override // com.alibaba.sdk.android.media.upload.h
        public final String getTag() {
            return i.this.c.k.a;
        }
    }

    public i(j jVar, long j, long j2) {
        this.c = jVar;
        this.a = j;
        this.b = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.p.d(new a());
    }
}
