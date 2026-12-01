package m3;

import android.content.Context;
import android.text.TextUtils;
import he.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f14632a;

    @Override // m3.a
    public final String a(String str, String str2) {
        return null;
    }

    @Override // m3.a
    public final boolean b() {
        return true;
    }

    @Override // m3.a
    public final boolean c(Context context, String str, byte[] bArr) {
        return false;
    }

    @Override // m3.a
    public final byte[] d(Context context, String str) {
        return null;
    }

    @Override // m3.a
    public final String e(String str, String str2) {
        return null;
    }

    @Override // m3.a
    public final byte[] f(Context context, byte[] bArr) {
        return null;
    }

    @Override // m3.a
    public final String g(Context context, String str, String str2) {
        String str3 = this.f14632a;
        if (TextUtils.isEmpty(str3)) {
            return null;
        }
        return d.b(str3.getBytes(), str2.getBytes());
    }
}
