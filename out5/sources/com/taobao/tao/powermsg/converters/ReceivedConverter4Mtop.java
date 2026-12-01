package com.taobao.tao.powermsg.converters;

import android.util.Base64;
import com.taobao.powermsg.common.protocol.MsgSubType;
import com.taobao.powermsg.common.protocol.body.nano.BodyV1;
import com.taobao.tao.messagekit.base.model.BaseConnection;
import com.taobao.tao.messagekit.base.monitor.MonitorManager;
import com.taobao.tao.messagekit.base.network.MtopConnection;
import com.taobao.tao.messagekit.base.network.NetworkManager;
import com.taobao.tao.messagekit.core.Contants.Constant;
import com.taobao.tao.messagekit.core.model.Ack;
import com.taobao.tao.messagekit.core.model.BaseMessage;
import com.taobao.tao.messagekit.core.model.Package;
import com.taobao.tao.messagekit.core.utils.MsgLog;
import com.taobao.tao.powermsg.Utils;
import com.taobao.tao.powermsg.common.PowerMessage;
import com.taobao.tao.powermsg.common.protocol.sysData.nano.SysBizV1;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.observable.r;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import uu1.l;
import uu1.o;
import yu1.g;
import yu1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ReceivedConverter4Mtop implements BaseConnection.Converter2Msg<BaseConnection.Received<byte[]>, List<Package>> {
    private static final String TAG = "ReceivedConverter4Mtop";

    @Override // com.taobao.tao.messagekit.base.model.BaseConnection.Converter2Msg, uu1.p
    public /* bridge */ /* synthetic */ o apply(l lVar) {
        return apply((l<BaseConnection.Received<byte[]>>) lVar);
    }

    @Override // com.taobao.tao.messagekit.base.model.BaseConnection.Converter2Msg
    public Ack convertResponse(int i, Map<String, Object> map) {
        SysBizV1.TopicStat topicStat;
        SysBizV1.TopicUser topicUser;
        String strOptString;
        SysBizV1.PullMsgInfo pullMsgInfo;
        BaseConnection connection;
        BodyV1.Subscribe subscribe;
        String str = null;
        if (map == null) {
            return null;
        }
        final Ack ackCreate = Ack.create();
        ackCreate.body = map.get("body");
        ackCreate.data = map.get("data");
        Object obj = map.get(Constant.KEY_MQTT_TYPE);
        Object obj2 = map.get(Constant.KEY_SUBTYPE);
        try {
            if (obj instanceof Integer) {
                int iIntValue = ((Integer) obj).intValue();
                ackCreate.msgType = iIntValue;
                if (iIntValue == 8 || iIntValue == 10 || iIntValue == 9 || iIntValue == 11) {
                    JSONObject jSONObject = (JSONObject) ackCreate.data;
                    if (jSONObject != null) {
                        subscribe = new BodyV1.Subscribe();
                        subscribe.role = jSONObject.optInt("role");
                        subscribe.period = jSONObject.optInt("period");
                    } else {
                        subscribe = null;
                    }
                    ackCreate.data = subscribe;
                }
            }
            if (obj2 instanceof Integer) {
                ackCreate.header.subType = ((Integer) obj2).intValue();
                switch (ackCreate.header.subType) {
                    case 402:
                        JSONObject jSONObject2 = (JSONObject) ackCreate.data;
                        if (jSONObject2 != null) {
                            topicStat = new SysBizV1.TopicStat();
                            topicStat.digNum = jSONObject2.optInt("digNum");
                            topicStat.onlineNum = jSONObject2.optInt("onlineNum");
                            topicStat.msgNum = jSONObject2.optInt("msgNum");
                            topicStat.totalNum = jSONObject2.optInt("totalNum");
                            topicStat.visitNum = jSONObject2.optInt("visitNum");
                        } else {
                            topicStat = null;
                        }
                        ackCreate.data = topicStat;
                        return ackCreate;
                    case 403:
                        JSONObject jSONObject3 = (JSONObject) ackCreate.data;
                        if (jSONObject3 != null) {
                            topicUser = new SysBizV1.TopicUser();
                            JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray(MtopConnection.KEY_RESULT);
                            int length = jSONArrayOptJSONArray.length();
                            topicUser.user = new SysBizV1.TopicUser.User[length];
                            for (int i2 = 0; i2 < length; i2++) {
                                SysBizV1.TopicUser.User user = new SysBizV1.TopicUser.User();
                                JSONObject jSONObject4 = jSONArrayOptJSONArray.getJSONObject(i2);
                                user.nick = jSONObject4.optString("nick");
                                user.userId = jSONObject4.optString("userId");
                                user.addTime = jSONObject4.optLong("addTime");
                                topicUser.user[i2] = user;
                            }
                        } else {
                            topicUser = null;
                        }
                        ackCreate.data = topicUser;
                        return ackCreate;
                    case 404:
                        JSONObject jSONObject5 = (JSONObject) ackCreate.data;
                        if (jSONObject5 != null && (strOptString = jSONObject5.optString("data")) != null) {
                            new r(new r(l.f(strOptString), new h<String, BaseConnection.Received<byte[]>>() { // from class: com.taobao.tao.powermsg.converters.ReceivedConverter4Mtop.4
                                @Override // yu1.h
                                public BaseConnection.Received<byte[]> apply(String str2) throws Exception {
                                    return new BaseConnection.Received<>(MonitorManager.generateMonitorId(null, null), 3, "", Base64.decode(str2, 0));
                                }
                            }).b(new ReceivedConverter()), new h<List<Package>, List<PowerMessage>>() { // from class: com.taobao.tao.powermsg.converters.ReceivedConverter4Mtop.3
                                @Override // yu1.h
                                public List<PowerMessage> apply(List<Package> list) throws Exception {
                                    ArrayList arrayList = new ArrayList();
                                    for (Package r1 : list) {
                                        if (r1.msg.type() == 1) {
                                            arrayList.add(Utils.fromBaseMessage((BaseMessage) r1.msg));
                                        }
                                    }
                                    return arrayList;
                                }
                            }).i(new g<List<PowerMessage>>() { // from class: com.taobao.tao.powermsg.converters.ReceivedConverter4Mtop.2
                                @Override // yu1.g
                                public void accept(List<PowerMessage> list) throws Exception {
                                    MsgLog.d(ReceivedConverter4Mtop.TAG, "pullHistory >", Integer.valueOf(list.size()));
                                    ackCreate.data = list;
                                }
                            }, Functions.e, Functions.c);
                            return ackCreate;
                        }
                        break;
                    case MsgSubType.reqMsg /* 405 */:
                        JSONObject jSONObject6 = (JSONObject) ackCreate.data;
                        if (jSONObject6 != null) {
                            SysBizV1.PullMsgInfo pullMsgInfo2 = new SysBizV1.PullMsgInfo();
                            pullMsgInfo2.role = jSONObject6.optInt("role");
                            pullMsgInfo2.period = jSONObject6.optInt("period");
                            pullMsgInfo2.offset = jSONObject6.optLong("offset");
                            JSONArray jSONArrayOptJSONArray2 = jSONObject6.optJSONArray("timestampList");
                            if (jSONArrayOptJSONArray2 != null) {
                                int i3 = 0;
                                while (i3 < jSONArrayOptJSONArray2.length()) {
                                    String strOptString2 = jSONArrayOptJSONArray2.getJSONObject(i3).optString("data");
                                    long jOptLong = jSONArrayOptJSONArray2.getJSONObject(i3).optLong("offset");
                                    if (strOptString2 != null && (connection = NetworkManager.getConnection(1)) != null) {
                                        connection.onReceive(new BaseConnection.Received(MonitorManager.generateMonitorId(str, str), 2, "" + jOptLong, Base64.decode(strOptString2, 0)));
                                    }
                                    i3++;
                                    str = null;
                                }
                            }
                            pullMsgInfo = pullMsgInfo2;
                        } else {
                            pullMsgInfo = null;
                        }
                        ackCreate.data = pullMsgInfo;
                        return ackCreate;
                    default:
                        break;
                }
            }
        } catch (Exception e) {
            MsgLog.e(TAG, e, new Object[0]);
        }
        return ackCreate;
    }

    @Override // com.taobao.tao.messagekit.base.model.BaseConnection.Converter2Msg, uu1.p
    public l<List<Package>> apply(l<BaseConnection.Received<byte[]>> lVar) {
        h<BaseConnection.Received<byte[]>, List<Package>> hVar = new h<BaseConnection.Received<byte[]>, List<Package>>() { // from class: com.taobao.tao.powermsg.converters.ReceivedConverter4Mtop.1
            @Override // yu1.h
            public List<Package> apply(BaseConnection.Received<byte[]> received) throws Exception {
                return ReceivedConverter.parseReceive(received.dataId, received.source, received.tag, received.data);
            }
        };
        lVar.getClass();
        return new r(lVar, hVar);
    }
}
