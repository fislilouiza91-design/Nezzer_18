package com.lazada.msg.ui.util;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public LinkedList a;
    public boolean b;

    public class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1433543262")) {
                iSurgeon.surgeon$dispatch("-1433543262", new Object[]{this});
                return;
            }
            b bVar = b.this;
            bVar.b = false;
            bVar.b();
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2105947574")) {
                iSurgeon.surgeon$dispatch("-2105947574", new Object[]{this});
                return;
            }
            b bVar = b.this;
            bVar.b = false;
            bVar.b();
        }
    }

    /* JADX INFO: renamed from: com.lazada.msg.ui.util.b$b, reason: collision with other inner class name */
    public interface InterfaceC0047b {
        void a(@NonNull a aVar);
    }

    public final void a(mn1.a.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1666226544")) {
            iSurgeon.surgeon$dispatch("1666226544", new Object[]{this, fVar});
        } else {
            this.a.add(fVar);
            b();
        }
    }

    public final void b() {
        InterfaceC0047b interfaceC0047b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "606974042")) {
            iSurgeon.surgeon$dispatch("606974042", new Object[]{this});
            return;
        }
        if (this.b) {
            return;
        }
        LinkedList linkedList = this.a;
        if (linkedList.isEmpty() || (interfaceC0047b = (InterfaceC0047b) linkedList.poll()) == null) {
            return;
        }
        this.b = true;
        interfaceC0047b.a(new a());
    }
}
