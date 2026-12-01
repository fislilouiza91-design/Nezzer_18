package og;

import aj1.j;
import android.content.Intent;
import android.text.TextUtils;
import android.text.format.DateUtils;
import androidx.annotation.NonNull;
import androidx.core.app.q;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpresshd.android.PushAppLifeCycleManager;
import com.alibaba.aliexpresshd.data.model.AgooPushMessage;
import com.alibaba.aliexpresshd.data.model.AgooPushMessageBody;
import com.alibaba.aliexpresshd.data.model.AgooPushMessageRecallInfo;
import com.alibaba.aliexpresshd.notification.headsup.HeadsUpNotificationManager;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.uflo.windowmanager.d;
import java.util.HashMap;
import org.android.agoo.intent.IntentUtil;
import zf.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class a implements HeadsUpNotificationManager.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f15087a;

    /* JADX INFO: renamed from: og.a$a, reason: collision with other inner class name */
    public class RunnableC0173a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AgooPushMessage f15088a;

        public RunnableC0173a(AgooPushMessage agooPushMessage) {
            this.f15088a = agooPushMessage;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1435141660")) {
                iSurgeon.surgeon$dispatch("1435141660", new Object[]{this});
                return;
            }
            boolean zB = PushAppLifeCycleManager.a().b();
            AgooPushMessage agooPushMessage = this.f15088a;
            a aVar = a.this;
            if (zB) {
                sf.a.a("push_flow_", aVar.c() + "app is foreground, return");
                rg.b.a(agooPushMessage, aVar.c());
                return;
            }
            if (!kg.a.b(com.aidc.immortal.a.f6247a)) {
                HeadsUpNotificationManager.c().e(com.aidc.immortal.a.f6247a, agooPushMessage, aVar);
                return;
            }
            sf.a.a("push_flow_", aVar.c() + "app is horizontal screen mode, return");
            rg.b.e(agooPushMessage, aVar.c());
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AgooPushMessage f15090a;

        public b(AgooPushMessage agooPushMessage) {
            this.f15090a = agooPushMessage;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-372312803")) {
                iSurgeon.surgeon$dispatch("-372312803", new Object[]{this});
                return;
            }
            try {
                i.i(this.f15090a);
                a.a(a.this);
            } catch (Exception e10) {
                HashMap map = new HashMap();
                q.d(e10, new StringBuilder(), CodeInputView.EMPTY_TEXT, map, AHESnapshotModel.KEY_ERROR_MSG);
                j.f("Page_Push", "AbstractMessageNotifyHandler_OnShow_Error", map);
            }
        }
    }

    public class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AgooPushMessage f15092a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f15093b;

        public c(AgooPushMessage agooPushMessage, int i10) {
            this.f15092a = agooPushMessage;
            this.f15093b = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2115200030")) {
                iSurgeon.surgeon$dispatch("2115200030", new Object[]{this});
            } else {
                i.h(this.f15092a, this.f15093b);
            }
        }
    }

    public static void a(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1677887656")) {
            iSurgeon.surgeon$dispatch("-1677887656", new Object[]{aVar, "push_xfw_last_show_time", "push_xfw_all_display_count_today"});
            return;
        }
        if (DateUtils.isToday(xf.a.b())) {
            xf.a.e("push_xfw_all_display_count_today", xf.a.a("push_xfw_all_display_count_today") + 1);
        } else {
            xf.a.e("push_xfw_all_display_count_today", 1);
        }
        xf.a.f(System.currentTimeMillis());
    }

    public final void b(@NonNull AgooPushMessage agooPushMessage, Intent intent) {
        AgooPushMessageBody body;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1668715332")) {
            iSurgeon.surgeon$dispatch("-1668715332", new Object[]{this, agooPushMessage, intent});
            return;
        }
        String notifyContentTargetUrl = agooPushMessage.getNotifyContentTargetUrl();
        if (TextUtils.isEmpty(notifyContentTargetUrl) && (body = agooPushMessage.getBody()) != null) {
            notifyContentTargetUrl = body.getUrl();
        }
        intent.putExtra("id", agooPushMessage.getMessageId());
        intent.putExtra("body", JSON.toJSONString(agooPushMessage.getBody()));
        intent.putExtra("message_source", agooPushMessage.getMessageSource());
        intent.putExtra("type", agooPushMessage.getMessageType());
        intent.putExtra("from", "push");
        intent.putExtra("notifyContentTargetUrl", notifyContentTargetUrl);
        intent.putExtra("is_recall_message", "1");
        intent.putExtra("recall_scene", c());
    }

    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-730861551")) {
            return (String) iSurgeon.surgeon$dispatch("-730861551", new Object[]{this});
        }
        String str = this.f15087a;
        return str == null ? CodeInputView.EMPTY_TEXT : str;
    }

    public abstract int d();

    public final void e(AgooPushMessage agooPushMessage) {
        boolean zBooleanValue;
        int notifyId;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-280866141")) {
            iSurgeon.surgeon$dispatch("-280866141", new Object[]{this, agooPushMessage});
            return;
        }
        rg.b.m(agooPushMessage, c());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-384544295")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-384544295", new Object[]{this, agooPushMessage})).booleanValue();
        } else {
            Intent intentCreateComandIntent = IntentUtil.createComandIntent(com.aidc.immortal.a.f6247a, "message_readed");
            if (intentCreateComandIntent == null) {
                zBooleanValue = false;
            } else {
                b(agooPushMessage, intentCreateComandIntent);
                try {
                    com.aidc.immortal.a.f6247a.sendBroadcast(intentCreateComandIntent);
                } catch (Throwable th2) {
                    eu0.i.b("AbstractMessageNotifyHandler_onMessageClick", th2);
                    th2.printStackTrace();
                }
                zBooleanValue = true;
            }
        }
        if (!zBooleanValue) {
            rg.b.c(agooPushMessage, c());
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1982104203")) {
            iSurgeon3.surgeon$dispatch("1982104203", new Object[]{this, agooPushMessage});
            return;
        }
        AgooPushMessageRecallInfo recallInfo = agooPushMessage.getRecallInfo();
        if (recallInfo == null || (notifyId = recallInfo.getNotifyId()) == 0) {
            return;
        }
        kg.b.b().a(notifyId);
    }

    public final void f(AgooPushMessage agooPushMessage, d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2058240580")) {
            iSurgeon.surgeon$dispatch("-2058240580", new Object[]{this, agooPushMessage, dVar});
        }
    }

    public final void g(AgooPushMessage agooPushMessage, int i10) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1006533779")) {
            iSurgeon.surgeon$dispatch("-1006533779", new Object[]{this, agooPushMessage, Integer.valueOf(i10)});
            return;
        }
        if (i10 == 101) {
            rg.b.o(agooPushMessage, c());
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1090106779")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1090106779", new Object[]{this, agooPushMessage})).booleanValue();
            } else {
                Intent intentCreateComandIntent = IntentUtil.createComandIntent(com.aidc.immortal.a.f6247a, "message_deleted");
                if (intentCreateComandIntent == null) {
                    zBooleanValue = false;
                } else {
                    b(agooPushMessage, intentCreateComandIntent);
                    try {
                        com.aidc.immortal.a.f6247a.sendBroadcast(intentCreateComandIntent);
                    } catch (Throwable th2) {
                        eu0.i.b("AbstractMessageNotifyHandler_onMessageDismiss", th2);
                        th2.printStackTrace();
                    }
                    zBooleanValue = true;
                }
            }
            if (!zBooleanValue) {
                rg.b.d(agooPushMessage, c());
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "618766524")) {
                iSurgeon3.surgeon$dispatch("618766524", new Object[]{this});
            } else if (xf.a.a("push_xfw_last_user_action") == 3) {
                xf.a.e("push_xfw_user_continue_cancel_count", xf.a.a("push_xfw_user_continue_cancel_count") + 1);
            } else {
                xf.a.e("push_xfw_last_user_action", 3);
                xf.a.e("push_xfw_user_continue_cancel_count", 1);
            }
        } else if (i10 == 1000) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "734070446")) {
                iSurgeon4.surgeon$dispatch("734070446", new Object[]{this});
            } else {
                xf.a.e("push_xfw_last_user_action", 1);
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-1930139589")) {
                iSurgeon5.surgeon$dispatch("-1930139589", new Object[]{this});
            } else {
                xf.a.h();
            }
        } else if (i10 == 100) {
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-370551764")) {
                iSurgeon6.surgeon$dispatch("-370551764", new Object[]{this});
            } else {
                xf.a.e("push_xfw_last_user_action", 2);
            }
        }
        uf.a.a(new c(agooPushMessage, i10));
    }

    public final void h(AgooPushMessage agooPushMessage) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1194145007")) {
            iSurgeon.surgeon$dispatch("-1194145007", new Object[]{this, agooPushMessage});
        } else {
            rg.b.n(agooPushMessage, c());
            uf.a.a(new b(agooPushMessage));
        }
    }

    public final void i(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1147890821")) {
            iSurgeon.surgeon$dispatch("1147890821", new Object[]{this, str});
        } else {
            this.f15087a = str;
        }
    }

    public final void j(AgooPushMessage agooPushMessage) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-740886830")) {
            iSurgeon.surgeon$dispatch("-740886830", new Object[]{this, agooPushMessage});
        } else {
            uf.a.c(new RunnableC0173a(agooPushMessage), d());
        }
    }
}
