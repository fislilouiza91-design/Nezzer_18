package qg0;

import android.os.Bundle;
import cb0.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<cb0.a> f66469a;

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1085546305")) {
            iSurgeon.surgeon$dispatch("-1085546305", new Object[]{this});
        } else {
            e();
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1364843075")) {
            iSurgeon.surgeon$dispatch("1364843075", new Object[]{this});
            return;
        }
        ArrayList<cb0.a> arrayList = this.f66469a;
        if (arrayList != null) {
            Iterator<cb0.a> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onPause();
            }
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1008248868")) {
            iSurgeon.surgeon$dispatch("1008248868", new Object[]{this});
            return;
        }
        ArrayList<cb0.a> arrayList = this.f66469a;
        if (arrayList != null) {
            Iterator<cb0.a> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onResume();
            }
        }
    }

    public final void d(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "62783354")) {
            iSurgeon.surgeon$dispatch("62783354", new Object[]{this, bundle});
            return;
        }
        ArrayList<cb0.a> arrayList = this.f66469a;
        if (arrayList != null) {
            Iterator<cb0.a> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onSaveInstanceState(bundle);
            }
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1957342162")) {
            iSurgeon.surgeon$dispatch("-1957342162", new Object[]{this});
            return;
        }
        ArrayList<cb0.a> arrayList = this.f66469a;
        if (arrayList != null) {
            Iterator<cb0.a> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onDestroy();
            }
            this.f66469a.clear();
        }
    }

    @Override // cb0.b
    public final void registerPresenter(cb0.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1189797261")) {
            iSurgeon.surgeon$dispatch("1189797261", new Object[]{this, aVar});
            return;
        }
        if (this.f66469a == null) {
            this.f66469a = new ArrayList<>();
        }
        if (aVar != null) {
            this.f66469a.add(aVar);
        }
    }
}
