package com.aliexpress.android.tracking.ui.floors.base;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import lt.d;
import o90.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/tracking/ui/floors/base/NativeFloorViewHolder;", "Llt/d;", "T", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "harness-tracking_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class NativeFloorViewHolder<T extends d> extends ANCHolder<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final a a;

    @Nullable
    public IDMComponent b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeFloorViewHolder(@NotNull View view, @NotNull a aVar) {
        super(view);
        i.f(aVar, "tracker");
        this.a = aVar;
        this.c = -1;
    }

    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public void onBind(@Nullable T t) {
        IDMComponent data;
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1642970034")) {
            iSurgeon.surgeon$dispatch("1642970034", new Object[]{this, t});
            return;
        }
        IDMComponent data2 = t != null ? t.getData() : null;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "388448717")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("388448717", new Object[]{this, data2})).booleanValue();
        } else {
            IDMComponent iDMComponent = this.b;
            if (iDMComponent == null || iDMComponent != data2 || iDMComponent.getModifiedCount() != this.c) {
                zBooleanValue = false;
            }
        }
        if (zBooleanValue || t == null || (data = t.getData()) == null) {
            return;
        }
        this.b = data;
        this.c = data.getModifiedCount();
    }

    @Override // com.aliexpress.anc.adapter.multitype.BaseViewHolder, com.aliexpress.anc.adapter.base.AbstractANCViewHolder, com.aliexpress.anc.adapter.base.AbstractVH
    public final void onVisibleChanged(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1922936976")) {
            iSurgeon.surgeon$dispatch("-1922936976", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        super.onVisibleChanged(z);
        a aVar = this.a;
        if (z) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "2006482245")) {
                iSurgeon2.surgeon$dispatch("2006482245", new Object[]{this});
                return;
            } else {
                aVar.a(this.b, true);
                return;
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1699199062")) {
            iSurgeon3.surgeon$dispatch("-1699199062", new Object[]{this});
        } else {
            aVar.a(this.b, false);
        }
    }
}
