package az1;

import okhttp3.internal.http2.ErrorCode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k extends xy1.a {
    public final /* synthetic */ d e;
    public final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(String str, d dVar, int i, ErrorCode errorCode) {
        super(str, true);
        this.e = dVar;
        this.f = i;
    }

    @Override // xy1.a
    public final long a() {
        this.e.k.getClass();
        synchronized (this.e) {
            this.e.y.remove(Integer.valueOf(this.f));
            kotlin.l lVar = kotlin.l.a;
        }
        return -1L;
    }
}
