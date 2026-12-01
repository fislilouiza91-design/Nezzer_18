package com.lazada.msg.ui.component.translationpanel;

import android.text.Editable;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.inputpanel.InputPanelPresenter;
import com.taobao.message.opensdk.component.BasePresenter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h implements BasePresenter, InputPanelPresenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q f48033a;

    @Override // com.lazada.msg.ui.component.inputpanel.InputPanelPresenter.a
    public final boolean a(Editable editable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1998398315")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1998398315", new Object[]{this, editable})).booleanValue();
        }
        return false;
    }

    @Override // com.lazada.msg.ui.component.inputpanel.InputPanelPresenter.a
    public final boolean b(int i12, int i13, int i14, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1803876097")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1803876097", new Object[]{this, str, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)})).booleanValue();
        }
        q qVar = this.f48033a;
        if (qVar == null) {
            return false;
        }
        qVar.doTranslationValues(str);
        return false;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "900804473")) {
            iSurgeon.surgeon$dispatch("900804473", new Object[]{this});
            return;
        }
        q qVar = this.f48033a;
        if (qVar == null) {
            return;
        }
        qVar.refreshTranslationPanel();
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "556779102")) {
            iSurgeon.surgeon$dispatch("556779102", new Object[]{this, str});
            return;
        }
        q qVar = this.f48033a;
        if (qVar == null) {
            return;
        }
        qVar.doTranslationValues(str);
    }

    @Override // com.taobao.message.opensdk.component.BasePresenter
    public final /* synthetic */ void destroy() {
        tr1.a.a(this);
    }

    public final void e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "344819477")) {
            iSurgeon.surgeon$dispatch("344819477", new Object[]{this, str});
        } else {
            if (this.f48033a == null) {
                return;
            }
            TextUtils.isEmpty(str);
            this.f48033a.hideTranslationPanel("0".equals(str));
        }
    }

    public final void f(q qVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1797971287")) {
            iSurgeon.surgeon$dispatch("1797971287", new Object[]{this, qVar});
        } else {
            this.f48033a = qVar;
        }
    }

    @Override // com.taobao.message.opensdk.component.BasePresenter
    public final void start() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "49301364")) {
            iSurgeon.surgeon$dispatch("49301364", new Object[]{this});
        }
    }

    @Override // com.taobao.message.opensdk.component.BasePresenter
    public final /* synthetic */ void stop() {
        tr1.a.b(this);
    }
}
