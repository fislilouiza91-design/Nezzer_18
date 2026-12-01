package go1;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.widget.Toast;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.facebook.l;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.kit.util.Env;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.MessagePresenter;
import com.taobao.message.uicommon.model.MessageVO;
import java.util.ArrayList;
import zm1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends MessagePresenter implements EventListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public h a;

    public static void a(c cVar, String str) {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-884713102")) {
            iSurgeon.surgeon$dispatch("-884713102", new Object[]{cVar, str});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-954395420")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-954395420", new Object[]{cVar, str})).booleanValue();
        } else {
            try {
                ((ClipboardManager) Env.getApplication().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("剪贴板内容", str));
            } catch (Exception unused) {
                zBooleanValue = false;
            }
        }
        if (zBooleanValue) {
            Toast.makeText(Env.getApplication(), 2131889078, 0).show();
        } else {
            Toast.makeText(Env.getApplication(), 2131889077, 0).show();
        }
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-124598321")) {
            iSurgeon.surgeon$dispatch("-124598321", new Object[]{this, str});
        }
    }

    public final boolean onEvent(Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1358507074")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1358507074", new Object[]{this, event})).booleanValue();
        }
        String str = event.name;
        str.getClass();
        if (str.equals("message_long_click_content")) {
            MessageVO messageVO = (MessageVO) event.object;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "274185107")) {
                iSurgeon2.surgeon$dispatch("274185107", new Object[]{this, event, messageVO});
            } else {
                MessageDO messageDO = (MessageDO) messageVO.tag;
                if (messageDO.messageStatus != 20) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int i = messageDO.messageStatus;
                    h hVar = this.a;
                    if (i == 13) {
                        l.a(arrayList, BaseMonitor.COUNT_POINT_RESEND, hVar, 2131888978, arrayList2);
                    }
                    l.a(arrayList, "custem_copy", hVar, 2131888975, arrayList2);
                    l.a(arrayList, "delete", hVar, 2131888976, arrayList2);
                    if (messageDO.messageStatus != 13 && Math.abs(System.currentTimeMillis() - messageDO.sendTime) <= 120000 && messageVO.direction == 0) {
                        l.a(arrayList, "recall", hVar, 2131888123, arrayList2);
                    }
                    this.a.c(event, messageDO, arrayList, arrayList2, new b(this, messageVO));
                }
            }
        }
        return false;
    }
}
