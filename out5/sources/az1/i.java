package az1;

import java.io.IOException;
import java.util.List;
import okhttp3.internal.http2.ErrorCode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i extends xy1.a {
    public final /* synthetic */ d e;
    public final /* synthetic */ int f;
    public final /* synthetic */ List g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(String str, d dVar, int i, List list, boolean z) {
        super(str, true);
        this.e = dVar;
        this.f = i;
        this.g = list;
    }

    @Override // xy1.a
    public final long a() {
        r rVar = this.e.k;
        List responseHeaders = this.g;
        rVar.getClass();
        kotlin.jvm.internal.i.f(responseHeaders, "responseHeaders");
        try {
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
