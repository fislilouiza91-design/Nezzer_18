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
    public final int a;
    public final byte[] b;

    public j(HttpURLConnection httpURLConnection) throws Exception {
        InputStream errorStream;
        List<String> value;
        this.a = httpURLConnection.getResponseCode();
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
                        int i = errorStream.read(bArr);
                        if (-1 == i) {
                            break;
                        } else {
                            byteArrayOutputStream.write(bArr, 0, i);
                        }
                    }
                    byteArray = byteArrayOutputStream.toByteArray();
                } catch (Exception e) {
                    g.b(e);
                }
                errorStream.close();
            }
            this.b = byteArray;
        } catch (Throwable th) {
            errorStream.close();
            throw th;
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
        byte[] bArr = this.b;
        if (bArr == null) {
            return null;
        }
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            g.b(e);
            return null;
        }
    }

    public final boolean b() {
        int i = this.a;
        return i >= 200 && i < 300;
    }
}
