package com.taobao.zcache.core;

import androidx.annotation.Nullable;
import com.taobao.android.tiga.TigaChanging;
import com.taobao.android.tiga.TigaJniBridge;
import com.taobao.android.tiga.TigaOnChangingEventCallback;
import com.taobao.tao.powermsg.model.ReportInfo;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class TigaPushService {
    private static final String _serviceName = "awp_packconfig";
    private static final boolean _supportTiga = isSupportTiga();

    public interface PushMessageCallback {
        void onPushMessage(List<String> list, @Nullable String str);
    }

    public static void callbackTask(long j12) {
        try {
            TigaJniBridge.setCommonChanging(_serviceName, String.valueOf(j12), TigaJniBridge.TIGACommonChangingType.kTGCTExperimental);
        } catch (Exception unused) {
        }
    }

    private static boolean isSupportTiga() {
        return true;
    }

    public static boolean isSupported() {
        return _supportTiga;
    }

    public static void onPackInstalled(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            TigaJniBridge.setChangingActive(jSONObject.getString(ReportInfo.COL_TASK), _serviceName, jSONObject.getLong("version"));
        } catch (Exception | NoClassDefFoundError unused) {
        }
    }

    public static void subscribe(final PushMessageCallback pushMessageCallback) {
        try {
            TigaJniBridge.subscribeChangingEvent(_serviceName, new TigaOnChangingEventCallback() { // from class: com.taobao.zcache.core.TigaPushService.1
                public void onChangingEvent(String str, int i12, TigaChanging tigaChanging) {
                    if (i12 == 0) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(tigaChanging.getPayload());
                        JSONStringer jSONStringer = new JSONStringer();
                        try {
                            jSONStringer.object().key(ReportInfo.COL_TASK).value(tigaChanging.getTaskId()).key("version").value(tigaChanging.getVersion()).endObject();
                        } catch (JSONException unused) {
                        }
                        pushMessageCallback.onPushMessage(arrayList, jSONStringer.toString());
                        return;
                    }
                    if (i12 == 2) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(tigaChanging.getPayload());
                        pushMessageCallback.onPushMessage(arrayList2, null);
                    }
                }
            });
        } catch (NoClassDefFoundError unused) {
        }
    }
}
