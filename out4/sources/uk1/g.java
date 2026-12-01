package uk1;

import android.os.Bundle;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class g implements xi1.a {
    public final h a;

    public g(h hVar) {
        this.a = hVar;
    }

    @Override // xi1.a
    public final Object a(xi1.g gVar) throws IOException {
        this.a.getClass();
        Bundle bundle = (Bundle) gVar.l();
        if (bundle == null) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        String string = bundle.getString("registration_id");
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("unregistered");
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString("error");
        if ("RST".equals(string3)) {
            throw new IOException("INSTANCE_ID_RESET");
        }
        if (string3 != null) {
            throw new IOException(string3);
        }
        new StringBuilder(String.valueOf(bundle).length() + 21);
        new Throwable();
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }
}
