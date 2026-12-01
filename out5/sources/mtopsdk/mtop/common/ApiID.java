package mtopsdk.mtop.common;

import android.os.Handler;
import by1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ApiID implements sx1.a {
    private static final String TAG = "mtopsdk.ApiID";
    private volatile c call;
    private volatile boolean isCancelled = false;
    private hx1.a mtopContext;

    public ApiID(c cVar, hx1.a aVar) {
        this.call = cVar;
        this.mtopContext = aVar;
    }

    public boolean cancelApiCall() {
        if (this.call != null) {
            ((by1.b) this.call).c();
            this.isCancelled = true;
        }
        return true;
    }

    public c getCall() {
        return this.call;
    }

    public hx1.a getMtopContext() {
        return this.mtopContext;
    }

    public boolean isCancelled() {
        return this.isCancelled;
    }

    public ApiID retryApiCall(Handler handler) {
        hx1.a aVar = this.mtopContext;
        if (aVar == null) {
            return null;
        }
        aVar.d.handler = handler;
        mx1.b bVar = aVar.a.d.D;
        if (bVar != null) {
            bVar.d(null, aVar);
        }
        nx1.a.a(bVar, this.mtopContext);
        return new ApiID(null, this.mtopContext);
    }

    public void setCall(c cVar) {
        this.call = cVar;
    }

    public String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(32, "ApiID [call=");
        sbA.append(this.call);
        sbA.append(", mtopContext=");
        sbA.append(this.mtopContext);
        sbA.append("]");
        return sbA.toString();
    }

    public ApiID retryApiCall() {
        return retryApiCall(null);
    }
}
