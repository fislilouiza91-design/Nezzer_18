package jp1;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.kit.lock.AsyncToSyncLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements dp1.g.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ MessageDO a;
    public final /* synthetic */ c.a b;
    public final /* synthetic */ AsyncToSyncLock c;

    public b(MessageDO messageDO, c.a aVar, AsyncToSyncLock asyncToSyncLock) {
        this.a = messageDO;
        this.b = aVar;
        this.c = asyncToSyncLock;
    }

    @Override // dp1.g.a
    public final void a(Object obj, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "617747565")) {
            iSurgeon.surgeon$dispatch("617747565", new Object[]{this, str, str2, obj});
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            onError("-1", null, obj);
            return;
        }
        try {
            JSONObject object = JSON.parseObject(this.a.templateData);
            object.put(str, str2);
            this.a.templateData = JSON.toJSONString(object);
            this.b.a = true;
            this.c.tryNotify();
        } catch (Exception unused) {
            onError("-1", null, obj);
        }
    }

    @Override // dp1.g.a
    public final void onError(String str, String str2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "940086472")) {
            iSurgeon.surgeon$dispatch("940086472", new Object[]{this, str, str2, obj});
        } else {
            this.c.tryNotify();
        }
    }
}
