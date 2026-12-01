package oh;

import com.alibaba.analytics.core.model.Log;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.android.taobao.zstd.ZstdOutputStream;
import com.android.taobao.zstd.ZstdStreamDeflater;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class s {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static s f15165f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f15166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f15167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ByteArrayOutputStream f15168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ZstdOutputStream f15169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ZstdStreamDeflater f15170e;

    public static synchronized s b() {
        try {
            if (f15165f == null) {
                s sVar = new s();
                sVar.f15166a = false;
                sVar.f15167b = false;
                sVar.f15168c = null;
                sVar.f15169d = null;
                sVar.f15170e = null;
                f15165f = sVar;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f15165f;
    }

    public final void a() {
        ph.e.f(CodeInputView.EMPTY_TEXT, "closeOutputStream zstd");
        ZstdOutputStream zstdOutputStream = this.f15169d;
        if (zstdOutputStream != null) {
            try {
                zstdOutputStream.close();
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
        ByteArrayOutputStream byteArrayOutputStream = this.f15168c;
        if (byteArrayOutputStream != null) {
            try {
                byteArrayOutputStream.close();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        if (this.f15170e != null) {
            try {
                ph.e.f(CodeInputView.EMPTY_TEXT, "closeOutputStream deflater");
                this.f15170e.close();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            this.f15170e = null;
        }
    }

    public final void c() {
        ph.e.f(CodeInputView.EMPTY_TEXT, "initZstd zstdDowngradeByClient", Boolean.valueOf(this.f15167b), "zstdDowngradeByServer", Boolean.valueOf(this.f15166a));
        if (this.f15167b || this.f15166a) {
            return;
        }
        try {
            ZstdStreamDeflater zstdStreamDeflater = new ZstdStreamDeflater();
            this.f15170e = zstdStreamDeflater;
            zstdStreamDeflater.setLevel(7);
            this.f15168c = new ByteArrayOutputStream();
            this.f15169d = new ZstdOutputStream(this.f15168c, this.f15170e, true);
        } catch (NoClassDefFoundError unused) {
            this.f15167b = true;
        } catch (Throwable unused2) {
            this.f15167b = true;
        }
    }

    public final void d(int i10, int i11, int i12) {
        if (this.f15166a || this.f15167b) {
            return;
        }
        r rVarB = r.b();
        if (rVarB.f15161a >= rVarB.f15163c || this.f15169d == null || i10 <= 0 || i11 <= 0 || i12 <= 0 || !com.alibaba.analytics.core.config.p.c().e(19997, "_ut_zstd")) {
            return;
        }
        HashMap map = new HashMap();
        map.put("base", CodeInputView.EMPTY_TEXT + i10);
        map.put("gzip", CodeInputView.EMPTY_TEXT + i11);
        map.put("zstd", CodeInputView.EMPTY_TEXT + i12);
        nh.b.f14890f.b(new Log("UT", "19997", "_ut_zstd", CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, map));
    }
}
