package android.taobao.windvane.extra.jsbridge;

import android.net.Uri;
import android.taobao.windvane.extra.uc.WVUCWebView;
import android.taobao.windvane.extra.uc.preRender.PreRenderWebView;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.jsbridge.api.WVReporter;
import android.taobao.windvane.webview.WVWebView;
import android.taobao.windvane.webview.h;
import android.text.TextUtils;
import c1.n;
import com.alibaba.appmonitor.offline.TempEvent;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.Measure;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import java.util.Iterator;
import org.json.JSONObject;
import q0.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVReporterExtra extends WVReporter {
    private void commitAppMonitorStat(WVCallBackContext wVCallBackContext, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString(TempEvent.TAG_MODULE);
            String strOptString2 = jSONObject.optString("point");
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                DimensionSet dimensionSetCreate = DimensionSet.create();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("dimensions");
                if (jSONObjectOptJSONObject != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String strOptString3 = jSONObjectOptJSONObject.optString(next);
                        if (!strOptString3.isEmpty()) {
                            dimensionSetCreate.addDimension(next, strOptString3);
                        }
                    }
                }
                MeasureSet measureSetCreate = MeasureSet.create();
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("measures");
                if (jSONObjectOptJSONObject2 != null) {
                    Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        double dOptDouble = jSONObjectOptJSONObject2.optDouble(next2);
                        if (!Double.isNaN(dOptDouble)) {
                            measureSetCreate.addMeasure(new Measure(next2, Double.valueOf(dOptDouble)));
                        }
                    }
                }
                AppMonitor.register(strOptString, strOptString2, measureSetCreate, dimensionSetCreate);
                wVCallBackContext.success();
                return;
            }
            wVCallBackContext.error(new WVResult(WVResult.PARAM_ERR));
        } catch (Exception e10) {
            WVResult wVResult = new WVResult();
            wVResult.addData("msg", e10.getMessage());
            wVCallBackContext.error(wVResult);
        }
    }

    @Override // android.taobao.windvane.jsbridge.api.WVReporter, android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("reportPerformanceCheckResult".equals(str)) {
            reportPerformanceCheckResult(wVCallBackContext, str2);
            return true;
        }
        if ("reportPrerenderStatus".equals(str)) {
            reportPrerenderStatus(wVCallBackContext, str2);
            return true;
        }
        if (!"commitAppMonitorStat".equals(str)) {
            return super.execute(str, str2, wVCallBackContext);
        }
        commitAppMonitorStat(wVCallBackContext, str2);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005c  */
    public void reportPerformanceCheckResult(WVCallBackContext wVCallBackContext, String str) {
        String str2;
        try {
            JSONObject jSONObject = new JSONObject(str);
            long jOptLong = jSONObject.optLong("score", 0L);
            String strOptString = jSONObject.optString("version", CodeInputView.EMPTY_TEXT);
            String strOptString2 = jSONObject.optString("result", CodeInputView.EMPTY_TEXT);
            String strOptString3 = jSONObject.optString("detail", CodeInputView.EMPTY_TEXT);
            String url = this.mWebView.getUrl();
            String str3 = null;
            try {
                h hVar = this.mWebView;
                if (hVar instanceof WVWebView) {
                    str3 = ((WVWebView) hVar).bizCode;
                } else if (hVar instanceof WVUCWebView) {
                    str3 = ((WVUCWebView) hVar).bizCode;
                }
            } catch (Throwable unused) {
            }
            Uri uri = Uri.parse(url);
            if (uri == null || !uri.isHierarchical()) {
                str2 = str3;
            } else {
                String queryParameter = uri.getQueryParameter("wvBizCode");
                if (TextUtils.isEmpty(queryParameter)) {
                    str2 = str3;
                } else {
                    str2 = queryParameter;
                }
            }
            if (o.getPerformanceMonitor() != null) {
                o.getPerformanceMonitor().didPerformanceCheckResult(url, jOptLong, strOptString, str2, strOptString2);
            }
            if (n.e()) {
                String.format("WindVaneWebPerfCheck: %s|%d|%s", url, Long.valueOf(jOptLong), strOptString3);
            }
            wVCallBackContext.success();
        } catch (Exception e10) {
            WVResult wVResult = new WVResult();
            wVResult.addData("msg", e10.getMessage());
            wVCallBackContext.error(wVResult);
        }
    }

    public void reportPrerenderStatus(WVCallBackContext wVCallBackContext, String str) {
        try {
            boolean zOptBoolean = new JSONObject(str).optBoolean("success", true);
            try {
                h hVar = this.mWebView;
                if (hVar instanceof PreRenderWebView) {
                    ((PreRenderWebView) hVar).setPreRenderSuccess(zOptBoolean);
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            wVCallBackContext.success();
        } catch (Exception e10) {
            WVResult wVResult = new WVResult();
            wVResult.addData("msg", e10.getMessage());
            wVCallBackContext.error(wVResult);
        }
    }
}
