package t1;

import android.util.Base64;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f68682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f68683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f68684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<List<byte[]>> f68685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f68686e;

    public f(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull List<List<byte[]>> list) {
        str.getClass();
        this.f68682a = str;
        str2.getClass();
        this.f68683b = str2;
        this.f68684c = str3;
        list.getClass();
        this.f68685d = list;
        this.f68686e = android.taobao.windvane.extra.uc.m.a(str, "-", str2, "-", str3);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontRequest {mProviderAuthority: " + this.f68682a + ", mProviderPackage: " + this.f68683b + ", mQuery: " + this.f68684c + ", mCertificates:");
        int i12 = 0;
        while (true) {
            List<List<byte[]>> list = this.f68685d;
            if (i12 >= list.size()) {
                sb2.append("}mCertificatesArray: 0");
                return sb2.toString();
            }
            sb2.append(" [");
            List<byte[]> list2 = list.get(i12);
            for (int i13 = 0; i13 < list2.size(); i13++) {
                sb2.append(" \"");
                sb2.append(Base64.encodeToString(list2.get(i13), 0));
                sb2.append("\"");
            }
            sb2.append(" ]");
            i12++;
        }
    }
}
