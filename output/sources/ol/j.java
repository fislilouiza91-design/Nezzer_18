package ol;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f64887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f64888b;

    public j(HttpURLConnection httpURLConnection) throws Exception {
        InputStream errorStream;
        List<String> value;
        this.f64887a = httpURLConnection.getResponseCode();
        HashMap map = new HashMap();
        for (Map.Entry<String, List<String>> entry : httpURLConnection.getHeaderFields().entrySet()) {
            String key = entry.getKey();
            if (!iu1.b.d(key) && (value = entry.getValue()) != null) {
                map.put(key, value.get(0));
            }
        }
        try {
            errorStream = httpURLConnection.getInputStream();
        } catch (IOException unused) {
            errorStream = httpURLConnection.getErrorStream();
        }
        byte[] byteArray = null;
        try {
            if (errorStream != null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i12 = errorStream.read(bArr);
                        if (-1 == i12) {
                            break;
                        } else {
                            byteArrayOutputStream.write(bArr, 0, i12);
                        }
                    }
                    byteArray = byteArrayOutputStream.toByteArray();
                } catch (Exception e12) {
                    g.b(e12);
                }
                errorStream.close();
            }
            this.f64888b = byteArray;
        } catch (Throwable th2) {
            errorStream.close();
            throw th2;
        }
    }

    public static String c(String str) {
        try {
            return new JSONObject(str).optString("requestId");
        } catch (JSONException unused) {
            return null;
        }
    }

    public final String a() {
        byte[] bArr = this.f64888b;
        if (bArr == null) {
            return null;
        }
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e12) {
            g.b(e12);
            return null;
        }
    }

    public final boolean b() {
        int i12 = this.f64887a;
        return i12 >= 200 && i12 < 300;
    }
}
