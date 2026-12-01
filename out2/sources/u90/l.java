package u90;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import aq0.b0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import kotlin.Result;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l implements Nav.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String a = zg0.a.a("weex_convert_config", "weex_convert_nav_disable", new b0(this, 2));

    public static void b(l lVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-835145115")) {
            iSurgeon.surgeon$dispatch("-835145115", new Object[]{lVar, str});
        } else {
            lVar.a = str;
        }
    }

    public final boolean a(@Nullable Context context, @Nullable Intent intent) {
        Uri data;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-302633074")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-302633074", new Object[]{this, context, intent})).booleanValue();
        }
        if (intent != null) {
            try {
                data = intent.getData();
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                return true;
            }
        } else {
            data = null;
        }
        if (data != null && data.getBooleanQueryParameter("wh_weex", false)) {
            if (!com.aliexpress.service.utils.c.b(this.a)) {
                intent.setData(null);
                Nav.d(context).z(eu0.j.a.b(data.toString()));
                return false;
            }
            intent.setData(Uri.parse(eu0.j.a.b(data.toString())));
        }
        Result.constructor-impl(kotlin.l.a);
        return true;
    }
}
