package vh;

import android.os.Looper;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    /* JADX WARN: Code duplicated, block: B:25:0x007d  */
    /* JADX WARN: Code duplicated, block: B:30:? A[RETURN, SYNTHETIC] */
    public static void a(f fVar, hj.a aVar) {
        byte[] byteArray;
        g gVar = new g();
        try {
            HttpURLConnection httpURLConnectionB = b(fVar);
            uh.a.a("open connection of ", fVar.f71515a);
            httpURLConnectionB.getHeaderFields();
            int responseCode = httpURLConnectionB.getResponseCode();
            gVar.f71516a = String.valueOf(responseCode);
            if (responseCode < 200 || responseCode > 299) {
                gVar.f71519d = c(httpURLConnectionB.getErrorStream(), aVar);
            } else {
                InputStream inputStream = httpURLConnectionB.getInputStream();
                if (inputStream == null) {
                    byteArray = null;
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[2048];
                    while (true) {
                        int i12 = inputStream.read(bArr, 0, 2048);
                        if (i12 == -1) {
                            break;
                        } else {
                            byteArrayOutputStream.write(bArr, 0, i12);
                        }
                    }
                    byteArrayOutputStream.flush();
                    byteArray = byteArrayOutputStream.toByteArray();
                }
                gVar.f71517b = byteArray;
            }
            aVar.a(gVar);
        } catch (IOException e12) {
            e = e12;
            e.printStackTrace();
            gVar.f71516a = "-1";
            gVar.f71518c = "-1";
            gVar.f71519d = e.getMessage();
            aVar.a(gVar);
            if (e instanceof IOException) {
                uh.a.c(new Throwable[0]);
            }
        } catch (IllegalArgumentException e13) {
            e = e13;
            e.printStackTrace();
            gVar.f71516a = "-1";
            gVar.f71518c = "-1";
            gVar.f71519d = e.getMessage();
            aVar.a(gVar);
            if (e instanceof IOException) {
                uh.a.c(new Throwable[0]);
            }
        }
    }

    public static HttpURLConnection b(f fVar) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(fVar.f71515a).openConnection();
        httpURLConnection.setConnectTimeout(3000);
        httpURLConnection.setReadTimeout(3000);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        if ("POST".equals(null) || "PUT".equals(null) || "PATCH".equals(null)) {
            httpURLConnection.setRequestMethod(null);
            return httpURLConnection;
        }
        if (TextUtils.isEmpty(null)) {
            httpURLConnection.setRequestMethod("GET");
            return httpURLConnection;
        }
        httpURLConnection.setRequestMethod(null);
        return httpURLConnection;
    }

    public static String c(InputStream inputStream, hj.a aVar) throws IOException {
        if (inputStream == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        char[] cArr = new char[2048];
        while (true) {
            int i12 = bufferedReader.read(cArr);
            if (i12 == -1) {
                bufferedReader.close();
                return sb2.toString();
            }
            sb2.append(cArr, 0, i12);
            sb2.length();
        }
    }

    public final void d(String str, hj.a aVar) {
        f fVar = new f();
        fVar.f71515a = str;
        if (Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId()) {
            uh.f.a().f70686d.a(new d(this, fVar, aVar));
        } else {
            a(fVar, aVar);
        }
    }
}
