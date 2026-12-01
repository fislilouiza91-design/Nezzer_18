package jw;

import android.content.SharedPreferences;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x40.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a b = new a();

    @NotNull
    public final SharedPreferences a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final e a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1407919552")) {
                return (e) iSurgeon.surgeon$dispatch("1407919552", new Object[]{this});
            }
            SharedPreferences sharedPreferences = com.aidc.immortal.a.a.getSharedPreferences("topbar_entry_cache", 0);
            i.e(sharedPreferences, "ctx.getSharedPreferences…ME, Context.MODE_PRIVATE)");
            return new e(sharedPreferences);
        }
    }

    public e(@NotNull SharedPreferences sharedPreferences) {
        this.a = sharedPreferences;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1029263641")) {
            iSurgeon.surgeon$dispatch("-1029263641", new Object[]{this});
        } else {
            this.a.edit().clear().apply();
            f.d.p(e());
        }
    }

    @Nullable
    public final lw.a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "974553055")) {
            return (lw.a) iSurgeon.surgeon$dispatch("974553055", new Object[]{this});
        }
        String string = this.a.getString("coin_json", null);
        if (string == null) {
            return null;
        }
        try {
            JSONObject object = JSON.parseObject(string);
            if (object == null) {
                return null;
            }
            return new lw.a(object.getString("title"), object.getIntValue("coinCount"), object.getString("subTitle"), object.getBooleanValue("success"));
        } catch (Throwable th) {
            if (vw.e.a.f()) {
                System.out.println((Object) com.alibaba.sky.auth.user.pojo.a.a(th, new StringBuilder("[TopBarEntryCache] loadCoinResult parse threw: "), new StringBuilder("HomeFlowLog_New: ")));
            }
            return null;
        }
    }

    @Nullable
    public final lw.d c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "105039131")) {
            return (lw.d) iSurgeon.surgeon$dispatch("105039131", new Object[]{this});
        }
        String strG = f.d.g(e(), null);
        if (strG == null) {
            return null;
        }
        try {
            JSONObject object = JSON.parseObject(strG);
            if (object != null) {
                return new lw.d(object.getLongValue("expireTimestamp"), object.getBooleanValue("showRedDot"));
            }
            return null;
        } catch (Throwable th) {
            if (vw.e.a.f()) {
                System.out.println((Object) com.alibaba.sky.auth.user.pojo.a.a(th, new StringBuilder("[TopBarEntryCache] loadPigCacheInfo parse threw: "), new StringBuilder("HomeFlowLog_New: ")));
            }
            return null;
        }
    }

    @Nullable
    public final lw.e d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "875030133")) {
            return (lw.e) iSurgeon.surgeon$dispatch("875030133", new Object[]{this});
        }
        String string = this.a.getString("pig_json", null);
        if (string == null) {
            return null;
        }
        try {
            JSONObject object = JSON.parseObject(string);
            if (object == null) {
                return null;
            }
            return new lw.e(object.getBooleanValue("success"), object.getBooleanValue("showRedDot"), object.getInteger("redDotCount"));
        } catch (Throwable th) {
            if (vw.e.a.f()) {
                System.out.println((Object) com.alibaba.sky.auth.user.pojo.a.a(th, new StringBuilder("[TopBarEntryCache] loadPigResult parse threw: "), new StringBuilder("HomeFlowLog_New: ")));
            }
            return null;
        }
    }

    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "49566377")) {
            return (String) iSurgeon.surgeon$dispatch("49566377", new Object[]{this});
        }
        String strG = tg0.e.q().g();
        return (strG == null || strG.length() == 0) ? "pref_key_home_pig_cache_info" : android.taobao.windvane.embed.a.c("pref_key_home_pig_cache_info_", strG);
    }

    public final void f(@NotNull lw.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1308640086")) {
            iSurgeon.surgeon$dispatch("1308640086", new Object[]{this, aVar});
        } else {
            this.a.edit().putString("coin_json", JSON.toJSONString(aVar)).apply();
        }
    }

    public final void g(@NotNull lw.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-370131866")) {
            iSurgeon.surgeon$dispatch("-370131866", new Object[]{this, dVar});
        } else {
            f.d.o(e(), JSON.toJSONString(dVar));
        }
    }

    public final void h(@NotNull lw.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "485420852")) {
            iSurgeon.surgeon$dispatch("485420852", new Object[]{this, eVar});
        } else {
            this.a.edit().putString("pig_json", JSON.toJSONString(eVar)).apply();
        }
    }
}
