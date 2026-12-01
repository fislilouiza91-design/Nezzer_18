package com.taobao.metrickit.upload;

import android.app.Application;
import androidx.annotation.NonNull;
import bl.b;
import com.aliexpress.module.cart.anc.biz.components.anc_recomend.addon.e;
import com.taobao.metrickit.context.MetricThreadContext;
import com.taobao.metrickit.model.FileDomainStorage;
import com.taobao.metrickit.model.Header;
import com.taobao.metrickit.model.IDomainStorage;
import com.taobao.metrickit.utils.FileUtils;
import com.taobao.monitor.adapter.network.RealtimeTmqUploadSender;
import com.taobao.tao.log.TLog;
import java.io.File;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Uploader {
    private static final Object FILE_OPT_LOCK = new Object();
    private static final String TAG = "MetricKit.ReportUploader";
    private static final int TRY_COUNT = 2;
    private static Boolean sTmqUploaderAvailable;

    private static boolean doUpload(Report report) {
        int i = 0;
        if (!report.isValid()) {
            return false;
        }
        boolean zBooleanValue = false;
        while (true) {
            int i2 = i + 1;
            if (i >= 2) {
                break;
            }
            zBooleanValue = b.m.b((String) null, System.currentTimeMillis(), (String) null, 61003, "AliHAMetrics", report.getUploadContent(), (String) null, report.getHeader()).booleanValue();
            if (zBooleanValue) {
                TLog.loge(TAG, "send success ", map2JsonStr(report.getHeader()), report.getUploadContent());
                break;
            }
            TLog.loge(TAG, "send fail ", String.valueOf(i2), map2JsonStr(report.getHeader()), report.getUploadContent());
            i = i2;
        }
        upload2Tmq(report.getHeader(), report.getUploadContent());
        return zBooleanValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$uploadFiles$13(Application application) {
        try {
            synchronized (FILE_OPT_LOCK) {
                try {
                    File file = new File(application.getCacheDir().getPath() + File.separator + FileDomainStorage.SLICE_DATA_DIR);
                    if (file.exists() && file.isDirectory()) {
                        File[] fileArrListFiles = file.listFiles();
                        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                            for (File file2 : fileArrListFiles) {
                                uploadFile(application, file2);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e) {
            TLog.loge(TAG, "Upload Fail File Error.", e);
        }
    }

    private static String map2JsonStr(Map<String, String> map) {
        return new JSONObject(map).toString();
    }

    private static void upload2Tmq(Map<String, String> map, String str) {
        Boolean bool = sTmqUploaderAvailable;
        if (bool == null || bool.booleanValue()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("Header", new JSONObject(map));
                jSONObject.put("Content", new JSONObject(str));
                new RealtimeTmqUploadSender().send("ALI_APM/" + Header.userId + "/monitor/metrickit", jSONObject.toString(), false);
            } catch (Throwable unused) {
                sTmqUploaderAvailable = Boolean.FALSE;
            }
        }
    }

    private static void uploadFile(@NonNull Application application, @NonNull File file) {
        String name = file.getName();
        if (name.startsWith("metrickit_") && name.endsWith(".json")) {
            if (doUpload(new Report.Builder().setDate(file.getName().replace("metrickit_", "").replace(".json", "")).setUploadJson(FileUtils.getStrFromFile(file)).build())) {
                file.delete();
                return;
            }
        }
        if (name.startsWith("metrickit_V1_") && name.endsWith(".txt")) {
            String[] strArrSplit = name.replace(".txt", "").split("_");
            if (strArrSplit.length != 4 || Long.toString(IDomainStorage.LAUNCH_SESSION).equals(strArrSplit[2])) {
                return;
            }
            if (doUpload(new Report.Builder().setDate(strArrSplit[3]).setData(new FileDomainStorage(application, "", file).getEncodedAll()).setSeparator(IDomainStorage.UNESCAPED_SEPARATOR).build())) {
                file.delete();
            }
        }
    }

    public static void uploadFiles(@NonNull Application application) {
        MetricThreadContext.getInstance().getExecutor().execute(new e(application, 1));
    }
}
