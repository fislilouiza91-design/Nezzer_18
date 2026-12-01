package com.braintreepayments.api;

import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h2 f41082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f2 f41083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f41084c;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e1 f41085a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ f1 f41086b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f41087c;

        public a(e1 e1Var, f1 f1Var, int i12) {
            this.f41085a = e1Var;
            this.f41086b = f1Var;
            this.f41087c = i12;
        }

        @Override // java.lang.Runnable
        public final void run() {
            URL urlB;
            e1 e1Var = this.f41085a;
            f1 f1Var = this.f41086b;
            a1 a1Var = a1.this;
            try {
                String strA = a1Var.f41083b.a(e1Var);
                if (f1Var != null) {
                    a1Var.f41082a.f41139a.post(new b1(f1Var, strA));
                }
            } catch (Exception e12) {
                int i12 = this.f41087c;
                if (i12 == 0) {
                    a1Var.getClass();
                    if (f1Var != null) {
                        a1Var.f41082a.f41139a.post(new c1(f1Var, e12));
                        return;
                    }
                    return;
                }
                if (i12 != 1) {
                    return;
                }
                a1Var.getClass();
                try {
                    urlB = e1Var.b();
                } catch (MalformedURLException | URISyntaxException unused) {
                    urlB = null;
                }
                if (urlB != null) {
                    HashMap map = a1Var.f41084c;
                    Integer num = (Integer) map.get(urlB);
                    int iIntValue = (num == null ? 0 : num.intValue()) + 1;
                    if (iIntValue < 3) {
                        a1Var.a(e1Var, i12, f1Var);
                        map.put(urlB, Integer.valueOf(iIntValue));
                    } else {
                        HttpClientException httpClientException = new HttpClientException("Retry limit has been exceeded. Try again later.");
                        if (f1Var != null) {
                            a1Var.f41082a.f41139a.post(new c1(f1Var, httpClientException));
                        }
                    }
                }
            }
        }
    }

    public a1(g2 g2Var, g1 g1Var) {
        f2 f2Var = new f2(g2Var, g1Var);
        h2 h2Var = new h2();
        this.f41083b = f2Var;
        this.f41082a = h2Var;
        this.f41084c = new HashMap();
    }

    public final void a(e1 e1Var, int i12, f1 f1Var) {
        URL urlB;
        try {
            urlB = e1Var.b();
        } catch (MalformedURLException | URISyntaxException unused) {
            urlB = null;
        }
        if (urlB != null) {
            this.f41084c.remove(urlB);
        }
        this.f41082a.f41140b.submit(new a(e1Var, f1Var, i12));
    }
}
