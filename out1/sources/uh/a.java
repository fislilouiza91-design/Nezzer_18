package uh;

import androidx.annotation.Nullable;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: uh.a$a, reason: collision with other inner class name */
    public static class C0212a {
        public static void a(Object... objArr) {
            if (d.b()) {
                a.a(d.c(objArr));
            }
        }
    }

    public static class b {
        public static void a(Object... objArr) {
            String str;
            if (d.b()) {
                if (d.b()) {
                    str = "[" + Thread.currentThread().getId() + " - " + Thread.currentThread().getName() + "] ";
                } else {
                    str = CodeInputView.EMPTY_TEXT;
                }
                StringBuilder sbA = m0.b.a(str);
                sbA.append(d.c(objArr));
                a.a(sbA.toString());
            }
        }

        public static void b(Object... objArr) {
            String str;
            if (d.b()) {
                if (d.b()) {
                    str = "[" + Thread.currentThread().getId() + " - " + Thread.currentThread().getName() + "] ";
                } else {
                    str = CodeInputView.EMPTY_TEXT;
                }
                StringBuilder sbA = m0.b.a(str);
                sbA.append(d.c(objArr));
                Object[] objArr2 = {sbA.toString()};
                if (d.b()) {
                    d.c(objArr2);
                }
            }
        }

        public static void c(String str, Throwable... thArr) throws Throwable {
            if (d.b()) {
                StringBuilder sb2 = new StringBuilder("[");
                sb2.append(Thread.currentThread().getId());
                sb2.append(" - ");
                sb2.append(Thread.currentThread().getName());
                sb2.append("] ");
            }
            a.c(thArr);
        }
    }

    public static void a(Object... objArr) {
        if (d.b()) {
            d.c(objArr);
        }
    }

    public static String b(@Nullable Throwable th2) throws Throwable {
        PrintWriter printWriter;
        if (th2 == null) {
            return CodeInputView.EMPTY_TEXT;
        }
        StringWriter stringWriter = null;
        try {
            StringWriter stringWriter2 = new StringWriter();
            try {
                printWriter = new PrintWriter(stringWriter2);
                try {
                    th2.printStackTrace(printWriter);
                    printWriter.flush();
                    stringWriter2.flush();
                    try {
                        stringWriter2.close();
                    } catch (IOException e10) {
                        e10.printStackTrace();
                    }
                    printWriter.close();
                    return stringWriter2.toString();
                } catch (Throwable th3) {
                    th = th3;
                    stringWriter = stringWriter2;
                    if (stringWriter != null) {
                        try {
                            stringWriter.close();
                        } catch (IOException e11) {
                            e11.printStackTrace();
                        }
                    }
                    if (printWriter == null) {
                        throw th;
                    }
                    printWriter.close();
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                printWriter = null;
            }
        } catch (Throwable th5) {
            th = th5;
            printWriter = null;
        }
    }

    public static void c(Throwable... thArr) throws Throwable {
        Throwable th2;
        if (thArr.length <= 0 || (th2 = thArr[0]) == null) {
            return;
        }
        b(th2);
    }
}
