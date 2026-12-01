package com.lazada.msg.ui.component.messageflow.message.ahe.handler;

import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.MessageVO;
import hn1.c;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AHEImOrderConfirmTapEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_EVENT_IMORDERCONFIRMTAP = -8207678372925468714L;
    public static final String HANDLER_NAME = "imOrderConfirmTap";
    private final String mTargetAccountId;

    public class a implements c.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ AHERuntimeContext a;
        public final /* synthetic */ c b;
        public final /* synthetic */ Object[] c;

        public a(AHERuntimeContext aHERuntimeContext, c cVar, Object[] objArr) {
            this.a = aHERuntimeContext;
            this.b = cVar;
            this.c = objArr;
        }

        @Override // hn1.c.b
        public final void a(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "197374340")) {
                iSurgeon.surgeon$dispatch("197374340", new Object[]{this, str});
                return;
            }
            Event event = new Event("click_event_coi_dialog_send", str);
            AHERuntimeContext aHERuntimeContext = this.a;
            if (aHERuntimeContext != null) {
                event.context = aHERuntimeContext.q();
                if (aHERuntimeContext.k() != null) {
                    event.ext = "identifier=" + aHERuntimeContext.k().getIdentifier();
                }
            }
            Iterator<EventListener> it = to1.a.a().iterator();
            while (it.hasNext()) {
                it.next().onEvent(event);
            }
            to1.a.b(aHERuntimeContext.q(), event);
            c cVar = this.b;
            Object[] objArr = this.c;
            cVar.a((String) objArr[1], (String) objArr[0], AHEImOrderConfirmTapEventHandler.this.mTargetAccountId);
        }
    }

    public AHEImOrderConfirmTapEventHandler(String str) {
        this.mTargetAccountId = str;
    }

    public void handleEvent(p4.c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1042091705")) {
            iSurgeon.surgeon$dispatch("-1042091705", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        MessageVO<?> messageVOB = nn1.c.b(aHERuntimeContext);
        if (objArr == null || objArr.length < 2) {
            MessageLog.e("DxImtapEventhandler", " args is null");
            nn1.c.f(messageVOB, HANDLER_NAME, "actionParamsError", "args is null or length < 2");
        } else {
            nn1.c.g(messageVOB, HANDLER_NAME, objArr);
            c cVar2 = new c(aHERuntimeContext.q());
            cVar2.c(new a(aHERuntimeContext, cVar2, objArr));
            cVar2.show();
        }
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1215510555")) {
            iSurgeon.surgeon$dispatch("1215510555", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
