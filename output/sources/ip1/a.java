package ip1;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import ip1.a;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class a<T extends a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashMap f56523b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f56522a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f56524c = new HashMap();

    public final MessageDO a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1275212762")) {
            return (MessageDO) iSurgeon.surgeon$dispatch("-1275212762", new Object[]{this});
        }
        String jSONString = JSON.toJSONString(this.f56522a);
        MessageDO messageDO = new MessageDO();
        messageDO.conversationCode = null;
        messageDO.templateData = jSONString;
        messageDO.messageDataType = e();
        messageDO.messageData = this.f56523b;
        messageDO.localData = this.f56524c;
        HashMap map = new HashMap();
        messageDO.layoutData = map;
        map.put("card", String.valueOf(d()));
        messageDO.extendData = this.f56523b;
        return messageDO;
    }

    public final a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-839266246") ? (a) iSurgeon.surgeon$dispatch("-839266246", new Object[]{this, null}) : this;
    }

    public final a c(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1084371979")) {
            return (a) iSurgeon.surgeon$dispatch("-1084371979", new Object[]{this, map});
        }
        this.f56523b = map;
        return this;
    }

    public abstract int d();

    public abstract int e();
}
