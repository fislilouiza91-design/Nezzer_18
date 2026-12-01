package gm;

import android.text.TextUtils;
import com.alibaba.snsauth.user.interf.ISnsUserPlugin;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.facebook.AccessToken;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static d f53770b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, String> f53771a;

    public d() {
        HashMap<String, String> map = new HashMap<>();
        this.f53771a = map;
        map.put("google", "com.alibaba.snsauth.user.google.GoogleUserPlugin");
        map.put(AccessToken.DEFAULT_GRAPH_DOMAIN, "com.alibaba.snsauth.user.facebook.FacebookUserPlugin");
        map.put("twitter", "com.alibaba.snsauth.user.twitter.TwitterUserPlugin");
        map.put("instagram", "com.alibaba.snsauth.user.ins.InsUserPlugin");
        map.put("hms", "com.alibaba.snsauth.user.huawei.HuaweiUserPlugin");
        map.put("kakao", "com.alibaba.snsauth.user.kakao.KakaoUserPlugin");
        map.put("naver", "com.alibaba.snsauth.user.naver.NaverUserPlugin");
        map.put("line", "com.alibaba.snsauth.user.line.LineUserPlugin");
        map.put("klarna", "com.alibaba.snsauth.user.klarna.KlarnaUserPlugin");
    }

    public static d c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1019296082")) {
            return (d) iSurgeon.surgeon$dispatch("-1019296082", new Object[0]);
        }
        if (f53770b == null) {
            synchronized (d.class) {
                try {
                    if (f53770b == null) {
                        f53770b = new d();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f53770b;
    }

    public final boolean a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-746351377")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-746351377", new Object[]{this, str})).booleanValue();
        }
        return this.f53771a.keySet().contains(str);
    }

    public final ISnsUserPlugin b(String str) {
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "204536071")) {
            return (ISnsUserPlugin) iSurgeon.surgeon$dispatch("204536071", new Object[]{this, str});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2083828023")) {
            str2 = (String) iSurgeon2.surgeon$dispatch("2083828023", new Object[]{this, str});
        } else {
            str2 = TextUtils.isEmpty(str) ? null : this.f53771a.get(str);
        }
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            return (ISnsUserPlugin) Class.forName(str2).newInstance();
        } catch (Throwable th2) {
            tm.b.c("SnsUserPluginManager_findSnsUserPlugin", th2);
            th2.printStackTrace();
            return null;
        }
    }

    public final boolean d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1673721391")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1673721391", new Object[]{this, str})).booleanValue();
        }
        return b(str) != null;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "704350669")) {
            iSurgeon.surgeon$dispatch("704350669", new Object[]{this});
            return;
        }
        for (String str : this.f53771a.keySet()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "599833175")) {
                iSurgeon2.surgeon$dispatch("599833175", new Object[]{this, str});
            } else {
                ISnsUserPlugin iSnsUserPluginB = b(str);
                if (iSnsUserPluginB != null) {
                    iSnsUserPluginB.logout();
                }
            }
        }
    }
}
