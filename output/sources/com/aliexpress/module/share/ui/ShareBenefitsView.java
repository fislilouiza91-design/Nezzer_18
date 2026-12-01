package com.aliexpress.module.share.ui;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.share.service.pojo.ShareInfoResult;
import java.util.List;
import rz0.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ShareBenefitsView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public ListView mBenefitsView;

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
    public ShareBenefitsView(Context context) {
        LinearLayout.LayoutParams layoutParams;
        super(context);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "369570811")) {
            layoutParams = (LinearLayout.LayoutParams) iSurgeon.surgeon$dispatch("369570811", new Object[]{this});
        } else {
            layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 1;
        }
        setLayoutParams(layoutParams);
        setOrientation(1);
    }

    public void renderBenefits(ShareInfoResult shareInfoResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1146510524")) {
            iSurgeon.surgeon$dispatch("1146510524", new Object[]{this, shareInfoResult});
            return;
        }
        ListView listView = this.mBenefitsView;
        if (listView != null) {
            Context context = getContext();
            List<String> list = shareInfoResult.benefits.benefits;
            String str = shareInfoResult.displayInfo.numBgr;
            a aVar = new a();
            aVar.f67748a = context;
            aVar.f67749b = list;
            aVar.f67750c = str;
            listView.setAdapter((ListAdapter) aVar);
        }
    }
}
