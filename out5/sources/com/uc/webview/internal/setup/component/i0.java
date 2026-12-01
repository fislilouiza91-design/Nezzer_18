package com.uc.webview.internal.setup.component;

import android.text.TextUtils;
import com.uc.crashsdk.export.ExitType;
import com.uc.webview.base.EnvInfo;
import java.io.File;
import java.net.URL;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i0 {
    public static final /* synthetic */ boolean l = true;
    public String a;
    public Object b;
    public File c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;

    public i0(r1 r1Var) {
        a(r1Var, "U4Lite-6.15.5.1-260707202153", null);
    }

    public final String a() {
        return TextUtils.isEmpty(this.a) ? this.g : this.a;
    }

    public final String b() {
        return this.i + "." + this.j;
    }

    public final boolean equals(Object obj) {
        File file;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return this.e.equals(i0Var.e) && this.i.equals(i0Var.i) && this.j.equals(i0Var.j) && (TextUtils.isEmpty(i0Var.f) || i0Var.f.equals(this.f)) && ((TextUtils.isEmpty(i0Var.g) || i0Var.g.equals(this.g)) && ((TextUtils.isEmpty(i0Var.a()) || i0Var.a().equals(a())) && ((file = i0Var.c) == null || file.equals(this.c))));
    }

    public final String toString() {
        String strB = this.d;
        if (!TextUtils.isEmpty(this.k) && !this.k.equals(this.j)) {
            strB = aq0.a0.b(android.taobao.windvane.extra.uc.v.b(strB, "(rseq: "), this.k, ")");
        }
        return this.c != null ? com.uc.webview.base.io.f.a(strB, "↓") : strB;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0094 A[PHI: r13
      0x0094: PHI (r13v16 boolean) = (r13v4 boolean), (r13v29 boolean) binds: [B:10:0x0049, B:24:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x0100 A[DONT_INVERT, PHI: r13
      0x0100: PHI (r13v5 boolean) = (r13v4 boolean), (r13v16 boolean), (r13v16 boolean), (r13v29 boolean) binds: [B:8:0x0039, B:27:0x009d, B:29:0x00a7, B:24:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:60:? A[RETURN, SYNTHETIC] */
    public final void a(r1 r1Var, String str, String str2) {
        String str3;
        String[] strArrSplit;
        this.e = "";
        this.i = "";
        this.j = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.k = str2;
        if (str.contains("//")) {
            try {
                this.d = new File(new URL(str).getPath()).getName();
            } catch (Throwable unused) {
                return;
            }
        } else {
            this.d = str;
        }
        boolean zIsEmpty = TextUtils.isEmpty(this.d);
        boolean z = !zIsEmpty;
        if (!zIsEmpty) {
            String[] strArrSplit2 = this.d.split("-");
            if (strArrSplit2.length >= 3) {
                this.e = strArrSplit2[0];
                if (strArrSplit2.length == 3) {
                    this.i = strArrSplit2[1];
                    this.j = strArrSplit2[2];
                } else if (strArrSplit2.length == 5) {
                    String str4 = strArrSplit2[3];
                    this.h = str4;
                    if (str4.length() != 8 || this.h.contains(".")) {
                        this.f = strArrSplit2[1];
                        this.g = strArrSplit2[2];
                        this.i = strArrSplit2[3];
                        this.j = strArrSplit2[4];
                        this.h = "";
                    } else {
                        this.i = strArrSplit2[1];
                        this.j = strArrSplit2[2];
                    }
                } else {
                    z = false;
                }
                if (!z) {
                    strArrSplit = this.d.split("_");
                    if (strArrSplit.length != 5 && this.d.endsWith(".pars")) {
                        this.e = strArrSplit[0];
                        String str5 = strArrSplit[1];
                        this.i = str5;
                        if (str5.startsWith("V")) {
                            this.i = this.i.substring(1);
                        }
                        this.j = strArrSplit[3];
                        String str6 = strArrSplit[4];
                        this.g = str6;
                        if (str6.startsWith("Build")) {
                            String strB = anet.channel.session.h.b(5, 5, this.g);
                            this.g = strB;
                            this.a = strB;
                            if (this.e.equals(l1.b(ExitType.UNEXP_REASON_CRASH_NATIVE)) || this.e.equals(l1.b(ExitType.UNEXP_REASON_CRASH_JAVA))) {
                                this.g = this.j;
                            }
                        }
                        this.f = "";
                        this.h = "";
                    } else if (!z) {
                        return;
                    }
                } else if (!z) {
                    return;
                }
            } else {
                strArrSplit = this.d.split("_");
                if (strArrSplit.length != 5) {
                    if (!z) {
                        return;
                    }
                } else if (!z) {
                    return;
                }
            }
        } else if (!z) {
            return;
        }
        if (r1Var == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.i)) {
            str3 = this.i + "." + this.j;
        } else if (TextUtils.isEmpty(this.d)) {
            str3 = "unknown";
        } else {
            str3 = "c" + this.d.hashCode();
        }
        new File(r1Var.g, com.aliexpress.framework.base.a.a(EnvInfo.is64Bit() ? "arm64" : "arm32", "/", str3));
    }

    public i0(r1 r1Var, String str, String str2) {
        a(r1Var, str, str2);
    }

    public i0(String str) {
        a(null, str, null);
    }

    public final void a(i0 i0Var) {
        this.d = i0Var.d;
        this.i = i0Var.i;
        this.j = i0Var.j;
        if (!TextUtils.isEmpty(i0Var.f)) {
            this.f = i0Var.f;
        }
        if (!TextUtils.isEmpty(i0Var.g)) {
            this.g = i0Var.g;
        }
        if (!TextUtils.isEmpty(i0Var.a)) {
            this.a = i0Var.a;
        }
        if (!TextUtils.isEmpty(i0Var.k)) {
            this.k = i0Var.k;
        }
        File file = i0Var.c;
        if (file != null) {
            this.c = file;
        }
    }
}
