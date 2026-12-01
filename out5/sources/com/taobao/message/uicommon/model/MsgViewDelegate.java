package com.taobao.message.uicommon.model;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.uicommon.listener.EventListener;
import gn1.h;
import java.util.ArrayList;
import java.util.List;
import kp1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class MsgViewDelegate<Content, VH extends h> implements MessageViewInfoProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private Host mHost;
    private final String TAG = "MessageView";
    private List<EventListener> mListeners = new ArrayList();

    public interface Host {
        int allocateType();

        Context getViewContext();
    }

    private static void setItemViewHeight(View view, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "432223303")) {
            iSurgeon.surgeon$dispatch("432223303", new Object[]{view, Integer.valueOf(i)});
            return;
        }
        RecyclerView.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RecyclerView.LayoutParams(-1, i);
        } else if (((ViewGroup.LayoutParams) layoutParams).height == i) {
            return;
        }
        ((ViewGroup.LayoutParams) layoutParams).height = i;
        view.setLayoutParams(layoutParams);
    }

    public void addListener(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1483747593")) {
            iSurgeon.surgeon$dispatch("1483747593", new Object[]{this, eventListener});
        } else {
            this.mListeners.add(eventListener);
        }
    }

    @Nullable
    public Host getHost() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-309462256") ? (Host) iSurgeon.surgeon$dispatch("-309462256", new Object[]{this}) : this.mHost;
    }

    public List<EventListener> getListenerList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1402681784") ? (List) iSurgeon.surgeon$dispatch("1402681784", new Object[]{this}) : this.mListeners;
    }

    @Override // com.taobao.message.uicommon.model.MessageViewInfoProvider
    public String getRenderType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "151980111") ? (String) iSurgeon.surgeon$dispatch("151980111", new Object[]{this}) : "native";
    }

    public abstract int getType(MessageVO<Content> messageVO, int i);

    public void handleBurnableMessage(VH vh, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-137930445")) {
            iSurgeon.surgeon$dispatch("-137930445", new Object[]{this, vh, Boolean.valueOf(z)});
        } else if (z) {
            ((RecyclerView.ViewHolder) vh).itemView.setVisibility(8);
            setItemViewHeight(((RecyclerView.ViewHolder) vh).itemView, 0);
        } else {
            ((RecyclerView.ViewHolder) vh).itemView.setVisibility(0);
            setItemViewHeight(((RecyclerView.ViewHolder) vh).itemView, -2);
        }
    }

    public boolean isObserveAttachStateTrace(MessageVO messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "861739604")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("861739604", new Object[]{this, messageVO})).booleanValue();
        }
        return false;
    }

    public abstract boolean isSupportType(@NonNull MessageVO messageVO);

    public abstract void onBindMessageVOList(List<MessageVO> list);

    public void onBindViewHolder(VH vh, MessageVO<Content> messageVO, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "792825539")) {
            iSurgeon.surgeon$dispatch("792825539", new Object[]{this, vh, messageVO, Integer.valueOf(i)});
            return;
        }
        try {
            a.u(messageVO, getRenderType());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onCreate(@NonNull Host host) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1540721909")) {
            iSurgeon.surgeon$dispatch("-1540721909", new Object[]{this, host});
        } else {
            this.mHost = host;
        }
    }

    public abstract VH onCreateViewHolder(@NonNull ViewGroup viewGroup, int i);

    public void onDestory() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-811732286")) {
            iSurgeon.surgeon$dispatch("-811732286", new Object[]{this});
        } else {
            this.mHost = null;
            this.mListeners.clear();
        }
    }

    public void removeAllListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1574247206")) {
            iSurgeon.surgeon$dispatch("1574247206", new Object[]{this});
        } else {
            this.mListeners.clear();
        }
    }

    public void removeListener(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-320985790")) {
            iSurgeon.surgeon$dispatch("-320985790", new Object[]{this, eventListener});
        } else {
            this.mListeners.remove(eventListener);
        }
    }
}
