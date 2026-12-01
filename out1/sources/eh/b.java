package eh;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    @Nullable
    public static final HashMap<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-669812624")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-669812624", new Object[0]);
        }
        try {
            String strE = xf.b.e("ae_permission_info", CodeInputView.EMPTY_TEXT);
            sf.a.a("UserInfoCacheManager", i.l(strE, "getAEPermissionInfo,json:"));
            return TextUtils.isEmpty(strE) ? new HashMap<>() : (HashMap) JSON.parseObject(strE, HashMap.class);
        } catch (Throwable th2) {
            Throwable thA = s6.a.a(th2);
            if (thA != null) {
                sf.a.b("UserInfoCacheManager", i.l(thA.getMessage(), "getAEPermissionInfo error:"));
            }
            return new HashMap<>();
        }
    }

    @JvmStatic
    public static final void b(@Nullable HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1204546539")) {
            iSurgeon.surgeon$dispatch("1204546539", new Object[]{map});
            return;
        }
        try {
            sf.a.a("UserInfoCacheManager", i.l(map, "saveAEPermissionInfo,map:"));
            xf.b.i("ae_permission_info", JSON.toJSONString(map));
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
    }
}
