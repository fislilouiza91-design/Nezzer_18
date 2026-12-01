package e4;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Reader f13030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public char f13031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f13032d;

    public c(String str) {
        Reader stringReader = new StringReader(str);
        this.f13030b = stringReader.markSupported() ? stringReader : new BufferedReader(stringReader);
        this.f13032d = false;
        this.f13029a = 0;
    }

    public final b.a.a.b a(String str) {
        StringBuilder sbA = m0.b.a(str);
        sbA.append(toString());
        return new b.a.a.b(sbA.toString());
    }

    public final String b(int i10) throws b.a.a.b {
        if (i10 == 0) {
            return CodeInputView.EMPTY_TEXT;
        }
        char[] cArr = new char[i10];
        int i11 = 0;
        if (this.f13032d) {
            this.f13032d = false;
            cArr[0] = this.f13031c;
            i11 = 1;
        }
        while (i11 < i10) {
            try {
                int i12 = this.f13030b.read(cArr, i11, i10 - i11);
                if (i12 == -1) {
                    break;
                }
                i11 += i12;
            } catch (IOException e10) {
                throw new b.a.a.b(e10);
            }
        }
        this.f13029a += i11;
        if (i11 < i10) {
            throw a("Substring bounds error");
        }
        this.f13031c = cArr[i10 - 1];
        return new String(cArr);
    }

    public final void c() {
        int i10;
        if (this.f13032d || (i10 = this.f13029a) <= 0) {
            throw new b.a.a.b("Stepping back two steps is not supported");
        }
        this.f13029a = i10 - 1;
        this.f13032d = true;
    }

    public final char d() throws b.a.a.b {
        if (this.f13032d) {
            this.f13032d = false;
            char c10 = this.f13031c;
            if (c10 != 0) {
                this.f13029a++;
            }
            return c10;
        }
        try {
            int i10 = this.f13030b.read();
            if (i10 <= 0) {
                this.f13031c = (char) 0;
                return (char) 0;
            }
            this.f13029a++;
            char c11 = (char) i10;
            this.f13031c = c11;
            return c11;
        } catch (IOException e10) {
            throw new b.a.a.b(e10);
        }
    }

    public final char e() {
        char cD;
        char cD2;
        while (true) {
            char cD3 = d();
            if (cD3 == '/') {
                char cD4 = d();
                if (cD4 == '*') {
                    while (true) {
                        char cD5 = d();
                        if (cD5 == 0) {
                            throw a("Unclosed comment");
                        }
                        if (cD5 == '*') {
                            if (d() == '/') {
                                break;
                            }
                            c();
                        }
                    }
                } else {
                    if (cD4 != '/') {
                        c();
                        return '/';
                    }
                    do {
                        cD = d();
                        if (cD == '\n' || cD == '\r') {
                            break;
                        }
                    } while (cD != 0);
                }
            } else if (cD3 == '#') {
                do {
                    cD2 = d();
                    if (cD2 == '\n' || cD2 == '\r') {
                        break;
                    }
                } while (cD2 != 0);
            } else if (cD3 == 0 || cD3 > ' ') {
                return cD3;
            }
        }
    }

    public final Object f() {
        char cE = e();
        if (cE != '\"') {
            if (cE != '[') {
                if (cE == '{') {
                    c();
                    return new b(this);
                }
                if (cE != '\'') {
                    if (cE != '(') {
                        StringBuffer stringBuffer = new StringBuffer();
                        char cD = cE;
                        while (cD >= ' ' && ",:]}/\\\"[{;=#".indexOf(cD) < 0) {
                            stringBuffer.append(cD);
                            cD = d();
                        }
                        c();
                        String strTrim = stringBuffer.toString().trim();
                        if (strTrim.equals(CodeInputView.EMPTY_TEXT)) {
                            throw a("Missing value");
                        }
                        if (strTrim.equalsIgnoreCase("true")) {
                            return Boolean.TRUE;
                        }
                        if (strTrim.equalsIgnoreCase("false")) {
                            return Boolean.FALSE;
                        }
                        if (strTrim.equalsIgnoreCase("null")) {
                            return b.f13027b;
                        }
                        if ((cE >= '0' && cE <= '9') || cE == '.' || cE == '-' || cE == '+') {
                            if (cE == '0') {
                                try {
                                    return (strTrim.length() <= 2 || !(strTrim.charAt(1) == 'x' || strTrim.charAt(1) == 'X')) ? new Integer(Integer.parseInt(strTrim, 8)) : new Integer(Integer.parseInt(strTrim.substring(2), 16));
                                } catch (Exception unused) {
                                }
                            }
                            try {
                                try {
                                    try {
                                        return new Integer(strTrim);
                                    } catch (Exception unused2) {
                                        return new Double(strTrim);
                                    }
                                } catch (Exception unused3) {
                                    return new Long(strTrim);
                                }
                            } catch (Exception unused4) {
                            }
                        }
                        return strTrim;
                    }
                }
            }
            c();
            return new a(this);
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        while (true) {
            char cD2 = d();
            if (cD2 == 0 || cD2 == '\n' || cD2 == '\r') {
                break;
            }
            if (cD2 == '\\') {
                char cD3 = d();
                if (cD3 == 'b') {
                    stringBuffer2.append('\b');
                } else if (cD3 == 'f') {
                    stringBuffer2.append('\f');
                } else if (cD3 == 'n') {
                    stringBuffer2.append('\n');
                } else if (cD3 == 'r') {
                    stringBuffer2.append('\r');
                } else if (cD3 == 'x') {
                    stringBuffer2.append((char) Integer.parseInt(b(2), 16));
                } else if (cD3 == 't') {
                    stringBuffer2.append('\t');
                } else if (cD3 != 'u') {
                    stringBuffer2.append(cD3);
                } else {
                    stringBuffer2.append((char) Integer.parseInt(b(4), 16));
                }
            } else {
                if (cD2 == cE) {
                    return stringBuffer2.toString();
                }
                stringBuffer2.append(cD2);
            }
        }
        throw a("Unterminated string");
    }

    public final String toString() {
        return " at character " + this.f13029a;
    }
}
