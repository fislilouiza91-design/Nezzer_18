package km;

import com.alibaba.snsauth.user.ins.InsUserPlugin;
import com.alibaba.snsauth.user.ins.sdk.model.TokenInfo;
import com.alibaba.snsauth.user.ins.sdk.ui.InsOpenAuthActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.IOException;
import java.util.TreeMap;
import nm.e;
import okhttp3.y;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(nm.d dVar, lm.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1436093773")) {
            iSurgeon.surgeon$dispatch("-1436093773", new Object[]{dVar, aVar});
            return;
        }
        String strB = dVar.b() != null ? dVar.b() : InitSecurityBridge.BLANK_STRING;
        int iA = dVar.a();
        if (iA == -107) {
            aVar.a(new mm.a(-107, strB));
            return;
        }
        if (iA == -3) {
            aVar.a(new mm.a(-106, strB));
        } else if (iA == -2) {
            aVar.a(new mm.a(-104, strB));
        } else {
            if (iA != -1) {
                return;
            }
            aVar.a(new mm.a(-105, strB));
        }
    }

    public static void b(String str, String str2, String str3, String str4, InsOpenAuthActivity.a.C0013a c0013a) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1561308191")) {
            iSurgeon.surgeon$dispatch("1561308191", new Object[]{str, str2, str3, str4, c0013a});
            return;
        }
        TreeMap treeMap = new TreeMap();
        treeMap.put("client_id", str);
        treeMap.put("client_secret", str2);
        treeMap.put("redirect_uri", str3);
        treeMap.put("grant_type", "authorization_code");
        treeMap.put("code", str4);
        y yVarB = e.b(treeMap);
        a aVar = new a(c0013a);
        nm.b bVar = new nm.b();
        bVar.a = aVar;
        bVar.b = TokenInfo.class;
        nm.c.a(yVarB, new nm.a(bVar));
    }

    public static void c(String str, InsUserPlugin.b bVar) throws JSONException, IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1347183005")) {
            iSurgeon.surgeon$dispatch("-1347183005", new Object[]{str, bVar});
            return;
        }
        y yVarA = e.a(d.c(str));
        b bVar2 = new b(str, bVar);
        nm.b bVar3 = new nm.b();
        bVar3.b = null;
        bVar3.a = bVar2;
        nm.c.a(yVarA, new nm.a(bVar3));
    }
}
