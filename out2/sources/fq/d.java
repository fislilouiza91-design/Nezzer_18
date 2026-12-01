package fq;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.regex.Pattern;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    static {
        Pattern.compile("([0-9]+.[0-9]+.[0-9]+)/index.js$");
    }

    @JvmStatic
    @Nullable
    public static final String a(@Nullable Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1888824633")) {
            return (String) iSurgeon.surgeon$dispatch("1888824633", new Object[]{uri});
        }
        if (uri != null) {
            return uri.getQueryParameter("wh_pid");
        }
        return null;
    }

    @JvmStatic
    public static final boolean b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1076403221")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1076403221", new Object[]{str})).booleanValue();
        }
        return (TextUtils.isEmpty(str) || str == null || str.length() <= 20) ? false : true;
    }
}
