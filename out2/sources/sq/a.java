package sq;

import android.content.Context;
import android.net.Uri;
import android.widget.Toast;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.adapter.prerender.f;
import com.aliexpress.adc.utils.w;
import kotlin.Result;
import kotlin.collections.q;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public final boolean a(@Nullable Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-693767943")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-693767943", new Object[]{this, uri})).booleanValue();
        }
        if (uri != null) {
            try {
                if (!i.a(uri.getQueryParameter("forcePreRender"), "true")) {
                    Result.constructor-impl(l.a);
                    return false;
                }
                w wVar = w.a;
                String string = uri.toString();
                i.e(string, "uri.toString()");
                String strH = wVar.h(string, q.b("forcePreRender"));
                dr.a aVar = dr.a.a;
                Uri uri2 = Uri.parse(strH);
                i.e(uri2, "parse(realUrl)");
                f.a.f(aVar.b(uri2, null).f());
                Toast.makeText((Context) com.aidc.immortal.a.a, (CharSequence) "mock触发预渲染", 0).show();
                return true;
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
        return false;
    }
}
