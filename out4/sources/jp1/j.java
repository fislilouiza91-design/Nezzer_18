package jp1;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.data.model.CardType;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.kit.lock.AsyncToSyncLock;
import com.taobao.message.kit.monitor.MsgKitTimeUtil;
import com.taobao.message.ripple.datasource.impl.sendmessage.ISendMessageHook;
import dp1.m;
import java.io.File;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j implements ISendMessageHook<List<MessageDO>, CallContext> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public class a implements dp1.g.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ JSONObject a;
        public final /* synthetic */ String b;
        public final /* synthetic */ b c;
        public final /* synthetic */ CountDownLatch d;
        public final /* synthetic */ int e;
        public final /* synthetic */ String f;

        public a(JSONObject jSONObject, String str, b bVar, CountDownLatch countDownLatch, int i, String str2) {
            this.a = jSONObject;
            this.b = str;
            this.c = bVar;
            this.d = countDownLatch;
            this.e = i;
            this.f = str2;
        }

        @Override // dp1.g.a
        public final void a(Object obj, String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "462871758")) {
                iSurgeon.surgeon$dispatch("462871758", new Object[]{this, str, str2, obj});
            } else {
                if (TextUtils.isEmpty(str2)) {
                    onError("-1", null, obj);
                    return;
                }
                this.a.put(this.b, str2);
                this.c.a = true;
                this.d.countDown();
            }
        }

        @Override // dp1.g.a
        public final void onError(String str, String str2, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1804205719")) {
                iSurgeon.surgeon$dispatch("-1804205719", new Object[]{this, str, str2, obj});
                return;
            }
            int i = this.e;
            if (i <= 0) {
                this.d.countDown();
            } else {
                j.this.b(this.f, this.b, this.a, this.c, this.d, i - 1);
            }
        }
    }

    public static class b {
        public volatile boolean a = false;
    }

    public static int[] a(j jVar, int i, int i2, int i3) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1309684643")) {
            return (int[]) iSurgeon.surgeon$dispatch("-1309684643", new Object[]{jVar, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
        }
        if (i2 > 480 || i > 480) {
            if (i2 < i) {
                i = (i * 480) / i2;
                i2 = 480;
            } else {
                i2 = (i2 * 480) / i;
                i = 480;
            }
        }
        if (i3 > 1000000) {
            i3 = CardType.OFFICIAL_MESSAGE_SYSTEM_TEXT;
        }
        return new int[]{i, i2, i3};
    }

    public final void b(@NonNull String str, @NonNull String str2, @NonNull JSONObject jSONObject, @NonNull b bVar, @NonNull CountDownLatch countDownLatch, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1614625612")) {
            iSurgeon.surgeon$dispatch("1614625612", new Object[]{this, str, str2, jSONObject, bVar, countDownLatch, Integer.valueOf(i)});
        } else {
            ((dp1.g) m.a().b(dp1.g.class)).f(str, new a(jSONObject, str2, bVar, countDownLatch, i, str));
        }
    }

    public final Object hookBeforeSaveToLocalDB(@NonNull Object obj, @NonNull Object obj2, Map map) {
        List list = (List) obj;
        CallContext callContext = (CallContext) obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-674907048") ? (List) iSurgeon.surgeon$dispatch("-674907048", new Object[]{this, list, callContext, map}) : list;
    }

    public final Object hookBeforeSendRemote(@NonNull Object obj, @NonNull Object obj2, Map map) {
        String[] strArr;
        List<MessageDO> list = (List) obj;
        CallContext callContext = (CallContext) obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1075807625")) {
            return (List) iSurgeon.surgeon$dispatch("-1075807625", new Object[]{this, list, callContext, map});
        }
        LinkedList linkedList = new LinkedList();
        for (MessageDO messageDO : list) {
            Map<String, String> map2 = messageDO.localData;
            String strValueOf = String.valueOf(map2.get("localVideoPath"));
            if (!TextUtils.isEmpty(strValueOf) && !TextUtils.isEmpty(strValueOf)) {
                JSONObject object = JSON.parseObject(messageDO.templateData);
                String[] strArr2 = new String[1];
                b bVar = new b();
                AsyncToSyncLock asyncToSyncLock = new AsyncToSyncLock();
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1224182852")) {
                    iSurgeon2.surgeon$dispatch("1224182852", new Object[]{this, strValueOf, object, strArr2, bVar, asyncToSyncLock});
                    strArr = strArr2;
                } else {
                    strArr = strArr2;
                    t3.b.f(1, new i(this, asyncToSyncLock, strValueOf, strArr, bVar));
                }
                asyncToSyncLock.tryWait(120L);
                if (bVar.a) {
                    String str = strArr[0];
                    String strValueOf2 = String.valueOf(map2.get("localPreviewImagePath"));
                    map2.put("localVideoPath", str);
                    b bVar2 = new b();
                    b bVar3 = new b();
                    CountDownLatch countDownLatch = new CountDownLatch(2);
                    long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
                    b(str, "videoUrl", object, bVar2, countDownLatch, 1);
                    b(strValueOf2, "imgUrl", object, bVar3, countDownLatch, 1);
                    try {
                        countDownLatch.await();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    messageDO.templateData = JSON.toJSONString(object);
                    if (bVar2.a && bVar3.a) {
                        map.put("uploadTime", Long.valueOf(MsgKitTimeUtil.getCurrentTimeStamp() - currentTimeStamp));
                        map.put("uploadSize", Long.valueOf(new File(str).length()));
                        linkedList.add(messageDO);
                    }
                }
            }
        }
        return linkedList;
    }

    public final Object hookBeforeUpdateRemoteData(@NonNull Object obj, @NonNull Object obj2, Map map) {
        List list = (List) obj;
        CallContext callContext = (CallContext) obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "347073026") ? (List) iSurgeon.surgeon$dispatch("347073026", new Object[]{this, list, callContext, map}) : list;
    }
}
