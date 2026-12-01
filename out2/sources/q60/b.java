package q60;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import y50.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean a;
    public boolean b;

    @NotNull
    public final ArrayList c = new ArrayList();

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1141322987")) {
            iSurgeon.surgeon$dispatch("-1141322987", new Object[]{this});
            return;
        }
        this.a = false;
        this.b = false;
        this.c.clear();
    }

    @NotNull
    public final y50.b b(@NotNull h hVar) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "323151933")) {
            return (y50.b) iSurgeon.surgeon$dispatch("323151933", new Object[]{this, hVar});
        }
        y50.d dVarA = y50.d.a.a(hVar.b());
        JSONObject jSONObjectA = hVar.a();
        if (jSONObjectA != null && (string = jSONObjectA.getString("chunkCost")) != null) {
            this.c.add(string);
        }
        if (dVarA instanceof y50.d.e) {
            this.a = true;
            return new y50.b.C0233b(hVar);
        }
        if (dVarA instanceof y50.d.b) {
            return (this.b && this.a) ? y50.b.a.a : new y50.b.C0233b(hVar);
        }
        if (dVarA instanceof y50.d.C0234d) {
            this.b = true;
            return new y50.b.d();
        }
        if (dVarA instanceof y50.d.f) {
            return new y50.b.c(hVar.d());
        }
        if (dVarA instanceof y50.d.a) {
            return new y50.b.C0233b(hVar);
        }
        if (dVarA instanceof y50.d.g) {
            return new y50.b.C0233b(hVar);
        }
        throw new NoWhenBranchMatchedException();
    }
}
