package com.aliexpress.android.aehome.widget;

import com.ahe.android.hybridengine.AHEEngineConfig;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.a1;
import com.ahe.android.hybridengine.widget.u;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEAeSearchShadingExposeEventHandler;
import com.aliexpress.android.aehome.widget.aheevent.AHEFloorGetCouponEventHandler;
import com.aliexpress.android.aehome.widget.aheevent.AHEFtgWriteEventHandler;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.aehome.widget.aheevent.AHEHomeBatchCollectionEventHandler;
import com.aliexpress.android.aehome.widget.aheevent.AHERefreshAndEditLocalDataEventHandler;
import com.aliexpress.android.aehome.widget.aheevent.HomeExposureEventHandler;
import com.aliexpress.android.aehome.widget.ahenode.AHEAEPageIndicatorWidgetNode;
import com.aliexpress.android.aehome.widget.ahenode.AHEAEScrollLayoutWidgetNode;
import com.aliexpress.android.aehome.widget.ahenode.HomeAHEAEImageViewWidgetNode;
import com.aliexpress.android.aehome.widget.ahenode.HomeAHEAddOnRichTextWidgetNode;
import com.aliexpress.android.aehome.widget.dataparser.AHEDataParserAeStudioTime;
import com.aliexpress.android.aehome.widget.dataparser.AHEDataParserFtgRead;
import com.aliexpress.android.aehome.widget.dataparser.AHEDataParserIsEnableHomeConfig;
import com.aliexpress.android.aehome.widget.dataparser.HomeAHEDataParserOrange;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.event.AHEBindSpmEventHandler;
import com.aliexpress.component.ahe.event.AHEExposureEventHandler;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v4.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class HomeAHEEngineProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a = "homepage";

    @NotNull
    public final List<d> b = r.g(new d[]{new d(6256647637976761615L, new kv1.a<u>() { // from class: com.aliexpress.android.aehome.ahe.HomeAHEEngineProvider$defaultWidgets$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final com.ahe.android.hybridengine.widget.u m215invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1688640880") ? (com.ahe.android.hybridengine.widget.u) iSurgeon.surgeon$dispatch("-1688640880", new Object[]{this}) : new HomeAHEAEImageViewWidgetNode.Builder();
        }
    }), new d(7700670404894374791L, new kv1.a<u>() { // from class: com.aliexpress.android.aehome.ahe.HomeAHEEngineProvider$defaultWidgets$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final u m216invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-734411985") ? (u) iSurgeon.surgeon$dispatch("-734411985", new Object[]{this}) : new HomeAHEAEImageViewWidgetNode.Builder();
        }
    }), new d(8840950490744612256L, new kv1.a<u>() { // from class: com.aliexpress.android.aehome.ahe.HomeAHEEngineProvider$defaultWidgets$3
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final u m217invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "219816910") ? (u) iSurgeon.surgeon$dispatch("219816910", new Object[]{this}) : new HomeAHEAEImageViewWidgetNode.Builder();
        }
    }), new d(5192418215958133202L, new kv1.a<u>() { // from class: com.aliexpress.android.aehome.ahe.HomeAHEEngineProvider$defaultWidgets$4
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final u m218invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1174045805") ? (u) iSurgeon.surgeon$dispatch("1174045805", new Object[]{this}) : new AHEAEScrollLayoutWidgetNode.Builder();
        }
    }), new d(6089962812297733630L, new kv1.a<u>() { // from class: com.aliexpress.android.aehome.ahe.HomeAHEEngineProvider$defaultWidgets$5
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final u m219invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2128274700") ? (u) iSurgeon.surgeon$dispatch("2128274700", new Object[]{this}) : new HomeAHEAddOnRichTextWidgetNode.Builder();
        }
    }), new d(AHEAEPageIndicatorWidgetNode.DXAEPAGEINDICATOR_AEPAGEINDICATOR, new kv1.a<u>() { // from class: com.aliexpress.android.aehome.ahe.HomeAHEEngineProvider$defaultWidgets$6
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final u m220invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1212463701") ? (u) iSurgeon.surgeon$dispatch("-1212463701", new Object[]{this}) : new AHEAEPageIndicatorWidgetNode.Builder();
        }
    })});

    @NotNull
    public final List<b> c = r.g(new b[]{new b(AHEExposureEventHandler.DX_EVENT_EXPOSURE, new kv1.a<a1>() { // from class: com.aliexpress.android.aehome.ahe.HomeAHEEngineProvider$defaultEventHandlers$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final a1 m207invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-234262312") ? (a1) iSurgeon.surgeon$dispatch("-234262312", new Object[]{this}) : new HomeExposureEventHandler();
        }
    }), new b(AHEBindSpmEventHandler.DX_EVENT_BINDSPM, new kv1.a<a1>() { // from class: com.aliexpress.android.aehome.ahe.HomeAHEEngineProvider$defaultEventHandlers$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final a1 m208invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2130085879") ? (a1) iSurgeon.surgeon$dispatch("2130085879", new Object[]{this}) : new AHEBindSpmEventHandler();
        }
    }), new b(AHEAeSearchShadingExposeEventHandler.DX_EVENT_AESEARCHSHADINGEXPOSE, new kv1.a<a1>() { // from class: com.aliexpress.android.aehome.ahe.HomeAHEEngineProvider$defaultEventHandlers$3
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final a1 m209invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "199466774") ? (a1) iSurgeon.surgeon$dispatch("199466774", new Object[]{this}) : new AHEAeSearchShadingExposeEventHandler();
        }
    }), new b(AHEFloorGetCouponEventHandler.DX_EVENT_AE_HOME_GETCOUPON, new kv1.a<a1>() { // from class: com.aliexpress.android.aehome.ahe.HomeAHEEngineProvider$defaultEventHandlers$4
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final a1 m210invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1731152331") ? (a1) iSurgeon.surgeon$dispatch("-1731152331", new Object[]{this}) : new AHEFloorGetCouponEventHandler(null);
        }
    }), new b(AHEHomeBatchCollectionEventHandler.AHE_EVENT_HOMEBATCHCOLLECTION, new kv1.a<a1>() { // from class: com.aliexpress.android.aehome.ahe.HomeAHEEngineProvider$defaultEventHandlers$5
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final a1 m211invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "633195860") ? (a1) iSurgeon.surgeon$dispatch("633195860", new Object[]{this}) : new AHEHomeBatchCollectionEventHandler(null);
        }
    }), new b(AHEFtgWriteEventHandler.DX_EVENT_FTGWRITE, new kv1.a<a1>() { // from class: com.aliexpress.android.aehome.ahe.HomeAHEEngineProvider$defaultEventHandlers$6
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final a1 m212invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1297423245") ? (a1) iSurgeon.surgeon$dispatch("-1297423245", new Object[]{this}) : new AHEFtgWriteEventHandler();
        }
    }), new b(AHERefreshAndEditLocalDataEventHandler.AHE_EVENT_UPDATEANDREFRESHHOMEDATA, new kv1.a<a1>() { // from class: com.aliexpress.android.aehome.ahe.HomeAHEEngineProvider$defaultEventHandlers$7
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final a1 m213invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1066924946") ? (a1) iSurgeon.surgeon$dispatch("1066924946", new Object[]{this}) : new AHERefreshAndEditLocalDataEventHandler();
        }
    }), new b(AHEHarnessHomeExpandCouponEventHandler.AHE_EVENT_HOMEEXPANDCOUPON, new kv1.a<a1>() { // from class: com.aliexpress.android.aehome.ahe.HomeAHEEngineProvider$defaultEventHandlers$8
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final a1 m214invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-863694159") ? (a1) iSurgeon.surgeon$dispatch("-863694159", new Object[]{this}) : new AHEHarnessHomeExpandCouponEventHandler();
        }
    })});

    @NotNull
    public final List<a> d = r.g(new a[]{new a(HomeAHEDataParserOrange.DX_PARSER_HOMEORANGE, new kv1.a<v4.a>() { // from class: com.aliexpress.android.aehome.ahe.HomeAHEEngineProvider$defaultDataParsers$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final a invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1838487265") ? (a) iSurgeon.surgeon$dispatch("-1838487265", new Object[]{this}) : new HomeAHEDataParserOrange();
        }
    }), new a(AHEDataParserAeStudioTime.DX_PARSER_AESTUDIOTIME, new kv1.a<v4.a>() { // from class: com.aliexpress.android.aehome.ahe.HomeAHEEngineProvider$defaultDataParsers$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final a invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1394875842") ? (a) iSurgeon.surgeon$dispatch("-1394875842", new Object[]{this}) : new AHEDataParserAeStudioTime();
        }
    }), new a(AHEDataParserFtgRead.DX_PARSER_FTGREAD, new kv1.a<v4.a>() { // from class: com.aliexpress.android.aehome.ahe.HomeAHEEngineProvider$defaultDataParsers$3
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final a invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-951264419") ? (a) iSurgeon.surgeon$dispatch("-951264419", new Object[]{this}) : new AHEDataParserFtgRead();
        }
    }), new a(AHEDataParserIsEnableHomeConfig.AHE_PARSER_ISENABLEHOMECONFIG, new kv1.a<v4.a>() { // from class: com.aliexpress.android.aehome.ahe.HomeAHEEngineProvider$defaultDataParsers$4
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final a invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-507652996") ? (a) iSurgeon.surgeon$dispatch("-507652996", new Object[]{this}) : new AHEDataParserIsEnableHomeConfig();
        }
    })});

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/aliexpress/android/aehome/ahe/HomeAHEEngineProvider$LifecycleEvent;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "ON_START", "ON_RESUME", "ON_PAUSE", "ON_STOP", "ON_DESTROY", "ae-home-harness_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum LifecycleEvent {
        ON_START,
        ON_RESUME,
        ON_PAUSE,
        ON_STOP,
        ON_DESTROY
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final long a;

        @NotNull
        public final Lambda b;

        public a(long j, @NotNull kv1.a<? extends v4.a> aVar) {
            i.f(aVar, "parser");
            this.a = j;
            this.b = (Lambda) aVar;
        }

        public final long a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1144676038") ? ((Long) iSurgeon.surgeon$dispatch("-1144676038", new Object[]{this})).longValue() : this.a;
        }

        @NotNull
        public final kv1.a<v4.a> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1152167883") ? (kv1.a) iSurgeon.surgeon$dispatch("1152167883", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1820822652")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1820822652", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (this.a == aVar.a && i.a(this.b, aVar.b)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1237577531")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1237577531", new Object[]{this})).intValue();
            }
            long j = this.a;
            return this.b.hashCode() + (((int) (j ^ (j >>> 32))) * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "500748841") ? (String) iSurgeon.surgeon$dispatch("500748841", new Object[]{this}) : androidx.appcompat.view.menu.a.b(new StringBuilder("DataParserRegistration(name="), this.a, ')');
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final long a;

        @NotNull
        public final Lambda b;

        public b(long j, @NotNull kv1.a<? extends a1> aVar) {
            i.f(aVar, "handler");
            this.a = j;
            this.b = (Lambda) aVar;
        }

        @NotNull
        public final kv1.a<a1> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-694828395") ? (kv1.a) iSurgeon.surgeon$dispatch("-694828395", new Object[]{this}) : this.b;
        }

        public final long b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "948458337") ? ((Long) iSurgeon.surgeon$dispatch("948458337", new Object[]{this})).longValue() : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1416197181")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1416197181", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof b) {
                    b bVar = (b) obj;
                    if (this.a == bVar.a && i.a(this.b, bVar.b)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1700233716")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1700233716", new Object[]{this})).intValue();
            }
            long j = this.a;
            return this.b.hashCode() + (((int) (j ^ (j >>> 32))) * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2064115856") ? (String) iSurgeon.surgeon$dispatch("2064115856", new Object[]{this}) : androidx.appcompat.view.menu.a.b(new StringBuilder("EventHandlerRegistration(name="), this.a, ')');
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LifecycleEvent.values().length];
            iArr[LifecycleEvent.ON_START.ordinal()] = 1;
            iArr[LifecycleEvent.ON_RESUME.ordinal()] = 2;
            iArr[LifecycleEvent.ON_PAUSE.ordinal()] = 3;
            iArr[LifecycleEvent.ON_STOP.ordinal()] = 4;
            iArr[LifecycleEvent.ON_DESTROY.ordinal()] = 5;
            a = iArr;
        }
    }

    public static final class d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final long a;

        @NotNull
        public final Lambda b;

        public d(long j, @NotNull kv1.a<? extends u> aVar) {
            i.f(aVar, "builder");
            this.a = j;
            this.b = (Lambda) aVar;
        }

        @NotNull
        public final kv1.a<u> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2047494106") ? (kv1.a) iSurgeon.surgeon$dispatch("2047494106", new Object[]{this}) : this.b;
        }

        public final long b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-385736299") ? ((Long) iSurgeon.surgeon$dispatch("-385736299", new Object[]{this})).longValue() : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-693676919")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-693676919", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof d) {
                    d dVar = (d) obj;
                    if (this.a == dVar.a && i.a(this.b, dVar.b)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1005094336")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1005094336", new Object[]{this})).intValue();
            }
            long j = this.a;
            return this.b.hashCode() + (((int) (j ^ (j >>> 32))) * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1082528196") ? (String) iSurgeon.surgeon$dispatch("1082528196", new Object[]{this}) : androidx.appcompat.view.menu.a.b(new StringBuilder("WidgetRegistration(name="), this.a, ')');
        }
    }

    @NotNull
    public final x0 a() {
        AHEEngineConfig aHEEngineConfigA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-703786928")) {
            return (x0) iSurgeon.surgeon$dispatch("-703786928", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1784627642")) {
            aHEEngineConfigA = (AHEEngineConfig) iSurgeon2.surgeon$dispatch("1784627642", new Object[]{this});
        } else {
            String str = this.a;
            aHEEngineConfigA = new AHEEngineConfig.a(str).k(true).g(str).d().a();
            i.e(aHEEngineConfigA, "Builder(bizType)\n       …NCE)\n            .build()");
        }
        return new x0(aHEEngineConfigA);
    }

    public final void b(@NotNull x0 x0Var, @NotNull LifecycleEvent lifecycleEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-546365631")) {
            iSurgeon.surgeon$dispatch("-546365631", new Object[]{this, x0Var, lifecycleEvent});
            return;
        }
        i.f(x0Var, "router");
        i.f(lifecycleEvent, "event");
        AHEngine aHEngineH = x0Var.h();
        if (aHEngineH == null) {
            return;
        }
        int i = c.a[lifecycleEvent.ordinal()];
        if (i == 1) {
            aHEngineH.I();
            return;
        }
        if (i == 2) {
            aHEngineH.D();
            return;
        }
        if (i == 3) {
            aHEngineH.C();
        } else if (i == 4) {
            aHEngineH.J();
        } else {
            if (i != 5) {
                return;
            }
            aHEngineH.B();
        }
    }

    public final void c(@NotNull x0 x0Var) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1052122645")) {
            iSurgeon.surgeon$dispatch("1052122645", new Object[]{this, x0Var});
            return;
        }
        i.f(x0Var, "router");
        int i2 = 0;
        for (Object obj : this.b) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                r.l();
                throw null;
            }
            d dVar = (d) obj;
            x0Var.q(dVar.b(), (u) dVar.a().invoke());
            i2 = i3;
        }
        int i4 = 0;
        for (Object obj2 : this.c) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                r.l();
                throw null;
            }
            b bVar = (b) obj2;
            x0Var.n(bVar.b(), (a1) bVar.a().invoke());
            i4 = i5;
        }
        for (Object obj3 : this.d) {
            int i6 = i + 1;
            if (i < 0) {
                r.l();
                throw null;
            }
            a aVar = (a) obj3;
            x0Var.m(aVar.a(), (v4.a) aVar.b().invoke());
            i = i6;
        }
    }
}
