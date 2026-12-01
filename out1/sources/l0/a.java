package l0;

import android.taobao.windvane.connect.HttpConnector;
import android.taobao.windvane.connect.d;
import android.taobao.windvane.connect.e;
import android.taobao.windvane.extra.jsbridge.c;
import android.text.TextUtils;
import c1.l;
import c1.n;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHECanIUseDataParser;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.google.android.gms.internal.fido.d0;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.UUID;
import java.util.zip.GZIPInputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f14486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f14487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f14488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f14489d;

    /* JADX WARN: Code duplicated, block: B:111:0x025e A[PHI: r12
      0x025e: PHI (r12v6 java.net.HttpURLConnection) = (r12v5 java.net.HttpURLConnection), (r12v7 java.net.HttpURLConnection) binds: [B:110:0x025c, B:122:0x027a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:126:0x0283  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v7 */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Throwable th2;
        ?? r6;
        DataInputStream dataInputStream;
        HttpURLConnection httpURLConnection;
        byte[] bArr;
        String str;
        JSONObject jSONObject;
        byte[] bArr2;
        String str2;
        JSONObject jSONObject2;
        String str3 = "wv-a-8.5.0-" + l.b(y.a.f16949n);
        HttpConnector httpConnector = new HttpConnector();
        z.a aVar = new z.a();
        aVar.a(AHECanIUseDataParser.AHE_API_TYPE, "com.taobao.mtop.getUploadFileToken");
        aVar.a("v", "2.0");
        if (str3 != null) {
            aVar.f17360b.put("uniqueKey", str3);
        }
        e eVarC = httpConnector.c(new d(d0.c(aVar)), null);
        ?? r12 = 200;
        if ((eVarC.f277a == 200) && (bArr2 = eVarC.f279c) != null) {
            try {
                str2 = new String(bArr2, "utf-8");
                try {
                    if (n.e()) {
                        "get upload token success, content=".concat(str2);
                        n.a();
                    }
                } catch (UnsupportedEncodingException e10) {
                    e = e10;
                    e.printStackTrace();
                }
            } catch (UnsupportedEncodingException e11) {
                e = e11;
                str2 = null;
            }
            z.b bVar = new z.b();
            bVar.a(str2);
            if (bVar.f17362a && (jSONObject2 = bVar.f17363b) != null) {
                this.f14486a = jSONObject2.optString("accessToken");
                jSONObject2.optInt("tryNum");
            }
        }
        if (TextUtils.isEmpty(this.f14486a)) {
            if (n.e()) {
                n.a();
            }
            c cVar = this.f14489d;
            if (cVar != null) {
                cVar.onError(2, "TOKEN_IS_INVALID");
                return;
            }
            return;
        }
        c cVar2 = this.f14489d;
        if (cVar2 != null) {
            cVar2.onStart();
        }
        String str4 = this.f14486a;
        z.a aVar2 = new z.a();
        aVar2.a(AHECanIUseDataParser.AHE_API_TYPE, "com.taobao.mtop.uploadFile");
        aVar2.a("v", "2.0");
        if (str3 != null) {
            aVar2.f17360b.put("uniqueKey", str3);
        }
        if (str4 != null) {
            aVar2.f17360b.put("accessToken", str4);
        }
        String strC = d0.c(aVar2);
        String str5 = this.f14487b;
        e eVar = new e();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                File file = new File(str5);
                URL url = new URL(strC);
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) url.openConnection();
                try {
                    httpURLConnection2.setReadTimeout(60000);
                    httpURLConnection2.setConnectTimeout(60000);
                    httpURLConnection2.setDoInput(true);
                    httpURLConnection2.setDoOutput(true);
                    httpURLConnection2.setUseCaches(false);
                    httpURLConnection2.setRequestMethod("POST");
                    httpURLConnection2.setRequestProperty("Connection", "keep-alive");
                    httpURLConnection2.setRequestProperty("Host", url.getHost());
                    String string = UUID.randomUUID().toString();
                    httpURLConnection2.setRequestProperty("Content-Type", "multipart/form-data;boundary=" + string);
                    DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection2.getOutputStream());
                    dataOutputStream.writeBytes("--" + string + "\r\n");
                    if (this.f14488c == null) {
                        this.f14488c = CodeInputView.EMPTY_TEXT;
                    }
                    dataOutputStream.writeBytes("Content-Disposition:form-data;name=\"file\";filename=\"" + file.getName() + "." + this.f14488c + "\"\r\n");
                    dataOutputStream.writeBytes("Content-Transfer-Encoding:binary\r\n\r\n");
                    FileInputStream fileInputStream = new FileInputStream(file);
                    byte[] bArr3 = new byte[4096];
                    while (true) {
                        int i10 = fileInputStream.read(bArr3);
                        if (i10 == -1) {
                            break;
                        } else {
                            dataOutputStream.write(bArr3, 0, i10);
                        }
                    }
                    fileInputStream.close();
                    dataOutputStream.writeBytes("\r\n");
                    dataOutputStream.writeBytes("--" + string + "--\r\n");
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    int responseCode = httpURLConnection2.getResponseCode();
                    eVar.f277a = responseCode;
                    if (responseCode == 200) {
                        String contentEncoding = httpURLConnection2.getContentEncoding();
                        dataInputStream = (contentEncoding == null || !"gzip".equals(contentEncoding)) ? new DataInputStream(httpURLConnection2.getInputStream()) : new DataInputStream(new GZIPInputStream(httpURLConnection2.getInputStream()));
                        try {
                            byte[] bArr4 = new byte[2048];
                            while (true) {
                                int i11 = dataInputStream.read(bArr4);
                                if (i11 == -1) {
                                    break;
                                } else {
                                    byteArrayOutputStream.write(bArr4, 0, i11);
                                }
                            }
                            eVar.f279c = byteArrayOutputStream.toByteArray();
                        } catch (IOException e12) {
                            e = e12;
                            httpURLConnection = httpURLConnection2;
                            e.getMessage();
                            n.g();
                            if (dataInputStream != null) {
                                try {
                                    dataInputStream.close();
                                } catch (IOException e13) {
                                    e13.printStackTrace();
                                }
                            }
                            try {
                                byteArrayOutputStream.close();
                            } catch (Exception e14) {
                                e14.printStackTrace();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            if (n.e()) {
                                n.a();
                            }
                            eVar = new e();
                        } catch (Exception e15) {
                            e = e15;
                            httpURLConnection = httpURLConnection2;
                            e.getMessage();
                            n.g();
                            if (dataInputStream != null) {
                                try {
                                    dataInputStream.close();
                                } catch (IOException e16) {
                                    e16.printStackTrace();
                                }
                            }
                            try {
                                byteArrayOutputStream.close();
                            } catch (Exception e17) {
                                e17.printStackTrace();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            if (n.e()) {
                                n.a();
                            }
                            eVar = new e();
                        }
                    } else {
                        dataInputStream = null;
                    }
                    if (dataInputStream != null) {
                        try {
                            dataInputStream.close();
                        } catch (IOException e18) {
                            e18.printStackTrace();
                        }
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (Exception e19) {
                        e19.printStackTrace();
                    }
                    httpURLConnection2.disconnect();
                } catch (IOException e20) {
                    e = e20;
                    dataInputStream = null;
                    httpURLConnection = httpURLConnection2;
                } catch (Exception e21) {
                    e = e21;
                    dataInputStream = null;
                    httpURLConnection = httpURLConnection2;
                } catch (Throwable th3) {
                    th2 = th3;
                    r6 = 0;
                    r12 = httpURLConnection2;
                    if (r6 != 0) {
                        try {
                            r6.close();
                        } catch (IOException e22) {
                            e22.printStackTrace();
                        }
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (Exception e23) {
                        e23.printStackTrace();
                    }
                    if (r12 == 0) {
                        throw th2;
                    }
                    r12.disconnect();
                    throw th2;
                }
            } catch (Throwable th4) {
                r6 = str5;
                th2 = th4;
            }
        } catch (IOException e24) {
            e = e24;
            dataInputStream = null;
            httpURLConnection = null;
        } catch (Exception e25) {
            e = e25;
            dataInputStream = null;
            httpURLConnection = null;
        } catch (Throwable th5) {
            th2 = th5;
            r6 = 0;
            r12 = 0;
        }
        if (eVar.f277a == 200 && (bArr = eVar.f279c) != null) {
            try {
                str = new String(bArr, "utf-8");
                try {
                    if (n.e()) {
                        n.a();
                    }
                } catch (UnsupportedEncodingException e26) {
                    e = e26;
                    e.printStackTrace();
                }
            } catch (UnsupportedEncodingException e27) {
                e = e27;
                str = null;
            }
            z.b bVar2 = new z.b();
            bVar2.a(str);
            if (bVar2.f17362a && (jSONObject = bVar2.f17363b) != null) {
                try {
                    if (jSONObject.getBoolean(AHEScrollableLayout.MSG_PROPERTY_status)) {
                        JSONObject jSONObject3 = jSONObject.getJSONObject("uploadInfo");
                        b bVar3 = new b();
                        jSONObject3.getString("accessToken");
                        jSONObject3.getInt("blockNum");
                        jSONObject3.getString("fileExt");
                        jSONObject3.getString("fileName");
                        jSONObject3.getLong("fileSize");
                        bVar3.f14490a = jSONObject3.getString("resourceUri");
                        bVar3.f14491b = jSONObject3.getString("tfsKey");
                        jSONObject3.getInt("tryNum");
                        jSONObject3.getLong("validTime");
                        jSONObject3.getBoolean("finish");
                        c cVar3 = this.f14489d;
                        if (cVar3 != null) {
                            cVar3.onFinish(bVar3, 0);
                            return;
                        }
                        return;
                    }
                } catch (JSONException e28) {
                    e28.printStackTrace();
                }
            }
        }
        c cVar4 = this.f14489d;
        if (cVar4 != null) {
            cVar4.onError(1, "FAIL");
        }
        this.f14489d = null;
    }
}
