package com.aliexpress.android.order.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends u {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final long a;

    @Nullable
    public final String b;

    @Nullable
    public final JSONObject c;

    /* JADX WARN: Code duplicated, block: B:11:0x0023  */
    public b(@NotNull IGalaxyComponent iGalaxyComponent) {
        Long lI;
        long jLongValue;
        Object obj;
        String string;
        Object obj2;
        super(iGalaxyComponent);
        JSONObject fields = iGalaxyComponent.getFields();
        this.c = fields;
        if (fields != null) {
            try {
                String string2 = fields.getString("fatigueTime");
                if (string2 == null || (lI = kotlin.text.s.i(string2)) == null) {
                    jLongValue = 0;
                } else {
                    jLongValue = lI.longValue();
                }
                obj = Result.constructor-impl(Long.valueOf(jLongValue));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
        } else {
            jLongValue = 0;
            obj = Result.constructor-impl(Long.valueOf(jLongValue));
        }
        this.a = ((Number) (Result.isFailure-impl(obj) ? 0L : obj)).longValue();
        if (fields != null) {
            try {
                string = fields.getString("fatigueKey");
            } catch (Throwable th2) {
                obj2 = Result.constructor-impl(kotlin.g.a(th2));
            }
        } else {
            string = null;
        }
        obj2 = Result.constructor-impl(string);
        this.b = (String) (Result.isFailure-impl(obj2) ? null : obj2);
    }

    @Nullable
    public final String N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "270721716") ? (String) iSurgeon.surgeon$dispatch("270721716", new Object[]{this}) : this.b;
    }

    public final long O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-772954746") ? ((Long) iSurgeon.surgeon$dispatch("-772954746", new Object[]{this})).longValue() : this.a;
    }

    @Nullable
    public final JSONObject P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1697341899") ? (JSONObject) iSurgeon.surgeon$dispatch("1697341899", new Object[]{this}) : this.c;
    }
}
