package d;

import aq0.a0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f12681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f12683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f12684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f12685f;

    public final boolean a() {
        int i10;
        String str = this.f12684e;
        int i11 = -1;
        if (str == null) {
            i10 = -1;
        } else {
            try {
                i10 = Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                i10 = -1;
            }
        }
        if (i10 <= 0) {
            return false;
        }
        String str2 = this.f12683d;
        if (str2 != null) {
            try {
                i11 = Integer.parseInt(str2);
            } catch (NumberFormatException unused2) {
            }
        }
        if (i11 < 0) {
            return false;
        }
        String str3 = this.f12680a;
        return "mix".equals(str3) || "dynamic".equals(str3);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[resultType:");
        sb2.append(this.f12680a);
        sb2.append(",dynamicTrace:");
        sb2.append(this.f12681b);
        sb2.append(",dynamicNum:");
        sb2.append(this.f12682c);
        sb2.append(",dynamicInterval:");
        sb2.append(this.f12683d);
        sb2.append(",aDynamicSwi:");
        sb2.append(this.f12684e);
        sb2.append(",dynamicData:");
        return a0.b(sb2, this.f12685f, "]");
    }
}
