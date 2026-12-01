package com.taobao.message.platform.dataprovider;

import android.os.CountDownTimer;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.facebook.m;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventChannelSupport;
import com.taobao.message.common.inter.service.event.EventListener;
import com.taobao.message.common.inter.service.event.StickyEventChannelSupport;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.listener.GetFinalResultCacheListener;
import com.taobao.message.common.inter.service.listener.GetFinalResultCacheListener2;
import com.taobao.message.common.inter.service.listener.GetResultCacheListener;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.model.MessageWrapper;
import com.taobao.message.common.inter.service.type.EventType;
import com.taobao.message.common.inter.service.type.FetchType;
import com.taobao.message.kit.core.BaseMsgRunnable;
import com.taobao.message.kit.core.DefalutScheduler;
import com.taobao.message.kit.core.Module;
import com.taobao.message.kit.core.Scheduler;
import com.taobao.message.kit.monitor.IMMonitorCacheManager;
import com.taobao.message.kit.monitor.ImMonitorTrackUtil;
import com.taobao.message.kit.monitor.MsgKitMonitor;
import com.taobao.message.kit.monitor.MsgKitTimeUtil;
import com.taobao.message.kit.monitor.trace.impl.Tracer;
import com.taobao.message.kit.monitor.trace.interf.IMSpan;
import com.taobao.message.kit.monitor.trace.interf.IMStage;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.MsgMonitor;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.TreeEngine;
import com.taobao.message.msgboxtree.task.action.data.ListData;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.util.Pair;
import com.taobao.message.msgboxtree.util.TreeUtil;
import com.taobao.message.platform.constant.PlatformEventConstants;
import com.taobao.message.platform.convert.MessageWrapperConverter;
import com.taobao.message.platform.init.MessageDataInit;
import com.taobao.message.platform.util.MsgKitMonitorUtils;
import com.taobao.message.platform.util.SessionTagsUtil;
import com.taobao.message.ripple.datasource.dataobject.Session;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NodeDataProvider implements IDataProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String ERROR_CODE_EMPTY_CHATINFO = "chatinfo_empty";
    private static final int MAX_RECALL_MESSAGE_NODE_CODE_SIZE = 200;
    public static final int MODE_PRIORITY_LOCAL = 1;
    public static final int MODE_PRIORITY_REMOTE = 0;
    public static final int PAGE_SIZE = 20;
    private static final String TAG = "NodeDataProvider";
    private CountDownTimer countDownTimer;
    private boolean isMessageMonitor;
    private boolean isSessionMonitor;
    private String loadMoreChainId;
    private IChatInfo mChatInfo;
    private DataManager mDataManager;
    private List<IDataProviderHook> mDataProviderHooks;
    private NodeChecker mFilter;
    private volatile boolean mFirstFlag;
    private EventListener mGlobalEventListener;
    private String mIdentifier;
    private NodeChecker mIndexChecker;
    private volatile boolean mLoadingDataFlag;
    private volatile LoadingDataType mLoadingDataType;
    private volatile boolean mLoadingUnReadDataFlag;
    private DataInfo mLodeMoreDesc;

    @Nullable
    private final DataManager mMergeAccountDataManager;
    private int mMode;
    private EventListener mOutEventListener;
    private int mPagingMode;
    private final List<Code> mRecallMessageNodeCodeList;
    private Scheduler mScheduler;
    private boolean messageListEmpty;
    private boolean sessionListEmpty;

    /* JADX INFO: renamed from: com.taobao.message.platform.dataprovider.NodeDataProvider$11, reason: invalid class name */
    public class AnonymousClass11 implements GetResultListener<Code, Void> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        final /* synthetic */ List val$contentNodes;
        final /* synthetic */ OperationListener val$listener;

        /* JADX INFO: renamed from: com.taobao.message.platform.dataprovider.NodeDataProvider$11$1, reason: invalid class name */
        public class AnonymousClass1 extends BaseMsgRunnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            final /* synthetic */ Code val$data;

            /* JADX INFO: renamed from: com.taobao.message.platform.dataprovider.NodeDataProvider$11$1$1, reason: invalid class name and collision with other inner class name */
            public class C00181 implements TaskObserver<Object> {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public C00181() {
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onCompleted() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1170936937")) {
                        iSurgeon.surgeon$dispatch("1170936937", new Object[]{this});
                    } else {
                        NodeDataProvider.this.mScheduler.run(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.11.1.1.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            public void execute() {
                                ISurgeon iSurgeon2 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon2, "967858381")) {
                                    iSurgeon2.surgeon$dispatch("967858381", new Object[]{this});
                                    return;
                                }
                                ArrayList arrayList = new ArrayList();
                                Iterator it = AnonymousClass11.this.val$contentNodes.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(((ContentNode) it.next()).getNodeCode());
                                }
                                NodeDataProvider.this.mDataManager.removeData(arrayList);
                                NodeDataProvider.this.mDataManager.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.11.1.1.1.1
                                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                    @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                                    public void notifyDataSetChanged() {
                                        ISurgeon iSurgeon3 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon3, "226144694")) {
                                            iSurgeon3.surgeon$dispatch("226144694", new Object[]{this});
                                            return;
                                        }
                                        OperationListener operationListener = AnonymousClass11.this.val$listener;
                                        if (operationListener != null) {
                                            operationListener.onSuccess(null, null);
                                        }
                                    }
                                });
                            }
                        });
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onData(Object obj, DataInfo dataInfo) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1486016604")) {
                        iSurgeon.surgeon$dispatch("1486016604", new Object[]{this, obj, dataInfo});
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onError(final String str, final String str2, final Object obj) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-2060258820")) {
                        iSurgeon.surgeon$dispatch("-2060258820", new Object[]{this, str, str2, obj});
                    } else {
                        NodeDataProvider.this.mDataManager.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.11.1.1.2
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                            public void notifyDataSetChanged() {
                                ISurgeon iSurgeon2 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon2, "-1608977982")) {
                                    iSurgeon2.surgeon$dispatch("-1608977982", new Object[]{this});
                                    return;
                                }
                                OperationListener operationListener = AnonymousClass11.this.val$listener;
                                if (operationListener != null) {
                                    operationListener.onError(str, str2, obj);
                                }
                            }
                        });
                    }
                }
            }

            public AnonymousClass1(Code code) {
                this.val$data = code;
            }

            public void execute() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "565270259")) {
                    iSurgeon.surgeon$dispatch("565270259", new Object[]{this});
                } else {
                    ((TreeEngine) Module.getInstance().get(TreeEngine.class, NodeDataProvider.this.mIdentifier)).execute(Task.obtain(5, this.val$data), new C00181(), CallContext.obtain(NodeDataProvider.this.mIdentifier));
                }
            }
        }

        public AnonymousClass11(List list, OperationListener operationListener) {
            this.val$contentNodes = list;
            this.val$listener = operationListener;
        }

        public void onError(String str, String str2, Void r7) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-139745043")) {
                iSurgeon.surgeon$dispatch("-139745043", new Object[]{this, str, str2, r7});
                return;
            }
            OperationListener operationListener = this.val$listener;
            if (operationListener != null) {
                operationListener.onError(str, str2, null);
            }
        }

        public void onSuccess(Code code, Void r6) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "753804395")) {
                iSurgeon.surgeon$dispatch("753804395", new Object[]{this, code, r6});
            } else {
                NodeDataProvider.this.mScheduler.run(new AnonymousClass1(code));
            }
        }
    }

    /* JADX INFO: renamed from: com.taobao.message.platform.dataprovider.NodeDataProvider$17, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass17 {
        static final /* synthetic */ int[] $SwitchMap$com$taobao$message$platform$dataprovider$NodeDataProvider$LoadingDataType;

        static {
            int[] iArr = new int[LoadingDataType.values().length];
            $SwitchMap$com$taobao$message$platform$dataprovider$NodeDataProvider$LoadingDataType = iArr;
            try {
                iArr[LoadingDataType.LoadingUnReadDataFlag.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$taobao$message$platform$dataprovider$NodeDataProvider$LoadingDataType[LoadingDataType.LoadingStaredSession.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: com.taobao.message.platform.dataprovider.NodeDataProvider$2, reason: invalid class name */
    public class AnonymousClass2 implements GetResultListener<Code, Void> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        final /* synthetic */ CallContext val$callContext;
        final /* synthetic */ String val$chainId;
        final /* synthetic */ GetResultListener val$listener;

        public AnonymousClass2(String str, GetResultListener getResultListener, CallContext callContext) {
            this.val$chainId = str;
            this.val$listener = getResultListener;
            this.val$callContext = callContext;
        }

        public void onError(String str, String str2, Void r7) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1022085109")) {
                iSurgeon.surgeon$dispatch("1022085109", new Object[]{this, str, str2, r7});
                return;
            }
            GetResultListener getResultListener = this.val$listener;
            if (getResultListener != null) {
                getResultListener.onError(str, str2, r7);
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = "getNodeFail";
            }
            ImMonitorTrackUtil.trackChainSuccessOrFailRate("constant_load_conversation", false, str, str2, this.val$chainId);
        }

        public void onSuccess(final Code code, Void r6) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-305575837")) {
                iSurgeon.surgeon$dispatch("-305575837", new Object[]{this, code, r6});
            } else {
                NodeDataProvider.this.mScheduler.run(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.2.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    public void execute() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1303824379")) {
                            iSurgeon2.surgeon$dispatch("1303824379", new Object[]{this});
                            return;
                        }
                        ListData listData = new ListData();
                        listData.setCursor(-1L);
                        listData.setFetchType(FetchType.FetchTypeNew);
                        listData.setPageSize(Env.pageSize());
                        listData.setPagingMode(NodeDataProvider.this.mPagingMode);
                        GetFinalResultCacheListener<List<Code>, Void> getFinalResultCacheListener = new GetFinalResultCacheListener<List<Code>, Void>() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.2.1.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            public void onCache(List<Code> list, Void r7) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1497418610")) {
                                    iSurgeon3.surgeon$dispatch("1497418610", new Object[]{this, list, r7});
                                    return;
                                }
                                GetResultCacheListener getResultCacheListener = AnonymousClass2.this.val$listener;
                                if (getResultCacheListener != null && (getResultCacheListener instanceof GetResultCacheListener)) {
                                    getResultCacheListener.onCache((Object) null, r7);
                                }
                                if (list == null || list.isEmpty()) {
                                    return;
                                }
                                NodeDataProvider.this.sessionListEmpty = false;
                            }

                            public void onError(String str, String str2, Void r9) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1544100687")) {
                                    iSurgeon3.surgeon$dispatch("1544100687", new Object[]{this, str, str2, r9});
                                    return;
                                }
                                MessageLog.e(NodeDataProvider.TAG, new Object[]{str, str2});
                                NodeDataProvider.this.mLoadingDataFlag = false;
                                GetResultListener getResultListener = AnonymousClass2.this.val$listener;
                                if (getResultListener != null) {
                                    getResultListener.onError(str, str2, r9);
                                }
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                NodeDataProvider.this.sendGlobalRefreshTask(anonymousClass2.val$callContext, code);
                                ImMonitorTrackUtil.trackChainSuccessOrFailRate("constant_load_conversation", false, str, str2, AnonymousClass2.this.val$chainId);
                                if (NodeDataProvider.this.sessionListEmpty) {
                                    MsgMonitor.commitCount("im", "im_majorchain_sessionlist_empty", m.c("errorCode: ", str, "errorMsg: ", str2), 1.0d);
                                }
                            }

                            public void onFinalSuccess(List<Code> list, Void r7) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1561317433")) {
                                    iSurgeon3.surgeon$dispatch("1561317433", new Object[]{this, list, r7});
                                } else {
                                    ImMonitorTrackUtil.trackChainCostTime("constant_load_conversation", AnonymousClass2.this.val$chainId);
                                }
                            }

                            public void onSuccess(List<Code> list, Void r7) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-1796745839")) {
                                    iSurgeon3.surgeon$dispatch("-1796745839", new Object[]{this, list, r7});
                                    return;
                                }
                                StringBuilder sb = new StringBuilder("refresh, onSuccess(");
                                sb.append(list == null ? 0 : list.size());
                                sb.append(")");
                                MessageLog.d(NodeDataProvider.TAG, sb.toString());
                                GetResultListener getResultListener = AnonymousClass2.this.val$listener;
                                if (getResultListener != null) {
                                    getResultListener.onSuccess((Object) null, (Object) null);
                                }
                                NodeDataProvider.this.mFirstFlag = false;
                                NodeDataProvider.this.mLoadingDataFlag = false;
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                NodeDataProvider.this.sendGlobalRefreshTask(anonymousClass2.val$callContext, code);
                                if (list != null && !list.isEmpty()) {
                                    NodeDataProvider.this.sessionListEmpty = false;
                                }
                                if (NodeDataProvider.this.sessionListEmpty) {
                                    MsgMonitor.commitCount("im", "im_majorchain_sessionlist_empty", "onSuccess method Return Empty", 1.0d);
                                }
                            }
                        };
                        TreeEngine treeEngine = (TreeEngine) Module.getInstance().get(TreeEngine.class, NodeDataProvider.this.mIdentifier);
                        LocalPriorityDataProcessor refreshDataProcessor = Env.isSeller() ? NodeDataProvider.this.new RefreshDataProcessor(getFinalResultCacheListener) : NodeDataProvider.this.new BuyerRefreshDataProcessor(getFinalResultCacheListener);
                        Task taskObtain = Task.obtain(3, code, listData);
                        taskObtain.setTaskId(AnonymousClass2.this.val$chainId);
                        treeEngine.execute(taskObtain, refreshDataProcessor, CallContext.obtain(NodeDataProvider.this.mIdentifier));
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: com.taobao.message.platform.dataprovider.NodeDataProvider$3, reason: invalid class name */
    public class AnonymousClass3 implements GetResultListener<Code, Void> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        final /* synthetic */ CallContext val$callContext;
        final /* synthetic */ String val$chainId;
        final /* synthetic */ GetFinalResultCacheListener val$listener;

        public AnonymousClass3(String str, GetFinalResultCacheListener getFinalResultCacheListener, CallContext callContext) {
            this.val$chainId = str;
            this.val$listener = getFinalResultCacheListener;
            this.val$callContext = callContext;
        }

        public void onError(String str, String str2, Void r7) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1968488458")) {
                iSurgeon.surgeon$dispatch("-1968488458", new Object[]{this, str, str2, r7});
                return;
            }
            GetFinalResultCacheListener getFinalResultCacheListener = this.val$listener;
            if (getFinalResultCacheListener != null) {
                getFinalResultCacheListener.onError(str, str2, r7);
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = "getNodeFail";
            }
            ImMonitorTrackUtil.trackChainSuccessOrFailRate("constant_load_conversation", false, str, str2, this.val$chainId);
        }

        public void onSuccess(final Code code, Void r6) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1976089406")) {
                iSurgeon.surgeon$dispatch("-1976089406", new Object[]{this, code, r6});
            } else {
                NodeDataProvider.this.mScheduler.run(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.3.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    public void execute() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1483591108")) {
                            iSurgeon2.surgeon$dispatch("-1483591108", new Object[]{this});
                            return;
                        }
                        ListData listData = new ListData();
                        listData.setCursor(-1L);
                        listData.setFetchType(FetchType.FetchTypeNew);
                        listData.setPageSize(Env.pageSize());
                        listData.setPagingMode(NodeDataProvider.this.mPagingMode);
                        GetFinalResultCacheListener2<List<MessageWrapper>, Void> getFinalResultCacheListener2 = new GetFinalResultCacheListener2<List<MessageWrapper>, Void>() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.3.1.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            public void onCache(List<MessageWrapper> list, Void r7) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1489659251")) {
                                    iSurgeon3.surgeon$dispatch("1489659251", new Object[]{this, list, r7});
                                    return;
                                }
                                GetFinalResultCacheListener getFinalResultCacheListener = AnonymousClass3.this.val$listener;
                                if (getFinalResultCacheListener != null) {
                                    getFinalResultCacheListener.onCache(list, r7);
                                }
                                if (list == null || list.isEmpty()) {
                                    return;
                                }
                                NodeDataProvider.this.sessionListEmpty = false;
                            }

                            public void onError(String str, String str2, Void r9) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1297787600")) {
                                    iSurgeon3.surgeon$dispatch("1297787600", new Object[]{this, str, str2, r9});
                                    return;
                                }
                                MessageLog.e(NodeDataProvider.TAG, new Object[]{str, str2});
                                NodeDataProvider.this.mLoadingDataFlag = false;
                                GetFinalResultCacheListener getFinalResultCacheListener = AnonymousClass3.this.val$listener;
                                if (getFinalResultCacheListener != null) {
                                    getFinalResultCacheListener.onError(str, str2, r9);
                                }
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                NodeDataProvider.this.sendGlobalRefreshTask(anonymousClass3.val$callContext, code);
                                ImMonitorTrackUtil.trackChainSuccessOrFailRate("constant_load_conversation", false, str, str2, AnonymousClass3.this.val$chainId);
                                if (NodeDataProvider.this.sessionListEmpty) {
                                    MsgMonitor.commitCount("im", "im_majorchain_sessionlist_empty", m.c("errorCode: ", str, "errorMsg: ", str2), 1.0d);
                                }
                            }

                            public void onFinalSuccess(List<MessageWrapper> list, Void r7) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1581654808")) {
                                    iSurgeon3.surgeon$dispatch("1581654808", new Object[]{this, list, r7});
                                } else {
                                    onFinalSuccess(list, r7, (DataInfo) null);
                                }
                            }

                            public void onSuccess(List<MessageWrapper> list, Void r7) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-663555246")) {
                                    iSurgeon3.surgeon$dispatch("-663555246", new Object[]{this, list, r7});
                                } else {
                                    onSuccess(list, r7, (DataInfo) null);
                                }
                            }

                            public void onFinalSuccess(List<MessageWrapper> list, Void r7, @Nullable DataInfo dataInfo) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-314590932")) {
                                    iSurgeon3.surgeon$dispatch("-314590932", new Object[]{this, list, r7, dataInfo});
                                    return;
                                }
                                MessageLog.d(NodeDataProvider.TAG, "end refresh " + dataInfo);
                                NodeDataProvider.this.mLodeMoreDesc = dataInfo;
                                ImMonitorTrackUtil.trackChainCostTime("constant_load_conversation", AnonymousClass3.this.val$chainId);
                                GetFinalResultCacheListener2 getFinalResultCacheListener3 = AnonymousClass3.this.val$listener;
                                if (getFinalResultCacheListener3 instanceof GetFinalResultCacheListener2) {
                                    getFinalResultCacheListener3.onFinalSuccess(list, r7, dataInfo);
                                } else if (getFinalResultCacheListener3 != null) {
                                    getFinalResultCacheListener3.onFinalSuccess(list, r7);
                                }
                            }

                            public void onSuccess(List<MessageWrapper> list, Void r7, @Nullable DataInfo dataInfo) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-1716716366")) {
                                    iSurgeon3.surgeon$dispatch("-1716716366", new Object[]{this, list, r7, dataInfo});
                                    return;
                                }
                                StringBuilder sb = new StringBuilder("refresh, onSuccess(");
                                sb.append(list == null ? 0 : list.size());
                                sb.append(")");
                                MessageLog.d(NodeDataProvider.TAG, sb.toString());
                                GetFinalResultCacheListener2 getFinalResultCacheListener3 = AnonymousClass3.this.val$listener;
                                if (getFinalResultCacheListener3 instanceof GetFinalResultCacheListener2) {
                                    getFinalResultCacheListener3.onSuccess((Object) null, (Object) null, (DataInfo) null);
                                } else if (getFinalResultCacheListener3 != null) {
                                    getFinalResultCacheListener3.onSuccess((Object) null, (Object) null);
                                }
                                NodeDataProvider.this.mFirstFlag = false;
                                NodeDataProvider.this.mLoadingDataFlag = false;
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                NodeDataProvider.this.sendGlobalRefreshTask(anonymousClass3.val$callContext, code);
                                if (list != null && !list.isEmpty()) {
                                    NodeDataProvider.this.sessionListEmpty = false;
                                }
                                if (NodeDataProvider.this.sessionListEmpty) {
                                    MsgMonitor.commitCount("im", "im_majorchain_sessionlist_empty", "onSuccess method Return Empty", 1.0d);
                                }
                            }
                        };
                        TreeEngine treeEngine = (TreeEngine) Module.getInstance().get(TreeEngine.class, NodeDataProvider.this.mIdentifier);
                        LocalPriorityDataProcessorV2 refreshDataProcessorV2 = Env.isSeller() ? NodeDataProvider.this.new RefreshDataProcessorV2(getFinalResultCacheListener2) : NodeDataProvider.this.new BuyerRefreshDataProcessorV2(getFinalResultCacheListener2);
                        Task taskObtain = Task.obtain(3, code, listData);
                        taskObtain.setTaskId(AnonymousClass3.this.val$chainId);
                        treeEngine.execute(taskObtain, refreshDataProcessorV2, CallContext.obtain(NodeDataProvider.this.mIdentifier));
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: com.taobao.message.platform.dataprovider.NodeDataProvider$4, reason: invalid class name */
    public class AnonymousClass4 implements GetResultListener<Code, Void> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        final /* synthetic */ String val$chainId;
        final /* synthetic */ long val$curTime;
        final /* synthetic */ GetResultListener val$listener;
        final /* synthetic */ boolean val$onlyStared;
        final /* synthetic */ boolean val$onlyUnread;
        final /* synthetic */ String val$starTag;

        /* JADX INFO: renamed from: com.taobao.message.platform.dataprovider.NodeDataProvider$4$1, reason: invalid class name */
        public class AnonymousClass1 extends BaseMsgRunnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            final /* synthetic */ Code val$code;

            public AnonymousClass1(Code code) {
                this.val$code = code;
            }

            public void execute() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "23960701")) {
                    iSurgeon.surgeon$dispatch("23960701", new Object[]{this});
                    return;
                }
                ContentNode oldData = NodeDataProvider.this.mDataManager.getOldData(new NodeChecker() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.4.1.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // com.taobao.message.platform.dataprovider.NodeChecker
                    public boolean check(ContentNode contentNode) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon2, "-2029184076") ? ((Boolean) iSurgeon2.surgeon$dispatch("-2029184076", new Object[]{this, contentNode})).booleanValue() : NodeDataProvider.this.isIndexNode(contentNode);
                    }
                });
                final ListData listData = new ListData();
                final long sortKey = oldData != null ? oldData.getSortKey() : -1L;
                listData.setCursor(sortKey);
                listData.setFetchType(FetchType.FetchTypeNew);
                listData.setPageSize(Env.pageSize());
                listData.setPagingMode(NodeDataProvider.this.mPagingMode);
                listData.setPagingNodeType(1);
                final TreeEngine treeEngine = (TreeEngine) Module.getInstance().get(TreeEngine.class, NodeDataProvider.this.mIdentifier);
                listData.setOnlyUnread(AnonymousClass4.this.val$onlyUnread);
                listData.setOnlyStared(AnonymousClass4.this.val$onlyStared);
                listData.setExtData(AnonymousClass4.this.val$starTag);
                treeEngine.execute(Task.obtain(12, oldData != null ? oldData.getParentCode() : this.val$code, listData), new TaskObserver<Object>() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.4.1.2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    private void requestList() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1969089485")) {
                            iSurgeon2.surgeon$dispatch("-1969089485", new Object[]{this});
                            return;
                        }
                        GetResultCacheListener<List<Code>, Void> getResultCacheListener = new GetResultCacheListener<List<Code>, Void>() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.4.1.2.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            public void onCache(List<Code> list, Void r6) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "2139267202")) {
                                    iSurgeon3.surgeon$dispatch("2139267202", new Object[]{this, list, r6});
                                    return;
                                }
                                GetResultCacheListener getResultCacheListener2 = AnonymousClass4.this.val$listener;
                                if (getResultCacheListener2 == null || !(getResultCacheListener2 instanceof GetResultCacheListener)) {
                                    return;
                                }
                                getResultCacheListener2.onCache((Object) null, r6);
                            }

                            public void onError(String str, String str2, Void r9) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-442644385")) {
                                    iSurgeon3.surgeon$dispatch("-442644385", new Object[]{this, str, str2, r9});
                                    return;
                                }
                                MessageLog.e(NodeDataProvider.TAG, new Object[]{str, str2});
                                NodeDataProvider.this.mLoadingDataFlag = false;
                                GetResultListener getResultListener = AnonymousClass4.this.val$listener;
                                if (getResultListener != null) {
                                    getResultListener.onError(str, str2, r9);
                                }
                                ImMonitorTrackUtil.trackChainSuccessOrFailRate("chain_constant_conversation_loadmore", false, str, str2, AnonymousClass4.this.val$chainId);
                            }

                            public void onSuccess(List<Code> list, Void r6) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "839427745")) {
                                    iSurgeon3.surgeon$dispatch("839427745", new Object[]{this, list, r6});
                                    return;
                                }
                                NodeDataProvider.this.mLoadingDataFlag = false;
                                GetResultListener getResultListener = AnonymousClass4.this.val$listener;
                                if (getResultListener != null) {
                                    getResultListener.onSuccess((Object) null, (Object) null);
                                }
                                ImMonitorTrackUtil.trackChainCostTime("chain_constant_conversation_loadmore", AnonymousClass4.this.val$chainId);
                            }
                        };
                        listData.setCursor(sortKey);
                        AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                        treeEngine.execute(Task.obtain(3, AnonymousClass1.this.val$code, listData), anonymousClass4.val$onlyUnread ? NodeDataProvider.this.new UnReadDataProcessor(getResultCacheListener, false) : NodeDataProvider.this.getProcessor(getResultCacheListener), CallContext.obtain(NodeDataProvider.this.mIdentifier));
                    }

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onCompleted() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1262839924")) {
                            iSurgeon2.surgeon$dispatch("1262839924", new Object[]{this});
                        } else {
                            ImMonitorTrackUtil.trackIMSdkConversationLoadMore("im_monitor_measure_conversation_loadmore_db", MsgKitTimeUtil.getCurrentTimeStamp() - AnonymousClass4.this.val$curTime);
                            requestList();
                        }
                    }

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onData(Object obj, DataInfo dataInfo) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-379842201")) {
                            iSurgeon2.surgeon$dispatch("-379842201", new Object[]{this, obj, dataInfo});
                        }
                    }

                    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                    public void onError(String str, String str2, Object obj) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "82480455")) {
                            iSurgeon2.surgeon$dispatch("82480455", new Object[]{this, str, str2, obj});
                            return;
                        }
                        MessageLog.e(NodeDataProvider.TAG, new Object[]{str, str2});
                        NodeDataProvider.this.mLoadingDataFlag = false;
                        GetResultListener getResultListener = AnonymousClass4.this.val$listener;
                        if (getResultListener != null) {
                            getResultListener.onError(str, str2, obj);
                        }
                        ImMonitorTrackUtil.trackChainSuccessOrFailRate("chain_constant_conversation_loadmore", false, str, str2, AnonymousClass4.this.val$chainId);
                    }
                }, CallContext.obtain(NodeDataProvider.this.mIdentifier));
            }
        }

        public AnonymousClass4(boolean z, boolean z2, String str, long j, GetResultListener getResultListener, String str2) {
            this.val$onlyUnread = z;
            this.val$onlyStared = z2;
            this.val$starTag = str;
            this.val$curTime = j;
            this.val$listener = getResultListener;
            this.val$chainId = str2;
        }

        public void onError(String str, String str2, Void r9) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-664094729")) {
                iSurgeon.surgeon$dispatch("-664094729", new Object[]{this, str, str2, r9});
                return;
            }
            MessageLog.e(NodeDataProvider.TAG, new Object[]{str, str2});
            if (this.val$listener != null) {
                NodeDataProvider.this.mLoadingDataFlag = false;
                this.val$listener.onError(str, str2, r9);
            }
            ImMonitorTrackUtil.trackChainSuccessOrFailRate("chain_constant_conversation_loadmore", false, str, "GetNodeFail", this.val$chainId);
        }

        public void onSuccess(Code code, Void r6) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "648364321")) {
                iSurgeon.surgeon$dispatch("648364321", new Object[]{this, code, r6});
            } else {
                NodeDataProvider.this.mScheduler.run(new AnonymousClass1(code));
            }
        }
    }

    /* JADX INFO: renamed from: com.taobao.message.platform.dataprovider.NodeDataProvider$5, reason: invalid class name */
    public class AnonymousClass5 implements GetResultListener<Code, Void> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        final /* synthetic */ GetResultListener val$listener;

        public AnonymousClass5(GetResultListener getResultListener) {
            this.val$listener = getResultListener;
        }

        public void onError(String str, String str2, Void r9) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "640299000")) {
                iSurgeon.surgeon$dispatch("640299000", new Object[]{this, str, str2, r9});
                return;
            }
            MessageLog.e(NodeDataProvider.TAG, new Object[]{str, str2});
            NodeDataProvider.this.mLoadingDataFlag = false;
            GetResultListener getResultListener = this.val$listener;
            if (getResultListener != null) {
                getResultListener.onError(str, str2, r9);
            }
        }

        public void onSuccess(final Code code, Void r6) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1022149248")) {
                iSurgeon.surgeon$dispatch("-1022149248", new Object[]{this, code, r6});
            } else {
                NodeDataProvider.this.mScheduler.run(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.5.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    public void execute() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1531512510")) {
                            iSurgeon2.surgeon$dispatch("1531512510", new Object[]{this});
                            return;
                        }
                        ListData listData = new ListData();
                        listData.setCursor(-1L);
                        listData.setFetchType(FetchType.FetchTypeNew);
                        listData.setPageSize(Env.pageSize());
                        listData.setPagingMode(NodeDataProvider.this.mPagingMode);
                        listData.setOnlyUnread(true);
                        ((TreeEngine) Module.getInstance().get(TreeEngine.class, NodeDataProvider.this.mIdentifier)).execute(Task.obtain(3, code, listData), NodeDataProvider.this.new UnReadDataProcessor(new GetResultCacheListener<List<Code>, Void>() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.5.1.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            public void onCache(List<Code> list, Void r7) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1474140533")) {
                                    iSurgeon3.surgeon$dispatch("1474140533", new Object[]{this, list, r7});
                                    return;
                                }
                                MessageLog.d(NodeDataProvider.TAG, "refresh onCache, data = " + list + ", size = " + NodeDataProvider.this.mDataManager.getDataCount());
                                GetResultCacheListener getResultCacheListener = AnonymousClass5.this.val$listener;
                                if (getResultCacheListener == null || !(getResultCacheListener instanceof GetResultCacheListener)) {
                                    return;
                                }
                                getResultCacheListener.onCache((Object) null, r7);
                            }

                            public void onError(String str, String str2, Void r9) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "805161426")) {
                                    iSurgeon3.surgeon$dispatch("805161426", new Object[]{this, str, str2, r9});
                                    return;
                                }
                                MessageLog.e(NodeDataProvider.TAG, new Object[]{str, str2});
                                NodeDataProvider.this.mLoadingDataFlag = false;
                                GetResultListener getResultListener = AnonymousClass5.this.val$listener;
                                if (getResultListener != null) {
                                    getResultListener.onError(str, str2, r9);
                                }
                            }

                            public void onSuccess(List<Code> list, Void r7) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1602825940")) {
                                    iSurgeon3.surgeon$dispatch("1602825940", new Object[]{this, list, r7});
                                    return;
                                }
                                MessageLog.d(NodeDataProvider.TAG, "refresh, onSuccess(" + list + ")");
                                NodeDataProvider.this.mLoadingDataFlag = false;
                                GetResultListener getResultListener = AnonymousClass5.this.val$listener;
                                if (getResultListener != null) {
                                    getResultListener.onSuccess((Object) null, (Object) null);
                                }
                            }
                        }, true), CallContext.obtain(NodeDataProvider.this.mIdentifier));
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: com.taobao.message.platform.dataprovider.NodeDataProvider$6, reason: invalid class name */
    public class AnonymousClass6 implements GetResultListener<Code, Void> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        final /* synthetic */ GetResultListener val$listener;
        final /* synthetic */ String val$starTag;

        public AnonymousClass6(String str, GetResultListener getResultListener) {
            this.val$starTag = str;
            this.val$listener = getResultListener;
        }

        public void onError(String str, String str2, Void r9) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1944692729")) {
                iSurgeon.surgeon$dispatch("1944692729", new Object[]{this, str, str2, r9});
                return;
            }
            MessageLog.e(NodeDataProvider.TAG, new Object[]{str, str2});
            NodeDataProvider.this.mLoadingDataFlag = false;
            GetResultListener getResultListener = this.val$listener;
            if (getResultListener != null) {
                getResultListener.onError(str, str2, r9);
            }
        }

        public void onSuccess(final Code code, Void r6) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1602304479")) {
                iSurgeon.surgeon$dispatch("1602304479", new Object[]{this, code, r6});
            } else {
                NodeDataProvider.this.mScheduler.run(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.6.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    public void execute() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1255902977")) {
                            iSurgeon2.surgeon$dispatch("-1255902977", new Object[]{this});
                            return;
                        }
                        ListData listData = new ListData();
                        listData.setCursor(-1L);
                        listData.setFetchType(FetchType.FetchTypeNew);
                        listData.setPageSize(Env.pageSize());
                        listData.setPagingMode(NodeDataProvider.this.mPagingMode);
                        listData.setOnlyStared(true);
                        listData.setExtData(AnonymousClass6.this.val$starTag);
                        ((TreeEngine) Module.getInstance().get(TreeEngine.class, NodeDataProvider.this.mIdentifier)).execute(Task.obtain(3, code, listData), NodeDataProvider.this.new starSessionDataProcessor(new GetResultCacheListener<List<Code>, Void>() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.6.1.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            public void onCache(List<Code> list, Void r7) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1466381174")) {
                                    iSurgeon3.surgeon$dispatch("1466381174", new Object[]{this, list, r7});
                                    return;
                                }
                                GetResultCacheListener getResultCacheListener = AnonymousClass6.this.val$listener;
                                if (getResultCacheListener == null || !(getResultCacheListener instanceof GetResultCacheListener)) {
                                    return;
                                }
                                getResultCacheListener.onCache((Object) null, r7);
                            }

                            public void onError(String str, String str2, Void r9) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "558848339")) {
                                    iSurgeon3.surgeon$dispatch("558848339", new Object[]{this, str, str2, r9});
                                    return;
                                }
                                MessageLog.e(NodeDataProvider.TAG, new Object[]{str, str2});
                                NodeDataProvider.this.mLoadingDataFlag = false;
                                GetResultListener getResultListener = AnonymousClass6.this.val$listener;
                                if (getResultListener != null) {
                                    getResultListener.onError(str, str2, r9);
                                }
                            }

                            public void onSuccess(List<Code> list, Void r7) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-1558950763")) {
                                    iSurgeon3.surgeon$dispatch("-1558950763", new Object[]{this, list, r7});
                                    return;
                                }
                                NodeDataProvider.this.mLoadingDataFlag = false;
                                GetResultListener getResultListener = AnonymousClass6.this.val$listener;
                                if (getResultListener != null) {
                                    getResultListener.onSuccess((Object) null, (Object) null);
                                }
                            }
                        }, true), CallContext.obtain(NodeDataProvider.this.mIdentifier));
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: com.taobao.message.platform.dataprovider.NodeDataProvider$7, reason: invalid class name */
    public class AnonymousClass7 implements GetResultListener<Code, Void> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        final /* synthetic */ boolean val$isMessage;
        final /* synthetic */ GetResultListener val$listener;
        final /* synthetic */ String val$locateMessageid;

        public AnonymousClass7(boolean z, String str, GetResultListener getResultListener) {
            this.val$isMessage = z;
            this.val$locateMessageid = str;
            this.val$listener = getResultListener;
        }

        public void onError(String str, String str2, Void r7) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1045880838")) {
                iSurgeon.surgeon$dispatch("-1045880838", new Object[]{this, str, str2, r7});
                return;
            }
            GetResultListener getResultListener = this.val$listener;
            if (getResultListener != null) {
                getResultListener.onError(str, str2, r7);
            }
            String str3 = this.val$isMessage ? "constant_pull_message" : "chain_constant_conversation_loadmore";
            if (TextUtils.isEmpty(str2)) {
                str2 = "getNodeFail";
            }
            ImMonitorTrackUtil.trackChainSuccessOrFailRate(str3, false, str, str2, NodeDataProvider.this.loadMoreChainId);
        }

        public void onSuccess(final Code code, Void r6) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-68209090")) {
                iSurgeon.surgeon$dispatch("-68209090", new Object[]{this, code, r6});
            } else {
                NodeDataProvider.this.mScheduler.run(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.7.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    public void execute() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "251648832")) {
                            iSurgeon2.surgeon$dispatch("251648832", new Object[]{this});
                            return;
                        }
                        ListData listData = new ListData();
                        ContentNode oldData = NodeDataProvider.this.mDataManager.getOldData(new NodeChecker() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.7.1.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            @Override // com.taobao.message.platform.dataprovider.NodeChecker
                            public boolean check(ContentNode contentNode) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon3, "1639688311") ? ((Boolean) iSurgeon3.surgeon$dispatch("1639688311", new Object[]{this, contentNode})).booleanValue() : NodeDataProvider.this.isIndexNode(contentNode);
                            }
                        });
                        listData.setCursor(oldData != null ? oldData.getSortKey() : -1L);
                        listData.setFetchType(oldData != null ? FetchType.FetchTypeOld : FetchType.FetchTypeNew);
                        listData.setPageSize(AnonymousClass7.this.val$isMessage ? 20 : Env.pageSize());
                        listData.setPagingMode(NodeDataProvider.this.mPagingMode);
                        listData.setExtData(AnonymousClass7.this.val$locateMessageid);
                        MessageLog.d(NodeDataProvider.TAG, "begin loadMore, code = " + code + ", cursor = " + listData.getCursor() + ", pagingMode = " + NodeDataProvider.this.mPagingMode);
                        TaskObserver processor = NodeDataProvider.this.getProcessor(new GetFinalResultCacheListener<List<Code>, Void>() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.7.1.2
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            public void onCache(List<Code> list, Void r7) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-242118664")) {
                                    iSurgeon3.surgeon$dispatch("-242118664", new Object[]{this, list, r7});
                                    return;
                                }
                                MessageLog.d(NodeDataProvider.TAG, "loadMore onCache, code = " + code + ", size = " + NodeDataProvider.this.mDataManager.getDataCount());
                                GetResultCacheListener getResultCacheListener = AnonymousClass7.this.val$listener;
                                if (getResultCacheListener != null && (getResultCacheListener instanceof GetResultCacheListener)) {
                                    getResultCacheListener.onCache(list, r7);
                                }
                                if (list == null || list.isEmpty()) {
                                    return;
                                }
                                AnonymousClass7 anonymousClass7 = AnonymousClass7.this;
                                if (anonymousClass7.val$isMessage) {
                                    NodeDataProvider.this.messageListEmpty = false;
                                }
                            }

                            public void onError(String str, String str2, Void r7) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1616928981")) {
                                    iSurgeon3.surgeon$dispatch("1616928981", new Object[]{this, str, str2, r7});
                                    return;
                                }
                                if (!TextUtils.isEmpty(AnonymousClass7.this.val$locateMessageid)) {
                                    NodeDataProvider.this.sendEvent(PlatformEventConstants.MESSAGE_SEARCH_LOADING_DIALOG_EVENT_NAME, 0);
                                }
                                MessageLog.e(NodeDataProvider.TAG, "loadMore onError, code = " + code + ",errCode = " + str + ", errorMsg = " + str2 + ", size = " + NodeDataProvider.this.mDataManager.getDataCount());
                                NodeDataProvider.this.mLoadingDataFlag = false;
                                GetResultListener getResultListener = AnonymousClass7.this.val$listener;
                                if (getResultListener != null) {
                                    getResultListener.onError(str, str2, r7);
                                }
                                AnonymousClass7 anonymousClass7 = AnonymousClass7.this;
                                ImMonitorTrackUtil.trackChainSuccessOrFailRate(anonymousClass7.val$isMessage ? "constant_pull_message" : "chain_constant_conversation_loadmore", false, str, str2, NodeDataProvider.this.loadMoreChainId);
                                AnonymousClass7 anonymousClass8 = AnonymousClass7.this;
                                if (anonymousClass8.val$isMessage && NodeDataProvider.this.messageListEmpty) {
                                    MsgMonitor.commitCount("im", "im_majorchain_messagelist_empty", m.c("errorCode: ", str, "errorMsg: ", str2), 1.0d);
                                }
                            }

                            public void onFinalSuccess(List<Code> list, Void r7) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-1862792973")) {
                                    iSurgeon3.surgeon$dispatch("-1862792973", new Object[]{this, list, r7});
                                } else {
                                    AnonymousClass7 anonymousClass7 = AnonymousClass7.this;
                                    ImMonitorTrackUtil.trackChainCostTime(anonymousClass7.val$isMessage ? "constant_pull_message" : "chain_constant_conversation_loadmore", NodeDataProvider.this.loadMoreChainId);
                                }
                            }

                            public void onSuccess(List<Code> list, Void r7) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1545179287")) {
                                    iSurgeon3.surgeon$dispatch("1545179287", new Object[]{this, list, r7});
                                    return;
                                }
                                NodeDataProvider.this.mFirstFlag = false;
                                NodeDataProvider.this.mLoadingDataFlag = false;
                                GetResultListener getResultListener = AnonymousClass7.this.val$listener;
                                if (getResultListener != null) {
                                    getResultListener.onSuccess(list, r7);
                                }
                                if (!TextUtils.isEmpty(AnonymousClass7.this.val$locateMessageid) && list != null && !list.isEmpty()) {
                                    for (int i = 0; i < list.size(); i++) {
                                        if (list.get(i).getId().contains(AnonymousClass7.this.val$locateMessageid)) {
                                            MessageLog.d(NodeDataProvider.TAG, "loadMore onSuccess, locateMessageid isFound,location : " + i);
                                            NodeDataProvider.this.sendEvent(PlatformEventConstants.MESSAGE_LOCATE_MESSAGE_EVENT_NAME, i);
                                            NodeDataProvider.this.sendEvent(PlatformEventConstants.MESSAGE_SEARCH_LOADING_DIALOG_EVENT_NAME, 0);
                                            break;
                                        }
                                    }
                                }
                                if (list != null && !list.isEmpty()) {
                                    AnonymousClass7 anonymousClass7 = AnonymousClass7.this;
                                    if (anonymousClass7.val$isMessage) {
                                        NodeDataProvider.this.messageListEmpty = false;
                                    }
                                }
                                AnonymousClass7 anonymousClass8 = AnonymousClass7.this;
                                if (anonymousClass8.val$isMessage && NodeDataProvider.this.messageListEmpty) {
                                    MsgMonitor.commitCount("im", "im_majorchain_messagelist_empty", "onSuccess method return empty", 1.0d);
                                }
                            }
                        });
                        TreeEngine treeEngine = (TreeEngine) Module.getInstance().get(TreeEngine.class, NodeDataProvider.this.mIdentifier);
                        Task taskObtain = Task.obtain(AnonymousClass7.this.val$isMessage ? 11 : 3, code, listData);
                        taskObtain.setTaskId(NodeDataProvider.this.loadMoreChainId);
                        treeEngine.execute(taskObtain, processor, CallContext.obtain(NodeDataProvider.this.mIdentifier));
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: com.taobao.message.platform.dataprovider.NodeDataProvider$8, reason: invalid class name */
    public class AnonymousClass8 implements GetResultListener<Code, Void> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        final /* synthetic */ ImOperationContext val$finalImOperationContext;
        final /* synthetic */ IMStage val$finalPreHandleStage;
        final /* synthetic */ boolean val$isFirstLoad;
        final /* synthetic */ boolean val$isMessage;
        final /* synthetic */ GetFinalResultCacheListener val$listener;
        final /* synthetic */ String val$locateMessageid;

        public AnonymousClass8(IMStage iMStage, boolean z, String str, boolean z2, GetFinalResultCacheListener getFinalResultCacheListener, ImOperationContext imOperationContext) {
            this.val$finalPreHandleStage = iMStage;
            this.val$isMessage = z;
            this.val$locateMessageid = str;
            this.val$isFirstLoad = z2;
            this.val$listener = getFinalResultCacheListener;
            this.val$finalImOperationContext = imOperationContext;
        }

        public void onError(String str, String str2, Void r7) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "258512891")) {
                iSurgeon.surgeon$dispatch("258512891", new Object[]{this, str, str2, r7});
                return;
            }
            IMStage iMStage = this.val$finalPreHandleStage;
            if (iMStage != null) {
                iMStage.finish(Long.valueOf(Tracer.nowMicros()), "FAIL");
            }
            GetFinalResultCacheListener getFinalResultCacheListener = this.val$listener;
            if (getFinalResultCacheListener != null) {
                getFinalResultCacheListener.onError(str, str2, r7);
            }
            String str3 = this.val$isMessage ? "constant_pull_message" : "chain_constant_conversation_loadmore";
            if (TextUtils.isEmpty(str2)) {
                str2 = "getNodeFail";
            }
            ImMonitorTrackUtil.trackChainSuccessOrFailRate(str3, false, str, str2, NodeDataProvider.this.loadMoreChainId);
        }

        public void onSuccess(final Code code, Void r6) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1738722659")) {
                iSurgeon.surgeon$dispatch("-1738722659", new Object[]{this, code, r6});
            } else {
                NodeDataProvider.this.mScheduler.run(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.8.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    public void execute() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1759200641")) {
                            iSurgeon2.surgeon$dispatch("1759200641", new Object[]{this});
                            return;
                        }
                        IMStage iMStage = AnonymousClass8.this.val$finalPreHandleStage;
                        if (iMStage != null) {
                            iMStage.finish();
                        }
                        ListData listData = new ListData();
                        ContentNode oldData = NodeDataProvider.this.mDataManager.getOldData(new NodeChecker() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.8.1.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            @Override // com.taobao.message.platform.dataprovider.NodeChecker
                            public boolean check(ContentNode contentNode) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon3, "1430990008") ? ((Boolean) iSurgeon3.surgeon$dispatch("1430990008", new Object[]{this, contentNode})).booleanValue() : NodeDataProvider.this.isIndexNode(contentNode);
                            }
                        });
                        long sortKey = oldData != null ? oldData.getSortKey() : -1L;
                        long cursorTime = NodeDataProvider.this.mLodeMoreDesc != null ? NodeDataProvider.this.mLodeMoreDesc.getCursorTime() : -1L;
                        if (cursorTime <= 0 || sortKey <= 0 || cursorTime >= sortKey) {
                            listData.setCursor(sortKey);
                        } else {
                            listData.setCursor(cursorTime);
                        }
                        listData.setFirstPage(NodeDataProvider.this.mLodeMoreDesc == null);
                        listData.setFetchType(oldData != null ? FetchType.FetchTypeOld : FetchType.FetchTypeNew);
                        listData.setPageSize(AnonymousClass8.this.val$isMessage ? 20 : Env.pageSize());
                        listData.setPagingMode(NodeDataProvider.this.mPagingMode);
                        listData.setExtData(AnonymousClass8.this.val$locateMessageid);
                        listData.setFirstLoad(AnonymousClass8.this.val$isFirstLoad);
                        MessageLog.d(NodeDataProvider.TAG, "begin loadMore, code = " + code + ", cursor = " + listData.getCursor() + ", pagingMode = " + NodeDataProvider.this.mPagingMode + ", desc = " + NodeDataProvider.this.mLodeMoreDesc);
                        TaskObserver processorV2 = NodeDataProvider.this.getProcessorV2(new GetFinalResultCacheListener2<List<MessageWrapper>, Void>() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.8.1.2
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            public void onCache(List<MessageWrapper> list, Void r7) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-249878023")) {
                                    iSurgeon3.surgeon$dispatch("-249878023", new Object[]{this, list, r7});
                                    return;
                                }
                                MessageLog.d(NodeDataProvider.TAG, "loadMore onCache, code = " + code + ", size = " + NodeDataProvider.this.mDataManager.getDataCount());
                                GetFinalResultCacheListener getFinalResultCacheListener = AnonymousClass8.this.val$listener;
                                if (getFinalResultCacheListener != null) {
                                    getFinalResultCacheListener.onCache(list, r7);
                                }
                                if (list == null || list.isEmpty()) {
                                    return;
                                }
                                AnonymousClass8 anonymousClass8 = AnonymousClass8.this;
                                if (anonymousClass8.val$isMessage) {
                                    NodeDataProvider.this.messageListEmpty = false;
                                }
                            }

                            public void onError(String str, String str2, Void r7) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1370615894")) {
                                    iSurgeon3.surgeon$dispatch("1370615894", new Object[]{this, str, str2, r7});
                                    return;
                                }
                                if (!TextUtils.isEmpty(AnonymousClass8.this.val$locateMessageid)) {
                                    NodeDataProvider.this.sendEvent(PlatformEventConstants.MESSAGE_SEARCH_LOADING_DIALOG_EVENT_NAME, 0);
                                }
                                MessageLog.e(NodeDataProvider.TAG, "loadMore onError, code = " + code + ",errCode = " + str + ", errorMsg = " + str2 + ", size = " + NodeDataProvider.this.mDataManager.getDataCount());
                                NodeDataProvider.this.mLoadingDataFlag = false;
                                GetFinalResultCacheListener getFinalResultCacheListener = AnonymousClass8.this.val$listener;
                                if (getFinalResultCacheListener != null) {
                                    getFinalResultCacheListener.onError(str, str2, r7);
                                }
                                AnonymousClass8 anonymousClass8 = AnonymousClass8.this;
                                ImMonitorTrackUtil.trackChainSuccessOrFailRate(anonymousClass8.val$isMessage ? "constant_pull_message" : "chain_constant_conversation_loadmore", false, str, str2, NodeDataProvider.this.loadMoreChainId);
                                AnonymousClass8 anonymousClass9 = AnonymousClass8.this;
                                if (anonymousClass9.val$isMessage && NodeDataProvider.this.messageListEmpty) {
                                    MsgMonitor.commitCount("im", "im_majorchain_messagelist_empty", m.c("errorCode: ", str, "errorMsg: ", str2), 1.0d);
                                }
                            }

                            public void onFinalSuccess(List<MessageWrapper> list, Void r7) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-1842455598")) {
                                    iSurgeon3.surgeon$dispatch("-1842455598", new Object[]{this, list, r7});
                                } else {
                                    onFinalSuccess(list, r7, (DataInfo) null);
                                }
                            }

                            public void onSuccess(List<MessageWrapper> list, Void r7) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-1616597416")) {
                                    iSurgeon3.surgeon$dispatch("-1616597416", new Object[]{this, list, r7});
                                } else {
                                    onSuccess(list, r7, (DataInfo) null);
                                }
                            }

                            public void onFinalSuccess(List<MessageWrapper> list, Void r7, @Nullable DataInfo dataInfo) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1536574514")) {
                                    iSurgeon3.surgeon$dispatch("1536574514", new Object[]{this, list, r7, dataInfo});
                                    return;
                                }
                                NodeDataProvider.this.mLodeMoreDesc = dataInfo;
                                MessageLog.d(NodeDataProvider.TAG, "end loadMore " + dataInfo);
                                AnonymousClass8 anonymousClass8 = AnonymousClass8.this;
                                ImMonitorTrackUtil.trackChainCostTime(anonymousClass8.val$isMessage ? "constant_pull_message" : "chain_constant_conversation_loadmore", NodeDataProvider.this.loadMoreChainId);
                                GetFinalResultCacheListener2 getFinalResultCacheListener2 = AnonymousClass8.this.val$listener;
                                if (getFinalResultCacheListener2 instanceof GetFinalResultCacheListener2) {
                                    getFinalResultCacheListener2.onFinalSuccess(list, r7, dataInfo);
                                } else if (getFinalResultCacheListener2 != null) {
                                    getFinalResultCacheListener2.onFinalSuccess(list, r7);
                                }
                            }

                            public void onSuccess(List<MessageWrapper> list, Void r7, @Nullable DataInfo dataInfo) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1233200620")) {
                                    iSurgeon3.surgeon$dispatch("1233200620", new Object[]{this, list, r7, dataInfo});
                                    return;
                                }
                                NodeDataProvider.this.mFirstFlag = false;
                                NodeDataProvider.this.mLoadingDataFlag = false;
                                GetFinalResultCacheListener2 getFinalResultCacheListener2 = AnonymousClass8.this.val$listener;
                                if (getFinalResultCacheListener2 instanceof GetFinalResultCacheListener2) {
                                    getFinalResultCacheListener2.onSuccess(list, r7, dataInfo);
                                } else if (getFinalResultCacheListener2 != null) {
                                    getFinalResultCacheListener2.onSuccess(list, r7);
                                }
                                if (!TextUtils.isEmpty(AnonymousClass8.this.val$locateMessageid) && list != null && !list.isEmpty()) {
                                    for (int i = 0; i < list.size(); i++) {
                                        if (list.get(i).getNodeCode().getId().contains(AnonymousClass8.this.val$locateMessageid)) {
                                            MessageLog.d(NodeDataProvider.TAG, "loadMore onSuccess, locateMessageid isFound,location : " + i);
                                            NodeDataProvider.this.sendEvent(PlatformEventConstants.MESSAGE_LOCATE_MESSAGE_EVENT_NAME, i);
                                            NodeDataProvider.this.sendEvent(PlatformEventConstants.MESSAGE_SEARCH_LOADING_DIALOG_EVENT_NAME, 0);
                                            break;
                                        }
                                    }
                                }
                                if (list != null && !list.isEmpty()) {
                                    AnonymousClass8 anonymousClass8 = AnonymousClass8.this;
                                    if (anonymousClass8.val$isMessage) {
                                        NodeDataProvider.this.messageListEmpty = false;
                                    }
                                }
                                AnonymousClass8 anonymousClass9 = AnonymousClass8.this;
                                if (anonymousClass9.val$isMessage && NodeDataProvider.this.messageListEmpty) {
                                    MsgMonitor.commitCount("im", "im_majorchain_messagelist_empty", "onSuccess method return empty", 1.0d);
                                }
                            }
                        });
                        TreeEngine treeEngine = (TreeEngine) Module.getInstance().get(TreeEngine.class, NodeDataProvider.this.mIdentifier);
                        Task taskObtain = Task.obtain(AnonymousClass8.this.val$isMessage ? 11 : 3, code, listData);
                        taskObtain.setTaskId(NodeDataProvider.this.loadMoreChainId);
                        treeEngine.execute(taskObtain, processorV2, CallContext.obtain(NodeDataProvider.this.mIdentifier).setTraceId(AnonymousClass8.this.val$finalImOperationContext.getTraceID()));
                    }
                });
            }
        }
    }

    public abstract class BaseDataProcessor implements TaskObserver<List<ContentNode>> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        protected GetResultListener<List<Code>, Void> listener;
        protected List<Code> mergeAccountResult;
        protected List<Code> result;

        public BaseDataProcessor(GetResultListener<List<Code>, Void> getResultListener) {
            this.listener = getResultListener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void callSuccess() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1752971587")) {
                iSurgeon.surgeon$dispatch("1752971587", new Object[]{this});
            } else if (this.listener != null) {
                MessageLog.d(NodeDataProvider.TAG, "BaseDataProcessor call onData  ");
                this.listener.onSuccess(this.result, (Object) null);
            }
        }

        private List<Code> processData(List<ContentNode> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-974691961")) {
                return (List) iSurgeon.surgeon$dispatch("-974691961", new Object[]{this, list});
            }
            if (list == null || list.isEmpty()) {
                return new ArrayList();
            }
            NodeDataProvider.this.addData(list, FetchType.FetchTypeOld);
            ArrayList arrayList = new ArrayList();
            NodeDataProvider.this.mDataManager.sortData(list);
            Iterator<ContentNode> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getNodeCode());
            }
            return arrayList;
        }

        private List<Code> processMergeAccountData(List<ContentNode> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2142184772")) {
                return (List) iSurgeon.surgeon$dispatch("-2142184772", new Object[]{this, list});
            }
            if (NodeDataProvider.this.mMergeAccountDataManager == null || list == null || list.isEmpty()) {
                return new ArrayList();
            }
            NodeDataProvider.this.addMergeAccountData(list, FetchType.FetchTypeOld);
            ArrayList arrayList = new ArrayList();
            NodeDataProvider.this.mMergeAccountDataManager.sortData(list);
            Iterator<ContentNode> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getNodeCode());
            }
            return arrayList;
        }

        public void handleFinalSuccess() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2107496371")) {
                iSurgeon.surgeon$dispatch("-2107496371", new Object[]{this});
                return;
            }
            GetFinalResultCacheListener getFinalResultCacheListener = this.listener;
            if (getFinalResultCacheListener instanceof GetFinalResultCacheListener) {
                getFinalResultCacheListener.onFinalSuccess(this.result, (Object) null);
            }
        }

        @Override // com.taobao.message.msgboxtree.engine.TaskObserver
        public void onCompleted() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1301901188")) {
                iSurgeon.surgeon$dispatch("-1301901188", new Object[]{this});
            } else {
                MessageLog.d(NodeDataProvider.TAG, "BaseDataProcessor completed");
                NodeDataProvider.this.mDataManager.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.BaseDataProcessor.2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                    public void notifyDataSetChanged() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1927756751")) {
                            iSurgeon2.surgeon$dispatch("1927756751", new Object[]{this});
                        } else if (BaseDataProcessor.this.listener != null) {
                            MessageLog.d(NodeDataProvider.TAG, "BaseDataProcessor call onCompleted ");
                            BaseDataProcessor baseDataProcessor = BaseDataProcessor.this;
                            baseDataProcessor.listener.onSuccess(baseDataProcessor.result, (Object) null);
                            BaseDataProcessor.this.handleFinalSuccess();
                        }
                    }
                });
            }
        }

        @Override // com.taobao.message.msgboxtree.engine.TaskObserver
        public void onError(final String str, final String str2, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1523229519")) {
                iSurgeon.surgeon$dispatch("1523229519", new Object[]{this, str, str2, obj});
                return;
            }
            MessageLog.e(NodeDataProvider.TAG, "BaseDataProcessor errorCode: " + str + " errorMsg: " + str2);
            NodeDataProvider.this.mDataManager.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.BaseDataProcessor.3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                public void notifyDataSetChanged() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1958776558")) {
                        iSurgeon2.surgeon$dispatch("1958776558", new Object[]{this});
                        return;
                    }
                    GetResultListener<List<Code>, Void> getResultListener = BaseDataProcessor.this.listener;
                    if (getResultListener != null) {
                        getResultListener.onError(str, str2, (Object) null);
                    }
                }
            });
        }

        public void onProcessData() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1444065074")) {
                iSurgeon.surgeon$dispatch("-1444065074", new Object[]{this});
            }
        }

        public List<Code> processLoadMoreLocal(List<ContentNode> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1810839499")) {
                return (List) iSurgeon.surgeon$dispatch("-1810839499", new Object[]{this, list});
            }
            NodeDataProvider.this.testLog("BaseDataProcessor.processLoadMoreLocal", list);
            return processData(list);
        }

        public List<Code> processLoadMoreRemote(List<ContentNode> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1913805154")) {
                return (List) iSurgeon.surgeon$dispatch("-1913805154", new Object[]{this, list});
            }
            NodeDataProvider.this.testLog("BaseDataProcessor.processLoadMoreRemote", list);
            return processData(list);
        }

        public List<Code> processMergeAccountLoadMoreLocal(List<ContentNode> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-915154272")) {
                return (List) iSurgeon.surgeon$dispatch("-915154272", new Object[]{this, list});
            }
            NodeDataProvider.this.testLog("BaseDataProcessor.processMergeAccountLoadMoreLocal", list);
            return processMergeAccountData(list);
        }

        public List<Code> processMergeAccountLoadMoreRemote(List<ContentNode> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "82633107")) {
                return (List) iSurgeon.surgeon$dispatch("82633107", new Object[]{this, list});
            }
            NodeDataProvider.this.testLog("BaseDataProcessor.processMergeAccountLoadMoreRemote", list);
            return processMergeAccountData(list);
        }

        @Override // com.taobao.message.msgboxtree.engine.TaskObserver
        public void onData(final List<ContentNode> list, final DataInfo dataInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1973393658")) {
                iSurgeon.surgeon$dispatch("1973393658", new Object[]{this, list, dataInfo});
            } else {
                NodeDataProvider.this.mScheduler.run(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.BaseDataProcessor.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    public void execute() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-116277856")) {
                            iSurgeon2.surgeon$dispatch("-116277856", new Object[]{this});
                            return;
                        }
                        MessageLog.d(NodeDataProvider.TAG, "BaseDataProcessor dataSize: " + list.size() + "desc: " + dataInfo.getSource());
                        BaseDataProcessor.this.onProcessData();
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        for (ContentNode contentNode : list) {
                            if (NodeDataProvider.this.mFilter == null || NodeDataProvider.this.mFilter.check(contentNode)) {
                                if (NodeDataProvider.this.isMergeAccountSession(contentNode)) {
                                    arrayList2.add(contentNode);
                                } else {
                                    arrayList.add(contentNode);
                                }
                            }
                        }
                        if (dataInfo.getSource() == 0) {
                            BaseDataProcessor baseDataProcessor = BaseDataProcessor.this;
                            baseDataProcessor.result = baseDataProcessor.processLoadMoreLocal(arrayList);
                            BaseDataProcessor baseDataProcessor2 = BaseDataProcessor.this;
                            baseDataProcessor2.mergeAccountResult = baseDataProcessor2.processMergeAccountLoadMoreLocal(arrayList2);
                        } else if (dataInfo.getSource() == 1) {
                            BaseDataProcessor baseDataProcessor3 = BaseDataProcessor.this;
                            baseDataProcessor3.result = baseDataProcessor3.processLoadMoreRemote(arrayList);
                            BaseDataProcessor baseDataProcessor4 = BaseDataProcessor.this;
                            baseDataProcessor4.mergeAccountResult = baseDataProcessor4.processMergeAccountLoadMoreRemote(arrayList2);
                        } else if (dataInfo.getSource() == 2) {
                            NodeDataProvider nodeDataProvider = NodeDataProvider.this;
                            FetchType fetchType = FetchType.FetchTypeOld;
                            nodeDataProvider.addData(arrayList, fetchType);
                            NodeDataProvider.this.addMergeAccountData(arrayList2, fetchType);
                        }
                        final AtomicInteger atomicInteger = new AtomicInteger(NodeDataProvider.this.mMergeAccountDataManager != null ? 2 : 1);
                        NodeDataProvider.this.mDataManager.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.BaseDataProcessor.1.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                            public void notifyDataSetChanged() {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1709091971")) {
                                    iSurgeon3.surgeon$dispatch("1709091971", new Object[]{this});
                                    return;
                                }
                                if (dataInfo.getSource() == 0) {
                                    BaseDataProcessor baseDataProcessor5 = BaseDataProcessor.this;
                                    GetResultCacheListener getResultCacheListener = baseDataProcessor5.listener;
                                    if (getResultCacheListener instanceof GetResultCacheListener) {
                                        getResultCacheListener.onCache(baseDataProcessor5.result, (Object) null);
                                    }
                                }
                                if (atomicInteger.decrementAndGet() == 0) {
                                    BaseDataProcessor.this.callSuccess();
                                }
                            }
                        });
                        if (NodeDataProvider.this.mMergeAccountDataManager != null) {
                            NodeDataProvider.this.mMergeAccountDataManager.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.BaseDataProcessor.1.2
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                                public void notifyDataSetChanged() {
                                    ISurgeon iSurgeon3 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon3, "1740111778")) {
                                        iSurgeon3.surgeon$dispatch("1740111778", new Object[]{this});
                                        return;
                                    }
                                    if (dataInfo.getSource() == 0) {
                                        BaseDataProcessor baseDataProcessor5 = BaseDataProcessor.this;
                                        GetResultCacheListener getResultCacheListener = baseDataProcessor5.listener;
                                        if (getResultCacheListener instanceof GetResultCacheListener) {
                                            getResultCacheListener.onCache(baseDataProcessor5.mergeAccountResult, (Object) null);
                                        }
                                    }
                                    if (atomicInteger.decrementAndGet() == 0) {
                                        BaseDataProcessor.this.callSuccess();
                                    }
                                }
                            });
                        }
                    }
                });
            }
        }
    }

    public abstract class BaseDataProcessorV2 implements TaskObserver<List<ContentNode>> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        protected DataInfo desc;
        protected GetFinalResultCacheListener<List<MessageWrapper>, Void> listener;
        protected List<MessageWrapper> result;

        public BaseDataProcessorV2(GetFinalResultCacheListener<List<MessageWrapper>, Void> getFinalResultCacheListener) {
            this.listener = getFinalResultCacheListener;
        }

        private List<MessageWrapper> processData(List<ContentNode> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "980792299")) {
                return (List) iSurgeon.surgeon$dispatch("980792299", new Object[]{this, list});
            }
            NodeDataProvider.this.addData(list, FetchType.FetchTypeOld);
            NodeDataProvider.this.mDataManager.sortData(list);
            return convertFromNodeList(list);
        }

        public List<MessageWrapper> convertFromNodeList(List<ContentNode> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "716785679")) {
                return (List) iSurgeon.surgeon$dispatch("716785679", new Object[]{this, list});
            }
            ArrayList arrayList = new ArrayList();
            CallContext callContextObtain = CallContext.obtain(NodeDataProvider.this.mIdentifier);
            if (list != null && !list.isEmpty()) {
                Iterator<ContentNode> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(MessageWrapperConverter.convert(it.next(), callContextObtain));
                }
            }
            return arrayList;
        }

        public void handleFinalSuccess() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1620285775")) {
                iSurgeon.surgeon$dispatch("-1620285775", new Object[]{this});
                return;
            }
            GetFinalResultCacheListener2 getFinalResultCacheListener2 = this.listener;
            if (getFinalResultCacheListener2 instanceof GetFinalResultCacheListener2) {
                getFinalResultCacheListener2.onFinalSuccess(this.result, (Object) null, this.desc);
            } else if (getFinalResultCacheListener2 != null) {
                getFinalResultCacheListener2.onFinalSuccess(this.result, (Object) null);
            }
        }

        @Override // com.taobao.message.msgboxtree.engine.TaskObserver
        public void onCompleted() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1540228456")) {
                iSurgeon.surgeon$dispatch("-1540228456", new Object[]{this});
            } else {
                MessageLog.e(NodeDataProvider.TAG, "BaseDataProcessorV2 onCompleted, before switch thread:");
                runSeqTask(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.BaseDataProcessorV2.2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    public void execute() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "573310269")) {
                            iSurgeon2.surgeon$dispatch("573310269", new Object[]{this});
                        } else {
                            MessageLog.d(NodeDataProvider.TAG, "BaseDataProcessorV2 completed");
                            NodeDataProvider.this.mDataManager.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.BaseDataProcessorV2.2.1
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                                public void notifyDataSetChanged() {
                                    ISurgeon iSurgeon3 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon3, "1887606598")) {
                                        iSurgeon3.surgeon$dispatch("1887606598", new Object[]{this});
                                        return;
                                    }
                                    GetFinalResultCacheListener<List<MessageWrapper>, Void> getFinalResultCacheListener = BaseDataProcessorV2.this.listener;
                                    if (getFinalResultCacheListener != null) {
                                        if (getFinalResultCacheListener instanceof GetFinalResultCacheListener2) {
                                            MessageLog.d(NodeDataProvider.TAG, "BaseDataProcessorV2 Listener2 call onCompleted ");
                                            BaseDataProcessorV2 baseDataProcessorV2 = BaseDataProcessorV2.this;
                                            baseDataProcessorV2.listener.onSuccess(baseDataProcessorV2.result, (Object) null, baseDataProcessorV2.desc);
                                        } else {
                                            MessageLog.d(NodeDataProvider.TAG, "BaseDataProcessorV2 call onCompleted ");
                                            BaseDataProcessorV2 baseDataProcessorV3 = BaseDataProcessorV2.this;
                                            baseDataProcessorV3.listener.onSuccess(baseDataProcessorV3.result, (Object) null);
                                        }
                                        BaseDataProcessorV2.this.handleFinalSuccess();
                                    }
                                }
                            });
                        }
                    }
                });
            }
        }

        @Override // com.taobao.message.msgboxtree.engine.TaskObserver
        public void onError(final String str, final String str2, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1587622293")) {
                iSurgeon.surgeon$dispatch("-1587622293", new Object[]{this, str, str2, obj});
                return;
            }
            MessageLog.e(NodeDataProvider.TAG, "BaseDataProcessorV2 onError, before switch thread, errorCode: " + str + " errorMsg: " + str2);
            runSeqTask(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.BaseDataProcessorV2.3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "279907262")) {
                        iSurgeon2.surgeon$dispatch("279907262", new Object[]{this});
                    } else {
                        NodeDataProvider.this.mDataManager.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.BaseDataProcessorV2.3.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                            public void notifyDataSetChanged() {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1632870053")) {
                                    iSurgeon3.surgeon$dispatch("1632870053", new Object[]{this});
                                    return;
                                }
                                MessageLog.e(NodeDataProvider.TAG, "BaseDataProcessorV2 onError, errorCode: " + str + " errorMsg: " + str2);
                                AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                GetFinalResultCacheListener<List<MessageWrapper>, Void> getFinalResultCacheListener = BaseDataProcessorV2.this.listener;
                                if (getFinalResultCacheListener != null) {
                                    getFinalResultCacheListener.onError(str, str2, (Object) null);
                                }
                            }
                        });
                    }
                }
            });
        }

        public void onProcessData() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1451664362")) {
                iSurgeon.surgeon$dispatch("1451664362", new Object[]{this});
            }
        }

        public List<MessageWrapper> processLoadMoreLocal(List<ContentNode> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1378805329")) {
                return (List) iSurgeon.surgeon$dispatch("1378805329", new Object[]{this, list});
            }
            NodeDataProvider.this.testLog("BaseDataProcessorV2.processLoadMoreLocal", list);
            return processData(list);
        }

        public List<MessageWrapper> processLoadMoreRemote(List<ContentNode> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1819063294")) {
                return (List) iSurgeon.surgeon$dispatch("-1819063294", new Object[]{this, list});
            }
            NodeDataProvider.this.testLog("BaseDataProcessorV2.processLoadMoreRemote", list);
            return processData(list);
        }

        public final void runSeqTask(BaseMsgRunnable baseMsgRunnable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1363207587")) {
                iSurgeon.surgeon$dispatch("1363207587", new Object[]{this, baseMsgRunnable});
            } else {
                NodeDataProvider.this.mScheduler.run(baseMsgRunnable);
            }
        }

        @Override // com.taobao.message.msgboxtree.engine.TaskObserver
        public void onData(final List<ContentNode> list, final DataInfo dataInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1138024938")) {
                iSurgeon.surgeon$dispatch("-1138024938", new Object[]{this, list, dataInfo});
                return;
            }
            MessageLog.d(NodeDataProvider.TAG, "BaseDataProcessorV2 onData before switch thread,  dataSize: " + list.size() + "desc: " + dataInfo.getSource());
            runSeqTask(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.BaseDataProcessorV2.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "866713276")) {
                        iSurgeon2.surgeon$dispatch("866713276", new Object[]{this});
                        return;
                    }
                    MessageLog.d(NodeDataProvider.TAG, "BaseDataProcessorV2 dataSize: " + list.size() + "desc: " + dataInfo.getSource());
                    BaseDataProcessorV2.this.onProcessData();
                    ArrayList arrayList = new ArrayList();
                    for (ContentNode contentNode : list) {
                        if (NodeDataProvider.this.mFilter == null || NodeDataProvider.this.mFilter.check(contentNode)) {
                            arrayList.add(contentNode);
                        }
                    }
                    BaseDataProcessorV2 baseDataProcessorV2 = BaseDataProcessorV2.this;
                    DataInfo dataInfo2 = dataInfo;
                    baseDataProcessorV2.desc = dataInfo2;
                    if (dataInfo2.getSource() == 0) {
                        BaseDataProcessorV2 baseDataProcessorV3 = BaseDataProcessorV2.this;
                        baseDataProcessorV3.result = baseDataProcessorV3.processLoadMoreLocal(arrayList);
                    } else if (dataInfo.getSource() == 1) {
                        BaseDataProcessorV2 baseDataProcessorV4 = BaseDataProcessorV2.this;
                        baseDataProcessorV4.result = baseDataProcessorV4.processLoadMoreRemote(arrayList);
                    } else if (dataInfo.getSource() == 2) {
                        NodeDataProvider.this.addData(arrayList, FetchType.FetchTypeOld);
                    }
                    NodeDataProvider.this.mDataManager.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.BaseDataProcessorV2.1.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                        public void notifyDataSetChanged() {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "2142343143")) {
                                iSurgeon3.surgeon$dispatch("2142343143", new Object[]{this});
                                return;
                            }
                            if (dataInfo.getSource() == 0) {
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                if (list != null) {
                                    BaseDataProcessorV2 baseDataProcessorV5 = BaseDataProcessorV2.this;
                                    baseDataProcessorV5.listener.onCache(baseDataProcessorV5.result, (Object) null);
                                }
                            }
                            GetFinalResultCacheListener<List<MessageWrapper>, Void> getFinalResultCacheListener = BaseDataProcessorV2.this.listener;
                            if (getFinalResultCacheListener instanceof GetFinalResultCacheListener2) {
                                MessageLog.d(NodeDataProvider.TAG, "BaseDataProcessorV2 Listener2 call onData  ");
                                AnonymousClass1 anonymousClass2 = AnonymousClass1.this;
                                BaseDataProcessorV2 baseDataProcessorV6 = BaseDataProcessorV2.this;
                                baseDataProcessorV6.listener.onSuccess(baseDataProcessorV6.result, (Object) null, dataInfo);
                                return;
                            }
                            if (getFinalResultCacheListener != null) {
                                MessageLog.d(NodeDataProvider.TAG, "BaseDataProcessorV2 call onData  ");
                                BaseDataProcessorV2 baseDataProcessorV7 = BaseDataProcessorV2.this;
                                baseDataProcessorV7.listener.onSuccess(baseDataProcessorV7.result, (Object) null);
                            }
                        }
                    });
                }
            });
        }
    }

    public class BuyerRefreshDataProcessor extends LocalPriorityDataProcessor {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        protected volatile boolean isFirstLoading;

        public BuyerRefreshDataProcessor(GetResultListener<List<Code>, Void> getResultListener) {
            super(getResultListener);
            this.isFirstLoading = true;
        }

        @Override // com.taobao.message.platform.dataprovider.NodeDataProvider.BaseDataProcessor, com.taobao.message.msgboxtree.engine.TaskObserver
        public void onCompleted() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-920300027")) {
                iSurgeon.surgeon$dispatch("-920300027", new Object[]{this});
                return;
            }
            MessageLog.d(NodeDataProvider.TAG, "BuyerRefreshDataProcessor onCompleted: ");
            final AtomicInteger atomicInteger = new AtomicInteger(NodeDataProvider.this.mMergeAccountDataManager != null ? 2 : 1);
            NodeDataProvider.this.mScheduler.run(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.BuyerRefreshDataProcessor.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "287922154")) {
                        iSurgeon2.surgeon$dispatch("287922154", new Object[]{this});
                        return;
                    }
                    NodeDataProvider.this.mDataManager.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.BuyerRefreshDataProcessor.2.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                        public void notifyDataSetChanged() {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "814347513")) {
                                iSurgeon3.surgeon$dispatch("814347513", new Object[]{this});
                                return;
                            }
                            if (atomicInteger.decrementAndGet() != 0 || BuyerRefreshDataProcessor.this.listener == null) {
                                return;
                            }
                            MessageLog.d(NodeDataProvider.TAG, "BuyerRefreshDataProcessor call onCompleted  ");
                            BuyerRefreshDataProcessor buyerRefreshDataProcessor = BuyerRefreshDataProcessor.this;
                            buyerRefreshDataProcessor.listener.onSuccess(buyerRefreshDataProcessor.result, (Object) null);
                            BuyerRefreshDataProcessor.this.handleFinalSuccess();
                        }
                    });
                    if (NodeDataProvider.this.mMergeAccountDataManager != null) {
                        NodeDataProvider.this.mDataManager.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.BuyerRefreshDataProcessor.2.2
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                            public void notifyDataSetChanged() {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "845367320")) {
                                    iSurgeon3.surgeon$dispatch("845367320", new Object[]{this});
                                    return;
                                }
                                if (atomicInteger.decrementAndGet() != 0 || BuyerRefreshDataProcessor.this.listener == null) {
                                    return;
                                }
                                MessageLog.d(NodeDataProvider.TAG, "BuyerRefreshDataProcessor call onCompleted  ");
                                BuyerRefreshDataProcessor buyerRefreshDataProcessor = BuyerRefreshDataProcessor.this;
                                buyerRefreshDataProcessor.listener.onSuccess(buyerRefreshDataProcessor.result, (Object) null);
                                BuyerRefreshDataProcessor.this.handleFinalSuccess();
                            }
                        });
                    }
                }
            });
        }

        @Override // com.taobao.message.platform.dataprovider.NodeDataProvider.BaseDataProcessor
        public void onProcessData() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "202430487")) {
                iSurgeon.surgeon$dispatch("202430487", new Object[]{this});
                return;
            }
            if (this.isFirstLoading) {
                NodeDataProvider.this.mDataManager.clearData();
                if (NodeDataProvider.this.mMergeAccountDataManager != null) {
                    NodeDataProvider.this.mMergeAccountDataManager.clearData();
                }
            }
            this.isFirstLoading = false;
            super.onProcessData();
        }

        @Override // com.taobao.message.platform.dataprovider.NodeDataProvider.BaseDataProcessor, com.taobao.message.msgboxtree.engine.TaskObserver
        public void onData(final List<ContentNode> list, final DataInfo dataInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1227983811")) {
                iSurgeon.surgeon$dispatch("1227983811", new Object[]{this, list, dataInfo});
            } else {
                NodeDataProvider.this.mScheduler.run(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.BuyerRefreshDataProcessor.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    public void execute() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "581325161")) {
                            iSurgeon2.surgeon$dispatch("581325161", new Object[]{this});
                            return;
                        }
                        MessageLog.d(NodeDataProvider.TAG, "BuyerRefreshDataProcessor onData： nodeList: " + list.size() + "desc: " + dataInfo.getSource());
                        BuyerRefreshDataProcessor.this.onProcessData();
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        for (ContentNode contentNode : list) {
                            if (NodeDataProvider.this.isMergeAccountSession(contentNode)) {
                                arrayList2.add(contentNode);
                            } else {
                                arrayList.add(contentNode);
                            }
                        }
                        if (dataInfo.getSource() == 0) {
                            BuyerRefreshDataProcessor buyerRefreshDataProcessor = BuyerRefreshDataProcessor.this;
                            buyerRefreshDataProcessor.result = buyerRefreshDataProcessor.processLoadMoreLocal(arrayList);
                            BuyerRefreshDataProcessor buyerRefreshDataProcessor2 = BuyerRefreshDataProcessor.this;
                            buyerRefreshDataProcessor2.mergeAccountResult = buyerRefreshDataProcessor2.processMergeAccountLoadMoreLocal(arrayList2);
                        } else if (dataInfo.getSource() == 1) {
                            BuyerRefreshDataProcessor buyerRefreshDataProcessor3 = BuyerRefreshDataProcessor.this;
                            buyerRefreshDataProcessor3.result = buyerRefreshDataProcessor3.processLoadMoreRemote(arrayList);
                            BuyerRefreshDataProcessor buyerRefreshDataProcessor4 = BuyerRefreshDataProcessor.this;
                            buyerRefreshDataProcessor4.mergeAccountResult = buyerRefreshDataProcessor4.processMergeAccountLoadMoreRemote(arrayList2);
                        } else if (dataInfo.getSource() == 2) {
                            NodeDataProvider nodeDataProvider = NodeDataProvider.this;
                            FetchType fetchType = FetchType.FetchTypeOld;
                            nodeDataProvider.addData(arrayList, fetchType);
                            NodeDataProvider.this.addMergeAccountData(arrayList2, fetchType);
                        }
                        NodeDataProvider.this.mDataManager.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.BuyerRefreshDataProcessor.1.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                            public void notifyDataSetChanged() {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1069084058")) {
                                    iSurgeon3.surgeon$dispatch("1069084058", new Object[]{this});
                                    return;
                                }
                                if (dataInfo.getSource() == 0) {
                                    BuyerRefreshDataProcessor buyerRefreshDataProcessor5 = BuyerRefreshDataProcessor.this;
                                    GetResultCacheListener getResultCacheListener = buyerRefreshDataProcessor5.listener;
                                    if (getResultCacheListener instanceof GetResultCacheListener) {
                                        getResultCacheListener.onCache(buyerRefreshDataProcessor5.result, (Object) null);
                                    }
                                }
                            }
                        });
                        if (NodeDataProvider.this.mMergeAccountDataManager != null) {
                            NodeDataProvider.this.mMergeAccountDataManager.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.BuyerRefreshDataProcessor.1.2
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                                public void notifyDataSetChanged() {
                                    ISurgeon iSurgeon3 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon3, "1100103865")) {
                                        iSurgeon3.surgeon$dispatch("1100103865", new Object[]{this});
                                        return;
                                    }
                                    if (dataInfo.getSource() == 0) {
                                        BuyerRefreshDataProcessor buyerRefreshDataProcessor5 = BuyerRefreshDataProcessor.this;
                                        GetResultCacheListener getResultCacheListener = buyerRefreshDataProcessor5.listener;
                                        if (getResultCacheListener instanceof GetResultCacheListener) {
                                            getResultCacheListener.onCache(buyerRefreshDataProcessor5.mergeAccountResult, (Object) null);
                                        }
                                    }
                                }
                            });
                        }
                    }
                });
            }
        }
    }

    public class BuyerRefreshDataProcessorV2 extends LocalPriorityDataProcessorV2 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        protected volatile boolean isFirstLoading;

        public BuyerRefreshDataProcessorV2(GetFinalResultCacheListener<List<MessageWrapper>, Void> getFinalResultCacheListener) {
            super(getFinalResultCacheListener);
            this.isFirstLoading = true;
        }

        @Override // com.taobao.message.platform.dataprovider.NodeDataProvider.BaseDataProcessorV2, com.taobao.message.msgboxtree.engine.TaskObserver
        public void onCompleted() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "106267105")) {
                iSurgeon.surgeon$dispatch("106267105", new Object[]{this});
            } else {
                MessageLog.d(NodeDataProvider.TAG, "BuyerRefreshDataProcessorV2 onCompleted, before switch thread");
                runSeqTask(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.BuyerRefreshDataProcessorV2.2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    public void execute() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "954911430")) {
                            iSurgeon2.surgeon$dispatch("954911430", new Object[]{this});
                        } else {
                            NodeDataProvider.this.mDataManager.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.BuyerRefreshDataProcessorV2.2.1
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                                public void notifyDataSetChanged() {
                                    ISurgeon iSurgeon3 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon3, "1020325533")) {
                                        iSurgeon3.surgeon$dispatch("1020325533", new Object[]{this});
                                        return;
                                    }
                                    GetFinalResultCacheListener<List<MessageWrapper>, Void> getFinalResultCacheListener = BuyerRefreshDataProcessorV2.this.listener;
                                    if (getFinalResultCacheListener != null) {
                                        if (getFinalResultCacheListener instanceof GetFinalResultCacheListener2) {
                                            MessageLog.d(NodeDataProvider.TAG, "BuyerRefreshDataProcessorV2 Listener2 call onCompleted ");
                                            BuyerRefreshDataProcessorV2 buyerRefreshDataProcessorV2 = BuyerRefreshDataProcessorV2.this;
                                            buyerRefreshDataProcessorV2.listener.onSuccess(buyerRefreshDataProcessorV2.result, (Object) null, buyerRefreshDataProcessorV2.desc);
                                        } else {
                                            MessageLog.d(NodeDataProvider.TAG, "BuyerRefreshDataProcessorV2 call onCompleted  ");
                                            BuyerRefreshDataProcessorV2 buyerRefreshDataProcessorV3 = BuyerRefreshDataProcessorV2.this;
                                            buyerRefreshDataProcessorV3.listener.onSuccess(buyerRefreshDataProcessorV3.result, (Object) null);
                                        }
                                        BuyerRefreshDataProcessorV2.this.handleFinalSuccess();
                                    }
                                }
                            });
                        }
                    }
                });
            }
        }

        @Override // com.taobao.message.platform.dataprovider.NodeDataProvider.BaseDataProcessorV2
        public void onProcessData() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1109033741")) {
                iSurgeon.surgeon$dispatch("-1109033741", new Object[]{this});
                return;
            }
            if (this.isFirstLoading) {
                NodeDataProvider.this.mDataManager.clearData();
                if (NodeDataProvider.this.mMergeAccountDataManager != null) {
                    NodeDataProvider.this.mMergeAccountDataManager.clearData();
                }
            }
            this.isFirstLoading = false;
            super.onProcessData();
        }

        @Override // com.taobao.message.platform.dataprovider.NodeDataProvider.BaseDataProcessorV2, com.taobao.message.msgboxtree.engine.TaskObserver
        public void onData(final List<ContentNode> list, final DataInfo dataInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-217349473")) {
                iSurgeon.surgeon$dispatch("-217349473", new Object[]{this, list, dataInfo});
                return;
            }
            MessageLog.d(NodeDataProvider.TAG, "BuyerRefreshDataProcessorV2 onData before switch thread： nodeList: " + list.size() + "desc: " + dataInfo.getSource());
            runSeqTask(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.BuyerRefreshDataProcessorV2.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1248314437")) {
                        iSurgeon2.surgeon$dispatch("1248314437", new Object[]{this});
                        return;
                    }
                    MessageLog.d(NodeDataProvider.TAG, "BuyerRefreshDataProcessorV2 onData： nodeList: " + list.size() + "desc: " + dataInfo.getSource());
                    BuyerRefreshDataProcessorV2.this.onProcessData();
                    ArrayList arrayList = new ArrayList();
                    for (ContentNode contentNode : list) {
                        if (NodeDataProvider.this.mFilter == null || NodeDataProvider.this.mFilter.check(contentNode)) {
                            arrayList.add(contentNode);
                        }
                    }
                    BuyerRefreshDataProcessorV2 buyerRefreshDataProcessorV2 = BuyerRefreshDataProcessorV2.this;
                    DataInfo dataInfo2 = dataInfo;
                    buyerRefreshDataProcessorV2.desc = dataInfo2;
                    if (dataInfo2.getSource() == 0) {
                        BuyerRefreshDataProcessorV2 buyerRefreshDataProcessorV3 = BuyerRefreshDataProcessorV2.this;
                        buyerRefreshDataProcessorV3.result = buyerRefreshDataProcessorV3.processLoadMoreLocal(arrayList);
                    } else if (dataInfo.getSource() == 1) {
                        BuyerRefreshDataProcessorV2 buyerRefreshDataProcessorV4 = BuyerRefreshDataProcessorV2.this;
                        buyerRefreshDataProcessorV4.result = buyerRefreshDataProcessorV4.processLoadMoreRemote(arrayList);
                    } else if (dataInfo.getSource() == 2) {
                        NodeDataProvider.this.addData(arrayList, FetchType.FetchTypeOld);
                    }
                    NodeDataProvider.this.mDataManager.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.BuyerRefreshDataProcessorV2.1.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                        public void notifyDataSetChanged() {
                            BuyerRefreshDataProcessorV2 buyerRefreshDataProcessorV5;
                            GetFinalResultCacheListener<List<MessageWrapper>, Void> getFinalResultCacheListener;
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "1275062078")) {
                                iSurgeon3.surgeon$dispatch("1275062078", new Object[]{this});
                            } else {
                                if (dataInfo.getSource() != 0 || (getFinalResultCacheListener = (buyerRefreshDataProcessorV5 = BuyerRefreshDataProcessorV2.this).listener) == null) {
                                    return;
                                }
                                getFinalResultCacheListener.onCache(buyerRefreshDataProcessorV5.result, (Object) null);
                            }
                        }
                    });
                }
            });
        }
    }

    public enum LoadingDataType {
        LoadingUnReadDataFlag,
        LoadingStaredSession,
        Refreshing
    }

    public class LocalPriorityDataProcessor extends BaseDataProcessor {
        public LocalPriorityDataProcessor(GetResultListener<List<Code>, Void> getResultListener) {
            super(getResultListener);
        }
    }

    public class LocalPriorityDataProcessorV2 extends BaseDataProcessorV2 {
        public LocalPriorityDataProcessorV2(GetFinalResultCacheListener<List<MessageWrapper>, Void> getFinalResultCacheListener) {
            super(getFinalResultCacheListener);
        }
    }

    public class NodeEventListener implements EventListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        private NodeEventListener() {
        }

        private void handleDeleteNode(final Event<?> event) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1126351322")) {
                iSurgeon.surgeon$dispatch("1126351322", new Object[]{this, event});
            } else {
                NodeDataProvider.this.mScheduler.run(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.NodeEventListener.2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    public void execute() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "2102042934")) {
                            iSurgeon2.surgeon$dispatch("2102042934", new Object[]{this});
                            return;
                        }
                        List<ContentNode> list = (List) event.content;
                        boolean zIsEnableDeleteMessageInCurrentChat = MessageDataInit.isEnableDeleteMessageInCurrentChat();
                        if (Env.isDebug() && zIsEnableDeleteMessageInCurrentChat) {
                            StringBuilder sb = new StringBuilder("burn-debug handleDeleteNode size=");
                            sb.append(list != null ? list.size() : 0);
                            MessageLog.i(NodeDataProvider.TAG, sb.toString());
                        }
                        if (list == null || list.isEmpty()) {
                            return;
                        }
                        if (zIsEnableDeleteMessageInCurrentChat && EventType.MessageChangedTypeRecall.name().equals(event.type)) {
                            try {
                                NodeDataProvider.this.recordRecallMessageNodeCode(list);
                            } catch (Exception e) {
                                if (Env.isDebug() && zIsEnableDeleteMessageInCurrentChat) {
                                    MessageLog.e(NodeDataProvider.TAG, "burn-debug record recall nodeCode error, msg=" + e.getMessage());
                                }
                            }
                        }
                        NodeDataProvider.this.removeData(list);
                        NodeDataProvider.this.mDataManager.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.NodeEventListener.2.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                            public void notifyDataSetChanged() {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1843096109")) {
                                    iSurgeon3.surgeon$dispatch("1843096109", new Object[]{this});
                                } else if (NodeDataProvider.this.mOutEventListener != null) {
                                    NodeDataProvider.this.mOutEventListener.onEvent(event);
                                }
                            }
                        });
                    }
                });
            }
        }

        private void handleDeleteSession(final Event<?> event) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "544628312")) {
                iSurgeon.surgeon$dispatch("544628312", new Object[]{this, event});
            } else {
                NodeDataProvider.this.mScheduler.run(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.NodeEventListener.3
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    public void execute() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1808639927")) {
                            iSurgeon2.surgeon$dispatch("1808639927", new Object[]{this});
                            return;
                        }
                        List list = (List) event.content;
                        if (list == null || list.isEmpty()) {
                            return;
                        }
                        final Pair pairSplitNormAndMergeAccountNode = NodeDataProvider.this.splitNormAndMergeAccountNode(list);
                        if (!((List) pairSplitNormAndMergeAccountNode.first).isEmpty()) {
                            NodeDataProvider.this.removeData((List) pairSplitNormAndMergeAccountNode.first);
                            NodeDataProvider.this.mDataManager.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.NodeEventListener.3.1
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                                public void notifyDataSetChanged() {
                                    ISurgeon iSurgeon3 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon3, "1588359564")) {
                                        iSurgeon3.surgeon$dispatch("1588359564", new Object[]{this});
                                        return;
                                    }
                                    if (NodeDataProvider.this.mOutEventListener != null) {
                                        NodeDataProvider.this.mOutEventListener.onEvent(event);
                                    }
                                    Event event2 = new Event();
                                    event2.type = EventType.SessionChangedTypeUpdate.name();
                                    event2.name = PlatformEventConstants.SESSION_DELETE_EVENT_REFRESH;
                                    event2.content = pairSplitNormAndMergeAccountNode.first;
                                    event2.arg1 = PlatformEventConstants.CONVERSATION_DELETE_ITEM;
                                    ((EventChannelSupport) Module.getInstance().get(EventChannelSupport.class, NodeDataProvider.this.mIdentifier)).postEvent(event2);
                                }
                            });
                        }
                        if (((List) pairSplitNormAndMergeAccountNode.second).isEmpty() || NodeDataProvider.this.mMergeAccountDataManager == null) {
                            return;
                        }
                        NodeDataProvider.this.removeMergeAccountData((List) pairSplitNormAndMergeAccountNode.second);
                        NodeDataProvider.this.mMergeAccountDataManager.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.NodeEventListener.3.2
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                            public void notifyDataSetChanged() {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1619379371")) {
                                    iSurgeon3.surgeon$dispatch("1619379371", new Object[]{this});
                                    return;
                                }
                                if (NodeDataProvider.this.mOutEventListener != null) {
                                    NodeDataProvider.this.mOutEventListener.onEvent(event);
                                }
                                Event event2 = new Event();
                                event2.type = EventType.SessionChangedTypeUpdate.name();
                                event2.name = PlatformEventConstants.SESSION_DELETE_EVENT_REFRESH;
                                event2.content = pairSplitNormAndMergeAccountNode.second;
                                event2.arg1 = PlatformEventConstants.CONVERSATION_DELETE_ITEM;
                                ((EventChannelSupport) Module.getInstance().get(EventChannelSupport.class, NodeDataProvider.this.mIdentifier)).postEvent(event2);
                            }
                        });
                    }
                });
            }
        }

        private void handleExternalMsgUpdate(final Event<?> event) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-208509940")) {
                iSurgeon.surgeon$dispatch("-208509940", new Object[]{this, event});
            } else {
                NodeDataProvider.this.mScheduler.run(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.NodeEventListener.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    public void execute() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1899521355")) {
                            iSurgeon2.surgeon$dispatch("-1899521355", new Object[]{this});
                            return;
                        }
                        List<ContentNode> list = (List) event.content;
                        if (list == null || list.isEmpty()) {
                            return;
                        }
                        NodeDataProvider.this.updateData(list);
                        NodeDataProvider.this.mDataManager.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.NodeEventListener.1.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                            public void notifyDataSetChanged() {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "2097832654")) {
                                    iSurgeon3.surgeon$dispatch("2097832654", new Object[]{this});
                                } else if (NodeDataProvider.this.mOutEventListener != null) {
                                    NodeDataProvider.this.mOutEventListener.onEvent(event);
                                }
                            }
                        });
                    }
                });
            }
        }

        private void handleNewMsg(Event<?> event) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1145832782")) {
                iSurgeon.surgeon$dispatch("1145832782", new Object[]{this, event});
            } else {
                NodeDataProvider.this.testLog("handleNewMsg", (List) event.content);
                updateDataAndPostEvent(event);
            }
        }

        private void handleUpdateMsg(Event<?> event) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "531976933")) {
                iSurgeon.surgeon$dispatch("531976933", new Object[]{this, event});
            } else {
                NodeDataProvider.this.testLog("handleUpdateMsg", (List) event.content);
                updateDataAndPostEvent(event);
            }
        }

        private void handleUpdateSession(Event<?> event) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1490075514")) {
                iSurgeon.surgeon$dispatch("1490075514", new Object[]{this, event});
            } else {
                updateDataAndPostEvent(event);
            }
        }

        private void updateDataAndPostEvent(final Event<?> event) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1564096581")) {
                iSurgeon.surgeon$dispatch("-1564096581", new Object[]{this, event});
            } else {
                NodeDataProvider.this.mScheduler.run(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.NodeEventListener.4
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    public void execute() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1515236920")) {
                            iSurgeon2.surgeon$dispatch("1515236920", new Object[]{this});
                            return;
                        }
                        List list = (List) event.content;
                        if (list == null || list.isEmpty()) {
                            return;
                        }
                        Pair pairSplitNormAndMergeAccountNode = NodeDataProvider.this.splitNormAndMergeAccountNode(list);
                        if (!((List) pairSplitNormAndMergeAccountNode.first).isEmpty()) {
                            Event eventClone = event.clone();
                            eventClone.content = pairSplitNormAndMergeAccountNode.first;
                            NodeDataProvider.this.handleUpdateNormSession(eventClone);
                        }
                        if (((List) pairSplitNormAndMergeAccountNode.second).isEmpty()) {
                            return;
                        }
                        Event eventClone2 = event.clone();
                        eventClone2.content = pairSplitNormAndMergeAccountNode.second;
                        NodeDataProvider.this.handleUpdateMergeAccountSession(eventClone2);
                    }
                });
            }
        }

        public void onEvent(Event<?> event) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-379731664")) {
                iSurgeon.surgeon$dispatch("-379731664", new Object[]{this, event});
                return;
            }
            MessageLog.d(NodeDataProvider.TAG, "NodeDataProvider receive event, currentNodeId = " + NodeDataProvider.this.mChatInfo.getNodeCode() + ", event.type = " + event.type);
            if (Env.isDebug() && MessageDataInit.isEnableDeleteMessageInCurrentChat() && (EventType.MessageChangedTypeRecall.name().equals(event.type) || EventType.MessageChangedTypeNew.name().equals(event.type))) {
                MessageLog.i(NodeDataProvider.TAG, "burn-debug receive event type=" + event.type + ", name=" + event.name + ", currentNodeId=" + NodeDataProvider.this.mChatInfo.getNodeCode());
            }
            if (EventType.MessageChangedTypeNew.name().equals(event.type) && "newMessageFromSync".equals(event.name)) {
                handleNewMsg(event);
                return;
            }
            EventType eventType = EventType.MessageChangedTypeUpdate;
            if (eventType.name().equals(event.type) && PlatformEventConstants.MESSAGE_DELETE_EVENT_NAME.equals(event.name)) {
                handleDeleteNode(event);
                return;
            }
            if (eventType.name().equals(event.type)) {
                handleUpdateMsg(event);
                return;
            }
            if (EventType.NodeChangedTypeUpdate.name().equals(event.type)) {
                handleUpdateSession(event);
                return;
            }
            if (EventType.ExternalMessageChangedTypeUpdate.name().equals(event.type)) {
                handleExternalMsgUpdate(event);
                return;
            }
            if (EventType.MessageChangedTypeRecall.name().equals(event.type)) {
                handleDeleteNode(event);
                return;
            }
            if (!EventType.SessionPreLoadType.name().equals(event.type)) {
                if (EventType.SessionChangedTypeUpdate.name().equals(event.type) && "session_delete".equals(event.name)) {
                    handleDeleteSession(event);
                    return;
                }
                return;
            }
            handleUpdateSession(event);
            StickyEventChannelSupport stickyEventChannelSupport = (EventChannelSupport) Module.getInstance().get(EventChannelSupport.class, NodeDataProvider.this.mIdentifier);
            if (stickyEventChannelSupport instanceof StickyEventChannelSupport) {
                stickyEventChannelSupport.removeStickyEvent(event);
            }
        }
    }

    public class RefreshDataProcessor extends LocalPriorityDataProcessor {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        protected volatile boolean isFirstLoading;

        public RefreshDataProcessor(GetResultListener<List<Code>, Void> getResultListener) {
            super(getResultListener);
            this.isFirstLoading = true;
        }

        @Override // com.taobao.message.platform.dataprovider.NodeDataProvider.BaseDataProcessor
        public void onProcessData() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1821796594")) {
                iSurgeon.surgeon$dispatch("-1821796594", new Object[]{this});
                return;
            }
            if (this.isFirstLoading) {
                NodeDataProvider.this.mDataManager.clearData();
                if (NodeDataProvider.this.mMergeAccountDataManager != null) {
                    NodeDataProvider.this.mMergeAccountDataManager.clearData();
                }
            }
            this.isFirstLoading = false;
            super.onProcessData();
        }

        @Override // com.taobao.message.platform.dataprovider.NodeDataProvider.BaseDataProcessor, com.taobao.message.msgboxtree.engine.TaskObserver
        public void onData(List<ContentNode> list, DataInfo dataInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "45924154")) {
                iSurgeon.surgeon$dispatch("45924154", new Object[]{this, list, dataInfo});
                return;
            }
            MessageLog.d(NodeDataProvider.TAG, "RefreshDataProcessor dataSize: " + list.size() + "desc: " + dataInfo.getSource());
            super.onData(list, dataInfo);
        }
    }

    public class RefreshDataProcessorV2 extends LocalPriorityDataProcessorV2 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        protected volatile boolean isFirstLoading;

        public RefreshDataProcessorV2(GetFinalResultCacheListener<List<MessageWrapper>, Void> getFinalResultCacheListener) {
            super(getFinalResultCacheListener);
            this.isFirstLoading = true;
        }

        @Override // com.taobao.message.platform.dataprovider.NodeDataProvider.BaseDataProcessorV2
        public void onProcessData() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-771073494")) {
                iSurgeon.surgeon$dispatch("-771073494", new Object[]{this});
                return;
            }
            if (this.isFirstLoading) {
                NodeDataProvider.this.mDataManager.clearData();
                if (NodeDataProvider.this.mMergeAccountDataManager != null) {
                    NodeDataProvider.this.mMergeAccountDataManager.clearData();
                }
            }
            this.isFirstLoading = false;
            super.onProcessData();
        }

        @Override // com.taobao.message.platform.dataprovider.NodeDataProvider.BaseDataProcessorV2, com.taobao.message.msgboxtree.engine.TaskObserver
        public void onData(List<ContentNode> list, DataInfo dataInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1989653590")) {
                iSurgeon.surgeon$dispatch("1989653590", new Object[]{this, list, dataInfo});
                return;
            }
            MessageLog.d(NodeDataProvider.TAG, "RefreshDataProcessor dataSize: " + list.size() + "desc: " + dataInfo.getSource());
            super.onData(list, dataInfo);
        }
    }

    public class RemotePriorityDataProcessor extends BaseDataProcessor {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public RemotePriorityDataProcessor(GetResultListener<List<Code>, Void> getResultListener) {
            super(getResultListener);
        }

        @Override // com.taobao.message.platform.dataprovider.NodeDataProvider.BaseDataProcessor, com.taobao.message.msgboxtree.engine.TaskObserver
        public void onCompleted() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1438667741")) {
                iSurgeon.surgeon$dispatch("-1438667741", new Object[]{this});
            } else {
                super.onCompleted();
            }
        }

        @Override // com.taobao.message.platform.dataprovider.NodeDataProvider.BaseDataProcessor
        public List<Code> processLoadMoreLocal(List<ContentNode> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1611730724")) {
                return (List) iSurgeon.surgeon$dispatch("-1611730724", new Object[]{this, list});
            }
            if (!NodeDataProvider.this.mFirstFlag || !NodeDataProvider.this.mDataManager.isEmpty()) {
                return null;
            }
            NodeDataProvider.this.testLog("RemotePriority.processLoadMoreLocal", list);
            NodeDataProvider.this.addData(list, FetchType.FetchTypeOld);
            ArrayList arrayList = new ArrayList();
            Iterator<ContentNode> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getNodeCode());
            }
            return arrayList;
        }

        @Override // com.taobao.message.platform.dataprovider.NodeDataProvider.BaseDataProcessor
        public List<Code> processLoadMoreRemote(List<ContentNode> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-36400425")) {
                return (List) iSurgeon.surgeon$dispatch("-36400425", new Object[]{this, list});
            }
            if (NodeDataProvider.this.mFirstFlag) {
                NodeDataProvider.this.mDataManager.clearData();
                if (NodeDataProvider.this.mMergeAccountDataManager != null) {
                    NodeDataProvider.this.mMergeAccountDataManager.clearData();
                }
            }
            NodeDataProvider.this.testLog("RemotePriority.processLoadMoreRemote", list);
            NodeDataProvider.this.addData(list, FetchType.FetchTypeOld);
            ArrayList arrayList = new ArrayList();
            Iterator<ContentNode> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getNodeCode());
            }
            return arrayList;
        }
    }

    public class RemotePriorityDataProcessorV2 extends BaseDataProcessorV2 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public RemotePriorityDataProcessorV2(GetFinalResultCacheListener<List<MessageWrapper>, Void> getFinalResultCacheListener) {
            super(getFinalResultCacheListener);
        }

        @Override // com.taobao.message.platform.dataprovider.NodeDataProvider.BaseDataProcessorV2
        public List<MessageWrapper> processLoadMoreLocal(List<ContentNode> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-551190216")) {
                return (List) iSurgeon.surgeon$dispatch("-551190216", new Object[]{this, list});
            }
            if (!NodeDataProvider.this.mFirstFlag || !NodeDataProvider.this.mDataManager.isEmpty()) {
                return null;
            }
            NodeDataProvider.this.testLog("RemotePriority.processLoadMoreLocal", list);
            NodeDataProvider.this.addData(list, FetchType.FetchTypeOld);
            return convertFromNodeList(list);
        }

        @Override // com.taobao.message.platform.dataprovider.NodeDataProvider.BaseDataProcessorV2
        public List<MessageWrapper> processLoadMoreRemote(List<ContentNode> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1519383045")) {
                return (List) iSurgeon.surgeon$dispatch("-1519383045", new Object[]{this, list});
            }
            if (NodeDataProvider.this.mFirstFlag) {
                NodeDataProvider.this.mDataManager.clearData();
                if (NodeDataProvider.this.mMergeAccountDataManager != null) {
                    NodeDataProvider.this.mMergeAccountDataManager.clearData();
                }
            }
            NodeDataProvider.this.testLog("RemotePriority.processLoadMoreRemote", list);
            NodeDataProvider.this.addData(list, FetchType.FetchTypeOld);
            return convertFromNodeList(list);
        }
    }

    public class UnReadDataProcessor extends RefreshDataProcessor {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public UnReadDataProcessor(GetResultListener<List<Code>, Void> getResultListener, boolean z) {
            super(getResultListener);
            this.isFirstLoading = z;
        }

        private boolean isLoadingUnReadSession() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1195111247")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1195111247", new Object[]{this})).booleanValue();
            }
            return NodeDataProvider.this.mLoadingDataType == LoadingDataType.LoadingUnReadDataFlag;
        }

        @Override // com.taobao.message.platform.dataprovider.NodeDataProvider.RefreshDataProcessor, com.taobao.message.platform.dataprovider.NodeDataProvider.BaseDataProcessor, com.taobao.message.msgboxtree.engine.TaskObserver
        public void onData(final List<ContentNode> list, final DataInfo dataInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "882675836")) {
                iSurgeon.surgeon$dispatch("882675836", new Object[]{this, list, dataInfo});
                return;
            }
            if (isLoadingUnReadSession()) {
                MessageLog.d(NodeDataProvider.TAG, "UnReadDataProcessor dataSize: " + list.size() + "desc: " + dataInfo.getSource());
                NodeDataProvider.this.mScheduler.run(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.UnReadDataProcessor.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    public void execute() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-360421598")) {
                            iSurgeon2.surgeon$dispatch("-360421598", new Object[]{this});
                            return;
                        }
                        UnReadDataProcessor.this.onProcessData();
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        for (ContentNode contentNode : list) {
                            if (NodeDataProvider.this.mFilter == null || NodeDataProvider.this.mFilter.check(contentNode)) {
                                if (contentNode.isSessionNode() && (contentNode.getEntityData() instanceof Session)) {
                                    Session session = (Session) contentNode.getEntityData();
                                    if (((session.getLocalData() == null || !session.getLocalData().containsKey("nonReadNumber")) ? session.getSessionData() != null ? ValueUtil.getInteger(session.getSessionData(), "nonReadNumber") : 0 : ValueUtil.getInteger(session.getLocalData(), "nonReadNumber")) > 0) {
                                        arrayList.add(contentNode);
                                    } else {
                                        arrayList2.add(contentNode);
                                    }
                                }
                            }
                        }
                        if (dataInfo.getSource() == 0) {
                            UnReadDataProcessor unReadDataProcessor = UnReadDataProcessor.this;
                            unReadDataProcessor.result = unReadDataProcessor.processLoadMoreLocal(arrayList);
                        } else if (dataInfo.getSource() == 1) {
                            UnReadDataProcessor unReadDataProcessor2 = UnReadDataProcessor.this;
                            unReadDataProcessor2.result = unReadDataProcessor2.processLoadMoreRemote(arrayList);
                        } else if (dataInfo.getSource() == 2) {
                            NodeDataProvider.this.addData(arrayList, FetchType.FetchTypeOld);
                        }
                        NodeDataProvider.this.removeData(arrayList2);
                        NodeDataProvider.this.mDataManager.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.UnReadDataProcessor.1.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                            public void notifyDataSetChanged() {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-105410879")) {
                                    iSurgeon3.surgeon$dispatch("-105410879", new Object[]{this});
                                    return;
                                }
                                if (dataInfo.getSource() == 0) {
                                    UnReadDataProcessor unReadDataProcessor3 = UnReadDataProcessor.this;
                                    GetResultCacheListener getResultCacheListener = unReadDataProcessor3.listener;
                                    if (getResultCacheListener instanceof GetResultCacheListener) {
                                        getResultCacheListener.onCache(unReadDataProcessor3.result, (Object) null);
                                    }
                                }
                                UnReadDataProcessor unReadDataProcessor4 = UnReadDataProcessor.this;
                                GetResultListener<List<Code>, Void> getResultListener = unReadDataProcessor4.listener;
                                if (getResultListener != null) {
                                    getResultListener.onSuccess(unReadDataProcessor4.result, (Object) null);
                                }
                            }
                        });
                    }
                });
            }
        }
    }

    public class starSessionDataProcessor extends RefreshDataProcessor {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public starSessionDataProcessor(GetResultListener<List<Code>, Void> getResultListener, boolean z) {
            super(getResultListener);
            this.isFirstLoading = z;
        }

        @Override // com.taobao.message.platform.dataprovider.NodeDataProvider.RefreshDataProcessor, com.taobao.message.platform.dataprovider.NodeDataProvider.BaseDataProcessor, com.taobao.message.msgboxtree.engine.TaskObserver
        public void onData(final List<ContentNode> list, final DataInfo dataInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1264008463")) {
                iSurgeon.surgeon$dispatch("-1264008463", new Object[]{this, list, dataInfo});
            } else {
                NodeDataProvider.this.mScheduler.run(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.starSessionDataProcessor.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    public void execute() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1604781719")) {
                            iSurgeon2.surgeon$dispatch("1604781719", new Object[]{this});
                            return;
                        }
                        starSessionDataProcessor.this.onProcessData();
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        for (ContentNode contentNode : list) {
                            if (NodeDataProvider.this.mFilter == null || NodeDataProvider.this.mFilter.check(contentNode)) {
                                if (contentNode.isSessionNode() && (contentNode.getEntityData() instanceof Session)) {
                                    if (SessionTagsUtil.curSessionTagStar((Session) contentNode.getEntityData())) {
                                        arrayList.add(contentNode);
                                    } else {
                                        arrayList2.add(contentNode);
                                    }
                                }
                            }
                        }
                        if (dataInfo.getSource() == 0) {
                            starSessionDataProcessor starsessiondataprocessor = starSessionDataProcessor.this;
                            starsessiondataprocessor.result = starsessiondataprocessor.processLoadMoreLocal(arrayList);
                        } else if (dataInfo.getSource() == 1) {
                            starSessionDataProcessor starsessiondataprocessor2 = starSessionDataProcessor.this;
                            starsessiondataprocessor2.result = starsessiondataprocessor2.processLoadMoreRemote(arrayList);
                        } else if (dataInfo.getSource() == 2) {
                            NodeDataProvider.this.addData(arrayList, FetchType.FetchTypeOld);
                        }
                        NodeDataProvider.this.removeData(arrayList2);
                        NodeDataProvider.this.mDataManager.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.starSessionDataProcessor.1.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                            public void notifyDataSetChanged() {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "214791852")) {
                                    iSurgeon3.surgeon$dispatch("214791852", new Object[]{this});
                                    return;
                                }
                                if (dataInfo.getSource() == 0) {
                                    starSessionDataProcessor starsessiondataprocessor3 = starSessionDataProcessor.this;
                                    GetResultCacheListener getResultCacheListener = starsessiondataprocessor3.listener;
                                    if (getResultCacheListener instanceof GetResultCacheListener) {
                                        getResultCacheListener.onCache(starsessiondataprocessor3.result, (Object) null);
                                    }
                                }
                                starSessionDataProcessor starsessiondataprocessor4 = starSessionDataProcessor.this;
                                GetResultListener<List<Code>, Void> getResultListener = starsessiondataprocessor4.listener;
                                if (getResultListener != null) {
                                    getResultListener.onSuccess(starsessiondataprocessor4.result, (Object) null);
                                }
                            }
                        });
                    }
                });
            }
        }
    }

    public NodeDataProvider(String str, IChatInfo iChatInfo, int i, Scheduler scheduler) {
        this(str, iChatInfo, i, false, scheduler);
    }

    private synchronized void addRecallMessageNodeCode(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-179713942")) {
            iSurgeon.surgeon$dispatch("-179713942", new Object[]{this, code});
            return;
        }
        if (code != null && !containsRecallMessageNodeCode(code)) {
            this.mRecallMessageNodeCodeList.add(code);
            if (this.mRecallMessageNodeCodeList.size() > 200) {
                this.mRecallMessageNodeCodeList.remove(0);
            }
        }
    }

    private synchronized boolean containsRecallMessageNodeCode(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1970593456")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1970593456", new Object[]{this, code})).booleanValue();
        }
        if (code == null) {
            return false;
        }
        Iterator<Code> it = this.mRecallMessageNodeCodeList.iterator();
        while (it.hasNext()) {
            if (code.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    private void dispatchContent(ContentNode contentNode, List<ContentNode> list, List<ContentNode> list2) {
        int integer = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1917371919")) {
            iSurgeon.surgeon$dispatch("-1917371919", new Object[]{this, contentNode, list, list2});
            return;
        }
        int i = AnonymousClass17.$SwitchMap$com$taobao$message$platform$dataprovider$NodeDataProvider$LoadingDataType[this.mLoadingDataType.ordinal()];
        if (i == 1) {
            if (contentNode.isSessionNode() && (contentNode.getEntityData() instanceof Session)) {
                Session session = (Session) contentNode.getEntityData();
                if (session.getLocalData() != null && session.getLocalData().containsKey("nonReadNumber")) {
                    integer = ValueUtil.getInteger(session.getLocalData(), "nonReadNumber");
                } else if (session.getSessionData() != null) {
                    integer = ValueUtil.getInteger(session.getSessionData(), "nonReadNumber");
                }
                if (integer <= 0 || session.getStatus() != 0) {
                    list2.add(contentNode);
                    return;
                } else {
                    list.add(contentNode);
                    return;
                }
            }
            return;
        }
        if (i != 2) {
            if (contentNode.isSessionNode() && (contentNode.getEntityData() instanceof Session) && ((Session) contentNode.getEntityData()).getStatus() != 0) {
                list2.add(contentNode);
                return;
            } else {
                list.add(contentNode);
                return;
            }
        }
        if (contentNode.isSessionNode() && (contentNode.getEntityData() instanceof Session)) {
            Session session2 = (Session) contentNode.getEntityData();
            if (SessionTagsUtil.curSessionTagStar(session2) && session2.getStatus() == 0) {
                list.add(contentNode);
            } else {
                list2.add(contentNode);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TaskObserver<List<ContentNode>> getProcessor(GetResultListener<List<Code>, Void> getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "621023195")) {
            return (TaskObserver) iSurgeon.surgeon$dispatch("621023195", new Object[]{this, getResultListener});
        }
        int i = this.mMode;
        if (i == 0) {
            return new RemotePriorityDataProcessor(getResultListener);
        }
        return i == 1 ? new LocalPriorityDataProcessor(getResultListener) : new LocalPriorityDataProcessor(getResultListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TaskObserver<List<ContentNode>> getProcessorV2(GetFinalResultCacheListener<List<MessageWrapper>, Void> getFinalResultCacheListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1326009523")) {
            return (TaskObserver) iSurgeon.surgeon$dispatch("-1326009523", new Object[]{this, getFinalResultCacheListener});
        }
        int i = this.mMode;
        if (i == 0) {
            return new RemotePriorityDataProcessorV2(getFinalResultCacheListener);
        }
        return i == 1 ? new LocalPriorityDataProcessorV2(getFinalResultCacheListener) : new LocalPriorityDataProcessorV2(getFinalResultCacheListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleUpdateMergeAccountSession(final Event<?> event) {
        NodeChecker nodeChecker;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "147014509")) {
            iSurgeon.surgeon$dispatch("147014509", new Object[]{this, event});
            return;
        }
        if (this.mMergeAccountDataManager == null) {
            return;
        }
        List<ContentNode> list = (List) event.content;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            TreeEngine treeEngine = (TreeEngine) Module.getInstance().get(TreeEngine.class, this.mIdentifier);
            ArrayList arrayList2 = new ArrayList();
            for (ContentNode contentNode : list) {
                if (TreeUtil.checkInNode(treeEngine.getTree(), this.mChatInfo.getNodeCode(), contentNode) && ((nodeChecker = this.mFilter) == null || nodeChecker.check(contentNode))) {
                    dispatchContent(contentNode, arrayList, arrayList2);
                }
            }
            if (!arrayList.isEmpty()) {
                MessageLog.d(TAG, "NodeDataProvider receive event, currentNodeId = " + this.mChatInfo.getNodeCode());
                addMergeAccountData(arrayList, FetchType.FetchTypeNew);
            }
            if (!arrayList2.isEmpty()) {
                removeMergeAccountData(arrayList2);
            }
        }
        this.mMergeAccountDataManager.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.15
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
            public void notifyDataSetChanged() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-518193818")) {
                    iSurgeon2.surgeon$dispatch("-518193818", new Object[]{this});
                } else if (NodeDataProvider.this.mOutEventListener != null) {
                    NodeDataProvider.this.mOutEventListener.onEvent(event);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleUpdateNormSession(final Event<?> event) {
        boolean zIsRecallMessageNode;
        NodeChecker nodeChecker;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1972240218")) {
            iSurgeon.surgeon$dispatch("-1972240218", new Object[]{this, event});
            return;
        }
        List<ContentNode> list = (List) event.content;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            TreeEngine treeEngine = (TreeEngine) Module.getInstance().get(TreeEngine.class, this.mIdentifier);
            ArrayList arrayList2 = new ArrayList();
            ContentNode oldData = this.mDataManager.getOldData(new NodeChecker() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.13
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.platform.dataprovider.NodeChecker
                public boolean check(ContentNode contentNode) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon2, "921061586") ? ((Boolean) iSurgeon2.surgeon$dispatch("921061586", new Object[]{this, contentNode})).booleanValue() : NodeDataProvider.this.isIndexNode(contentNode);
                }
            });
            long sortKey = oldData == null ? 0L : oldData.getSortKey();
            boolean zIsEnableDeleteMessageInCurrentChat = MessageDataInit.isEnableDeleteMessageInCurrentChat();
            for (ContentNode contentNode : list) {
                if (zIsEnableDeleteMessageInCurrentChat && EventType.MessageChangedTypeNew.name().equals(event.type) && "newMessageFromSync".equals(event.name)) {
                    try {
                        zIsRecallMessageNode = isRecallMessageNode(contentNode);
                    } catch (Exception e) {
                        if (Env.isDebug() && zIsEnableDeleteMessageInCurrentChat) {
                            MessageLog.e(TAG, "burn-debug check recall new node error, msg=" + e.getMessage());
                        }
                        zIsRecallMessageNode = false;
                    }
                } else {
                    zIsRecallMessageNode = false;
                }
                if (!zIsRecallMessageNode) {
                    boolean z = TreeUtil.checkInNode(treeEngine.getTree(), this.mChatInfo.getNodeCode(), contentNode) && ((nodeChecker = this.mFilter) == null || nodeChecker.check(contentNode));
                    if (this.mLoadingDataType != LoadingDataType.LoadingStaredSession && sortKey > 0 && contentNode.getSortKey() < sortKey && contentNode.isSessionNode() && (contentNode.getEntityData() instanceof Session)) {
                        MessageLog.d(TAG, "don't update session");
                        z = false;
                    }
                    if (z) {
                        dispatchContent(contentNode, arrayList, arrayList2);
                    }
                } else if (Env.isDebug() && zIsEnableDeleteMessageInCurrentChat) {
                    MessageLog.i(TAG, "burn-debug skip recall new nodeCode=" + contentNode.getNodeCode());
                }
            }
            if (!arrayList.isEmpty()) {
                MessageLog.d(TAG, "NodeDataProvider receive event, currentNodeId = " + this.mChatInfo.getNodeCode());
                addData(arrayList, FetchType.FetchTypeNew);
            }
            if (!arrayList2.isEmpty()) {
                removeData(arrayList2);
            }
        }
        this.mDataManager.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.14
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
            public void notifyDataSetChanged() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-549213625")) {
                    iSurgeon2.surgeon$dispatch("-549213625", new Object[]{this});
                } else if (NodeDataProvider.this.mOutEventListener != null) {
                    NodeDataProvider.this.mOutEventListener.onEvent(event);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isIndexNode(ContentNode contentNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1011708184")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1011708184", new Object[]{this, contentNode})).booleanValue();
        }
        NodeChecker nodeChecker = this.mIndexChecker;
        if (nodeChecker != null) {
            return nodeChecker.check(contentNode);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isMergeAccountSession(ContentNode contentNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-867425989")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-867425989", new Object[]{this, contentNode})).booleanValue();
        }
        return contentNode.isSessionNode() && ((Session) contentNode.getEntityData()).getMergedAccount() == 1;
    }

    private boolean isRecallMessageNode(ContentNode contentNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1035378300")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1035378300", new Object[]{this, contentNode})).booleanValue();
        }
        return contentNode != null && contentNode.isMessageNode() && containsRecallMessageNodeCode(contentNode.getNodeCode());
    }

    @Deprecated
    private void loadMoreImpl(GetResultListener<List<Code>, Void> getResultListener, boolean z, String str, ImOperationContext imOperationContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1677872949")) {
            iSurgeon.surgeon$dispatch("-1677872949", new Object[]{this, getResultListener, Boolean.valueOf(z), str, imOperationContext});
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            sendEvent(PlatformEventConstants.MESSAGE_SEARCH_LOADING_DIALOG_EVENT_NAME, 1);
        }
        this.loadMoreChainId = MsgKitMonitorUtils.buildAndCacheChainId(imOperationContext);
        this.countDownTimer.start();
        this.isMessageMonitor = true;
        getNodeCode(new AnonymousClass7(z, str, getResultListener));
    }

    private void loadMoreImplV2(GetFinalResultCacheListener<List<MessageWrapper>, Void> getFinalResultCacheListener, boolean z, boolean z2, String str, ImOperationContext imOperationContext) {
        IMStage iMStageCustomStage;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "45975615")) {
            iSurgeon.surgeon$dispatch("45975615", new Object[]{this, getFinalResultCacheListener, Boolean.valueOf(z), Boolean.valueOf(z2), str, imOperationContext});
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            sendEvent(PlatformEventConstants.MESSAGE_SEARCH_LOADING_DIALOG_EVENT_NAME, 1);
        }
        if (imOperationContext == null) {
            imOperationContext = ImOperationContext.generateDefaultBuilder();
        }
        ImOperationContext imOperationContext2 = imOperationContext;
        IMSpan span = IMMonitorCacheManager.getInstance().getSpan(imOperationContext2.getTraceID());
        if (span != null) {
            iMStageCustomStage = span.customStage("local_load_db_pre");
            iMStageCustomStage.start();
        } else {
            iMStageCustomStage = null;
        }
        IMStage iMStage = iMStageCustomStage;
        this.loadMoreChainId = MsgKitMonitorUtils.buildAndCacheChainId(imOperationContext2);
        this.countDownTimer.start();
        this.isMessageMonitor = true;
        getNodeCode(new AnonymousClass8(iMStage, z2, str, z, getFinalResultCacheListener, imOperationContext2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void recordRecallMessageNodeCode(List<ContentNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1618979666")) {
            iSurgeon.surgeon$dispatch("1618979666", new Object[]{this, list});
            return;
        }
        for (ContentNode contentNode : list) {
            if (contentNode != null && contentNode.isMessageNode()) {
                addRecallMessageNodeCode(contentNode.getNodeCode());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendEvent(String str, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-854495018")) {
            iSurgeon.surgeon$dispatch("-854495018", new Object[]{this, str, Integer.valueOf(i)});
            return;
        }
        Event event = new Event();
        event.name = str;
        event.arg1 = Integer.valueOf(i);
        EventListener eventListener = this.mOutEventListener;
        if (eventListener != null) {
            eventListener.onEvent(event);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendGlobalRefreshTask(CallContext callContext, Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1072673105")) {
            iSurgeon.surgeon$dispatch("-1072673105", new Object[]{this, callContext, code});
        } else {
            ((TreeEngine) Module.getInstance().get(TreeEngine.class, this.mIdentifier)).execute(Task.obtain(10, code, 1), null, callContext);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Pair<List<ContentNode>, List<ContentNode>> splitNormAndMergeAccountNode(List<ContentNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1331141188")) {
            return (Pair) iSurgeon.surgeon$dispatch("1331141188", new Object[]{this, list});
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (ContentNode contentNode : list) {
            if (isMergeAccountSession(contentNode)) {
                arrayList2.add(contentNode);
            } else {
                arrayList.add(contentNode);
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void starClearAllUnreadMessageRedDots(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1183780431")) {
            iSurgeon.surgeon$dispatch("1183780431", new Object[]{this, code});
            return;
        }
        code.toString();
        TreeEngine treeEngine = (TreeEngine) Module.getInstance().get(TreeEngine.class, this.mIdentifier);
        if (treeEngine == null) {
            return;
        }
        treeEngine.execute(Task.obtain(15, code, new ListData()), new TaskObserver<Object>() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.10
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onCompleted() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-522501362")) {
                    iSurgeon2.surgeon$dispatch("-522501362", new Object[]{this});
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onData(Object obj, DataInfo dataInfo) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-774839807")) {
                    iSurgeon2.surgeon$dispatch("-774839807", new Object[]{this, obj, dataInfo});
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onError(String str, String str2, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1002058399")) {
                    iSurgeon2.surgeon$dispatch("-1002058399", new Object[]{this, str, str2, obj});
                }
            }
        }, CallContext.obtain(this.mIdentifier));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void testLog(String str, List<ContentNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1485722274")) {
            iSurgeon.surgeon$dispatch("-1485722274", new Object[]{this, str, list});
        }
    }

    public boolean addData(List<ContentNode> list, FetchType fetchType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2064811367")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2064811367", new Object[]{this, list, fetchType})).booleanValue();
        }
        CallContext callContextObtain = CallContext.obtain(this.mIdentifier);
        Iterator<IDataProviderHook> it = this.mDataProviderHooks.iterator();
        while (it.hasNext()) {
            list = it.next().hookBeforePostToScreen(list, callContextObtain);
        }
        return this.mDataManager.addData(list, fetchType);
    }

    public void addDataProviderHook(IDataProviderHook iDataProviderHook) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "152945425")) {
            iSurgeon.surgeon$dispatch("152945425", new Object[]{this, iDataProviderHook});
        } else {
            this.mDataProviderHooks.add(iDataProviderHook);
            iDataProviderHook.onStart();
        }
    }

    public boolean addMergeAccountData(List<ContentNode> list, FetchType fetchType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1418203004")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1418203004", new Object[]{this, list, fetchType})).booleanValue();
        }
        if (this.mMergeAccountDataManager == null) {
            return false;
        }
        CallContext callContextObtain = CallContext.obtain(this.mIdentifier);
        Iterator<IDataProviderHook> it = this.mDataProviderHooks.iterator();
        while (it.hasNext()) {
            list = it.next().hookBeforePostToScreen(list, callContextObtain);
        }
        return this.mMergeAccountDataManager.addData(list, fetchType);
    }

    public void destory() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2084412319")) {
            iSurgeon.surgeon$dispatch("-2084412319", new Object[]{this});
            return;
        }
        Iterator<IDataProviderHook> it = this.mDataProviderHooks.iterator();
        while (it.hasNext()) {
            it.next().onDestory();
        }
        if (this.mGlobalEventListener != null) {
            EventChannelSupport eventChannelSupport = (EventChannelSupport) Module.getInstance().get(EventChannelSupport.class, this.mIdentifier);
            if (eventChannelSupport != null) {
                eventChannelSupport.removeEventListener(this.mGlobalEventListener);
            }
            this.mGlobalEventListener = null;
        }
        if (TextUtils.isEmpty(this.loadMoreChainId)) {
            return;
        }
        IMMonitorCacheManager.getInstance().remove(this.loadMoreChainId);
    }

    @Override // com.taobao.message.platform.dataprovider.IDataProvider
    public List<ContentNode> getDataList() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1533180176")) {
            return (List) iSurgeon.surgeon$dispatch("1533180176", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.mDataManager.getNodeList());
        return arrayList;
    }

    public k<MessageWrapper> getMergeAccountObservableList() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "211997791")) {
            return (k) iSurgeon.surgeon$dispatch("211997791", new Object[]{this});
        }
        DataManager dataManager = this.mMergeAccountDataManager;
        if (dataManager != null) {
            return dataManager.getDataList();
        }
        return null;
    }

    public void getNodeCode(@NonNull final GetResultListener<Code, Void> getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "906427229")) {
            iSurgeon.surgeon$dispatch("906427229", new Object[]{this, getResultListener});
            return;
        }
        IChatInfo iChatInfo = this.mChatInfo;
        if (iChatInfo != null) {
            iChatInfo.getNodeCode(new GetResultListener<Code, Void>() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void onError(String str, String str2, Void r7) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-282308620")) {
                        iSurgeon2.surgeon$dispatch("-282308620", new Object[]{this, str, str2, r7});
                    } else {
                        getResultListener.onError(str, str2, r7);
                    }
                }

                public void onSuccess(Code code, Void r6) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1364937732")) {
                        iSurgeon2.surgeon$dispatch("1364937732", new Object[]{this, code, r6});
                    } else {
                        getResultListener.onSuccess(code, r6);
                    }
                }
            });
        } else {
            if (Env.isDebug()) {
                throw new IllegalStateException("currentNodeId and chatInfo both null");
            }
            getResultListener.onError(ERROR_CODE_EMPTY_CHATINFO, "currentNodeId and chatInfo both null", (Object) null);
        }
    }

    public k<MessageWrapper> getObservableList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1175021772") ? (k) iSurgeon.surgeon$dispatch("-1175021772", new Object[]{this}) : this.mDataManager.getDataList();
    }

    @Deprecated
    public void loadMore(GetResultListener<List<Code>, Void> getResultListener, boolean z, String str, ImOperationContext imOperationContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-290326133")) {
            iSurgeon.surgeon$dispatch("-290326133", new Object[]{this, getResultListener, Boolean.valueOf(z), str, imOperationContext});
        } else {
            if (this.mLoadingDataFlag) {
                return;
            }
            this.mLoadingDataFlag = true;
            loadMoreImpl(getResultListener, z, str, imOperationContext);
        }
    }

    public void loadMoreSession(GetResultListener getResultListener, boolean z, boolean z2, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-378507983")) {
            iSurgeon.surgeon$dispatch("-378507983", new Object[]{this, getResultListener, Boolean.valueOf(z), Boolean.valueOf(z2), str});
            return;
        }
        if (this.mLoadingDataFlag) {
            return;
        }
        long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
        this.mLoadingDataFlag = true;
        String strBuildAndCacheChainId = MsgKitMonitorUtils.buildAndCacheChainId(new ImOperationContext.Builder().setScene(ImOperationSceneList.ChatList.LOAD_MORE).build());
        MsgKitMonitor.putMonitorInCache(strBuildAndCacheChainId);
        getNodeCode(new AnonymousClass4(z, z2, str, currentTimeStamp, getResultListener, strBuildAndCacheChainId));
    }

    public void loadMoreV2(GetFinalResultCacheListener<List<MessageWrapper>, Void> getFinalResultCacheListener, boolean z, String str, ImOperationContext imOperationContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "370286589")) {
            iSurgeon.surgeon$dispatch("370286589", new Object[]{this, getFinalResultCacheListener, Boolean.valueOf(z), str, imOperationContext});
        } else {
            loadMoreV2(getFinalResultCacheListener, false, z, str, imOperationContext);
        }
    }

    public void makeAllUnreadSessonsToReadStatus(Code code, final GetResultListener<List<Code>, Void> getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-709436266")) {
            iSurgeon.surgeon$dispatch("-709436266", new Object[]{this, code, getResultListener});
        } else if (code != null) {
            starClearAllUnreadMessageRedDots(code);
        } else {
            getNodeCode(new GetResultListener<Code, Void>() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.9
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void onError(String str, String str2, Void r7) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1562906620")) {
                        iSurgeon2.surgeon$dispatch("1562906620", new Object[]{this, str, str2, r7});
                        return;
                    }
                    GetResultListener getResultListener2 = getResultListener;
                    if (getResultListener2 != null) {
                        getResultListener2.onError(str, str2, r7);
                    }
                }

                public void onSuccess(Code code2, Void r6) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "885731068")) {
                        iSurgeon2.surgeon$dispatch("885731068", new Object[]{this, code2, r6});
                    } else {
                        NodeDataProvider.this.starClearAllUnreadMessageRedDots(code2);
                    }
                }
            });
        }
    }

    @Override // com.taobao.message.platform.dataprovider.IDataProvider
    public void notifyDataSetChanged(final List<ContentNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "972501217")) {
            iSurgeon.surgeon$dispatch("972501217", new Object[]{this, list});
        } else {
            if (list == null || list.isEmpty()) {
                return;
            }
            this.mScheduler.run(new BaseMsgRunnable() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.12
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-582474329")) {
                        iSurgeon2.surgeon$dispatch("-582474329", new Object[]{this});
                    } else {
                        NodeDataProvider.this.mDataManager.updateData(list);
                        NodeDataProvider.this.mDataManager.notifyDataSetChanged(new RefreshToAdapter() { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.12.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            @Override // com.taobao.message.platform.dataprovider.RefreshToAdapter
                            public void notifyDataSetChanged() {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1007179164")) {
                                    iSurgeon3.surgeon$dispatch("1007179164", new Object[]{this});
                                    return;
                                }
                                Event eventObtain = Event.obtain(EventType.MessageChangedTypeUpdate.name(), PlatformEventConstants.UPDATE_SEND_MESSAGE_EVENT_NAME, (Object) null);
                                if (NodeDataProvider.this.mOutEventListener != null) {
                                    NodeDataProvider.this.mOutEventListener.onEvent(eventObtain);
                                }
                            }
                        });
                    }
                }
            });
        }
    }

    @Deprecated
    public void refresh(GetResultListener<Void, Void> getResultListener, ImOperationContext imOperationContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1513626299")) {
            iSurgeon.surgeon$dispatch("1513626299", new Object[]{this, getResultListener, imOperationContext});
            return;
        }
        if (this.mLoadingDataFlag) {
            return;
        }
        this.mLoadingDataType = LoadingDataType.Refreshing;
        CallContext callContextObtain = CallContext.obtain(this.mIdentifier);
        MessageLog.d(TAG, "begin refresh");
        String strBuildAndCacheChainId = MsgKitMonitorUtils.buildAndCacheChainId(imOperationContext);
        this.countDownTimer.start();
        this.isSessionMonitor = true;
        getNodeCode(new AnonymousClass2(strBuildAndCacheChainId, getResultListener, callContextObtain));
    }

    public void refreshStaredSession(GetResultListener getResultListener, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1175853890")) {
            iSurgeon.surgeon$dispatch("1175853890", new Object[]{this, getResultListener, str});
        } else {
            if (this.mLoadingDataFlag) {
                return;
            }
            this.mLoadingDataFlag = true;
            this.mLoadingDataType = LoadingDataType.LoadingStaredSession;
            getNodeCode(new AnonymousClass6(str, getResultListener));
        }
    }

    public void refreshUnreadSession(GetResultListener getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1976199114")) {
            iSurgeon.surgeon$dispatch("-1976199114", new Object[]{this, getResultListener});
        } else {
            if (this.mLoadingDataFlag) {
                return;
            }
            this.mLoadingDataFlag = true;
            this.mLoadingDataType = LoadingDataType.LoadingUnReadDataFlag;
            getNodeCode(new AnonymousClass5(getResultListener));
        }
    }

    public void refreshV2(GetFinalResultCacheListener<List<MessageWrapper>, Void> getFinalResultCacheListener, ImOperationContext imOperationContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1864725897")) {
            iSurgeon.surgeon$dispatch("1864725897", new Object[]{this, getFinalResultCacheListener, imOperationContext});
            return;
        }
        if (this.mLoadingDataFlag) {
            return;
        }
        this.mLoadingDataType = LoadingDataType.Refreshing;
        CallContext callContextObtain = CallContext.obtain(this.mIdentifier);
        MessageLog.d(TAG, "begin refresh");
        String strBuildAndCacheChainId = MsgKitMonitorUtils.buildAndCacheChainId(imOperationContext);
        this.countDownTimer.start();
        this.isSessionMonitor = true;
        getNodeCode(new AnonymousClass3(strBuildAndCacheChainId, getFinalResultCacheListener, callContextObtain));
    }

    public void remove(List<ContentNode> list, OperationListener<Void, Void> operationListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1226822423")) {
            iSurgeon.surgeon$dispatch("-1226822423", new Object[]{this, list, operationListener});
        } else {
            getNodeCode(new AnonymousClass11(list, operationListener));
        }
    }

    public boolean removeData(List<ContentNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1573273308")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1573273308", new Object[]{this, list})).booleanValue();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ContentNode> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getNodeCode());
        }
        return this.mDataManager.removeData(arrayList);
    }

    public void removeDataByIndex(List<Integer> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "944939833")) {
            iSurgeon.surgeon$dispatch("944939833", new Object[]{this, list});
            return;
        }
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            this.mDataManager.removeData(it.next().intValue());
        }
    }

    public void removeDataProviderHook(IDataProviderHook iDataProviderHook) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1046371278")) {
            iSurgeon.surgeon$dispatch("1046371278", new Object[]{this, iDataProviderHook});
        } else {
            this.mDataProviderHooks.remove(iDataProviderHook);
        }
    }

    public boolean removeMergeAccountData(List<ContentNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1049738823")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1049738823", new Object[]{this, list})).booleanValue();
        }
        if (this.mMergeAccountDataManager == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ContentNode> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getNodeCode());
        }
        return this.mMergeAccountDataManager.removeData(arrayList);
    }

    public void replaceFlag(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1014203410")) {
            iSurgeon.surgeon$dispatch("-1014203410", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        this.mDataManager.replaceFlag(i);
        DataManager dataManager = this.mMergeAccountDataManager;
        if (dataManager != null) {
            dataManager.replaceFlag(i);
        }
    }

    public void reverse(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1593180513")) {
            iSurgeon.surgeon$dispatch("1593180513", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        this.mDataManager.reverse(z);
        DataManager dataManager = this.mMergeAccountDataManager;
        if (dataManager != null) {
            dataManager.reverse(z);
        }
    }

    public void setAppendNewMode(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1236828885")) {
            iSurgeon.surgeon$dispatch("1236828885", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        this.mDataManager.setAppendNewMode(i);
        DataManager dataManager = this.mMergeAccountDataManager;
        if (dataManager != null) {
            dataManager.setAppendNewMode(i);
        }
    }

    public void setEventListener(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "79303957")) {
            iSurgeon.surgeon$dispatch("79303957", new Object[]{this, eventListener});
        } else {
            this.mOutEventListener = eventListener;
        }
    }

    public void setIndexChecker(NodeChecker nodeChecker) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1880062783")) {
            iSurgeon.surgeon$dispatch("1880062783", new Object[]{this, nodeChecker});
        } else {
            this.mIndexChecker = nodeChecker;
        }
    }

    public void setNodeFilter(NodeChecker nodeChecker) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1568134904")) {
            iSurgeon.surgeon$dispatch("-1568134904", new Object[]{this, nodeChecker});
        } else {
            this.mFilter = nodeChecker;
        }
    }

    public void setPagingMode(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1070160769")) {
            iSurgeon.surgeon$dispatch("-1070160769", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.mPagingMode = i;
        }
    }

    public void start() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "101968467")) {
            iSurgeon.surgeon$dispatch("101968467", new Object[]{this});
            return;
        }
        if (this.mGlobalEventListener == null) {
            this.mGlobalEventListener = new NodeEventListener();
            EventChannelSupport eventChannelSupport = (EventChannelSupport) Module.getInstance().get(EventChannelSupport.class, this.mIdentifier);
            if (eventChannelSupport != null) {
                MessageLog.d("EventChannelSupport", "NodeDataProvider-EventChannelSupport hashCode: " + eventChannelSupport.hashCode() + "mIdentifier: " + this.mIdentifier);
                eventChannelSupport.addEventListener(this.mGlobalEventListener);
            }
        }
    }

    public boolean updateData(List<ContentNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "211058935")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("211058935", new Object[]{this, list})).booleanValue();
        }
        CallContext callContextObtain = CallContext.obtain(this.mIdentifier);
        Iterator<IDataProviderHook> it = this.mDataProviderHooks.iterator();
        while (it.hasNext()) {
            list = it.next().hookBeforePostToScreen(list, callContextObtain);
        }
        return this.mDataManager.updateData(list);
    }

    public NodeDataProvider(String str, IChatInfo iChatInfo, int i, boolean z, Scheduler scheduler) {
        this.mRecallMessageNodeCodeList = new ArrayList();
        this.mFirstFlag = true;
        this.mLoadingDataFlag = false;
        this.mLoadingUnReadDataFlag = false;
        this.sessionListEmpty = true;
        this.messageListEmpty = true;
        this.isMessageMonitor = false;
        this.isSessionMonitor = false;
        this.mLoadingDataType = LoadingDataType.Refreshing;
        this.mMode = 0;
        this.mPagingMode = 0;
        this.countDownTimer = new CountDownTimer(3000L, 1000L) { // from class: com.taobao.message.platform.dataprovider.NodeDataProvider.16
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.os.CountDownTimer
            public void onFinish() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1877783432")) {
                    iSurgeon.surgeon$dispatch("-1877783432", new Object[]{this});
                    return;
                }
                if (NodeDataProvider.this.isSessionMonitor) {
                    if (NodeDataProvider.this.sessionListEmpty) {
                        ImMonitorTrackUtil.commitMonitorFail("im_majorchain_session_page_empty", "SessionPageErrorCode", "SessionPageErrorMsg");
                        return;
                    } else {
                        ImMonitorTrackUtil.commitMonitorSuccess("im_majorchain_session_page_empty");
                        return;
                    }
                }
                if (NodeDataProvider.this.isMessageMonitor) {
                    if (NodeDataProvider.this.messageListEmpty) {
                        ImMonitorTrackUtil.commitMonitorFail("im_majorchain_message_page_empty", "MessagePageErrorCode", "MessagePageErrorMsg");
                    } else {
                        ImMonitorTrackUtil.commitMonitorSuccess("im_majorchain_message_page_empty");
                    }
                }
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1884916778")) {
                    iSurgeon.surgeon$dispatch("-1884916778", new Object[]{this, Long.valueOf(j)});
                }
            }
        };
        MessageLog.d(TAG, TAG);
        this.mIdentifier = str;
        this.mChatInfo = iChatInfo;
        this.mMode = i;
        this.mScheduler = scheduler;
        if (scheduler == null) {
            this.mScheduler = new DefalutScheduler();
        }
        this.mDataProviderHooks = new CopyOnWriteArrayList();
        this.mDataManager = new DataManager(str);
        this.mMergeAccountDataManager = z ? new MergeAccountDataManager(str) : null;
    }

    public void loadMoreV2(GetFinalResultCacheListener<List<MessageWrapper>, Void> getFinalResultCacheListener, boolean z, boolean z2, String str, ImOperationContext imOperationContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2073393023")) {
            iSurgeon.surgeon$dispatch("2073393023", new Object[]{this, getFinalResultCacheListener, Boolean.valueOf(z), Boolean.valueOf(z2), str, imOperationContext});
        } else {
            if (this.mLoadingDataFlag) {
                return;
            }
            this.mLoadingDataFlag = true;
            loadMoreImplV2(getFinalResultCacheListener, z, z2, str, imOperationContext);
        }
    }

    public void notifyDataSetChanged(RefreshToAdapter refreshToAdapter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-815502875")) {
            iSurgeon.surgeon$dispatch("-815502875", new Object[]{this, refreshToAdapter});
        } else {
            this.mDataManager.notifyDataSetChanged(refreshToAdapter);
        }
    }

    public Code getNodeCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2049998533")) {
            return (Code) iSurgeon.surgeon$dispatch("-2049998533", new Object[]{this});
        }
        IChatInfo iChatInfo = this.mChatInfo;
        if (iChatInfo != null) {
            return iChatInfo.getNodeCode();
        }
        if (Env.isDebug()) {
            throw new IllegalStateException("currentNodeId and chatInfo both null");
        }
        return null;
    }
}
