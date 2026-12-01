package zm1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventListener;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.listener.GetFinalResultCacheListener;
import com.taobao.message.common.inter.service.listener.GetFinalResultCacheListener2;
import com.taobao.message.common.inter.service.model.MessageWrapper;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.kit.monitor.ImOperationScene;
import com.taobao.message.opensdk.component.msgflow.MessageFlowRepository;
import com.taobao.message.opensdk.component.msgflow.QueryMsgExtraResp;
import com.taobao.message.platform.dataprovider.DefaultChatInfo;
import com.taobao.message.platform.dataprovider.IRecallCallback;
import com.taobao.message.platform.dataprovider.ImOperationContext;
import com.taobao.message.platform.dataprovider.ImOperationSceneList;
import com.taobao.message.platform.dataprovider.MessageDataProvider;
import com.taobao.message.platform.dataprovider.MessageStatusDataProviderHook;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements MessageFlowRepository {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final MessageDataProvider a;
    public final androidx.databinding.k<MessageDO> b;
    public final bn1.h c;
    public EventListener d;
    public final MessageStatusDataProviderHook e;

    public class a implements GetFinalResultCacheListener2<List<MessageWrapper>, Void> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ GetFinalResultCacheListener a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ ImOperationContext d;

        public a(GetFinalResultCacheListener getFinalResultCacheListener, boolean z, boolean z2, ImOperationContext imOperationContext) {
            this.a = getFinalResultCacheListener;
            this.b = z;
            this.c = z2;
            this.d = imOperationContext;
        }

        @Override // com.taobao.message.common.inter.service.listener.GetFinalResultCacheListener2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onFinalSuccess(List<MessageWrapper> list, Void r6, @Nullable DataInfo dataInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2142961917")) {
                iSurgeon.surgeon$dispatch("2142961917", new Object[]{this, list, r6, dataInfo});
                return;
            }
            GetFinalResultCacheListener getFinalResultCacheListener = this.a;
            boolean z = getFinalResultCacheListener instanceof GetFinalResultCacheListener2;
            ImOperationContext imOperationContext = this.d;
            boolean z2 = this.c;
            boolean z3 = this.b;
            if (z) {
                ((GetFinalResultCacheListener2) getFinalResultCacheListener).onFinalSuccess(list, new QueryMsgExtraResp(z3, z2, imOperationContext, dataInfo), dataInfo);
            } else if (getFinalResultCacheListener != null) {
                getFinalResultCacheListener.onFinalSuccess(list, new QueryMsgExtraResp(z3, z2, imOperationContext, dataInfo));
            }
        }

        @Override // com.taobao.message.common.inter.service.listener.GetResultListener2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void onSuccess(List<MessageWrapper> list, Void r6, @Nullable DataInfo dataInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1104783807")) {
                iSurgeon.surgeon$dispatch("-1104783807", new Object[]{this, list, r6, dataInfo});
                return;
            }
            GetFinalResultCacheListener getFinalResultCacheListener = this.a;
            boolean z = getFinalResultCacheListener instanceof GetFinalResultCacheListener2;
            ImOperationContext imOperationContext = this.d;
            boolean z2 = this.c;
            boolean z3 = this.b;
            if (z) {
                ((GetFinalResultCacheListener2) getFinalResultCacheListener).onSuccess(list, new QueryMsgExtraResp(z3, z2, imOperationContext, dataInfo), dataInfo);
            } else if (getFinalResultCacheListener != null) {
                getFinalResultCacheListener.onSuccess(list, new QueryMsgExtraResp(z3, z2, imOperationContext, dataInfo));
            }
        }

        @Override // com.taobao.message.common.inter.service.listener.GetResultCacheListener
        public final void onCache(Object obj, Object obj2) {
            List list = (List) obj;
            Void r7 = (Void) obj2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-315591292")) {
                iSurgeon.surgeon$dispatch("-315591292", new Object[]{this, list, r7});
                return;
            }
            GetFinalResultCacheListener getFinalResultCacheListener = this.a;
            if (getFinalResultCacheListener != null) {
                getFinalResultCacheListener.onCache(list, new QueryMsgExtraResp(this.b, this.c, this.d, (DataInfo) null));
            }
        }

        @Override // com.taobao.message.common.inter.service.listener.GetResultListener
        public final void onError(String str, String str2, Object obj) {
            Void r8 = (Void) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "406915169")) {
                iSurgeon.surgeon$dispatch("406915169", new Object[]{this, str, str2, r8});
                return;
            }
            GetFinalResultCacheListener getFinalResultCacheListener = this.a;
            if (getFinalResultCacheListener != null) {
                getFinalResultCacheListener.onError(str, str2, new QueryMsgExtraResp(this.b, this.c, this.d, (DataInfo) null));
            }
        }

        @Override // com.taobao.message.common.inter.service.listener.GetFinalResultCacheListener
        public final void onFinalSuccess(Object obj, Object obj2) {
            List<MessageWrapper> list = (List) obj;
            Void r6 = (Void) obj2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "602017255")) {
                iSurgeon.surgeon$dispatch("602017255", new Object[]{this, list, r6});
            } else {
                onFinalSuccess(list, r6, null);
            }
        }

        @Override // com.taobao.message.common.inter.service.listener.GetResultListener
        public final void onSuccess(Object obj, Object obj2) {
            List<MessageWrapper> list = (List) obj;
            Void r6 = (Void) obj2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-342539485")) {
                iSurgeon.surgeon$dispatch("-342539485", new Object[]{this, list, r6});
            } else {
                onSuccess(list, r6, null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f(String str, DefaultChatInfo defaultChatInfo) {
        MessageDataProvider messageDataProvider = new MessageDataProvider(str, defaultChatInfo, 1);
        this.a = messageDataProvider;
        messageDataProvider.setAppendNewMode(1);
        messageDataProvider.setEventListener(this);
        messageDataProvider.start();
        androidx.databinding.k<MessageDO> observableList = messageDataProvider.getObservableList();
        this.b = observableList;
        bn1.h hVar = new bn1.h();
        this.c = hVar;
        observableList.addOnListChangedCallback(hVar.c());
        this.e = new MessageStatusDataProviderHook(messageDataProvider, str);
    }

    public final void destory() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "317268110")) {
            iSurgeon.surgeon$dispatch("317268110", new Object[]{this});
            return;
        }
        MessageDataProvider messageDataProvider = this.a;
        messageDataProvider.destory();
        messageDataProvider.removeDataProviderHook(this.e);
        androidx.databinding.k<MessageDO> kVar = this.b;
        bn1.h hVar = this.c;
        kVar.removeOnListChangedCallback(hVar.c());
        hVar.d();
    }

    public final void enter() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2044465270")) {
            iSurgeon.surgeon$dispatch("-2044465270", new Object[]{this});
            return;
        }
        MessageDataProvider messageDataProvider = this.a;
        messageDataProvider.enter();
        messageDataProvider.addDataProviderHook(this.e);
    }

    public final androidx.databinding.k<MessageDO> getMessageList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "305571407") ? (androidx.databinding.k) iSurgeon.surgeon$dispatch("305571407", new Object[]{this}) : this.b;
    }

    public void onEvent(Event<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1900231893")) {
            iSurgeon.surgeon$dispatch("-1900231893", new Object[]{this, event});
            return;
        }
        EventListener eventListener = this.d;
        if (eventListener != null) {
            eventListener.onEvent(event);
        }
    }

    public final void queryMessageV2(boolean z, boolean z2, int i, boolean z3, boolean z4, GetFinalResultCacheListener<List<MessageWrapper>, QueryMsgExtraResp> getFinalResultCacheListener, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1783034501")) {
            iSurgeon.surgeon$dispatch("-1783034501", new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2), Integer.valueOf(i), Boolean.valueOf(z3), Boolean.valueOf(z4), getFinalResultCacheListener, str});
            return;
        }
        ImOperationScene imOperationScene = ImOperationSceneList.Chat.LOAD_MORE;
        if (z3) {
            imOperationScene = ImOperationSceneList.Chat.FIRST_SCREEN;
        }
        ImOperationContext imOperationContextBuild = new ImOperationContext.Builder().setScene(imOperationScene).build();
        this.a.loadMoreV2(new a(getFinalResultCacheListener, z, z4, imOperationContextBuild), z2, str, imOperationContextBuild);
    }

    public final void recallMessages(List<Code> list, @Nullable IRecallCallback iRecallCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2121455231")) {
            iSurgeon.surgeon$dispatch("2121455231", new Object[]{this, list, iRecallCallback});
        } else {
            this.a.recall(list, iRecallCallback);
        }
    }

    public final void registerCMDCallback(@NonNull bn1.h.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1878633660")) {
            iSurgeon.surgeon$dispatch("1878633660", new Object[]{this, cVar});
        } else {
            this.c.g(cVar);
        }
    }

    public final void removeMessages(List<Code> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-153581271")) {
            iSurgeon.surgeon$dispatch("-153581271", new Object[]{this, list});
        } else {
            this.a.remove(list);
        }
    }

    public final void sendMessage(List<MessageDO> list, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1035061585")) {
            iSurgeon.surgeon$dispatch("-1035061585", new Object[]{this, list, Integer.valueOf(i)});
        } else {
            this.a.send(list, i);
        }
    }

    public final void setCMDStartTime(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1612915225")) {
            iSurgeon.surgeon$dispatch("1612915225", new Object[]{this, Long.valueOf(j)});
        } else {
            this.c.e(j);
        }
    }

    public final void setEventListener(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-172862590")) {
            iSurgeon.surgeon$dispatch("-172862590", new Object[]{this, eventListener});
        } else {
            this.d = eventListener;
        }
    }

    public final void udpateMessage(List<MessageDO> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1416122877")) {
            iSurgeon.surgeon$dispatch("1416122877", new Object[]{this, list});
        } else {
            this.a.update(list);
        }
    }

    public final void unregisterCMDCallback(@NonNull bn1.h.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-805713323")) {
            iSurgeon.surgeon$dispatch("-805713323", new Object[]{this, cVar});
        } else {
            this.c.h(cVar);
        }
    }

    public final void updateLocalData(List<MessageDO> list, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1622526989")) {
            iSurgeon.surgeon$dispatch("1622526989", new Object[]{this, list, Boolean.valueOf(z)});
        } else {
            this.a.updateLocalData(list, z);
        }
    }
}
