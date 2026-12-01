package com.lazada.msg.ui.component.messageflow.message.ahe;

import android.view.View;
import android.view.ViewStub;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.util.r0;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.MessageVO;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends zm1.j<f, AHEMessageContentView> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final x0 v;
    public final h w;
    public final i x;

    public class a implements View.OnLongClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ List a;

        public a(List list) {
            this.a = list;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "268870448")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("268870448", new Object[]{this, view})).booleanValue();
            }
            if (view == null) {
                return false;
            }
            Event event = new Event(view, "message_long_click_content");
            event.object = view.getTag();
            event.arg1 = c.this.S().getRenderType();
            List list = this.a;
            if (list != null && !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((EventListener) it.next()).onEvent(event);
                }
            }
            return true;
        }
    }

    public c(zm1.b bVar, @NonNull View view, @NonNull d dVar, x0 x0Var, @Nullable h hVar, @Nullable i iVar) {
        super(view, dVar);
        this.u = bVar;
        this.v = x0Var;
        this.w = hVar;
        this.x = iVar;
        try {
            ViewStub viewStub = (ViewStub) this.h.findViewById(2131368135);
            if (viewStub != null) {
                ISurgeon iSurgeon = $surgeonFlag;
                viewStub.setLayoutResource(InstrumentAPI.support(iSurgeon, "239897519") ? ((Integer) iSurgeon.surgeon$dispatch("239897519", new Object[]{this})).intValue() : 2131558534);
                viewStub.inflate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131362085);
        this.r = viewFindViewById;
        if (viewFindViewById != null) {
            ((AHEMessageContentView) viewFindViewById).bindEngineRouter(this.v);
            ((AHEMessageContentView) this.r).setDownloadHandler(this.x);
            ((AHEMessageContentView) this.r).setDownloadChecker(this.w);
            ((AHEMessageContentView) this.r).setOnMeasureRender(false);
            ((AHEMessageContentView) this.r).setSkipTemplateCheck(true);
            ((AHEMessageContentView) this.r).setDownloadTemplate(false);
            ((AHEMessageContentView) this.r).setAutoAppear(false);
            ((AHEMessageContentView) this.r).setBackgroundColor(0);
        }
    }

    @Override // gn1.h, zm1.k
    public final void J() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-660784844")) {
            iSurgeon.surgeon$dispatch("-660784844", new Object[]{this});
            return;
        }
        super.J();
        View view = this.r;
        if (view != null) {
            ((AHEMessageContentView) view).onRootViewDisappear();
        }
    }

    @Override // zm1.j
    public final void a0(MessageVO<f> messageVO, int i, List<EventListener> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "983733789")) {
            iSurgeon.surgeon$dispatch("983733789", new Object[]{this, messageVO, Integer.valueOf(i), list});
            return;
        }
        AHEMessageContentView aHEMessageContentView = (AHEMessageContentView) this.r;
        if (aHEMessageContentView == null) {
            return;
        }
        aHEMessageContentView.setTag(messageVO);
        this.h.setBackgroundColor(0);
        aHEMessageContentView.setOnPreLongClickListener(new a(list));
        AHETemplateItem aHETemplateItemD = k.d(this.v, messageVO, this.w, this.x);
        aHEMessageContentView.setTemplateInfo(aHETemplateItemD);
        if (aHETemplateItemD != null) {
            aHEMessageContentView.setMessage(messageVO, i, BizType.IM);
            return;
        }
        MessageLog.e("AHEMessageViewHolder", "getTemplateInfo empty, msgType: " + messageVO.type);
        HashMap map = new HashMap();
        map.put("msgType", messageVO.type);
        r0.b("im_msg_ahe_bind_error_no_template", map);
    }

    @Override // zm1.j
    public final void c0(MessageVO<f> messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-847856871")) {
            iSurgeon.surgeon$dispatch("-847856871", new Object[]{this, messageVO});
            return;
        }
        AHEMessageContentView aHEMessageContentView = (AHEMessageContentView) this.r;
        if (aHEMessageContentView == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) aHEMessageContentView.getLayoutParams();
        layoutParams.width = -2;
        if (messageVO.direction == 1) {
            layoutParams.addRule(9);
        } else {
            layoutParams.addRule(11);
        }
    }

    @Override // gn1.h, zm1.k
    public final void z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1479069103")) {
            iSurgeon.surgeon$dispatch("-1479069103", new Object[]{this});
            return;
        }
        super.z();
        View view = this.r;
        if (view != null) {
            ((AHEMessageContentView) view).onRootViewAppear();
        }
    }
}
