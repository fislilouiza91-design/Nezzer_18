package com.alibaba.taffy.core.util.i18n;

import cn.a;
import cn.b;
import com.taobao.analysis.v3.Constants;
import java.io.ByteArrayOutputStream;
import java.io.OutputStreamWriter;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class LocaleInfo implements Cloneable, Serializable {
    private static final a CHARSET_MAP = new a();
    private static final long serialVersionUID = 3257847675461251635L;
    private String charset;
    private Locale locale;

    public LocaleInfo() {
        String strName;
        this.locale = Locale.getDefault();
        String encoding = new OutputStreamWriter(new ByteArrayOutputStream()).getEncoding();
        HashSet hashSet = b.f6824a;
        try {
            try {
                strName = Charset.forName(encoding).name();
            } catch (IllegalArgumentException unused) {
                strName = Charset.forName("ISO-8859-1").name();
            }
        } catch (IllegalArgumentException unused2) {
            strName = null;
        }
        this.charset = strName;
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    public boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (obj != null) {
            if (obj != this) {
                if (obj instanceof LocaleInfo) {
                    LocaleInfo localeInfo = (LocaleInfo) obj;
                    Locale locale = this.locale;
                    Locale locale2 = localeInfo.locale;
                    if (locale == locale2) {
                        zEquals = true;
                    } else {
                        zEquals = (locale == null || locale2 == null) ? false : locale.equals(locale2);
                    }
                    if (zEquals) {
                        String str = this.charset;
                        String str2 = localeInfo.charset;
                        if (str == str2) {
                            zEquals2 = true;
                        } else {
                            zEquals2 = (str == null || str2 == null) ? false : str.equals(str2);
                        }
                        if (zEquals2) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public String getCharset() {
        return this.charset;
    }

    public Locale getLocale() {
        return this.locale;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.locale}) ^ Arrays.hashCode(new Object[]{this.charset});
    }

    public String toString() {
        return this.locale + Constants.Symbol.COLON + this.charset;
    }

    public LocaleInfo(Locale locale) {
        this(locale, null);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004e A[PHI: r0
      0x004e: PHI (r0v2 java.lang.String) = (r0v1 java.lang.String), (r0v4 java.lang.String) binds: [B:14:0x0031, B:16:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x0058  */
    /* JADX WARN: Code duplicated, block: B:22:0x0076  */
    /* JADX WARN: Code duplicated, block: B:25:0x0081 A[LOOP:0: B:21:0x0074->B:25:0x0081, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0090  */
    /* JADX WARN: Code duplicated, block: B:32:0x0099  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0089 A[EDGE_INSN: B:49:0x0089->B:27:0x0089 BREAK  A[LOOP:0: B:21:0x0074->B:25:0x0081], SYNTHETIC] */
    public LocaleInfo(Locale locale, String str, LocaleInfo localeInfo) {
        String strA;
        int i12;
        String[] strArr;
        StringBuffer stringBuffer;
        String strB;
        String strName;
        if (locale == null) {
            locale = localeInfo.getLocale();
            int i13 = dn.b.f51405a;
            if (str == null || str.length() == 0) {
                str = localeInfo.getCharset();
            }
        }
        int i14 = dn.b.f51405a;
        if (str == null || str.length() == 0) {
            a aVar = CHARSET_MAP;
            aVar.getClass();
            String string = locale.toString();
            String str2 = "ISO-8859-1";
            if (string.length() == 0) {
                string = "__" + locale.getVariant();
                if (string.length() == 2) {
                    str = str2;
                } else {
                    strA = aVar.a(string);
                    if (strA.length() == 0) {
                        i12 = 3;
                        strArr = new String[]{locale.getLanguage(), locale.getCountry(), locale.getVariant()};
                        stringBuffer = new StringBuffer();
                        while (true) {
                            if (i12 > 0) {
                                strB = aVar.b(strArr, stringBuffer, i12);
                                if (strB.length() > 0) {
                                    break;
                                }
                                stringBuffer.setLength(0);
                                i12--;
                            } else {
                                strB = "";
                                break;
                            }
                        }
                        str2 = strB.length() != 0 ? strB : "ISO-8859-1";
                        aVar.f6823a[0].put(string, str2);
                        str = str2;
                    } else {
                        str = strA;
                    }
                }
            } else {
                strA = aVar.a(string);
                if (strA.length() == 0) {
                    i12 = 3;
                    strArr = new String[]{locale.getLanguage(), locale.getCountry(), locale.getVariant()};
                    stringBuffer = new StringBuffer();
                    while (true) {
                        if (i12 > 0) {
                            strB = aVar.b(strArr, stringBuffer, i12);
                            if (strB.length() > 0) {
                                break;
                                break;
                            } else {
                                stringBuffer.setLength(0);
                                i12--;
                            }
                        } else {
                            strB = "";
                            break;
                        }
                    }
                    if (strB.length() != 0) {
                    }
                    aVar.f6823a[0].put(string, str2);
                    str = str2;
                } else {
                    str = strA;
                }
            }
        }
        this.locale = locale;
        String charset = localeInfo.getCharset();
        HashSet hashSet = b.f6824a;
        try {
            strName = Charset.forName(str).name();
        } catch (IllegalArgumentException unused) {
            if (charset != null) {
                try {
                    strName = Charset.forName(charset).name();
                } catch (IllegalArgumentException unused2) {
                    strName = null;
                }
            } else {
                strName = null;
            }
        }
        this.charset = strName;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LocaleInfo(Locale locale, String str) {
        LocaleInfo localeInfo = b.f6827d;
        this(locale, str, localeInfo == null ? b.f6826c : localeInfo);
    }
}
