package oh;

import android.text.TextUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i implements com.alibaba.analytics.core.config.f.a, e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static i f15118f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f15119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f15120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15121c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15122d = 10;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f15123e = false;

    public i() {
        this.f15120b = false;
        try {
            h hVar = new h();
            this.f15119a = hVar;
            hVar.f15114a = "adashx.m.taobao.com";
            fh.c cVar = fh.c.E;
            String strC = ph.a.c(cVar.f13359b, "utanalytics_tnet_host_port");
            if (!TextUtils.isEmpty(strC)) {
                this.f15120b = true;
            }
            e(strC);
            String strA = ph.l.a(cVar.f13359b, "utanalytics_tnet_host_port");
            if (!TextUtils.isEmpty(strA)) {
                this.f15120b = true;
            }
            e(strA);
            e(com.alibaba.analytics.core.config.f.g().f("utanalytics_tnet_host_port"));
            com.alibaba.analytics.core.config.f.g().i("utanalytics_tnet_host_port", this);
        } catch (Throwable unused) {
        }
    }

    public static synchronized i d() {
        try {
            if (f15118f == null) {
                f15118f = new i();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f15118f;
    }

    @Override // com.alibaba.analytics.core.config.f.a
    public final void a(String str, String str2) {
        e(str2);
    }

    @Override // oh.e
    public final h b() {
        return this.f15119a;
    }

    @Override // oh.e
    public final void c(b bVar) {
        if (!this.f15123e) {
            String strC = ph.a.c(fh.c.E.f13359b, "utanalytics_tnet_downgrade");
            if (!TextUtils.isEmpty(strC)) {
                try {
                    int iIntValue = Integer.valueOf(strC).intValue();
                    if (iIntValue >= 1 && iIntValue <= 10) {
                        this.f15122d = iIntValue;
                    }
                } catch (Throwable unused) {
                }
            }
            this.f15123e = true;
        }
        int iH = com.alibaba.analytics.core.config.f.g().h("tnet_downgrade");
        if (iH >= 1 && iH <= 10) {
            this.f15122d = iH;
        }
        if (bVar.a()) {
            this.f15121c = 0;
            return;
        }
        int i10 = this.f15121c + 1;
        this.f15121c = i10;
        if (i10 > this.f15122d) {
            fh.c.E.o();
        }
    }

    public final void e(String str) {
        String strTrim;
        int iIndexOf;
        if (TextUtils.isEmpty(str) || (iIndexOf = (strTrim = str.trim()).indexOf(":")) == -1) {
            return;
        }
        String strSubstring = strTrim.substring(0, iIndexOf);
        int i10 = Integer.parseInt(strTrim.substring(iIndexOf + 1, strTrim.length()));
        if (TextUtils.isEmpty(strSubstring) || i10 <= 0) {
            return;
        }
        h hVar = this.f15119a;
        hVar.f15114a = strSubstring;
        hVar.f15115b = i10;
    }
}
