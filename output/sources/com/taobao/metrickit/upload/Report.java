package com.taobao.metrickit.upload;

import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.metrickit.model.Header;
import com.taobao.metrickit.model.IDomainStorage;
import com.taobao.metrickit.model.b;
import com.taobao.metrickit.utils.CpuArchUtils;
import com.taobao.process.interaction.ipc.IpcMessageConstants;
import com.taobao.tao.log.TLog;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Report {
    private static final String TAG = "MetricKit.Report";
    private String date;
    private Map<String, String> header;
    private String uploadContent;

    public static class Builder {
        private Map<String, ?> data;
        private String date;
        private String separator;
        private String uploadJson;

        private Map<String, String> buildHeader() {
            HashMap map = new HashMap();
            map.put(ProtocolConst.KEY_PROTOCOL_VERSION, Header.metricVersion);
            map.put("date", this.date);
            map.put("platformArchitectureBit", String.valueOf(CpuArchUtils.getCpuArch()));
            map.put("javaMax", String.valueOf(Runtime.getRuntime().maxMemory()));
            map.put("supportHonorDiagKit", String.valueOf(Header.supportHonorDiagKit));
            map.put("honorDiagKitVersion", Header.honorDiagKitVersion);
            map.put("appVersion", Header.appVersion);
            map.put("process", Header.processName);
            map.put("osApiLevel", String.valueOf(Build.VERSION.SDK_INT));
            if (!TextUtils.isEmpty(Header.lastAppVersion) && !"unknown".equals(Header.lastAppVersion)) {
                map.put("lastAppVersion", Header.lastAppVersion);
            }
            return map;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0088  */
        private JSONObject formatSliceContent(@NonNull Map<String, ?> map, String str) {
            JSONObject jSONObject;
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, ?> entry : map.entrySet()) {
                try {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (TextUtils.isEmpty(key) || value == null) {
                        TLog.loge(Report.TAG, "Error: item cannot be null! ", key, String.valueOf(value));
                        recordError(jSONObject2, "emptyKeyOrValue", key + "=" + value);
                    } else {
                        try {
                            String[] strArrSplit = key.split(str);
                            JSONObject jSONObject3 = jSONObject2;
                            for (int i12 = 0; i12 < strArrSplit.length; i12++) {
                                String str2 = strArrSplit[i12];
                                if (TextUtils.isEmpty(str2)) {
                                    TLog.loge(Report.TAG, "Error: item format error! ", key, String.valueOf(value));
                                    recordError(jSONObject2, key, String.valueOf(value));
                                    break;
                                }
                                boolean z12 = true;
                                if (i12 == strArrSplit.length - 1) {
                                    jSONObject3.put(b.d(str2), entry.getValue());
                                } else {
                                    if (jSONObject3.has(str2)) {
                                        Object obj = jSONObject3.get(str2);
                                        if (obj instanceof JSONObject) {
                                            jSONObject = (JSONObject) obj;
                                            z12 = false;
                                        } else {
                                            jSONObject = null;
                                        }
                                    } else {
                                        jSONObject = null;
                                    }
                                    if (z12) {
                                        JSONObject jSONObject4 = new JSONObject();
                                        jSONObject3.put(b.d(str2), jSONObject4);
                                        jSONObject3 = jSONObject4;
                                    } else {
                                        jSONObject3 = jSONObject;
                                    }
                                }
                            }
                        } catch (JSONException e12) {
                            e = e12;
                            JSONException jSONException = e;
                            try {
                                Object objRemove = map.remove(null);
                                recordError(jSONObject2, "originData", new JSONObject(map).toString());
                                recordError(jSONObject2, "nullKey", objRemove);
                                TLog.loge(Report.TAG, "Error: formatSliceContent error! ", String.valueOf(jSONObject2.get("uploadErrorMetric")));
                            } catch (Exception e13) {
                                e13.printStackTrace();
                            }
                            jSONException.printStackTrace();
                        }
                    }
                } catch (JSONException e14) {
                    e = e14;
                }
            }
            return jSONObject2;
        }

        private void recordError(@NonNull JSONObject jSONObject, @NonNull String str, Object obj) {
            try {
                if (!jSONObject.has("uploadErrorMetric") || !(jSONObject.get("uploadErrorMetric") instanceof JSONObject)) {
                    jSONObject.put("uploadErrorMetric", new JSONObject());
                }
                jSONObject.getJSONObject("uploadErrorMetric").put(str, obj);
            } catch (JSONException e12) {
                e12.printStackTrace();
            }
        }

        public Report build() {
            if (this.date == null || ((this.data == null || TextUtils.isEmpty(this.separator)) && TextUtils.isEmpty(this.uploadJson))) {
                return new Report();
            }
            Map<String, String> mapBuildHeader = buildHeader();
            Report report = new Report();
            report.date = this.date;
            report.header = mapBuildHeader;
            if (!TextUtils.isEmpty(this.uploadJson)) {
                report.uploadContent = this.uploadJson;
                return report;
            }
            this.data.remove(IDomainStorage.VALID_STORAGE_DATE);
            Object objRemove = this.data.remove(IDomainStorage.VALID_STORAGE_PID);
            Object objRemove2 = this.data.remove(IDomainStorage.VALID_STORAGE_LAUNCH_SESSION);
            mapBuildHeader.put(IpcMessageConstants.EXTRA_PID, objRemove == null ? "" : String.valueOf(objRemove));
            mapBuildHeader.put("launchSession", objRemove2 != null ? String.valueOf(objRemove2) : "");
            report.uploadContent = formatSliceContent(this.data, this.separator).toString();
            return report;
        }

        public Builder setData(Map<String, ?> map) {
            this.data = map;
            return this;
        }

        public Builder setDate(String str) {
            this.date = str;
            return this;
        }

        public Builder setSeparator(String str) {
            this.separator = str;
            return this;
        }

        public Builder setUploadJson(String str) {
            this.uploadJson = str;
            return this;
        }
    }

    public String getDate() {
        return this.date;
    }

    public Map<String, String> getHeader() {
        return this.header;
    }

    public String getUploadContent() {
        return this.uploadContent;
    }

    public boolean isValid() {
        return (TextUtils.isEmpty(this.date) || this.header == null || TextUtils.isEmpty(this.uploadContent)) ? false : true;
    }

    private Report() {
    }
}
