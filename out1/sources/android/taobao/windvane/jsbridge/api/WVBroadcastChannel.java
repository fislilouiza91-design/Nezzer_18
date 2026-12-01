package android.taobao.windvane.jsbridge.api;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.weaver.broadcast.MessageCallback;
import com.taobao.weaver.broadcast.MessageChannel;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVBroadcastChannel extends WVApiPlugin {
    private static final String CHANNEL_INSTANCE_ID = "instanceId";
    private static final String CHANNEL_KEY = "name";
    private static final String CHANNEL_MESSAGE = "message";
    private static final String KEY_MESSAGE = "message";
    private static final String KEY_RESULT = "result";
    private Map<String, MessageChannel> messageTokenChannels = new HashMap();

    public class a implements MessageCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WVCallBackContext f485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f486b;

        public a(WVCallBackContext wVCallBackContext, String str) {
            this.f485a = wVCallBackContext;
            this.f486b = str;
        }

        public final void onMessage(Object obj) {
            WVCallBackContext wVCallBackContext = this.f485a;
            if (wVCallBackContext != null) {
                wVCallBackContext.fireEvent("Broadcast.Message." + this.f486b, JSON.toJSONString(obj));
            }
        }
    }

    private void onMessage(JSONObject jSONObject, WVCallBackContext wVCallBackContext) {
        if (this.messageTokenChannels == null) {
            return;
        }
        String string = jSONObject.getString(CHANNEL_INSTANCE_ID);
        if (TextUtils.isEmpty(string)) {
            if (wVCallBackContext != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(KEY_RESULT, (Object) "-1");
                jSONObject2.put("message", (Object) "channel token empty error");
                wVCallBackContext.error(jSONObject2.toJSONString());
                return;
            }
            return;
        }
        MessageChannel messageChannel = this.messageTokenChannels.get(string);
        if (messageChannel != null) {
            messageChannel.setCallback(new a(wVCallBackContext, string));
        } else if (wVCallBackContext != null) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(KEY_RESULT, (Object) "-1");
            jSONObject3.put("message", (Object) "channel token not exist");
            wVCallBackContext.error(jSONObject3.toJSONString());
        }
    }

    public void closeChannel(JSONObject jSONObject) {
        if (jSONObject == null || this.messageTokenChannels == null) {
            return;
        }
        MessageChannel messageChannelRemove = this.messageTokenChannels.remove(jSONObject.getString(CHANNEL_INSTANCE_ID));
        if (messageChannelRemove != null) {
            messageChannelRemove.close();
        }
    }

    public void createChannel(JSONObject jSONObject, WVCallBackContext wVCallBackContext) {
        if (wVCallBackContext == null || wVCallBackContext.getWebview().getContext() == null || jSONObject == null || TextUtils.isEmpty(jSONObject.getString("name")) || TextUtils.isEmpty(jSONObject.getString(CHANNEL_INSTANCE_ID))) {
            wVCallBackContext.error(new WVResult(b.b(KEY_RESULT, "-1", "message", "channel args error").toJSONString()));
            return;
        }
        synchronized (this) {
            try {
                if (this.messageTokenChannels == null) {
                    this.messageTokenChannels = new HashMap();
                }
                String string = jSONObject.getString("name");
                String string2 = jSONObject.getString(CHANNEL_INSTANCE_ID);
                if (this.messageTokenChannels.get(string2) != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(KEY_RESULT, (Object) "-1");
                    jSONObject2.put("message", (Object) "channel error token has been used");
                    wVCallBackContext.error(jSONObject2.toJSONString());
                    return;
                }
                this.messageTokenChannels.put(string2, new MessageChannel(wVCallBackContext.getWebview().getContext(), string, (MessageCallback) null));
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(KEY_RESULT, (Object) SplashScreen.track.spmD);
                jSONObject3.put("message", (Object) "channel create success");
                wVCallBackContext.success(jSONObject3.toJSONString());
                onMessage(jSONObject, wVCallBackContext);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        try {
            JSONObject object = JSON.parseObject(str2);
            if ("createChannel".equals(str)) {
                createChannel(object, wVCallBackContext);
            } else if ("closeChannel".equals(str)) {
                closeChannel(object);
            } else {
                if (!"postMessage".equals(str)) {
                    return false;
                }
                postMessage(object, wVCallBackContext);
            }
            return true;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return true;
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void onDestroy() {
        Map<String, MessageChannel> map = this.messageTokenChannels;
        if (map != null) {
            for (Map.Entry<String, MessageChannel> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().close();
                }
            }
            this.messageTokenChannels.clear();
        }
        super.onDestroy();
    }

    public void postMessage(JSONObject jSONObject, WVCallBackContext wVCallBackContext) {
        if (this.messageTokenChannels == null) {
            return;
        }
        if (TextUtils.isEmpty(jSONObject.getString(CHANNEL_INSTANCE_ID)) || !jSONObject.containsKey("message")) {
            if (wVCallBackContext != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(KEY_RESULT, (Object) "-1");
                jSONObject2.put("message", (Object) "post message args error");
                wVCallBackContext.error(jSONObject2.toJSONString());
                return;
            }
            return;
        }
        String string = jSONObject.getString(CHANNEL_INSTANCE_ID);
        Object obj = jSONObject.get("message");
        MessageChannel messageChannel = this.messageTokenChannels.get(string);
        if (messageChannel == null) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(KEY_RESULT, (Object) "-1");
            jSONObject3.put("message", (Object) "channel token not exist");
            wVCallBackContext.error(jSONObject3.toJSONString());
            return;
        }
        messageChannel.postMessage(obj);
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put(KEY_RESULT, (Object) SplashScreen.track.spmD);
        jSONObject4.put("message", (Object) "post message success");
        wVCallBackContext.success(jSONObject4.toJSONString());
    }
}
