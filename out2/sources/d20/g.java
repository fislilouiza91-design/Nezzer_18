package d20;

import android.text.TextUtils;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamResponse;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements com.alibaba.aliexpress.gundam.ocean.netscene.h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final /* synthetic */ com.alibaba.aliexpress.gundam.ocean.netscene.g interceptRequest(com.alibaba.aliexpress.gundam.ocean.netscene.e eVar) {
        return null;
    }

    public final /* synthetic */ boolean interceptStreamRequest(com.alibaba.aliexpress.gundam.ocean.netscene.e eVar, nc.a aVar) {
        return false;
    }

    public final boolean onPostExecute(@NotNull com.alibaba.aliexpress.gundam.ocean.netscene.e<?> eVar, @Nullable ec.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "360016370")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("360016370", new Object[]{this, eVar, fVar})).booleanValue();
        }
        return false;
    }

    public final boolean onPostExecuteForStream(@Nullable com.alibaba.aliexpress.gundam.ocean.netscene.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "695141242")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("695141242", new Object[]{this, eVar})).booleanValue();
        }
        return false;
    }

    public final boolean onPreExecute(@NotNull com.alibaba.aliexpress.gundam.ocean.netscene.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "150055580")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("150055580", new Object[]{this, eVar})).booleanValue();
        }
        GdmOceanNetScene gdmOceanNetScene = (GdmOceanNetScene) eVar;
        a.b bVarC = a.a.c(gdmOceanNetScene.getMtopApiName(), gdmOceanNetScene.getMtopApiVersion(), eVar.rr.a.a("_forceSaas"));
        if (bVarC != null) {
            if (!TextUtils.isEmpty(bVarC.a())) {
                gdmOceanNetScene.setMtopApiName(bVarC.a());
                gdmOceanNetScene.setApiName(bVarC.a());
            }
            if (!TextUtils.isEmpty(bVarC.c())) {
                gdmOceanNetScene.setMtopApiVersion(bVarC.c());
                gdmOceanNetScene.setApiVersion(bVarC.c());
            }
            if (!TextUtils.isEmpty(bVarC.b())) {
                gdmOceanNetScene.setHost(bVarC.b());
            }
        }
        return false;
    }

    public final boolean onPostExecute(@NotNull com.alibaba.aliexpress.gundam.ocean.netscene.e<?> eVar, @Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1743801757")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1743801757", new Object[]{this, eVar, obj})).booleanValue();
        }
        return false;
    }

    public final boolean onPostExecuteForStream(@Nullable com.alibaba.aliexpress.gundam.ocean.netscene.e<?> eVar, @Nullable GdmMtopStreamResponse gdmMtopStreamResponse) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1831639998")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1831639998", new Object[]{this, eVar, gdmMtopStreamResponse})).booleanValue();
        }
        return false;
    }
}
