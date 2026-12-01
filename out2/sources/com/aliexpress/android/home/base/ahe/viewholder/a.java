package com.aliexpress.android.home.base.ahe.viewholder;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final C0057a c = new C0057a();

    @NotNull
    public final LinkedHashMap a = new LinkedHashMap();

    @Nullable
    public KRHomeFragmentV5.initTopStickyStrip.2 b;

    /* JADX INFO: renamed from: com.aliexpress.android.home.base.ahe.viewholder.a$a, reason: collision with other inner class name */
    public static final class C0057a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a(@NotNull IAncItemModel iAncItemModel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1610790181")) {
                return (String) iSurgeon.surgeon$dispatch("-1610790181", new Object[]{this, iAncItemModel});
            }
            i.f(iAncItemModel, "viewModel");
            return iAncItemModel.getFloorType() + '_' + iAncItemModel.getFloorName();
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "111795594")) {
            iSurgeon.surgeon$dispatch("111795594", new Object[]{this});
            return;
        }
        LinkedHashMap linkedHashMap = this.a;
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            ((b) ((Map.Entry) it.next()).getValue()).d();
        }
        linkedHashMap.clear();
    }

    @Nullable
    public final l<Boolean, kotlin.l> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1665249401") ? (l) iSurgeon.surgeon$dispatch("-1665249401", new Object[]{this}) : this.b;
    }

    @NotNull
    public final b c(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1663849994")) {
            return (b) iSurgeon.surgeon$dispatch("-1663849994", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str)) {
            return new b();
        }
        b bVar = (b) this.a.get(str);
        return bVar == null ? new b() : bVar;
    }

    public final void d(@Nullable KRHomeFragmentV5.initTopStickyStrip.2 r5) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-41480441")) {
            iSurgeon.surgeon$dispatch("-41480441", new Object[]{this, r5});
        } else {
            this.b = r5;
        }
    }
}
