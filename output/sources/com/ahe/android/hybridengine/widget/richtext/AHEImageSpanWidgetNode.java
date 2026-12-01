package com.ahe.android.hybridengine.widget.richtext;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHEImageWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.ahe.android.hybridengine.widget.w;
import com.ahe.android.hybridengine.widget.z;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import p4.j;
import p4.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@WidgetNode(id = AHEImageSpanWidgetNode.AHEIMAGESPAN_IMAGESPAN)
public class AHEImageSpanWidgetNode extends AHEImageWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHEIMAGESPAN_IMAGESPAN = 7700670379007126142L;
    public static final long DXIMAGESPAN_CORNERRADIUS = 6313115730157071869L;
    public static final long DXIMAGESPAN_ISTRUNCATED = -1735247218921453423L;
    public static final long DXIMAGESPAN_LINK = 35873943762L;
    public static final long DXIMAGESPAN_ONLINK = 9859228430928305L;
    public static final long DXIMAGESPAN_ONPRESS = 5176476879387311985L;
    public static final long DXIMAGESPAN_PRESS = 19050239308914L;
    private g cacheImage;
    private boolean isTruncated;
    private String link;
    private g6.a mImageNode;
    private String press;

    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1107131347") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1107131347", new Object[]{this, obj}) : new AHEImageSpanWidgetNode();
        }
    }

    public class a implements g6.b.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ long f8155a;

        public a(long j12) {
            this.f8155a = j12;
        }

        public final void a(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "75212879")) {
                iSurgeon.surgeon$dispatch("75212879", new Object[]{this, str});
                return;
            }
            j jVar = new j(this.f8155a);
            jVar.f(str);
            AHEImageSpanWidgetNode.this.postEvent(jVar);
        }
    }

    public class b implements g6.b.InterfaceC0554b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ long f8157a;

        public b(long j12) {
            this.f8157a = j12;
        }

        public final boolean a(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1642366646")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1642366646", new Object[]{this, str})).booleanValue();
            }
            k kVar = new k(this.f8157a);
            kVar.f(str);
            AHEImageSpanWidgetNode.this.postEvent(kVar);
            return true;
        }
    }

    public class c implements g6.b.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "96122669")) {
                iSurgeon.surgeon$dispatch("96122669", new Object[]{this});
            } else {
                AHEImageSpanWidgetNode.this.postEvent(new p4.c(18903999933159L));
            }
        }
    }

    public class d implements g6.b.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "6582666")) {
                iSurgeon.surgeon$dispatch("6582666", new Object[]{this});
            } else {
                AHEImageSpanWidgetNode.this.postEvent(new p4.c(-6544685697300501093L));
            }
        }
    }

    public class e implements f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g6.a f8161a;

        public e(g6.a aVar) {
            this.f8161a = aVar;
        }

        @Override // com.ahe.android.hybridengine.widget.richtext.AHEImageSpanWidgetNode.f
        public final void a(Bitmap bitmap) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-898089701")) {
                iSurgeon.surgeon$dispatch("-898089701", new Object[]{this, bitmap});
                return;
            }
            AHEImageSpanWidgetNode aHEImageSpanWidgetNode = AHEImageSpanWidgetNode.this;
            if (aHEImageSpanWidgetNode.cacheImage == null) {
                String imageUrl = aHEImageSpanWidgetNode.getImageUrl();
                g gVar = new g();
                gVar.f8164b = imageUrl;
                gVar.f8163a = bitmap;
                aHEImageSpanWidgetNode.cacheImage = gVar;
            } else {
                aHEImageSpanWidgetNode.cacheImage.f8163a = bitmap;
                aHEImageSpanWidgetNode.cacheImage.f8164b = aHEImageSpanWidgetNode.getImageUrl();
            }
            aHEImageSpanWidgetNode.onImageLoad(bitmap, this.f8161a);
        }
    }

    public interface f {
        void a(Bitmap bitmap);
    }

    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Bitmap f8163a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f8164b;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEImageWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-846207594") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-846207594", new Object[]{this, obj}) : new AHEImageSpanWidgetNode();
    }

    @Override // com.ahe.android.hybridengine.widget.AHEImageWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public boolean changed(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "91605740")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("91605740", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        if (!(aHEWidgetNode instanceof AHEImageSpanWidgetNode)) {
            return true;
        }
        AHEImageSpanWidgetNode aHEImageSpanWidgetNode = (AHEImageSpanWidgetNode) aHEWidgetNode;
        if (!isSameText(getImageUrl(), aHEImageSpanWidgetNode.getImageUrl()) || getLayoutHeight() != aHEImageSpanWidgetNode.getLayoutHeight() || getLayoutWidth() != aHEImageSpanWidgetNode.getLayoutWidth() || getAspectRatio() != aHEImageSpanWidgetNode.getAspectRatio()) {
            return true;
        }
        aHEImageSpanWidgetNode.cacheImage = this.cacheImage;
        return false;
    }

    public g6.a generateImageNode(boolean z12, boolean z13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1869829299")) {
            return (g6.a) iSurgeon.surgeon$dispatch("-1869829299", new Object[]{this, Boolean.valueOf(z12), Boolean.valueOf(z13)});
        }
        if (getLayoutWidth() <= 0 && getLayoutHeight() <= 0) {
            return null;
        }
        g6.a.i iVar = new g6.a.i();
        iVar.g(getLayoutWidth()).c(getLayoutHeight()).d(this.link).e(this.press).f(getAspectRatio()).b(getCornerRadius());
        g6.a aVarA = iVar.a();
        if (z12) {
            startDownload(aVarA, z13);
        }
        this.mImageNode = aVarA;
        return aVarA;
    }

    public String getLink() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-555191186") ? (String) iSurgeon.surgeon$dispatch("-555191186", new Object[]{this}) : this.link;
    }

    public String getPress() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1713965051") ? (String) iSurgeon.surgeon$dispatch("-1713965051", new Object[]{this}) : this.press;
    }

    public boolean isTruncated() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1413723186") ? ((Boolean) iSurgeon.surgeon$dispatch("1413723186", new Object[]{this})).booleanValue() : this.isTruncated;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBindEvent(Context context, View view, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1199830506")) {
            iSurgeon.surgeon$dispatch("-1199830506", new Object[]{this, context, view, Long.valueOf(j12)});
            return;
        }
        if (this.mImageNode == null) {
            if (m4.a.w(this)) {
                return;
            }
            super.onBindEvent(context, view, j12);
            return;
        }
        if (j12 == 9859228430928305L && !TextUtils.isEmpty(this.link)) {
            this.mImageNode.i(new a(j12));
            return;
        }
        if (j12 == 5176476879387311985L && !TextUtils.isEmpty(this.press)) {
            this.mImageNode.j(new b(j12));
            return;
        }
        if (j12 == 18903999933159L) {
            this.mImageNode.l(new c());
        } else if (j12 == -6544685697300501093L) {
            this.mImageNode.k(new d());
        } else {
            if (m4.a.w(this)) {
                return;
            }
            super.onBindEvent(context, view, j12);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEImageWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-538365534")) {
            iSurgeon.surgeon$dispatch("-538365534", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z12)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEImageSpanWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z12);
        AHEImageSpanWidgetNode aHEImageSpanWidgetNode = (AHEImageSpanWidgetNode) aHEWidgetNode;
        this.link = aHEImageSpanWidgetNode.link;
        this.press = aHEImageSpanWidgetNode.press;
        this.isTruncated = aHEImageSpanWidgetNode.isTruncated;
        this.mImageNode = aHEImageSpanWidgetNode.mImageNode;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEImageWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-593291294")) {
            return (View) iSurgeon.surgeon$dispatch("-593291294", new Object[]{this, context});
        }
        if (m4.a.w(this)) {
            return null;
        }
        return super.onCreateView(context);
    }

    public void onImageLoad(Bitmap bitmap, g6.a aVar) {
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-951194635")) {
            iSurgeon.surgeon$dispatch("-951194635", new Object[]{this, bitmap, aVar});
            return;
        }
        if (bitmap == null) {
            return;
        }
        aVar.g(bitmap);
        AHEWidgetNode parentWidget = getParentWidget();
        if (parentWidget instanceof AHEGroupSpanWidgetNode) {
            parentWidget = parentWidget.getParentWidget();
        }
        if (parentWidget.getWRView() != null) {
            view = parentWidget.getWRView().get();
        } else {
            view = (parentWidget.getReferenceNode() == null || parentWidget.getReferenceNode().getWRView() == null) ? null : parentWidget.getReferenceNode().getWRView().get();
        }
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEImageWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onMeasure(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1255732637")) {
            iSurgeon.surgeon$dispatch("-1255732637", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            super.onMeasure(i12, i13);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEImageWidgetNode, com.ahe.android.hybridengine.d1
    public void onPrefetchSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1494884523")) {
            iSurgeon.surgeon$dispatch("-1494884523", new Object[]{this});
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEImageWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "770533976")) {
            iSurgeon.surgeon$dispatch("770533976", new Object[]{this, context, view});
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEImageWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j12, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1209585105")) {
            iSurgeon.surgeon$dispatch("1209585105", new Object[]{this, Long.valueOf(j12), Integer.valueOf(i12)});
        } else if (j12 == -1735247218921453423L) {
            this.isTruncated = i12 != 0;
        } else {
            super.onSetIntAttribute(j12, i12);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEImageWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetStringAttribute(long j12, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-556819858")) {
            iSurgeon.surgeon$dispatch("-556819858", new Object[]{this, Long.valueOf(j12), str});
            return;
        }
        if (j12 == 35873943762L) {
            this.link = str;
        } else if (j12 == 19050239308914L) {
            this.press = str;
        } else {
            super.onSetStringAttribute(j12, str);
        }
    }

    public void setLink(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-323814352")) {
            iSurgeon.surgeon$dispatch("-323814352", new Object[]{this, str});
        } else {
            this.link = str;
        }
    }

    public void setPress(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "898058513")) {
            iSurgeon.surgeon$dispatch("898058513", new Object[]{this, str});
        } else {
            this.press = str;
        }
    }

    public void setTruncated(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1948354264")) {
            iSurgeon.surgeon$dispatch("-1948354264", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.isTruncated = z12;
        }
    }

    public void startDownload(g6.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1754017109")) {
            iSurgeon.surgeon$dispatch("-1754017109", new Object[]{this, aVar});
        } else {
            startDownload(aVar, true);
        }
    }

    public void startDownload(g6.a aVar, boolean z12) {
        z zVarG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1460090249")) {
            iSurgeon.surgeon$dispatch("1460090249", new Object[]{this, aVar, Boolean.valueOf(z12)});
            return;
        }
        if (aVar == null) {
            return;
        }
        if (this.cacheImage != null && getImageUrl() != null) {
            g gVar = this.cacheImage;
            String str = gVar.f8164b;
            Bitmap bitmap = gVar.f8163a;
            if (getImageUrl().equals(str)) {
                onImageLoad(bitmap, aVar);
                return;
            }
        }
        w wVarD = com.ahe.android.hybridengine.j.d(getAHERuntimeContext());
        if (wVarD == null || getAHERuntimeContext() == null || getAHERuntimeContext().q() == null) {
            return;
        }
        String imageUrl = getImageUrl();
        if (!z12 && !TextUtils.isEmpty(imageUrl) && (zVarG = com.ahe.android.hybridengine.j.g()) != null) {
            String strA = zVarG.a(imageUrl, aVar.d(), aVar.c(), buildSimpleImageOption());
            if (!TextUtils.isEmpty(strA)) {
                imageUrl = strA;
            }
        }
        aVar.n();
        wVarD.a(getAHERuntimeContext().q(), imageUrl, new e(aVar));
    }
}
