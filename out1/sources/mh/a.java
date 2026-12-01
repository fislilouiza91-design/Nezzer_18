package mh;

import android.text.TextUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements com.alibaba.analytics.core.config.f.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static a f14732h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14737e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14738f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14739g;

    public static synchronized a b() {
        try {
            if (f14732h == null) {
                a aVar = new a();
                aVar.f14733a = 3;
                aVar.f14734b = 0;
                aVar.f14735c = 0;
                aVar.f14736d = 10000;
                aVar.f14737e = 2;
                aVar.f14738f = 2;
                aVar.f14739g = 2;
                f14732h = aVar;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f14732h;
    }

    @Override // com.alibaba.analytics.core.config.f.a
    public final void a(String str, String str2) {
        int i10;
        int i11;
        int i12;
        int i13 = 2;
        ph.e.f("TnetSipHostPortMgr", "key", str, "value", str2);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if ("amdc_sip_sample".equalsIgnoreCase(str)) {
            c(str2);
        }
        if ("sip_fail_count".equalsIgnoreCase(str)) {
            try {
                i10 = Integer.parseInt(str2);
            } catch (Exception unused) {
                i10 = 2;
            }
            this.f14737e = i10;
        }
        if ("amdc_sip_fail_count".equalsIgnoreCase(str)) {
            try {
                i11 = Integer.parseInt(str2);
            } catch (Exception unused2) {
                i11 = 2;
            }
            this.f14738f = i11;
        }
        if ("amdc_sip_fail_count_all".equalsIgnoreCase(str)) {
            try {
                i13 = Integer.parseInt(str2);
            } catch (Exception unused3) {
            }
            this.f14739g = i13;
        }
        if ("upload_count".equalsIgnoreCase(str)) {
            try {
                i12 = Integer.parseInt(str2);
            } catch (Exception unused4) {
                i12 = 3;
            }
            this.f14733a = i12;
            com.alibaba.analytics.core.sync.b bVarC = com.alibaba.analytics.core.sync.b.c();
            int i14 = this.f14733a;
            bVarC.getClass();
            if (i14 < 1 || i14 > 10) {
                bVarC.f8977a = 3;
            } else {
                bVarC.f8977a = i14;
            }
        }
    }

    public final void c(String str) {
        int i10;
        int i11 = 0;
        if (TextUtils.isEmpty(str)) {
            this.f14734b = 0;
            this.f14735c = 0;
            return;
        }
        String[] strArrSplit = str.split("_");
        if (strArrSplit.length < 2) {
            this.f14734b = 0;
            this.f14735c = 0;
            return;
        }
        try {
            i10 = Integer.parseInt(strArrSplit[0]);
        } catch (Exception unused) {
            i10 = 0;
        }
        this.f14734b = i10;
        try {
            i11 = Integer.parseInt(strArrSplit[1]);
        } catch (Exception unused2) {
        }
        this.f14735c = i11;
    }
}
