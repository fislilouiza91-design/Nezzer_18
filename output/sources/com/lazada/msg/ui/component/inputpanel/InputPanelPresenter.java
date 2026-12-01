package com.lazada.msg.ui.component.inputpanel;

import android.text.Editable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.opensdk.component.BasePresenter;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class InputPanelPresenter implements BasePresenter, EventListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f47833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f47834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f47835c;

    public enum PanelType {
        EXPRESS,
        MORE,
        KEYBOARD
    }

    public interface a {
        boolean a(Editable editable);

        boolean b(int i12, int i13, int i14, String str);
    }

    public interface b {
        void a(PanelType panelType, boolean z12);
    }

    public final void a(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1359737312")) {
            iSurgeon.surgeon$dispatch("-1359737312", new Object[]{this, aVar});
        } else {
            this.f47833a.add(aVar);
        }
    }

    public final CharSequence b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2142400967") ? (CharSequence) iSurgeon.surgeon$dispatch("2142400967", new Object[]{this}) : this.f47835c.getInputText();
    }

    @Override // com.taobao.message.opensdk.component.BasePresenter
    public final /* synthetic */ void destroy() {
        tr1.a.a(this);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.taobao.message.uicommon.listener.EventListener
    public final boolean onEvent(Event<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1035461525")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1035461525", new Object[]{this, event})).booleanValue();
        }
        String str = event.name;
        str.getClass();
        ArrayList arrayList = this.f47833a;
        switch (str) {
            case "input_text_changed":
                String str2 = (String) event.object;
                Integer num = (Integer) event.arg0;
                int iIntValue = num.intValue();
                Integer num2 = (Integer) event.arg1;
                int iIntValue2 = num2.intValue();
                Integer num3 = (Integer) event.arg2;
                int iIntValue3 = num3.intValue();
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2137464725")) {
                    iSurgeon2.surgeon$dispatch("-2137464725", new Object[]{this, str2, num, num2, num3});
                } else if (arrayList != null && this.f47834b && iIntValue3 >= 0 && arrayList.size() > 0) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext() && !((a) it.next()).b(iIntValue, iIntValue2, iIntValue3, str2)) {
                    }
                }
                return false;
            case "click_keyboard_send":
                String str3 = (String) event.object;
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-523831775")) {
                    iSurgeon3.surgeon$dispatch("-523831775", new Object[]{this, str3});
                } else {
                    this.f47835c.clearInputText();
                }
                return false;
            case "request_delete_text":
                Editable editable = (Editable) event.object;
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "223617352")) {
                    iSurgeon4.surgeon$dispatch("223617352", new Object[]{this, editable});
                } else if (arrayList == null || arrayList.size() <= 0) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "628152321")) {
                        iSurgeon5.surgeon$dispatch("628152321", new Object[]{this});
                    } else {
                        this.f47835c.deleteInputChar();
                    }
                } else {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        if (((a) it2.next()).a(editable)) {
                        }
                    }
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon6, "628152321")) {
                        iSurgeon6.surgeon$dispatch("628152321", new Object[]{this});
                    } else {
                        this.f47835c.deleteInputChar();
                    }
                }
                return false;
            default:
                return false;
        }
    }

    @Override // com.taobao.message.opensdk.component.BasePresenter
    public final void start() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "303808148")) {
            iSurgeon.surgeon$dispatch("303808148", new Object[]{this});
        }
    }

    @Override // com.taobao.message.opensdk.component.BasePresenter
    public final /* synthetic */ void stop() {
        tr1.a.b(this);
    }
}
