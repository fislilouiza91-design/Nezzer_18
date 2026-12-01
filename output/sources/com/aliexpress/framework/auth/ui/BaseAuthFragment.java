package com.aliexpress.framework.auth.ui;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.utils.l;
import mb0.b;
import za0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Deprecated
public abstract class BaseAuthFragment extends AEBasicFragment implements com.aliexpress.service.eventcenter.a, b.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27409a = "BaseAuthFragment";

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-298797404")) {
                iSurgeon.surgeon$dispatch("-298797404", new Object[]{this});
            } else {
                BaseAuthFragment.this.d1();
            }
        }
    }

    @NonNull
    public final b E2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1623329072")) {
            return (b) iSurgeon.surgeon$dispatch("1623329072", new Object[]{this});
        }
        b bVar = (b) k.d(b.class);
        if (bVar != null) {
            return bVar;
        }
        throw new RuntimeException("please call RuntimeManager.getInstance().register implementation of IAuthEnv !!!");
    }

    public abstract void F2();

    public abstract void G2();

    @Override // mb0.b.a
    public final void d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-721224543")) {
            iSurgeon.surgeon$dispatch("-721224543", new Object[]{this});
            return;
        }
        try {
            G2();
        } catch (Throwable th2) {
            l.d(this.f27409a, th2, new Object[0]);
        }
    }

    @Override // mb0.b.a
    public final void e0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-979756558")) {
            iSurgeon.surgeon$dispatch("-979756558", new Object[]{this});
            return;
        }
        try {
            F2();
        } catch (Throwable th2) {
            l.d(this.f27409a, th2, new Object[0]);
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "742490444")) {
            iSurgeon.surgeon$dispatch("742490444", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        try {
            if (E2().b()) {
                post(new a());
            } else {
                E2().A(this, this);
            }
        } catch (Throwable th2) {
            l.d(this.f27409a, th2, new Object[0]);
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, tf0.b, u51.c, u51.b, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-587576633")) {
            iSurgeon.surgeon$dispatch("-587576633", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        l.e(this.f27409a, this + " onCreate", new Object[0]);
        E2().l(this);
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, tf0.b, u51.c, u51.b, androidx.fragment.app.Fragment
    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1753102279")) {
            iSurgeon.surgeon$dispatch("1753102279", new Object[]{this});
            return;
        }
        super.onDestroy();
        l.e(this.f27409a, this + " onDestroy", new Object[0]);
        E2().F(this);
    }

    @Override // com.aliexpress.service.eventcenter.a
    public void onEventHandler(EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1304693703")) {
            iSurgeon.surgeon$dispatch("1304693703", new Object[]{this, eventBean});
        } else {
            if (eventBean == null) {
                return;
            }
            E2().d(this, eventBean, this);
        }
    }
}
