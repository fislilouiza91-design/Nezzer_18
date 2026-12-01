package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AEBaseRemoteImageView extends RemoteImageView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public com.ahe.android.hybridengine.view.i C;

    public AEBaseRemoteImageView(Context context) {
        super(context);
    }

    public com.ahe.android.hybridengine.view.i getCLipRadiusHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1721059207") ? (com.ahe.android.hybridengine.view.i) iSurgeon.surgeon$dispatch("1721059207", new Object[]{this}) : this.C;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1830982960")) {
            iSurgeon.surgeon$dispatch("1830982960", new Object[]{this, canvas});
            return;
        }
        try {
            com.ahe.android.hybridengine.view.i iVar = this.C;
            if (iVar == null) {
                super.onDraw(canvas);
            } else {
                if (iVar.d()) {
                    super.onDraw(canvas);
                    return;
                }
                this.C.b(this, canvas);
                super.onDraw(canvas);
                this.C.a(this, canvas);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setClipRadiusHandler(com.ahe.android.hybridengine.view.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1807968095")) {
            iSurgeon.surgeon$dispatch("1807968095", new Object[]{this, iVar});
        } else {
            this.C = iVar;
        }
    }

    public AEBaseRemoteImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
