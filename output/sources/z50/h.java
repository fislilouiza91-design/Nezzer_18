package z50;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-138408851")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-138408851", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public final JSONObject b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-455947329")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-455947329", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public final JSONObject c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2037145256")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-2037145256", new Object[]{this});
        }
        return null;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-354268759")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-354268759", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (!(obj instanceof h)) {
                return false;
            }
            ((h) obj).getClass();
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-903827616")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-903827616", new Object[]{this})).intValue();
        }
        return 0;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1280720732") ? (String) iSurgeon.surgeon$dispatch("-1280720732", new Object[]{this}) : "SkuPriceLink(skuPriceJson=null, bottomBarLadderPrice=null, globalData=null)";
    }
}
