package c1;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.io.File;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f4576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f4577b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f4578c;

        public a(String str, String str2, String str3) {
            this.f4576a = str;
            this.f4577b = str2;
            this.f4578c = str3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String str = this.f4578c;
            String strB = b.b(b.a(this.f4576a, this.f4577b));
            try {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(str.getBytes());
                if (strB == null) {
                    return;
                }
                m0.a.c(new File(strB), byteBufferWrap);
            } catch (Exception unused) {
                n.g();
            }
        }
    }

    /* JADX INFO: renamed from: c1.b$b, reason: collision with other inner class name */
    public static class RunnableC0046b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f4579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f4580b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f4581c;

        public RunnableC0046b(String str, String str2, long j10) {
            this.f4579a = str;
            this.f4580b = str2;
            this.f4581c = j10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            long j10 = this.f4581c;
            String strB = b.b(b.a(this.f4579a, this.f4580b));
            try {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                byteBufferAllocate.putLong(j10);
                if (strB == null) {
                    return;
                }
                m0.a.c(new File(strB), byteBufferAllocate);
            } catch (Exception unused) {
                n.g();
            }
        }
    }

    public static String a(String str, String str2) {
        return android.taobao.windvane.extra.uc.i.b("WindVane_", str, str2);
    }

    public static String b(String str) {
        Application application = y.a.f16949n;
        String strB = CodeInputView.EMPTY_TEXT;
        if (application == null) {
            return CodeInputView.EMPTY_TEXT;
        }
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append(y.a.f16949n.getFilesDir().getAbsolutePath());
        String str2 = File.separator;
        sb2.append(str2);
        sb2.append("windvane/config");
        if (str != null) {
            strB = android.taobao.windvane.jsbridge.api.d.b(str2, str);
        }
        sb2.append(strB);
        return sb2.toString();
    }

    public static long c(String str, String str2) {
        String strA = a(str, str2);
        try {
            File file = new File(b(strA));
            if (file.exists()) {
                byte[] bArrB = m0.a.b(file);
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                byteBufferAllocate.put(bArrB);
                byteBufferAllocate.flip();
                long j10 = byteBufferAllocate.getLong();
                n.a();
                return j10;
            }
            Application application = y.a.f16949n;
            SharedPreferences defaultSharedPreferences = application == null ? null : PreferenceManager.getDefaultSharedPreferences(application);
            if (defaultSharedPreferences == null) {
                return 0L;
            }
            long j11 = defaultSharedPreferences.getLong(strA, 0L);
            g(j11, str, str2);
            SharedPreferences.Editor editorEdit = defaultSharedPreferences.edit();
            editorEdit.remove(strA);
            editorEdit.commit();
            n.f();
            return j11;
        } catch (Exception unused) {
            n.g();
            return 0L;
        }
    }

    public static String d(String str, String str2) {
        String strA = a(str, str2);
        String str3 = CodeInputView.EMPTY_TEXT;
        try {
            if (new File(b(strA)).exists()) {
                String str4 = new String(m0.a.b(new File(b(strA))));
                try {
                    n.a();
                    return str4;
                } catch (Exception unused) {
                    str3 = str4;
                    n.g();
                    return str3;
                }
            }
            Application application = y.a.f16949n;
            SharedPreferences defaultSharedPreferences = application == null ? null : PreferenceManager.getDefaultSharedPreferences(application);
            if (defaultSharedPreferences == null) {
                return CodeInputView.EMPTY_TEXT;
            }
            String string = defaultSharedPreferences.getString(strA, CodeInputView.EMPTY_TEXT);
            h(str, str2, string);
            SharedPreferences.Editor editorEdit = defaultSharedPreferences.edit();
            editorEdit.remove(strA);
            editorEdit.commit();
            n.f();
            return string;
        } catch (Exception unused2) {
        }
    }

    public static String e(String str, String str2) {
        try {
            String strD = d("wv_main_config", str);
            return TextUtils.isEmpty(strD) ? str2 : strD;
        } catch (ClassCastException e10) {
            e10.printStackTrace();
            return str2;
        }
    }

    public static synchronized void f() {
        Application application = y.a.f16949n;
        if (application == null) {
            return;
        }
        File fileD = m0.c.d(application, "windvane/config");
        fileD.getAbsolutePath();
        fileD.exists();
        n.a();
        fileD.exists();
    }

    @TargetApi(11)
    public static synchronized void g(long j10, String str, String str2) {
        AsyncTask.execute(new RunnableC0046b(str, str2, j10));
    }

    @TargetApi(11)
    public static synchronized void h(String str, String str2, String str3) {
        if (str2 == null) {
            return;
        }
        AsyncTask.execute(new a(str, str2, str3));
    }
}
