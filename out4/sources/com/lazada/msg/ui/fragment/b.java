package com.lazada.msg.ui.fragment;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.ToastUtil;
import com.lazada.msg.ui.component.conversationlist.model.ConversationViewModel;
import com.lazada.msg.ui.view.ListWidget;
import com.lazada.msg.ui.view.refresh.SwipyRefreshLayoutDirection;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.constant.EventConstants;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventChannelSupport;
import com.taobao.message.common.inter.service.event.EventListener;
import com.taobao.message.common.inter.service.type.EventType;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.core.Module;
import com.taobao.message.kit.monitor.ImMonitorTrackUtil;
import com.taobao.message.kit.monitor.MsgKitTimeUtil;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.tree.NodeConstant;
import com.taobao.message.platform.MessageInitializer;
import com.taobao.message.ripple.network.fetchofficialsessions.FetchOfficialSessionsUtils;
import java.util.List;
import vm1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class b<T, P extends vm1.a<T>> extends Fragment implements EventListener, ListWidget.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final d a;

    @Nullable
    public ListWidget<T> b;

    @Nullable
    public View c;

    @Nullable
    public P d;
    public String e;
    public Code f;
    public yo1.d g;
    public final o h;
    public final Handler i;
    public long j;
    public boolean k;
    public boolean l;
    public boolean m;
    public a n;

    public class a implements MessageQueue.IdleHandler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.os.MessageQueue.IdleHandler
        public final boolean queueIdle() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1379477485")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1379477485", new Object[]{this})).booleanValue();
            }
            ImMonitorTrackUtil.trackIMSdkConversationUiInit(MsgKitTimeUtil.getCurrentTimeStamp() - b.this.j);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.lazada.msg.ui.fragment.b$b, reason: collision with other inner class name */
    public class RunnableC0046b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Event a;

        public RunnableC0046b(Event event) {
            this.a = event;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2104310244")) {
                iSurgeon.surgeon$dispatch("2104310244", new Object[]{this});
            } else {
                b.this.H2(this.a);
            }
        }
    }

    public b() {
        d dVar = new d();
        dVar.a = false;
        dVar.b = false;
        this.a = dVar;
        this.h = new o();
        this.i = new Handler(Looper.getMainLooper());
        this.j = 0L;
        this.k = false;
        this.l = false;
        this.m = false;
    }

    public final void E2(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1741659389")) {
            iSurgeon.surgeon$dispatch("-1741659389", new Object[]{this, view});
        } else {
            this.h.a(view);
        }
    }

    public abstract RecyclerView.Adapter<? extends RecyclerView.ViewHolder> F2(androidx.databinding.k<T> kVar);

    public abstract ix0.c G2(@Nullable String str, @NonNull Code code);

    public final void H2(Event<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-661431361")) {
            iSurgeon.surgeon$dispatch("-661431361", new Object[]{this, event});
            return;
        }
        String str = event.type;
        EventType eventType = EventType.DataInitEventType;
        if (TextUtils.equals(str, eventType.name()) && TextUtils.equals(event.name, "data_initing")) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1790958418")) {
                iSurgeon2.surgeon$dispatch("-1790958418", new Object[]{this});
                return;
            } else {
                MessageLog.d("ConversationListFragment", "handleDataIniting");
                return;
            }
        }
        if (TextUtils.equals(event.type, eventType.name()) && TextUtils.equals(event.name, "data_init_success")) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1353604512")) {
                iSurgeon3.surgeon$dispatch("-1353604512", new Object[]{this});
                return;
            } else {
                MessageLog.d("ConversationListFragment", "handleDataInitSuccess");
                R2(true);
                return;
            }
        }
        if (!TextUtils.equals(event.type, eventType.name()) || !TextUtils.equals(event.name, "data_init_failed")) {
            if (TextUtils.equals(event.type, EventType.SessionBatchUpdate.name())) {
                MessageLog.d("ConversationListFragment", "SessionBatchUpdate");
                R2(false);
                return;
            }
            return;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1106568842")) {
            iSurgeon4.surgeon$dispatch("1106568842", new Object[]{this});
        } else {
            MessageLog.d("ConversationListFragment", "handleDataInitFailed");
            U2(null, true);
        }
    }

    public final String I2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1279621948")) {
            return (String) iSurgeon.surgeon$dispatch("-1279621948", new Object[]{this});
        }
        return "resumed: " + isResumed() + ", userVisibleHint: " + getUserVisibleHint() + ", hidden: " + isHidden();
    }

    public final void J2(List<ConversationViewModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "917801154")) {
            iSurgeon.surgeon$dispatch("917801154", new Object[]{this, list});
        }
    }

    public final void K2(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1195731560")) {
            iSurgeon.surgeon$dispatch("1195731560", new Object[]{this, str, str2});
            return;
        }
        Context context = getContext();
        if (context != null) {
            ToastUtil.f(context, 2131889013, ToastUtil.ToastType.ERROR);
        }
    }

    public void L2(boolean z, List<T> list, boolean z2, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-408953824")) {
            iSurgeon.surgeon$dispatch("-408953824", new Object[]{this, Boolean.valueOf(z), list, Boolean.valueOf(z2), str, str2});
            return;
        }
        if (!this.k) {
            this.k = true;
            ImMonitorTrackUtil.trackIMSdkConversationUiDataReturn(MsgKitTimeUtil.getCurrentTimeStamp() - this.j);
        }
        if (z) {
            ListWidget<T> listWidget = this.b;
            if (listWidget != null) {
                listWidget.onRefreshFailed();
            }
        } else {
            ListWidget<T> listWidget2 = this.b;
            if (listWidget2 != null) {
                listWidget2.onLoadMoreFailed();
            }
        }
        U2(list, z2);
        S2();
    }

    public void M2(List list, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1025689738")) {
            iSurgeon.surgeon$dispatch("1025689738", new Object[]{this, Boolean.valueOf(z), list, Boolean.valueOf(z2)});
            return;
        }
        if (!this.k) {
            this.k = true;
            ImMonitorTrackUtil.trackIMSdkConversationUiDataReturn(MsgKitTimeUtil.getCurrentTimeStamp() - this.j);
        }
        if (z) {
            ListWidget<T> listWidget = this.b;
            if (listWidget != null) {
                listWidget.onRefreshSuc(list);
            }
        } else {
            ListWidget<T> listWidget2 = this.b;
            if (listWidget2 != null) {
                listWidget2.onLoadMoreSuc(list);
            }
        }
        U2(list, z2);
        S2();
    }

    public final void N2(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1327884602")) {
            iSurgeon.surgeon$dispatch("-1327884602", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (z) {
            ListWidget<T> listWidget = this.b;
            if (listWidget != null) {
                listWidget.onRefreshStart();
                return;
            }
            return;
        }
        ListWidget<T> listWidget2 = this.b;
        if (listWidget2 != null) {
            listWidget2.onLoadMoreStart();
        }
    }

    public void O2(int i, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1641030767")) {
            iSurgeon.surgeon$dispatch("-1641030767", new Object[]{this, Integer.valueOf(i), bool});
        }
    }

    public final void P2(boolean z) {
        ix0.c cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1258676635")) {
            iSurgeon.surgeon$dispatch("-1258676635", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "470852270")) {
            iSurgeon2.surgeon$dispatch("470852270", new Object[]{this});
        } else {
            if (this.b == null || (cVar = this.d) == null) {
                return;
            }
            cVar.g();
        }
    }

    public final void Q2(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "307275686")) {
            iSurgeon.surgeon$dispatch("307275686", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        MessageLog.d("ConversationListFragment", "ActualVisible = (" + z + ")");
        if (z) {
            xo1.b.d().c(this.g);
        } else {
            xo1.b.d().h(this.g);
        }
    }

    public final void R2(boolean z) {
        ix0.c cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1644818994")) {
            iSurgeon.surgeon$dispatch("-1644818994", new Object[]{this, Boolean.valueOf(z)});
        } else {
            if (this.b == null || (cVar = this.d) == null) {
                return;
            }
            cVar.h(z);
        }
    }

    public final void S2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "323427474")) {
            iSurgeon.surgeon$dispatch("323427474", new Object[]{this});
            return;
        }
        ix0.c cVar = this.d;
        if (cVar != null) {
            cVar.f();
        }
    }

    public final void T2(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-320768615")) {
            iSurgeon.surgeon$dispatch("-320768615", new Object[]{this, view});
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            View view2 = this.c;
            if (view2 != null && (view2.getParent() instanceof ViewGroup)) {
                ((ViewGroup) this.c.getParent()).removeView(this.c);
            }
            if (view != null) {
                view.setVisibility(8);
                viewGroup.removeView(view);
                viewGroup.addView(view);
            }
            this.c = view;
            this.h.c(view);
        }
    }

    public final void U2(List<T> list, boolean z) {
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1399613239")) {
            iSurgeon.surgeon$dispatch("1399613239", new Object[]{this, list, Boolean.valueOf(z)});
            return;
        }
        if (!isAdded() || (view = this.c) == null) {
            MessageLog.e("ConversationListFragment", "showEmptyView, not added or mNoDataView is null, isAdded: " + isAdded());
            return;
        }
        ListWidget<T> listWidget = this.b;
        int i = 8;
        if (listWidget == null) {
            view.setVisibility(8);
            return;
        }
        if (!z) {
            listWidget.stopShimmering();
            this.b.setVisibility(0);
            this.c.setVisibility(8);
        } else {
            if (list != null && !list.isEmpty()) {
                i = 0;
            }
            listWidget.setVisibility(i);
            this.c.setVisibility(0);
            this.b.stopShimmering();
        }
    }

    public final void V2(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1191559862")) {
            iSurgeon.surgeon$dispatch("-1191559862", new Object[]{this, view});
        } else {
            this.h.d(view);
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-266332730")) {
            iSurgeon.surgeon$dispatch("-266332730", new Object[]{this, bundle});
            return;
        }
        MessageLog.e("ConversationListFragment", "onCreate");
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1208799835")) {
            iSurgeon2.surgeon$dispatch("-1208799835", new Object[]{this, arguments});
        } else {
            if (arguments != null && arguments.containsKey(EventConstants.EVENT_KEY_IDENTIFIER)) {
                this.e = arguments.getString(EventConstants.EVENT_KEY_IDENTIFIER);
            } else if (ConfigManager.getInstance().getLoginAdapter() != null) {
                this.e = ConfigManager.getInstance().getLoginAdapter().getIdentifier();
            } else {
                Toast.makeText((Context) getActivity(), (CharSequence) "identify null error!", 0).show();
            }
            if (arguments != null) {
                if (Build.VERSION.SDK_INT >= 33) {
                    this.f = (Code) arguments.getSerializable("code", Code.class);
                } else {
                    this.f = (Code) arguments.getSerializable("code");
                }
            }
            if (this.f == null) {
                this.f = NodeConstant.ROOT_NODE_CODE;
            }
        }
        this.g = new yo1.d();
        this.d = G2(this.e, this.f);
    }

    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1275990526")) {
            return (View) iSurgeon.surgeon$dispatch("1275990526", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        MessageLog.e("ConversationListFragment", "onCreateView");
        this.j = MsgKitTimeUtil.getCurrentTimeStamp();
        this.n = new a();
        Looper.myQueue().addIdleHandler(this.n);
        return layoutInflater.inflate(2131559371, viewGroup, false);
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1153700998")) {
            iSurgeon.surgeon$dispatch("1153700998", new Object[]{this});
            return;
        }
        MessageLog.d("ConversationListFragment", "onDestroy");
        super.onDestroy();
        this.i.removeCallbacksAndMessages(null);
        EventChannelSupport eventChannelSupport = (EventChannelSupport) Module.getInstance().get(EventChannelSupport.class, this.e);
        if (eventChannelSupport != null) {
            eventChannelSupport.removeEventListener(this);
        }
        ListWidget<T> listWidget = this.b;
        if (listWidget != null) {
            listWidget.onDestroy();
        }
        ix0.c cVar = this.d;
        if (cVar != null) {
            cVar.destroy();
        }
    }

    public void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1402553121")) {
            iSurgeon.surgeon$dispatch("1402553121", new Object[]{this});
            return;
        }
        if (this.n != null) {
            Looper.myQueue().removeIdleHandler(this.n);
            this.n = null;
            this.b = null;
            T2(null);
        }
        super.onDestroyView();
    }

    @Override // com.taobao.message.common.inter.service.event.EventListener
    public void onEvent(Event<?> event) {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1924637652")) {
            iSurgeon.surgeon$dispatch("-1924637652", new Object[]{this, event});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "926074458")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("926074458", new Object[]{this})).booleanValue();
        } else if (Looper.getMainLooper() != Looper.myLooper()) {
            MessageLog.e("ConversationListFragment", "not main thread");
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            H2(event);
        } else {
            this.i.post(new RunnableC0046b(event));
        }
    }

    public final void onHiddenChanged(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1581507330")) {
            iSurgeon.surgeon$dispatch("-1581507330", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        super.onHiddenChanged(z);
        MessageLog.d("pageTrack", getClass().getSimpleName() + " onHiddenChanged " + I2());
    }

    public final void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "17454026")) {
            iSurgeon.surgeon$dispatch("17454026", new Object[]{this});
            return;
        }
        super.onPause();
        MessageLog.d("pageTrack", getClass().getSimpleName() + " onPause " + I2());
        if (getUserVisibleHint()) {
            Q2(false);
        }
    }

    public final void onRefresh() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-628217339")) {
            iSurgeon.surgeon$dispatch("-628217339", new Object[]{this});
        } else {
            R2(false);
            FetchOfficialSessionsUtils.fetchOfficialSessions(this.e, (TaskObserver) null);
        }
    }

    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2106105987")) {
            iSurgeon.surgeon$dispatch("-2106105987", new Object[]{this});
            return;
        }
        super.onResume();
        MessageLog.d("pageTrack", getClass().getSimpleName() + " onResume " + I2());
        if (getUserVisibleHint()) {
            Q2(true);
        }
        if (!this.m) {
            this.m = true;
            FetchOfficialSessionsUtils.fetchOfficialSessions(this.e, (TaskObserver) null);
        }
        if (this.l) {
            return;
        }
        this.l = true;
        mn1.a.g().d();
    }

    public final void onStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "60558814")) {
            iSurgeon.surgeon$dispatch("60558814", new Object[]{this});
            return;
        }
        super.onStart();
        MessageLog.d("ConversationListFragment", "onStart");
        MessageLog.d("pageTrack", getClass().getSimpleName() + " onStart " + I2());
        this.a.b(this);
    }

    public final void onStop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "707486920")) {
            iSurgeon.surgeon$dispatch("707486920", new Object[]{this});
            return;
        }
        super.onStop();
        MessageLog.d("ConversationListFragment", "onStop");
        MessageLog.d("pageTrack", getClass().getSimpleName() + " onStop " + I2());
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapterF2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1465454303")) {
            iSurgeon.surgeon$dispatch("1465454303", new Object[]{this, view, bundle});
            return;
        }
        MessageLog.e("ConversationListFragment", "onViewCreated");
        super.onViewCreated(view, bundle);
        ListWidget<T> listWidget = (ListWidget) view.findViewById(2131366610);
        this.b = listWidget;
        listWidget.setUseNew(true);
        this.b.setShimmeLayoutReference(2131559583);
        this.b.setPullRefreshDrection(SwipyRefreshLayoutDirection.BOTH);
        String str = this.e;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "589085108")) {
            iSurgeon2.surgeon$dispatch("589085108", new Object[]{this, str});
        } else {
            EventChannelSupport eventChannelSupport = (EventChannelSupport) Module.getInstance().get(EventChannelSupport.class, str);
            if (eventChannelSupport != null) {
                eventChannelSupport.addEventListener(this);
            }
            ix0.c cVar = this.d;
            if (cVar != null && (adapterF2 = F2(cVar.e())) != null) {
                adapterF2.setHasStableIds(true);
                ListWidget<T> listWidget2 = this.b;
                if (listWidget2 != null) {
                    listWidget2.initData(adapterF2, this.d.e());
                }
            }
        }
        this.b.setOnRefreshListener(this);
        if (MessageInitializer.checkMessageDataInit(this.e)) {
            MessageLog.d("ConversationListFragment", "MessageDataInit success");
            R2(true);
        } else {
            MessageLog.e("ConversationListFragment", "MessageDataInit not success");
        }
        S2();
    }

    public final void setUserVisibleHint(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1928767081")) {
            iSurgeon.surgeon$dispatch("-1928767081", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        MessageLog.d("ConversationListFragment", "setUserVisibleHint(" + z + ")");
        super.setUserVisibleHint(z);
        MessageLog.d("pageTrack", getClass().getSimpleName() + " setUserVisibleHint " + I2());
        this.a.c(this);
        if (isResumed()) {
            Q2(z);
        }
    }
}
