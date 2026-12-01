package mz1;

import androidx.room.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e {
    public final kz1.a a;
    public final String b;
    public final String[] c;
    public final String[] d;
    public kz1.c e;
    public kz1.c f;
    public kz1.c g;
    public kz1.c h;
    public kz1.c i;
    public volatile String j;
    public volatile String k;
    public volatile String l;

    public e(kz1.a aVar, String str, String[] strArr, String[] strArr2) {
        this.a = aVar;
        this.b = str;
        this.c = strArr;
        this.d = strArr2;
    }

    public final kz1.c a() {
        if (this.h == null) {
            kz1.e eVarJ = this.a.j(d.b(this.b, this.d));
            synchronized (this) {
                try {
                    if (this.h == null) {
                        this.h = eVarJ;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.h != eVarJ) {
                eVarJ.a.close();
            }
        }
        return this.h;
    }

    public final kz1.c b() {
        if (this.f == null) {
            kz1.e eVarJ = this.a.j(d.c("INSERT OR REPLACE INTO ", this.b, this.c));
            synchronized (this) {
                try {
                    if (this.f == null) {
                        this.f = eVarJ;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f != eVarJ) {
                eVarJ.a.close();
            }
        }
        return this.f;
    }

    public final kz1.c c() {
        if (this.e == null) {
            kz1.e eVarJ = this.a.j(d.c("INSERT INTO ", this.b, this.c));
            synchronized (this) {
                try {
                    if (this.e == null) {
                        this.e = eVarJ;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.e != eVarJ) {
                eVarJ.a.close();
            }
        }
        return this.e;
    }

    public final String d() {
        if (this.j == null) {
            this.j = d.d(this.b, this.c);
        }
        return this.j;
    }

    public final String e() {
        if (this.k == null) {
            StringBuilder sb = new StringBuilder(d());
            sb.append("WHERE ");
            d.a(sb, "T", this.d);
            this.k = sb.toString();
        }
        return this.k;
    }

    public final kz1.c f() {
        if (this.g == null) {
            String str = this.b;
            String[] strArr = this.c;
            String[] strArr2 = this.d;
            int i = d.a;
            String strC = j.c('\"', "\"", str);
            StringBuilder sbA = androidx.appcompat.view.a.a("UPDATE ", strC, " SET ");
            for (int i2 = 0; i2 < strArr.length; i2++) {
                String str2 = strArr[i2];
                sbA.append('\"');
                sbA.append(str2);
                sbA.append("\"=?");
                if (i2 < strArr.length - 1) {
                    sbA.append(',');
                }
            }
            sbA.append(" WHERE ");
            d.a(sbA, strC, strArr2);
            kz1.e eVarJ = this.a.j(sbA.toString());
            synchronized (this) {
                try {
                    if (this.g == null) {
                        this.g = eVarJ;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.g != eVarJ) {
                eVarJ.a.close();
            }
        }
        return this.g;
    }
}
