package dr1;

import android.os.AsyncTask;
import android.text.TextUtils;
import com.alipay.mobile.common.rpc.RpcException;
import com.t.u.types.PatchType;
import java.io.ByteArrayOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m extends AsyncTask<Void, Void, Void> {
    public final /* synthetic */ String a;
    public final /* synthetic */ i b;

    public m(i iVar, String str) {
        this.b = iVar;
        this.a = str;
    }

    @Override // android.os.AsyncTask
    public final Void doInBackground(Void[] voidArr) {
        HttpURLConnection httpURLConnection;
        String str = this.a;
        if (str.contains("get_bundle_install_data")) {
            o oVar = (o) i.j.get("testurl");
            if (oVar != null) {
                g gVarB = g.b();
                PatchType patchType = PatchType.TESTURL;
                l lVar = new l(this, oVar, oVar);
                String str2 = h.a;
                gVarB.a(new d(patchType, lVar, "scan", false));
            }
            i iVar = this.b;
            if (!iVar.e()) {
                iVar.d.obtainMessage(2).sendToTarget();
                return null;
            }
        } else {
            if (str.startsWith("https:") || str.startsWith("http:")) {
                try {
                    httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                    try {
                        httpURLConnection.setConnectTimeout(RpcException.ErrorCode.SERVER_UNKNOWERROR);
                        httpURLConnection.connect();
                        if (httpURLConnection.getResponseCode() == 200) {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i = httpURLConnection.getInputStream().read(bArr);
                                if (-1 == i) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr, 0, i);
                            }
                            String str3 = new String(byteArrayOutputStream.toByteArray(), "UTF-8");
                            httpURLConnection.disconnect();
                            str = str3;
                        } else {
                            httpURLConnection.disconnect();
                            str = "";
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            th.printStackTrace();
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            str = null;
                        } catch (Throwable th2) {
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    httpURLConnection = null;
                }
            }
            String str4 = str;
            if (!TextUtils.isEmpty(str4)) {
                String str5 = h.a;
                this.b.a("scan", null, false, str4, new String[0]);
            }
        }
        return null;
    }
}
