package com.taobao.android.riverlogger.inspector;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.internal.CalledByNative;
import com.taobao.android.riverlogger.internal.SoLoader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
class InspectorNativeAgent {
    public static String addStream(byte[] bArr) {
        SoLoader.loadSO();
        return addStreamNative(bArr);
    }

    private static native String addStreamNative(byte[] bArr);

    @CalledByNative
    public static void callbackMethod(int i, String str, JSONObject jSONObject, int i2) {
        Channel channelCurrent = ChannelManager.current();
        if (channelCurrent != null) {
            channelCurrent.callbackMethod(i, str, jSONObject, MessagePriority.valueOf(i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void callbackResponseNative(long j, int i, Map<String, String> map, byte[] bArr, int i2, String str);

    public static void closeSession(long j, @Nullable String str) {
        SoLoader.loadSO();
        closeSessionNative(j, str);
    }

    private static native void closeSessionNative(long j, @Nullable String str);

    @CalledByNative
    public static void connectionChanged(Object obj, boolean z) {
        ((InspectorAgent) obj).connectionChanged(z);
    }

    public static long createSession(@NonNull String str, @Nullable String str2, @Nullable String str3) {
        return createSessionNative(str, str2, str3);
    }

    private static native long createSessionNative(@NonNull String str, @Nullable String str2, @Nullable String str3);

    public static JSONObject getAllSessionInfo() {
        SoLoader.loadSO();
        return getAllSessionInfoNative();
    }

    private static native JSONObject getAllSessionInfoNative();

    public static JSONObject getClientInfo() {
        SoLoader.loadSO();
        return getClientInfoNative();
    }

    private static native JSONObject getClientInfoNative();

    @CalledByNative
    public static Map<String, InspectorCommandHandler> getPlatformCommands(Object obj) {
        return ((InspectorAgent) obj).getCommands();
    }

    public static void handleCommand(@NonNull String str, int i, @Nullable String str2, @NonNull JSONObject jSONObject) {
        SoLoader.loadSO();
        InspectorCommandHandler inspectorCommandHandler = (InspectorCommandHandler) handleCommandNative(str, i, str2, jSONObject);
        if (inspectorCommandHandler != null) {
            inspectorCommandHandler.handle(jSONObject, new InspectorCommandContext(str, i, str2, jSONObject));
        }
    }

    private static native Object handleCommandNative(String str, int i, String str2, JSONObject jSONObject);

    public static void logAddEntry(String str, RVLLevel rVLLevel, String str2, JSONObject jSONObject) {
        SoLoader.loadSO();
        logAddEntryNative(str, rVLLevel.value, str2, jSONObject);
    }

    private static native void logAddEntryNative(String str, int i, String str2, JSONObject jSONObject);

    public static void networkDataReceived(String str, String str2, byte[] bArr, long j) {
        SoLoader.loadSO();
        networkDataReceivedNative(str, str2, bArr, j);
    }

    private static native void networkDataReceivedNative(String str, String str2, byte[] bArr, long j);

    public static void networkLoadingFailed(String str, String str2, String str3, String str4, JSONObject jSONObject, long j) {
        SoLoader.loadSO();
        networkLoadingFailedNative(str, str2, str3, str4, jSONObject, j);
    }

    private static native void networkLoadingFailedNative(String str, String str2, String str3, String str4, JSONObject jSONObject, long j);

    public static void networkLoadingFinished(String str, String str2, int i, long j) {
        SoLoader.loadSO();
        networkLoadingFinishedNative(str, str2, i, j);
    }

    private static native void networkLoadingFinishedNative(String str, String str2, int i, long j);

    public static void networkRedirectResponseReceived(String str, String str2, NetworkResponse networkResponse) {
        SoLoader.loadSO();
        networkResponseReceivedNative(str, str2, true, null, networkResponse.url, networkResponse.status, networkResponse.headers, networkResponse.fromDiskCache, networkResponse.timestamp, networkResponse.wallTime, networkResponse.hasExtraInfo, networkResponse.otherInfo);
    }

    public static void networkRequestServedFromCache(String str, String str2) {
        SoLoader.loadSO();
        networkRequestServedFromCacheNative(str, str2);
    }

    private static native void networkRequestServedFromCacheNative(String str, String str2);

    public static void networkRequestWillBeSent(String str, String str2, String str3, JSONObject jSONObject, NetworkRequest networkRequest) {
        SoLoader.loadSO();
        networkRequestWillBeSentNative(str, str2, str3, networkRequest.url, networkRequest.method, networkRequest.headers, networkRequest.postData, networkRequest.timestamp, networkRequest.wallTime, jSONObject, networkRequest.otherInfo);
    }

    private static native void networkRequestWillBeSentNative(String str, String str2, String str3, String str4, String str5, Map<String, String> map, byte[] bArr, long j, long j2, JSONObject jSONObject, JSONObject jSONObject2);

    public static void networkResponseReceived(String str, String str2, String str3, NetworkResponse networkResponse) {
        SoLoader.loadSO();
        networkResponseReceivedNative(str, str2, false, str3, networkResponse.url, networkResponse.status, networkResponse.headers, networkResponse.fromDiskCache, networkResponse.timestamp, networkResponse.wallTime, networkResponse.hasExtraInfo, networkResponse.otherInfo);
    }

    private static native void networkResponseReceivedNative(String str, String str2, boolean z, String str3, String str4, int i, Map<String, String> map, boolean z2, long j, long j2, boolean z3, JSONObject jSONObject);

    public static void networkSetLoader(String str, String str2, String str3, String str4) {
        SoLoader.loadSO();
        networkSetLoaderNative(str, str2, str3, str4);
    }

    private static native void networkSetLoaderNative(String str, String str2, String str3, String str4);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void onMessageCallbackNative(long j, JSONObject jSONObject);

    public static void openSession(long j, @Nullable String str) {
        SoLoader.loadSO();
        openSessionNative(j, str);
    }

    private static native void openSessionNative(long j, @Nullable String str);

    public static void registerAgent(@NonNull InspectorAgent inspectorAgent, @Nullable String str) {
        SoLoader.loadSO();
        registerAgentNative(inspectorAgent, str);
    }

    private static native void registerAgentNative(@NonNull Object obj, @Nullable String str);

    public static void registerInfo(@NonNull String str, @NonNull String str2) {
        SoLoader.loadSO();
        registerInfoNative(str, str2);
    }

    private static native void registerInfoNative(@NonNull String str, @NonNull String str2);

    private static native void releaseMessageCallbackNative(long j);

    @CalledByNative
    public static void sendMessage(String str, String str2, JSONObject jSONObject, int i, final long j) {
        Channel channelCurrent = ChannelManager.current();
        if (channelCurrent != null) {
            channelCurrent.sendMessage(str, str2, jSONObject, MessagePriority.valueOf(i), j != 0 ? new CommandCallback() { // from class: com.taobao.android.riverlogger.inspector.InspectorNativeAgent.1
                @Override // com.taobao.android.riverlogger.inspector.CommandCallback
                public void invoke(JSONObject jSONObject2) {
                    InspectorNativeAgent.onMessageCallbackNative(j, jSONObject2);
                }
            } : null);
        } else if (j != 0) {
            releaseMessageCallbackNative(j);
        }
    }

    @CalledByNative
    public static void sendRequest(String str, final long j) {
        Downloader.sendRequest(str, new Downloader.FinishedCallback() { // from class: com.taobao.android.riverlogger.inspector.InspectorNativeAgent.2
            @Override // com.taobao.android.riverlogger.inspector.Downloader.FinishedCallback
            public void finished(int i, Downloader downloader) {
                HashMap map = new HashMap();
                Map<String, List<String>> map2 = downloader.header;
                if (map2 != null) {
                    for (Map.Entry<String, List<String>> entry : map2.entrySet()) {
                        List<String> value = entry.getValue();
                        if (!value.isEmpty()) {
                            map.put(entry.getKey(), value.get(0));
                        }
                    }
                }
                InspectorNativeAgent.callbackResponseNative(j, downloader.statusCode, map, downloader.contentData(), downloader.errorCode, downloader.errorMsg);
            }
        });
    }

    @CalledByNative
    public static void sessionClosed(Object obj, String str) {
        ((InspectorAgent) obj).sessionClosed(str);
    }

    @CalledByNative
    public static void sessionOpened(Object obj, String str) {
        ((InspectorAgent) obj).sessionOpened(str);
    }

    public static void setConnected(boolean z, boolean z2) {
        SoLoader.loadSO();
        setConnectedNative(z, z2);
    }

    private static native void setConnectedNative(boolean z, boolean z2);

    public static void updateEnabled(@Nullable Set<String> set) {
        SoLoader.loadSO();
        updateEnabledNative(set);
    }

    private static native void updateEnabledNative(@Nullable Set<String> set);

    public static void updatePlugins(@NonNull String str, @Nullable String str2) {
        SoLoader.loadSO();
        updatePluginsNative(str, str2);
    }

    private static native void updatePluginsNative(@NonNull String str, @Nullable String str2);

    public static void updateSessionInfo(long j, @NonNull String str, @Nullable String str2) {
        SoLoader.loadSO();
        updateSessionInfoNative(j, str, str2);
    }

    private static native void updateSessionInfoNative(long j, @NonNull String str, @Nullable String str2);
}
