package u3;

import android.taobao.windvane.jsbridge.utils.WVUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f16355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f16356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f16357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f16358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f16359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f16360f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f16361g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f16362h;

    public i() {
        this.f16362h = false;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:73:0x00df  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:84:0x011a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0128  */
    /* JADX WARN: Code duplicated, block: B:88:0x012c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x012e  */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ab, code lost:
    
        if (r4 <= 65535) goto L116;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static u3.i b(java.lang.String r15) {
        /*
            Method dump skipped, instruction units count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u3.i.b(java.lang.String):u3.i");
    }

    public final boolean a() {
        if (this.f16358d == 0) {
            return false;
        }
        if (!"http".equals(this.f16355a) || this.f16358d == 80) {
            return "https".equals(this.f16355a) && this.f16358d != 443;
        }
        return true;
    }

    public final void c(int i10, String str) {
        if (str != null) {
            int iIndexOf = this.f16359e.indexOf(WVUtils.URL_SEPARATOR) + 2;
            while (iIndexOf < this.f16359e.length() && this.f16359e.charAt(iIndexOf) != '/') {
                iIndexOf++;
            }
            boolean zD = s3.b.d(str);
            StringBuilder sb2 = new StringBuilder(str.length() + this.f16359e.length());
            sb2.append(this.f16355a);
            sb2.append("://");
            if (zD) {
                sb2.append('[');
            }
            sb2.append(str);
            if (zD) {
                sb2.append(']');
            }
            if (i10 != 0) {
                sb2.append(':');
                sb2.append(i10);
            } else if (this.f16358d != 0) {
                sb2.append(':');
                sb2.append(this.f16358d);
            }
            sb2.append(this.f16359e.substring(iIndexOf));
            this.f16359e = sb2.toString();
        }
    }

    public final String d() {
        return this.f16360f;
    }

    public final String toString() {
        return this.f16359e;
    }

    public i(i iVar) {
        this.f16362h = false;
        this.f16355a = iVar.f16355a;
        this.f16356b = iVar.f16356b;
        this.f16357c = iVar.f16357c;
        this.f16359e = iVar.f16359e;
        this.f16360f = iVar.f16360f;
        this.f16362h = iVar.f16362h;
    }
}
