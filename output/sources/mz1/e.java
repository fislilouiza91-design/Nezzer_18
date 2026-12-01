package mz1;

import androidx.room.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kz1.a f62576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f62577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f62578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f62579d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public kz1.c f62580e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public kz1.c f62581f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public kz1.c f62582g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public kz1.c f62583h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public kz1.c f62584i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile String f62585j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile String f62586k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile String f62587l;

    public e(kz1.a aVar, String str, String[] strArr, String[] strArr2) {
        this.f62576a = aVar;
        this.f62577b = str;
        this.f62578c = strArr;
        this.f62579d = strArr2;
    }

    public final kz1.c a() {
        if (this.f62583h == null) {
            kz1.e eVarJ = this.f62576a.j(d.b(this.f62577b, this.f62579d));
            synchronized (this) {
                try {
                    if (this.f62583h == null) {
                        this.f62583h = eVarJ;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (this.f62583h != eVarJ) {
                eVarJ.f60405a.close();
            }
        }
        return this.f62583h;
    }

    public final kz1.c b() {
        if (this.f62581f == null) {
            kz1.e eVarJ = this.f62576a.j(d.c("INSERT OR REPLACE INTO ", this.f62577b, this.f62578c));
            synchronized (this) {
                try {
                    if (this.f62581f == null) {
                        this.f62581f = eVarJ;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (this.f62581f != eVarJ) {
                eVarJ.f60405a.close();
            }
        }
        return this.f62581f;
    }

    public final kz1.c c() {
        if (this.f62580e == null) {
            kz1.e eVarJ = this.f62576a.j(d.c("INSERT INTO ", this.f62577b, this.f62578c));
            synchronized (this) {
                try {
                    if (this.f62580e == null) {
                        this.f62580e = eVarJ;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (this.f62580e != eVarJ) {
                eVarJ.f60405a.close();
            }
        }
        return this.f62580e;
    }

    public final String d() {
        if (this.f62585j == null) {
            this.f62585j = d.d(this.f62577b, this.f62578c);
        }
        return this.f62585j;
    }

    public final String e() {
        if (this.f62586k == null) {
            StringBuilder sb2 = new StringBuilder(d());
            sb2.append("WHERE ");
            d.a(sb2, "T", this.f62579d);
            this.f62586k = sb2.toString();
        }
        return this.f62586k;
    }

    public final kz1.c f() {
        if (this.f62582g == null) {
            String str = this.f62577b;
            String[] strArr = this.f62578c;
            String[] strArr2 = this.f62579d;
            int i12 = d.f62575a;
            String strC = j.c('\"', "\"", str);
            StringBuilder sbA = androidx.appcompat.view.a.a("UPDATE ", strC, " SET ");
            for (int i13 = 0; i13 < strArr.length; i13++) {
                String str2 = strArr[i13];
                sbA.append('\"');
                sbA.append(str2);
                sbA.append("\"=?");
                if (i13 < strArr.length - 1) {
                    sbA.append(',');
                }
            }
            sbA.append(" WHERE ");
            d.a(sbA, strC, strArr2);
            kz1.e eVarJ = this.f62576a.j(sbA.toString());
            synchronized (this) {
                try {
                    if (this.f62582g == null) {
                        this.f62582g = eVarJ;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (this.f62582g != eVarJ) {
                eVarJ.f60405a.close();
            }
        }
        return this.f62582g;
    }
}
