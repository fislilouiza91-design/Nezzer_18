package com.aliexpress.component.ahe.view;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.sky.auth.snsuser.bean.LoginErrorInfo;
import com.alibaba.sky.auth.snsuser.bean.SnsLoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.newloginandregister.view.SNSLoginView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAELoginContainerViewWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXAELOGINCONTAINERVIEW_AELOGINCONTAINERVIEW = 4611962516892703697L;
    private SNSLoginView mSnsLoginView;

    @WidgetNode(id = AHEAELoginContainerViewWidgetNode.DXAELOGINCONTAINERVIEW_AELOGINCONTAINERVIEW)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1461112669") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1461112669", new Object[]{this, obj}) : new AHEAELoginContainerViewWidgetNode();
        }
    }

    public class a implements SNSLoginView.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(@NonNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "7422471")) {
                iSurgeon.surgeon$dispatch("7422471", new Object[]{this, str});
            }
        }

        public final void b(@NonNull String str, @Nullable SnsLoginInfo snsLoginInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1609163407")) {
                iSurgeon.surgeon$dispatch("-1609163407", new Object[]{this, str, snsLoginInfo});
            }
        }

        public final void c(@NonNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2035553605")) {
                iSurgeon.surgeon$dispatch("2035553605", new Object[]{this, str});
            }
        }

        public final void d(@NonNull String str, @Nullable LoginErrorInfo loginErrorInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1533688297")) {
                iSurgeon.surgeon$dispatch("1533688297", new Object[]{this, str, loginErrorInfo});
            }
        }
    }

    public AHEAELoginContainerViewWidgetNode() {
        init();
    }

    private void init() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "720035048")) {
            iSurgeon.surgeon$dispatch("720035048", new Object[]{this});
        } else {
            this.mSnsLoginView = new SNSLoginView(com.aidc.immortal.a.a);
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1115316422") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1115316422", new Object[]{this, obj}) : new AHEAELoginContainerViewWidgetNode();
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2022373146")) {
            iSurgeon.surgeon$dispatch("-2022373146", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super.onBindEvent(context, view, j);
        }
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1042743058")) {
            return (View) iSurgeon.surgeon$dispatch("1042743058", new Object[]{this, context});
        }
        this.mSnsLoginView.setup((Activity) context, "DX", (SNSLoginView.b) null, new a());
        return this.mSnsLoginView;
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "208730515")) {
            iSurgeon.surgeon$dispatch("208730515", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-52008664")) {
            iSurgeon.surgeon$dispatch("-52008664", new Object[]{this, context, view});
        } else {
            super.onRenderView(context, view);
        }
    }
}
