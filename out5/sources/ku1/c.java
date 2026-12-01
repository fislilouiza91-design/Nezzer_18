package ku1;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.lazada.msg.ui.component.translationpanel.i;
import com.taobao.orange.OConstant;
import hu1.j;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;
import ju1.e;
import ju1.h;
import org.json.JSONObject;
import ou1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c implements e {
    public g a;
    public final Pair<Boolean, Pair<String, Integer>> b;
    public final int c;
    public final h d;

    public c(iu1.c cVar, b bVar, String str, long j, long j2, boolean z) throws Exception {
        Pair<Boolean, Pair<String, Integer>> pair;
        String str2;
        StringBuilder sb;
        byte[] bArr;
        String string;
        int iHashCode = hashCode();
        this.c = iHashCode;
        iu1.c.b bVar2 = cVar.a;
        Pair<iu1.c.b.a, Integer> pairB = bVar2.b(bVar2.d.a());
        if (((iu1.c.b.a) pairB.first).c.size() == 0) {
            pair = null;
        } else {
            iu1.c.b.a aVar = (iu1.c.b.a) pairB.first;
            if (aVar.d >= aVar.c.size()) {
                ((iu1.c.b.a) pairB.first).d = 0;
            }
            iu1.c.b.a aVar2 = (iu1.c.b.a) pairB.first;
            pair = (Pair) aVar2.c.get(aVar2.d);
        }
        this.b = pair;
        if (pair == null) {
            throw new RuntimeException("currentUploadTarget is null");
        }
        iu1.c.b bVar3 = cVar.a;
        String str3 = (String) bVar3.a().first;
        long j3 = ((iu1.c.b.a) bVar3.b(bVar3.d.a()).first).f;
        if (z) {
            j jVar = cVar.b;
            String str4 = jVar.a().b;
            String utdid = jVar.getUtdid();
            String appVersion = jVar.getAppVersion();
            String strValueOf = String.valueOf((System.currentTimeMillis() / 1000) + j3);
            HashMap mapA = android.taobao.windvane.jsbridge.c.a("host", "arup.alibaba.com", "content-type", "application/offset+octet-stream");
            mapA.put("x-arup-version", "2.1");
            mapA.put("x-arup-device-id", utdid);
            mapA.put("x-arup-appkey", str4);
            mapA.put("x-arup-appversion", appVersion);
            mapA.put("x-arup-file-count", Integer.toString(1));
            String userId = jVar.getUserId();
            if (!TextUtils.isEmpty(userId)) {
                mapA.put("x-arup-userinfo", userId);
            }
            mapA.put("x-arup-timestamp", strValueOf);
            if ("patch".equals(str)) {
                StringBuilder sb2 = new StringBuilder(36);
                mapA.put("x-arup-req-offset", com.aliexpress.framework.pojo.b.c(sb2, bVar.d, "=", j));
                sb2.setLength(0);
                sb2.append(bVar.d);
                sb2.append("=");
                sb2.append(String.valueOf(bVar.f));
                mapA.put("x-arup-req-offset-file-length", sb2.toString());
            }
            StringBuilder sb3 = new StringBuilder(128);
            i.b(sb3, bVar.e, "&", str3, "&");
            i.b(sb3, str4, "&", appVersion, "&");
            sb3.append(utdid);
            sb3.append("&");
            sb3.append(strValueOf);
            String strSignature = jVar.signature(sb3.toString());
            if (TextUtils.isEmpty(strSignature)) {
                if (iu1.b.b(16)) {
                    iu1.b.a(16, "FileUploadActionRequest", iHashCode + " compute upload sign failed.", null);
                }
                throw new Exception("compute api sign failed.");
            }
            mapA.put("x-arup-sign", strSignature);
            sb = new StringBuilder(128);
            sb.append(str);
            sb.append(" /f/");
            i.b(sb, bVar.e, "/", str3, " HTTP/1.1\r\n");
            for (Map.Entry entry : mapA.entrySet()) {
                sb.append((String) entry.getKey());
                sb.append(":");
                sb.append(mu1.b.c((String) entry.getValue()));
                sb.append("\r\n");
            }
            str2 = "\r\n";
            sb.append(str2);
        } else {
            iHashCode = iHashCode;
            str2 = "\r\n";
            sb = null;
        }
        if (j < bVar.f) {
            sb = sb == null ? new StringBuilder(128) : sb;
            sb.append("--");
            sb.append(bVar.d);
            sb.append("--\r\n");
            Map<String, String> map = bVar.h;
            if (map != null && map.size() > 0) {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry<String, String> entry2 : bVar.h.entrySet()) {
                    String key = entry2.getKey();
                    if (!TextUtils.isEmpty(key)) {
                        jSONObject.put(key, entry2.getValue());
                    }
                }
                sb.append("x-arup-meta:");
                sb.append(mu1.b.c(jSONObject.toString()));
                sb.append(str2);
            }
            sb.append("x-arup-file-md5:");
            sb.append(mu1.b.c(bVar.g));
            sb.append("\r\nx-arup-file-name:");
            sb.append(mu1.b.c(bVar.c));
            sb.append("\r\nx-arup-range:");
            sb.append(j);
            sb.append(",");
            sb.append(j2);
            sb.append("\r\nx-arup-file-length:");
            sb.append(String.valueOf(bVar.f));
            sb.append("\r\n\r\n");
        }
        if (sb == null) {
            string = null;
            bArr = null;
        } else {
            if (iu1.b.b(2)) {
                String string2 = sb.toString();
                String string3 = "";
                int i = 0;
                while (true) {
                    int iIndexOf = string2.indexOf(str2, i);
                    if (iIndexOf == -1) {
                        break;
                    }
                    StringBuilder sbA = m0.b.a(string3);
                    sbA.append(string2.substring(i, iIndexOf));
                    sbA.append("\n");
                    string3 = sbA.toString();
                    i = iIndexOf + 2;
                }
                bArr = null;
                iu1.b.a(2, "FileUploadActionRequest", iHashCode + " create upload header:" + string3, null);
            } else {
                bArr = null;
            }
            string = sb.toString();
        }
        this.d = new h(bVar.b, bVar.j, j, j2, null, string.getBytes("UTF-8"), j < bVar.f ? "\r\n\r\n".getBytes() : bArr, bVar.k);
    }

    @Override // ju1.e
    public final h b() {
        return this.d;
    }

    @Override // ju1.e
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final g a() {
        g gVar = this.a;
        if (gVar != null) {
            return gVar;
        }
        Pair<Boolean, Pair<String, Integer>> pair = this.b;
        Pair pair2 = (Pair) pair.second;
        g gVar2 = new g((String) pair2.first, ((Integer) pair2.second).intValue(), ((Boolean) pair.first).booleanValue());
        this.a = gVar2;
        return gVar2;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:152:0x0014 A[SYNTHETIC] */
    @Override // ju1.e
    @NonNull
    public final Pair a(HashMap map, byte[] bArr, int i, int i2) {
        int i3;
        int iAvailable;
        lu1.a aVar;
        int i4 = this.c;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr, i, i2);
        loop0: while (true) {
            int i5 = 0;
            while (true) {
                i3 = 1;
                iAvailable = -1;
                try {
                    try {
                        int i6 = byteArrayInputStream.read();
                        if (i6 == -1) {
                            break loop0;
                        }
                        if (i6 == 13) {
                            if (i5 == 0 || i5 == 2) {
                                i5++;
                            } else if (i5 != 0) {
                                break;
                            }
                        } else if (i6 == 10 && (i5 == 1 || i5 == 3)) {
                            i5++;
                            if (i5 == 4) {
                                iAvailable = i2 - byteArrayInputStream.available();
                                break loop0;
                            }
                        } else if (i5 != 0) {
                            break;
                        }
                    } catch (Exception e) {
                        if (iu1.b.b(16)) {
                            iu1.b.a(16, "FileUploadActionRequest", i4 + " divide, exception", e);
                        }
                        try {
                            byteArrayInputStream.close();
                        } catch (IOException e2) {
                            if (iu1.b.b(8)) {
                                iu1.b.a(8, "FileUploadActionRequest", i4 + " divide", e2);
                            }
                        }
                        iAvailable = -1;
                    }
                } catch (Throwable th) {
                    try {
                        byteArrayInputStream.close();
                        throw th;
                    } catch (IOException e3) {
                        if (!iu1.b.b(8)) {
                            throw th;
                        }
                        iu1.b.a(8, "FileUploadActionRequest", i4 + " divide", e3);
                        throw th;
                    }
                }
            }
        }
        try {
            byteArrayInputStream.close();
        } catch (IOException e4) {
            if (iu1.b.b(8)) {
                iu1.b.a(8, "FileUploadActionRequest", i4 + " divide", e4);
            }
        }
        lu1.a aVar2 = null;
        if (iAvailable <= -1) {
            return new Pair(null, 0);
        }
        HashMap map2 = map == null ? new HashMap() : map;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, i, iAvailable)));
        map2.put("divided_length", Integer.toString(iAvailable));
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        try {
                            break;
                        } catch (IOException unused) {
                        }
                    } else if (!TextUtils.isEmpty(line)) {
                        int length = line.length();
                        int iIndexOf = line.indexOf(":");
                        if (iIndexOf > i3) {
                            String strSubstring = line.substring(0, iIndexOf);
                            if (iIndexOf < length) {
                                String strSubstring2 = line.substring(iIndexOf + 1, length);
                                if (!TextUtils.isEmpty(strSubstring2)) {
                                    try {
                                        strSubstring2 = URLDecoder.decode(strSubstring2, OConstant.UTF_8);
                                    } catch (UnsupportedEncodingException unused2) {
                                    }
                                }
                                map2.put(strSubstring.trim(), strSubstring2);
                            }
                        } else {
                            int iIndexOf2 = line.indexOf(" ");
                            if (iIndexOf2 > i3) {
                                String strSubstring3 = line.substring(0, iIndexOf2);
                                if (iIndexOf2 < length) {
                                    String strSubstring4 = line.substring(iIndexOf2 + 1, length);
                                    map2.put("response_code", strSubstring3);
                                    map2.put("response_msg", strSubstring4);
                                }
                            }
                            i3 = 1;
                        }
                    }
                } catch (Throwable th2) {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused3) {
                    }
                    throw th2;
                }
            } catch (IOException e5) {
                if (iu1.b.b(16)) {
                    iu1.b.a(16, "FileUploadActionRequest", i4 + " decode response header failed", e5);
                }
                try {
                    bufferedReader.close();
                } catch (IOException unused4) {
                }
            }
        }
        bufferedReader.close();
        if (map2.get("x-arup-process") != null) {
            aVar = new lu1.a(2, map2);
        } else if (map2.get("x-arup-offset") != null) {
            aVar = new lu1.a(3, map2);
        } else if (map2.get("x-arup-file-status") != null) {
            aVar = new lu1.a(4, map2);
        } else {
            if (map2.get("x-arup-error-code") == null) {
                if (map2.get("x-arup-session-status") != null) {
                    aVar = new lu1.a(6, map2);
                }
                if (aVar2 == null) {
                    iAvailable = -1;
                }
                return new Pair(aVar2, Integer.valueOf(iAvailable));
            }
            aVar = new lu1.a(5, map2);
        }
        map2.put("divided_length", Integer.toString(iAvailable));
        if (iu1.b.b(4)) {
            StringBuilder sbA = androidx.recyclerview.widget.a.a(i4, " decode actionResponse header:");
            sbA.append(map2.toString());
            iu1.b.a(4, "FileUploadActionRequest", sbA.toString(), null);
        }
        aVar2 = aVar;
        if (aVar2 == null) {
            iAvailable = -1;
        }
        return new Pair(aVar2, Integer.valueOf(iAvailable));
    }
}
