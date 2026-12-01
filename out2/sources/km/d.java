package km;

import android.taobao.windvane.extra.uc.m;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1762348690") ? (String) iSurgeon.surgeon$dispatch("-1762348690", new Object[]{str, str2}) : m.a("https://api.instagram.com/oauth/authorize/?client_id=", str, "&redirect_uri=", str2, "&response_type=code&scope=user_profile&hl=en");
    }

    public static String b(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-764627661") ? (String) iSurgeon.surgeon$dispatch("-764627661", new Object[]{str, str2}) : m.a("https://api.instagram.com/oauth/authorize/?client_id=", str, "&redirect_uri=", str2, "&response_type=code&scope=user_profile");
    }

    public static String c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-718811922") ? (String) iSurgeon.surgeon$dispatch("-718811922", new Object[]{str}) : android.taobao.windvane.embed.a.c("https://graph.instagram.com/me?fields=account_type,id,ig_id,username&access_token=", str);
    }
}
