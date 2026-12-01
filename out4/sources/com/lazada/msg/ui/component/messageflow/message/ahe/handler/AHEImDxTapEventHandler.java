package com.lazada.msg.ui.component.messageflow.message.ahe.handler;

import android.content.Context;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.MessageVO;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0011B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J5\u0010\u000e\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0010\u0010\n\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/lazada/msg/ui/component/messageflow/message/ahe/handler/AHEImDxTapEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "Lcom/lazada/msg/ui/component/messageflow/message/ahe/handler/AHEImDxTapEventHandler$a;", "mListener", "<init>", "(Lcom/lazada/msg/ui/component/messageflow/message/ahe/handler/AHEImDxTapEventHandler$a;)V", "Lp4/c;", "event", "", "", "args", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lkotlin/l;", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Lcom/lazada/msg/ui/component/messageflow/message/ahe/handler/AHEImDxTapEventHandler$a;", "a", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AHEImDxTapEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final a mListener;

    public interface a {
        boolean B1(@NotNull Event<Object> event);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AHEImDxTapEventHandler() {
        a aVar = null;
        this(aVar, 1, aVar);
    }

    public void handleEvent(@Nullable c event, @Nullable Object[] args, @Nullable AHERuntimeContext runtimeContext) {
        Code code;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1922435529")) {
            iSurgeon.surgeon$dispatch("1922435529", new Object[]{this, event, args, runtimeContext});
            return;
        }
        if (args == null || args.length == 0) {
            MessageLog.e("AHEImBaSwitchActionEventHandler", "args is null");
            return;
        }
        Event<Object> event2 = new Event<>(102);
        event2.object = event;
        event2.arg0 = args[0];
        if (runtimeContext != null) {
            MessageVO<?> messageVOB = nn1.c.b(runtimeContext);
            event2.messageVO = messageVOB;
            Object obj = messageVOB != null ? messageVOB.tag : null;
            MessageDO messageDO = obj instanceof MessageDO ? (MessageDO) obj : null;
            if (messageDO != null && (code = messageDO.messageCode) != null) {
                event2.trackData = i0.g(new Pair[]{new Pair("officialAccountMessageId", code.getId())});
            }
            Context contextQ = runtimeContext.q();
            if (contextQ != null) {
                event2.context = contextQ;
            }
            AHETemplateItem aHETemplateItemK = runtimeContext.k();
            if (aHETemplateItemK != null) {
                event2.ext = "identifier=" + aHETemplateItemK.getIdentifier();
            }
        }
        a aVar = this.mListener;
        if (aVar != null ? aVar.B1(event2) : false) {
            return;
        }
        Iterator<EventListener> it = to1.a.a().iterator();
        while (it.hasNext()) {
            it.next().onEvent(event2);
        }
    }

    public AHEImDxTapEventHandler(@Nullable a aVar) {
        this.mListener = aVar;
    }

    public /* synthetic */ AHEImDxTapEventHandler(a aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : aVar);
    }
}
