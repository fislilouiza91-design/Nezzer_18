package d;

import aq0.a0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f50643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f50644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f50645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f50646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f50647e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f50648f;

    public final boolean a() {
        int i12;
        String str = this.f50647e;
        int i13 = -1;
        if (str == null) {
            i12 = -1;
        } else {
            try {
                i12 = Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                i12 = -1;
            }
        }
        if (i12 <= 0) {
            return false;
        }
        String str2 = this.f50646d;
        if (str2 != null) {
            try {
                i13 = Integer.parseInt(str2);
            } catch (NumberFormatException unused2) {
            }
        }
        if (i13 < 0) {
            return false;
        }
        String str3 = this.f50643a;
        return "mix".equals(str3) || "dynamic".equals(str3);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[resultType:");
        sb2.append(this.f50643a);
        sb2.append(",dynamicTrace:");
        sb2.append(this.f50644b);
        sb2.append(",dynamicNum:");
        sb2.append(this.f50645c);
        sb2.append(",dynamicInterval:");
        sb2.append(this.f50646d);
        sb2.append(",aDynamicSwi:");
        sb2.append(this.f50647e);
        sb2.append(",dynamicData:");
        return a0.b(sb2, this.f50648f, "]");
    }
}
