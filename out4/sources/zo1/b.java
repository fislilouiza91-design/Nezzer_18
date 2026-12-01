package zo1;

import android.text.TextUtils;
import androidx.core.app.z;
import bp1.d;
import com.alibaba.global.message.ripple.push.AccsMessage;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.imsdk.h;
import com.lazada.msg.ui.util.n;
import com.taobao.agoo.control.data.SwitchDO;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventChannelSupport;
import com.taobao.message.common.inter.service.event.EventListener;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.core.Module;
import com.taobao.message.kit.provider.NotificationTrackProvider;
import com.taobao.message.kit.sessionid.SessionIdSwitch;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static b e;
    public h b;
    public final CopyOnWriteArrayList<a> c = new CopyOnWriteArrayList<>();
    public final Object d = new Object();
    public final ArrayList a = new ArrayList();

    public class a implements EventListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final String a;
        public final WeakReference<EventChannelSupport> b;

        public a(String str, EventChannelSupport eventChannelSupport) {
            this.a = str;
            this.b = new WeakReference<>(eventChannelSupport);
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "106838259")) {
                iSurgeon.surgeon$dispatch("106838259", new Object[]{this});
                return;
            }
            EventChannelSupport eventChannelSupport = this.b.get();
            if (eventChannelSupport != null) {
                eventChannelSupport.removeEventListener(this);
            }
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.CharSequence, java.lang.String] */
        @Override // com.taobao.message.common.inter.service.event.EventListener
        public void onEvent(Event<?> event) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-98700368")) {
                iSurgeon.surgeon$dispatch("-98700368", new Object[]{this, event});
                return;
            }
            if (event != null && "show_notification".equals(event.type) && "msgbox_from_agoo".equals(event.name)) {
                AccsMessage accsMessage = (AccsMessage) event.content;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1600543307")) {
                    iSurgeon2.surgeon$dispatch("-1600543307", new Object[]{this, accsMessage});
                } else if (accsMessage != null) {
                    ?? r0 = accsMessage.channelId;
                    if (!TextUtils.isEmpty(r0)) {
                        EventChannelSupport eventChannelSupport = this.b.get();
                        if (eventChannelSupport != null) {
                            Event event2 = new Event();
                            event2.type = "msgbox_msg";
                            event2.name = "new_msg_arrived";
                            event2.content = r0;
                            eventChannelSupport.postEvent(event2);
                        }
                        if (accsMessage.noticeEvent != null) {
                            NotificationTrackProvider.NoticeEvent.Builder builder = new NotificationTrackProvider.NoticeEvent.Builder();
                            builder.copyFrom(accsMessage.noticeEvent).setPhase(NotificationTrackProvider.Phase.POP).setSubPhase(NotificationTrackProvider.SubPhase.START.getName());
                            NotificationTrackProvider.NoticeEvent noticeEventBuild = builder.build();
                            noticeEventBuild.getExtras().put(SwitchDO.JSON_CMD_ENABLEPUSH, String.valueOf(new z(n.a()).a()));
                            accsMessage.noticeEvent = noticeEventBuild;
                            NotificationTrackProvider notificationTrackProvider = ConfigManager.getInstance().getNotificationTrackProvider();
                            if (notificationTrackProvider != null) {
                                notificationTrackProvider.onTrackEvent(noticeEventBuild);
                            }
                        }
                    }
                }
                b bVar = b.this;
                if (bVar.e(accsMessage)) {
                    d.a(accsMessage, this.a).a(accsMessage);
                } else {
                    bVar.c(accsMessage, "logicFilter", null);
                }
            }
        }
    }

    public static b a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1994392716")) {
            return (b) iSurgeon.surgeon$dispatch("1994392716", new Object[0]);
        }
        if (e == null) {
            synchronized (b.class) {
                try {
                    if (e == null) {
                        e = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return e;
    }

    public final zo1.a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "269263353") ? (zo1.a) iSurgeon.surgeon$dispatch("269263353", new Object[]{this}) : this.b;
    }

    public final void c(AccsMessage accsMessage, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1973217106")) {
            iSurgeon.surgeon$dispatch("-1973217106", new Object[]{this, accsMessage, str, str2});
            return;
        }
        if (accsMessage == null || accsMessage.noticeEvent == null) {
            return;
        }
        NotificationTrackProvider.NoticeEvent.Builder builder = new NotificationTrackProvider.NoticeEvent.Builder();
        builder.copyFrom(accsMessage.noticeEvent).setPhase(NotificationTrackProvider.Phase.POP).setSubPhase(NotificationTrackProvider.SubPhase.ERROR.getName());
        NotificationTrackProvider.NoticeEvent noticeEventBuild = builder.build();
        noticeEventBuild.getExtras().put("errCode", str);
        if (!TextUtils.isEmpty(str2)) {
            try {
                noticeEventBuild.getExtras().put("errStr", URLEncoder.encode(str2, "UTF-8"));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        noticeEventBuild.getExtras().put(SwitchDO.JSON_CMD_ENABLEPUSH, String.valueOf(new z(n.a()).a()));
        NotificationTrackProvider notificationTrackProvider = ConfigManager.getInstance().getNotificationTrackProvider();
        if (notificationTrackProvider != null) {
            notificationTrackProvider.onTrackEvent(noticeEventBuild);
        }
    }

    public final void d(AccsMessage accsMessage) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "682485878")) {
            iSurgeon.surgeon$dispatch("682485878", new Object[]{this, accsMessage});
            return;
        }
        if (accsMessage == null || accsMessage.noticeEvent == null) {
            return;
        }
        NotificationTrackProvider.NoticeEvent.Builder builder = new NotificationTrackProvider.NoticeEvent.Builder();
        builder.copyFrom(accsMessage.noticeEvent).setPhase(NotificationTrackProvider.Phase.POP).setSubPhase(NotificationTrackProvider.SubPhase.SUCCESS.getName());
        NotificationTrackProvider.NoticeEvent noticeEventBuild = builder.build();
        noticeEventBuild.getExtras().put(SwitchDO.JSON_CMD_ENABLEPUSH, String.valueOf(new z(n.a()).a()));
        NotificationTrackProvider notificationTrackProvider = ConfigManager.getInstance().getNotificationTrackProvider();
        if (notificationTrackProvider != null) {
            notificationTrackProvider.onTrackEvent(noticeEventBuild);
        }
        if (new z(n.a()).a()) {
            NotificationTrackProvider.NoticeEvent noticeEvent = accsMessage.noticeEvent;
            String str = (String) noticeEvent.getExtras().get("agooMsgId");
            String str2 = (String) noticeEvent.getExtras().get("agooTaskId");
            if (TextUtils.isEmpty(str) || notificationTrackProvider == null) {
                return;
            }
            notificationTrackProvider.onAgooExposureMsg(n.a(), str, str2);
        }
    }

    public final synchronized boolean e(AccsMessage accsMessage) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-143514155")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-143514155", new Object[]{this, accsMessage})).booleanValue();
        }
        if (this.a.isEmpty()) {
            return true;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (!((ap1.a) it.next()).a()) {
                return false;
            }
        }
        return true;
    }

    public final void f(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2030452691")) {
            iSurgeon.surgeon$dispatch("2030452691", new Object[]{this, list});
            return;
        }
        CopyOnWriteArrayList<a> copyOnWriteArrayList = this.c;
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
            }
        }
    }

    public final void g(h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-761843149")) {
            iSurgeon.surgeon$dispatch("-761843149", new Object[]{this, hVar});
        } else {
            this.b = hVar;
        }
    }

    public final void h(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1868775949")) {
            iSurgeon.surgeon$dispatch("1868775949", new Object[]{this, list});
        } else {
            if (!SessionIdSwitch.isEnabled()) {
                f(list);
                return;
            }
            synchronized (this.d) {
                f(list);
            }
        }
    }
}
