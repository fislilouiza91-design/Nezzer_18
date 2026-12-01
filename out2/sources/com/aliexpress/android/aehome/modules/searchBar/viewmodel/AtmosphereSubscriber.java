package com.aliexpress.android.aehome.modules.searchBar.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.event.HomeEventBus;
import com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$wireRendererChain$atmosphere$1;
import com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$wireRendererChain$atmosphere$2;
import com.aliexpress.android.aehome.modules.searchBar.types.RefreshReason;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AtmosphereSubscriber implements vv.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final char[] i = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    @NotNull
    public final HomeEventBus a;

    @NotNull
    public final SearchBarModule$wireRendererChain$atmosphere$1 b;

    @NotNull
    public final SearchBarModule$wireRendererChain$atmosphere$2 c;
    public volatile int d;

    @Nullable
    public volatile vv.e e;

    @NotNull
    public final LinkedHashMap<String, Object> f;

    @NotNull
    public final char[] g;

    @NotNull
    public final String[] h;

    /* JADX INFO: renamed from: com.aliexpress.android.aehome.modules.searchBar.viewmodel.AtmosphereSubscriber$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", InitSecurityBridge.BLANK_STRING, "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public final class AnonymousClass1 extends Lambda implements kv1.a<Boolean> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Boolean m238invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "715800193") ? (Boolean) iSurgeon.surgeon$dispatch("715800193", new Object[]{this}) : Boolean.FALSE;
        }
    }

    public AtmosphereSubscriber(@NotNull HomeEventBus homeEventBus, @NotNull SearchBarModule$wireRendererChain$atmosphere$1 searchBarModule$wireRendererChain$atmosphere$1, @NotNull SearchBarModule$wireRendererChain$atmosphere$2 searchBarModule$wireRendererChain$atmosphere$2) {
        i.f(homeEventBus, "eventBus");
        this.a = homeEventBus;
        this.b = searchBarModule$wireRendererChain$atmosphere$1;
        this.c = searchBarModule$wireRendererChain$atmosphere$2;
        this.d = Integer.MIN_VALUE;
        this.f = new LinkedHashMap<>(2);
        this.g = new char[7];
        this.h = new String[101];
    }

    public static final void b(AtmosphereSubscriber atmosphereSubscriber, vv.e eVar) {
        atmosphereSubscriber.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2079803335")) {
            iSurgeon.surgeon$dispatch("-2079803335", new Object[]{atmosphereSubscriber, eVar});
            return;
        }
        if (eVar.equals(atmosphereSubscriber.e)) {
            return;
        }
        atmosphereSubscriber.e = eVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap(3);
        Integer numB = eVar.b();
        if (numB != null && numB.intValue() != 0) {
            linkedHashMap.put("backgroundColor", numB);
        }
        linkedHashMap.put("motionBorderColor", (eVar.d() && ((Boolean) atmosphereSubscriber.c.invoke()).booleanValue()) ? "#FFFFFFFF" : "#B3191919");
        atmosphereSubscriber.b.invoke(linkedHashMap, RefreshReason.Atmosphere);
    }

    @Override // vv.c
    public final void a(int i2, int i3) {
        int iIntValue;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "605093150")) {
            iSurgeon.surgeon$dispatch("605093150", new Object[]{this, Integer.valueOf(i2), Integer.valueOf(i3)});
            return;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if (i2 == this.d) {
            return;
        }
        this.d = i2;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1206468848")) {
            iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("-1206468848", new Object[]{this, Integer.valueOf(i2), Integer.valueOf(i3)})).intValue();
        } else if (i3 <= 0 || (iIntValue = (int) ((((long) i2) * 100) / ((long) i3))) < 0) {
            iIntValue = 0;
        } else if (iIntValue > 100) {
            iIntValue = 100;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "836235091")) {
            str = (String) iSurgeon3.surgeon$dispatch("836235091", new Object[]{this, Integer.valueOf(iIntValue)});
        } else {
            if (iIntValue < 0) {
                iIntValue = 0;
            } else if (iIntValue > 100) {
                iIntValue = 100;
            }
            String[] strArr = this.h;
            String str2 = strArr[iIntValue];
            if (str2 == null) {
                int i4 = 255 - ((iIntValue * 31) / 100);
                char[] cArr = this.g;
                cArr[0] = '#';
                e(i4, 1);
                e(i4, 3);
                e(i4, 5);
                str2 = new String(cArr);
                strArr[iIntValue] = str2;
            }
            str = str2;
        }
        this.f.clear();
        this.f.put("motionBorderColor", str);
        invoke(this.f, RefreshReason.Atmosphere);
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1922791164")) {
            iSurgeon.surgeon$dispatch("-1922791164", new Object[]{this});
        } else {
            this.a.c("home.page.theme.changed", this, new l<Object, kotlin.l>() { // from class: com.aliexpress.android.aehome.modules.searchBar.viewmodel.AtmosphereSubscriber$attach$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m239invoke(obj);
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m239invoke(@Nullable Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1368956077")) {
                        iSurgeon2.surgeon$dispatch("1368956077", new Object[]{this, obj});
                        return;
                    }
                    vv.e eVar = obj instanceof vv.e ? (vv.e) obj : null;
                    if (eVar == null) {
                        return;
                    }
                    AtmosphereSubscriber.b(this.this$0, eVar);
                }
            });
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "872428790")) {
            iSurgeon.surgeon$dispatch("872428790", new Object[]{this});
        } else {
            this.a.d(this);
        }
    }

    public final void e(int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-613633755")) {
            iSurgeon.surgeon$dispatch("-613633755", new Object[]{this, Integer.valueOf(i2), Integer.valueOf(i3)});
            return;
        }
        char[] cArr = i;
        char c = cArr[(i2 >> 4) & 15];
        char[] cArr2 = this.g;
        cArr2[i3] = c;
        cArr2[i3 + 1] = cArr[i2 & 15];
    }
}
