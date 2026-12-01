package e4;

import com.taobao.ju.track.csv.CsvReader;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Reader f51904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public char f51905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f51906d;

    public c(String str) {
        Reader stringReader = new StringReader(str);
        this.f51904b = stringReader.markSupported() ? stringReader : new BufferedReader(stringReader);
        this.f51906d = false;
        this.f51903a = 0;
    }

    public final b.a.a.b a(String str) {
        StringBuilder sbA = m0.b.a(str);
        sbA.append(toString());
        return new b.a.a.b(sbA.toString());
    }

    public final String b(int i12) throws b.a.a.b {
        if (i12 == 0) {
            return "";
        }
        char[] cArr = new char[i12];
        int i13 = 0;
        if (this.f51906d) {
            this.f51906d = false;
            cArr[0] = this.f51905c;
            i13 = 1;
        }
        while (i13 < i12) {
            try {
                int i14 = this.f51904b.read(cArr, i13, i12 - i13);
                if (i14 == -1) {
                    break;
                }
                i13 += i14;
            } catch (IOException e12) {
                throw new b.a.a.b(e12);
            }
        }
        this.f51903a += i13;
        if (i13 < i12) {
            throw a("Substring bounds error");
        }
        this.f51905c = cArr[i12 - 1];
        return new String(cArr);
    }

    public final void c() {
        int i12;
        if (this.f51906d || (i12 = this.f51903a) <= 0) {
            throw new b.a.a.b("Stepping back two steps is not supported");
        }
        this.f51903a = i12 - 1;
        this.f51906d = true;
    }

    public final char d() throws b.a.a.b {
        if (this.f51906d) {
            this.f51906d = false;
            char c12 = this.f51905c;
            if (c12 != 0) {
                this.f51903a++;
            }
            return c12;
        }
        try {
            int i12 = this.f51904b.read();
            if (i12 <= 0) {
                this.f51905c = (char) 0;
                return (char) 0;
            }
            this.f51903a++;
            char c13 = (char) i12;
            this.f51905c = c13;
            return c13;
        } catch (IOException e12) {
            throw new b.a.a.b(e12);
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
                        if (strTrim.equals("")) {
                            throw a("Missing value");
                        }
                        if (strTrim.equalsIgnoreCase(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)) {
                            return Boolean.TRUE;
                        }
                        if (strTrim.equalsIgnoreCase("false")) {
                            return Boolean.FALSE;
                        }
                        if (strTrim.equalsIgnoreCase("null")) {
                            return b.f51901b;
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
                    stringBuffer2.append(CsvReader.Letters.FORM_FEED);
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
        return " at character " + this.f51903a;
    }
}
