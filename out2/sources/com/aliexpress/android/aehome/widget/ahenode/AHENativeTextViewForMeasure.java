package com.aliexpress.android.aehome.widget.ahenode;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.view.AHENativeTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHENativeTextViewForMeasure extends AHENativeTextView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public AHENativeTextViewForMeasure(Context context) {
        super(context);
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
    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1223532648")) {
            iSurgeon.surgeon$dispatch("1223532648", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super/*android.widget.TextView*/.onMeasure(i, i2);
        }
    }

    public AHENativeTextViewForMeasure(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AHENativeTextViewForMeasure(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
