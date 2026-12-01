package oc;

import android.text.TextUtils;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.net.GdmNetApiImpl;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface b {

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final HashMap<String, b> f15059a = new HashMap<>();

        public static b a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "215661160") ? (b) iSurgeon.surgeon$dispatch("215661160", new Object[0]) : b("com.alibaba.aliexpress.gundam.ocean.net.GdmNetApiImpl");
        }

        public static synchronized b b(String str) {
            b gdmNetApiImpl;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1510898446")) {
                return (b) iSurgeon.surgeon$dispatch("-1510898446", new Object[]{str});
            }
            if (str == null || TextUtils.isEmpty(str)) {
                str = "com.alibaba.aliexpress.gundam.ocean.net.GdmNetApiImpl";
            }
            b bVar = f15059a.get(str);
            if (bVar != null) {
                return bVar;
            }
            try {
                gdmNetApiImpl = (b) Class.forName(str).newInstance();
            } catch (Exception e10) {
                l.d("network.GdmNet", e10, new Object[0]);
                gdmNetApiImpl = new GdmNetApiImpl();
            }
            if (gdmNetApiImpl != null) {
                f15059a.put(str, gdmNetApiImpl);
            }
            return gdmNetApiImpl;
        }
    }

    boolean a(GdmOceanNetScene gdmOceanNetScene);

    Object b(GdmOceanNetScene gdmOceanNetScene) throws GdmBaseException;
}
