package pg1;

import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.LoggingBehavior;
import com.facebook.internal.d0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class g implements GraphRequest.b {
    @Override // com.facebook.GraphRequest.b
    public final void a(GraphResponse graphResponse) {
        d0.a aVar = d0.d;
        d0.a.a(LoggingBehavior.APP_EVENTS, h.a(), "App index sent to FB!");
    }
}
