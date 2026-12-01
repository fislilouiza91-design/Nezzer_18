package android.taobao.windvane.cache;

import android.net.Uri;
import android.text.TextUtils;
import aq0.a0;
import com.alibaba.aliexpress.android.search.core.p4p.ProductTag;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import java.io.File;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static a f201c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WVFileCache f202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WVFileCache f203b;

    public static synchronized a b() {
        try {
            if (f201c == null) {
                f201c = new a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f201c;
    }

    public static boolean d(String str) {
        if (!str.contains("_wvcrc=")) {
            return false;
        }
        Uri uri = Uri.parse(str);
        return (uri != null && uri.isHierarchical() && TextUtils.isEmpty(uri.getQueryParameter("_wvcrc=")) && SplashScreen.track.spmD.equals(uri.getQueryParameter("_wvcrc="))) ? false : true;
    }

    public final String a(boolean z10) {
        WVFileCache wVFileCache;
        WVFileCache wVFileCache2 = this.f202a;
        if (wVFileCache2 == null || (wVFileCache = this.f203b) == null) {
            return null;
        }
        return z10 ? wVFileCache.f194a : wVFileCache2.f194a;
    }

    public final File c() {
        if (this.f202a == null || this.f203b == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f203b.f194a);
        File file = new File(a0.b(sb2, File.separator, "temp"));
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    public final void e(c cVar, byte[] bArr) {
        if (this.f202a == null || this.f203b == null) {
            return;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        String str = cVar.f208d;
        if (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith(ProductTag.TAG_IMAGE)) {
            this.f203b.e(cVar, byteBufferWrap);
            return;
        }
        String strA = c1.d.a("SHA-256", bArr);
        if (strA == null) {
            return;
        }
        cVar.f209e = strA;
        this.f202a.e(cVar, byteBufferWrap);
    }
}
