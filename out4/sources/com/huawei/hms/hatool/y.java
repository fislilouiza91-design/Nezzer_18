package com.huawei.hms.hatool;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class y {
    public static y b = new y();
    public a a = new a();

    public class a {
        public String a;
        public String b;
        public long c = 0;

        public a() {
        }

        public void a(long j) {
            y.this.a.c = j;
        }

        public void b(String str) {
            y.this.a.a = str;
        }

        public void a(String str) {
            y.this.a.b = str;
        }
    }

    public static y d() {
        return b;
    }

    public long b() {
        return this.a.c;
    }

    public String c() {
        return this.a.a;
    }

    public String a() {
        return this.a.b;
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
            this.a.a(jCurrentTimeMillis);
            this.a.b(strB2);
            this.a.a(strA);
            return;
        }
        if (System.currentTimeMillis() - jB > 43200000) {
            String strB3 = am1.c.b(16);
            String strA2 = e.a(strB, strB3);
            this.a.a(jB);
            this.a.b(strB3);
            this.a.a(strA2);
        }
    }
}
