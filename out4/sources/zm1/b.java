package zm1;

import android.content.Context;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.util.t;
import com.lazada.msg.ui.view.viewwraper.MessageUrlImageView;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.MessageDescVO;
import com.taobao.message.uicommon.model.MessageVO;
import com.taobao.message.uicommon.model.MsgViewDelegate;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final MsgViewDelegate.Host c;
    public final List<EventListener> d;

    @LayoutRes
    public final int e;

    @LayoutRes
    public final int f;
    public final String g;

    @NonNull
    public final MsgViewDelegate h;
    public int a = -1;
    public int b = -1;
    public final ViewOnClickListenerC0152b i = new ViewOnClickListenerC0152b("message_click_content");
    public final ViewOnClickListenerC0152b j = new ViewOnClickListenerC0152b("message_long_click_content");
    public final ViewOnClickListenerC0152b k = new ViewOnClickListenerC0152b("message_double_click_text");
    public final ViewOnClickListenerC0152b l = new ViewOnClickListenerC0152b("message_click_headimg");
    public final ViewOnClickListenerC0152b m = new ViewOnClickListenerC0152b("message_long_click_headimg");
    public final ViewOnClickListenerC0152b n = new ViewOnClickListenerC0152b("message_click_resend");

    public class a extends GestureDetector.SimpleOnGestureListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final View a;

        public a(View view) {
            this.a = view;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTap(MotionEvent motionEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1198366142")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1198366142", new Object[]{this, motionEvent})).booleanValue();
            }
            b.this.k.a(this.a);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1923370340")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1923370340", new Object[]{this, motionEvent})).booleanValue();
            }
            b bVar = b.this;
            ViewOnClickListenerC0152b viewOnClickListenerC0152b = bVar.i;
            View view = this.a;
            viewOnClickListenerC0152b.onClick(view);
            if (view != null && (view.getTag() instanceof MessageVO)) {
                MessageVO messageVO = (MessageVO) view.getTag();
                String renderType = bVar.h.getRenderType();
                if (TextUtils.isEmpty(renderType)) {
                    renderType = "unknown";
                }
                kp1.a.i(messageVO, renderType);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: zm1.b$b, reason: collision with other inner class name */
    public class ViewOnClickListenerC0152b implements View.OnClickListener, View.OnLongClickListener, View.OnTouchListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final String a;
        public GestureDetector b;

        public ViewOnClickListenerC0152b(String str) {
            this.a = str;
        }

        public final void a(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "627138292")) {
                iSurgeon.surgeon$dispatch("627138292", new Object[]{this, view});
            } else {
                b(view);
            }
        }

        public final void b(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1535298038")) {
                iSurgeon.surgeon$dispatch("1535298038", new Object[]{this, view});
                return;
            }
            Event event = new Event(view, this.a, (MessageVO) view.getTag());
            b bVar = b.this;
            event.arg1 = bVar.h.getRenderType();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "112467014")) {
                iSurgeon2.surgeon$dispatch("112467014", new Object[]{this, event});
                return;
            }
            Iterator<EventListener> it = bVar.d.iterator();
            while (it.hasNext()) {
                it.next().onEvent(event);
            }
        }

        public final ViewOnClickListenerC0152b c(GestureDetector gestureDetector) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1929166406")) {
                return (ViewOnClickListenerC0152b) iSurgeon.surgeon$dispatch("-1929166406", new Object[]{this, gestureDetector});
            }
            this.b = gestureDetector;
            return this;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "251452805")) {
                iSurgeon.surgeon$dispatch("251452805", new Object[]{this, view});
            } else {
                b(view);
            }
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-756911763")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-756911763", new Object[]{this, view})).booleanValue();
            }
            b(view);
            return true;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-239863019")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-239863019", new Object[]{this, view, motionEvent})).booleanValue();
            }
            b(view);
            GestureDetector gestureDetector = this.b;
            if (gestureDetector != null) {
                return gestureDetector.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    public b(@NonNull MsgViewDelegate msgViewDelegate, MsgViewDelegate.Host host, List list, @LayoutRes int i, @LayoutRes int i2, String str) {
        this.h = msgViewDelegate;
        this.g = str;
        this.c = host;
        this.d = list;
        this.e = i;
        this.f = i2;
        km1.a.b().h();
    }

    public final void a(gn1.h hVar, MessageVO messageVO, int i) {
        Map<String, String> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1730336914")) {
            iSurgeon.surgeon$dispatch("1730336914", new Object[]{this, hVar, messageVO, Integer.valueOf(i)});
            return;
        }
        hVar.getClass();
        if (messageVO != null) {
            if (messageVO.formatTime != null) {
                hVar.d.setVisibility(0);
                hVar.d.setText(messageVO.formatTime);
            } else {
                hVar.d.setVisibility(8);
            }
            ViewGroup viewGroup = hVar.i;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            if (messageVO.status == 1) {
                if (hVar.e != null) {
                    k(hVar);
                }
                ProgressBar progressBar = hVar.f;
                if (progressBar != null) {
                    progressBar.setVisibility(0);
                }
            } else {
                ProgressBar progressBar2 = hVar.f;
                if (progressBar2 != null) {
                    progressBar2.setVisibility(8);
                }
            }
            if (messageVO.status == 2) {
                if (hVar.e != null) {
                    k(hVar);
                }
                View view = hVar.g;
                if (view != null) {
                    view.setVisibility(0);
                    hVar.g.setTag(messageVO);
                }
            } else {
                View view2 = hVar.g;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
            MessageUrlImageView messageUrlImageView = hVar.b;
            if (messageUrlImageView != null) {
                messageUrlImageView.setAutoRelease(false);
                MessageDO messageDO = (MessageDO) messageVO.tag;
                int iB = t.b(messageDO.senderAccountType);
                String string = ValueUtil.getString(messageDO.bodyExt, "avatarImageUrl");
                if (TextUtils.isEmpty(string) && (map = messageDO.extendData) != null) {
                    string = map.get("avatarUrl");
                }
                if (TextUtils.isEmpty(string)) {
                    string = messageVO.headUrl;
                }
                t.d(messageUrlImageView, string, iB, iB);
                if (messageVO.name != null) {
                    messageUrlImageView.setContentDescription(messageVO.name + "头像");
                } else {
                    messageUrlImageView.setContentDescription("头像");
                }
            }
            TextView textView = hVar.c;
            if (textView != null) {
                if (messageVO.name != null) {
                    textView.setVisibility(0);
                    textView.setText(messageVO.name);
                    textView.setImportantForAccessibility(2);
                } else {
                    textView.setVisibility(8);
                    textView.setImportantForAccessibility(0);
                }
            }
            View view3 = hVar.h;
            if (view3 != null) {
                view3.setTag(messageVO);
            }
            if (messageUrlImageView != null) {
                messageUrlImageView.setTag(messageVO);
            }
            TextView textView2 = hVar.k;
            if (textView2 != null) {
                textView2.setVisibility(8);
                MessageDescVO messageDescVO = messageVO.contentDes;
                if (messageDescVO == null || TextUtils.isEmpty(messageDescVO.content)) {
                    return;
                }
                textView2.setVisibility(0);
                if ("lzdMall".equals(this.g)) {
                    textView2.setTextColor(textView2.getContext().getResources().getColor(2131100773));
                }
                textView2.setText(messageVO.contentDes.content);
            }
        }
    }

    @Deprecated
    public final gn1.h b(View view, co1.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1598491735")) {
            return (gn1.h) iSurgeon.surgeon$dispatch("-1598491735", new Object[]{this, view, bVar});
        }
        gn1.h hVar = new gn1.h(view, bVar);
        e(hVar);
        return hVar;
    }

    @Deprecated
    public final gn1.h c(ViewGroup viewGroup, int i, MsgViewDelegate msgViewDelegate) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1798222615")) {
            return (gn1.h) iSurgeon.surgeon$dispatch("1798222615", new Object[]{this, viewGroup, Integer.valueOf(i), msgViewDelegate});
        }
        int i2 = i == this.b ? this.f : 0;
        if (i == this.a) {
            i2 = this.e;
        }
        gn1.h hVar = new gn1.h(LayoutInflater.from(this.c.getViewContext()).inflate(i2, viewGroup, false), msgViewDelegate);
        e(hVar);
        return hVar;
    }

    public final gn1.h d(ViewGroup viewGroup, boolean z, @NonNull com.lazada.msg.ui.component.messageflow.message.ahe.d dVar, @NonNull com.lazada.msg.ui.component.messageflow.message.ahe.d.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-503809443")) {
            return (gn1.h) iSurgeon.surgeon$dispatch("-503809443", new Object[]{this, viewGroup, Boolean.valueOf(z), dVar, aVar});
        }
        com.lazada.msg.ui.component.messageflow.message.ahe.c cVarA = aVar.a(LayoutInflater.from(this.c.getViewContext()).inflate(z ? this.e : this.f, viewGroup, false), dVar);
        e(cVarA);
        return cVarA;
    }

    public final void e(gn1.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1201608177")) {
            iSurgeon.surgeon$dispatch("1201608177", new Object[]{this, hVar});
            return;
        }
        MessageUrlImageView messageUrlImageView = hVar.b;
        if (messageUrlImageView != null) {
            messageUrlImageView.setClickable(true);
            messageUrlImageView.setOnClickListener(this.l);
            messageUrlImageView.setOnLongClickListener(this.m);
        }
        if (hVar.e == null) {
            k(hVar);
        }
        hVar.h.setOnTouchListener(new ViewOnClickListenerC0152b("message_touch_content").c(new GestureDetector(this.c.getViewContext().getApplicationContext(), new a(hVar.h))));
        hVar.h.setClickable(true);
        hVar.h.setOnLongClickListener(this.j);
    }

    public final View.OnLongClickListener f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1147562029") ? (View.OnLongClickListener) iSurgeon.surgeon$dispatch("1147562029", new Object[]{this}) : this.j;
    }

    public final Context g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1068868932") ? (Context) iSurgeon.surgeon$dispatch("1068868932", new Object[]{this}) : this.c.getViewContext();
    }

    @Deprecated
    public final int h(MessageVO messageVO, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1308548465")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1308548465", new Object[]{this, messageVO, Integer.valueOf(i)})).intValue();
        }
        int i2 = this.a;
        MsgViewDelegate.Host host = this.c;
        if (i2 == -1) {
            this.a = host.allocateType();
        }
        if (this.b == -1) {
            this.b = host.allocateType();
        }
        return messageVO.direction == 0 ? this.b : this.a;
    }

    public final MsgViewDelegate.Host i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2116059218") ? (MsgViewDelegate.Host) iSurgeon.surgeon$dispatch("-2116059218", new Object[]{this}) : this.c;
    }

    public final void j(gn1.h hVar, List<MessageVO> list, int i) {
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-244697120")) {
            iSurgeon.surgeon$dispatch("-244697120", new Object[]{this, hVar, list, Integer.valueOf(i)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1487809320")) {
            iSurgeon2.surgeon$dispatch("1487809320", new Object[]{this, hVar, list, Integer.valueOf(i)});
        } else {
            try {
                View view2 = hVar.l;
                if (view2 != null) {
                    if (list == null || list.isEmpty() || i >= list.size() || i != 0) {
                        view2.setVisibility(8);
                    } else {
                        view2.setVisibility(0);
                    }
                }
            } catch (Exception e) {
                if (Env.isDebug()) {
                    e.printStackTrace();
                }
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1822309872")) {
            iSurgeon3.surgeon$dispatch("-1822309872", new Object[]{this, hVar, list, Integer.valueOf(i)});
            return;
        }
        try {
            if (hVar.m != null && (view = hVar.n) != null && list != null && !list.isEmpty() && i < list.size() - 1) {
                int i2 = list.get(i).direction;
                View view3 = hVar.m;
                if (i2 == 1) {
                    view3.setVisibility(0);
                    view.setVisibility(8);
                } else {
                    view3.setVisibility(8);
                    view.setVisibility(0);
                }
            }
        } catch (Exception e2) {
            if (Env.isDebug()) {
                e2.printStackTrace();
            }
        }
    }

    public final void k(@NonNull gn1.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "240188126")) {
            iSurgeon.surgeon$dispatch("240188126", new Object[]{this, hVar});
            return;
        }
        View view = ((RecyclerView.ViewHolder) hVar).itemView;
        ViewStub viewStub = hVar.e;
        if (viewStub != null) {
            viewStub.inflate();
            hVar.e = null;
        }
        hVar.f = (ProgressBar) view.findViewById(2131365372);
        View viewFindViewById = view.findViewById(2131367360);
        hVar.g = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setClickable(true);
            hVar.g.setOnClickListener(this.n);
        }
    }
}
