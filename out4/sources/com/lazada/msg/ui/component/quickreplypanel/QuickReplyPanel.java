package com.lazada.msg.ui.component.quickreplypanel;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.quickreplypanel.beans.QuickReplyInfo;
import com.lazada.msg.ui.util.e;
import com.taobao.message.opensdk.widget.listener.IEventDispatch;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.PageHandler;
import java.util.ArrayList;
import java.util.List;
import no1.c;
import no1.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class QuickReplyPanel extends LinearLayout implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String EVENT_QUICK_REPLY_BTN_DEFAULT = "event_quick_reply_btn_default";
    public static final String EVENT_QUICK_REPLY_RESP_DATA = "event_quick_reply_resp_data";
    public static final String TAG = "QuickReplyPanel";
    public final View a;
    public final RecyclerView b;
    public final no1.a c;
    public final ArrayList d;
    public final Context e;
    public final oo1.a f;
    public IEventDispatch g;
    public String h;
    public String i;
    public String j;
    public PageHandler k;
    public String l;
    public final a m;
    public EventListener mEventListener;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "101424018")) {
                iSurgeon.surgeon$dispatch("101424018", new Object[]{this});
                return;
            }
            QuickReplyPanel quickReplyPanel = QuickReplyPanel.this;
            if (quickReplyPanel.f != null) {
                ((oo1.a) quickReplyPanel.f).g(quickReplyPanel.h, quickReplyPanel.j);
            }
        }
    }

    public QuickReplyPanel(Context context) {
        this(context, null);
    }

    private void getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "323565392")) {
            iSurgeon.surgeon$dispatch("323565392", new Object[]{this});
        } else {
            post(this.m);
        }
    }

    public boolean dispatch(Event<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-412975610")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-412975610", new Object[]{this, event})).booleanValue();
        }
        event.source = TAG;
        IEventDispatch iEventDispatch = this.g;
        if (iEventDispatch != null) {
            return iEventDispatch.dispatch(event);
        }
        EventListener eventListener = this.mEventListener;
        if (eventListener == null) {
            return false;
        }
        eventListener.onEvent(event);
        return true;
    }

    public IEventDispatch getDispatchParent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-78496526") ? (IEventDispatch) iSurgeon.surgeon$dispatch("-78496526", new Object[]{this}) : this.g;
    }

    public void refreshData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1698648405")) {
            iSurgeon.surgeon$dispatch("-1698648405", new Object[]{this});
            return;
        }
        a aVar = this.m;
        removeCallbacks(aVar);
        post(aVar);
    }

    @Override // no1.c
    public void refreshListView(List<QuickReplyInfo> list) {
        ArrayList arrayList = this.d;
        View view = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-426839997")) {
            iSurgeon.surgeon$dispatch("-426839997", new Object[]{this, list});
            return;
        }
        if (list == null || list.isEmpty()) {
            view.setVisibility(8);
            return;
        }
        view.setVisibility(0);
        arrayList.clear();
        arrayList.addAll(list);
        this.c.notifyDataSetChanged();
        Event<?> event = new Event<>(EVENT_QUICK_REPLY_RESP_DATA);
        event.arg0 = list;
        dispatch(event);
    }

    public void setAccountId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-758096514")) {
            iSurgeon.surgeon$dispatch("-758096514", new Object[]{this, str});
            return;
        }
        this.h = str;
        no1.a aVar = this.c;
        if (aVar != null) {
            aVar.p(str);
        }
    }

    public void setConversationCodeId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2095931853")) {
            iSurgeon.surgeon$dispatch("2095931853", new Object[]{this, str});
            return;
        }
        this.i = str;
        no1.a aVar = this.c;
        if (aVar != null) {
            aVar.q(str);
        }
    }

    public void setDispatchParent(IEventDispatch iEventDispatch) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-279074974")) {
            iSurgeon.surgeon$dispatch("-279074974", new Object[]{this, iEventDispatch});
        } else {
            this.g = iEventDispatch;
        }
    }

    public void setEventListener(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1657314613")) {
            iSurgeon.surgeon$dispatch("1657314613", new Object[]{this, eventListener});
        } else {
            this.mEventListener = eventListener;
        }
    }

    public void setFromCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1373202911")) {
            iSurgeon.surgeon$dispatch("-1373202911", new Object[]{this, str});
        } else {
            this.j = str;
        }
    }

    public void setIdentifier(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1058353361")) {
            iSurgeon.surgeon$dispatch("-1058353361", new Object[]{this, str});
        } else {
            this.l = str;
        }
    }

    public void setPageHandler(PageHandler pageHandler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2071494208")) {
            iSurgeon.surgeon$dispatch("-2071494208", new Object[]{this, pageHandler});
        } else {
            this.k = pageHandler;
        }
    }

    public QuickReplyPanel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public QuickReplyPanel(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = new a();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1785952668")) {
            iSurgeon.surgeon$dispatch("-1785952668", new Object[]{this, context});
            return;
        }
        if (e.a("config_param_key_quick_reply_open")) {
            setOrientation(1);
            LayoutInflater.from(context).inflate(2131560115, this);
            this.e = context;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "338201536")) {
                iSurgeon2.surgeon$dispatch("338201536", new Object[]{this});
            } else {
                ArrayList arrayList = new ArrayList();
                this.d = arrayList;
                Context context2 = this.e;
                no1.a aVar = new no1.a();
                aVar.a = context2;
                aVar.b = arrayList;
                this.c = aVar;
                aVar.p(this.h);
                this.c.q(this.i);
                oo1.a aVar2 = new oo1.a(this.e);
                this.f = aVar2;
                aVar2.i(this);
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-348559252")) {
                iSurgeon3.surgeon$dispatch("-348559252", new Object[]{this});
            } else {
                this.a = findViewById(2131364504);
                RecyclerView recyclerViewFindViewById = findViewById(2131365749);
                this.b = recyclerViewFindViewById;
                recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(this.e, 0, false));
                View viewInflate = LayoutInflater.from(this.e).inflate(2131560116, (ViewGroup) null);
                View viewFindViewById = viewInflate.findViewById(2131363873);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(0);
                }
                viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
                layoutParams.height = viewInflate.getMeasuredHeight();
                this.b.setLayoutParams(layoutParams);
                this.b.addItemDecoration(new d(getResources().getDimensionPixelOffset(2131166402), com.alibaba.aliexpress.painter.util.c.a(getContext(), 16.0f)));
                this.b.setAdapter(this.c);
                this.c.s(new no1.e(this));
            }
            getData();
        }
    }
}
