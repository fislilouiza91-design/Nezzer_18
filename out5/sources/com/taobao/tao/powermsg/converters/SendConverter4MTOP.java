package com.taobao.tao.powermsg.converters;

import com.alibaba.fastjson.JSONObject;
import com.taobao.tao.messagekit.base.model.BaseConnection;
import com.taobao.tao.messagekit.base.network.MtopConnection;
import com.taobao.tao.messagekit.core.Contants.Constant;
import com.taobao.tao.messagekit.core.MsgEnvironment;
import com.taobao.tao.messagekit.core.model.BaseMessage;
import com.taobao.tao.messagekit.core.model.Package;
import com.taobao.tao.messagekit.core.utils.MsgLog;
import io.reactivex.internal.functions.a;
import io.reactivex.internal.operators.observable.m;
import io.reactivex.internal.operators.observable.r;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import uu1.l;
import uu1.o;
import yu1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SendConverter4MTOP implements BaseConnection.Converter2Data<List<Package>, Map<String, Object>> {
    private static final String TAG = "SendConverter4MTOP";

    /* JADX INFO: Access modifiers changed from: private */
    public void convertByType(Map<String, Object> map, Package<BaseMessage> r5) {
        M m = r5.msg;
        if (((BaseMessage) m).msgType == 8) {
            map.put("api", "mtop.taobao.powermsg.msg.subscribe");
            return;
        }
        if (((BaseMessage) m).msgType == 10) {
            map.put("api", "mtop.taobao.powermsg.msg.unsubscribe");
            return;
        }
        if (((BaseMessage) m).type == 7) {
            map.put("api", "mtop.taobao.powermsg.monitor.ack.upload");
            map.put(MtopConnection.KEY_REQ_MODE, MtopConnection.REQ_MODE_POST);
            return;
        }
        if (((BaseMessage) m).type == 6) {
            map.put("api", "mtop.taobao.powermsg.report.report");
            return;
        }
        if (((BaseMessage) m).header.subType == 401) {
            map.put("api", "mtop.taobao.powermsg.msg.pullmsgv0");
            return;
        }
        if (((BaseMessage) m).header.subType == 404) {
            map.put("api", "mtop.taobao.powermsg.msg.pullhistorymsg");
            return;
        }
        if (((BaseMessage) m).header.subType == 405) {
            map.put("api", "mtop.taobao.powermsg.msg.pullnativemsg");
            return;
        }
        if (((BaseMessage) m).header.subType == 402) {
            map.put("api", "mtop.taobao.powermsg.msg.pulltopicstat");
            return;
        }
        if (((BaseMessage) m).header.subType == 403) {
            map.put("api", "mtop.taobao.powermsg.msg.pulltopicuserlist");
        } else if (((BaseMessage) m).type == 2) {
            map.put("api", "mtop.taobao.powermsg.msg.count");
        } else if (((BaseMessage) m).type == 1) {
            map.put("api", "mtop.taobao.powermsg.msg.sendmsg");
        }
    }

    @Override // com.taobao.tao.messagekit.base.model.BaseConnection.Converter2Data, uu1.p
    public /* bridge */ /* synthetic */ o apply(l lVar) {
        return apply((l<List<Package>>) lVar);
    }

    @Override // com.taobao.tao.messagekit.base.model.BaseConnection.Converter2Data, uu1.p
    public l<Map<String, Object>> apply(l<List<Package>> lVar) throws Exception {
        l<R> lVarE = lVar.e(new h<List<Package>, l<Package>>() { // from class: com.taobao.tao.powermsg.converters.SendConverter4MTOP.2
            @Override // yu1.h
            public l<Package> apply(List<Package> list) throws Exception {
                List<Package> list2 = list;
                a.b(list2, "source is null");
                return new m(list2);
            }
        });
        h<Package, Map<String, Object>> hVar = new h<Package, Map<String, Object>>() { // from class: com.taobao.tao.powermsg.converters.SendConverter4MTOP.1
            @Override // yu1.h
            public Map<String, Object> apply(Package r5) throws Exception {
                HashMap map = new HashMap();
                map.put(Constant.KEY_MQTT_TYPE, Integer.valueOf(((BaseMessage) r5.msg).msgType));
                map.put(Constant.KEY_MSG_TYPE, Integer.valueOf(((BaseMessage) r5.msg).type));
                map.put(Constant.KEY_SUBTYPE, Integer.valueOf(((BaseMessage) r5.msg).header.subType));
                map.put("context", r5.context);
                map.put("id", ((BaseMessage) r5.msg).getID());
                map.put(MtopConnection.KEY_DID, MsgEnvironment.deviceID);
                map.put("version", "1.0");
                SendConverter4MTOP.this.convertByType(map, r5);
                map.put("data", new JSONObject(((BaseMessage) r5.msg).toMap()).toString());
                MsgLog.i(SendConverter4MTOP.TAG, "con 1", "convert msg to map", map.get("api"));
                return map;
            }
        };
        lVarE.getClass();
        return new r(lVarE, hVar);
    }
}
