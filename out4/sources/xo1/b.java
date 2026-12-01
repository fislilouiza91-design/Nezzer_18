package xo1;

import android.text.TextUtils;
import androidx.core.app.z;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.imsdk.g;
import com.lazada.msg.ui.util.LazadaTimeStampManager;
import com.taobao.agoo.control.data.SwitchDO;
import com.taobao.message.common.code.MessageCodeConverter;
import com.taobao.message.common.constant.EventConstants;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventChannelSupport;
import com.taobao.message.common.inter.service.event.EventListener;
import com.taobao.message.common.inter.service.type.EventType;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.core.Module;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.sessionid.SessionIdSwitch;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.ripple.datasource.dataobject.Message;
import cp1.e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import yo1.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static b f;
    public final ArrayList a;
    public g b;
    public boolean c = false;
    public final CopyOnWriteArrayList<a> d = new CopyOnWriteArrayList<>();
    public final Object e = new Object();

    public class a implements EventListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final String a;
        public final int b;
        public final String c;
        public final int e;
        public final int f;
        public final WeakReference<EventChannelSupport> h;
        public final ArrayList g = new ArrayList();
        public final long d = LazadaTimeStampManager.c().b();

        public a(String str, EventChannelSupport eventChannelSupport) {
            this.e = 30;
            this.f = 3;
            this.a = str;
            this.h = new WeakReference<>(eventChannelSupport);
            this.b = ConfigManager.getInstance().getLoginAdapter().getAccountType(str);
            this.c = ConfigManager.getInstance().getLoginAdapter().getUserId(str);
            this.e = b.a(b.this) * 1000;
            this.f = b.b(b.this);
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2121427988")) {
                iSurgeon.surgeon$dispatch("2121427988", new Object[]{this});
                return;
            }
            EventChannelSupport eventChannelSupport = this.h.get();
            if (eventChannelSupport != null) {
                eventChannelSupport.removeEventListener(this);
            }
        }

        public final void b(Message message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1555158630")) {
                iSurgeon.surgeon$dispatch("1555158630", new Object[]{this, message});
                return;
            }
            if (ConfigManager.getInstance().getUtTrackProvider() != null) {
                boolean zA = new z(Env.getApplication()).a();
                String messageId = MessageCodeConverter.getMessageId(message.getSessionCode());
                String messageId2 = MessageCodeConverter.getMessageId(message.getMessageCode());
                HashMap map = new HashMap();
                map.put(SwitchDO.JSON_CMD_ENABLEPUSH, String.valueOf(zA));
                map.put("conversationId", messageId);
                map.put(EventConstants.EVENT_KEY_MESSAGE_CODE, messageId2);
                map.put("notify_channel", "accs");
                ConfigManager.getInstance().getUtTrackProvider().commitCustomEvent("im_notification_display", map);
            }
        }

        /* JADX WARN: Code duplicated, block: B:25:0x00a0  */
        @Override // com.taobao.message.common.inter.service.event.EventListener
        public void onEvent(Event<?> event) {
            boolean z;
            Iterator it;
            char c = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-970262097")) {
                iSurgeon.surgeon$dispatch("-970262097", new Object[]{this, event});
                return;
            }
            boolean zEquals = EventType.MessageChangedTypeNew.name().equals(event.type);
            String str = this.a;
            String str2 = this.c;
            int i = this.b;
            b bVar = b.this;
            if (!zEquals || !EventConstants.EVENT_NAME_NEW_MESSAGE_FROM_SYNC.equals(event.name)) {
                if (EventType.NotificationEventType.name().equals(event.type)) {
                    MessageLog.d("MessageNotificationManager", "messageFromSync, event = " + event);
                    List<Message> list = (List) event.content;
                    if (list == null || list.isEmpty()) {
                        return;
                    }
                    for (Message message : list) {
                        if (i != message.getSenderAccountType() || !TextUtils.equals(str2, message.getSenderId())) {
                            if (bVar.f(message)) {
                                b(message);
                                e.b(message.getSessionCode(), message, str).a(message);
                            }
                        }
                    }
                    return;
                }
                return;
            }
            MessageLog.i("MessageNotificationManager", "messageFromSync, event = " + event);
            List list2 = (List) event.content;
            SessionIdDiagnostics.detail("notification_receive", "SUCCESS", "通知监听收到新消息事件，接下来执行提醒过滤", new Object[]{"rows", Integer.valueOf(list2 == null ? 0 : list2.size())});
            if (list2 == null || list2.isEmpty()) {
                return;
            }
            MessageLog.i("MessageNotificationManager", new Object[]{"messageFromSync, size = ", Integer.valueOf(list2.size())});
            if (bVar.c) {
                Object obj = event.arg1;
                if ((obj instanceof Boolean) && ((Boolean) obj).booleanValue()) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            MessageLog.i("MessageNotificationManager", "messageFromSync, first sync :" + z);
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                ContentNode contentNode = (ContentNode) it2.next();
                if (contentNode.isMessageNode() && contentNode.getEntityData() != null && (contentNode.getEntityData() instanceof Message)) {
                    Message message2 = (Message) contentNode.getEntityData();
                    if (i == message2.getSenderAccountType() && TextUtils.equals(str2, message2.getSenderId())) {
                        Object[] objArr = new Object[2];
                        objArr[c] = "filter";
                        objArr[1] = "SELF_MESSAGE";
                        SessionIdDiagnostics.detail("notification_filter", "DISCARDED", "自己发送的消息不提醒", objArr);
                    } else if (bVar.f(message2)) {
                        if (z) {
                            it = it2;
                            if (LazadaTimeStampManager.c().b() - this.d < this.e) {
                                ArrayList arrayList = this.g;
                                if (arrayList.size() >= this.f) {
                                    MessageLog.i("MessageNotificationManager", "messageFromSync, 首次启动会话push数超过3个");
                                    SessionIdDiagnostics.detail("notification_filter", "DISCARDED", "首次同步合并窗口内提醒数量达到上限", new Object[]{"filter", "FIRST_SYNC_LIMIT"});
                                } else if (arrayList.contains(message2.getSenderId())) {
                                    MessageLog.i("MessageNotificationManager", "messageFromSync, 首次启动会话id重复push");
                                    SessionIdDiagnostics.detail("notification_filter", "DISCARDED", "首次同步合并窗口内同一发送方不重复提醒", new Object[]{"filter", "FIRST_SYNC_DUPLICATE"});
                                } else {
                                    arrayList.add(message2.getSenderId());
                                }
                                it2 = it;
                                c = 0;
                            }
                            b(message2);
                            e.b(contentNode.getParentCode(), message2, str).a(message2);
                            it2 = it;
                            c = 0;
                        } else {
                            it = it2;
                        }
                        b(message2);
                        e.b(contentNode.getParentCode(), message2, str).a(message2);
                        it2 = it;
                        c = 0;
                    }
                } else {
                    it = it2;
                    it2 = it;
                    c = 0;
                }
            }
        }
    }

    public b() {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        arrayList.add(new f());
    }

    public static int a(b bVar) {
        bVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "743624529")) {
            return ((Integer) iSurgeon.surgeon$dispatch("743624529", new Object[]{bVar})).intValue();
        }
        try {
            return Integer.valueOf(ConfigManager.getInstance().getConfigurableInfoProvider().getOrangeConfig("message_push_switch", "merge_time", String.valueOf(30))).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return 30;
        }
    }

    public static int b(b bVar) {
        bVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1010786077")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1010786077", new Object[]{bVar})).intValue();
        }
        try {
            return Integer.valueOf(ConfigManager.getInstance().getConfigurableInfoProvider().getOrangeConfig("message_push_switch", "merge_count", String.valueOf(3))).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return 3;
        }
    }

    public static b d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1784794411")) {
            return (b) iSurgeon.surgeon$dispatch("1784794411", new Object[0]);
        }
        if (f == null) {
            synchronized (b.class) {
                try {
                    if (f == null) {
                        f = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f;
    }

    public final synchronized void c(yo1.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1296170200")) {
            iSurgeon.surgeon$dispatch("1296170200", new Object[]{this, cVar});
        } else {
            if (this.a.contains(cVar)) {
                return;
            }
            this.a.add(cVar);
        }
    }

    public final xo1.a e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-651344062") ? (xo1.a) iSurgeon.surgeon$dispatch("-651344062", new Object[]{this}) : this.b;
    }

    public final synchronized boolean f(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1662665519")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1662665519", new Object[]{this, message})).booleanValue();
        }
        if (this.a.isEmpty()) {
            return true;
        }
        for (yo1.c cVar : this.a) {
            if (!cVar.a(message)) {
                SessionIdDiagnostics.detail("notification_filter", "DISCARDED", "新消息被提醒规则过滤", new Object[]{"filter", cVar.getClass().getSimpleName()});
                return false;
            }
        }
        return true;
    }

    public final void g(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "377314420")) {
            iSurgeon.surgeon$dispatch("377314420", new Object[]{this, list});
            return;
        }
        CopyOnWriteArrayList<a> copyOnWriteArrayList = this.d;
        Iterator<a> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        copyOnWriteArrayList.clear();
        for (String str : list) {
            EventChannelSupport eventChannelSupport = (EventChannelSupport) Module.getInstance().get(EventChannelSupport.class, str);
            if (eventChannelSupport != null) {
                a aVar = new a(str, eventChannelSupport);
                eventChannelSupport.addEventListener(aVar);
                copyOnWriteArrayList.add(aVar);
                SessionIdDiagnostics.detail("notification_register", "SUCCESS", "IM 新消息提醒监听已注册", new Object[]{"channel", "IM"});
            } else {
                SessionIdDiagnostics.detail("notification_register", "SKIPPED", "事件通道尚未创建，等待组件就绪后补注册", new Object[]{"channel", "IM"});
            }
        }
    }

    public final synchronized void h(yo1.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-251819505")) {
            iSurgeon.surgeon$dispatch("-251819505", new Object[]{this, cVar});
        } else {
            this.a.remove(cVar);
        }
    }

    public final void i() {
        int iIntValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1672555638")) {
            iSurgeon.surgeon$dispatch("-1672555638", new Object[]{this, Boolean.TRUE});
            return;
        }
        this.c = true;
        ArrayList arrayList = this.a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "146213653")) {
            iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("146213653", new Object[]{this})).intValue();
        } else {
            try {
                iIntValue = Integer.valueOf(ConfigManager.getInstance().getConfigurableInfoProvider().getOrangeConfig("message_push_switch", "timeout", String.valueOf(172800))).intValue();
            } catch (Exception e) {
                e.printStackTrace();
                iIntValue = 172800;
            }
        }
        yo1.g gVar = new yo1.g();
        gVar.a = ((long) iIntValue) * 1000;
        arrayList.add(gVar);
    }

    public final void j(g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2118820382")) {
            iSurgeon.surgeon$dispatch("2118820382", new Object[]{this, gVar});
        } else {
            this.b = gVar;
        }
    }

    public final void k(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1278183470")) {
            iSurgeon.surgeon$dispatch("1278183470", new Object[]{this, list});
        } else {
            if (!SessionIdSwitch.isEnabled()) {
                g(list);
                return;
            }
            synchronized (this.e) {
                g(list);
            }
        }
    }
}
