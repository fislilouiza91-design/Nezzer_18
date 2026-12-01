package gt;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.GalaxyTemplate;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.imp.DMComponent;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    @Nullable
    public static final JSONObject a(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1278996288")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1278996288", new Object[]{obj});
        }
        if (obj instanceof DMComponent) {
            return ((DMComponent) obj).getData();
        }
        if (obj instanceof GalaxyComponent) {
            return ((GalaxyComponent) obj).getData();
        }
        return null;
    }

    @JvmStatic
    @Nullable
    public static final String b(@Nullable IDMComponent iDMComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-940154574")) {
            return (String) iSurgeon.surgeon$dispatch("-940154574", new Object[]{iDMComponent});
        }
        if (iDMComponent instanceof DMComponent) {
            return ((DMComponent) iDMComponent).getContainerType();
        }
        if (iDMComponent instanceof GalaxyComponent) {
            return ((GalaxyComponent) iDMComponent).getEngineType();
        }
        return null;
    }

    @JvmStatic
    @Nullable
    public static final JSONObject c(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1131836113")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1131836113", new Object[]{obj});
        }
        if (obj instanceof DMComponent) {
            return ((DMComponent) obj).getFields();
        }
        if (obj instanceof GalaxyComponent) {
            return ((GalaxyComponent) obj).getFields();
        }
        return null;
    }

    @JvmStatic
    @NotNull
    public static final String d(@Nullable Object obj) {
        String id;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-133504655")) {
            return (String) iSurgeon.surgeon$dispatch("-133504655", new Object[]{obj});
        }
        if (!(obj instanceof DMComponent)) {
            return (!(obj instanceof GalaxyComponent) || (id = ((GalaxyComponent) obj).getId()) == null) ? "unknown" : id;
        }
        String id2 = ((DMComponent) obj).getId();
        return id2 == null ? "unknown" : id2;
    }

    @JvmStatic
    public static final int e(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1493542923")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1493542923", new Object[]{obj})).intValue();
        }
        if (obj instanceof DMComponent) {
            return ((DMComponent) obj).getStatus();
        }
        if (obj instanceof GalaxyComponent) {
            return ((GalaxyComponent) obj).getStatus();
        }
        return 2;
    }

    @JvmStatic
    @Nullable
    public static final String f(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1272919611")) {
            return (String) iSurgeon.surgeon$dispatch("1272919611", new Object[]{obj});
        }
        if (obj instanceof DMComponent) {
            JSONObject containerInfo = ((DMComponent) obj).getContainerInfo();
            if (containerInfo == null) {
                return null;
            }
            return containerInfo.getString("name");
        }
        if (!(obj instanceof GalaxyComponent)) {
            return null;
        }
        String compName = ((GalaxyComponent) obj).getCompName();
        if (compName == null) {
            compName = InitSecurityBridge.BLANK_STRING;
        }
        return GalaxyTemplate.removeCompPrefix(compName);
    }

    @JvmStatic
    @Nullable
    public static final String g(@Nullable Object obj) {
        JSONObject engineInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-772510554")) {
            return (String) iSurgeon.surgeon$dispatch("-772510554", new Object[]{obj});
        }
        if (obj instanceof DMComponent) {
            JSONObject containerInfo = ((DMComponent) obj).getContainerInfo();
            if (containerInfo == null) {
                return null;
            }
            return containerInfo.getString("version");
        }
        if (!(obj instanceof GalaxyComponent) || (engineInfo = ((GalaxyComponent) obj).getEngineInfo()) == null) {
            return null;
        }
        return engineInfo.getString("version");
    }

    @JvmStatic
    @Nullable
    public static final JSONObject h(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "923004529")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("923004529", new Object[]{obj});
        }
        if (obj instanceof DMComponent) {
            return ((DMComponent) obj).toJsonInfo();
        }
        if (obj instanceof GalaxyComponent) {
            return ((GalaxyComponent) obj).toJsonInfo();
        }
        return null;
    }
}
