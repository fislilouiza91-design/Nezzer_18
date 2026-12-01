package rv;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.api.SnapshotApi;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.event.AHEExposureEventHandler;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kb0.i;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import kotlin.text.t;
import kotlin.text.w;
import o40.h;
import o40.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {

    @NotNull
    public static final C0195a a = new C0195a();

    /* JADX INFO: renamed from: rv.a$a, reason: collision with other inner class name */
    public static final class C0195a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final long a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-7481697") ? ((Long) iSurgeon.surgeon$dispatch("-7481697", new Object[]{this})).longValue() : AHEExposureEventHandler.DX_EVENT_EXPOSURE;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final void b(@Nullable com.aliexpress.component.ahe.event.a aVar, @Nullable i iVar, @Nullable JSONObject jSONObject) {
            char c;
            Map map;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "473743273")) {
                iSurgeon.surgeon$dispatch("473743273", new Object[]{this, aVar, iVar, jSONObject});
                return;
            }
            String str = InitSecurityBridge.BLANK_STRING;
            if (iVar == null) {
                HashMap map2 = new HashMap();
                map2.put("contextValid", String.valueOf(iVar != null));
                map2.put("spmTrackValid", String.valueOf(true));
                String jSONString = jSONObject.toJSONString();
                if (jSONString != null) {
                    str = jSONString;
                }
                map2.put("args", str);
                map2.put("argsValid", String.valueOf(true));
                map2.put("errMsg", "contextOrSpmTrackOrArgsNull");
                ke.i.u("snap_shot_exposure_track_handle", map2);
                return;
            }
            String string = jSONObject.getString("spm");
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1470633982")) {
                iSurgeon2.surgeon$dispatch("1470633982", new Object[]{this, string, jSONObject});
                c = 2;
            } else {
                try {
                    try {
                        if (TextUtils.isEmpty(string)) {
                            c = 2;
                            HashMap map3 = new HashMap();
                            String jSONString2 = jSONObject.toJSONString();
                            if (jSONString2 == null) {
                                jSONString2 = InitSecurityBridge.BLANK_STRING;
                            }
                            map3.put("args", jSONString2);
                            map3.put("argsValid", "false");
                            map3.put("errMsg", "spmEmpty");
                            ke.i.u("snap_shot_exposure_track_handle", map3);
                        } else {
                            List listM = w.M(string, new String[]{"."}, 0, 6);
                            if (listM.size() > 2) {
                                String str2 = (String) listM.get(0);
                                String str3 = (String) listM.get(1);
                                String str4 = (String) listM.get(2);
                                c = 2;
                                if (!kotlin.jvm.internal.i.a(str2, "a1z65") || !kotlin.jvm.internal.i.a(str3, "home") || TextUtils.isEmpty(str4) || kotlin.jvm.internal.i.a(str4, "0")) {
                                    HashMap map4 = new HashMap();
                                    String jSONString3 = jSONObject.toJSONString();
                                    if (jSONString3 == null) {
                                        jSONString3 = InitSecurityBridge.BLANK_STRING;
                                    }
                                    map4.put("args", jSONString3);
                                    map4.put("spm", string);
                                    map4.put("argsValid", "false");
                                    map4.put("errMsg", "spmInvalid");
                                    ke.i.u("snap_shot_exposure_track_handle", map4);
                                }
                            } else {
                                c = 2;
                                HashMap map5 = new HashMap();
                                String jSONString4 = jSONObject.toJSONString();
                                if (jSONString4 == null) {
                                    jSONString4 = InitSecurityBridge.BLANK_STRING;
                                }
                                map5.put("args", jSONString4);
                                map5.put("argsValid", "false");
                                map5.put("spm", string);
                                map5.put("errMsg", "spmLengthInvalid");
                                ke.i.u("snap_shot_exposure_track_handle", map5);
                            }
                        }
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    c = 2;
                }
            }
            r.a.x(string, SnapshotApi.NAME);
            Map<String, String> mapD = aVar != null ? aVar.d() : null;
            if (mapD == null) {
                mapD = new LinkedHashMap<>();
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-874344987")) {
                Object[] objArr = new Object[3];
                objArr[0] = this;
                objArr[1] = jSONObject;
                objArr[c] = mapD;
                map = (Map) iSurgeon3.surgeon$dispatch("-874344987", objArr);
            } else {
                HashMap map6 = new HashMap(mapD);
                map6.put("isFromSnapshot", "true");
                String string2 = jSONObject.getString("spm");
                if (string2 == null) {
                    string2 = InitSecurityBridge.BLANK_STRING;
                }
                String string3 = jSONObject.getString("spmC");
                if (string3 == null) {
                    string3 = InitSecurityBridge.BLANK_STRING;
                }
                String string4 = jSONObject.getString("spmD");
                if (string4 == null) {
                    string4 = InitSecurityBridge.BLANK_STRING;
                }
                if (t.t(string2, "0.0", false)) {
                    string2 = "a1z65.home." + string3 + '.' + string4;
                    HashMap map7 = new HashMap();
                    String jSONString5 = jSONObject.toJSONString();
                    if (jSONString5 != null) {
                        str = jSONString5;
                    }
                    map7.put("args", str);
                    map7.put("argsValid", "false");
                    map7.put("errMsg", "spmABInvalid");
                    ke.i.u("snap_shot_exposure_track_handle", map6);
                }
                map6.put("spm-cnt", string2);
                map6.put("floorspmc", string3);
                map6.put("floorspmd", string4);
                map6.put("isFromCache", "true");
                try {
                    JSONArray jSONArray = jSONObject.getJSONArray("args");
                    int i = 1;
                    while (true) {
                        int i2 = i + 1;
                        if (i2 >= jSONArray.size()) {
                            break;
                        }
                        if ((jSONArray.get(i) instanceof String) && jSONArray.get(i2) != null) {
                            map6.put((String) jSONArray.get(i), jSONArray.get(i2).toString());
                        }
                        i += 2;
                    }
                    Result.constructor-impl(l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
                map = map6;
            }
            iVar.b(1, string, map, true);
            if (y51.c.b().a() != null && av0.b.a()) {
                qb0.a.a.c(string, map);
            }
            h hVar = h.a;
            if (hVar.c()) {
                System.out.println((Object) ("SnapShotTrack: " + "SnapShotTrack-Exposure : ".concat(string)));
                if (hVar.d()) {
                    hVar.a().add("SnapShotTrack-Exposure : ".concat(string));
                }
            }
        }
    }
}
