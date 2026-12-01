package com.taobao.message.opensdk.component.msgflow;

import androidx.annotation.CallSuper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.uicommon.model.ChatElement;
import com.taobao.message.uicommon.type.ConversationType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class ChatInfo<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "ChatInfo";
    private HashMap<Long, ChatElement> mChatElements;
    private Code mConversationCode;
    private ConversationType mConversationType;
    private String mDataSourceType;
    private List<GetResultListener> mInvalidateListeners;
    private List<GetResultListener> mListeners;
    private boolean mPrepareFlag;
    private GetResultListener mProxyListener;

    public ChatInfo(ConversationType conversationType, Code code) {
        this(conversationType, code, null);
    }

    public void addInvalidateListener(GetResultListener getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1539336945")) {
            iSurgeon.surgeon$dispatch("1539336945", new Object[]{this, getResultListener});
        } else {
            this.mInvalidateListeners.add(getResultListener);
        }
    }

    public abstract void doGetChatElements(Map<String, List<String>> map, GetResultListener getResultListener);

    public abstract T getChatInfo();

    public Map<Long, ChatElement> getContactMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "856480727") ? (Map) iSurgeon.surgeon$dispatch("856480727", new Object[]{this}) : this.mChatElements;
    }

    public Code getConversationCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2029354201") ? (Code) iSurgeon.surgeon$dispatch("2029354201", new Object[]{this}) : this.mConversationCode;
    }

    public ConversationType getConversationType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-284011915") ? (ConversationType) iSurgeon.surgeon$dispatch("-284011915", new Object[]{this}) : this.mConversationType;
    }

    public final String getDataSourceType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-62649119") ? (String) iSurgeon.surgeon$dispatch("-62649119", new Object[]{this}) : this.mDataSourceType;
    }

    public abstract String getPageName();

    @CallSuper
    public void invalidate() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2075796667")) {
            iSurgeon.surgeon$dispatch("2075796667", new Object[]{this});
            return;
        }
        this.mPrepareFlag = false;
        for (GetResultListener getResultListener : this.mInvalidateListeners) {
            MessageLog.d(TAG, "onDataSuccess listener name:" + getResultListener.getClass().getName() + "time:" + System.currentTimeMillis());
            getResultListener.onSuccess((Object) null, (Object) null);
            MessageLog.d(TAG, "onDataSuccess listener name:" + getResultListener.getClass().getName() + "time:" + System.currentTimeMillis());
        }
    }

    public abstract void onPrepareData(GetResultListener getResultListener);

    public final void prepareData(GetResultListener getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "845673168")) {
            iSurgeon.surgeon$dispatch("845673168", new Object[]{this, getResultListener});
            return;
        }
        MessageLog.d(TAG, "prepareData time:" + System.currentTimeMillis());
        synchronized (this) {
            try {
                if (this.mPrepareFlag) {
                    if (getResultListener != null) {
                        getResultListener.onSuccess(Boolean.TRUE, (Object) null);
                    }
                    return;
                }
                if (getResultListener != null) {
                    this.mListeners.add(getResultListener);
                }
                if (this.mProxyListener == null) {
                    this.mProxyListener = new GetResultListener() { // from class: com.taobao.message.opensdk.component.msgflow.ChatInfo.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        public void onError(String str, String str2, Object obj) {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "1899419176")) {
                                iSurgeon2.surgeon$dispatch("1899419176", new Object[]{this, str, str2, obj});
                                return;
                            }
                            synchronized (ChatInfo.this) {
                                try {
                                    Iterator it = ChatInfo.this.mListeners.iterator();
                                    while (it.hasNext()) {
                                        ((GetResultListener) it.next()).onError(str, str2, obj);
                                    }
                                    ChatInfo.this.mListeners.clear();
                                    ChatInfo.this.mProxyListener = null;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }

                        public void onSuccess(Object obj, Object obj2) {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "-408042539")) {
                                iSurgeon2.surgeon$dispatch("-408042539", new Object[]{this, obj, obj2});
                                return;
                            }
                            synchronized (ChatInfo.this) {
                                try {
                                    MessageLog.d(ChatInfo.TAG, "onDataSuccess time:" + System.currentTimeMillis());
                                    ChatInfo.this.mPrepareFlag = true;
                                    for (GetResultListener getResultListener2 : ChatInfo.this.mListeners) {
                                        MessageLog.d(ChatInfo.TAG, "onDataSuccess listener name:" + getResultListener2.getClass().getName() + "time:" + System.currentTimeMillis());
                                        getResultListener2.onSuccess(obj, obj2);
                                        MessageLog.d(ChatInfo.TAG, "onDataSuccess listener name:" + getResultListener2.getClass().getName() + "time:" + System.currentTimeMillis());
                                    }
                                    ChatInfo.this.mListeners.clear();
                                    ChatInfo.this.mProxyListener = null;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    };
                    MessageLog.d(TAG, "onPrepareData time:" + System.currentTimeMillis());
                    onPrepareData(this.mProxyListener);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void putContacts(HashMap<Long, ChatElement> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1220765953")) {
            iSurgeon.surgeon$dispatch("1220765953", new Object[]{this, map});
        } else {
            this.mChatElements.putAll(map);
        }
    }

    public void removeInvalidateListener(GetResultListener getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "812781840")) {
            iSurgeon.surgeon$dispatch("812781840", new Object[]{this, getResultListener});
        } else {
            this.mInvalidateListeners.remove(getResultListener);
        }
    }

    public void setPrepareData(T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "751067523")) {
            iSurgeon.surgeon$dispatch("751067523", new Object[]{this, t});
        } else {
            this.mPrepareFlag = true;
        }
    }

    public ChatInfo(ConversationType conversationType, Code code, String str) {
        this.mPrepareFlag = false;
        this.mProxyListener = null;
        this.mListeners = new ArrayList();
        this.mInvalidateListeners = new ArrayList();
        this.mChatElements = new HashMap<>();
        this.mConversationType = conversationType;
        this.mConversationCode = code;
        this.mDataSourceType = str;
    }
}
