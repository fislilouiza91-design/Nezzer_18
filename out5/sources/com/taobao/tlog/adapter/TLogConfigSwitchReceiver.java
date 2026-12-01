package com.taobao.tlog.adapter;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.lazada.msg.ui.component.translationpanel.i;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.OrangeConfigListener;
import com.taobao.tao.log.LogLevel;
import com.taobao.tao.log.TLog;
import com.taobao.tao.log.TLogConstant;
import com.taobao.tao.log.TLogController;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.TLogUtils;
import com.taobao.tao.log.utils.TLogFileManager;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TLogConfigSwitchReceiver {
    public static final String REMOTE_DEBUGER_ANDROID = "remote_debug";
    public static final String REMOTE_TLOG_CONFIG = "tlog_switch";
    private static final String TAG = "TLogConfigReceiver";

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleBoolean(@NonNull Map<String, String> map, @NonNull SharedPreferences.Editor editor, @NonNull String str) {
        String str2 = map.get(str);
        if (TextUtils.isEmpty(str2)) {
            editor.remove(str);
        } else {
            editor.putBoolean(str, Boolean.parseBoolean(str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleInt(@NonNull Map<String, String> map, @NonNull SharedPreferences.Editor editor, @NonNull String str) {
        String str2 = map.get(str);
        if (TextUtils.isEmpty(str2)) {
            editor.remove(str);
            return;
        }
        try {
            editor.putInt(str, Integer.parseInt(str2));
        } catch (Throwable unused) {
            TLog.loge(TLogConstant.MODEL, TAG, "Failed to parse int config, key=" + str);
        }
    }

    public static void init(final Context context) {
        OrangeConfig.getInstance().registerListener(new String[]{REMOTE_DEBUGER_ANDROID, "tlog_switch"}, new OrangeConfigListener() { // from class: com.taobao.tlog.adapter.TLogConfigSwitchReceiver.1
            @Override // com.taobao.orange.OrangeConfigListener
            public void onConfigUpdate(String str) {
                Map<String, String> configs = OrangeConfig.getInstance().getConfigs(str);
                if (configs != null) {
                    SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(context).edit();
                    if (TLogConfigSwitchReceiver.REMOTE_DEBUGER_ANDROID.equals(str)) {
                        String str2 = configs.get(TLogConstant.REMOTE_DEBUGER_LOG_DESTROY);
                        String str3 = configs.get("tlog_switch");
                        String str4 = configs.get(TLogConstant.REMOTE_DEBUGER_LOG_LEVEL);
                        String str5 = configs.get(TLogConstant.REMOTE_DEBUGER_LOG_MODULE);
                        String str6 = configs.get("tlog_start_up_sampling");
                        if (TLogController.getInstance() == null) {
                            return;
                        }
                        if (!TextUtils.isEmpty(str2) && MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(str2)) {
                            TLogController.getInstance().closeLog();
                            TLogUtils.cleanDir(TLogFileManager.getLogFileDir());
                            editorEdit.putBoolean(TLogConstant.REMOTE_DEBUGER_LOG_DESTROY, true).apply();
                            return;
                        }
                        editorEdit.putBoolean(TLogConstant.REMOTE_DEBUGER_LOG_DESTROY, false);
                        if (TextUtils.isEmpty(str3) || !"false".equals(str3)) {
                            editorEdit.putBoolean("tlog_switch", true);
                        } else {
                            TLogController.getInstance().closeLog();
                            editorEdit.putBoolean("tlog_switch", false);
                        }
                        if (!TextUtils.isEmpty(str4)) {
                            LogLevel logLevelConvertLogLevel = TLogUtils.convertLogLevel(str4);
                            editorEdit.putString(TLogConstant.REMOTE_DEBUGER_LOG_LEVEL, str4);
                            TLogController.getInstance().setLogLevel(logLevelConvertLogLevel);
                        }
                        if (!TextUtils.isEmpty(str5)) {
                            if (TLogConstant.TLOG_MODULE_OFF.equals(str5)) {
                                TLogController.getInstance().cleanModuleFilter();
                                editorEdit.remove(TLogConstant.REMOTE_DEBUGER_LOG_MODULE);
                            } else {
                                Map<String, LogLevel> mapMakeModule = TLogUtils.makeModule(str5);
                                if (mapMakeModule != null && mapMakeModule.size() > 0) {
                                    TLogController.getInstance().addModuleFilter(mapMakeModule);
                                    editorEdit.putString(TLogConstant.REMOTE_DEBUGER_LOG_MODULE, str5);
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(str6)) {
                            try {
                                TLogInitializer.getInstance().startUpSampling(Integer.valueOf(Integer.parseInt(str6)));
                            } catch (NumberFormatException e) {
                                e.printStackTrace();
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        }
                        editorEdit.apply();
                        return;
                    }
                    if ("tlog_switch".equals(str)) {
                        String str7 = configs.get(TLogConstant.TLOG_CONFIG_LOG_FILE_SIZE);
                        if (!TextUtils.isEmpty(str7)) {
                            try {
                                editorEdit.putLong(TLogConstant.TLOG_CONFIG_LOG_FILE_SIZE, Long.parseLong(str7));
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                            }
                        }
                        String str8 = configs.get(TLogConstant.TLOG_FILE_VERSION);
                        if (!TextUtils.isEmpty(str8)) {
                            try {
                                editorEdit.putInt(TLogConstant.TLOG_FILE_VERSION, Integer.parseInt(str8));
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                        String str9 = configs.get(TLogConstant.TLOG_STATISTICS_SAMPLE);
                        if (!TextUtils.isEmpty(str9)) {
                            try {
                                editorEdit.putInt(TLogConstant.TLOG_STATISTICS_SAMPLE, Integer.parseInt(str9));
                            } catch (Throwable th3) {
                                th3.printStackTrace();
                            }
                        }
                        String str10 = configs.get(TLogConstant.TLOG_FILE_STATISTICS_SAMPLE);
                        if (!TextUtils.isEmpty(str10)) {
                            try {
                                editorEdit.putInt(TLogConstant.TLOG_FILE_STATISTICS_SAMPLE, Integer.parseInt(str10));
                            } catch (Throwable th4) {
                                th4.printStackTrace();
                            }
                        }
                        String str11 = configs.get(TLogConstant.TLOG_BUFFER_SIZE);
                        if (!TextUtils.isEmpty(str11)) {
                            try {
                                editorEdit.putLong(TLogConstant.TLOG_BUFFER_SIZE, Long.parseLong(str11));
                            } catch (Throwable th5) {
                                th5.printStackTrace();
                            }
                        }
                        String str12 = configs.get(TLogConstant.TLOG_SCAN_UPLOAD);
                        if (!TextUtils.isEmpty(str12)) {
                            editorEdit.putBoolean(TLogConstant.TLOG_SCAN_UPLOAD, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(str12));
                        }
                        String str13 = configs.get(TLogConstant.TLOG_MULTI_PROCESS_NOTIFY);
                        if (!TextUtils.isEmpty(str13)) {
                            editorEdit.putBoolean(TLogConstant.TLOG_MULTI_PROCESS_NOTIFY, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(str13));
                        }
                        String str14 = configs.get(TLogUdfUploaderManager.TLOG_UDF_SWITCH);
                        if (!TextUtils.isEmpty(str14)) {
                            editorEdit.putBoolean(TLogUdfUploaderManager.TLOG_UDF_SWITCH, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(str14));
                        }
                        String str15 = configs.get(TLogConstant.TLOG_USE_ZSTD);
                        if (!TextUtils.isEmpty(str15)) {
                            editorEdit.putBoolean(TLogConstant.TLOG_USE_ZSTD, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(str15));
                        }
                        String str16 = configs.get(TLogConstant.TLOG_INTERCEPT_ENABLE);
                        if (TextUtils.isEmpty(str16)) {
                            editorEdit.remove(TLogConstant.TLOG_INTERCEPT_ENABLE);
                        } else {
                            editorEdit.putBoolean(TLogConstant.TLOG_INTERCEPT_ENABLE, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(str16));
                        }
                        String str17 = configs.get(TLogConstant.TLOG_REAL_TIME_ENABLE);
                        if (TextUtils.isEmpty(str17)) {
                            editorEdit.remove(TLogConstant.TLOG_REAL_TIME_ENABLE);
                        } else {
                            editorEdit.putBoolean(TLogConstant.TLOG_REAL_TIME_ENABLE, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(str17));
                        }
                        String str18 = configs.get(TLogConstant.TLOG_SLICE_CONFIG);
                        if (TextUtils.isEmpty(str18)) {
                            editorEdit.remove(TLogConstant.TLOG_SLICE_CONFIG);
                        } else {
                            editorEdit.putString(TLogConstant.TLOG_SLICE_CONFIG, str18);
                        }
                        String str19 = configs.get(TLogConstant.TLOG_MAIN_OPT);
                        if (TextUtils.isEmpty(str19)) {
                            editorEdit.remove(TLogConstant.TLOG_MAIN_OPT);
                        } else {
                            editorEdit.putBoolean(TLogConstant.TLOG_MAIN_OPT, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(str19));
                        }
                        TLogConfigSwitchReceiver.handleBoolean(configs, editorEdit, TLogConstant.TLOG_THREADPOOL_ANR_OPT);
                        TLogConfigSwitchReceiver.handleInt(configs, editorEdit, TLogConstant.TLOG_MINI_BLOCKS);
                        editorEdit.apply();
                        StringBuilder sb = new StringBuilder("[orange]tlog_switch: fileVersion=");
                        sb.append(str8);
                        i.b(sb, ", tlogMaxSize=", str7, ", utSampleRate=", str9);
                        i.b(sb, ", fileStatisticsRate=", str10, ", bufferSize=", str11);
                        i.b(sb, ", scanUpload=", str12, ", multiProcessNotify=", str13);
                        i.b(sb, ", udfSwitch=", str14, ", useZstd=", str15);
                        i.b(sb, ", realtimeEnable=", str17, ", interceptEnable=", str16);
                        i.b(sb, ", sliceConfig=", str18, ", mainOpt=", str19);
                    }
                }
            }
        });
    }
}
