package com.taobao.tao.powermsg.outter;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.standardmodal.WVStandardEventCenter;
import android.taobao.windvane.webview.h;
import android.util.Base64;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.message.ripple.constant.RippleMonitorConstants;
import com.taobao.tao.powermsg.common.CountPowerMessage;
import com.taobao.tao.powermsg.common.IPowerMsgCallback;
import com.taobao.tao.powermsg.common.IPowerMsgDispatcher;
import com.taobao.tao.powermsg.common.JoinPowerMessage;
import com.taobao.tao.powermsg.common.PowerMessage;
import com.taobao.tao.powermsg.common.PowerMsgService;
import com.taobao.tao.powermsg.common.TextPowerMessage;
import com.taobao.tao.powermsg.common.protocol.sysData.nano.SysBizV1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PowerMsg4WW extends WVApiPlugin {
    public static final String CHANNEL = "windvane";
    public static final String EVENT_DISPATCH = "powermsg.dispatch";
    public static final String KEY_BIZ = "bizCode";
    public static final String KEY_CODE = "errorCode";
    public static final String KEY_CONTEXT = "context";
    public static final String KEY_DATA = "data";
    public static final String KEY_DUP = "needAck";
    public static final String KEY_FROM = "from";
    public static final String KEY_FULL_TAGS = "sendFullTags";
    public static final String KEY_ID = "messageId";
    public static final String KEY_INDEX = "index";
    public static final String KEY_INFO = "info";
    public static final String KEY_MESSAGE = "message";
    public static final String KEY_MODE = "mode";
    public static final String KEY_PARAM = "param";
    public static final String KEY_PRIORITY = "priority";
    public static final String KEY_QOS = "Qos";
    public static final String KEY_SIZE = "pageSize";
    private static final String KEY_TAG = "bizTag";
    public static final String KEY_TAGS = "tags";
    public static final String KEY_TIMESTAMP = "timestamp";
    public static final String KEY_TO = "to";
    public static final String KEY_TOPIC = "topic";
    public static final String KEY_TYPE = "subType";
    public static final String KEY_USER = "userId";
    public static final String MODULE = "powermsg";
    private static final String TAG = "MESSAGES_4WW";
    private Dispatcher dispatcher;
    private h webView;

    public class Dispatcher implements IPowerMsgDispatcher {
        private Dispatcher() {
        }

        @Override // com.taobao.tao.powermsg.common.IPowerMsgDispatcher
        public void onDispatch(PowerMessage powerMessage) {
            if (PowerMsg4WW.this.webView == null) {
                return;
            }
            String str = powerMessage.topic;
            WVStandardEventCenter.postNotificationToJS(PowerMsg4WW.this.webView, PowerMsg4WW.EVENT_DISPATCH, new JSONObject(powerMessage) { // from class: com.taobao.tao.powermsg.outter.PowerMsg4WW.Dispatcher.1
                final /* synthetic */ PowerMessage val$msg;

                {
                    this.val$msg = powerMessage;
                    put("errorCode", 1000);
                    put("data", PowerMsg4WW.this.toMap(powerMessage));
                }
            }.toString());
        }

        @Override // com.taobao.tao.powermsg.common.IPowerMsgDispatcher
        public void onError(int i, Object obj) {
            if (PowerMsg4WW.this.webView == null) {
                return;
            }
            WVStandardEventCenter.postNotificationToJS(PowerMsg4WW.this.webView, PowerMsg4WW.EVENT_DISPATCH, new JSONObject(i, obj) { // from class: com.taobao.tao.powermsg.outter.PowerMsg4WW.Dispatcher.2
                final /* synthetic */ int val$code;
                final /* synthetic */ Object val$param;

                {
                    this.val$code = i;
                    this.val$param = obj;
                    put("errorCode", Integer.valueOf(i));
                    put("data", obj);
                }
            }.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void invoke(int i, Map<String, Object> map, String str, WVCallBackContext wVCallBackContext) {
        wVCallBackContext.success(new JSONObject(i, map, str) { // from class: com.taobao.tao.powermsg.outter.PowerMsg4WW.10
            final /* synthetic */ String val$context;
            final /* synthetic */ Map val$map;
            final /* synthetic */ int val$result;

            {
                this.val$result = i;
                this.val$map = map;
                this.val$context = str;
                put("errorCode", Integer.valueOf(i));
                put("data", map);
                put("context", str);
            }
        }.toString());
    }

    public void count(int i, String str, boolean z, Map<String, Double> map, final String str2, final WVCallBackContext wVCallBackContext) {
        PowerMsgService.countValue(i, str, map, z, new IPowerMsgCallback() { // from class: com.taobao.tao.powermsg.outter.PowerMsg4WW.9
            @Override // com.taobao.tao.powermsg.common.IPowerMsgCallback
            public void onResult(int i2, Map<String, Object> map2, Object... objArr) {
                PowerMsg4WW.this.invoke(i2, map2, str2, wVCallBackContext);
            }
        }, str2);
    }

    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        Map<String, Object> object = JSON.parseObject(str2);
        try {
            int intValue = object.getIntValue("bizCode");
            String string = object.getString("topic");
            String string2 = object.getString("context");
            if ("registerCallback".equals(str)) {
                registerCallback(intValue, wVCallBackContext);
                return true;
            }
            if ("multiRegisterCallback".equals(str)) {
                multiRegisterCallback(intValue, wVCallBackContext);
                return true;
            }
            if ("setMsgFetchMode".equals(str)) {
                setMsgFetchMode(intValue, string, object.getIntValue("mode"));
                return true;
            }
            if ("subscribeByTag".equals(str)) {
                subscribeByTag(intValue, string, object.getString("from"), object.getString("bizTag"), string2, wVCallBackContext);
                return true;
            }
            if ("unSubscribeByTag".equals(str)) {
                unSubscribeByTag(intValue, string, object.getString("from"), object.getString("bizTag"), string2, wVCallBackContext);
                return true;
            }
            if ("multiSubscribeByTag".equals(str)) {
                multiSubscribeByTag(intValue, string, object.getString("from"), object.getString("bizTag"), string2, wVCallBackContext);
                return true;
            }
            if ("multiUnSubscribeByTag".equals(str)) {
                try {
                    multiUnSubscribeByTag(intValue, string, object.getString("from"), object.getString("bizTag"), string2, wVCallBackContext);
                    return true;
                } catch (Exception e) {
                    e = e;
                    e.printStackTrace();
                    return false;
                }
            }
            if ("sendMessage".equals(str)) {
                sendMessage(intValue, object, string2, wVCallBackContext);
                return true;
            }
            if ("sendTextMessage".equals(str)) {
                sendTextMessage(intValue, object, string2, wVCallBackContext);
                return true;
            }
            if ("requestTopicUserList".equals(str)) {
                requestTopicUserList(intValue, string, object.getIntValue(KEY_INDEX), object.getIntValue(KEY_SIZE), string2, wVCallBackContext);
                return true;
            }
            if ("requestTopicStatus".equals(str)) {
                requestTopicStatus(intValue, string, string2, wVCallBackContext);
                return true;
            }
            if (!RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT.equals(str)) {
                return false;
            }
            JSONObject jSONObject = object.getJSONObject("param");
            HashMap map = new HashMap();
            for (Map.Entry entry : jSONObject.entrySet()) {
                map.put(entry.getKey(), Double.valueOf(Double.parseDouble(entry.getValue().toString())));
            }
            count(intValue, string, object.getBooleanValue("needAck"), map, string2, wVCallBackContext);
            return true;
        } catch (Exception e2) {
            e = e2;
        }
    }

    public PowerMessage fromMap(int i, int i2, Map<String, Object> map) {
        PowerMessage powerMessage;
        TextPowerMessage textPowerMessage;
        if (map == null) {
            map = new HashMap<>();
        }
        PowerMessage powerMessage2 = new PowerMessage();
        if (i == 101) {
            textPowerMessage = new TextPowerMessage();
            textPowerMessage.text = (String) map.get("message");
            Object obj = map.get("param");
            if (obj instanceof JSONObject) {
                powerMessage = textPowerMessage;
                HashMap map2 = new HashMap();
                for (Map.Entry entry : ((JSONObject) obj).entrySet()) {
                    map2.put(entry.getKey(), (String) entry.getValue());
                }
                textPowerMessage.value = map2;
                powerMessage = textPowerMessage;
            }
        } else {
            Integer num = (Integer) map.get("subType");
            if (num != null) {
                powerMessage = powerMessage2;
                powerMessage2.type = num.intValue();
                powerMessage = powerMessage2;
            }
        }
        powerMessage = powerMessage2;
        powerMessage = textPowerMessage;
        powerMessage.bizCode = i2;
        powerMessage.topic = (String) map.get("topic");
        powerMessage.userId = (String) map.get("userId");
        powerMessage.from = (String) map.get("from");
        powerMessage.to = (String) map.get("to");
        Boolean bool = (Boolean) map.get("sendFullTags");
        if (bool != null) {
            powerMessage.sendFullTags = bool.booleanValue();
        }
        List list = (List) map.get("tags");
        if (list != null) {
            powerMessage.tags = (String[]) list.toArray(new String[list.size()]);
        }
        Integer num2 = (Integer) map.get("Qos");
        if (num2 != null) {
            powerMessage.qosLevel = num2.intValue();
        }
        Integer num3 = (Integer) map.get("priority");
        if (num3 != null) {
            powerMessage.priority = num3.intValue();
        }
        Boolean bool2 = (Boolean) map.get("needAck");
        if (bool2 != null) {
            powerMessage.needAck = bool2.booleanValue();
        }
        String str = (String) map.get("data");
        if (str != null) {
            powerMessage.data = Base64.decode(str, 2);
        }
        return powerMessage;
    }

    public void multiRegisterCallback(int i, WVCallBackContext wVCallBackContext) {
        registerCallback(i, wVCallBackContext);
    }

    public void multiSubscribeByTag(int i, String str, String str2, String str3, final String str4, final WVCallBackContext wVCallBackContext) {
        Dispatcher dispatcher = new Dispatcher();
        this.dispatcher = dispatcher;
        PowerMsgService.registerDispatcher(i, CHANNEL, dispatcher);
        PowerMsgService.subscribe(i, str, CHANNEL, str2, str3, new IPowerMsgCallback() { // from class: com.taobao.tao.powermsg.outter.PowerMsg4WW.3
            @Override // com.taobao.tao.powermsg.common.IPowerMsgCallback
            public void onResult(int i2, Map<String, Object> map, Object... objArr) {
                PowerMsg4WW.this.invoke(i2, map, str4, wVCallBackContext);
            }
        }, str4);
    }

    public void multiUnSubscribeByTag(int i, String str, String str2, String str3, final String str4, final WVCallBackContext wVCallBackContext) {
        PowerMsgService.unSubscribe(i, str, CHANNEL, str2, str3, new IPowerMsgCallback() { // from class: com.taobao.tao.powermsg.outter.PowerMsg4WW.4
            @Override // com.taobao.tao.powermsg.common.IPowerMsgCallback
            public void onResult(int i2, Map<String, Object> map, Object... objArr) {
                PowerMsg4WW.this.invoke(i2, map, str4, wVCallBackContext);
            }
        }, str4);
        this.dispatcher = null;
    }

    public void registerCallback(int i, WVCallBackContext wVCallBackContext) {
        this.webView = wVCallBackContext.getWebview();
    }

    public void requestTopicStatus(int i, String str, final String str2, final WVCallBackContext wVCallBackContext) {
        PowerMsgService.sendRequest(i, str, 402, 0, 0, new IPowerMsgCallback() { // from class: com.taobao.tao.powermsg.outter.PowerMsg4WW.8
            @Override // com.taobao.tao.powermsg.common.IPowerMsgCallback
            public void onResult(int i2, Map<String, Object> map, Object... objArr) {
                HashMap map2 = new HashMap();
                if (i2 == 1000 && map != null) {
                    Object obj = map.get("data");
                    if (obj instanceof SysBizV1.TopicStat) {
                        SysBizV1.TopicStat topicStat = (SysBizV1.TopicStat) obj;
                        int i3 = topicStat.totalNum;
                        map2.put("visitNum", Integer.valueOf(topicStat.visitNum));
                        map2.put("onlineNum", Integer.valueOf(topicStat.onlineNum));
                        map2.put("totalNum", Integer.valueOf(topicStat.totalNum));
                        map2.put("msgNum", Integer.valueOf(topicStat.msgNum));
                        map2.put("digNum", Integer.valueOf(topicStat.digNum));
                    }
                }
                wVCallBackContext.success(new JSONObject(i2, map2) { // from class: com.taobao.tao.powermsg.outter.PowerMsg4WW.8.1
                    final /* synthetic */ HashMap val$data;
                    final /* synthetic */ int val$result;

                    {
                        this.val$result = i2;
                        this.val$data = map2;
                        put("errorCode", Integer.valueOf(i2));
                        put("status", map2);
                        put("context", str2);
                    }
                }.toString());
            }
        }, str2);
    }

    public void requestTopicUserList(int i, String str, int i2, int i3, final String str2, final WVCallBackContext wVCallBackContext) {
        PowerMsgService.sendRequest(i, str, 403, i2, i3, new IPowerMsgCallback() { // from class: com.taobao.tao.powermsg.outter.PowerMsg4WW.7
            @Override // com.taobao.tao.powermsg.common.IPowerMsgCallback
            public void onResult(int i4, Map<String, Object> map, Object... objArr) {
                ArrayList arrayList = new ArrayList();
                if (i4 == 1000 && map != null) {
                    Object obj = map.get("data");
                    if (obj instanceof SysBizV1.TopicUser) {
                        for (SysBizV1.TopicUser.User user : ((SysBizV1.TopicUser) obj).user) {
                            HashMap map2 = new HashMap();
                            map2.put("userId", user.userId);
                            map2.put("nick", user.nick);
                            map2.put("addTime", Long.valueOf(user.addTime));
                            arrayList.add(map2);
                        }
                    }
                }
                wVCallBackContext.success(new JSONObject(i4, arrayList) { // from class: com.taobao.tao.powermsg.outter.PowerMsg4WW.7.1
                    final /* synthetic */ List val$data;
                    final /* synthetic */ int val$result;

                    {
                        this.val$result = i4;
                        this.val$data = arrayList;
                        put("errorCode", Integer.valueOf(i4));
                        put("users", arrayList.toArray());
                        put("context", str2);
                    }
                }.toString());
            }
        }, str2);
    }

    public void sendMessage(int i, Map<String, Object> map, final String str, final WVCallBackContext wVCallBackContext) {
        PowerMsgService.sendMessage(i, fromMap(0, i, map), new IPowerMsgCallback() { // from class: com.taobao.tao.powermsg.outter.PowerMsg4WW.5
            @Override // com.taobao.tao.powermsg.common.IPowerMsgCallback
            public void onResult(int i2, Map<String, Object> map2, Object... objArr) {
                PowerMsg4WW.this.invoke(i2, map2, str, wVCallBackContext);
            }
        }, str);
    }

    public void sendTextMessage(int i, Map<String, Object> map, final String str, final WVCallBackContext wVCallBackContext) {
        PowerMsgService.sendText(i, (TextPowerMessage) fromMap(101, i, map), new IPowerMsgCallback() { // from class: com.taobao.tao.powermsg.outter.PowerMsg4WW.6
            @Override // com.taobao.tao.powermsg.common.IPowerMsgCallback
            public void onResult(int i2, Map<String, Object> map2, Object... objArr) {
                PowerMsg4WW.this.invoke(i2, map2, str, wVCallBackContext);
            }
        }, str);
    }

    public void setMsgFetchMode(int i, String str, int i2) {
        PowerMsgService.setMsgFetchMode(i, str, i2);
    }

    public void subscribeByTag(int i, String str, String str2, String str3, final String str4, final WVCallBackContext wVCallBackContext) {
        Dispatcher dispatcher = new Dispatcher();
        this.dispatcher = dispatcher;
        PowerMsgService.registerDispatcher(i, dispatcher);
        PowerMsgService.subscribe(i, str, str2, str3, new IPowerMsgCallback() { // from class: com.taobao.tao.powermsg.outter.PowerMsg4WW.1
            @Override // com.taobao.tao.powermsg.common.IPowerMsgCallback
            public void onResult(int i2, Map<String, Object> map, Object... objArr) {
                PowerMsg4WW.this.invoke(i2, map, str4, wVCallBackContext);
            }
        }, str4);
    }

    public Map<String, Object> toMap(PowerMessage powerMessage) {
        return new HashMap<String, Object>(powerMessage) { // from class: com.taobao.tao.powermsg.outter.PowerMsg4WW.11
            final /* synthetic */ PowerMessage val$msg;

            {
                this.val$msg = powerMessage;
                put("subType", Integer.valueOf(powerMessage.type));
                put("messageId", powerMessage.messageId);
                put("priority", Integer.valueOf(powerMessage.priority));
                put("Qos", Integer.valueOf(powerMessage.qosLevel));
                put("sendFullTags", Boolean.valueOf(powerMessage.sendFullTags));
                put("tags", powerMessage.tags);
                put("userId", powerMessage.userId);
                put("needAck", Boolean.valueOf(powerMessage.needAck));
                put("bizCode", Integer.valueOf(powerMessage.bizCode));
                put("topic", powerMessage.topic);
                put("from", powerMessage.from);
                put("to", powerMessage.to);
                put("timestamp", Long.valueOf(powerMessage.timestamp));
                int i = powerMessage.type;
                if (i == 101) {
                    put("message", ((TextPowerMessage) powerMessage).text);
                    put("param", ((TextPowerMessage) powerMessage).value);
                    return;
                }
                if (i == 102) {
                    put("info", ((CountPowerMessage) powerMessage).value);
                    return;
                }
                if (i != 103) {
                    put("data", Base64.encodeToString(powerMessage.data, 2));
                    return;
                }
                JoinPowerMessage joinPowerMessage = (JoinPowerMessage) powerMessage;
                put("totalCount", Integer.valueOf(joinPowerMessage.totalCount));
                put("onlineCount", Integer.valueOf(joinPowerMessage.onlineCount));
                put("addUsers", joinPowerMessage.addUsers);
                put("pageViewCount", Long.valueOf(joinPowerMessage.pageViewCount));
            }
        };
    }

    public void unSubscribeByTag(int i, String str, String str2, String str3, final String str4, final WVCallBackContext wVCallBackContext) {
        PowerMsgService.unSubscribe(i, str, str2, str3, new IPowerMsgCallback() { // from class: com.taobao.tao.powermsg.outter.PowerMsg4WW.2
            @Override // com.taobao.tao.powermsg.common.IPowerMsgCallback
            public void onResult(int i2, Map<String, Object> map, Object... objArr) {
                PowerMsg4WW.this.invoke(i2, map, str4, wVCallBackContext);
            }
        }, str4);
        this.dispatcher = null;
    }
}
