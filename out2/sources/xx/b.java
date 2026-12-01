package xx;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.PageFlashCenter;
import com.taobao.orange.OrangeConfig;
import d61.e;
import d61.f;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface b {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static l a(String str, JSONObject jSONObject, f.e eVar) {
            String config;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "474330356")) {
                return (l) iSurgeon.surgeon$dispatch("474330356", new Object[]{str, jSONObject, eVar});
            }
            i.f(jSONObject, "$extraData");
            PageFlashCenter.a aVar = PageFlashCenter.j;
            if (aVar.a().e("L-Detail-local") && (config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "flash_local_source_scene", "sea, rec")) != null && w.u(config, str, false)) {
                aVar.a().w(jSONObject);
            }
            return l.a;
        }

        public static void b(@NotNull b bVar, @NotNull final JSONObject jSONObject, @NotNull final String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1825331116")) {
                iSurgeon.surgeon$dispatch("-1825331116", new Object[]{bVar, jSONObject, str});
            } else {
                i.f(jSONObject, "extraData");
                e.b().b(new f.a() { // from class: xx.a
                    public final Object run(f.b bVar2) {
                        return b.a.a(str, jSONObject, (f.e) bVar2);
                    }
                });
            }
        }
    }
}
