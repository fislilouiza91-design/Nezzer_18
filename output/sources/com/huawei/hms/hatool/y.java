package com.huawei.hms.hatool;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static y f47359b = new y();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f47360a = new a();

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f47361a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f47362b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f47363c = 0;

        public a() {
        }

        public void a(long j12) {
            y.this.f47360a.f47363c = j12;
        }

        public void b(String str) {
            y.this.f47360a.f47361a = str;
        }

        public void a(String str) {
            y.this.f47360a.f47362b = str;
        }
    }

    public static y d() {
        return f47359b;
    }

    public long b() {
        return this.f47360a.f47363c;
    }

    public String c() {
        return this.f47360a.f47361a;
    }

    public String a() {
        return this.f47360a.f47362b;
    }

    public void a(String str, String str2) {
        long jB = b();
        String strB = s0.b(str, str2);
        if (strB == null || strB.isEmpty()) {
            z.e("WorkKeyHandler", "get rsa pubkey config error");
            return;
        }
        if (jB == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strB2 = am1.c.b(16);
            String strA = e.a(strB, strB2);
            this.f47360a.a(jCurrentTimeMillis);
            this.f47360a.b(strB2);
            this.f47360a.a(strA);
            return;
        }
        if (System.currentTimeMillis() - jB > 43200000) {
            String strB3 = am1.c.b(16);
            String strA2 = e.a(strB, strB3);
            this.f47360a.a(jB);
            this.f47360a.b(strB3);
            this.f47360a.a(strA2);
        }
    }
}
