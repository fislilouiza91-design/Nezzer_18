package gt;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.datamodel.IDMContext;
import com.taobao.android.ultron.datamodel.imp.DMContext;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    @Nullable
    public static final JSONObject a(@Nullable IDMContext iDMContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "434936882")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("434936882", new Object[]{iDMContext});
        }
        if (iDMContext instanceof DMContext) {
            return ((DMContext) iDMContext).getData();
        }
        if (iDMContext instanceof com.aliexpress.android.galaxy.datamodel.imp.a) {
            return ((com.aliexpress.android.galaxy.datamodel.imp.a) iDMContext).i();
        }
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Map b(@Nullable IDMContext iDMContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "646405956")) {
            return (Map) iSurgeon.surgeon$dispatch("646405956", new Object[]{iDMContext});
        }
        if (iDMContext instanceof DMContext) {
            return ((DMContext) iDMContext).getExtendBlockComponentMap();
        }
        if (iDMContext instanceof com.aliexpress.android.galaxy.datamodel.imp.a) {
            return ((com.aliexpress.android.galaxy.datamodel.imp.a) iDMContext).j();
        }
        return null;
    }

    @JvmStatic
    public static final void c(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1260006275")) {
            iSurgeon.surgeon$dispatch("1260006275", new Object[]{obj});
        } else if (obj instanceof DMContext) {
            ((DMContext) obj).reset();
        } else if (obj instanceof com.aliexpress.android.galaxy.datamodel.imp.a) {
            ((com.aliexpress.android.galaxy.datamodel.imp.a) obj).x();
        }
    }
}
