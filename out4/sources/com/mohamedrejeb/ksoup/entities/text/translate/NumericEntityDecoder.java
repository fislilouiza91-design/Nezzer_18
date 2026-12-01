package com.mohamedrejeb.ksoup.entities.text.translate;

import com.taobao.accs.data.Message;
import java.util.Arrays;
import java.util.Set;
import kotlin.Metadata;
import kotlin.a;
import kotlin.collections.o;
import kotlin.collections.o0;
import kotlin.jvm.internal.i;
import kotlin.text.c;
import lq1.e;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class NumericEntityDecoder extends e {

    @NotNull
    public static final Set<Option> b = o0.e(Option.SemiColonRequired);

    @NotNull
    public final Set<Option> a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/mohamedrejeb/ksoup/entities/text/translate/NumericEntityDecoder$Option;", "", "(Ljava/lang/String;I)V", "SemiColonRequired", "SemiColonOptional", "ErrorIfNoSemiColon", "htmlspannable_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum Option {
        SemiColonRequired,
        SemiColonOptional,
        ErrorIfNoSemiColon
    }

    public NumericEntityDecoder(@NotNull Option... optionArr) {
        Set<Option> setA;
        if (optionArr.length == 0) {
            setA = b;
        } else {
            Object[] objArrCopyOf = Arrays.copyOf(optionArr, optionArr.length);
            i.f(objArrCopyOf, "elements");
            setA = o.A(objArrCopyOf);
        }
        this.a = setA;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0090 A[Catch: NumberFormatException -> 0x010b, TRY_ENTER, TryCatch #0 {NumberFormatException -> 0x010b, blocks: (B:51:0x0090, B:52:0x00a2), top: B:77:0x008e }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a2 A[Catch: NumberFormatException -> 0x010b, TRY_LEAVE, TryCatch #0 {NumberFormatException -> 0x010b, blocks: (B:51:0x0090, B:52:0x00a2), top: B:77:0x008e }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00dc A[LOOP:1: B:62:0x00da->B:63:0x00dc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ea  */
    @Override // lq1.e
    public final int a(int i, @NotNull String str, @NotNull StringBuilder sb) {
        int i2;
        int i3;
        int i4;
        char[] cArr;
        char cCharAt;
        char cCharAt2;
        int length = str.length();
        if (str.charAt(i) == '&' && i < length - 2 && str.charAt(i + 1) == '#') {
            int i5 = i + 2;
            char cCharAt3 = str.charAt(i5);
            if (cCharAt3 == 'x' || cCharAt3 == 'X') {
                i5 = i + 3;
                i2 = i5 != length ? 1 : 0;
            }
            int i6 = i5;
            while (i6 < length) {
                char cCharAt4 = str.charAt(i6);
                if (('0' > cCharAt4 || cCharAt4 > '9') && (('a' > (cCharAt = str.charAt(i6)) || cCharAt > 'f') && ('A' > (cCharAt2 = str.charAt(i6)) || cCharAt2 > 'F'))) {
                    break;
                }
                i6++;
            }
            int i7 = (i6 == length || str.charAt(i6) != ';') ? 0 : 1;
            if (i7 != 0) {
                if (i2 != 0) {
                    String string = str.subSequence(i5, i6).toString();
                    c.a(16);
                    i3 = Integer.parseInt(string, 16);
                } else {
                    String string2 = str.subSequence(i5, i6).toString();
                    c.a(10);
                    i3 = Integer.parseInt(string2, 10);
                }
                if (i3 <= 65535) {
                    if (i3 >= a.access$getCode$p((char) 0)) {
                    }
                    throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i3, "Invalid Char code: "));
                }
                i4 = i3 >>> 16;
                if (i4 == 0) {
                    cArr = new char[]{(char) i3};
                } else {
                    if (i4 < 17) {
                        throw new IllegalArgumentException();
                    }
                    cArr = new char[]{(char) ((i3 >>> 10) + 55232), (char) ((i3 & Message.EXT_HEADER_VALUE_MAX_LEN) + 56320)};
                }
                for (char c : cArr) {
                    sb.append(c);
                }
                return ((i6 + 2) - i5) + i2 + i7;
            }
            Option option = Option.SemiColonRequired;
            Set<Option> set = this.a;
            if (!set.contains(option)) {
                if (set.contains(Option.ErrorIfNoSemiColon)) {
                    throw new IllegalArgumentException("Semi-colon required at end of numeric entity");
                }
                try {
                    if (i2 != 0) {
                        String string3 = str.subSequence(i5, i6).toString();
                        c.a(16);
                        i3 = Integer.parseInt(string3, 16);
                    } else {
                        String string4 = str.subSequence(i5, i6).toString();
                        c.a(10);
                        i3 = Integer.parseInt(string4, 10);
                    }
                    if (i3 <= 65535) {
                        i4 = i3 >>> 16;
                        if (i4 == 0) {
                            cArr = new char[]{(char) i3};
                        } else {
                            if (i4 < 17) {
                                throw new IllegalArgumentException();
                            }
                            cArr = new char[]{(char) ((i3 >>> 10) + 55232), (char) ((i3 & Message.EXT_HEADER_VALUE_MAX_LEN) + 56320)};
                        }
                        while (i < r12) {
                            sb.append(c);
                        }
                    } else {
                        if (i3 >= a.access$getCode$p((char) 0) || i3 > a.access$getCode$p((char) 65535)) {
                            throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i3, "Invalid Char code: "));
                        }
                        sb.append((char) i3);
                    }
                    return ((i6 + 2) - i5) + i2 + i7;
                } catch (NumberFormatException unused) {
                }
            }
        }
        return 0;
    }
}
