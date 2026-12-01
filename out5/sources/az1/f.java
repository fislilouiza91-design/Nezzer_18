package az1;

import java.io.IOException;
import java.util.List;
import okhttp3.internal.http2.ErrorCode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f extends xy1.a {
    public final /* synthetic */ o e;
    public final /* synthetic */ d.c f;
    public final /* synthetic */ List g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str, o oVar, d.c cVar, List list) {
        super(str, true);
        this.e = oVar;
        this.f = cVar;
        this.g = list;
    }

    @Override // xy1.a
    public final long a() {
        try {
            d.this.a.c(this.e);
            return -1L;
        } catch (IOException e) {
            okhttp3.internal.platform.i.c.getClass();
            okhttp3.internal.platform.i iVar = okhttp3.internal.platform.i.a;
            String str = "Http2Connection.Listener failure for " + d.this.c;
            iVar.getClass();
            okhttp3.internal.platform.i.i(str, 4, e);
            try {
                this.e.c(ErrorCode.PROTOCOL_ERROR, e);
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }
}
