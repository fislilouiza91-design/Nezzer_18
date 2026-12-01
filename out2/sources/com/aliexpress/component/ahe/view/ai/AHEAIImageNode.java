package com.aliexpress.component.ahe.view.ai;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.view.i;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.component.ahe.view.AEBaseRemoteImageView;
import com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNodeV2;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAIImageNode extends AHEAEImageViewWidgetNodeV2 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_AI_IMAGE_NODE = 13432930274280L;
    public static final long AHE_IMAGEVIEW_SRC = 526939299;

    @WidgetNode(id = 13432930274280L)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "711589365") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("711589365", new Object[]{this, obj}) : new AHEAIImageNode();
        }
    }

    @Override // com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNodeV2, com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNode
    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1647204514") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1647204514", new Object[]{this, obj}) : new AHEAIImageNode();
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1771357270")) {
            return (View) iSurgeon.surgeon$dispatch("-1771357270", new Object[]{this, context});
        }
        RemoteImageView aEBaseRemoteImageView = new AEBaseRemoteImageView(context);
        aEBaseRemoteImageView.setTag(2131362104, Long.valueOf(System.currentTimeMillis()));
        return aEBaseRemoteImageView;
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2108182070")) {
            iSurgeon.surgeon$dispatch("2108182070", new Object[]{this, Long.valueOf(j), str});
        } else if (j == AHE_IMAGEVIEW_SRC) {
            setImageUrl(str);
        } else {
            super.onSetStringAttribute(j, str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.view.View] */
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
    public void setBackground(View view) {
        ?? r2;
        i cLipRadiusHandler;
        ?? r3;
        View view2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-337671464")) {
            iSurgeon.surgeon$dispatch("-337671464", new Object[]{this, view});
            return;
        }
        if (hasCornerRadius() && (view instanceof AEBaseRemoteImageView)) {
            AEBaseRemoteImageView aEBaseRemoteImageView = (AEBaseRemoteImageView) view;
            i iVar = new i();
            if (getCornerRadius() > 0) {
                iVar.e(view, getCornerRadius());
                view2 = view;
            } else {
                View view3 = view;
                iVar.f(view3, getCornerRadiusLeftTop(), getCornerRadiusRightTop(), getCornerRadiusLeftBottom(), getCornerRadiusRightBottom());
                view2 = view3;
            }
            aEBaseRemoteImageView.setClipRadiusHandler(iVar);
            r3 = view2;
        } else {
            r2 = view;
            boolean z = r2 instanceof AEBaseRemoteImageView;
            r3 = r2;
            if (z && (cLipRadiusHandler = ((AEBaseRemoteImageView) r2).getCLipRadiusHandler()) != null) {
                r3 = r2;
                cLipRadiusHandler.e((View) r2, CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                r3 = r2;
            }
        }
        r3 = r2;
        super.setBackground((View) r3);
    }
}
