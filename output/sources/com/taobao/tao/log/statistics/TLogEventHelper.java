package com.taobao.tao.log.statistics;

import android.taobao.windvane.jsbridge.c;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.alibaba.fastjson.annotation.JSONField;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import com.taobao.tao.log.TLogConfig;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.upload.FileUploadListener;
import com.taobao.tao.log.upload.TLogUploadDiagnoseListener;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TLogEventHelper {
    private static final String TAG = "TLogEventHelper";
    private static ConcurrentHashMap<String, TLogUploadDiagnoseListener> listenMap = new ConcurrentHashMap<>();

    @Keep
    public static class UploadEventInfo {
        public UploadFileType fileType = UploadFileType.UNKNOWN;
        public UploadReason reason = UploadReason.UNKNOWN;
        public String bizCode = "";
        public String bizType = "";
        public String sessionID = "";
        public Map<String, String> extraInfo = null;

        @JSONField(serialize = false)
        public FileUploadListener listener = null;
        public List<String> fileList = null;
        public long requestTime = System.currentTimeMillis();
        public String uploadID = "";

        @JSONField(serialize = false)
        public boolean isRetry = false;
        public int flag = 0;
    }

    public static synchronized void clearUploadDiagnoseListener(String str) {
        listenMap.remove(str);
    }

    public static void errorEvent(String str, String str2, String str3, Map<String, String> map) {
        HashMap mapA = c.a(TLogEventConst.PARAM_ERR_CODE, str2, TLogEventConst.PARAM_ERR_MSG, str3);
        if (map != null) {
            mapA.putAll(map);
        }
        event(str, mapA);
    }

    public static void event(String str, Map<String, String> map) {
        if (TLogInitializer.getInstance().isScanUploadEnable()) {
            uploadDiagnose(str, map);
        }
        if (!TLogStatisticsManager.isIsEnable()) {
            String string = map == null ? "" : map.toString();
            StringBuilder sb2 = new StringBuilder("tlog_ut disable: eventName=");
            sb2.append(str);
            sb2.append(", data=");
            sb2.append(string);
            return;
        }
        ITLogStatistics tLogStatistics = TLogInitializer.getInstance().getTLogStatistics();
        if (tLogStatistics == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            map.put(TLogEventConst.PARAM_IS_SLICE, String.valueOf(TLogConfig.isUseSlice()));
            map.put(TLogEventConst.PARAM_IS_INNER, Boolean.toString(TLogConfig.isInnerUser()));
            map.put(TLogEventConst.PARAM_IS_DEBUG, String.valueOf(TLogConfig.isAppDebug()));
            tLogStatistics.event(str, map);
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    public static void fileSizeEvent(int i12, long j12, int i13, int i14, long j13) {
        HashMap map = new HashMap();
        map.put("totalCount", String.valueOf(i12));
        map.put("totalSize", String.valueOf(j12));
        map.put("totalDays", String.valueOf(i13));
        map.put("prevCount", String.valueOf(i14));
        map.put("prevSize", String.valueOf(j13));
        event(TLogEventConst.UT_TLOG_FILE_SIZE, map);
    }

    public static UploadFileType getPullFileType(String str) {
        if (str == null) {
            return UploadFileType.UNKNOWN;
        }
        switch (str) {
            case "application/x-udf":
                return UploadFileType.UDF;
            case "application/x-perf-methodtrace":
                return UploadFileType.METHOD_TRACE;
            case "application/x-perf-heapdump":
                return UploadFileType.HEAP_DUMP;
            case "application/x-tlog":
                return UploadFileType.LOG;
            default:
                return UploadFileType.UNKNOWN;
        }
    }

    public static synchronized void setUploadDiagnoseListener(String str, TLogUploadDiagnoseListener tLogUploadDiagnoseListener) {
        listenMap.put(str, tLogUploadDiagnoseListener);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x0103  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static synchronized void uploadDiagnose(String str, Map<String, String> map) {
        byte b12;
        String value;
        try {
            try {
                if (!listenMap.isEmpty() && map != null && !map.isEmpty()) {
                    String str2 = "";
                    TLogUploadDiagnoseListener tLogUploadDiagnoseListener = null;
                    if (map.containsKey(TLogEventConst.PARAM_TASK_ID)) {
                        str2 = map.get(TLogEventConst.PARAM_TASK_ID);
                        if (!TextUtils.isEmpty(str2) && listenMap.containsKey(str2)) {
                            tLogUploadDiagnoseListener = listenMap.get(str2);
                        }
                    }
                    UploadStage.UNKNOWN.getValue();
                    switch (str.hashCode()) {
                        case -1985564511:
                            if (!str.equals(TLogEventConst.UT_TLOG_ARUP_ERR)) {
                                b12 = -1;
                            } else {
                                b12 = 11;
                            }
                            break;
                        case -1735725634:
                            if (!str.equals(TLogEventConst.UT_TLOG_ARUP_CANCEL)) {
                                b12 = -1;
                            } else {
                                b12 = 10;
                            }
                            break;
                        case -1722410037:
                            if (!str.equals(TLogEventConst.UT_TLOG_ARUP_REQUEST)) {
                                b12 = -1;
                            } else {
                                b12 = 8;
                            }
                            break;
                        case -1149039458:
                            if (!str.equals(TLogEventConst.UT_TLOG_ARUP_START)) {
                                b12 = -1;
                            } else {
                                b12 = 9;
                            }
                            break;
                        case -1139276476:
                            if (!str.equals(TLogEventConst.UT_TLOG_FILE_UPLOAD_REPLY_SUCCESS)) {
                                b12 = -1;
                            } else {
                                b12 = Draft_75.CR;
                            }
                            break;
                        case -1066216896:
                            if (!str.equals(TLogEventConst.UT_TLOG_FILE_UPLOAD_ONE_SUCCESS)) {
                                b12 = -1;
                            } else {
                                b12 = 6;
                            }
                            break;
                        case -390305473:
                            if (!str.equals(TLogEventConst.UT_TLOG_ARUP_SUCCESS)) {
                                b12 = -1;
                            } else {
                                b12 = 12;
                            }
                            break;
                        case -296544474:
                            if (!str.equals(TLogEventConst.UT_TLOG_FILE_UPLOAD_REPLY_ERROR)) {
                                b12 = -1;
                            } else {
                                b12 = 14;
                            }
                            break;
                        case -199294341:
                            if (!str.equals(TLogEventConst.UT_TLOG_FILE_UPLOAD_ERR)) {
                                b12 = -1;
                            } else {
                                b12 = 15;
                            }
                            break;
                        case -199284868:
                            if (!str.equals(TLogEventConst.UT_TLOG_FILE_UPLOAD_ONE)) {
                                b12 = -1;
                            } else {
                                b12 = 4;
                            }
                            break;
                        case -199282252:
                            if (!str.equals(TLogEventConst.UT_TLOG_FILE_UPLOAD_REQ)) {
                                b12 = -1;
                            } else {
                                b12 = 0;
                            }
                            break;
                        case -114048478:
                            if (!str.equals(TLogEventConst.UT_TLOG_FILE_UPLOAD_ONE_ERROR)) {
                                b12 = -1;
                            } else {
                                b12 = 5;
                            }
                            break;
                        case -112724597:
                            if (!str.equals(TLogEventConst.UT_TLOG_FILE_UPLOAD_EXECUTE)) {
                                b12 = -1;
                            } else {
                                b12 = 3;
                            }
                            break;
                        case 278646254:
                            if (!str.equals(TLogEventConst.UT_TLOG_FILE_UPLOAD_TOKEN_REQ)) {
                                b12 = -1;
                            } else {
                                b12 = 1;
                            }
                            break;
                        case 278646256:
                            if (!str.equals(TLogEventConst.UT_TLOG_FILE_UPLOAD_TOKEN_RES)) {
                                b12 = -1;
                            } else {
                                b12 = 2;
                            }
                            break;
                        case 2080186405:
                            if (!str.equals(TLogEventConst.UT_TLOG_FILE_UPLOAD_ONE_RETRY)) {
                                b12 = -1;
                            } else {
                                b12 = 7;
                            }
                            break;
                        default:
                            b12 = -1;
                            break;
                    }
                    switch (b12) {
                        case 0:
                            value = UploadStage.STAGE_REQ.getValue();
                            break;
                        case 1:
                            value = UploadStage.STAGE_REQ_TOKEN.getValue();
                            break;
                        case 2:
                            value = UploadStage.STAGE_RES_TOKEN.getValue();
                            break;
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                            value = UploadStage.STAGE_UPLOAD.getValue();
                            break;
                        case 15:
                            value = map.get(TLogEventConst.PARAM_UPLOAD_STAGE);
                            break;
                        default:
                            return;
                    }
                    if (tLogUploadDiagnoseListener != null) {
                        tLogUploadDiagnoseListener.onEvent(str2, value, str, map);
                    }
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static void uploadDoneEvent(UploadEventInfo uploadEventInfo, int i12, int i13) {
        if (uploadEventInfo == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put(TLogEventConst.PARAM_UPLOAD_FILE_TYPE, uploadEventInfo.fileType.getValue());
        map.put(TLogEventConst.PARAM_UPLOAD_REASON, uploadEventInfo.reason.getValue());
        map.put(TLogEventConst.PARAM_UPLOAD_ID, uploadEventInfo.uploadID);
        map.put(TLogEventConst.PARAM_TASK_ID, uploadEventInfo.sessionID);
        map.put(TLogEventConst.PARAM_UPLOAD_FILE_COUNT, String.valueOf(i12));
        map.put(TLogEventConst.PARAM_UPLOAD_SUCCESS_COUNT, String.valueOf(i13));
        map.put(TLogEventConst.PARAM_IS_RETRY, String.valueOf(uploadEventInfo.isRetry));
        event(TLogEventConst.UT_TLOG_FILE_UPLOAD_DONE, map);
    }

    public static void uploadEvent(String str, UploadFileType uploadFileType, UploadReason uploadReason, String str2) {
        uploadEvent(str, uploadFileType, uploadReason, null, null, str2);
    }

    public static void uploadFailEvent(UploadFileType uploadFileType, UploadReason uploadReason, String str, String str2, UploadStage uploadStage, String str3, String str4, String str5) {
        HashMap map = new HashMap();
        map.put(TLogEventConst.PARAM_UPLOAD_STAGE, uploadStage.getValue());
        map.put(TLogEventConst.PARAM_UPLOAD_FILE_TYPE, uploadFileType.getValue());
        map.put(TLogEventConst.PARAM_UPLOAD_REASON, uploadReason.getValue());
        if (!TextUtils.isEmpty(str)) {
            map.put("bizType", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put("bizCode", str2);
        }
        map.put(TLogEventConst.PARAM_ERR_CODE, str3);
        map.put(TLogEventConst.PARAM_ERR_MSG, str4);
        map.put(TLogEventConst.PARAM_UPLOAD_ID, str5);
        map.put(TLogEventConst.PARAM_TASK_ID, str5);
        event(TLogEventConst.UT_TLOG_FILE_UPLOAD_ERR, map);
    }

    public static void uploadOneEvent(UploadEventInfo uploadEventInfo, String str) {
        uploadEvent(TLogEventConst.UT_TLOG_FILE_UPLOAD_ONE, uploadEventInfo, str);
    }

    public static void uploadOneFailEvent(UploadEventInfo uploadEventInfo, String str, String str2, String str3) {
        HashMap map = new HashMap();
        map.put(TLogEventConst.PARAM_UPLOAD_FILE_TYPE, uploadEventInfo.fileType.getValue());
        map.put(TLogEventConst.PARAM_UPLOAD_REASON, uploadEventInfo.reason.getValue());
        map.put("bizType", uploadEventInfo.bizType);
        map.put("bizCode", uploadEventInfo.bizCode);
        map.put(TLogEventConst.PARAM_UPLOAD_ID, str);
        map.put(TLogEventConst.PARAM_TASK_ID, str);
        map.put(TLogEventConst.PARAM_ERR_CODE, str2);
        map.put(TLogEventConst.PARAM_ERR_MSG, str3);
        map.put(TLogEventConst.PARAM_IS_RETRY, String.valueOf(uploadEventInfo.isRetry));
        event(TLogEventConst.UT_TLOG_FILE_UPLOAD_ONE_ERROR, map);
    }

    public static void uploadOneRetryEvent(UploadEventInfo uploadEventInfo, String str) {
        uploadEvent(TLogEventConst.UT_TLOG_FILE_UPLOAD_ONE_RETRY, uploadEventInfo, str);
    }

    public static void uploadOneSuccessEvent(UploadEventInfo uploadEventInfo, String str) {
        uploadEvent(TLogEventConst.UT_TLOG_FILE_UPLOAD_ONE_SUCCESS, uploadEventInfo, str);
    }

    public static void uploadRetryEvent(UploadEventInfo uploadEventInfo) {
        if (uploadEventInfo == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put(TLogEventConst.PARAM_UPLOAD_FILE_TYPE, uploadEventInfo.fileType.getValue());
        map.put(TLogEventConst.PARAM_UPLOAD_REASON, uploadEventInfo.reason.getValue());
        map.put("bizType", uploadEventInfo.bizType);
        map.put("bizCode", uploadEventInfo.bizCode);
        map.put(TLogEventConst.PARAM_UPLOAD_ID, uploadEventInfo.uploadID);
        map.put(TLogEventConst.PARAM_TASK_ID, uploadEventInfo.sessionID);
        event(TLogEventConst.UT_TLOG_FILE_UPLOAD_RETRY, map);
    }

    public static void uploadEvent(String str, UploadFileType uploadFileType, UploadReason uploadReason, String str2, String str3, String str4) {
        HashMap map = new HashMap();
        map.put(TLogEventConst.PARAM_UPLOAD_FILE_TYPE, uploadFileType.getValue());
        map.put(TLogEventConst.PARAM_UPLOAD_REASON, uploadReason.getValue());
        if (!TextUtils.isEmpty(str2)) {
            map.put("bizType", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            map.put("bizCode", str3);
        }
        map.put(TLogEventConst.PARAM_UPLOAD_ID, str4);
        map.put(TLogEventConst.PARAM_TASK_ID, str4);
        event(str, map);
    }

    public static void errorEvent(String str, String str2, String str3) {
        errorEvent(str, str2, str3, null);
    }

    public static void errorEvent(String str, ErrorCode errorCode, String str2) {
        errorEvent(str, errorCode.getValue(), str2, null);
    }

    public static void errorEvent(String str, ErrorCode errorCode) {
        errorEvent(str, errorCode, "");
    }

    public static void event(String str) {
        event(str, null);
    }

    public static void uploadEvent(String str, UploadEventInfo uploadEventInfo, String str2) {
        if (uploadEventInfo == null) {
            uploadEventInfo = new UploadEventInfo();
        }
        uploadEvent(str, uploadEventInfo.fileType, uploadEventInfo.reason, uploadEventInfo.bizType, uploadEventInfo.bizCode, str2);
    }

    public static void event(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2)) {
            HashMap map = new HashMap();
            map.put(str2, str3);
            event(str, map);
            return;
        }
        event(str, null);
    }

    public static void uploadFailEvent(UploadFileType uploadFileType, UploadReason uploadReason, UploadStage uploadStage, String str, String str2, String str3) {
        uploadFailEvent(uploadFileType, uploadReason, null, null, uploadStage, str, str2, str3);
    }

    public static void uploadFailEvent(UploadEventInfo uploadEventInfo, UploadStage uploadStage, String str, String str2, String str3) {
        if (uploadEventInfo == null) {
            uploadEventInfo = new UploadEventInfo();
        }
        uploadFailEvent(uploadEventInfo.fileType, uploadEventInfo.reason, uploadEventInfo.bizType, uploadEventInfo.bizCode, uploadStage, str, str2, str3);
    }
}
