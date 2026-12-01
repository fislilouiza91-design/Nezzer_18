package i;

import com.ahe.android.hybridengine.widget.AHERecyclerLayout;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alipay.alipaysecuritysdk.apdid.rpc.model.report.ReportRequest;
import com.alipay.alipaysecuritysdk.apdid.rpc.model.report.ReportResult;
import com.alipay.alipaysecuritysdk.apdid.rpc.service.DeviceDataReportService;
import d.d;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DeviceDataReportService f13842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ReportResult f13843b;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ReportRequest f13844a;

        public a(ReportRequest reportRequest) {
            this.f13844a = reportRequest;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar = b.this;
            try {
                bVar.f13843b = bVar.f13842a.reportStaticData(this.f13844a);
            } catch (Throwable th2) {
                bVar.f13843b = new ReportResult();
                ReportResult reportResult = bVar.f13843b;
                reportResult.success = false;
                reportResult.resultCode = i.a.a(th2, new StringBuilder("update static data error:"));
                o.a.a("rpc_request", AHERecyclerLayout.LOAD_MORE_FAIL_STRING, th2.getMessage());
                o.b.e("SEC_SDK-apdid", th2);
            }
        }
    }

    public final j.b a(j.a aVar) {
        if (aVar == null) {
            throw new Exception("input apdid request is null");
        }
        ReportRequest reportRequest = new ReportRequest();
        reportRequest.version = aVar.f14069h;
        String str = aVar.f14062a;
        String str2 = CodeInputView.EMPTY_TEXT;
        if (str == null) {
            str = CodeInputView.EMPTY_TEXT;
        }
        reportRequest.os = str;
        String str3 = aVar.f14063b;
        if (str3 == null) {
            str3 = CodeInputView.EMPTY_TEXT;
        }
        reportRequest.apdid = str3;
        reportRequest.pubApdid = null;
        reportRequest.priApdid = aVar.f14067f;
        String str4 = aVar.f14064c;
        if (str4 == null) {
            str4 = CodeInputView.EMPTY_TEXT;
        }
        reportRequest.token = str4;
        String str5 = aVar.f14065d;
        if (str5 == null) {
            str5 = CodeInputView.EMPTY_TEXT;
        }
        reportRequest.umidToken = str5;
        reportRequest.lastTime = aVar.f14068g;
        Map map = aVar.f14070i;
        if (map == null) {
            map = new HashMap();
        }
        reportRequest.dataMap = map;
        reportRequest.bizData = aVar.f14071j;
        reportRequest.dynamicKey = aVar.f14066e;
        if (this.f13842a != null) {
            q.a.a().f15355b.execute(new a(reportRequest));
            for (int i10 = 600000; this.f13843b == null && i10 >= 0; i10 -= 50) {
                Thread.sleep(50L);
            }
        }
        ReportResult reportResult = this.f13843b;
        j.b bVar = new j.b();
        bVar.f14072a = false;
        bVar.f14073b = CodeInputView.EMPTY_TEXT;
        if (reportResult == null) {
            o.b.c("SEC_SDK-apdid", "convert ReportResult failed, result isn null");
            return null;
        }
        bVar.f14072a = reportResult.success;
        bVar.f14073b = reportResult.resultCode;
        String str6 = reportResult.apdid;
        if (str6 == null) {
            str6 = CodeInputView.EMPTY_TEXT;
        }
        bVar.f14074c = str6;
        String str7 = reportResult.token;
        if (str7 == null) {
            str7 = CodeInputView.EMPTY_TEXT;
        }
        bVar.f14075d = str7;
        String str8 = reportResult.currentTime;
        if (str8 == null) {
            str8 = CodeInputView.EMPTY_TEXT;
        }
        bVar.f14076e = str8;
        String str9 = reportResult.bugTrackSwitch;
        if (!d.A(str9) || str9.length() < 1) {
            bVar.f14077f = SplashScreen.track.spmD;
        } else {
            bVar.f14077f = CodeInputView.EMPTY_TEXT + str9.charAt(0);
        }
        String str10 = reportResult.dynamicKey;
        if (str10 != null) {
            str2 = str10;
        }
        bVar.f14078g = str2;
        bVar.f14079h = reportResult.resultData;
        return bVar;
    }
}
