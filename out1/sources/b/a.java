package b;

import androidx.p004work.Data;
import d.d;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f4453b = new HashMap();

    public a(int i10) {
        this.f4452a = 0;
        this.f4452a = i10;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x009c  */
    public final JSONArray a() {
        byte[] byteArray;
        String str;
        String string;
        int i10 = 0;
        HashMap map = this.f4453b;
        if (map.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (String str2 : map.keySet()) {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray2 = new JSONArray((Collection) map.get(str2));
            try {
                if (!d.y(str2) && new File(str2).exists()) {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(str2);
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[Data.MAX_DATA_BYTES];
                        while (true) {
                            int i11 = fileInputStream.read(bArr);
                            if (i11 == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, i10, i11);
                        }
                        fileInputStream.close();
                        byteArray = byteArrayOutputStream.toByteArray();
                    } catch (Exception unused) {
                        byteArray = null;
                    }
                } else {
                    byteArray = null;
                }
                File file = new File(str2);
                long length = file.exists() ? file.length() : 0L;
                File file2 = new File(str2);
                long jLastModified = file2.exists() ? file2.lastModified() / 1000 : 0L;
                if (byteArray != null) {
                    try {
                        if (byteArray.length != 0) {
                            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                            messageDigest.update(byteArray);
                            byte[] bArrDigest = messageDigest.digest();
                            try {
                                StringBuilder sb2 = new StringBuilder();
                                int i12 = 0;
                                str = null;
                                while (i12 < 16) {
                                    try {
                                        map = map;
                                        int i13 = i12;
                                        try {
                                            sb2.append(String.format("%02x", Byte.valueOf(bArrDigest[i12])));
                                            i12 = i13 + 1;
                                            map = map;
                                        } catch (Exception unused2) {
                                        }
                                    } catch (Exception unused3) {
                                        map = map;
                                    }
                                }
                                map = map;
                                string = sb2.toString();
                            } catch (Exception unused4) {
                                str = null;
                            }
                        }
                    } catch (Exception unused5) {
                    }
                    str = null;
                    string = str;
                } else {
                    str = null;
                    string = str;
                }
                try {
                    String strI = d.i(byteArray);
                    jSONObject.put("kind", this.f4452a);
                    jSONObject.put("plugin", str2);
                    jSONObject.put("function", jSONArray2);
                    jSONObject.put("md5", string);
                    jSONObject.put("sha1", strI);
                    jSONObject.put("size", length);
                    jSONObject.put("mtime", jLastModified);
                } catch (JSONException unused6) {
                }
            } catch (JSONException unused7) {
                map = map;
            }
            jSONArray.put(jSONObject);
            map = map;
            i10 = 0;
        }
        return jSONArray;
    }

    public final void b(String str, String str2) {
        HashMap map = this.f4453b;
        if (map.containsKey(str)) {
            if (((List) map.get(str)).contains(str2)) {
                return;
            }
            ((List) map.get(str)).add(str2);
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str2);
            map.put(str, arrayList);
        }
    }
}
