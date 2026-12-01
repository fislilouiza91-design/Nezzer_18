package az1;

import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l extends xy1.a {
    public final /* synthetic */ d e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(String str, d dVar) {
        super(str, true);
        this.e = dVar;
    }

    @Override // xy1.a
    public final long a() {
        d dVar = this.e;
        dVar.getClass();
        try {
            dVar.w.r(2, 0, false);
            return -1L;
        } catch (IOException e) {
            dVar.h(e);
            return -1L;
        }
    }
}
