package nw;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.photopicker.m;
import java.io.File;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vw.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    public final File a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1825808137") ? (File) iSurgeon.surgeon$dispatch("1825808137", new Object[]{this}) : new File(new File(com.aidc.immortal.a.a.getFilesDir(), "home_cache"), "home_floor_cache.json");
    }

    public final File b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1913250649") ? (File) iSurgeon.surgeon$dispatch("-1913250649", new Object[]{this}) : new File(new File(com.aidc.immortal.a.a.getFilesDir(), "home_cache"), "home_recommend_cache.json");
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-494424929")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-494424929", new Object[]{this})).booleanValue();
        }
        try {
            return a().exists();
        } catch (Exception unused) {
            return false;
        }
    }

    @Nullable
    public final JSONObject d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "156197570")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("156197570", new Object[]{this});
        }
        try {
            File fileA = a();
            if (fileA.exists()) {
                String strB = kotlin.io.d.b(fileA);
                if (strB.length() != 0) {
                    JSONObject object = JSON.parseObject(strB);
                    e eVar = e.a;
                    if (eVar.f()) {
                        String str = "loadCache done, size=" + strB.length();
                        StringBuilder sb = new StringBuilder("HomeCacheManager: ");
                        sb.append("loadCache done, size=" + strB.length());
                        System.out.println((Object) sb.toString());
                        if (eVar.g()) {
                            eVar.a().add(str);
                        }
                    }
                    return object;
                }
                e eVar2 = e.a;
                if (eVar2.f()) {
                    System.out.println((Object) "HomeCacheManager: loadCache: file empty");
                    if (eVar2.g()) {
                        eVar2.a().add("loadCache: file empty");
                        return null;
                    }
                }
            } else {
                e eVar3 = e.a;
                if (eVar3.f()) {
                    System.out.println((Object) "HomeCacheManager: loadCache: file not found");
                    if (eVar3.g()) {
                        eVar3.a().add("loadCache: file not found");
                        return null;
                    }
                }
            }
        } catch (Exception e) {
            if (e.a.f()) {
                System.out.println((Object) m.a(e, new StringBuilder("loadCache error: "), new StringBuilder("HomeCacheManager: ")));
            }
        }
        return null;
    }

    @Nullable
    public final JSONArray e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1060752062")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("1060752062", new Object[]{this});
        }
        try {
            File fileB = b();
            if (fileB.exists()) {
                String strB = kotlin.io.d.b(fileB);
                if (strB.length() != 0) {
                    JSONArray array = JSON.parseArray(strB);
                    e eVar = e.a;
                    if (eVar.f()) {
                        StringBuilder sb = new StringBuilder("loadRecommendCache done, size=");
                        sb.append(array != null ? array.size() : 0);
                        String string = sb.toString();
                        StringBuilder sb2 = new StringBuilder("HomeCacheManager: ");
                        StringBuilder sb3 = new StringBuilder("loadRecommendCache done, size=");
                        sb3.append(array != null ? array.size() : 0);
                        sb2.append(sb3.toString());
                        System.out.println((Object) sb2.toString());
                        if (eVar.g()) {
                            eVar.a().add(string);
                        }
                    }
                    return array;
                }
                e eVar2 = e.a;
                if (eVar2.f()) {
                    System.out.println((Object) "HomeCacheManager: loadRecommendCache: file empty");
                    if (eVar2.g()) {
                        eVar2.a().add("loadRecommendCache: file empty");
                        return null;
                    }
                }
            } else {
                e eVar3 = e.a;
                if (eVar3.f()) {
                    System.out.println((Object) "HomeCacheManager: loadRecommendCache: file not found");
                    if (eVar3.g()) {
                        eVar3.a().add("loadRecommendCache: file not found");
                        return null;
                    }
                }
            }
        } catch (Exception e) {
            if (e.a.f()) {
                System.out.println((Object) m.a(e, new StringBuilder("loadRecommendCache error: "), new StringBuilder("HomeCacheManager: ")));
            }
        }
        return null;
    }

    public final void f(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-420523817")) {
            iSurgeon.surgeon$dispatch("-420523817", new Object[]{this, jSONObject});
            return;
        }
        i.f(jSONObject, AHEWrapperView.DATA);
        try {
            File fileA = a();
            File parentFile = fileA.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            String jSONString = jSONObject.toJSONString();
            i.e(jSONString, "data.toJSONString()");
            kotlin.io.d.c(fileA, jSONString);
            e eVar = e.a;
            if (eVar.f()) {
                String str = "saveCache done, size=" + jSONObject.toJSONString().length();
                StringBuilder sb = new StringBuilder("HomeCacheManager: ");
                sb.append("saveCache done, size=" + jSONObject.toJSONString().length());
                System.out.println((Object) sb.toString());
                if (eVar.g()) {
                    eVar.a().add(str);
                }
            }
        } catch (Exception e) {
            if (e.a.f()) {
                System.out.println((Object) m.a(e, new StringBuilder("saveCache error: "), new StringBuilder("HomeCacheManager: ")));
            }
        }
    }

    public final void g(@NotNull JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2068924175")) {
            iSurgeon.surgeon$dispatch("-2068924175", new Object[]{this, jSONArray});
            return;
        }
        i.f(jSONArray, "floors");
        try {
            File fileB = b();
            File parentFile = fileB.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            String jSONString = jSONArray.toJSONString();
            i.e(jSONString, "floors.toJSONString()");
            kotlin.io.d.c(fileB, jSONString);
            e eVar = e.a;
            if (eVar.f()) {
                String str = "saveRecommendCache done, size=" + jSONArray.size();
                StringBuilder sb = new StringBuilder("HomeCacheManager: ");
                sb.append("saveRecommendCache done, size=" + jSONArray.size());
                System.out.println((Object) sb.toString());
                if (eVar.g()) {
                    eVar.a().add(str);
                }
            }
        } catch (Exception e) {
            if (e.a.f()) {
                System.out.println((Object) m.a(e, new StringBuilder("saveRecommendCache error: "), new StringBuilder("HomeCacheManager: ")));
            }
        }
    }
}
