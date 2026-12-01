package az1;

import java.io.IOException;
import okhttp3.internal.http2.ErrorCode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h extends xy1.a {
    public final /* synthetic */ d e;
    public final /* synthetic */ int f;
    public final /* synthetic */ gz1.g g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str, d dVar, int i, gz1.g gVar, int i2, boolean z) {
        super(str, true);
        this.e = dVar;
        this.f = i;
        this.g = gVar;
        this.h = i2;
    }

    @Override // xy1.a
    public final long a() {
        try {
            r rVar = this.e.k;
            gz1.g gVar = this.g;
            int i = this.h;
            rVar.getClass();
            gVar.l0(i);
            this.e.w.s(this.f, ErrorCode.CANCEL);
            synchronized (this.e) {
                this.e.y.remove(Integer.valueOf(this.f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
