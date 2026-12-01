package vm0;

import com.alibaba.global.payment.ui.viewholder2.b1;
import com.aliexpress.module.coinsdk.service.account.CoinGrantCallback;
import com.aliexpress.module.coinsdk.service.account.CoinGrantHandle;
import com.aliexpress.module.coinsdk.service.account.CoinGrantResult;
import com.aliexpress.module.coinsdk.service.account.CoinGrantStatus;
import com.facebook.u;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b1 f71593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final xm0.a f71594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final sm0.e f71595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rm0.b f71596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f71597e;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f71598a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f71599b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f71600c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ArrayList f71601d = new ArrayList();

        public a(long j12, String str, boolean z12) {
            this.f71598a = str;
            this.f71599b = j12;
            this.f71600c = z12;
        }
    }

    public static final class b implements CoinGrantHandle {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f71602a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final CoinGrantCallback f71603b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f71604c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f71605d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f71606e;

        /* JADX WARN: Code duplicated, block: B:7:0x0010  */
        public b(String str, CoinGrantCallback coinGrantCallback, boolean z12) {
            String strTrim;
            if (str != null) {
                strTrim = str.trim();
                strTrim = strTrim.length() == 0 ? null : strTrim;
            }
            this.f71602a = strTrim;
            this.f71603b = coinGrantCallback;
            this.f71604c = z12;
        }

        @Override // com.aliexpress.module.coinsdk.service.account.CoinGrantHandle
        public final synchronized void cancel() {
            this.f71605d = true;
        }
    }

    public c(b1 b1Var, rm0.e eVar, u uVar, xm0.a aVar, sm0.e eVar2, g gVar, rm0.f fVar, rm0.b bVar) {
        this.f71593a = b1Var;
        this.f71594b = aVar;
        this.f71595c = eVar2;
        this.f71596d = bVar;
    }

    public final void a(b bVar, CoinGrantResult coinGrantResult) {
        synchronized (bVar) {
            if (!bVar.f71605d && !bVar.f71606e) {
                bVar.f71606e = true;
                CoinGrantCallback coinGrantCallback = bVar.f71603b;
                if (coinGrantCallback != null) {
                    coinGrantCallback.onComplete(coinGrantResult);
                }
                String str = bVar.f71602a;
                try {
                    HashMap map = new HashMap();
                    String strName = "";
                    if (str == null) {
                        str = "";
                    }
                    map.put("bizCode", str);
                    if (coinGrantResult.getStatus() != null) {
                        strName = coinGrantResult.getStatus().name();
                    }
                    map.put("status", strName);
                    if (coinGrantResult.getErrorCode() != null) {
                        map.put("errorCode", coinGrantResult.getErrorCode());
                    }
                    if (coinGrantResult.getRequestId() != null) {
                        map.put("requestId", coinGrantResult.getRequestId());
                    }
                    i.u("global_coin_grant_result", map);
                } catch (Throwable unused) {
                }
            }
        }
    }

    public final void b(a aVar, boolean z12, String str, String str2) {
        ArrayList arrayList;
        boolean z13;
        boolean z14;
        CoinGrantStatus coinGrantStatus;
        synchronized (this) {
            try {
                arrayList = new ArrayList(aVar.f71601d);
                z13 = false;
                z14 = this.f71597e == aVar && aVar.f71599b == this.f71595c.h() && aVar.f71598a.equals(this.f71595c.b());
                if (this.f71597e == aVar) {
                    this.f71597e = null;
                }
                if (z14) {
                    coinGrantStatus = z12 ? CoinGrantStatus.GRANTED : CoinGrantStatus.FAILED;
                } else {
                    coinGrantStatus = CoinGrantStatus.CANCELLED_ACCOUNT_CHANGED;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        StringBuilder sb2 = new StringBuilder("grant.finish outcome=");
        sb2.append(coinGrantStatus);
        sb2.append(" success=");
        sb2.append(z12);
        sb2.append(" sameSession=");
        sb2.append(z14);
        sb2.append(" listenerCount=");
        sb2.append(arrayList.size());
        sb2.append(" hasError=");
        sb2.append(str != null && str.length() > 0);
        sb2.append(" hasRequestId=");
        if (str2 != null && str2.length() > 0) {
            z13 = true;
        }
        sb2.append(z13);
        ol.g.a(sb2.toString());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a((b) it.next(), new CoinGrantResult(coinGrantStatus, str, str2));
        }
    }

    public final boolean c(a aVar) {
        sm0.e eVar = this.f71595c;
        return aVar.f71599b == eVar.h() && aVar.f71598a.equals(eVar.b());
    }
}
