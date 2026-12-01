package cn1;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import com.lazada.msg.ui.component.messageflow.cmd.content.CMDMessageContent;
import com.lazada.msg.ui.component.messageflow.cmd.content.MetaData;
import com.lazada.msg.ui.component.messageflow.cmd.content.action.ReqInfo;
import com.lazada.msg.ui.fragment.MessageListFragment;
import com.lazada.msg.ui.mtop.pojo.Action;
import com.lazada.msg.ui.mtop.pojo.CMDFloatData;
import com.lazada.msg.ui.mtop.pojo.CMDFloatResp;
import com.lazada.msg.ui.util.ActionType;
import com.taobao.message.common.code.Code;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.MessageVO;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k extends cn1.a<CMDFloatResp, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final MessageListFragment c;

    @Nullable
    public final l d;
    public final WeakReference<ViewGroup> e;
    public final EventListener f;
    public boolean g = false;
    public final dn1.a h;

    public static abstract class a<VH extends b<?>> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public k a;
        public b<?> b;

        public final void a(ViewGroup viewGroup, @NonNull MessageVO messageVO, String str, CMDFloatData cMDFloatData) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1006531354")) {
                iSurgeon.surgeon$dispatch("-1006531354", new Object[]{this, viewGroup, messageVO, str, cMDFloatData});
                return;
            }
            b<?> bVar = this.b;
            if (bVar == null || bVar.e() || !Objects.equals(this.b.c(), str)) {
                b<?> bVar2 = this.b;
                if (bVar2 != null && !bVar2.e()) {
                    this.b.b();
                }
                b<?> bVarC = c(viewGroup, str);
                this.b = bVarC;
                if (bVarC != null) {
                    bVarC.b = str;
                    bVarC.c = this.a;
                    viewGroup.addView(bVarC.a);
                }
            }
            b<?> bVar3 = this.b;
            if (bVar3 != null) {
                bVar3.a(this, messageVO, cMDFloatData);
            }
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2055848715")) {
                iSurgeon.surgeon$dispatch("-2055848715", new Object[]{this});
                return;
            }
            b<?> bVar = this.b;
            if (bVar == null || bVar.e()) {
                return;
            }
            this.b.b();
            this.b = null;
        }

        public abstract VH c(ViewGroup viewGroup, String str);
    }

    public static abstract class b<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final View a;
        public String b;
        public k c;
        public boolean d;

        public b(View view) {
            this.a = view;
        }

        public final void a(a aVar, @NonNull MessageVO messageVO, CMDFloatData cMDFloatData) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1022316998")) {
                iSurgeon.surgeon$dispatch("1022316998", new Object[]{this, aVar, messageVO, cMDFloatData});
            } else {
                if (this.d) {
                    return;
                }
                f(aVar, messageVO, cMDFloatData);
            }
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "116525778")) {
                iSurgeon.surgeon$dispatch("116525778", new Object[]{this});
                return;
            }
            if (this.d) {
                return;
            }
            g();
            this.d = true;
            this.c = null;
            View view = this.a;
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
        }

        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1949955806") ? (String) iSurgeon.surgeon$dispatch("-1949955806", new Object[]{this}) : this.b;
        }

        public final k d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "923284040") ? (k) iSurgeon.surgeon$dispatch("923284040", new Object[]{this}) : this.c;
        }

        public final boolean e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1606335265") ? ((Boolean) iSurgeon.surgeon$dispatch("1606335265", new Object[]{this})).booleanValue() : this.d;
        }

        public abstract void f(a aVar, @NonNull MessageVO messageVO, CMDFloatData cMDFloatData);

        public void g() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2109513647")) {
                iSurgeon.surgeon$dispatch("-2109513647", new Object[]{this});
            }
        }
    }

    public k(MessageListFragment messageListFragment, @NonNull ViewGroup viewGroup, @Nullable EventListener eventListener) {
        this.c = messageListFragment;
        this.d = messageListFragment;
        this.e = new WeakReference<>(viewGroup);
        this.f = eventListener;
        dn1.a aVar = new dn1.a();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1201985831")) {
            iSurgeon.surgeon$dispatch("-1201985831", new Object[]{this, aVar});
            return;
        }
        dn1.a aVar2 = this.h;
        if (aVar2 == aVar) {
            return;
        }
        if (aVar2 != null) {
            aVar2.b();
            this.h.a = null;
        }
        this.h = aVar;
        aVar.a = this;
    }

    @Override // cn1.a
    @Nullable
    public final Map<String, Object> d(@NonNull MessageVO<CMDMessageContent<?, ?>> messageVO, @NonNull ReqInfo reqInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1159519291") ? (Map) iSurgeon.surgeon$dispatch("-1159519291", new Object[]{this, messageVO, reqInfo}) : j(messageVO, reqInfo);
    }

    @Override // cn1.a
    @NonNull
    public final Class<CMDFloatResp> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-270632311") ? (Class) iSurgeon.surgeon$dispatch("-270632311", new Object[]{this}) : CMDFloatResp.class;
    }

    @Override // cn1.a, cn1.c
    /* JADX INFO: renamed from: f */
    public final void b(@NonNull MessageVO<CMDMessageContent<?, ?>> messageVO, @NonNull String str, @Nullable Object obj, @Nullable ReqInfo reqInfo, @Nullable MetaData metaData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-271299495")) {
            iSurgeon.surgeon$dispatch("-271299495", new Object[]{this, messageVO, str, obj, reqInfo, metaData});
        } else if (metaData == null || metaData.displayState) {
            super.b(messageVO, str, obj, reqInfo, metaData);
        } else {
            k();
        }
    }

    @Override // cn1.a
    public final void g(@NonNull MessageVO messageVO, @NonNull String str, @NonNull Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "976249303")) {
            iSurgeon.surgeon$dispatch("976249303", new Object[]{this, messageVO, str, exc});
        } else {
            MessageLog.e("RefreshTopFloatHandler", exc, new Object[]{"RefreshTopFloatHandler onApiError"});
        }
    }

    @Override // cn1.a
    public final void h(@NonNull MessageVO messageVO, @NonNull String str, @Nullable CMDFloatResp cMDFloatResp) {
        CMDFloatResp cMDFloatResp2 = cMDFloatResp;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "481307981")) {
            iSurgeon.surgeon$dispatch("481307981", new Object[]{this, messageVO, str, cMDFloatResp2});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1094981545")) {
            iSurgeon2.surgeon$dispatch("1094981545", new Object[]{this, messageVO, str, cMDFloatResp2});
            return;
        }
        ViewGroup viewGroup = this.e.get();
        CMDFloatData cMDFloatData = cMDFloatResp2 == null ? null : cMDFloatResp2.result;
        if (viewGroup == null || cMDFloatData == null) {
            if (this.g) {
                this.g = false;
                o("message_hide_top_float");
                return;
            }
            return;
        }
        if (!this.g) {
            this.g = true;
            o("message_show_top_float");
            viewGroup.setVisibility(0);
        }
        this.h.a(viewGroup, messageVO, cMDFloatData.cmdFloatType, cMDFloatData);
    }

    public final Map<String, Object> j(@Nullable MessageVO<CMDMessageContent<?, ?>> messageVO, @NonNull ReqInfo reqInfo) {
        String strD1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-914761075")) {
            return (Map) iSurgeon.surgeon$dispatch("-914761075", new Object[]{this, messageVO, reqInfo});
        }
        androidx.collection.a aVar = new androidx.collection.a();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1828030220")) {
            strD1 = (String) iSurgeon2.surgeon$dispatch("1828030220", new Object[]{this});
        } else {
            l lVar = this.d;
            strD1 = lVar == null ? null : lVar.D1();
        }
        Code code = messageVO == null ? null : messageVO.code;
        String id = code != null ? code.getId() : null;
        an1.g.b(aVar, strD1, id);
        JSONObject jSONObjectA = an1.g.a(reqInfo, strD1, id);
        if (jSONObjectA != null) {
            aVar.put("actionParams", jSONObjectA.toString());
        }
        return aVar;
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "518374668")) {
            iSurgeon.surgeon$dispatch("518374668", new Object[]{this});
            return;
        }
        ViewGroup viewGroup = this.e.get();
        if (viewGroup == null) {
            if (this.g) {
                this.g = false;
                o("message_hide_top_float");
                return;
            }
            return;
        }
        if (this.g) {
            this.g = false;
            o("message_hide_top_float");
            viewGroup.setVisibility(8);
        }
        this.h.b();
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1050021339") ? ((Boolean) iSurgeon.surgeon$dispatch("-1050021339", new Object[]{this})).booleanValue() : this.g;
    }

    public final void m(@Nullable MessageVO<CMDMessageContent<?, ?>> messageVO, @NonNull CMDFloatData cMDFloatData, @NonNull Action action) {
        ReqInfo reqInfo;
        FragmentActivity activity;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "284445510")) {
            iSurgeon.surgeon$dispatch("284445510", new Object[]{this, messageVO, cMDFloatData, action});
            return;
        }
        boolean zEquals = ActionType.MTOP_JUMP.equals(action.actionType);
        if (("mtop".equals(action.actionType) || zEquals) && (reqInfo = action.reqInfo) != null) {
            c(reqInfo, j(messageVO, reqInfo));
        }
        if ((zEquals || ActionType.JUMP.equals(action.actionType)) && (activity = this.c.getActivity()) != null) {
            Nav.d(activity).z(action.actionUrl);
        }
    }

    public final void n(@Nullable MessageVO<CMDMessageContent<?, ?>> messageVO, @NonNull CMDFloatData cMDFloatData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1171297478")) {
            iSurgeon.surgeon$dispatch("-1171297478", new Object[]{this, messageVO, cMDFloatData});
        } else {
            k();
        }
    }

    public final void o(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "834621637")) {
            iSurgeon.surgeon$dispatch("834621637", new Object[]{this, str});
            return;
        }
        EventListener eventListener = this.f;
        if (eventListener != null) {
            eventListener.onEvent(new Event(str));
        }
    }
}
