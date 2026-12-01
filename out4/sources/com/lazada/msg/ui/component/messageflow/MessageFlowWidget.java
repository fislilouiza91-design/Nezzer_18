package com.lazada.msg.ui.component.messageflow;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import androidx.databinding.k;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.AHEEngineConfig;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.emojirain.EmojiRainViewNew;
import com.lazada.msg.ui.component.messageflow.message.ahe.PageStageRecorder;
import com.lazada.msg.ui.component.messageflow.message.ahe.handler.AHEImFoucsTapEventHandler;
import com.lazada.msg.ui.component.messageflow.message.ahe.handler.AHEImMsgItemExpEventHandler;
import com.lazada.msg.ui.component.messageflow.message.ahe.handler.AHEImMsgItemScrollEventHandler;
import com.lazada.msg.ui.component.messageflow.message.ahe.handler.AHEImOrderConfirmTapEventHandler;
import com.lazada.msg.ui.component.messageflow.message.ahe.handler.AHEImTapEventHandler;
import com.lazada.msg.ui.component.messageflow.message.ahe.handler.AHEImTapMtopJumpEventHandler;
import com.lazada.msg.ui.component.messageflow.message.ahe.handler.AHEImUpdateLocalDataEventHandler;
import com.lazada.msg.ui.component.messageflow.message.ahe.handler.AHEMtopAndJumpXMEventHandler;
import com.lazada.msg.ui.fragment.MessageListFragment;
import com.lazada.msg.ui.util.e0;
import com.lazada.msg.ui.util.g0;
import com.lazada.msg.ui.util.o;
import com.lazada.msg.ui.util.o0;
import com.lazada.msg.ui.util.u;
import com.lazada.msg.ui.view.refresh.SwipyRefreshLayout;
import com.lazada.msg.ui.view.refresh.SwipyRefreshLayoutDirection;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.model.pdo.ConversationDO;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.opensdk.component.msgflow.HiddenMessageProcessor;
import com.taobao.message.opensdk.component.msgflow.MessageFlowConverter;
import com.taobao.message.opensdk.component.msgflow.MessageFlowView;
import com.taobao.message.opensdk.component.msgflow.QueryMsgExtraResp;
import com.taobao.message.opensdk.component.msgflow.message.MessageContentConverter;
import com.taobao.message.opensdk.widget.shimmer.IShimmerLoadingView;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.MessageVO;
import com.taobao.message.uicommon.model.MsgViewDelegate;
import com.taobao.uikit.feature.view.TRecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import zm1.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MessageFlowWidget extends FrameLayout implements MessageFlowView, IShimmerLoadingView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static i sMessageViewEventHandler;
    public TRecyclerView a;
    public LinearLayoutManager b;
    public SwipyRefreshLayout c;
    public zm1.c d;
    public EventListener e;
    public boolean f;
    public final AtomicBoolean g;
    public final MessageFlowConverter h;
    public WeakReference<MessageListFragment> i;
    public boolean j;
    public EmojiRainViewNew k;
    public ConversationDO l;
    public ProgressDialog m;
    public x0 n;
    public com.lazada.msg.ui.component.messageflow.message.ahe.i o;
    public String p;
    public o0 q;
    public PageStageRecorder r;
    public final HiddenMessageProcessor s;
    public final zm1.a t;
    public final boolean u;
    public final d v;
    public final HashMap w;

    public class a implements SwipyRefreshLayout.h {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // com.lazada.msg.ui.view.refresh.SwipyRefreshLayout.h
        public final void a(SwipyRefreshLayoutDirection swipyRefreshLayoutDirection) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "888101057")) {
                iSurgeon.surgeon$dispatch("888101057", new Object[]{this, swipyRefreshLayoutDirection});
                return;
            }
            Event event = new Event("list_pull");
            MessageFlowWidget messageFlowWidget = MessageFlowWidget.this;
            messageFlowWidget.e.onEvent(event);
            messageFlowWidget.showLoadMoreView();
        }
    }

    public class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final void a(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-783777361")) {
                iSurgeon.surgeon$dispatch("-783777361", new Object[]{this, Integer.valueOf(i)});
                return;
            }
            MessageFlowWidget messageFlowWidget = MessageFlowWidget.this;
            if (messageFlowWidget.a == null || messageFlowWidget.a.getRecycledViewPool() == null) {
                return;
            }
            messageFlowWidget.a.getRecycledViewPool().setMaxRecycledViews(i, 20);
        }
    }

    public class c implements d5.g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        public final void onNotificationListener(d5.c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2137519968")) {
                iSurgeon.surgeon$dispatch("2137519968", new Object[]{this, cVar});
                return;
            }
            MessageFlowWidget messageFlowWidget = MessageFlowWidget.this;
            Fragment fragment = (Fragment) messageFlowWidget.i.get();
            com.lazada.msg.ui.component.messageflow.message.ahe.h hVar = null;
            if (fragment != null) {
                FragmentActivity activity = fragment.getActivity();
                if (activity instanceof com.lazada.msg.ui.component.messageflow.message.ahe.h) {
                    hVar = (com.lazada.msg.ui.component.messageflow.message.ahe.h) activity;
                }
            }
            if (hVar != null) {
                ArrayList arrayList = cVar.a;
                if (arrayList != null) {
                    hVar.downloadSuccess(arrayList);
                }
                ArrayList arrayList2 = cVar.b;
                if (arrayList2 != null) {
                    hVar.downloadFailed(arrayList2);
                }
            }
            messageFlowWidget.notifyDataSetChanged(true);
        }
    }

    public class d extends k.a<k<MessageVO>> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1325608023")) {
                iSurgeon.surgeon$dispatch("-1325608023", new Object[]{this});
                return;
            }
            MessageFlowWidget messageFlowWidget = MessageFlowWidget.this;
            if (!messageFlowWidget.u || messageFlowWidget.d == null) {
                return;
            }
            messageFlowWidget.d.notifyDataSetChanged();
        }

        public final void onChanged(k<MessageVO> kVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1183686373")) {
                iSurgeon.surgeon$dispatch("-1183686373", new Object[]{this, kVar});
            } else {
                a();
            }
        }

        public final void onItemRangeChanged(k<MessageVO> kVar, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2135045115")) {
                iSurgeon.surgeon$dispatch("-2135045115", new Object[]{this, kVar, Integer.valueOf(i), Integer.valueOf(i2)});
            } else {
                a();
            }
        }

        public final void onItemRangeInserted(k<MessageVO> kVar, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-553842647")) {
                iSurgeon.surgeon$dispatch("-553842647", new Object[]{this, kVar, Integer.valueOf(i), Integer.valueOf(i2)});
            } else {
                a();
            }
        }

        public final void onItemRangeMoved(k<MessageVO> kVar, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2121582017")) {
                iSurgeon.surgeon$dispatch("-2121582017", new Object[]{this, kVar, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            } else {
                a();
            }
        }

        public final void onItemRangeRemoved(k<MessageVO> kVar, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "386575025")) {
                iSurgeon.surgeon$dispatch("386575025", new Object[]{this, kVar, Integer.valueOf(i), Integer.valueOf(i2)});
            } else {
                a();
            }
        }
    }

    public class e extends RecyclerView.OnScrollListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public int a = -1;

        public e() {
        }

        public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1158033146")) {
                iSurgeon.surgeon$dispatch("-1158033146", new Object[]{this, recyclerView, Integer.valueOf(i)});
                return;
            }
            super.onScrollStateChanged(recyclerView, i);
            MessageFlowWidget messageFlowWidget = MessageFlowWidget.this;
            if (i != 0) {
                if (i != 1 || messageFlowWidget.r == null) {
                    return;
                }
                messageFlowWidget.r.markRecordFinish();
                return;
            }
            if (messageFlowWidget.getFirstVisiblePosition() == 0 && !messageFlowWidget.g.get() && messageFlowWidget.d != null && messageFlowWidget.d.getItemCount() > 0 && this.a <= 0) {
                messageFlowWidget.e.onEvent(new Event("list_pull"));
                messageFlowWidget.g.compareAndSet(false, true);
                messageFlowWidget.showLoadMoreView();
            }
            if (messageFlowWidget.d == null || messageFlowWidget.getLastVisiblePostion() != messageFlowWidget.d.getItemCount() - 1) {
                return;
            }
            messageFlowWidget.e.onEvent(new Event("list_scroll_to_bottom"));
        }

        public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1327286361")) {
                iSurgeon.surgeon$dispatch("1327286361", new Object[]{this, recyclerView, Integer.valueOf(i), Integer.valueOf(i2)});
                return;
            }
            Event event = new Event("list_scrolled");
            event.object = null;
            event.arg0 = Integer.valueOf(i);
            event.arg1 = Integer.valueOf(i2);
            MessageFlowWidget.this.e.onEvent(event);
            this.a = i2;
        }
    }

    public class f implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-668250249")) {
                iSurgeon.surgeon$dispatch("-668250249", new Object[]{this});
            } else {
                MessageFlowWidget.this.c.setRefreshing(false);
            }
        }
    }

    public class g implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ List a;

        public g(List list) {
            this.a = list;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1819262584")) {
                iSurgeon.surgeon$dispatch("1819262584", new Object[]{this});
            } else {
                MessageFlowWidget.this.k.startAnim(this.a);
            }
        }
    }

    public class h implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ List a;

        public h(List list) {
            this.a = list;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "11808121")) {
                iSurgeon.surgeon$dispatch("11808121", new Object[]{this});
            } else {
                MessageFlowWidget.this.k.startAnim(this.a);
            }
        }
    }

    public MessageFlowWidget(Context context) {
        super(context);
        new AtomicInteger(-1);
        this.g = new AtomicBoolean();
        this.h = new MessageFlowConverter(false);
        this.j = false;
        this.p = null;
        this.s = new HiddenMessageProcessor();
        this.t = new zm1.a();
        this.u = o.a();
        this.v = new d();
        this.w = new HashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getFirstVisiblePosition() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1983131458") ? ((Integer) iSurgeon.surgeon$dispatch("1983131458", new Object[]{this})).intValue() : this.a.getChildAdapterPosition(this.a.getChildAt(getHeaderViewsCount()));
    }

    private int getFooterViewsCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-90767407")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-90767407", new Object[]{this})).intValue();
        }
        return 0;
    }

    private int getHeaderViewsCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1708190751")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1708190751", new Object[]{this})).intValue();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLastVisiblePostion() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1879766783")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1879766783", new Object[]{this})).intValue();
        }
        TRecyclerView tRecyclerView = this.a;
        return this.a.getChildAdapterPosition(tRecyclerView.getChildAt((tRecyclerView.getChildCount() - 1) - getFooterViewsCount()));
    }

    public final void a(o0 o0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1501092176")) {
            iSurgeon.surgeon$dispatch("-1501092176", new Object[]{this, o0Var});
            return;
        }
        x0 x0Var = new x0(new AHEEngineConfig.a("AE_IM").a());
        this.n = x0Var;
        nn1.a.a(x0Var);
        this.o = new com.lazada.msg.ui.component.messageflow.message.ahe.i(this.n);
        this.n.o(new c());
        this.n.n(AHEImMsgItemScrollEventHandler.DX_EVENT_IMMSGITEMSCROLL, new AHEImMsgItemScrollEventHandler(o0Var, this.p));
        this.n.n(AHEImMsgItemExpEventHandler.DX_EVENT_IMMSGITEMEXP, new AHEImMsgItemExpEventHandler(o0Var, this.p));
        this.n.n(AHEImTapEventHandler.DX_EVENT_IMTAP, new AHEImTapEventHandler(this.p));
        this.n.n(AHEImOrderConfirmTapEventHandler.DX_EVENT_IMORDERCONFIRMTAP, new AHEImOrderConfirmTapEventHandler(this.p));
        this.n.n(AHEImFoucsTapEventHandler.DX_EVENT_IMFOUCSTAP, new AHEImFoucsTapEventHandler(this.p));
        AHEImTapMtopJumpEventHandler aHEImTapMtopJumpEventHandler = new AHEImTapMtopJumpEventHandler(this.p);
        WeakReference<MessageListFragment> weakReference = this.i;
        u uVar = new u();
        uVar.a = weakReference;
        aHEImTapMtopJumpEventHandler.addEventListener(uVar);
        this.n.n(AHEImTapMtopJumpEventHandler.DX_EVENT_IM_DX_TAP_MTOP_JUMP, aHEImTapMtopJumpEventHandler);
        this.n.n(AHEMtopAndJumpXMEventHandler.AHE_EVENT_MTOPANDJUMPXM, new AHEMtopAndJumpXMEventHandler(this.p));
        this.n.n(AHEImUpdateLocalDataEventHandler.AHE_EVENT_IMUPDATELOCALDATA, new AHEImUpdateLocalDataEventHandler(this.p, this.i));
    }

    public final void b(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1801905476")) {
            iSurgeon.surgeon$dispatch("1801905476", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Boolean.FALSE});
            return;
        }
        TRecyclerView tRecyclerView = this.a;
        if (tRecyclerView == null) {
            return;
        }
        tRecyclerView.clearFocus();
        this.b.scrollToPositionWithOffset(i, i2);
    }

    public boolean canRecyclerViewScrollVertically(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "114511227")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("114511227", new Object[]{this, Integer.valueOf(i)})).booleanValue();
        }
        TRecyclerView tRecyclerView = this.a;
        if (tRecyclerView == null) {
            return false;
        }
        return tRecyclerView.canScrollVertically(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2042022479")) {
            iSurgeon.surgeon$dispatch("2042022479", new Object[]{this});
        } else {
            super.clearFocus();
            this.a.clearFocus();
        }
    }

    public void completeLoadMore(boolean z, int i, @Nullable QueryMsgExtraResp queryMsgExtraResp) {
        SwipyRefreshLayout swipyRefreshLayout;
        boolean zIsResumed;
        boolean zA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1489139991")) {
            iSurgeon.surgeon$dispatch("-1489139991", new Object[]{this, Boolean.valueOf(z), Integer.valueOf(i), queryMsgExtraResp});
            return;
        }
        List<MessageVO> listT = this.d.t();
        AtomicBoolean atomicBoolean = this.g;
        atomicBoolean.set(false);
        if (z) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-448590310")) {
                zA = ((Boolean) iSurgeon2.surgeon$dispatch("-448590310", new Object[]{this, listT, Integer.valueOf(i), queryMsgExtraResp})).booleanValue();
            } else {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1991267591")) {
                    zIsResumed = ((Boolean) iSurgeon3.surgeon$dispatch("-1991267591", new Object[]{this})).booleanValue();
                } else {
                    MessageListFragment messageListFragment = this.i.get();
                    if (messageListFragment != null) {
                        zIsResumed = messageListFragment.isResumed();
                    } else {
                        x xVarA = com.lazada.msg.ui.util.g.a(getContext());
                        zIsResumed = !(xVarA instanceof x) ? xVarA == null || xVarA.isFinishing() || xVarA.isDestroyed() : xVarA.getLifecycle().b() != Lifecycle.State.RESUMED;
                    }
                }
                zA = !zIsResumed ? false : this.t.a(listT, i, queryMsgExtraResp);
            }
            if (zA) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-1480892427")) {
                    iSurgeon4.surgeon$dispatch("-1480892427", new Object[]{this, Boolean.TRUE});
                    return;
                } else {
                    if (atomicBoolean.get()) {
                        return;
                    }
                    Event event = new Event("list_pull");
                    event.object = Boolean.TRUE;
                    this.e.onEvent(event);
                    showLoadMoreView();
                    return;
                }
            }
        }
        if (!this.f || (swipyRefreshLayout = this.c) == null) {
            return;
        }
        swipyRefreshLayout.postDelayed(new f(), z ? 1L : 1000L);
    }

    public void destory() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1307298116")) {
            iSurgeon.surgeon$dispatch("-1307298116", new Object[]{this});
            return;
        }
        zm1.c cVar = this.d;
        if (cVar != null) {
            cVar.s();
        }
        this.h.unregisterAll();
    }

    public void dismissLoadingDialog() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "643367168")) {
            iSurgeon.surgeon$dispatch("643367168", new Object[]{this});
            return;
        }
        ProgressDialog progressDialog = this.m;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        this.m.dismiss();
    }

    public void finishShimmering() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1537787974")) {
            iSurgeon.surgeon$dispatch("1537787974", new Object[]{this});
            return;
        }
        zm1.c cVar = this.d;
        if (cVar == null || this.j) {
            return;
        }
        this.a.setAdapter(cVar);
        this.j = true;
    }

    public RecyclerView getInnerRecyclerView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-756353443") ? (RecyclerView) iSurgeon.surgeon$dispatch("-756353443", new Object[]{this}) : this.a;
    }

    public MessageFlowConverter getMessageConvertor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-409908443") ? (MessageFlowConverter) iSurgeon.surgeon$dispatch("-409908443", new Object[]{this}) : this.h;
    }

    public MsgViewDelegate getMsgViewDelegate(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "475007248") ? (MsgViewDelegate) iSurgeon.surgeon$dispatch("475007248", new Object[]{this, str}) : (MsgViewDelegate) this.w.get(str);
    }

    public int getUpScrollItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-849247985") ? ((Integer) iSurgeon.surgeon$dispatch("-849247985", new Object[]{this})).intValue() : this.d.getItemCount() - getFirstVisiblePosition();
    }

    public void initView(MessageListFragment messageListFragment, String str, o0 o0Var, PageStageRecorder pageStageRecorder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "803317261")) {
            iSurgeon.surgeon$dispatch("803317261", new Object[]{this, messageListFragment, str, o0Var, pageStageRecorder});
            return;
        }
        this.p = str;
        this.q = o0Var;
        this.i = new WeakReference<>(messageListFragment);
        this.r = pageStageRecorder;
        removeAllViews();
        View viewInflate = LayoutInflater.from(getContext()).inflate(2131560113, (ViewGroup) null);
        addView(viewInflate, new FrameLayout.LayoutParams(-1, -1));
        this.a = viewInflate.findViewById(2131365108);
        SwipyRefreshLayout swipyRefreshLayout = (SwipyRefreshLayout) viewInflate.findViewById(2131365109);
        this.c = swipyRefreshLayout;
        swipyRefreshLayout.setColorSchemeResources(2131099748, 2131099650);
        this.c.setDirection(SwipyRefreshLayoutDirection.TOP);
        this.c.setOnRefreshListener(new a());
        this.b = new LinearLayoutManager(getContext());
        this.a.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.a.setLayoutManager(this.b);
        this.a.setHasFixedSize(true);
        this.a.setItemViewCacheSize(0);
        a(o0Var);
        zm1.c cVar = new zm1.c(getContext(), pageStageRecorder, this.s);
        this.d = cVar;
        cVar.w(this.n, this.o);
        this.d.y(new b());
        zm1.c cVar2 = this.d;
        i iVar = new i();
        iVar.a = new WeakReference<>(cVar2);
        iVar.b = new WeakReference<>(messageListFragment);
        sMessageViewEventHandler = iVar;
        this.a.setAdapter(this.d);
    }

    public void notifyAllRangeChanged() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-397446591")) {
            iSurgeon.surgeon$dispatch("-397446591", new Object[]{this});
            return;
        }
        this.d.u();
        zm1.c cVar = this.d;
        cVar.notifyItemRangeChanged(0, cVar.t().size());
    }

    public void notifyDataSetChanged(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "22791167")) {
            iSurgeon.surgeon$dispatch("22791167", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (!z) {
            this.d.u();
        }
        this.d.notifyDataSetChanged();
    }

    public void notifyLoadHistory(int i, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1716841500")) {
            iSurgeon.surgeon$dispatch("1716841500", new Object[]{this, Integer.valueOf(i), Boolean.valueOf(z)});
            return;
        }
        notifyDataSetChanged(false);
        if (z) {
            b(i, 0);
        }
    }

    public void onEndLoadFirstBatch(boolean z, boolean z2, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1352064768")) {
            iSurgeon.surgeon$dispatch("1352064768", new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2), Long.valueOf(j)});
            return;
        }
        if (!z || z2 || j <= 0) {
            PageStageRecorder pageStageRecorder = this.r;
            if (pageStageRecorder != null) {
                pageStageRecorder.cancelRecord();
                return;
            }
            return;
        }
        PageStageRecorder pageStageRecorder2 = this.r;
        if (pageStageRecorder2 != null) {
            pageStageRecorder2.recordLoadDataEnd(j);
            this.r.recordRenderStartByLogic();
        }
    }

    public void onStartLoadFirstBatch() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "927103901")) {
            iSurgeon.surgeon$dispatch("927103901", new Object[]{this});
        }
    }

    public void registerMsgViewDelegate(String str, MsgViewDelegate msgViewDelegate) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1975418209")) {
            iSurgeon.surgeon$dispatch("-1975418209", new Object[]{this, str, msgViewDelegate});
            return;
        }
        this.w.put(str, msgViewDelegate);
        this.d.p(msgViewDelegate);
        if (msgViewDelegate instanceof MessageContentConverter) {
            this.h.register(str, (MessageContentConverter) msgViewDelegate);
        }
    }

    public void scrollToBottom(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "98958541")) {
            iSurgeon.surgeon$dispatch("98958541", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        zm1.c cVar = this.d;
        if (cVar == null) {
            return;
        }
        b(cVar.getItemCount() - 1, -2000);
    }

    public void scrollToPositionWithOffset(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1859239824")) {
            iSurgeon.surgeon$dispatch("1859239824", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            this.b.scrollToPositionWithOffset(i, i2);
        }
    }

    public void setBurnEndTime(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-654747647")) {
            iSurgeon.surgeon$dispatch("-654747647", new Object[]{this, Long.valueOf(j)});
            return;
        }
        if (e0.b()) {
            this.s.setBurnEndTime(j);
            this.t.b(j);
            MessageListFragment messageListFragment = this.i.get();
            if (messageListFragment != null) {
                messageListFragment.S2().setBurnEndTime(j);
            }
            notifyDataSetChanged(true);
        }
    }

    public void setConversation(ConversationDO conversationDO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1209478332")) {
            iSurgeon.surgeon$dispatch("1209478332", new Object[]{this, conversationDO});
        } else {
            this.l = conversationDO;
        }
    }

    public void setData(k<MessageVO> kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-510061886")) {
            iSurgeon.surgeon$dispatch("-510061886", new Object[]{this, kVar});
            return;
        }
        this.d.x(kVar);
        if (kVar != null) {
            kVar.addOnListChangedCallback(this.v);
        }
    }

    public void setEmojiRainView(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "811888469")) {
            iSurgeon.surgeon$dispatch("811888469", new Object[]{this, view});
        } else if (view instanceof EmojiRainViewNew) {
            this.k = (EmojiRainViewNew) view;
        }
    }

    public void setEventListener(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "533821525")) {
            iSurgeon.surgeon$dispatch("533821525", new Object[]{this, eventListener});
        } else {
            this.e = eventListener;
            this.a.addOnScrollListener(new e());
        }
    }

    public void setLoadMoreView(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1383444444")) {
            iSurgeon.surgeon$dispatch("-1383444444", new Object[]{this, view});
        } else {
            setShowLoadingView(view != null);
        }
    }

    public void setLzdMallBg() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1873408787")) {
            iSurgeon.surgeon$dispatch("-1873408787", new Object[]{this});
            return;
        }
        TRecyclerView tRecyclerView = this.a;
        if (tRecyclerView != null) {
            tRecyclerView.setBackground(getResources().getDrawable(2131232809));
        }
    }

    public void setMessaegListPosition(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-471930727")) {
            iSurgeon.surgeon$dispatch("-471930727", new Object[]{this, Integer.valueOf(i)});
        } else if (i >= 0) {
            this.a.scrollToPosition(i);
        }
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1337324710")) {
            iSurgeon.surgeon$dispatch("-1337324710", new Object[]{this, onTouchListener});
            return;
        }
        TRecyclerView tRecyclerView = this.a;
        if (tRecyclerView != null) {
            tRecyclerView.setOnTouchListener(onTouchListener);
        } else {
            super.setOnTouchListener(onTouchListener);
        }
    }

    public void setReverse(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2064229754")) {
            iSurgeon.surgeon$dispatch("2064229754", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.b.setReverseLayout(true);
            this.b.setStackFromEnd(true);
        }
    }

    public void setShowLoadingView(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-746162340")) {
            iSurgeon.surgeon$dispatch("-746162340", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.f = z;
        }
    }

    public void setTargetAccountId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1788774735")) {
            iSurgeon.surgeon$dispatch("1788774735", new Object[]{this, str});
            return;
        }
        this.p = str;
        o0 o0Var = this.q;
        if (o0Var != null) {
            a(o0Var);
            zm1.c cVar = this.d;
            if (cVar != null) {
                cVar.w(this.n, this.o);
            }
        }
    }

    public void setTimeMode(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-587713083")) {
            iSurgeon.surgeon$dispatch("-587713083", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        zm1.c cVar = this.d;
        if (cVar != null) {
            cVar.z(i);
        }
    }

    public void shimmering() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1637524953")) {
            iSurgeon.surgeon$dispatch("1637524953", new Object[]{this});
        }
    }

    public void showEmojiRainView(List<MessageDO> list, boolean z) {
        Code code;
        Code code2;
        List<Bitmap> listA;
        List<Bitmap> listA2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-123393739")) {
            iSurgeon.surgeon$dispatch("-123393739", new Object[]{this, list, Boolean.valueOf(z)});
            return;
        }
        if (list == null || this.k == null || !g0.b()) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            MessageDO messageDO = list.get(i);
            if (messageDO.messageDataType == 1) {
                String str = (String) messageDO.messageData.get("txt");
                ConversationDO conversationDO = this.l;
                if (conversationDO != null && (code = conversationDO.sessionCode) != null && (code2 = messageDO.conversationCode) != null && code.equals(code2)) {
                    if (z) {
                        if (messageDO.messageStatus == 0 && (listA2 = com.lazada.msg.ui.component.emojirain.c.b().a(str)) != null && !listA2.isEmpty()) {
                            ((Activity) this.k.getContext()).runOnUiThread(new g(listA2));
                            return;
                        }
                    } else if (!TextUtils.equals(messageDO.senderId, ConfigManager.getInstance().getLoginAdapter().getUserId(ConfigManager.getInstance().getLoginAdapter().getIdentifier())) && (listA = com.lazada.msg.ui.component.emojirain.c.b().a(str)) != null && !listA.isEmpty()) {
                        ((Activity) this.k.getContext()).runOnUiThread(new h(listA));
                        return;
                    }
                }
            }
        }
    }

    public void showLoadMoreView() {
        SwipyRefreshLayout swipyRefreshLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-743936611")) {
            iSurgeon.surgeon$dispatch("-743936611", new Object[]{this});
            return;
        }
        this.g.compareAndSet(false, true);
        if (!this.f || (swipyRefreshLayout = this.c) == null || swipyRefreshLayout.isRefreshing()) {
            return;
        }
        this.c.setRefreshing(true);
    }

    public void showLoadingDialog() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1645659017")) {
            iSurgeon.surgeon$dispatch("1645659017", new Object[]{this});
            return;
        }
        if (this.a != null) {
            ProgressDialog progressDialog = ConfigManager.getInstance().getConfigParamProvider().getProgressDialog(this.a.getContext());
            this.m = progressDialog;
            if (progressDialog != null) {
                progressDialog.show();
            }
        }
    }

    public void smoothScrollToPosition(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1335355704")) {
            iSurgeon.surgeon$dispatch("-1335355704", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.a.smoothScrollToPosition(i);
        }
    }

    public void stopShimmering() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1097217655")) {
            iSurgeon.surgeon$dispatch("1097217655", new Object[]{this});
        }
    }

    public void unregisterMsgViewDelegate(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1753729835")) {
            iSurgeon.surgeon$dispatch("1753729835", new Object[]{this, str});
            return;
        }
        zm1.c cVar = this.d;
        HashMap map = this.w;
        cVar.v((MsgViewDelegate) map.get(str));
        map.remove(str);
    }

    public void updateToLzdMallTheme() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2131125193")) {
            iSurgeon.surgeon$dispatch("-2131125193", new Object[]{this});
        }
    }

    public MessageFlowWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        new AtomicInteger(-1);
        this.g = new AtomicBoolean();
        this.h = new MessageFlowConverter(false);
        this.j = false;
        this.p = null;
        this.s = new HiddenMessageProcessor();
        this.t = new zm1.a();
        this.u = o.a();
        this.v = new d();
        this.w = new HashMap();
    }

    public MessageFlowWidget(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        new AtomicInteger(-1);
        this.g = new AtomicBoolean();
        this.h = new MessageFlowConverter(false);
        this.j = false;
        this.p = null;
        this.s = new HiddenMessageProcessor();
        this.t = new zm1.a();
        this.u = o.a();
        this.v = new d();
        this.w = new HashMap();
    }
}
