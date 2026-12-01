package mw;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.topBar.types.TopBarItemType;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import java.util.Properties;
import ke.i;
import lw.g;
import lw.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vw.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public final void a(@Nullable g gVar) {
        String str;
        String strName;
        String strB;
        String strA;
        String strC;
        TopBarItemType topBarItemTypeD;
        List<h> listE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1729719516")) {
            iSurgeon.surgeon$dispatch("1729719516", new Object[]{this, gVar});
            return;
        }
        if (gVar != null) {
            try {
                if (gVar.d()) {
                    return;
                }
            } catch (Throwable th) {
                if (e.a.f()) {
                    System.out.println((Object) com.alibaba.sky.auth.user.pojo.a.a(th, new StringBuilder("[CoinDataMonitor] trackCoinDataIssue threw: "), new StringBuilder("HomeFlowLog_New: ")));
                    return;
                }
                return;
            }
        }
        h hVar = null;
        Object obj = null;
        hVar = null;
        if (gVar != null && (listE = gVar.e()) != null) {
            for (Object obj2 : listE) {
                if (((h) obj2).d() == TopBarItemType.COIN) {
                    obj = obj2;
                    break;
                }
            }
            hVar = (h) obj;
        }
        if (gVar == null) {
            str = "floor_data_null";
        } else if (hVar == null) {
            str = "coin_item_missing";
        } else {
            String strB2 = hVar.b();
            if (strB2 != null && strB2.length() != 0) {
                return;
            } else {
                str = "coin_img_empty";
            }
        }
        Properties properties = new Properties();
        properties.put("reason", str);
        String str2 = InitSecurityBridge.BLANK_STRING;
        if (hVar == null || (topBarItemTypeD = hVar.d()) == null || (strName = topBarItemTypeD.name()) == null) {
            strName = InitSecurityBridge.BLANK_STRING;
        }
        properties.put("coinType", strName);
        if (hVar == null || (strB = hVar.b()) == null) {
            strB = InitSecurityBridge.BLANK_STRING;
        }
        properties.put("coinImgUrl", strB);
        if (hVar == null || (strA = hVar.a()) == null) {
            strA = InitSecurityBridge.BLANK_STRING;
        }
        properties.put("coinActionUrl", strA);
        if (hVar != null && (strC = hVar.c()) != null) {
            str2 = strC;
        }
        properties.put("coinItemBgColor", str2);
        properties.put("responsePageId", c.a.b());
        i.d("home_topbar_coin_data_abnormal", properties);
        e eVar = e.a;
        if (eVar.f()) {
            String str3 = "[CoinDataMonitor] reason=" + str + " param=" + properties;
            StringBuilder sb = new StringBuilder();
            sb.append("HomeFlowLog_New");
            sb.append(": ");
            sb.append("[CoinDataMonitor] reason=" + str + " param=" + properties);
            System.out.println((Object) sb.toString());
            if (eVar.g()) {
                eVar.a().add(str3);
            }
        }
    }
}
