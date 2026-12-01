package d6;

import androidx.annotation.NonNull;
import b6.g;
import b6.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Collection;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c<ExposeKey, ExposeData> implements h<ExposeKey, ExposeData> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f12808a = new HashSet();

    @Override // b6.h
    public final void b(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-961530105")) {
            iSurgeon.surgeon$dispatch("-961530105", new Object[]{this, str});
            return;
        }
        for (g gVar : this.f12808a) {
            if (gVar.key().equals(str)) {
                gVar.a();
            }
        }
    }

    @Override // b6.h
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "857115272")) {
            iSurgeon.surgeon$dispatch("857115272", new Object[]{this});
            return;
        }
        for (g gVar : this.f12808a) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-870956681")) {
                iSurgeon2.surgeon$dispatch("-870956681", new Object[]{this, gVar});
            } else {
                gVar.b();
            }
        }
    }

    @Override // b6.h
    public final Collection<g<ExposeKey, ExposeData>> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "781110298") ? (Collection) iSurgeon.surgeon$dispatch("781110298", new Object[]{this}) : this.f12808a;
    }

    @Override // b6.h
    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "331993725")) {
            iSurgeon.surgeon$dispatch("331993725", new Object[]{this});
            return;
        }
        for (g gVar : this.f12808a) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "2079248098")) {
                iSurgeon2.surgeon$dispatch("2079248098", new Object[]{this, gVar});
            } else {
                gVar.a();
            }
        }
    }

    public final void g(@NonNull d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1720719807")) {
            iSurgeon.surgeon$dispatch("1720719807", new Object[]{this, dVar});
        } else {
            this.f12808a.add(dVar);
        }
    }
}
