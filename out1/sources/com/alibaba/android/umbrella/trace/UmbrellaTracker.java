package com.alibaba.android.umbrella.trace;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.Keep;
import aq0.a0;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.taobao.orange.OrangeConfig;
import di.c;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public class UmbrellaTracker {
    public static final String ERROR_BUSINESS_TYPE = "UMBRELLA_ERROR";
    public static final String PURCHASE_MODULE = "Page_Trade_Govern";
    public static final String PURCHASE_POINT_POST = "_Service";
    public static final String PURCHASE_POINT_PRE = "Monitor_";
    private static final di.a sUniformError = new di.a();
    private static HashMap<String, Integer> identifyMap = new HashMap<>();
    private static int currIndex = 1;
    private static Handler sHandler = new a(Looper.getMainLooper());

    public static class a extends Handler {
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            String str;
            String str2;
            super.handleMessage(message);
            Object obj = message.obj;
            if (obj instanceof UmbrellaInfo) {
                UmbrellaInfo umbrellaInfo = (UmbrellaInfo) obj;
                Map<String, String> map = umbrellaInfo.args;
                if (map != null) {
                    str = map.get("errorCode");
                    str2 = umbrellaInfo.args.get(AHESnapshotModel.KEY_ERROR_MSG);
                } else {
                    str = CodeInputView.EMPTY_TEXT;
                    str2 = CodeInputView.EMPTY_TEXT;
                }
                UmbrellaTracker.commitFailureStability(umbrellaInfo, str, str2);
            }
        }
    }

    public static void commitFailureStability(UmbrellaInfo umbrellaInfo, String str, String str2) {
        if (c.f12957e || TextUtils.isEmpty(str) || str.equals("FAIL_SYS_TRAFFIC_LIMIT") || str.equals("ANDROID_SYS_API_41X_ANTI_ATTACK") || str.equals("FAIL_SYS_USER_VALIDATE") || str.equals("FAIL_LOCAL_ERROR_FANG_XUE_FENG") || TextUtils.isEmpty(str) || umbrellaInfo == null || TextUtils.isEmpty(umbrellaInfo.mainBizName) || TextUtils.isEmpty(str)) {
            return;
        }
        String str3 = umbrellaInfo.mainBizName + '_' + str;
        double dDoubleValue = 1.0d;
        if (!TextUtils.isEmpty(str3)) {
            HashMap<String, Double> map = c.f12954b;
            Double d10 = map.get(str3);
            if (d10 != null) {
                dDoubleValue = d10.doubleValue();
            } else {
                try {
                    double d11 = Double.parseDouble(OrangeConfig.getInstance().getConfig("umbrella_trace", str3, String.valueOf(1.0d)));
                    map.put(str3, Double.valueOf(d11));
                    dDoubleValue = d11;
                } catch (NumberFormatException unused) {
                    map.put(str3, Double.valueOf(1.0d));
                }
            }
        }
        if (dDoubleValue > Math.random()) {
            AppMonitor.Alarm.commitFail(PURCHASE_MODULE, a0.b(new StringBuilder(PURCHASE_POINT_PRE), umbrellaInfo.mainBizName, PURCHASE_POINT_POST), umbrellaInfo.toJsonString(), str, str2);
            sUniformError.getClass();
            ei.a<List<String>> aVar = c.f12960h;
            List listAsList = aVar.f13206b;
            if (listAsList == null) {
                String str4 = aVar.f13205a;
                if (TextUtils.isEmpty(str4)) {
                    listAsList = Collections.EMPTY_LIST;
                } else {
                    String[] strArrSplit = str4.split(",");
                    listAsList = strArrSplit.length == 0 ? Collections.EMPTY_LIST : Arrays.asList(strArrSplit);
                }
                aVar.f13206b = listAsList;
            }
            List list = listAsList;
            if (list == null || list.isEmpty() || !list.contains(umbrellaInfo.mainBizName)) {
                return;
            }
            if (!di.a.f12950a) {
                di.a.f12950a = true;
                DimensionSet dimensionSetCreate = DimensionSet.create();
                String[] strArr = di.a.f12951b;
                for (int i10 = 0; i10 < 12; i10++) {
                    dimensionSetCreate.addDimension(strArr[i10]);
                }
                MeasureSet measureSetCreate = MeasureSet.create();
                measureSetCreate.addMeasure(di.a.f12952c[0]);
                AppMonitor.register("TBErrorView", "show_error", measureSetCreate, dimensionSetCreate);
            }
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            di.a.a(dimensionValueSetCreate, "pageName", umbrellaInfo.args, umbrellaInfo.invokePage);
            di.a.a(dimensionValueSetCreate, "pageURL", umbrellaInfo.args, umbrellaInfo.invokePageUrl);
            di.a.a(dimensionValueSetCreate, "title", umbrellaInfo.args, new String[0]);
            di.a.a(dimensionValueSetCreate, "subtitle", umbrellaInfo.args, new String[0]);
            di.a.a(dimensionValueSetCreate, "code", umbrellaInfo.args, str);
            di.a.a(dimensionValueSetCreate, "mappingCode", umbrellaInfo.args, new String[0]);
            di.a.a(dimensionValueSetCreate, "responseCode", umbrellaInfo.args, new String[0]);
            di.a.a(dimensionValueSetCreate, "apiName", umbrellaInfo.args, new String[0]);
            di.a.a(dimensionValueSetCreate, "errorType", umbrellaInfo.args, new String[0]);
            di.a.a(dimensionValueSetCreate, AHESnapshotModel.KEY_ERROR_MSG, umbrellaInfo.args, str2);
            di.a.a(dimensionValueSetCreate, "traceId", umbrellaInfo.args, new String[0]);
            di.a.a(dimensionValueSetCreate, "bizInfo", umbrellaInfo.args, umbrellaInfo.mainBizName);
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("value", 0.0d);
            AppMonitor.Stat.commit("TBErrorView", "show_error", dimensionValueSetCreate, measureValueSetCreate);
        }
    }

    public static void commitSuccessStability(UmbrellaInfo umbrellaInfo) {
        if (c.f12956d || umbrellaInfo == null || TextUtils.isEmpty(umbrellaInfo.mainBizName) || TextUtils.isEmpty(umbrellaInfo.mainBizName) || TextUtils.isEmpty(umbrellaInfo.tagId)) {
            return;
        }
        String str = umbrellaInfo.mainBizName + '_' + umbrellaInfo.tagId;
        double dDoubleValue = 5.0E-5d;
        if (!TextUtils.isEmpty(str)) {
            HashMap<String, Double> map = c.f12953a;
            Double d10 = map.get(str);
            if (d10 != null) {
                dDoubleValue = d10.doubleValue();
            } else {
                try {
                    double d11 = Double.parseDouble(OrangeConfig.getInstance().getConfig("umbrella_trace", str, String.valueOf(5.0E-5d)));
                    map.put(str, Double.valueOf(d11));
                    dDoubleValue = d11;
                } catch (NumberFormatException unused) {
                    map.put(str, Double.valueOf(5.0E-5d));
                }
            }
        }
        if (dDoubleValue > Math.random()) {
            AppMonitor.Alarm.commitSuccess(PURCHASE_MODULE, a0.b(new StringBuilder(PURCHASE_POINT_PRE), umbrellaInfo.mainBizName, PURCHASE_POINT_POST), umbrellaInfo.toJsonString());
        }
    }

    private static String getIdentify(String str, String str2, String str3) {
        if (str == null) {
            str = CodeInputView.EMPTY_TEXT;
        }
        if (str2 == null) {
            str2 = CodeInputView.EMPTY_TEXT;
        }
        if (str3 == null) {
            str3 = CodeInputView.EMPTY_TEXT;
        }
        return str + "_" + str2 + "_" + str3;
    }

    private static int getMessageIndex(String str) {
        Integer numValueOf = identifyMap.get(str);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(currIndex);
            identifyMap.put(str, Integer.valueOf(currIndex));
            currIndex++;
        }
        return numValueOf.intValue();
    }

    public static void traceProcessBegin(String str, String str2, String str3, String str4, String str5, Map<String, String> map, String str6, String str7, long j10) {
        if (c.f12957e) {
            return;
        }
        int messageIndex = getMessageIndex(getIdentify(str, str2, str3));
        HashMap mapA = android.taobao.windvane.jsbridge.c.a("errorCode", str6, AHESnapshotModel.KEY_ERROR_MSG, str7);
        HashMap map2 = new HashMap();
        map2.putAll(mapA);
        if (map != null) {
            map2.putAll(map);
        }
        Message messageObtainMessage = sHandler.obtainMessage(messageIndex);
        UmbrellaInfo umbrellaInfo = new UmbrellaInfo();
        umbrellaInfo.tagId = str2;
        umbrellaInfo.tagVersion = str3;
        umbrellaInfo.mainBizName = str4;
        umbrellaInfo.childBizName = str5;
        umbrellaInfo.featureType = str;
        umbrellaInfo.samplingRate = null;
        umbrellaInfo.invokePage = null;
        umbrellaInfo.invokePageUrl = null;
        umbrellaInfo.args = map2;
        messageObtainMessage.obj = umbrellaInfo;
        sHandler.removeMessages(messageIndex);
        sHandler.sendMessageDelayed(messageObtainMessage, j10);
    }

    public static void traceProcessEnd(String str, String str2, String str3) {
        if (c.f12957e) {
            return;
        }
        sHandler.removeMessages(getMessageIndex(getIdentify(str, str2, str3)));
    }

    public static void commitSuccessStability(String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        HashMap map2;
        if (c.f12956d) {
            return;
        }
        if (map == null) {
            map2 = null;
        } else {
            map2 = new HashMap();
            map2.putAll(map);
        }
        UmbrellaInfo umbrellaInfo = new UmbrellaInfo();
        umbrellaInfo.tagId = str2;
        umbrellaInfo.tagVersion = str3;
        umbrellaInfo.mainBizName = str4;
        umbrellaInfo.childBizName = str5;
        umbrellaInfo.featureType = str;
        umbrellaInfo.samplingRate = null;
        umbrellaInfo.invokePage = null;
        umbrellaInfo.invokePageUrl = null;
        umbrellaInfo.args = map2;
        commitSuccessStability(umbrellaInfo);
    }

    public static void commitFailureStability(String str, String str2, String str3, String str4, String str5, Map<String, String> map, String str6, String str7) {
        HashMap map2;
        if (c.f12957e) {
            return;
        }
        if (map == null) {
            map2 = null;
        } else {
            map2 = new HashMap();
            map2.putAll(map);
        }
        UmbrellaInfo umbrellaInfo = new UmbrellaInfo();
        umbrellaInfo.tagId = str2;
        umbrellaInfo.tagVersion = str3;
        umbrellaInfo.mainBizName = str4;
        umbrellaInfo.childBizName = str5;
        umbrellaInfo.featureType = str;
        umbrellaInfo.samplingRate = null;
        umbrellaInfo.invokePage = null;
        umbrellaInfo.invokePageUrl = null;
        umbrellaInfo.args = map2;
        commitFailureStability(umbrellaInfo, str6, str7);
    }
}
