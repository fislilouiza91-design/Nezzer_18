package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import java.util.UUID;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class a1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static a1 f47184b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f47185a;

    public static class a extends b1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f47186a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f47187b;

        public a(String str, String str2) {
            this.f47186a = str;
            this.f47187b = str2;
        }

        @Override // com.huawei.hms.hatool.b1
        public String a() {
            return com.huawei.hms.hatool.a.d(this.f47186a, this.f47187b);
        }

        @Override // com.huawei.hms.hatool.b1
        public String b() {
            return com.huawei.hms.hatool.a.g(this.f47186a, this.f47187b);
        }

        @Override // com.huawei.hms.hatool.b1
        public String c() {
            return com.huawei.hms.hatool.a.j(this.f47186a, this.f47187b);
        }

        @Override // com.huawei.hms.hatool.b1
        public int d() {
            return (com.huawei.hms.hatool.a.k(this.f47186a, this.f47187b) ? 4 : 0) | (com.huawei.hms.hatool.a.e(this.f47186a, this.f47187b) ? 2 : 0) | (com.huawei.hms.hatool.a.h(this.f47186a, this.f47187b) ? 1 : 0);
        }

        @Override // com.huawei.hms.hatool.b1
        public String a(String str) {
            return yl1.b.a(str);
        }
    }

    public static a1 a() {
        a1 a1Var;
        synchronized (a1.class) {
            try {
                if (f47184b == null) {
                    f47184b = new a1();
                }
                a1Var = f47184b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return a1Var;
    }

    public String b(String str, String str2) {
        return g.b(this.f47185a, str, str2);
    }

    public y0 c(String str, String str2) {
        return new a(str, str2).a(this.f47185a);
    }

    public String d(String str, String str2) {
        return d1.b(str, str2);
    }

    public Pair<String, String> e(String str, String str2) {
        if (!com.huawei.hms.hatool.a.f(str, str2)) {
            return new Pair<>("", "");
        }
        String strP = i.c().b().p();
        String strQ = i.c().b().q();
        if (!TextUtils.isEmpty(strP) && !TextUtils.isEmpty(strQ)) {
            return new Pair<>(strP, strQ);
        }
        Pair<String, String> pairE = c1.e(this.f47185a);
        i.c().b().k((String) pairE.first);
        i.c().b().l((String) pairE.second);
        return pairE;
    }

    public String f(String str, String str2) {
        return d1.a(str, str2);
    }

    public String a(String str, String str2) {
        return g.a(this.f47185a, str, str2);
    }

    public String a(boolean z12) {
        if (!z12) {
            return "";
        }
        String strE = b.e();
        if (TextUtils.isEmpty(strE)) {
            strE = h0.a(this.f47185a, "global_v2", "uuid", "");
            if (TextUtils.isEmpty(strE)) {
                strE = UUID.randomUUID().toString().replace("-", "");
                h0.b(this.f47185a, "global_v2", "uuid", strE);
            }
            b.h(strE);
        }
        return strE;
    }

    public void a(Context context) {
        if (this.f47185a == null) {
            this.f47185a = context;
        }
    }
}
