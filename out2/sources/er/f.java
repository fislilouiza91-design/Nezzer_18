package er;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final f a = new f();

    @Nullable
    public final String a(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "362749402")) {
            return (String) iSurgeon.surgeon$dispatch("362749402", new Object[]{this, uri});
        }
        if (uri.getQueryParameter("wh_pid") != null) {
            return uri.getQueryParameter("wh_pid");
        }
        String strGroup = null;
        try {
            String string = uri.toString();
            i.e(string, "uri.toString()");
            ArrayList arrayListI = r.i(new String[]{"/(?:ssr|gcp)/(.+?)[?]"});
            List<String> listI = AdcConfigManager.a.i("wh_pid_url_regex_list");
            if (!listI.isEmpty()) {
                arrayListI.clear();
                arrayListI.addAll(listI);
            }
            Iterator it = arrayListI.iterator();
            while (it.hasNext()) {
                Pattern patternCompile = Pattern.compile((String) it.next());
                i.e(patternCompile, "compile(regex)");
                Matcher matcher = patternCompile.matcher(string);
                i.e(matcher, "pattern.matcher(urlString)");
                if (matcher.find()) {
                    strGroup = matcher.group(1);
                    break;
                }
            }
            Result.constructor-impl(l.a);
            return strGroup;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return strGroup;
        }
    }
}
