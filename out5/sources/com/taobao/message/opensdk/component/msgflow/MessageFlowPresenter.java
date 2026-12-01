package com.taobao.message.opensdk.component.msgflow;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.ahe.PageStageRecorder;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.listener.GetFinalResultCacheListener;
import com.taobao.message.common.inter.service.listener.GetResultCacheListener;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.model.MessageWrapper;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.common.inter.service.type.EventType;
import com.taobao.message.kit.monitor.IMMonitorCacheManager;
import com.taobao.message.kit.monitor.trace.TracerUtils;
import com.taobao.message.kit.monitor.trace.interf.IMSpan;
import com.taobao.message.kit.monitor.trace.interf.IMStage;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.opensdk.component.BasePresenter;
import com.taobao.message.opensdk.constant.GlobalEventConstant;
import com.taobao.message.platform.constant.PlatformEventConstants;
import com.taobao.message.platform.convert.MessageConverter;
import com.taobao.message.platform.dataprovider.ObservableArrayListEx;
import com.taobao.message.platform.dataprovider.ObserverListBinder;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.MessagePresenter;
import com.taobao.message.uicommon.model.MessageVO;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import tr1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageFlowPresenter implements BasePresenter, EventListener, FeaturePresenter.Host, MessagePresenter.Host, GetResultCacheListener<List<Code>, Boolean> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "MessageFlowPresenter";
    private String locateMessageId;
    private k<MessageVO> mDatas;
    private MessageFlowRepository mFlowRepository;
    private final String mIdentifier;
    private ObserverListBinder<MessageDO, MessageVO> mObserverListBinder;
    private EventListener mOutListener;

    @NonNull
    private PageStageRecorder mRecorder;
    private MessageFlowView mView;
    private boolean mScollOneScreenFlag = false;
    private boolean mNewMsgForceScroll = false;
    private Map<Class, MessagePresenter> mMessagePresenters = new HashMap();
    private long mBurnEndTime = -1;
    private Code mFirstVisibleCode = null;
    private long mFirstVisibleTime = -1;
    private GetFinalResultCacheListener<List<MessageWrapper>, QueryMsgExtraResp> mQueryListener = new GetFinalResultCacheListener<List<MessageWrapper>, QueryMsgExtraResp>() { // from class: com.taobao.message.opensdk.component.msgflow.MessageFlowPresenter.3
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public void onCache(List<MessageWrapper> list, QueryMsgExtraResp queryMsgExtraResp) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1378842834")) {
                iSurgeon.surgeon$dispatch("1378842834", new Object[]{this, list, queryMsgExtraResp});
            } else if (queryMsgExtraResp.isFirstScreen()) {
                MessageFlowPresenter messageFlowPresenter = MessageFlowPresenter.this;
                messageFlowPresenter.handleMessage(1, messageFlowPresenter.calculateIndexV2(messageFlowPresenter.mFlowRepository.getMessageList()));
            } else {
                MessageFlowPresenter messageFlowPresenter2 = MessageFlowPresenter.this;
                messageFlowPresenter2.handleMessage(0, messageFlowPresenter2.calculateIndexV2(messageFlowPresenter2.mFlowRepository.getMessageList()));
            }
        }

        public void onError(String str, String str2, QueryMsgExtraResp queryMsgExtraResp) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "498447151")) {
                iSurgeon.surgeon$dispatch("498447151", new Object[]{this, str, str2, queryMsgExtraResp});
                return;
            }
            MessageFlowPresenter.this.mView.completeLoadMore(true, 0, null);
            if (queryMsgExtraResp.isFirstScreen()) {
                MessageFlowPresenter.this.mView.onEndLoadFirstBatch(false, true, 0L);
            }
        }

        public void onFinalSuccess(List<MessageWrapper> list, QueryMsgExtraResp queryMsgExtraResp) {
            boolean z;
            List<IMStage> customStages;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "252381971")) {
                iSurgeon.surgeon$dispatch("252381971", new Object[]{this, list, queryMsgExtraResp});
                return;
            }
            if (queryMsgExtraResp.isFirstScreen()) {
                IMSpan span = IMMonitorCacheManager.getInstance().getSpan(queryMsgExtraResp.getOperationContext().getTraceID());
                long jDuration = 0;
                if (span == null || !span.isFinished() || !span.isSuccess() || (customStages = span.getCustomStages()) == null || customStages.size() <= 0) {
                    z = true;
                    break;
                }
                z = true;
                for (IMStage iMStage : customStages) {
                    if (iMStage.name().equals("remote_handle")) {
                        z = true;
                        break;
                    } else if (TracerUtils.isLocalDBRelativeStage(iMStage.name())) {
                        jDuration = iMStage.duration() + jDuration;
                        z = false;
                    }
                }
                MessageFlowPresenter.this.mView.onEndLoadFirstBatch(true, z, jDuration);
            }
            MessageFlowPresenter.this.mView.completeLoadMore(true, list != null ? list.size() : 0, queryMsgExtraResp);
        }

        public void onSuccess(List<MessageWrapper> list, QueryMsgExtraResp queryMsgExtraResp) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1365716943")) {
                iSurgeon.surgeon$dispatch("-1365716943", new Object[]{this, list, queryMsgExtraResp});
            } else if (queryMsgExtraResp.isFirstScreen()) {
                MessageFlowPresenter messageFlowPresenter = MessageFlowPresenter.this;
                messageFlowPresenter.handleMessage(1, messageFlowPresenter.calculateIndexV2(messageFlowPresenter.mFlowRepository.getMessageList()));
            } else {
                MessageFlowPresenter messageFlowPresenter2 = MessageFlowPresenter.this;
                messageFlowPresenter2.handleMessage(0, messageFlowPresenter2.calculateIndexV2(messageFlowPresenter2.mFlowRepository.getMessageList()));
            }
        }
    };
    private Handler mHandler = new Handler(Looper.getMainLooper());

    public MessageFlowPresenter(MessageFlowView messageFlowView, MessageFlowRepository messageFlowRepository, String str, String str2, @NonNull PageStageRecorder pageStageRecorder) {
        this.mIdentifier = str2;
        this.mView = messageFlowView;
        messageFlowView.setEventListener(this);
        this.mFlowRepository = messageFlowRepository;
        this.locateMessageId = str;
        this.mRecorder = pageStageRecorder;
        this.mDatas = new ObservableArrayListEx();
        this.mObserverListBinder = new ObserverListBinder<MessageDO, MessageVO>(this.mFlowRepository.getMessageList(), this.mDatas) { // from class: com.taobao.message.opensdk.component.msgflow.MessageFlowPresenter.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.message.platform.dataprovider.ObserverListBinder
            public MessageVO convert(MessageDO messageDO) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "362290736") ? (MessageVO) iSurgeon.surgeon$dispatch("362290736", new Object[]{this, messageDO}) : MessageFlowPresenter.this.mView.getMessageConvertor().convert(messageDO);
            }
        };
        this.mFlowRepository.getMessageList().addOnListChangedCallback(this.mObserverListBinder);
        this.mFlowRepository.setEventListener(new com.taobao.message.common.inter.service.event.EventListener() { // from class: com.taobao.message.opensdk.component.msgflow.MessageFlowPresenter.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onEvent(Event<?> event) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1834138430")) {
                    iSurgeon.surgeon$dispatch("1834138430", new Object[]{this, event});
                    return;
                }
                String str3 = event.type;
                EventType eventType = EventType.MessageChangedTypeUpdate;
                if (TextUtils.equals(str3, eventType.name()) && TextUtils.equals(event.name, PlatformEventConstants.UPDATE_SEND_MESSAGE_EVENT_NAME)) {
                    MessageFlowPresenter.this.handleMessage(2, 0);
                    try {
                        MessageFlowPresenter.this.mView.showEmojiRainView((List) event.content, true);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                if (TextUtils.equals(event.type, EventType.MessageChangedTypeNew.name()) && TextUtils.equals(event.name, "newMessageFromSync")) {
                    MessageFlowPresenter.this.handleMessage(1, 0);
                    try {
                        MessageFlowPresenter.this.mView.showEmojiRainView((List) event.content, false);
                        return;
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                }
                if (TextUtils.equals(event.type, EventType.MessageChangedTypeDelete.name()) && TextUtils.equals(event.name, PlatformEventConstants.MESSAGE_DELETE_EVENT_NAME)) {
                    MessageFlowPresenter.this.handleMessage(3, 0);
                    return;
                }
                if (TextUtils.equals(event.type, eventType.name()) && TextUtils.equals(event.name, PlatformEventConstants.MESSAGE_UPDATE_EVENT_NAME)) {
                    MessageFlowPresenter.this.handleMessage(3, 0);
                    return;
                }
                if (TextUtils.equals(event.name, PlatformEventConstants.MESSAGE_LOCATE_MESSAGE_EVENT_NAME)) {
                    MessageFlowPresenter.this.mView.setMessaegListPosition(((Integer) event.arg1).intValue());
                    return;
                }
                if (TextUtils.equals(event.name, PlatformEventConstants.MESSAGE_SEARCH_LOADING_DIALOG_EVENT_NAME)) {
                    if (((Integer) event.arg1).intValue() == 1) {
                        MessageFlowPresenter.this.mView.showLoadingDialog();
                        return;
                    } else {
                        MessageFlowPresenter.this.mView.dismissLoadingDialog();
                        return;
                    }
                }
                if (TextUtils.equals(event.type, EventType.MessageChangedTypeRecall.name()) && TextUtils.equals(event.name, PlatformEventConstants.MESSAGE_RECALL_EVENT_NAME)) {
                    MessageFlowPresenter.this.handleMessage(3, 0);
                }
            }
        });
    }

    private int calculateIndex(List<Code> list) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1017565281")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1017565281", new Object[]{this, list})).intValue();
        }
        if (list == null || list.size() == 0) {
            return 0;
        }
        if (this.mFirstVisibleCode == null) {
            return list.size();
        }
        while (i < list.size() && !this.mFirstVisibleCode.equals(list.get(i))) {
            i++;
        }
        return i + 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int calculateIndexV2(List<MessageDO> list) {
        boolean z;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1214200251")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1214200251", new Object[]{this, list})).intValue();
        }
        if (list == null || list.isEmpty()) {
            return 0;
        }
        if (this.mFirstVisibleCode == null) {
            return list.size() - 1;
        }
        int i = 0;
        while (true) {
            if (i >= list.size()) {
                z = false;
                break;
            }
            MessageDO messageDO = list.get(i);
            if (this.mFirstVisibleCode.equals(messageDO.messageCode) || (messageDO.sendTime > this.mFirstVisibleTime && isVisibleRealMessage(messageDO))) {
                z = true;
                break;
            }
            i++;
        }
        if (i == 0 && list.size() == 1) {
            return 0;
        }
        if (z) {
            return i;
        }
        return -1;
    }

    private MessageDO<?> findFirstVisibleMessage() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1462721284")) {
            return (MessageDO) iSurgeon.surgeon$dispatch("1462721284", new Object[]{this});
        }
        k<MessageDO> messageList = this.mFlowRepository.getMessageList();
        if (messageList == null || messageList.isEmpty()) {
            return null;
        }
        Iterator it = messageList.iterator();
        while (it.hasNext()) {
            MessageDO<?> messageDO = (MessageDO) it.next();
            if (isVisibleRealMessage(messageDO)) {
                return messageDO;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleMessage(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1487624926")) {
            iSurgeon.surgeon$dispatch("-1487624926", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        if (i == 1) {
            if (!this.mScollOneScreenFlag || this.mNewMsgForceScroll) {
                this.mView.notifyDataSetChanged(true);
                this.mView.scrollToBottom(false);
                return;
            }
            return;
        }
        if (i == 0) {
            if (i2 > 0 || i2 == -1) {
                this.mView.notifyLoadHistory(i2, i2 > 0);
                return;
            }
            return;
        }
        if (i == 2) {
            this.mView.notifyDataSetChanged(false);
            this.mView.scrollToBottom(false);
        } else if (i == 3) {
            this.mView.notifyDataSetChanged(false);
        }
    }

    private boolean isVisibleRealMessage(MessageDO<?> messageDO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1162538277")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1162538277", new Object[]{this, messageDO})).booleanValue();
        }
        return (messageDO.isCMD() || messageDO.createFromSession || (messageDO.isBurnable() && messageDO.sendTime <= this.mBurnEndTime)) ? false : true;
    }

    private void onScrolled(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "668665310")) {
            iSurgeon.surgeon$dispatch("668665310", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else if (this.mView.getUpScrollItemCount() <= 20 || !this.mView.canRecyclerViewScrollVertically(1)) {
            this.mScollOneScreenFlag = false;
        } else {
            this.mScollOneScreenFlag = true;
        }
    }

    private void onScrolledTopAndPull(boolean z) {
        MessageDO<?> messageDOFindFirstVisibleMessage;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1409493789")) {
            iSurgeon.surgeon$dispatch("1409493789", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (!z && (messageDOFindFirstVisibleMessage = findFirstVisibleMessage()) != null) {
            this.mFirstVisibleCode = messageDOFindFirstVisibleMessage.messageCode;
            this.mFirstVisibleTime = messageDOFindFirstVisibleMessage.sendTime;
        }
        this.mFlowRepository.queryMessageV2(false, false, MessageFlowConstant.PAGE_SIZE, false, z, this.mQueryListener, null);
    }

    public void addMessagePresenter(MessagePresenter messagePresenter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1898291310")) {
            iSurgeon.surgeon$dispatch("-1898291310", new Object[]{this, messagePresenter});
        } else {
            this.mMessagePresenters.put(messagePresenter.getClass(), messagePresenter);
            messagePresenter.onCreate(this);
        }
    }

    public MessageVO convert2MessageVO(@Nullable Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1337107910")) {
            return (MessageVO) iSurgeon.surgeon$dispatch("1337107910", new Object[]{this, message});
        }
        if (message == null) {
            return null;
        }
        return this.mView.getMessageConvertor().convert(MessageConverter.convertMessageToMessageDO(message, CallContext.obtain(this.mIdentifier)));
    }

    @Override // com.taobao.message.opensdk.component.BasePresenter
    public void destroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1943072039")) {
            iSurgeon.surgeon$dispatch("1943072039", new Object[]{this});
        } else {
            this.mFlowRepository.destory();
        }
    }

    public MessageDO getMessage(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1613469586")) {
            return (MessageDO) iSurgeon.surgeon$dispatch("1613469586", new Object[]{this, code});
        }
        return null;
    }

    @Override // com.taobao.message.opensdk.component.msgflow.FeaturePresenter.Host
    public k<MessageDO> getMessageList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1492478896") ? (k) iSurgeon.surgeon$dispatch("1492478896", new Object[]{this}) : this.mFlowRepository.getMessageList();
    }

    public <T> T getMessagePresenter(Class<T> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1131280191") ? (T) iSurgeon.surgeon$dispatch("1131280191", new Object[]{this, cls}) : (T) this.mMessagePresenters.get(cls);
    }

    @Override // com.taobao.message.opensdk.component.msgflow.FeaturePresenter.Host
    public MessageVO getMessageVO(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "944555528")) {
            return (MessageVO) iSurgeon.surgeon$dispatch("944555528", new Object[]{this, code});
        }
        return null;
    }

    @Override // com.taobao.message.opensdk.component.msgflow.FeaturePresenter.Host
    public MessageFlowView getView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-581907823") ? (MessageFlowView) iSurgeon.surgeon$dispatch("-581907823", new Object[]{this}) : this.mView;
    }

    public boolean isMsgEmpty() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1181305527") ? ((Boolean) iSurgeon.surgeon$dispatch("1181305527", new Object[]{this})).booleanValue() : this.mDatas.isEmpty();
    }

    @Override // com.taobao.message.uicommon.model.MessagePresenter.Host
    public void notifyAllRangeChanged() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "795128722")) {
            iSurgeon.surgeon$dispatch("795128722", new Object[]{this});
        } else {
            this.mView.notifyAllRangeChanged();
        }
    }

    @Override // com.taobao.message.uicommon.model.MessagePresenter.Host
    public void notifyDataSetChanged(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1215366480")) {
            iSurgeon.surgeon$dispatch("1215366480", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.mView.notifyDataSetChanged(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.taobao.message.uicommon.listener.EventListener
    public boolean onEvent(com.taobao.message.uicommon.model.Event<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1737454432")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1737454432", new Object[]{this, event})).booleanValue();
        }
        EventListener eventListener = this.mOutListener;
        if (eventListener != null && eventListener.onEvent(event)) {
            return true;
        }
        String str = event.name;
        str.getClass();
        if (str.equals(GlobalEventConstant.EVENT_LIST_PULL)) {
            T t = event.object;
            onScrolledTopAndPull((t instanceof Boolean) && ((Boolean) t).booleanValue());
        } else if (str.equals(GlobalEventConstant.EVENT_LIST_SCROLLED)) {
            onScrolled(((Integer) event.arg0).intValue(), ((Integer) event.arg1).intValue());
        }
        return false;
    }

    public void removeMessagePresenter(Class cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1045228249")) {
            iSurgeon.surgeon$dispatch("1045228249", new Object[]{this, cls});
        } else {
            this.mMessagePresenters.remove(cls);
        }
    }

    @Override // com.taobao.message.opensdk.component.msgflow.FeaturePresenter.Host
    public void removeMessages(List<MessageDO> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1285748470")) {
            iSurgeon.surgeon$dispatch("-1285748470", new Object[]{this, list});
            return;
        }
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<MessageDO> it = list.iterator();
            while (it.hasNext()) {
                Code code = it.next().messageCode;
                if (code != null) {
                    arrayList.add(code);
                }
            }
            this.mFlowRepository.removeMessages(arrayList);
        }
    }

    public void setBurnEndTime(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-466998766")) {
            iSurgeon.surgeon$dispatch("-466998766", new Object[]{this, Long.valueOf(j)});
        } else {
            this.mBurnEndTime = j;
        }
    }

    public void setEventListener(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-61649180")) {
            iSurgeon.surgeon$dispatch("-61649180", new Object[]{this, eventListener});
        } else {
            this.mOutListener = eventListener;
        }
    }

    public void setNewMsgForceScroll(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1542497472")) {
            iSurgeon.surgeon$dispatch("-1542497472", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.mNewMsgForceScroll = z;
        }
    }

    @Override // com.taobao.message.opensdk.component.BasePresenter
    public void start() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1066965695")) {
            iSurgeon.surgeon$dispatch("1066965695", new Object[]{this});
            return;
        }
        this.mView.setData(this.mDatas);
        MessageLog.d(TAG, "loadHistoryMsg time:" + System.currentTimeMillis());
        this.mFlowRepository.enter();
        this.mView.onStartLoadFirstBatch();
        this.mFlowRepository.queryMessageV2(true, true, MessageFlowConstant.PAGE_SIZE, false, false, this.mQueryListener, null);
    }

    @Override // com.taobao.message.opensdk.component.BasePresenter
    public final /* synthetic */ void stop() {
        a.b(this);
    }

    public void updateLocalData(List<MessageDO> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1239296026")) {
            iSurgeon.surgeon$dispatch("-1239296026", new Object[]{this, list});
        } else {
            this.mFlowRepository.updateLocalData(list, false);
        }
    }

    public void onCache(List<Code> list, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1546848862")) {
            iSurgeon.surgeon$dispatch("1546848862", new Object[]{this, list, bool});
        } else if (bool.booleanValue()) {
            handleMessage(1, calculateIndex(list));
        } else {
            handleMessage(0, calculateIndex(list));
        }
    }

    public void onError(String str, String str2, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1552524447")) {
            iSurgeon.surgeon$dispatch("-1552524447", new Object[]{this, str, str2, bool});
        } else {
            this.mView.completeLoadMore(false, 0, null);
        }
    }

    public void onSuccess(List<Code> list, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1856980769")) {
            iSurgeon.surgeon$dispatch("-1856980769", new Object[]{this, list, bool});
            return;
        }
        if (bool.booleanValue()) {
            handleMessage(1, calculateIndex(list));
        } else {
            handleMessage(0, calculateIndex(list));
        }
        this.mView.completeLoadMore(false, 0, null);
    }
}
