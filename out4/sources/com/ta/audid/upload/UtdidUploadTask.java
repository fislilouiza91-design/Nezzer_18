package com.ta.audid.upload;

import android.content.Context;
import android.text.TextUtils;
import com.ta.audid.store.UtdidContent;
import com.ta.audid.store.UtdidContentBuilder;
import com.ta.audid.store.UtdidContentSqliteStore;
import com.ta.audid.store.UtdidContentUtil;
import com.ta.audid.utils.NetworkInfoUtils;
import com.ta.audid.utils.UtdidLogger;
import com.ta.utdid2.device.AppUtdid;
import com.ta.utdid2.device.UtdidResponse;
import java.util.List;
import m0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class UtdidUploadTask implements Runnable {
    private static final String POST_HTTP_URL = "https://audid-api.taobao.com/v2.0/a/audid/req/";
    private static volatile boolean bRunning = false;
    private Context mContext;

    public UtdidUploadTask(Context context) {
        this.mContext = context;
    }

    private String buildPostDataFromDB(List<UtdidContent> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        String currentAppUtdid = AppUtdid.getInstance().getCurrentAppUtdid();
        if (TextUtils.isEmpty(currentAppUtdid)) {
            return null;
        }
        StringBuilder sbA = b.a(UtdidContentBuilder.buildUDID(currentAppUtdid));
        for (int i = 0; i < list.size(); i++) {
            String decodedContent = list.get(i).getDecodedContent();
            sbA.append("\n");
            sbA.append(decodedContent);
        }
        if (UtdidLogger.isDebug()) {
            UtdidLogger.sd("", sbA.toString());
        }
        return UtdidContentUtil.getEncodedContent(sbA.toString());
    }

    private boolean reqServer(String str) throws Throwable {
        HttpResponse httpResponseSendRequest = HttpUtils.sendRequest(POST_HTTP_URL, str, true);
        if (httpResponseSendRequest == null) {
            return false;
        }
        return UtdidResponse.response(httpResponseSendRequest);
    }

    private void upload() {
        UtdidLogger.d();
        if (NetworkInfoUtils.isConnectInternet(this.mContext) && !bRunning) {
            bRunning = true;
            try {
                if (!uploadFromDataBase()) {
                    Thread.sleep(1000L);
                }
            } catch (Throwable unused) {
            }
            bRunning = false;
        }
    }

    private boolean uploadFromDataBase() {
        UtdidLogger.d();
        List<UtdidContent> list = UtdidContentSqliteStore.getInstance().get(4);
        if (list == null || list.size() == 0) {
            UtdidLogger.d("log is empty", new Object[0]);
            return true;
        }
        String strBuildPostDataFromDB = buildPostDataFromDB(list);
        if (TextUtils.isEmpty(strBuildPostDataFromDB)) {
            UtdidLogger.d("postData is empty", new Object[0]);
            return true;
        }
        if (reqServer(strBuildPostDataFromDB)) {
            UtdidContentSqliteStore.getInstance().delete(list);
            UtdidLogger.d("", "upload success");
        } else {
            UtdidLogger.d("", "upload fail");
        }
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            upload();
        } catch (Throwable th) {
            UtdidLogger.e("", th, new Object[0]);
        }
    }
}
