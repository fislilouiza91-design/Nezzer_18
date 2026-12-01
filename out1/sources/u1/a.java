package u1;

import android.text.SpannableStringBuilder;
import com.alibaba.fastjson.parser.JSONToken;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f16290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f16291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f16292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f16293e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f16294a;

    /* JADX INFO: renamed from: u1.a$a, reason: collision with other inner class name */
    public static class C0203a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final byte[] f16295e = new byte[1792];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CharSequence f16296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f16297b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f16298c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public char f16299d;

        static {
            for (int i10 = 0; i10 < 1792; i10++) {
                f16295e[i10] = Character.getDirectionality(i10);
            }
        }

        public C0203a(CharSequence charSequence) {
            this.f16296a = charSequence;
            this.f16297b = charSequence.length();
        }

        public final byte a() {
            int i10 = this.f16298c - 1;
            CharSequence charSequence = this.f16296a;
            char cCharAt = charSequence.charAt(i10);
            this.f16299d = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(charSequence, this.f16298c);
                this.f16298c -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f16298c--;
            char c10 = this.f16299d;
            return c10 < 1792 ? f16295e[c10] : Character.getDirectionality(c10);
        }
    }

    static {
        j.e eVar = j.f16303c;
        f16290b = Character.toString((char) 8206);
        f16291c = Character.toString((char) 8207);
        f16292d = new a(false);
        f16293e = new a(true);
    }

    public a(boolean z10) {
        j.e eVar = j.f16301a;
        this.f16294a = z10;
    }

    public static int a(CharSequence charSequence) {
        byte directionality;
        C0203a c0203a = new C0203a(charSequence);
        c0203a.f16298c = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = c0203a.f16298c;
            if (i13 < c0203a.f16297b && i10 == 0) {
                CharSequence charSequence2 = c0203a.f16296a;
                char cCharAt = charSequence2.charAt(i13);
                c0203a.f16299d = cCharAt;
                if (Character.isHighSurrogate(cCharAt)) {
                    int iCodePointAt = Character.codePointAt(charSequence2, c0203a.f16298c);
                    c0203a.f16298c = Character.charCount(iCodePointAt) + c0203a.f16298c;
                    directionality = Character.getDirectionality(iCodePointAt);
                } else {
                    c0203a.f16298c++;
                    char c10 = c0203a.f16299d;
                    directionality = c10 < 1792 ? C0203a.f16295e[c10] : Character.getDirectionality(c10);
                }
                if (directionality != 0) {
                    if (directionality == 1 || directionality == 2) {
                        if (i12 == 0) {
                            return 1;
                        }
                    } else if (directionality != 9) {
                        switch (directionality) {
                            case JSONToken.LBRACKET /* 14 */:
                            case 15:
                                i12++;
                                i11 = -1;
                                continue;
                            case 16:
                            case JSONToken.COLON /* 17 */:
                                i12++;
                                i11 = 1;
                                continue;
                            case 18:
                                i12--;
                                i11 = 0;
                                continue;
                        }
                    }
                } else if (i12 == 0) {
                    return -1;
                }
                i10 = i12;
            }
        }
        if (i10 != 0) {
            if (i11 == 0) {
                while (c0203a.f16298c > 0) {
                    switch (c0203a.a()) {
                        case JSONToken.LBRACKET /* 14 */:
                        case 15:
                            if (i10 == i12) {
                                return -1;
                            }
                            i12--;
                            break;
                        case 16:
                        case JSONToken.COLON /* 17 */:
                            if (i10 == i12) {
                                return 1;
                            }
                            i12--;
                            break;
                        case 18:
                            i12++;
                            break;
                        default:
                            break;
                    }
                }
            } else {
                return i11;
            }
        }
        return 0;
    }

    public static int b(CharSequence charSequence) {
        C0203a c0203a = new C0203a(charSequence);
        c0203a.f16298c = c0203a.f16297b;
        int i10 = 0;
        int i11 = 0;
        while (c0203a.f16298c > 0) {
            byte bA = c0203a.a();
            if (bA == 0) {
                if (i10 == 0) {
                    return -1;
                }
                if (i11 == 0) {
                    i11 = i10;
                }
            } else if (bA == 1 || bA == 2) {
                if (i10 == 0) {
                    return 1;
                }
                if (i11 == 0) {
                    i11 = i10;
                }
            } else if (bA != 9) {
                switch (bA) {
                    case JSONToken.LBRACKET /* 14 */:
                    case 15:
                        if (i11 == i10) {
                            return -1;
                        }
                        i10--;
                        break;
                    case 16:
                    case JSONToken.COLON /* 17 */:
                        if (i11 == i10) {
                            return 1;
                        }
                        i10--;
                        break;
                    case 18:
                        i10++;
                        break;
                    default:
                        if (i11 == 0) {
                            i11 = i10;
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
        int i10 = k.f16311a;
        return k.a.a(locale) == 1 ? f16293e : f16292d;
    }

    public final SpannableStringBuilder d(CharSequence charSequence) {
        String str;
        j.e eVar = j.f16303c;
        if (charSequence == null) {
            return null;
        }
        boolean zB = eVar.b(charSequence.length(), charSequence);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean zB2 = (zB ? j.f16302b : j.f16301a).b(charSequence.length(), charSequence);
        String str2 = CodeInputView.EMPTY_TEXT;
        String str3 = f16291c;
        String str4 = f16290b;
        boolean z10 = this.f16294a;
        if (z10 || !(zB2 || a(charSequence) == 1)) {
            str = (!z10 || (zB2 && a(charSequence) != -1)) ? CodeInputView.EMPTY_TEXT : str3;
        } else {
            str = str4;
        }
        spannableStringBuilder.append((CharSequence) str);
        if (zB != z10) {
            spannableStringBuilder.append(zB ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        boolean zB3 = (zB ? j.f16302b : j.f16301a).b(charSequence.length(), charSequence);
        if (!z10 && (zB3 || b(charSequence) == 1)) {
            str2 = str4;
        } else if (z10 && (!zB3 || b(charSequence) == -1)) {
            str2 = str3;
        }
        spannableStringBuilder.append((CharSequence) str2);
        return spannableStringBuilder;
    }
}
