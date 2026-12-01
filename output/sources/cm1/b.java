package cm1;

import com.taobao.metrickit.event.EventCenter;
import com.uc.crashsdk.export.CrashStatKey;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public char[] f6819g;

    public b(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.f6813a = name;
        this.f6814b = name.length();
    }

    public final int a(int i12) {
        int i13;
        int i14;
        int i15 = i12 + 1;
        int i16 = this.f6814b;
        String str = this.f6813a;
        if (i15 >= i16) {
            throw new IllegalStateException("Malformed DN: " + str);
        }
        char[] cArr = this.f6819g;
        char c12 = cArr[i12];
        if (c12 >= '0' && c12 <= '9') {
            i13 = c12 - '0';
        } else if (c12 >= 'a' && c12 <= 'f') {
            i13 = c12 - 'W';
        } else {
            if (c12 < 'A' || c12 > 'F') {
                throw new IllegalStateException("Malformed DN: " + str);
            }
            i13 = c12 - '7';
        }
        char c13 = cArr[i15];
        if (c13 >= '0' && c13 <= '9') {
            i14 = c13 - '0';
        } else if (c13 >= 'a' && c13 <= 'f') {
            i14 = c13 - 'W';
        } else {
            if (c13 < 'A' || c13 > 'F') {
                throw new IllegalStateException("Malformed DN: " + str);
            }
            i14 = c13 - '7';
        }
        return (i13 << 4) + i14;
    }

    public final char b() {
        int i12;
        int i13;
        int i14 = this.f6815c + 1;
        this.f6815c = i14;
        int i15 = this.f6814b;
        if (i14 == i15) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f6813a);
        }
        char c12 = this.f6819g[i14];
        if (c12 != ' ' && c12 != '%' && c12 != '\\' && c12 != '_' && c12 != '\"' && c12 != '#') {
            switch (c12) {
                default:
                    switch (c12) {
                        case EventCenter.EVENT_HONOR_STABILITY_ANR /* 59 */:
                        case '<':
                        case EventCenter.EVENT_HONOR_KILLED /* 61 */:
                        case '>':
                            break;
                        default:
                            int iA = a(i14);
                            this.f6815c++;
                            if (iA < 128) {
                                return (char) iA;
                            }
                            if (iA < 192 || iA > 247) {
                                return '?';
                            }
                            if (iA <= 223) {
                                i12 = iA & 31;
                                i13 = 1;
                            } else if (iA <= 239) {
                                i12 = iA & 15;
                                i13 = 2;
                            } else {
                                i12 = iA & 7;
                                i13 = 3;
                            }
                            for (int i16 = 0; i16 < i13; i16++) {
                                int i17 = this.f6815c;
                                int i18 = i17 + 1;
                                this.f6815c = i18;
                                if (i18 == i15 || this.f6819g[i18] != '\\') {
                                    return '?';
                                }
                                int i19 = i17 + 2;
                                this.f6815c = i19;
                                int iA2 = a(i19);
                                this.f6815c++;
                                if ((iA2 & 192) != 128) {
                                    return '?';
                                }
                                i12 = (i12 << 6) + (iA2 & 63);
                            }
                            return (char) i12;
                    }
                case '*':
                case CrashStatKey.ANR_BG_CRASH_TIMES /* 43 */:
                case ',':
                    return c12;
            }
        }
        return c12;
    }

    public final String c() {
        int i12;
        int i13;
        int i14;
        char c12;
        char c13;
        char c14;
        int i15;
        char c15;
        char c16;
        while (true) {
            i12 = this.f6815c;
            i13 = this.f6814b;
            if (i12 >= i13 || this.f6819g[i12] != ' ') {
                break;
            }
            this.f6815c = i12 + 1;
        }
        if (i12 == i13) {
            return null;
        }
        this.f6816d = i12;
        this.f6815c = i12 + 1;
        while (true) {
            i14 = this.f6815c;
            if (i14 >= i13 || (c16 = this.f6819g[i14]) == '=' || c16 == ' ') {
                break;
            }
            this.f6815c = i14 + 1;
        }
        String str = this.f6813a;
        if (i14 >= i13) {
            throw new IllegalStateException("Unexpected end of DN: " + str);
        }
        this.f6817e = i14;
        if (this.f6819g[i14] == ' ') {
            while (true) {
                i15 = this.f6815c;
                if (i15 >= i13 || (c15 = this.f6819g[i15]) == '=' || c15 != ' ') {
                    break;
                }
                this.f6815c = i15 + 1;
            }
            if (this.f6819g[i15] != '=' || i15 == i13) {
                throw new IllegalStateException("Unexpected end of DN: " + str);
            }
        }
        this.f6815c++;
        while (true) {
            int i16 = this.f6815c;
            if (i16 >= i13 || this.f6819g[i16] != ' ') {
                break;
            }
            this.f6815c = i16 + 1;
        }
        int i17 = this.f6817e;
        int i18 = this.f6816d;
        if (i17 - i18 > 4) {
            char[] cArr = this.f6819g;
            if (cArr[i18 + 3] == '.' && (((c12 = cArr[i18]) == 'O' || c12 == 'o') && (((c13 = cArr[i18 + 1]) == 'I' || c13 == 'i') && ((c14 = cArr[i18 + 2]) == 'D' || c14 == 'd')))) {
                this.f6816d = i18 + 4;
            }
        }
        char[] cArr2 = this.f6819g;
        int i19 = this.f6816d;
        return new String(cArr2, i19, i17 - i19);
    }
}
