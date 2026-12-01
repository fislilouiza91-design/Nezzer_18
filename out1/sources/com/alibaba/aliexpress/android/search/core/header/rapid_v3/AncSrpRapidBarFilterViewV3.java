package com.alibaba.aliexpress.android.search.core.header.rapid_v3;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class AncSrpRapidBarFilterViewV3 extends c9.b<com.alibaba.aliexpress.android.search.core.header.rapid_v2.b> implements com.alibaba.aliexpress.android.search.core.header.rapid_v3.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/header/rapid_v3/AncSrpRapidBarFilterViewV3$ScrollControllableLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class ScrollControllableLinearLayoutManager extends LinearLayoutManager {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final boolean canScrollHorizontally() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1511879298")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1511879298", new Object[]{this})).booleanValue();
            }
            throw null;
        }
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1604490858")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1604490858", new Object[]{this})).intValue();
            }
            return 0;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "754172751")) {
                return ((Integer) iSurgeon.surgeon$dispatch("754172751", new Object[]{this})).intValue();
            }
            return 0;
        }

        @NotNull
        public final b c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-677205702")) {
                return (b) iSurgeon.surgeon$dispatch("-677205702", new Object[]{this});
            }
            return null;
        }

        @NotNull
        public final b d() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-334549773")) {
                return (b) iSurgeon.surgeon$dispatch("-334549773", new Object[]{this});
            }
            return null;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1642580099")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1642580099", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            ((a) obj).getClass();
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-378223308")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-378223308", new Object[]{this})).intValue();
            }
            throw null;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1731300688") ? (String) iSurgeon.surgeon$dispatch("1731300688", new Object[]{this}) : "Atmosphere(bigPromotionName=null, countdownPrefix=null, currentSysTime=0, countdownTimeStamp=null, showCountdown=false, backImg=null, bigPromotionColor=0, filterSelectColor=0, filterUnSelectColor=0, selectBG=null, unSelectBG=null)";
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1039133125")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1039133125", new Object[]{this})).intValue();
            }
            return 0;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "934200026")) {
                return ((Integer) iSurgeon.surgeon$dispatch("934200026", new Object[]{this})).intValue();
            }
            return 0;
        }

        public final int c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "175900055")) {
                return ((Integer) iSurgeon.surgeon$dispatch("175900055", new Object[]{this})).intValue();
            }
            return 0;
        }

        public final float d() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-203242579")) {
                return ((Float) iSurgeon.surgeon$dispatch("-203242579", new Object[]{this})).floatValue();
            }
            return 0.0f;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-316250063")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-316250063", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            ((b) obj).getClass();
            return Float.compare(0.0f, 0.0f) == 0;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-264053272") ? ((Integer) iSurgeon.surgeon$dispatch("-264053272", new Object[]{this})).intValue() : Float.floatToIntBits(0.0f);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-102141156") ? (String) iSurgeon.surgeon$dispatch("-102141156", new Object[]{this}) : "DrawableBean(boardWidth=0, boardColor=0, bgColor=0, cornerRadius=0.0)";
        }
    }
}
