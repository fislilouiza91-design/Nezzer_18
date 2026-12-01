package com.taobao.android.riverlogger.inspector;

import androidx.annotation.NonNull;
import com.taobao.android.riverlogger.RVLInfo;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLogInterface;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class ChannelLog implements RVLLogInterface {
    private static final String LogExtName = "ext";
    private static final String LogLevelName = "level";
    private static final String LogMethodName = "Dev.log";
    private static final String LogModuleName = "module";
    private static final String LogTimeName = "time";
    public static final ChannelLog instance = new ChannelLog();
    private static final AtomicBoolean clientRestarted = new AtomicBoolean(true);

    @Override // com.taobao.android.riverlogger.RVLLogInterface
    public void log(@NonNull RVLInfo rVLInfo) {
        Channel channelCurrent = ChannelManager.current();
        if (channelCurrent == null) {
            return;
        }
        if (clientRestarted.compareAndSet(true, false)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("level", "Error");
                jSONObject.put("module", "LOGGER/CLIENT_RESTART_MARK");
                jSONObject.put("time", System.currentTimeMillis());
            } catch (JSONException unused) {
            }
            channelCurrent.sendMessage(LogMethodName, (String) null, jSONObject, MessagePriority.Normal, (CommandCallback) null);
        }
        if (!rVLInfo.isStructured) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("level", rVLInfo.level.toString());
                jSONObject2.put("module", rVLInfo.module);
                jSONObject2.put("time", System.currentTimeMillis());
                jSONObject2.put(LogExtName, rVLInfo.getMessage());
            } catch (JSONException unused2) {
            }
            channelCurrent.sendMessage(LogMethodName, (String) null, jSONObject2, MessagePriority.Low, (CommandCallback) null);
            return;
        }
        channelCurrent.sendMessage(LogMethodName, (String) null, "{\"level\":\"" + rVLInfo.level + "\",\"module\":\"" + rVLInfo.module + "\"," + rVLInfo.getMessage().substring(1), MessagePriority.Low, (CommandCallback) null);
    }

    @Override // com.taobao.android.riverlogger.RVLLogInterface
    public RVLLevel logLevel() {
        return ChannelManager.current() != null ? RVLLevel.Verbose : RVLLevel.Off;
    }
}
