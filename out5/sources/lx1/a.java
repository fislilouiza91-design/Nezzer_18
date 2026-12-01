package lx1;

import com.braintreepayments.api.c3;
import com.taobao.orange.OConstant;
import java.io.File;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.cache.domain.AppConfigDo;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements Runnable {
    public final /* synthetic */ tx1.a a;
    public final /* synthetic */ long b;
    public final /* synthetic */ hx1.a c;

    public a(tx1.a aVar, long j, hx1.a aVar2) {
        this.a = aVar;
        this.b = j;
        this.c = aVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strOptString;
        synchronized (this.a.p) {
            try {
                if (this.b <= this.a.o) {
                    return;
                }
                byte[] bytedata = this.c.c.getBytedata();
                if (bytedata == null) {
                    return;
                }
                boolean zD = false;
                try {
                    strOptString = new JSONObject(new String(bytedata, OConstant.UTF_8)).optString("appConf");
                    try {
                        zD = c3.e(strOptString) ? gx1.b.c().d(strOptString, this.c.h) : false;
                        if (zD) {
                            this.a.o = this.b;
                            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                                StringBuilder sb = new StringBuilder(64);
                                sb.append("[updateAppConf]update AppConf succeed!appConfVersion=");
                                sb.append(this.b);
                                sb.append(", appConf=");
                                sb.append(strOptString);
                                TBSdkLog.g("mtopsdk.AppConfigDuplexFilter", this.c.h, sb.toString());
                            }
                        }
                    } catch (Exception e) {
                        e = e;
                        TBSdkLog.e("mtopsdk.AppConfigDuplexFilter", this.c.h, "[updateAppConf]parse and persist AppConf in data error", e);
                    }
                } catch (Exception e2) {
                    e = e2;
                    strOptString = null;
                }
                if (zD) {
                    try {
                        mtopsdk.common.util.c.i(new AppConfigDo(strOptString, this.b), new File(this.a.e.getExternalFilesDir(null).getAbsoluteFile() + "/mtop"), "appConf");
                        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                            TBSdkLog.g("mtopsdk.AppConfigDuplexFilter", this.c.h, "[updateAppConf] store appConf succeed. appConfVersion=" + this.b);
                        }
                    } catch (Exception e3) {
                        TBSdkLog.e("mtopsdk.AppConfigDuplexFilter", this.c.h, "[updateAppConf] store appConf error. appConfVersion=" + this.b, e3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
