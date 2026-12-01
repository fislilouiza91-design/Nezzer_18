package com.taobao.message.sync.network.uploadlog;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.MessageLog;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class LogServiceUploadLogManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void uploadAccs(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1386551612")) {
            iSurgeon.surgeon$dispatch("1386551612", new Object[]{str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        UploadLogData uploadLogData = new UploadLogData();
        uploadLogData.dataId = str;
        uploadLogData.type = "1";
        arrayList.add(uploadLogData);
        MessageLog.d("TYPE_ACCS", new Object[]{" syncIds:", JSON.toJSONString(arrayList)});
    }

    public static void uploadSync(List<String> list, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-91482364")) {
            iSurgeon.surgeon$dispatch("-91482364", new Object[]{list, str});
            return;
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : list) {
            UploadLogData uploadLogData = new UploadLogData();
            uploadLogData.syncId = str2;
            if (!TextUtils.isEmpty(str)) {
                uploadLogData.error = str;
            }
            uploadLogData.type = "2";
            arrayList.add(uploadLogData);
        }
        MessageLog.d("TYPE_SYNC", new Object[]{" syncIds:", JSON.toJSONString(arrayList)});
    }
}
