package u1;

import android.text.SpannableStringBuilder;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f70193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f70194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f70195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f70196e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f70197a;

    /* JADX INFO: renamed from: u1.a$a, reason: collision with other inner class name */
    public static class C0978a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final byte[] f70198e = new byte[1792];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CharSequence f70199a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f70200b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f70201c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public char f70202d;

        static {
            for (int i12 = 0; i12 < 1792; i12++) {
                f70198e[i12] = Character.getDirectionality(i12);
            }
        }

        public C0978a(CharSequence charSequence) {
            this.f70199a = charSequence;
            this.f70200b = charSequence.length();
        }

        public final byte a() {
            int i12 = this.f70201c - 1;
            CharSequence charSequence = this.f70199a;
            char cCharAt = charSequence.charAt(i12);
            this.f70202d = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(charSequence, this.f70201c);
                this.f70201c -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f70201c--;
            char c12 = this.f70202d;
            return c12 < 1792 ? f70198e[c12] : Character.getDirectionality(c12);
        }
    }

    static {
        j.e eVar = j.f70206c;
        f70193b = Character.toString((char) 8206);
        f70194c = Character.toString((char) 8207);
        f70195d = new a(false);
        f70196e = new a(true);
    }

    public a(boolean z12) {
        j.e eVar = j.f70204a;
        this.f70197a = z12;
    }

    public static int a(CharSequence charSequence) {
        byte directionality;
        C0978a c0978a = new C0978a(charSequence);
        c0978a.f70201c = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            int i15 = c0978a.f70201c;
            if (i15 < c0978a.f70200b && i12 == 0) {
                CharSequence charSequence2 = c0978a.f70199a;
                char cCharAt = charSequence2.charAt(i15);
                c0978a.f70202d = cCharAt;
                if (Character.isHighSurrogate(cCharAt)) {
                    int iCodePointAt = Character.codePointAt(charSequence2, c0978a.f70201c);
                    c0978a.f70201c = Character.charCount(iCodePointAt) + c0978a.f70201c;
                    directionality = Character.getDirectionality(iCodePointAt);
                } else {
                    c0978a.f70201c++;
                    char c12 = c0978a.f70202d;
                    directionality = c12 < 1792 ? C0978a.f70198e[c12] : Character.getDirectionality(c12);
                }
                if (directionality != 0) {
                    if (directionality == 1 || directionality == 2) {
                        if (i14 == 0) {
                            return 1;
                        }
                    } else if (directionality != 9) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                i14++;
                                i13 = -1;
                                continue;
                            case 16:
                            case 17:
                                i14++;
                                i13 = 1;
                                continue;
                            case 18:
                                i14--;
                                i13 = 0;
                                continue;
                        }
                    }
                } else if (i14 == 0) {
                    return -1;
                }
                i12 = i14;
            }
        }
        if (i12 != 0) {
            if (i13 == 0) {
                while (c0978a.f70201c > 0) {
                    switch (c0978a.a()) {
                        case 14:
                        case 15:
                            if (i12 == i14) {
                                return -1;
                            }
                            i14--;
                            break;
                        case 16:
                        case 17:
                            if (i12 == i14) {
                                return 1;
                            }
                            i14--;
                            break;
                        case 18:
                            i14++;
                            break;
                        default:
                            break;
                    }
                }
            } else {
                return i13;
            }
        }
        return 0;
    }

    public static int b(CharSequence charSequence) {
        C0978a c0978a = new C0978a(charSequence);
        c0978a.f70201c = c0978a.f70200b;
        int i12 = 0;
        int i13 = 0;
        while (c0978a.f70201c > 0) {
            byte bA = c0978a.a();
            if (bA == 0) {
                if (i12 == 0) {
                    return -1;
                }
                if (i13 == 0) {
                    i13 = i12;
                }
            } else if (bA == 1 || bA == 2) {
                if (i12 == 0) {
                    return 1;
                }
                if (i13 == 0) {
                    i13 = i12;
                }
            } else if (bA != 9) {
                switch (bA) {
                    case 14:
                    case 15:
                        if (i13 == i12) {
                            return -1;
                        }
                        i12--;
                        break;
                    case 16:
                    case 17:
                        if (i13 == i12) {
                            return 1;
                        }
                        i12--;
                        break;
                    case 18:
                        i12++;
                        break;
                    default:
                        if (i13 == 0) {
                            i13 = i12;
                        }
                        break;
                }
            } else {
                continue;
            }
        }
        return 0;
    }

    public static a c() {
        Locale locale = Locale.getDefault();
        int i12 = k.f70214a;
        return k.a.a(locale) == 1 ? f70196e : f70195d;
    }

    public final SpannableStringBuilder d(CharSequence charSequence) {
        String str;
        j.e eVar = j.f70206c;
        if (charSequence == null) {
            return null;
        }
        boolean zB = eVar.b(charSequence.length(), charSequence);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean zB2 = (zB ? j.f70205b : j.f70204a).b(charSequence.length(), charSequence);
        String str2 = "";
        String str3 = f70194c;
        String str4 = f70193b;
        boolean z12 = this.f70197a;
        if (z12 || !(zB2 || a(charSequence) == 1)) {
            str = (!z12 || (zB2 && a(charSequence) != -1)) ? "" : str3;
        } else {
            str = str4;
        }
        spannableStringBuilder.append((CharSequence) str);
        if (zB != z12) {
            spannableStringBuilder.append(zB ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        boolean zB3 = (zB ? j.f70205b : j.f70204a).b(charSequence.length(), charSequence);
        if (!z12 && (zB3 || b(charSequence) == 1)) {
            str2 = str4;
        } else if (z12 && (!zB3 || b(charSequence) == -1)) {
            str2 = str3;
        }
        spannableStringBuilder.append((CharSequence) str2);
        return spannableStringBuilder;
    }
}
