package com.lazada.msg.ui.component.conversationlist.model;

import androidx.databinding.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.IEventHandler;
import com.taobao.message.common.inter.service.event.EventListener;
import com.taobao.message.common.inter.service.listener.GetFinalResultCacheListener;
import com.taobao.message.common.inter.service.listener.GetResultCacheListener;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.common.inter.service.model.MessageWrapper;
import com.taobao.message.common.inter.service.model.pdo.ConversationDO;
import com.taobao.message.kit.monitor.ImOperationScene;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.opensdk.component.list.ConversationListRepository;
import com.taobao.message.platform.dataprovider.IChatInfo;
import com.taobao.message.platform.dataprovider.ImOperationContext;
import com.taobao.message.platform.dataprovider.WrapperDataProvider;
import java.util.List;
import um1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MessageConversationReposity implements ConversationListRepository, IEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static String TAG = "IM_MessageConversationReposity";
    private WrapperDataProvider mDataProvider;
    private k<MessageWrapper> mMergeAccountWrapperList;
    private k<MessageWrapper> mWrapperList;

    public MessageConversationReposity(String str, boolean z, IChatInfo iChatInfo) {
        MessageLog.e(TAG, "MessageConversationReposity()");
        WrapperDataProvider wrapperDataProvider = new WrapperDataProvider(str, iChatInfo, 0, z);
        this.mDataProvider = wrapperDataProvider;
        wrapperDataProvider.reverse(true);
        this.mDataProvider.replaceFlag(0);
        this.mDataProvider.start();
        this.mWrapperList = this.mDataProvider.getObservableList();
        this.mMergeAccountWrapperList = this.mDataProvider.getMergeAccountObservableList();
    }

    public void destroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1918246407")) {
            iSurgeon.surgeon$dispatch("1918246407", new Object[]{this});
        } else {
            this.mDataProvider.destory();
        }
    }

    public void enter() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2037556585")) {
            iSurgeon.surgeon$dispatch("2037556585", new Object[]{this});
        } else {
            this.mDataProvider.enter();
        }
    }

    public void loadMore(GetResultListener<List<Code>, Void> getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "980489723")) {
            iSurgeon.surgeon$dispatch("980489723", new Object[]{this, getResultListener});
        } else {
            this.mDataProvider.loadMore(getResultListener);
        }
    }

    public void loadMoreSession(final GetResultListener<Void, Void> getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2018720077")) {
            iSurgeon.surgeon$dispatch("-2018720077", new Object[]{this, getResultListener});
        } else {
            this.mDataProvider.loadMoreSession(new GetResultCacheListener<Void, Void>() { // from class: com.lazada.msg.ui.component.conversationlist.model.MessageConversationReposity.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.common.inter.service.listener.GetResultCacheListener
                public void onCache(Void r5, Void r6) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1780802841")) {
                        iSurgeon2.surgeon$dispatch("1780802841", new Object[]{this, r5, r6});
                    } else {
                        getResultListener.onSuccess(null, null);
                    }
                }

                @Override // com.taobao.message.common.inter.service.listener.GetResultListener
                public void onError(String str, String str2, Void r7) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "803247424")) {
                        iSurgeon2.surgeon$dispatch("803247424", new Object[]{this, str, str2, r7});
                    } else {
                        getResultListener.onError(str, str2, r7);
                    }
                }

                @Override // com.taobao.message.common.inter.service.listener.GetResultListener
                public void onSuccess(Void r5, Void r6) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1946773768")) {
                        iSurgeon2.surgeon$dispatch("-1946773768", new Object[]{this, r5, r6});
                    } else {
                        getResultListener.onSuccess(null, null);
                    }
                }
            });
        }
    }

    public void loadMoreStaredSessions(final GetResultListener<Void, Void> getResultListener, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-968074057")) {
            iSurgeon.surgeon$dispatch("-968074057", new Object[]{this, getResultListener, str});
        } else {
            this.mDataProvider.loadMoreStaredSession(new GetResultListener<Void, Void>() { // from class: com.lazada.msg.ui.component.conversationlist.model.MessageConversationReposity.3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.common.inter.service.listener.GetResultListener
                public void onError(String str2, String str3, Void r7) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-882932414")) {
                        iSurgeon2.surgeon$dispatch("-882932414", new Object[]{this, str2, str3, r7});
                    } else {
                        getResultListener.onError(str2, str3, null);
                    }
                }

                @Override // com.taobao.message.common.inter.service.listener.GetResultListener
                public void onSuccess(Void r5, Void r6) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1995105146")) {
                        iSurgeon2.surgeon$dispatch("1995105146", new Object[]{this, r5, r6});
                    } else {
                        getResultListener.onSuccess(null, null);
                    }
                }
            }, str);
        }
    }

    public void loadMoreUnreadSession(final GetResultListener<Void, Void> getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1559383810")) {
            iSurgeon.surgeon$dispatch("1559383810", new Object[]{this, getResultListener});
        } else {
            this.mDataProvider.loadMoreUnreadSession(new GetResultCacheListener<Void, Void>() { // from class: com.lazada.msg.ui.component.conversationlist.model.MessageConversationReposity.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.common.inter.service.listener.GetResultCacheListener
                public void onCache(Void r5, Void r6) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "80062362")) {
                        iSurgeon2.surgeon$dispatch("80062362", new Object[]{this, r5, r6});
                    } else {
                        getResultListener.onSuccess(null, null);
                    }
                }

                @Override // com.taobao.message.common.inter.service.listener.GetResultListener
                public void onError(String str, String str2, Void r7) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "2107641153")) {
                        iSurgeon2.surgeon$dispatch("2107641153", new Object[]{this, str, str2, r7});
                    } else {
                        getResultListener.onError(str, str2, r7);
                    }
                }

                @Override // com.taobao.message.common.inter.service.listener.GetResultListener
                public void onSuccess(Void r5, Void r6) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "24165689")) {
                        iSurgeon2.surgeon$dispatch("24165689", new Object[]{this, r5, r6});
                    } else {
                        getResultListener.onSuccess(null, null);
                    }
                }
            });
        }
    }

    public void loadMoreV2(final GetFinalResultCacheListener<List<ConversationViewModel>, Void> getFinalResultCacheListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1048788371")) {
            iSurgeon.surgeon$dispatch("-1048788371", new Object[]{this, getFinalResultCacheListener});
        } else {
            this.mDataProvider.loadMoreV2(new GetFinalResultCacheListener<List<MessageWrapper>, Void>() { // from class: com.lazada.msg.ui.component.conversationlist.model.MessageConversationReposity.4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.common.inter.service.listener.GetResultCacheListener
                public void onCache(List<MessageWrapper> list, Void r6) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1763454822")) {
                        iSurgeon2.surgeon$dispatch("1763454822", new Object[]{this, list, r6});
                        return;
                    }
                    GetFinalResultCacheListener getFinalResultCacheListener2 = getFinalResultCacheListener;
                    if (getFinalResultCacheListener2 != null) {
                        getFinalResultCacheListener2.onCache(a.b(list), r6);
                    }
                }

                @Override // com.taobao.message.common.inter.service.listener.GetResultListener
                public void onError(String str, String str2, Void r7) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "421461315")) {
                        iSurgeon2.surgeon$dispatch("421461315", new Object[]{this, str, str2, r7});
                        return;
                    }
                    GetFinalResultCacheListener getFinalResultCacheListener2 = getFinalResultCacheListener;
                    if (getFinalResultCacheListener2 != null) {
                        getFinalResultCacheListener2.onError(str, str2, r7);
                    }
                }

                @Override // com.taobao.message.common.inter.service.listener.GetFinalResultCacheListener
                public void onFinalSuccess(List<MessageWrapper> list, Void r6) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-405941819")) {
                        iSurgeon2.surgeon$dispatch("-405941819", new Object[]{this, list, r6});
                        return;
                    }
                    GetFinalResultCacheListener getFinalResultCacheListener2 = getFinalResultCacheListener;
                    if (getFinalResultCacheListener2 != null) {
                        getFinalResultCacheListener2.onFinalSuccess(a.b(list), r6);
                    }
                }

                @Override // com.taobao.message.common.inter.service.listener.GetResultListener
                public void onSuccess(List<MessageWrapper> list, Void r6) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "460983429")) {
                        iSurgeon2.surgeon$dispatch("460983429", new Object[]{this, list, r6});
                        return;
                    }
                    GetFinalResultCacheListener getFinalResultCacheListener2 = getFinalResultCacheListener;
                    if (getFinalResultCacheListener2 != null) {
                        getFinalResultCacheListener2.onSuccess(a.b(list), r6);
                    }
                }
            }, new ImOperationContext.Builder().setScene(new ImOperationScene("loadMore")).build());
        }
    }

    public void refresh(GetResultListener<Void, Void> getResultListener, ImOperationContext imOperationContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-551539217")) {
            iSurgeon.surgeon$dispatch("-551539217", new Object[]{this, getResultListener, imOperationContext});
        } else {
            this.mDataProvider.refresh(getResultListener, imOperationContext);
        }
    }

    public void refreshStaredSessions(final GetResultListener<Void, Void> getResultListener, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1183785137")) {
            iSurgeon.surgeon$dispatch("-1183785137", new Object[]{this, getResultListener, str});
        } else {
            this.mDataProvider.refreshStaredSessions(new GetResultListener<Void, Void>() { // from class: com.lazada.msg.ui.component.conversationlist.model.MessageConversationReposity.7
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.common.inter.service.listener.GetResultListener
                public void onError(String str2, String str3, Void r7) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "39675206")) {
                        iSurgeon2.surgeon$dispatch("39675206", new Object[]{this, str2, str3, r7});
                    } else {
                        getResultListener.onError(str2, str3, null);
                    }
                }

                @Override // com.taobao.message.common.inter.service.listener.GetResultListener
                public void onSuccess(Void r5, Void r6) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1288928382")) {
                        iSurgeon2.surgeon$dispatch("1288928382", new Object[]{this, r5, r6});
                    } else {
                        getResultListener.onSuccess(null, null);
                    }
                }
            }, str);
        }
    }

    public void refreshUnreadSessions(final GetResultListener<Void, Void> getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1017371591")) {
            iSurgeon.surgeon$dispatch("1017371591", new Object[]{this, getResultListener});
        } else {
            this.mDataProvider.refreshUnreadSessions(new GetResultListener<Void, Void>() { // from class: com.lazada.msg.ui.component.conversationlist.model.MessageConversationReposity.6
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.common.inter.service.listener.GetResultListener
                public void onError(String str, String str2, Void r7) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1264718523")) {
                        iSurgeon2.surgeon$dispatch("-1264718523", new Object[]{this, str, str2, r7});
                    } else {
                        getResultListener.onError(str, str2, null);
                    }
                }

                @Override // com.taobao.message.common.inter.service.listener.GetResultListener
                public void onSuccess(Void r5, Void r6) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-682011075")) {
                        iSurgeon2.surgeon$dispatch("-682011075", new Object[]{this, r5, r6});
                    } else {
                        getResultListener.onSuccess(null, null);
                    }
                }
            });
        }
    }

    public void refreshV2(final GetFinalResultCacheListener<List<ConversationViewModel>, Void> getFinalResultCacheListener, ImOperationContext imOperationContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "69622461")) {
            iSurgeon.surgeon$dispatch("69622461", new Object[]{this, getFinalResultCacheListener, imOperationContext});
        } else {
            this.mDataProvider.refreshV2(new GetFinalResultCacheListener<List<MessageWrapper>, Void>() { // from class: com.lazada.msg.ui.component.conversationlist.model.MessageConversationReposity.5
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.common.inter.service.listener.GetResultCacheListener
                public void onCache(List<MessageWrapper> list, Void r6) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "62714343")) {
                        iSurgeon2.surgeon$dispatch("62714343", new Object[]{this, list, r6});
                        return;
                    }
                    GetFinalResultCacheListener getFinalResultCacheListener2 = getFinalResultCacheListener;
                    if (getFinalResultCacheListener2 != null) {
                        getFinalResultCacheListener2.onCache(a.b(list), r6);
                    }
                }

                @Override // com.taobao.message.common.inter.service.listener.GetResultListener
                public void onError(String str, String str2, Void r7) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1725855044")) {
                        iSurgeon2.surgeon$dispatch("1725855044", new Object[]{this, str, str2, r7});
                        return;
                    }
                    GetFinalResultCacheListener getFinalResultCacheListener2 = getFinalResultCacheListener;
                    if (getFinalResultCacheListener2 != null) {
                        getFinalResultCacheListener2.onError(str, str2, r7);
                    }
                }

                @Override // com.taobao.message.common.inter.service.listener.GetFinalResultCacheListener
                public void onFinalSuccess(List<MessageWrapper> list, Void r6) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "363228196")) {
                        iSurgeon2.surgeon$dispatch("363228196", new Object[]{this, list, r6});
                        return;
                    }
                    GetFinalResultCacheListener getFinalResultCacheListener2 = getFinalResultCacheListener;
                    if (getFinalResultCacheListener2 != null) {
                        getFinalResultCacheListener2.onFinalSuccess(a.b(list), r6);
                    }
                }

                @Override // com.taobao.message.common.inter.service.listener.GetResultListener
                public void onSuccess(List<MessageWrapper> list, Void r6) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1863044410")) {
                        iSurgeon2.surgeon$dispatch("-1863044410", new Object[]{this, list, r6});
                        return;
                    }
                    GetFinalResultCacheListener getFinalResultCacheListener2 = getFinalResultCacheListener;
                    if (getFinalResultCacheListener2 != null) {
                        getFinalResultCacheListener2.onSuccess(a.b(list), r6);
                    }
                }
            }, imOperationContext);
        }
    }

    public void removeConversions(List<ConversationDO> list, GetResultListener getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1286819802")) {
            iSurgeon.surgeon$dispatch("-1286819802", new Object[]{this, list, getResultListener});
        } else {
            this.mDataProvider.removeConversions(list, getResultListener);
        }
    }

    @Override // com.taobao.message.common.inter.service.IEventHandler
    public void setEventListener(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "414335585")) {
            iSurgeon.surgeon$dispatch("414335585", new Object[]{this, eventListener});
        } else {
            this.mDataProvider.setEventListener(eventListener);
        }
    }

    public void setPagingMode(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "926924979")) {
            iSurgeon.surgeon$dispatch("926924979", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.mDataProvider.setPagingMode(i);
        }
    }

    /* JADX INFO: renamed from: getMergeAccountConversation, reason: merged with bridge method [inline-methods] */
    public k<MessageWrapper> m66getMergeAccountConversation() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1675376041") ? (k) iSurgeon.surgeon$dispatch("1675376041", new Object[]{this}) : this.mMergeAccountWrapperList;
    }

    /* JADX INFO: renamed from: getRecentConversation, reason: merged with bridge method [inline-methods] */
    public k<MessageWrapper> m67getRecentConversation() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-701541149") ? (k) iSurgeon.surgeon$dispatch("-701541149", new Object[]{this}) : this.mWrapperList;
    }
}
