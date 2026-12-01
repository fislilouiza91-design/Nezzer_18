package t1;

import android.util.Base64;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<List<byte[]>> f15944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f15945e;

    public f(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull List<List<byte[]>> list) {
        str.getClass();
        this.f15941a = str;
        str2.getClass();
        this.f15942b = str2;
        this.f15943c = str3;
        list.getClass();
        this.f15944d = list;
        this.f15945e = android.taobao.windvane.extra.uc.m.a(str, "-", str2, "-", str3);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontRequest {mProviderAuthority: " + this.f15941a + ", mProviderPackage: " + this.f15942b + ", mQuery: " + this.f15943c + ", mCertificates:");
        int i10 = 0;
        while (true) {
            List<List<byte[]>> list = this.f15944d;
            if (i10 >= list.size()) {
                sb2.append("}mCertificatesArray: 0");
                return sb2.toString();
            }
            sb2.append(" [");
            List<byte[]> list2 = list.get(i10);
            for (int i11 = 0; i11 < list2.size(); i11++) {
                sb2.append(" \"");
                sb2.append(Base64.encodeToString(list2.get(i11), 0));
                sb2.append("\"");
            }
            sb2.append(" ]");
            i10++;
        }
    }
}
