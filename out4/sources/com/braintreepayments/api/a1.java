package com.braintreepayments.api;

import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a1 {
    public final h2 a;
    public final f2 b;
    public final HashMap c;

    public class a implements Runnable {
        public final /* synthetic */ e1 a;
        public final /* synthetic */ f1 b;
        public final /* synthetic */ int c;

        public a(e1 e1Var, f1 f1Var, int i) {
            this.a = e1Var;
            this.b = f1Var;
            this.c = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            URL urlB;
            e1 e1Var = this.a;
            f1 f1Var = this.b;
            a1 a1Var = a1.this;
            try {
                String strA = a1Var.b.a(e1Var);
                if (f1Var != null) {
                    a1Var.a.a.post(new b1(f1Var, strA));
                }
            } catch (Exception e) {
                int i = this.c;
                if (i == 0) {
                    a1Var.getClass();
                    if (f1Var != null) {
                        a1Var.a.a.post(new c1(f1Var, e));
                        return;
                    }
                    return;
                }
                if (i != 1) {
                    return;
                }
                a1Var.getClass();
                try {
                    urlB = e1Var.b();
                } catch (MalformedURLException | URISyntaxException unused) {
                    urlB = null;
                }
                if (urlB != null) {
                    HashMap map = a1Var.c;
                    Integer num = (Integer) map.get(urlB);
                    int iIntValue = (num == null ? 0 : num.intValue()) + 1;
                    if (iIntValue < 3) {
                        a1Var.a(e1Var, i, f1Var);
                        map.put(urlB, Integer.valueOf(iIntValue));
                    } else {
                        HttpClientException httpClientException = new HttpClientException("Retry limit has been exceeded. Try again later.");
                        if (f1Var != null) {
                            a1Var.a.a.post(new c1(f1Var, httpClientException));
                        }
                    }
                }
            }
        }
    }

    public a1(g2 g2Var, g1 g1Var) {
        f2 f2Var = new f2(g2Var, g1Var);
        h2 h2Var = new h2();
        this.b = f2Var;
        this.a = h2Var;
        this.c = new HashMap();
    }

    public final void a(e1 e1Var, int i, f1 f1Var) {
        URL urlB;
        try {
            urlB = e1Var.b();
        } catch (MalformedURLException | URISyntaxException unused) {
            urlB = null;
        }
        if (urlB != null) {
            this.c.remove(urlB);
        }
        this.a.b.submit(new a(e1Var, f1Var, i));
    }
}
