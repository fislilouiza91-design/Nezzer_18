package oh;

import android.text.TextUtils;
import com.ut.device.UTDevice;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class r implements com.alibaba.analytics.core.config.f.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static r f15160e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15164d;

    public r() {
        int i10;
        int i11;
        int i12 = 0;
        this.f15161a = 0;
        this.f15162b = 0;
        this.f15163c = 0;
        this.f15164d = 0;
        String utdid = UTDevice.getUtdid(fh.c.E.f13359b);
        if (utdid == null || utdid.equals("ffffffffffffffffffffffff")) {
            this.f15161a = 0;
        } else {
            this.f15161a = Math.abs(ph.m.c(utdid)) % 10000;
        }
        ph.e.f("SampleSipListener", "zstdRandomNumber", Integer.valueOf(this.f15161a));
        try {
            i10 = Integer.parseInt(com.alibaba.analytics.core.config.f.g().f("zstd"));
        } catch (Exception unused) {
            i10 = 0;
        }
        this.f15162b = i10;
        try {
            i11 = Integer.parseInt(com.alibaba.analytics.core.config.f.g().f("ut_sample_zstd"));
        } catch (Exception unused2) {
            i11 = 0;
        }
        this.f15163c = i11;
        try {
            i12 = Integer.parseInt(com.alibaba.analytics.core.config.f.g().f("ut_options_len"));
        } catch (Exception unused3) {
        }
        this.f15164d = i12;
        com.alibaba.analytics.core.config.f.g().i("zstd", this);
        com.alibaba.analytics.core.config.f.g().i("ut_sample_zstd", this);
        com.alibaba.analytics.core.config.f.g().i("ut_options_len", this);
    }

    public static synchronized r b() {
        try {
            if (f15160e == null) {
                f15160e = new r();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f15160e;
    }

    @Override // com.alibaba.analytics.core.config.f.a
    public final void a(String str, String str2) {
        int i10;
        int i11;
        int i12 = 0;
        ph.e.f("TnetSipHostPortMgr", "key", str, "value", str2);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if ("zstd".equalsIgnoreCase(str)) {
            try {
                i11 = Integer.parseInt(com.alibaba.analytics.core.config.f.g().f("zstd"));
            } catch (Exception unused) {
                i11 = 0;
            }
            this.f15162b = i11;
        }
        if ("ut_sample_zstd".equalsIgnoreCase(str)) {
            try {
                i10 = Integer.parseInt(com.alibaba.analytics.core.config.f.g().f("ut_sample_zstd"));
            } catch (Exception unused2) {
                i10 = 0;
            }
            this.f15163c = i10;
        }
        if ("ut_options_len".equalsIgnoreCase(str)) {
            try {
                i12 = Integer.parseInt(com.alibaba.analytics.core.config.f.g().f("ut_options_len"));
            } catch (Exception unused3) {
            }
            this.f15164d = i12;
        }
    }
}
