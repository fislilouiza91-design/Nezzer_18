package com.alibaba.sdk.android.media.upload;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f14846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f14847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f14848c;

    public class a implements h {
        public a() {
        }

        @Override // com.alibaba.sdk.android.media.upload.h
        public final h.a getResult() {
            return null;
        }

        @Override // com.alibaba.sdk.android.media.upload.h
        public final String getTag() {
            return i.this.f14848c.f14825k.f14828a;
        }
    }

    public i(j jVar, long j12, long j13) {
        this.f14848c = jVar;
        this.f14846a = j12;
        this.f14847b = j13;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f14848c.f14852p.d(new a());
    }
}
