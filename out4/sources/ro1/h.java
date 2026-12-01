package ro1;

import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.combinepanel.MessagePanel;
import com.lazada.msg.ui.component.messageflow.MessageFlowWidget;
import com.lazada.msg.ui.util.m0;
import com.taobao.message.opensdk.util.DisplayUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public FragmentActivity a;
    public MessageFlowWidget b;
    public MessagePanel c;
    public LinearLayout d;
    public boolean e;

    public static void a(h hVar) {
        hVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-892887593")) {
            iSurgeon.surgeon$dispatch("-892887593", new Object[]{hVar});
            return;
        }
        if (m0.h()) {
            return;
        }
        m0.n();
        FragmentActivity fragmentActivity = hVar.a;
        qo1.e eVar = new qo1.e(fragmentActivity);
        eVar.f = true;
        eVar.a(fragmentActivity);
        eVar.setCanceledOnTouchOutside(false);
        eVar.show();
        eVar.b(new d(hVar));
    }

    public static void b(h hVar) {
        hVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1170597259")) {
            iSurgeon.surgeon$dispatch("1170597259", new Object[]{hVar});
            return;
        }
        if (m0.h()) {
            return;
        }
        m0.n();
        FragmentActivity fragmentActivity = hVar.a;
        qo1.e eVar = new qo1.e(fragmentActivity);
        eVar.f = false;
        eVar.a(fragmentActivity);
        eVar.setCanceledOnTouchOutside(false);
        eVar.show();
        eVar.b(new e(hVar));
    }

    public static void c(h hVar) {
        hVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "100996270")) {
            iSurgeon.surgeon$dispatch("100996270", new Object[]{hVar});
        } else {
            if (m0.g()) {
                return;
            }
            m0.m();
            new j(hVar.a).showAtLocation(hVar.b, 48, DisplayUtil.dip2px(12.0f), DisplayUtil.dip2px(84.0f));
        }
    }

    public static void d(h hVar) {
        hVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-341823541")) {
            iSurgeon.surgeon$dispatch("-341823541", new Object[]{hVar});
            return;
        }
        hVar.c.getInputPanel().openTranslation();
        if (m0.d()) {
            return;
        }
        m0.j();
        i iVar = new i(hVar.a);
        iVar.showAsDropDown(hVar.c.getTranslationPanel().getTranslationRootView(), 0, -DisplayUtil.dip2px(90.0f));
        iVar.setOnDismissListener(new f(hVar));
    }

    public static void e(h hVar) {
        hVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1687581437")) {
            iSurgeon.surgeon$dispatch("-1687581437", new Object[]{hVar});
            return;
        }
        FragmentActivity fragmentActivity = hVar.a;
        if (fragmentActivity != null) {
            fragmentActivity.runOnUiThread(new g(hVar));
        }
    }

    public final void f(MessageFlowWidget messageFlowWidget, MessagePanel messagePanel, LinearLayout linearLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "65505975")) {
            iSurgeon.surgeon$dispatch("65505975", new Object[]{this, messageFlowWidget, messagePanel, linearLayout});
            return;
        }
        this.e = true;
        this.b = messageFlowWidget;
        this.c = messagePanel;
        this.d = linearLayout;
    }

    public final void g(FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1835305524")) {
            iSurgeon.surgeon$dispatch("-1835305524", new Object[]{this, fragmentActivity, Boolean.FALSE});
        } else {
            this.a = fragmentActivity;
            com.lazada.msg.ui.component.translationpanel.b.a(new c(this));
        }
    }
}
