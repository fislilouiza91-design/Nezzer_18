package com.alibaba.global.payment.sdk.model;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.pojo.TrackItem;
import com.alibaba.global.payment.sdk.util.p;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.imp.DMContext;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nUltronTrackParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UltronTrackParser.kt\ncom/alibaba/global/payment/sdk/floorcontainer/UltronTrackParser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,67:1\n1855#2,2:68\n*S KotlinDebug\n*F\n+ 1 UltronTrackParser.kt\ncom/alibaba/global/payment/sdk/floorcontainer/UltronTrackParser\n*L\n30#1:68,2\n*E\n"})
public final class g extends UltronParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final Map<String, String> f11078e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@NotNull DMContext dMContext, @NotNull b bVar, @Nullable Map map) {
        super(dMContext, bVar);
        c cVar = c.f11061a;
        this.f11078e = map;
    }

    @Override // com.alibaba.global.payment.sdk.model.UltronParser
    @NotNull
    public final e c() {
        JSONObject fields;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1784593823")) {
            return (e) iSurgeon.surgeon$dispatch("1784593823", new Object[]{this});
        }
        e eVarC = super.c();
        HashMap<String, String> map = new HashMap<>();
        TrackItem trackItemG = g();
        JSONObject jSONObject = null;
        if ((trackItemG != null ? trackItemG.getTrackParams() : null) != null) {
            TrackItem trackItemG2 = g();
            i.c(trackItemG2);
            map.putAll(trackItemG2.getTrackParams());
        }
        Map<String, String> map2 = this.f11078e;
        if (map2 != null) {
            map.putAll(map2);
        }
        p pVar = p.f11171a;
        pVar.m(map);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-359477753")) {
            jSONObject = (JSONObject) iSurgeon2.surgeon$dispatch("-359477753", new Object[]{this});
        } else {
            try {
                IDMComponent rootComponent = this.f11051a.getRootComponent();
                if (rootComponent != null && (fields = rootComponent.getFields()) != null) {
                    jSONObject = fields.getJSONObject("pageUt");
                }
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
        }
        if (jSONObject != null && (string = jSONObject.getString("sessionId")) != null) {
            pVar.n(string);
        }
        return eVarC;
    }

    public final TrackItem g() {
        l lVar;
        JSONObject fields;
        JSONArray jSONArray;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1449015023")) {
            return (TrackItem) iSurgeon.surgeon$dispatch("1449015023", new Object[]{this});
        }
        try {
            IDMComponent rootComponent = this.f11051a.getRootComponent();
            if (rootComponent == null || (fields = rootComponent.getFields()) == null || (jSONArray = fields.getJSONArray("collectRuleList")) == null) {
                lVar = null;
            } else {
                for (Object obj2 : jSONArray) {
                    JSONObject jSONObject = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
                    if (jSONObject != null && (obj = jSONObject.get("type")) != null && (obj instanceof String) && obj.equals("exposure")) {
                        return new TrackItem((JSONObject) obj2);
                    }
                }
                lVar = l.a;
            }
            Result.constructor-impl(lVar);
            return null;
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
            return null;
        }
    }
}
