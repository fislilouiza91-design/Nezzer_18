package com.taobao.monitor.adapter.test;

import android.content.SharedPreferences;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import com.taobao.monitor.ProcedureGlobal;
import com.taobao.monitor.adapter.common.TBAPMConstants;
import com.taobao.monitor.adapter.init.ApmConfigChangeHelper;
import com.taobao.monitor.adapter.network.RealtimeTmqUploadSender;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.network.NetworkSenderProxy;
import com.taobao.monitor.network.ProcedureLifecycleImpl;
import com.taobao.monitor.procedure.IProcedure;
import com.taobao.monitor.procedure.ModelManager;
import com.taobao.monitor.storage.ProcedureStorage;
import com.taobao.tao.messagekit.base.network.MtopConnection;
import java.util.Collection;
import jc.a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class H5ProcedureGetterBridge extends WVApiPlugin {
    private static final String ACTION_PROCEDURE_GETTER = "procedureGetter";
    private static final String ACTION_PROCEDURE_GETTER_DEBUG = "findAllProcedure";
    private static final String ACTION_REALTIME_UPLOAD = "realTimeDisplay";
    public static final String API_SERVER_NAME = "H5ProcedureGetterBridge";
    public static final String SP_KEY_REALTIME_TRACE_ID = "realtime_display_trace_id";
    public static final String SP_KEY_REALTIME_TRACE_VALID_TIME = "realtime_trace_valid_time";

    private boolean getBoolValueFromJson(JSONObject jSONObject, String str, boolean z) {
        try {
            return jSONObject.getBoolean(str);
        } catch (JSONException e) {
            e.printStackTrace();
            return z;
        }
    }

    private boolean getProcedure(String str, WVCallBackContext wVCallBackContext, boolean z) {
        try {
            DataLoggerUtils.log(API_SERVER_NAME, ACTION_PROCEDURE_GETTER);
            String string = new JSONObject(str).getString("h5Url");
            if (TextUtils.isEmpty(string)) {
                wVCallBackContext.getWebview().getUrl();
            }
            ModelManager modelManager = ProcedureGlobal.PROCEDURE_MANAGER;
            IProcedure launcherProcedure = modelManager.getLauncherProcedure();
            String strDoSendData = launcherProcedure.isAlive() ? ProcedureLifecycleImpl.doSendData(modelManager.getValue(launcherProcedure)) : "";
            WVResult wVResult = new WVResult();
            wVResult.addData("startup", strDoSendData);
            if (z) {
                wVResult.addData("pages", new JSONArray((Collection) modelManager.getAllPages(string)));
            } else {
                String procedureStr = modelManager.getProcedureStr(string);
                wVResult.addData("content", procedureStr);
                DataLoggerUtils.log(API_SERVER_NAME, "content", procedureStr);
            }
            wVCallBackContext.success(wVResult);
            DataLoggerUtils.log(API_SERVER_NAME, "startup", strDoSendData);
        } catch (Exception e) {
            wVCallBackContext.error(e.getMessage());
        }
        return true;
    }

    private boolean startRealtimeUpload(String str, WVCallBackContext wVCallBackContext) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            boolean boolValueFromJson = getBoolValueFromJson(jSONObject, "need_launch_sample", true);
            boolean boolValueFromJson2 = getBoolValueFromJson(jSONObject, "need_page_sample", true);
            boolean boolValueFromJson3 = getBoolValueFromJson(jSONObject, "need_performance_monitor_sample", true);
            boolean boolValueFromJson4 = getBoolValueFromJson(jSONObject, "effect_permanently", false);
            String string = jSONObject.getString("trace_id");
            long j = jSONObject.has("trace_valid_time") ? jSONObject.getLong("trace_valid_time") : -1L;
            DynamicConstants.needLauncher = DynamicConstants.needLauncher || !boolValueFromJson;
            DynamicConstants.needActivityPage = DynamicConstants.needActivityPage || !boolValueFromJson2;
            DynamicConstants.needPageLoad = DynamicConstants.needPageLoad || !boolValueFromJson2;
            DynamicConstants.needFragmentLifecycle = DynamicConstants.needFragmentLifecycle || !boolValueFromJson2;
            DynamicConstants.needFragment = DynamicConstants.needFragment || !boolValueFromJson2;
            DynamicConstants.needFrameData = DynamicConstants.needFrameData || !boolValueFromJson3;
            DynamicConstants.needMainThreadMonitor = DynamicConstants.needMainThreadMonitor || !boolValueFromJson3;
            SharedPreferences sharedPreferences = Global.instance().context().getSharedPreferences(ProcedureStorage.DEFAULT_SAVE_DIR, 0);
            if (boolValueFromJson4) {
                TBAPMConstants.needOrange = false;
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString(SP_KEY_REALTIME_TRACE_ID, string);
                if (j > 0) {
                    editorEdit.putLong(SP_KEY_REALTIME_TRACE_VALID_TIME, j);
                }
                editorEdit.putBoolean(ApmConfigChangeHelper.LAUNCHER_PROCESSOR_SAMPLE, DynamicConstants.needLauncher);
                editorEdit.putBoolean(ApmConfigChangeHelper.NEED_ACTIVITY_PAGE, DynamicConstants.needActivityPage);
                editorEdit.putBoolean(ApmConfigChangeHelper.PAGE_LOAD_SAMPLE, DynamicConstants.needPageLoad);
                editorEdit.putBoolean(ApmConfigChangeHelper.FRAGMENT_LIFECYCLE_SAMPLE, DynamicConstants.needFragmentLifecycle);
                editorEdit.putBoolean(ApmConfigChangeHelper.FRAGMENT_PAGE_LOAD_SAMPLE, DynamicConstants.needFragment);
                editorEdit.putBoolean(ApmConfigChangeHelper.FRAME_DATA_SAMPLE, DynamicConstants.needFrameData);
                editorEdit.putBoolean(ApmConfigChangeHelper.MAIN_THREAD_MONITOR_SAMPLE, DynamicConstants.needMainThreadMonitor);
                editorEdit.apply();
            }
            TBAPMConstants.sRealtimeTraceId = string;
            TBAPMConstants.sRealtimeTraceIdSource = "scan";
            NetworkSenderProxy.instance().removeSender(RealtimeTmqUploadSender.class);
            NetworkSenderProxy.instance().addSender(new RealtimeTmqUploadSender());
            WVResult wVResult = new WVResult();
            wVResult.addData(MtopConnection.KEY_RESULT, "APM实时上传已打开，请退出操作，有数据后页面将进行展示");
            wVCallBackContext.success(wVResult);
            return true;
        } catch (Exception e) {
            StringBuilder sbA = a.a("参数解析异常：", e);
            sbA.append(e.getMessage());
            wVCallBackContext.error(sbA.toString());
            return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x001b  */
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        byte b = 2;
        DataLoggerUtils.log(API_SERVER_NAME, "params", str2);
        str.getClass();
        switch (str.hashCode()) {
            case -1345401673:
                if (!str.equals(ACTION_REALTIME_UPLOAD)) {
                    b = -1;
                } else {
                    b = 0;
                }
                break;
            case -679498306:
                if (!str.equals(ACTION_PROCEDURE_GETTER)) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case -44766581:
                if (!str.equals(ACTION_PROCEDURE_GETTER_DEBUG)) {
                    b = -1;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                return startRealtimeUpload(str2, wVCallBackContext);
            case 1:
                return getProcedure(str2, wVCallBackContext, false);
            case 2:
                return getProcedure(str2, wVCallBackContext, true);
            default:
                return false;
        }
    }
}
