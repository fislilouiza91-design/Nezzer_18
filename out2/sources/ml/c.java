package ml;

import aq0.a0;
import com.alibaba.sdk.android.media.utils.HttpRequest;
import com.google.android.play.core.splitinstall.internal.b0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import jl.e;
import ol.h;
import ol.i;
import ol.j;
import ol.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    public static j a(HashMap<String, String> map, HashMap<String, Object> map2) throws Exception {
        String strB = a0.b(new StringBuilder(), b0.a, "/api/proxy/blockComplete");
        ol.a aVarD = d(map2, null, -1);
        AtomicBoolean atomicBoolean = com.alibaba.sdk.android.media.utils.a.a;
        return com.alibaba.sdk.android.media.utils.a.b(new HttpRequest(HttpRequest.Method.POST, strB, map, aVarD, String.format(com.alibaba.sdk.android.media.utils.a.b, i.e.getFormat())));
    }

    public static j b(HashMap<String, String> map, HashMap<String, Object> map2, l lVar) throws Exception {
        String strB = a0.b(new StringBuilder(), b0.a, "/api/proxy/blockInit");
        ol.a aVarD = d(map2, lVar, 0);
        AtomicBoolean atomicBoolean = com.alibaba.sdk.android.media.utils.a.a;
        return com.alibaba.sdk.android.media.utils.a.b(new HttpRequest(HttpRequest.Method.POST, strB, map, aVarD, String.format(com.alibaba.sdk.android.media.utils.a.b, i.e.getFormat())));
    }

    public static j c(HashMap<String, String> map, HashMap<String, Object> map2, l lVar, int i) throws Exception {
        String strB = a0.b(new StringBuilder(), b0.a, "/api/proxy/blockUpload");
        ol.a aVarD = d(map2, lVar, i);
        AtomicBoolean atomicBoolean = com.alibaba.sdk.android.media.utils.a.a;
        return com.alibaba.sdk.android.media.utils.a.b(new HttpRequest(HttpRequest.Method.POST, strB, map, aVarD, String.format(com.alibaba.sdk.android.media.utils.a.b, i.e.getFormat())));
    }

    public static ol.a d(HashMap<String, Object> map, l lVar, int i) throws Exception {
        h hVar = new h();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (!"content".equals(entry.getKey())) {
                e(hVar, entry.getKey(), entry.getValue());
            }
        }
        e(hVar, "content", map.get("content"));
        ByteArrayOutputStream byteArrayOutputStream = hVar.d;
        try {
            byteArrayOutputStream.write(hVar.c);
            ol.a aVar = new ol.a(byteArrayOutputStream.toByteArray(), lVar, i);
            aVar.e = "multipart/form-data; boundary=" + hVar.a;
            return aVar;
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public static void e(h hVar, String str, Object obj) throws Exception {
        if (obj instanceof File) {
            File file = (File) obj;
            String name = file.getName();
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                hVar.a(str, name, fileInputStream);
                e = null;
            } catch (IOException e) {
                e = e;
            }
            fileInputStream.close();
            if (e != null) {
                throw e;
            }
            return;
        }
        if (obj instanceof byte[]) {
            hVar.a(str, str, new ByteArrayInputStream((byte[]) obj));
            return;
        }
        if ((obj instanceof Long) || (obj instanceof Integer) || (obj instanceof Double) || (obj instanceof String)) {
            String strValueOf = String.valueOf(obj);
            String strConcat = "text/plain; charset=".concat("UTF-8");
            ByteArrayOutputStream byteArrayOutputStream = hVar.d;
            try {
                byteArrayOutputStream.write(hVar.b);
                StringBuilder sb = new StringBuilder("Content-Disposition: form-data; name=");
                h.b(str, sb);
                sb.append("\r\n");
                try {
                    byteArrayOutputStream.write(sb.toString().getBytes("UTF-8"));
                    StringBuilder sb2 = new StringBuilder("Content-Type: ");
                    if (strConcat == null) {
                        strConcat = "application/octet-stream";
                    }
                    sb2.append(strConcat);
                    sb2.append("\r\n");
                    byteArrayOutputStream.write(sb2.toString().getBytes());
                    byte[] bArr = h.e;
                    byteArrayOutputStream.write(bArr);
                    byteArrayOutputStream.write(strValueOf.getBytes());
                    byteArrayOutputStream.write(bArr);
                } catch (UnsupportedEncodingException e2) {
                    throw new AssertionError(e2);
                }
            } catch (IOException e3) {
                throw new AssertionError(e3);
            }
        }
    }

    public static j f(String str, HashMap<String, String> map) throws Exception {
        String strA;
        String strB = a0.b(new StringBuilder(), b0.a, "/api/token/newUploadToken?type=UPLOAD_SID_SG&sid=%s&namespace=%s");
        jl.c cVar = jl.d.a;
        if (cVar == null) {
            strA = jl.d.a();
        } else {
            int i = jl.b.a;
            if (cVar.a - System.currentTimeMillis() < 60000) {
                jl.c cVar2 = jl.d.b;
                cVar2.getClass();
                if (cVar2.a - System.currentTimeMillis() < 60000) {
                    strA = jl.d.a();
                } else {
                    strA = jl.d.b.a();
                    jl.a.a.execute(new e());
                }
            } else {
                strA = jl.d.a.a();
            }
        }
        String str2 = String.format(strB, strA, str);
        AtomicBoolean atomicBoolean = com.alibaba.sdk.android.media.utils.a.a;
        return com.alibaba.sdk.android.media.utils.a.b(new HttpRequest(HttpRequest.Method.GET, str2, map, null, String.format(com.alibaba.sdk.android.media.utils.a.b, i.e.getFormat())));
    }

    public static j g(HashMap map, HashMap map2, com.alibaba.sdk.android.media.upload.j jVar) throws Exception {
        String strB = a0.b(new StringBuilder(), b0.a, "/api/proxy/upload");
        ol.a aVarD = d(map2, jVar, -1);
        AtomicBoolean atomicBoolean = com.alibaba.sdk.android.media.utils.a.a;
        return com.alibaba.sdk.android.media.utils.a.b(new HttpRequest(HttpRequest.Method.POST, strB, map, aVarD, String.format(com.alibaba.sdk.android.media.utils.a.b, i.e.getFormat())));
    }
}
