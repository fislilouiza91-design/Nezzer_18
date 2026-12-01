package zm1;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.os.z;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.MessageFlowWidget;
import com.lazada.msg.ui.component.messageflow.message.ahe.PageStageRecorder;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.opensdk.component.msgflow.HiddenMessageProcessor;
import com.taobao.message.uicommon.model.MessageVO;
import com.taobao.message.uicommon.model.MsgViewDelegate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends RecyclerView.Adapter<gn1.h> implements MsgViewDelegate.Host {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public MessageFlowWidget.b b;
    public final Context g;
    public x0 i;
    public com.lazada.msg.ui.component.messageflow.message.ahe.i j;

    @NonNull
    public final PageStageRecorder k;
    public final HiddenMessageProcessor m;
    public int c = -1;
    public final HashMap f = new HashMap();
    public List<MessageVO> a = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public int h = 0;
    public boolean l = true;

    public c(@NonNull Context context, @NonNull PageStageRecorder pageStageRecorder, @NonNull HiddenMessageProcessor hiddenMessageProcessor) {
        this.g = context;
        this.k = pageStageRecorder;
        this.m = hiddenMessageProcessor;
    }

    public final int allocateType() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-931250601")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-931250601", new Object[]{this})).intValue();
        }
        int i = this.c + 1;
        this.c = i;
        MessageFlowWidget.b bVar = this.b;
        if (bVar != null) {
            bVar.a(i);
        }
        return this.c;
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1849296136")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1849296136", new Object[]{this})).intValue();
        }
        List<MessageVO> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public final long getItemId(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "205901452") ? ((Long) iSurgeon.surgeon$dispatch("205901452", new Object[]{this, Integer.valueOf(i)})).longValue() : i;
    }

    public final int getItemViewType(int i) throws Exception {
        String strQ;
        boolean zIsSupportType;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1245526959")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1245526959", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        if (this.a.size() <= i) {
            return -1;
        }
        MessageVO messageVO = this.a.get(i);
        ISurgeon iSurgeon2 = $surgeonFlag;
        MsgViewDelegate msgViewDelegate = null;
        if (InstrumentAPI.support(iSurgeon2, "-1856802536")) {
            strQ = (String) iSurgeon2.surgeon$dispatch("-1856802536", new Object[]{this, messageVO, Integer.valueOf(i)});
        } else {
            HashMap map = this.f;
            if (map.containsKey(messageVO)) {
                strQ = (String) map.get(messageVO);
            } else if (this.a == null) {
                strQ = null;
            } else if (this.h == 0) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "64921889")) {
                    strQ = (String) iSurgeon3.surgeon$dispatch("64921889", new Object[]{this, messageVO, Integer.valueOf(i)});
                } else {
                    if (this.a.size() < 2 || i == 0) {
                        strQ = q(messageVO.strTime);
                    } else {
                        MessageVO messageVO2 = this.a.get(i - 1);
                        strQ = (messageVO2 == null || Math.abs((messageVO.time - messageVO2.time) / 300000) >= 1) ? q(messageVO.strTime) : null;
                    }
                    map.put(messageVO, strQ);
                }
            } else {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "2122919307")) {
                    strQ = (String) iSurgeon4.surgeon$dispatch("2122919307", new Object[]{this, messageVO});
                } else {
                    strQ = q(messageVO.strTime);
                    map.put(messageVO, strQ);
                }
            }
        }
        messageVO.formatTime = strQ;
        int type = -1;
        for (MsgViewDelegate msgViewDelegate2 : this.d) {
            try {
                if (msgViewDelegate2 instanceof com.lazada.msg.ui.component.messageflow.message.ahe.d) {
                    ((com.lazada.msg.ui.component.messageflow.message.ahe.d) msgViewDelegate2).b(this.i, this.j);
                }
                zIsSupportType = msgViewDelegate2.isSupportType(messageVO);
            } catch (Exception e) {
                MessageLog.e("MessageFlowAdapter", e.getMessage());
                if (Env.isDebug()) {
                    throw e;
                }
                MessageLog.e("MessageFlowAdapter", "getItemViewType exception:" + e);
                zIsSupportType = false;
            }
            if (zIsSupportType) {
                try {
                    type = msgViewDelegate2.getType(messageVO, i);
                } catch (Exception e2) {
                    MessageLog.e("MessageFlowAdapter", e2.getMessage());
                    if (Env.isDebug()) {
                        throw e2;
                    }
                    MessageLog.e("MessageFlowAdapter", "getItemViewType exception:" + e2);
                }
                msgViewDelegate = msgViewDelegate2;
                if (type != -1) {
                    break;
                }
            }
        }
        if (msgViewDelegate != null && type >= 0) {
            this.e.put(Integer.valueOf(type), msgViewDelegate);
        }
        return type;
    }

    public final Context getViewContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1746632769") ? (Context) iSurgeon.surgeon$dispatch("-1746632769", new Object[]{this}) : this.g;
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws Exception {
        gn1.h hVar = (gn1.h) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1449568399")) {
            iSurgeon.surgeon$dispatch("1449568399", new Object[]{this, hVar, Integer.valueOf(i)});
            return;
        }
        MessageVO messageVO = this.a.get(i);
        if (Env.isDebug()) {
            MessageLog.d("MessageFlowAdapter", "[onBindViewHolder] type:" + hVar.getItemViewType() + " position:" + i);
        }
        MsgViewDelegate msgViewDelegateS = hVar.S();
        if (msgViewDelegateS != null) {
            try {
                boolean zIsBurnableHiddenMessage = this.m.isBurnableHiddenMessage(messageVO);
                if (!zIsBurnableHiddenMessage) {
                    msgViewDelegateS.onBindMessageVOList(this.a);
                    msgViewDelegateS.onBindViewHolder(hVar, messageVO, i);
                }
                msgViewDelegateS.handleBurnableMessage(hVar, zIsBurnableHiddenMessage);
            } catch (Exception e) {
                MessageLog.e("MessageFlowAdapter", e.getMessage());
                if (Env.isDebug()) {
                    throw e;
                }
            }
        } else {
            if (Env.isDebug()) {
                throw new RuntimeException("onBindViewHolder is null, type: " + hVar.getItemViewType());
            }
            MessageLog.e("MessageFlowAdapter", "onBindViewHolder is null, type: " + hVar.getItemViewType());
        }
        if (this.l) {
            PageStageRecorder pageStageRecorder = this.k;
            pageStageRecorder.updateRenderEnd();
            pageStageRecorder.updatePageInteraction();
        }
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1545151879")) {
            return (gn1.h) iSurgeon.surgeon$dispatch("1545151879", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        if (Env.isDebug()) {
            MessageLog.d("MessageFlowAdapter", "[onCreateViewHolder] type:" + i);
            int i2 = z.a;
            z.a.a("createViewHolder");
        }
        MsgViewDelegate msgViewDelegate = (MsgViewDelegate) this.e.get(Integer.valueOf(i));
        if (msgViewDelegate != null) {
            try {
                return msgViewDelegate.onCreateViewHolder(viewGroup, i);
            } catch (Exception e) {
                MessageLog.e("MessageFlowAdapter", e.getMessage());
                if (Env.isDebug()) {
                    throw e;
                }
                return null;
            }
        }
        if (Env.isDebug()) {
            throw new RuntimeException(androidx.appcompat.view.menu.c.a(i, "onCreateViewHolder is null, type: "));
        }
        MessageLog.e("MessageFlowAdapter", "onCreateViewHolder is null, type: " + i);
        return null;
    }

    public final void onViewAttachedToWindow(@NonNull RecyclerView.ViewHolder viewHolder) {
        gn1.h hVar = (gn1.h) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "863541690")) {
            iSurgeon.surgeon$dispatch("863541690", new Object[]{this, hVar});
            return;
        }
        super.onViewAttachedToWindow(hVar);
        MessageLog.d("MessageFlowAdapter", "onViewAttachedToWindow, pos:" + hVar.getAdapterPosition());
        hVar.z();
    }

    public final void onViewDetachedFromWindow(@NonNull RecyclerView.ViewHolder viewHolder) {
        gn1.h hVar = (gn1.h) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-815788617")) {
            iSurgeon.surgeon$dispatch("-815788617", new Object[]{this, hVar});
            return;
        }
        super.onViewDetachedFromWindow(hVar);
        MessageLog.d("MessageFlowAdapter", "onViewDetachedFromWindow, pos:" + hVar.getAdapterPosition());
        hVar.J();
    }

    public final void p(MsgViewDelegate msgViewDelegate) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "658386560")) {
            iSurgeon.surgeon$dispatch("658386560", new Object[]{this, msgViewDelegate});
        } else {
            this.d.add(0, msgViewDelegate);
            msgViewDelegate.onCreate(this);
        }
    }

    public final String q(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1151311871")) {
            return (String) iSurgeon.surgeon$dispatch("-1151311871", new Object[]{this, str});
        }
        if (str != null && str.startsWith("Yesterday")) {
            str.replace("Yesterday", Env.getApplication().getResources().getString(2131889111));
        }
        return str;
    }

    public final void s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1220590523")) {
            iSurgeon.surgeon$dispatch("1220590523", new Object[]{this});
            return;
        }
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ((MsgViewDelegate) it.next()).onDestory();
        }
    }

    public final List<MessageVO> t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "654401848") ? (List) iSurgeon.surgeon$dispatch("654401848", new Object[]{this}) : this.a;
    }

    public final void u() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1639101940")) {
            iSurgeon.surgeon$dispatch("-1639101940", new Object[]{this});
        } else {
            this.l = false;
        }
    }

    public final void v(MsgViewDelegate msgViewDelegate) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-948179575")) {
            iSurgeon.surgeon$dispatch("-948179575", new Object[]{this, msgViewDelegate});
        } else {
            msgViewDelegate.onDestory();
            this.d.remove(msgViewDelegate);
        }
    }

    public final void w(x0 x0Var, com.lazada.msg.ui.component.messageflow.message.ahe.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1656389964")) {
            iSurgeon.surgeon$dispatch("1656389964", new Object[]{this, x0Var, iVar});
        } else {
            this.i = x0Var;
            this.j = iVar;
        }
    }

    public final void x(List<MessageVO> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1441480300")) {
            iSurgeon.surgeon$dispatch("-1441480300", new Object[]{this, list});
        } else {
            this.a = list;
        }
    }

    public final void y(MessageFlowWidget.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2095528229")) {
            iSurgeon.surgeon$dispatch("-2095528229", new Object[]{this, bVar});
        } else {
            this.b = bVar;
        }
    }

    public final void z(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2069759962")) {
            iSurgeon.surgeon$dispatch("-2069759962", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.h = i;
        }
    }
}
