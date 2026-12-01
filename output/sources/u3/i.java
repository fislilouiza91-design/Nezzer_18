package u3;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.taobao.orange.OConstant;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f70282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f70283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f70284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f70285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f70286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f70287f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f70288g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f70289h;

    public i() {
        this.f70289h = false;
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
        if (this.f70285d == 0) {
            return false;
        }
        if (!OConstant.HTTP.equals(this.f70282a) || this.f70285d == 80) {
            return OConstant.HTTPS.equals(this.f70282a) && this.f70285d != 443;
        }
        return true;
    }

    public final void c(int i12, String str) {
        if (str != null) {
            int iIndexOf = this.f70286e.indexOf(WVUtils.URL_SEPARATOR) + 2;
            while (iIndexOf < this.f70286e.length() && this.f70286e.charAt(iIndexOf) != '/') {
                iIndexOf++;
            }
            boolean zD = s3.b.d(str);
            StringBuilder sb2 = new StringBuilder(str.length() + this.f70286e.length());
            sb2.append(this.f70282a);
            sb2.append("://");
            if (zD) {
                sb2.append('[');
            }
            sb2.append(str);
            if (zD) {
                sb2.append(']');
            }
            if (i12 != 0) {
                sb2.append(':');
                sb2.append(i12);
            } else if (this.f70285d != 0) {
                sb2.append(':');
                sb2.append(this.f70285d);
            }
            sb2.append(this.f70286e.substring(iIndexOf));
            this.f70286e = sb2.toString();
        }
    }

    public final String d() {
        return this.f70287f;
    }

    public final String toString() {
        return this.f70286e;
    }

    public i(i iVar) {
        this.f70289h = false;
        this.f70282a = iVar.f70282a;
        this.f70283b = iVar.f70283b;
        this.f70284c = iVar.f70284c;
        this.f70286e = iVar.f70286e;
        this.f70287f = iVar.f70287f;
        this.f70289h = iVar.f70289h;
    }
}
