package android.taobao.windvane.cache;

import android.net.Uri;
import android.text.TextUtils;
import aq0.a0;
import java.io.File;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static a f721c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WVFileCache f722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WVFileCache f723b;

    public static synchronized a b() {
        try {
            if (f721c == null) {
                f721c = new a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f721c;
    }

    public static boolean d(String str) {
        if (!str.contains("_wvcrc=")) {
            return false;
        }
        Uri uri = Uri.parse(str);
        return (uri != null && uri.isHierarchical() && TextUtils.isEmpty(uri.getQueryParameter("_wvcrc=")) && "0".equals(uri.getQueryParameter("_wvcrc="))) ? false : true;
    }

    public final String a(boolean z12) {
        WVFileCache wVFileCache;
        WVFileCache wVFileCache2 = this.f722a;
        if (wVFileCache2 == null || (wVFileCache = this.f723b) == null) {
            return null;
        }
        return z12 ? wVFileCache.f714a : wVFileCache2.f714a;
    }

    public final File c() {
        if (this.f722a == null || this.f723b == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f723b.f714a);
        File file = new File(a0.b(sb2, File.separator, "temp"));
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    public final void e(c cVar, byte[] bArr) {
        if (this.f722a == null || this.f723b == null) {
            return;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        String str = cVar.f728d;
        if (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith("image")) {
            this.f723b.e(cVar, byteBufferWrap);
            return;
        }
        String strA = c1.d.a("SHA-256", bArr);
        if (strA == null) {
            return;
        }
        cVar.f729e = strA;
        this.f722a.e(cVar, byteBufferWrap);
    }
}
