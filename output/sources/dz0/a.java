package dz0;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class a implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f51801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f51802b;

    public abstract void a(@NotNull View view);

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1427620415")) {
            iSurgeon.surgeon$dispatch("-1427620415", new Object[]{this, v12});
            return;
        }
        i.f(v12, "v");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f51801a > 300) {
            this.f51801a = jCurrentTimeMillis;
            this.f51802b = 1;
            return;
        }
        this.f51801a = jCurrentTimeMillis;
        int i12 = this.f51802b + 1;
        this.f51802b = i12;
        if (i12 == 4) {
            a(v12);
        }
    }
}
