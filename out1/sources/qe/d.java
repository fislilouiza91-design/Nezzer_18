package qe;

import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends BufferedInputStream {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f15451a;

    public d(FileInputStream fileInputStream) {
        super(fileInputStream, AHEWidgetNode.AHE_WIDGET_NODE_IS_PRE_RENDERED);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-281008636")) {
            iSurgeon.surgeon$dispatch("-281008636", new Object[]{this});
            return;
        }
        try {
            mark(1);
            this.f15451a = a.a(this);
        } catch (IOException e10) {
            try {
                reset();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
            e10.printStackTrace();
        }
    }

    public final a f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "266378632") ? (a) iSurgeon.surgeon$dispatch("266378632", new Object[]{this}) : this.f15451a;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2137233800")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2137233800", new Object[]{this})).booleanValue();
        }
        return this.f15451a != null;
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1488759730")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1488759730", new Object[]{this})).booleanValue();
        }
        a aVar = this.f15451a;
        if (aVar != null) {
            return aVar.f15448c.f7992a;
        }
        return false;
    }
}
