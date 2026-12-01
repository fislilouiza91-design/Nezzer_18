package ou1;

import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HttpsURLConnection;
import org.android.agoo.message.MessageService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e extends ou1.a {
    public HttpURLConnection d;
    public boolean e;

    public class a implements Runnable {
        public final /* synthetic */ nu1.e a;
        public final /* synthetic */ int b;

        public a(nu1.e eVar, int i) {
            this.a = eVar;
            this.b = i;
        }

        /* JADX WARN: Code duplicated, block: B:187:0x02c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:195:0x02b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:199:0x011a A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:214:? A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:217:? A[SYNTHETIC] */
        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            Throwable th;
            OutputStream outputStream;
            int i;
            ByteArrayOutputStream byteArrayOutputStream;
            DataInputStream dataInputStream;
            e eVar = e.this;
            nu1.b bVarE = eVar.e();
            int i2 = eVar.c;
            try {
                e.f(eVar);
                nu1.e eVar2 = this.a;
                HashMap map = eVar2.a;
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        eVar.d.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                if (iu1.b.b(4)) {
                    StringBuilder sbA = androidx.recyclerview.widget.a.a(i2, " URL:");
                    sbA.append(eVar.d.getURL().toString());
                    sbA.append(" RequestHeaders:");
                    sbA.append(eVar.d.getRequestProperties());
                    iu1.b.a(4, "ShortLivedConnection", sbA.toString(), null);
                }
                try {
                    eVar.d.connect();
                    int i3 = this.b;
                    if (bVarE != null) {
                        bVarE.f(eVar, i3);
                    }
                    if (eVar2.b != null) {
                        try {
                            outputStream = eVar.d.getOutputStream();
                            try {
                                try {
                                    outputStream.write(eVar2.b, eVar2.c, eVar2.d);
                                    if (iu1.b.b(4)) {
                                        iu1.b.a(4, "ShortLivedConnection", i2 + " BODY:" + new String(eVar2.b), null);
                                    }
                                    try {
                                        outputStream.close();
                                    } catch (IOException e) {
                                        if (iu1.b.b(8)) {
                                            iu1.b.a(8, "ShortLivedConnection", e.toString(), null);
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    if (iu1.b.b(8)) {
                                        iu1.b.a(8, "ShortLivedConnection", i2 + " send data error.", e);
                                    }
                                    eVar.d.disconnect();
                                    pu1.a aVar = new pu1.a(MessageService.MSG_DB_COMPLETE, "5", "send data error", true);
                                    if (bVarE != null) {
                                        bVarE.a(eVar, aVar);
                                    }
                                    if (outputStream != null) {
                                        try {
                                            outputStream.close();
                                            return;
                                        } catch (IOException e3) {
                                            if (iu1.b.b(8)) {
                                                iu1.b.a(8, "ShortLivedConnection", e3.toString(), null);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    return;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                if (outputStream != null) {
                                    throw th;
                                }
                                try {
                                    outputStream.close();
                                    throw th;
                                } catch (IOException e4) {
                                    if (!iu1.b.b(8)) {
                                        throw th;
                                    }
                                    iu1.b.a(8, "ShortLivedConnection", e4.toString(), null);
                                    throw th;
                                }
                            }
                        } catch (Exception e5) {
                            e = e5;
                            outputStream = null;
                        } catch (Throwable th3) {
                            th = th3;
                            outputStream = null;
                            if (outputStream != null) {
                                throw th;
                            }
                            outputStream.close();
                            throw th;
                        }
                    }
                    if (bVarE != null) {
                        bVarE.d(eVar, i3);
                    }
                    HttpURLConnection httpURLConnection = eVar.d;
                    nu1.e eVar3 = new nu1.e();
                    try {
                        try {
                            int responseCode = httpURLConnection.getResponseCode();
                            String responseMessage = httpURLConnection.getResponseMessage();
                            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                            if (iu1.b.b(4)) {
                                i = 8;
                                iu1.b.a(4, "ShortLivedConnection", "code=" + responseCode + ",msg=" + responseMessage + ",headers=" + headerFields, null);
                            } else {
                                i = 8;
                            }
                            InputStream inputStream = httpURLConnection.getInputStream();
                            if (headerFields != null && !headerFields.isEmpty()) {
                                eVar3.a = new HashMap(headerFields.size());
                                for (Map.Entry<String, List<String>> entry2 : headerFields.entrySet()) {
                                    if (entry2.getKey() != null) {
                                        eVar3.a.put(entry2.getKey(), entry2.getValue().get(0));
                                    }
                                }
                            }
                            if (eVar3.a == null) {
                                eVar3.a = new HashMap();
                            }
                            eVar3.a.put("response_code", String.valueOf(responseCode));
                            eVar3.a.put("response_msg", responseMessage);
                            if (inputStream == null) {
                                if (bVarE != null) {
                                    bVarE.e(eVar, eVar3);
                                }
                                eVar.d.disconnect();
                                return;
                            }
                            try {
                                if ("gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"))) {
                                    inputStream = new GZIPInputStream(inputStream);
                                }
                                DataInputStream dataInputStream2 = new DataInputStream(inputStream);
                                try {
                                    byteArrayOutputStream = new ByteArrayOutputStream();
                                    try {
                                        byte[] bArr = new byte[1024];
                                        while (true) {
                                            int i4 = dataInputStream2.read(bArr);
                                            if (i4 == -1) {
                                                break;
                                            } else {
                                                byteArrayOutputStream.write(bArr, 0, i4);
                                            }
                                        }
                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                        eVar3.b = byteArray;
                                        eVar3.d = byteArray.length;
                                        if (iu1.b.b(2)) {
                                            iu1.b.a(2, "ShortLivedConnection", i2 + " response body:" + new String(eVar3.b), null);
                                        }
                                        try {
                                            dataInputStream2.close();
                                        } catch (IOException unused) {
                                        }
                                        try {
                                            byteArrayOutputStream.close();
                                        } catch (IOException unused2) {
                                        }
                                        if (bVarE != null) {
                                            bVarE.e(eVar, eVar3);
                                        }
                                        eVar.d.disconnect();
                                    } catch (Exception e6) {
                                        e = e6;
                                        dataInputStream = dataInputStream2;
                                        try {
                                            if (iu1.b.b(i)) {
                                                iu1.b.a(8, "ShortLivedConnection", i2 + " parseResponse, read Stream error", e);
                                            }
                                            pu1.a aVar2 = new pu1.a(MessageService.MSG_DB_COMPLETE, "6", "parseResponse read", true);
                                            if (bVarE != null) {
                                                bVarE.a(eVar, aVar2);
                                            }
                                            try {
                                                eVar.d.disconnect();
                                            } catch (Exception unused3) {
                                            }
                                            if (dataInputStream != null) {
                                                try {
                                                    dataInputStream.close();
                                                } catch (IOException unused4) {
                                                }
                                            }
                                            if (byteArrayOutputStream != null) {
                                                byteArrayOutputStream.close();
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            if (dataInputStream != null) {
                                                try {
                                                    dataInputStream.close();
                                                } catch (IOException unused5) {
                                                }
                                            }
                                            if (byteArrayOutputStream != null) {
                                                throw th;
                                            }
                                            try {
                                                byteArrayOutputStream.close();
                                                throw th;
                                            } catch (IOException unused6) {
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        dataInputStream = dataInputStream2;
                                        if (dataInputStream != null) {
                                            dataInputStream.close();
                                        }
                                        if (byteArrayOutputStream != null) {
                                            throw th;
                                        }
                                        byteArrayOutputStream.close();
                                        throw th;
                                    }
                                } catch (Exception e7) {
                                    e = e7;
                                    dataInputStream = dataInputStream2;
                                    byteArrayOutputStream = null;
                                } catch (Throwable th6) {
                                    th = th6;
                                    dataInputStream = dataInputStream2;
                                    byteArrayOutputStream = null;
                                }
                            } catch (Exception e8) {
                                e = e8;
                                byteArrayOutputStream = null;
                                dataInputStream = null;
                            } catch (Throwable th7) {
                                th = th7;
                                byteArrayOutputStream = null;
                                dataInputStream = null;
                            }
                        } catch (Exception e9) {
                            if (iu1.b.b(8)) {
                                StringBuilder sbA2 = androidx.recyclerview.widget.a.a(i2, " parseResponse:");
                                sbA2.append(e9.toString());
                                iu1.b.a(8, "ShortLivedConnection", sbA2.toString(), null);
                            }
                            pu1.a aVar3 = new pu1.a(MessageService.MSG_DB_COMPLETE, "6", "parseResponse getStream", true);
                            if (bVarE != null) {
                                bVarE.a(eVar, aVar3);
                            }
                            eVar.d.disconnect();
                        }
                    } catch (IOException | Exception unused7) {
                    }
                } catch (Exception e10) {
                    if (iu1.b.b(8)) {
                        iu1.b.a(8, "ShortLivedConnection", "connect error.", e10);
                    }
                    pu1.a aVar4 = new pu1.a(MessageService.MSG_DB_COMPLETE, MessageService.MSG_ACCS_READY_REPORT, "connect error", true);
                    if (bVarE != null) {
                        bVarE.a(eVar, aVar4);
                    }
                }
            } catch (Exception e11) {
                if (iu1.b.b(8)) {
                    iu1.b.a(8, "ShortLivedConnection", i2 + " open connection error, ", e11);
                }
                pu1.a aVar5 = new pu1.a(MessageService.MSG_DB_COMPLETE, MessageService.MSG_DB_NOTIFY_DISMISS, "open connection error", true);
                if (bVarE != null) {
                    bVarE.a(eVar, aVar5);
                }
            }
        }
    }

    public static void f(e eVar) throws Exception {
        if (eVar.d != null) {
            return;
        }
        h hVar = (h) eVar.a;
        URL url = new URL(hVar.d);
        if (eVar.e) {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            eVar.d = httpURLConnection;
            ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(new f(hVar.e));
        } else {
            TextUtils.isEmpty(null);
            eVar.d = (HttpURLConnection) url.openConnection();
        }
        eVar.d.setConnectTimeout(10000);
        eVar.d.setConnectTimeout(10000);
        eVar.d.setRequestMethod("POST");
        eVar.d.setDoOutput(true);
        eVar.d.setDoInput(true);
    }

    @Override // nu1.d
    public final void b() {
    }

    @Override // nu1.d
    public final boolean d() {
        return false;
    }

    @Override // nu1.d
    public final void b(nu1.e eVar, int i) {
        try {
            ru1.a.a().submit(new a(eVar, i));
        } catch (Throwable unused) {
        }
    }

    @Override // nu1.d
    public final void c() {
    }
}
