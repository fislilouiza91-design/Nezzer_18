package mh;

import android.text.TextUtils;
import com.taobao.ju.track.param.BaseParamBuilder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements com.alibaba.analytics.core.config.f.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static a f61815h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f61816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f61817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f61818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f61819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f61820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f61821f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f61822g;

    public static synchronized a b() {
        try {
            if (f61815h == null) {
                a aVar = new a();
                aVar.f61816a = 3;
                aVar.f61817b = 0;
                aVar.f61818c = 0;
                aVar.f61819d = 10000;
                aVar.f61820e = 2;
                aVar.f61821f = 2;
                aVar.f61822g = 2;
                f61815h = aVar;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f61815h;
    }

    @Override // com.alibaba.analytics.core.config.f.a
    public final void a(String str, String str2) {
        int i12;
        int i13;
        int i14;
        int i15 = 2;
        ph.e.f("TnetSipHostPortMgr", "key", str, "value", str2);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if ("amdc_sip_sample".equalsIgnoreCase(str)) {
            c(str2);
        }
        if ("sip_fail_count".equalsIgnoreCase(str)) {
            try {
                i12 = Integer.parseInt(str2);
            } catch (Exception unused) {
                i12 = 2;
            }
            this.f61820e = i12;
        }
        if ("amdc_sip_fail_count".equalsIgnoreCase(str)) {
            try {
                i13 = Integer.parseInt(str2);
            } catch (Exception unused2) {
                i13 = 2;
            }
            this.f61821f = i13;
        }
        if ("amdc_sip_fail_count_all".equalsIgnoreCase(str)) {
            try {
                i15 = Integer.parseInt(str2);
            } catch (Exception unused3) {
            }
            this.f61822g = i15;
        }
        if ("upload_count".equalsIgnoreCase(str)) {
            try {
                i14 = Integer.parseInt(str2);
            } catch (Exception unused4) {
                i14 = 3;
            }
            this.f61816a = i14;
            com.alibaba.analytics.core.sync.b bVarC = com.alibaba.analytics.core.sync.b.c();
            int i16 = this.f61816a;
            bVarC.getClass();
            if (i16 < 1 || i16 > 10) {
                bVarC.f11084a = 3;
            } else {
                bVarC.f11084a = i16;
            }
        }
    }

    public final void c(String str) {
        int i12;
        int i13 = 0;
        if (TextUtils.isEmpty(str)) {
            this.f61817b = 0;
            this.f61818c = 0;
            return;
        }
        String[] strArrSplit = str.split(BaseParamBuilder.DIVIDER);
        if (strArrSplit.length < 2) {
            this.f61817b = 0;
            this.f61818c = 0;
            return;
        }
        try {
            i12 = Integer.parseInt(strArrSplit[0]);
        } catch (Exception unused) {
            i12 = 0;
        }
        this.f61817b = i12;
        try {
            i13 = Integer.parseInt(strArrSplit[1]);
        } catch (Exception unused2) {
        }
        this.f61818c = i13;
    }
}
