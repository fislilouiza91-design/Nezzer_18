package com.lazada.msg.ui.data.repository;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.data.model.req.ButtonsReq;
import kotlin.e;
import kotlin.f;
import nm1.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class IMCloudRepository {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final e<IMCloudRepository> b = f.b(new kv1.a<IMCloudRepository>() { // from class: com.lazada.msg.ui.data.repository.IMCloudRepository$Companion$instance$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final IMCloudRepository m83invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1515520670") ? (IMCloudRepository) iSurgeon.surgeon$dispatch("1515520670", new Object[]{this}) : new IMCloudRepository();
        }
    });

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final IMCloudRepository a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1060118636") ? (IMCloudRepository) iSurgeon.surgeon$dispatch("-1060118636", new Object[]{this}) : (IMCloudRepository) IMCloudRepository.b.getValue();
        }
    }

    @NotNull
    public static final IMCloudRepository b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2080922676") ? (IMCloudRepository) iSurgeon.surgeon$dispatch("-2080922676", new Object[0]) : a.a();
    }

    @NotNull
    public final c a(@NotNull ButtonsReq buttonsReq) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-745943002") ? (c) iSurgeon.surgeon$dispatch("-745943002", new Object[]{this, buttonsReq}) : c.a.b("mtop.global.im.app.buyer.button.get", buttonsReq.getParams(), new so1.a());
    }
}
