package com.taobao.monitor.adapter.logger;

import android.text.TextUtils;
import com.taobao.monitor.logger.IDataLogger;
import com.taobao.monitor.storage.ProcedureStorage;
import com.taobao.tao.log.TLog;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class LoggerAdapter implements IDataLogger {
    private String format2String(String str, Object... objArr) {
        if (TextUtils.isEmpty(str) && (objArr == null || objArr.length == 0)) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
        }
        if (objArr != null && objArr.length != 0) {
            for (Object obj : objArr) {
                if (obj != null) {
                    String strMap2Json = obj instanceof Map ? map2Json((Map) obj) : obj.toString();
                    sb2.append("->");
                    sb2.append(strMap2Json);
                }
            }
        }
        return sb2.toString();
    }

    private String map2Json(Map map) {
        return new JSONObject(map).toString();
    }

    @Override // com.taobao.monitor.logger.IDataLogger
    public void log(String str, String str2, Object... objArr) {
        try {
            TLog.loge(ProcedureStorage.DEFAULT_SAVE_DIR, str, format2String(str2, objArr));
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }
}
