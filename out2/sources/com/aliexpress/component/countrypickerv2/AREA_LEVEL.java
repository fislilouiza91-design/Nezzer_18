package com.aliexpress.component.countrypickerv2;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0001\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\rB\u0019\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\u000b\u0010\nj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/component/countrypickerv2/AREA_LEVEL;", InitSecurityBridge.BLANK_STRING, "Ljava/io/Serializable;", InitSecurityBridge.BLANK_STRING, "index", "emptyTipRes", "<init>", "(Ljava/lang/String;III)V", "I", "getIndex", "()I", "getEmptyTipRes", "Companion", "a", "FIRST_LEVEL", "SECOND_LEVEL", "THIRD_LEVEL", "FOUTH_LEVEL", "library_release"}, k = 1, mv = {1, 4, 0})
public enum AREA_LEVEL implements Serializable {
    FIRST_LEVEL(1, 2131890765),
    SECOND_LEVEL(2, 2131890766),
    THIRD_LEVEL(3, 2131890767),
    FOUTH_LEVEL(4, 2131890768);

    private final int emptyTipRes;
    private final int index;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();

    @NotNull
    private static final AREA_LEVEL[] VALUES = values();

    /* JADX INFO: renamed from: com.aliexpress.component.countrypickerv2.AREA_LEVEL$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-89085667") ? ((Integer) iSurgeon.surgeon$dispatch("-89085667", new Object[]{this})).intValue() : d().length;
        }

        @Nullable
        public final AREA_LEVEL b(@NotNull AREA_LEVEL area_level) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-401120791")) {
                return (AREA_LEVEL) iSurgeon.surgeon$dispatch("-401120791", new Object[]{this, area_level});
            }
            i.g(area_level, "level");
            int index = area_level.getIndex() + 1;
            for (AREA_LEVEL area_level2 : d()) {
                if (area_level2.getIndex() == index) {
                    return area_level2;
                }
            }
            return null;
        }

        @Nullable
        public final AREA_LEVEL c(@NotNull AREA_LEVEL area_level) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1284466029")) {
                return (AREA_LEVEL) iSurgeon.surgeon$dispatch("1284466029", new Object[]{this, area_level});
            }
            i.g(area_level, "level");
            int index = area_level.getIndex() - 1;
            for (AREA_LEVEL area_level2 : d()) {
                if (area_level2.getIndex() == index) {
                    return area_level2;
                }
            }
            return null;
        }

        @NotNull
        public final AREA_LEVEL[] d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2119135818") ? (AREA_LEVEL[]) iSurgeon.surgeon$dispatch("2119135818", new Object[]{this}) : AREA_LEVEL.VALUES;
        }

        @Nullable
        public final AREA_LEVEL e(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1546327599")) {
                return (AREA_LEVEL) iSurgeon.surgeon$dispatch("1546327599", new Object[]{this, Integer.valueOf(i)});
            }
            for (AREA_LEVEL area_level : d()) {
                if (area_level.getIndex() == i) {
                    return area_level;
                }
            }
            return null;
        }
    }

    AREA_LEVEL(int i, int i2) {
        this.index = i;
        this.emptyTipRes = i2;
    }

    public final int getEmptyTipRes() {
        return this.emptyTipRes;
    }

    public final int getIndex() {
        return this.index;
    }
}
