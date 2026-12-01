package com.lazada.msg.ui.view;

import android.widget.ImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nImageView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageView.kt\ncom/lazada/msg/ui/view/ImageViewKt$waitForLayout$pending$1\n*L\n1#1,91:1\n*E\n"})
public final class c implements j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ b a;
    public final /* synthetic */ ImageView b;

    public c(b bVar, ImageView imageView) {
        this.a = bVar;
        this.b = imageView;
    }

    @Override // com.lazada.msg.ui.view.j
    public final void b(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1776668990")) {
            iSurgeon.surgeon$dispatch("-1776668990", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        this.a.b(i, i2);
        ImageView imageView = this.b;
        Object tag = imageView.getTag(2131368474);
        i iVar = tag instanceof i ? (i) tag : null;
        if (iVar != null) {
            iVar.b();
            imageView.setTag(2131368474, null);
        }
    }
}
