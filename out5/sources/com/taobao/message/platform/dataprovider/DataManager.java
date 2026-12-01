package com.taobao.message.platform.dataprovider;

import android.text.TextUtils;
import androidx.appcompat.view.menu.a;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.model.MessageWrapper;
import com.taobao.message.common.inter.service.type.FetchType;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.orm_common.model.ChatMessageBody;
import com.taobao.message.platform.convert.MessageWrapperConverter;
import com.taobao.message.platform.init.MessageDataInit;
import com.taobao.message.platform.util.SessionTagsUtil;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.datasource.dataobject.Session;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sf.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DataManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int APPEND_NEW_MODE_ENDIAN = 1;
    public static final int APPEND_NEW_MODE_STRICE = 0;
    public static final int REPLACE_FLAG_DISCARD = 1;
    public static final int REPLACE_FLAG_REMOVE_AND_ADD = 0;
    public static final int REPLACE_FLAG_UPDATE = 2;
    private static final String TAG = "DataManager";
    private int mAppendNewDataMode;
    private String mIdentifier;
    private int mReplaceFlag;
    private ObservableArrayListEx<MessageWrapper> messageWrappersList;
    private ObserverListUIThreadTransformBinder observerListUIThreadTransformBinder;
    boolean reverseFlag;
    private ObservableArrayListEx<ContentNode> mDataList = new ObservableArrayListEx<>();
    private Map<Code, ContentNode> mCode2NodeMap = new HashMap(16);

    /* JADX WARN: Type inference failed for: r0v2, types: [com.taobao.message.platform.dataprovider.ObservableArrayListEx, com.taobao.message.platform.dataprovider.ObservableArrayListEx<com.taobao.message.common.inter.service.model.MessageWrapper>, java.util.List] */
    public DataManager(String str) {
        ?? observableArrayListEx = new ObservableArrayListEx();
        this.messageWrappersList = observableArrayListEx;
        this.reverseFlag = false;
        this.mAppendNewDataMode = 0;
        this.mIdentifier = str;
        ObserverListUIThreadTransformBinder<ContentNode, MessageWrapper> observerListUIThreadTransformBinder = new ObserverListUIThreadTransformBinder<ContentNode, MessageWrapper>(this.mDataList, observableArrayListEx) { // from class: com.taobao.message.platform.dataprovider.DataManager.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.message.platform.dataprovider.ObserverListUIThreadTransformBinder
            public MessageWrapper convert(ContentNode contentNode) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1713716563") ? (MessageWrapper) iSurgeon.surgeon$dispatch("1713716563", new Object[]{this, contentNode}) : MessageWrapperConverter.convert(contentNode, CallContext.obtain(DataManager.this.mIdentifier));
            }
        };
        this.observerListUIThreadTransformBinder = observerListUIThreadTransformBinder;
        this.mDataList.addOnListChangedCallback(observerListUIThreadTransformBinder);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private ContentNode getLastData(NodeChecker nodeChecker) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-368695489")) {
            return (ContentNode) iSurgeon.surgeon$dispatch("-368695489", new Object[]{this, nodeChecker});
        }
        for (int size = this.mDataList.size() - 1; size >= 0; size--) {
            ContentNode contentNode = (ContentNode) this.mDataList.get(size);
            if (nodeChecker == null || nodeChecker.check(contentNode)) {
                return contentNode;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private ContentNode getTopData(NodeChecker nodeChecker) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "573049558")) {
            return (ContentNode) iSurgeon.surgeon$dispatch("573049558", new Object[]{this, nodeChecker});
        }
        for (int i = 0; i < this.mDataList.size(); i++) {
            ContentNode contentNode = (ContentNode) this.mDataList.get(i);
            if (nodeChecker == null || nodeChecker.check(contentNode)) {
                return contentNode;
            }
        }
        return null;
    }

    private void putIndexMap(ContentNode contentNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "38664759")) {
            iSurgeon.surgeon$dispatch("38664759", new Object[]{this, contentNode});
        } else {
            if (contentNode == null) {
                return;
            }
            this.mCode2NodeMap.put(contentNode.getNodeCode(), contentNode);
        }
    }

    private boolean shouldSortDataList(List<ContentNode> list, List<ContentNode> list2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "261735520")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("261735520", new Object[]{this, list, list2})).booleanValue();
        }
        if (list2 != null && !list2.isEmpty() && list != null && !list.isEmpty()) {
            if (list.size() <= 1) {
                ContentNode contentNode = list.get(0);
                ContentNode contentNode2 = this.reverseFlag ? list2.get(0) : (ContentNode) a.a(1, list2);
                long sortKey = contentNode.getSortKey();
                long sortKey2 = contentNode2.getSortKey();
                if (this.reverseFlag) {
                    return ((contentNode.getEntityData() instanceof Session) && (contentNode2.getEntityData() instanceof Session) && TextUtils.equals(((Session) contentNode.getEntityData()).getEntityId(), ((Session) contentNode2.getEntityData()).getEntityId())) ? false : true;
                }
                if (sortKey >= sortKey2) {
                    return false;
                }
            } else {
                if (this.reverseFlag) {
                    return true;
                }
                Collections.sort(list, new Comparator<ContentNode>() { // from class: com.taobao.message.platform.dataprovider.DataManager.3
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // java.util.Comparator
                    public int compare(ContentNode contentNode3, ContentNode contentNode4) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "218532102")) {
                            return ((Integer) iSurgeon2.surgeon$dispatch("218532102", new Object[]{this, contentNode3, contentNode4})).intValue();
                        }
                        if (DataManager.this.reverseFlag) {
                            return contentNode4.getSortKey() >= contentNode3.getSortKey() ? 1 : -1;
                        }
                        return contentNode3.getSortKey() >= contentNode4.getSortKey() ? 1 : -1;
                    }
                });
                if (list.get(0).getSortKey() >= ((ContentNode) a.a(1, list2)).getSortKey()) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean updateData(ContentNode contentNode, List<ContentNode> list) {
        int iIndexOf;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-156671314")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-156671314", new Object[]{this, contentNode, list})).booleanValue();
        }
        if (!this.mCode2NodeMap.containsKey(contentNode.getNodeCode()) || -1 == (iIndexOf = list.indexOf(this.mCode2NodeMap.get(contentNode.getNodeCode())))) {
            return false;
        }
        list.set(iIndexOf, contentNode);
        putIndexMap(contentNode);
        return true;
    }

    private List<ContentNode> updateDataImpl(List<ContentNode> list) {
        int iIndexOf;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "187592790")) {
            return (List) iSurgeon.surgeon$dispatch("187592790", new Object[]{this, list});
        }
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap(16);
        for (ContentNode contentNode : list) {
            if (Env.isDebug() && MessageDataInit.isEnableDeleteMessageInCurrentChat()) {
                MessageLog.i(TAG, "burn-debug updateDataImpl nodeCode=" + contentNode.getNodeCode() + ", dataCode=" + contentNode.getDataCode() + ", contains=" + this.mCode2NodeMap.containsKey(contentNode.getNodeCode()));
            }
            ContentNode contentNode2 = (ContentNode) map.get(contentNode.getNodeCode());
            map.put(contentNode.getNodeCode(), contentNode);
            if (contentNode2 == null || contentNode2 == contentNode || contentNode2.getSortKey() <= contentNode.getSortKey()) {
                if (this.mCode2NodeMap.containsKey(contentNode.getNodeCode())) {
                    if (Env.isDebug() && MessageDataInit.isEnableDeleteMessageInCurrentChat()) {
                        MessageLog.i(TAG, "burn-debug update existing nodeCode=" + contentNode.getNodeCode());
                    }
                    ContentNode contentNode3 = this.mCode2NodeMap.get(contentNode.getNodeCode());
                    putIndexMap(contentNode);
                    if (compare(contentNode3, contentNode) != 0 || (iIndexOf = this.mDataList.indexOf(contentNode3)) <= -1) {
                        this.mDataList.remove(contentNode3);
                        arrayList.remove(contentNode3);
                        arrayList.add(contentNode);
                    } else {
                        this.mDataList.set(iIndexOf, contentNode);
                    }
                } else {
                    if (Env.isDebug() && MessageDataInit.isEnableDeleteMessageInCurrentChat()) {
                        MessageLog.i(TAG, "burn-debug add pending nodeCode=" + contentNode.getNodeCode());
                    }
                    putIndexMap(contentNode);
                    arrayList.add(contentNode);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public boolean addData(List<ContentNode> list, FetchType fetchType) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-666062661")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-666062661", new Object[]{this, list, fetchType})).booleanValue();
        }
        if (list == null || list.size() <= 0) {
            return false;
        }
        if (Env.isDebug() && MessageDataInit.isEnableDeleteMessageInCurrentChat()) {
            MessageLog.i(TAG, "burn-debug addData input size=" + list.size() + ", dataSize=" + this.mDataList.size());
        }
        sortData(list);
        List<ContentNode> listUpdateDataImpl = updateDataImpl(list);
        if (listUpdateDataImpl.size() > 0) {
            if (this.mDataList.size() <= 0) {
                this.mDataList.addAll(listUpdateDataImpl);
            } else {
                ArrayList arrayList = new ArrayList();
                for (ContentNode contentNode : listUpdateDataImpl) {
                    while (i < this.mDataList.size()) {
                        if (compare(contentNode, (ContentNode) this.mDataList.get(i)) <= 0) {
                            this.mDataList.add(i, contentNode);
                            i++;
                            break;
                        }
                        i++;
                    }
                    if (i >= this.mDataList.size()) {
                        arrayList.add(contentNode);
                        i++;
                    }
                }
                if (arrayList.size() > 0) {
                    this.mDataList.addAll(arrayList);
                }
            }
        }
        MessageLog.d(TAG, "addData: " + this.mDataList.size());
        if (Env.isDebug() && MessageDataInit.isEnableDeleteMessageInCurrentChat()) {
            MessageLog.i(TAG, "burn-debug addData result dataSize=" + this.mDataList.size() + ", updateDataSize=" + listUpdateDataImpl.size());
        }
        return true;
    }

    public boolean clearData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1269103964")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1269103964", new Object[]{this})).booleanValue();
        }
        if (Env.isDebug() && MessageDataInit.isEnableDeleteMessageInCurrentChat()) {
            MessageLog.i(TAG, "burn-debug clearData dataSize=" + this.mDataList.size());
        }
        ObservableArrayListEx<ContentNode> observableArrayListEx = this.mDataList;
        if (observableArrayListEx != null) {
            observableArrayListEx.clear();
        }
        Map<Code, ContentNode> map = this.mCode2NodeMap;
        if (map != null) {
            map.clear();
        }
        return true;
    }

    public int compare(ContentNode contentNode, ContentNode contentNode2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-472867017")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-472867017", new Object[]{this, contentNode, contentNode2})).intValue();
        }
        if (contentNode.getSortKey() == contentNode2.getSortKey()) {
            if ((contentNode.getEntityData() instanceof Message) && (contentNode2.getEntityData() instanceof Message)) {
                Message message = (Message) contentNode.getEntityData();
                Message message2 = (Message) contentNode2.getEntityData();
                int templateType = (message == null || message.getBody() == null || !(message.getBody() instanceof ChatMessageBody)) ? -1 : ((ChatMessageBody) message.getBody()).getTemplateType();
                int templateType2 = (message2 == null || message2.getBody() == null || !(message2.getBody() instanceof ChatMessageBody)) ? -1 : ((ChatMessageBody) message2.getBody()).getTemplateType();
                if (templateType == 2) {
                    return 1;
                }
                if (templateType2 == 2) {
                    return -1;
                }
            }
            return 0;
        }
        if (!this.reverseFlag) {
            return contentNode.getSortKey() > contentNode2.getSortKey() ? 1 : -1;
        }
        if ((contentNode.getEntityData() instanceof Session) && (contentNode2.getEntityData() instanceof Session)) {
            Session session = (Session) contentNode.getEntityData();
            Session session2 = (Session) contentNode2.getEntityData();
            boolean zIsStickyAccount = SessionTagsUtil.isStickyAccount(session);
            boolean zIsStickyAccount2 = SessionTagsUtil.isStickyAccount(session2);
            if (zIsStickyAccount && zIsStickyAccount2) {
                return contentNode2.getSortKey() > contentNode.getSortKey() ? 1 : -1;
            }
            if (zIsStickyAccount) {
                return -1;
            }
            if (zIsStickyAccount2) {
                return 1;
            }
        }
        return contentNode2.getSortKey() > contentNode.getSortKey() ? 1 : -1;
    }

    public ContentNode getData(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1275595765") ? (ContentNode) iSurgeon.surgeon$dispatch("-1275595765", new Object[]{this, code}) : this.mCode2NodeMap.get(code);
    }

    public int getDataCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-197919017") ? ((Integer) iSurgeon.surgeon$dispatch("-197919017", new Object[]{this})).intValue() : this.mDataList.size();
    }

    public k<MessageWrapper> getDataList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1313284081") ? (k) iSurgeon.surgeon$dispatch("-1313284081", new Object[]{this}) : this.messageWrappersList;
    }

    public ContentNode getNewData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1627788112") ? (ContentNode) iSurgeon.surgeon$dispatch("-1627788112", new Object[]{this}) : getNewData(null);
    }

    public k<ContentNode> getNodeList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-827483465") ? (k) iSurgeon.surgeon$dispatch("-827483465", new Object[]{this}) : this.mDataList;
    }

    public ContentNode getOldData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1144527369") ? (ContentNode) iSurgeon.surgeon$dispatch("-1144527369", new Object[]{this}) : getOldData(null);
    }

    public boolean isEmpty() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1659794184")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1659794184", new Object[]{this})).booleanValue();
        }
        ObservableArrayList observableArrayList = this.mDataList;
        if (observableArrayList != null) {
            observableArrayList.isEmpty();
        }
        return true;
    }

    public void notifyDataSetChanged(RefreshToAdapter refreshToAdapter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "583245831")) {
            iSurgeon.surgeon$dispatch("583245831", new Object[]{this, refreshToAdapter});
        } else {
            this.observerListUIThreadTransformBinder.notifyDataSetChanged(refreshToAdapter);
        }
    }

    public void removeData(int i) {
        ContentNode contentNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2113161442")) {
            iSurgeon.surgeon$dispatch("-2113161442", new Object[]{this, Integer.valueOf(i)});
        } else {
            if (i < 0 || i >= this.mDataList.size() || (contentNode = (ContentNode) this.mDataList.remove(i)) == null) {
                return;
            }
            this.mCode2NodeMap.remove(contentNode.getNodeCode());
        }
    }

    public void replaceFlag(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-657213172")) {
            iSurgeon.surgeon$dispatch("-657213172", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.mReplaceFlag = i;
        }
    }

    public void reverse(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1848933759")) {
            iSurgeon.surgeon$dispatch("1848933759", new Object[]{this, Boolean.valueOf(z)});
        } else {
            if (!this.mDataList.isEmpty()) {
                throw new RuntimeException("Stub!");
            }
            this.reverseFlag = z;
        }
    }

    public void setAppendNewMode(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1281308553")) {
            iSurgeon.surgeon$dispatch("-1281308553", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.mAppendNewDataMode = i;
        }
    }

    public void sortData(List<ContentNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2141584228")) {
            iSurgeon.surgeon$dispatch("-2141584228", new Object[]{this, list});
        } else {
            Collections.sort(list, new Comparator<ContentNode>() { // from class: com.taobao.message.platform.dataprovider.DataManager.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // java.util.Comparator
                public int compare(ContentNode contentNode, ContentNode contentNode2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon2, "737824389") ? ((Integer) iSurgeon2.surgeon$dispatch("737824389", new Object[]{this, contentNode, contentNode2})).intValue() : DataManager.this.compare(contentNode, contentNode2);
                }
            });
        }
    }

    public ContentNode getNewData(NodeChecker nodeChecker) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-348055903")) {
            return (ContentNode) iSurgeon.surgeon$dispatch("-348055903", new Object[]{this, nodeChecker});
        }
        return this.reverseFlag ? getTopData(nodeChecker) : getLastData(nodeChecker);
    }

    public ContentNode getOldData(NodeChecker nodeChecker) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-912395096")) {
            return (ContentNode) iSurgeon.surgeon$dispatch("-912395096", new Object[]{this, nodeChecker});
        }
        return this.reverseFlag ? getLastData(nodeChecker) : getTopData(nodeChecker);
    }

    private int removeData(Code code, List<ContentNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "333492474")) {
            return ((Integer) iSurgeon.surgeon$dispatch("333492474", new Object[]{this, code, list})).intValue();
        }
        if (!this.mCode2NodeMap.containsKey(code)) {
            if (!MessageDataInit.isEnableDeleteMessageInCurrentChat()) {
                return -1;
            }
            for (int i = 0; i < list.size(); i++) {
                try {
                    ContentNode contentNode = list.get(i);
                    if (contentNode != null && code != null && code.equals(contentNode.getNodeCode())) {
                        list.remove(i);
                        this.mCode2NodeMap.remove(contentNode.getNodeCode());
                        return i;
                    }
                } catch (Exception e) {
                    if (!Env.isDebug() || !MessageDataInit.isEnableDeleteMessageInCurrentChat()) {
                        return -1;
                    }
                    MessageLog.e(TAG, "burn-debug fallback remove error, nodeCode=" + code + ", msg=" + e.getMessage());
                    return -1;
                }
            }
            return -1;
        }
        int iIndexOf = list.indexOf(this.mCode2NodeMap.remove(code));
        if (iIndexOf >= 0 && iIndexOf < list.size()) {
            list.remove(iIndexOf);
        }
        return iIndexOf;
    }

    public boolean updateData(List<ContentNode> list) {
        boolean z;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1448906347")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1448906347", new Object[]{this, list})).booleanValue();
        }
        if (list == null || list.size() == 0) {
            return false;
        }
        if (Env.isDebug() && MessageDataInit.isEnableDeleteMessageInCurrentChat()) {
            MessageLog.i(TAG, "burn-debug updateData input size=" + list.size() + ", dataSize=" + this.mDataList.size());
        }
        Iterator<ContentNode> it = list.iterator();
        loop0: while (true) {
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                z = z || updateData(it.next(), this.mDataList);
            }
        }
        MessageLog.d(TAG, "updateData: " + this.mDataList.size());
        if (Env.isDebug() && MessageDataInit.isEnableDeleteMessageInCurrentChat()) {
            StringBuilder sbA = g.a("burn-debug updateData result changed=", ", dataSize=", z);
            sbA.append(this.mDataList.size());
            MessageLog.i(TAG, sbA.toString());
        }
        return z;
    }

    public boolean removeData(List<Code> list) {
        boolean z;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-86691974")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-86691974", new Object[]{this, list})).booleanValue();
        }
        Iterator<Code> it = list.iterator();
        while (true) {
            while (true) {
                if (it.hasNext()) {
                    Code next = it.next();
                    if (Env.isDebug() && MessageDataInit.isEnableDeleteMessageInCurrentChat()) {
                        MessageLog.i(TAG, "burn-debug remove nodeCode=" + next + ", contains=" + this.mCode2NodeMap.containsKey(next));
                    }
                    int iRemoveData = removeData(next, this.mDataList);
                    if (Env.isDebug() && MessageDataInit.isEnableDeleteMessageInCurrentChat()) {
                        MessageLog.i(TAG, "burn-debug remove result nodeCode=" + next + ", index=" + iRemoveData);
                    }
                    z = z || iRemoveData >= 0;
                } else {
                    MessageLog.d(TAG, "removeData..." + this.mDataList.size() + " wrapperMessageList: " + this.messageWrappersList.size());
                    return z;
                }
            }
        }
    }
}
