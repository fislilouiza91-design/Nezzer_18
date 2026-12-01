package dr1;

import android.os.AsyncTask;
import android.text.TextUtils;
import com.t.u.types.PatchType;
import java.io.ByteArrayOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m extends AsyncTask<Void, Void, Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f51570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f51571b;

    public m(i iVar, String str) {
        this.f51571b = iVar;
        this.f51570a = str;
    }

    @Override // android.os.AsyncTask
    public final Void doInBackground(Void[] voidArr) {
        HttpURLConnection httpURLConnection;
        String str = this.f51570a;
        if (str.contains("get_bundle_install_data")) {
            o oVar = (o) i.f51552j.get("testurl");
            if (oVar != null) {
                g gVarB = g.b();
                PatchType patchType = PatchType.TESTURL;
                l lVar = new l(this, oVar, oVar);
                String str2 = h.f51547a;
                gVarB.a(new d(patchType, lVar, "scan", false));
            }
            i iVar = this.f51571b;
            if (!iVar.e()) {
                iVar.f51557d.obtainMessage(2).sendToTarget();
                return null;
            }
        } else {
            if (str.startsWith("https:") || str.startsWith("http:")) {
                try {
                    httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                    try {
                        httpURLConnection.setConnectTimeout(5000);
                        httpURLConnection.connect();
                        if (httpURLConnection.getResponseCode() == 200) {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i12 = httpURLConnection.getInputStream().read(bArr);
                                if (-1 == i12) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr, 0, i12);
                            }
                            String str3 = new String(byteArrayOutputStream.toByteArray(), "UTF-8");
                            httpURLConnection.disconnect();
                            str = str3;
                        } else {
                            httpURLConnection.disconnect();
                            str = "";
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            th.printStackTrace();
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            str = null;
                        } catch (Throwable th3) {
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    httpURLConnection = null;
                }
            }
            String str4 = str;
            if (!TextUtils.isEmpty(str4)) {
                String str5 = h.f51547a;
                this.f51571b.a("scan", null, false, str4, new String[0]);
            }
        }
        return null;
    }
}
