package com.aliexpress.component.ahe.view.ai.multitext;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.j;
import com.ahe.android.hybridengine.widget.AHEImageWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.richtext.AHEImageSpanWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.ahe.android.hybridengine.widget.w;
import com.ahe.android.hybridengine.widget.z;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.view.AHEAERankingAnimationViewWidgetNode;
import com.aliexpress.component.ahe.view.ai.AHEAIImageNode;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class VirtualImageNode extends AHEWidgetNode implements g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_AI_VIRTUAL_IMAGE_NODE = -4381908656947098666L;
    private static final String NO_URL_TEXT = "[image]";
    static LruCache<String, Integer> resCache = new LruCache<>(10);
    double aspectRatio;
    boolean asyncImageLoad;
    private d cacheImage;
    boolean forceOriginal;
    String imageName;
    private com.aliexpress.component.ahe.view.ai.multitext.c mCachedSpans;
    String src;
    int verticalAlign;
    private int mWidth = -1;
    private int mHeight = -1;
    private final com.aliexpress.component.ahe.view.ai.multitext.d<VirtualImageNode> mSpanCreator = new f();

    @WidgetNode(id = VirtualImageNode.AHE_AI_VIRTUAL_IMAGE_NODE)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1902393752") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1902393752", new Object[]{this, obj}) : new VirtualImageNode();
        }
    }

    public class a implements AHEImageSpanWidgetNode.f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void a(Bitmap bitmap) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1220245310")) {
                iSurgeon.surgeon$dispatch("-1220245310", new Object[]{this, bitmap});
                return;
            }
            VirtualImageNode virtualImageNode = VirtualImageNode.this;
            if (virtualImageNode.cacheImage == null) {
                String src = virtualImageNode.getSrc();
                d dVar = new d();
                dVar.b = src;
                dVar.a = bitmap;
                virtualImageNode.cacheImage = dVar;
            } else {
                virtualImageNode.cacheImage.a = bitmap;
                virtualImageNode.cacheImage.b = virtualImageNode.getSrc();
            }
            virtualImageNode.loadComplete(bitmap);
        }
    }

    public class b implements f6.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public void onClick(@NonNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1533999424")) {
                iSurgeon.surgeon$dispatch("1533999424", new Object[]{this, view});
            } else {
                VirtualImageNode.this.postEvent(new p4.c(18903999933159L));
            }
        }
    }

    public class c implements f6.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        public final boolean onLongClick(@NonNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1856409593")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1856409593", new Object[]{this, view})).booleanValue();
            }
            VirtualImageNode.this.postEvent(new p4.c(-6544685697300501093L));
            return true;
        }
    }

    public static class d {
        public Bitmap a;
        public String b;
    }

    public static class e extends AsyncTask<Void, Void, Drawable> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public String a;
        public Context b;
        public WeakReference<VirtualImageNode> c;

        @Nullable
        public final Drawable a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1095936478")) {
                return (Drawable) iSurgeon.surgeon$dispatch("-1095936478", new Object[]{this});
            }
            String str = this.a;
            Context context = this.b;
            int drawableId = VirtualImageNode.getDrawableId(context, str);
            if (drawableId == 0) {
                return null;
            }
            try {
                return context.getDrawable(drawableId);
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // android.os.AsyncTask
        public final Drawable doInBackground(Void[] voidArr) {
            Void[] voidArr2 = voidArr;
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2101157698") ? (Drawable) iSurgeon.surgeon$dispatch("-2101157698", new Object[]{this, voidArr2}) : a();
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Drawable drawable) {
            Drawable drawable2 = drawable;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1542061690")) {
                iSurgeon.surgeon$dispatch("1542061690", new Object[]{this, drawable2});
                return;
            }
            VirtualImageNode virtualImageNode = this.c.get();
            if (virtualImageNode == null || drawable2 == null) {
                return;
            }
            virtualImageNode.loadComplete(VirtualImageNode.drawableToBitmap(drawable2));
        }
    }

    public static Bitmap drawableToBitmap(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1778113303")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("1778113303", new Object[]{drawable});
        }
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(Math.max(drawable.getIntrinsicWidth(), 1), Math.max(drawable.getIntrinsicHeight(), 1), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static int getDrawableId(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1113896807")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1113896807", new Object[]{context, str})).intValue();
        }
        if (context == null || TextUtils.isEmpty(str)) {
            return 0;
        }
        Integer numValueOf = resCache.get(str);
        if (numValueOf == null) {
            try {
                int identifier = context.getResources().getIdentifier(str, "drawable", context.getPackageName());
                Integer numValueOf2 = Integer.valueOf(identifier);
                if (identifier == 0) {
                    numValueOf = Integer.valueOf(context.getResources().getIdentifier(str, "drawable", context.getPackageName() + ".ugc"));
                } else {
                    numValueOf = numValueOf2;
                }
                resCache.put(str, numValueOf);
            } catch (Exception unused) {
                return 0;
            }
        }
        return numValueOf.intValue();
    }

    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "749155841") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("749155841", new Object[]{this, obj}) : new VirtualImageNode();
    }

    public AHEImageWidgetNode.e buildSimpleImageOption() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-933633008")) {
            return (AHEImageWidgetNode.e) iSurgeon.surgeon$dispatch("-933633008", new Object[]{this});
        }
        AHEImageWidgetNode.e eVar = new AHEImageWidgetNode.e();
        eVar.b = getAHERuntimeContext().p().h();
        getAHERuntimeContext().p().g();
        return eVar;
    }

    public void generateSpans() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1010969703")) {
            iSurgeon.surgeon$dispatch("-1010969703", new Object[]{this});
        } else if (this.mCachedSpans == null) {
            this.mCachedSpans = this.mSpanCreator.a(this);
        }
    }

    public double getAspectRatio() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-970813106") ? ((Double) iSurgeon.surgeon$dispatch("-970813106", new Object[]{this})).doubleValue() : this.aspectRatio;
    }

    public int getImageHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1478715612")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1478715612", new Object[]{this})).intValue();
        }
        int i = this.mHeight;
        if (i > 0) {
            return i;
        }
        initHeight();
        return this.mHeight;
    }

    public int getImageWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1659893441")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1659893441", new Object[]{this})).intValue();
        }
        int i = this.mWidth;
        if (i > 0) {
            return i;
        }
        initWidth();
        return this.mWidth;
    }

    public String getSrc() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2047575535") ? (String) iSurgeon.surgeon$dispatch("-2047575535", new Object[]{this}) : this.src;
    }

    @Override // com.aliexpress.component.ahe.view.ai.multitext.g
    public String getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1675950506")) {
            return (String) iSurgeon.surgeon$dispatch("-1675950506", new Object[]{this});
        }
        int marginLeft = getMarginLeft();
        int marginRight = getMarginRight();
        StringBuilder sb = new StringBuilder();
        String str = InitSecurityBridge.BLANK_STRING;
        sb.append(marginLeft > 0 ? " " : InitSecurityBridge.BLANK_STRING);
        sb.append(NO_URL_TEXT);
        if (marginRight > 0) {
            str = " ";
        }
        sb.append(str);
        return sb.toString();
    }

    public int getVerticalAlign() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-57891401") ? ((Integer) iSurgeon.surgeon$dispatch("-57891401", new Object[]{this})).intValue() : this.verticalAlign;
    }

    public void initHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "178904614")) {
            iSurgeon.surgeon$dispatch("178904614", new Object[]{this});
            return;
        }
        if (getHeight() > 0) {
            this.mHeight = getHeight();
        } else if (getWidth() <= 0 || this.aspectRatio <= 0.0d) {
            this.mHeight = 0;
        } else {
            this.mHeight = (int) (((double) getWidth()) / this.aspectRatio);
        }
    }

    public void initWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1857261495")) {
            iSurgeon.surgeon$dispatch("1857261495", new Object[]{this});
            return;
        }
        if (getWidth() > 0) {
            this.mWidth = getWidth();
        } else if (getHeight() <= 0 || this.aspectRatio <= 0.0d) {
            this.mWidth = 0;
        } else {
            this.mWidth = (int) (((double) getHeight()) * this.aspectRatio);
        }
    }

    public boolean isAsyncImageLoad() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2024762866") ? ((Boolean) iSurgeon.surgeon$dispatch("2024762866", new Object[]{this})).booleanValue() : this.asyncImageLoad;
    }

    public boolean isForceOriginal() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2008477185") ? ((Boolean) iSurgeon.surgeon$dispatch("-2008477185", new Object[]{this})).booleanValue() : this.forceOriginal;
    }

    public boolean isVirtualWidgetNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-229946646")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-229946646", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void loadComplete(Bitmap bitmap) {
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "580214448")) {
            iSurgeon.surgeon$dispatch("580214448", new Object[]{this, bitmap});
            return;
        }
        if (bitmap == null) {
            return;
        }
        setImage(bitmap);
        AHEWidgetNode parentWidget = getParentWidget();
        if (parentWidget == null) {
            return;
        }
        if (parentWidget instanceof MultiTextFragmentNode) {
            parentWidget = parentWidget.getParentWidget();
        }
        if (parentWidget.getWRView() != null) {
            view = (View) parentWidget.getWRView().get();
        } else {
            view = (parentWidget.getReferenceNode() == null || parentWidget.getReferenceNode().getWRView() == null) ? null : (View) parentWidget.getReferenceNode().getWRView().get();
        }
        if (view != null) {
            view.invalidate();
        }
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "170429003")) {
            iSurgeon.surgeon$dispatch("170429003", new Object[]{this, context, view, Long.valueOf(j)});
            return;
        }
        if (j == 18903999933159L) {
            if (this.mCachedSpans == null) {
                generateSpans();
            }
            if (this.mCachedSpans.a() == null) {
                return;
            }
            this.mCachedSpans.a().b(new b());
            return;
        }
        if (j == -6544685697300501093L) {
            if (this.mCachedSpans == null) {
                generateSpans();
            }
            if (this.mCachedSpans.b() == null) {
                return;
            }
            this.mCachedSpans.b().c(new c());
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1493485901")) {
            iSurgeon.surgeon$dispatch("1493485901", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        super.onClone(aHEWidgetNode, z);
        if (aHEWidgetNode instanceof VirtualImageNode) {
            VirtualImageNode virtualImageNode = (VirtualImageNode) aHEWidgetNode;
            this.src = virtualImageNode.src;
            this.imageName = virtualImageNode.imageName;
            this.aspectRatio = virtualImageNode.aspectRatio;
            this.asyncImageLoad = virtualImageNode.asyncImageLoad;
            this.forceOriginal = virtualImageNode.forceOriginal;
            this.verticalAlign = virtualImageNode.verticalAlign;
        }
    }

    public void onSetDoubleAttribute(long j, double d2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1943589809")) {
            iSurgeon.surgeon$dispatch("-1943589809", new Object[]{this, Long.valueOf(j), Double.valueOf(d2)});
        } else if (AHEAERankingAnimationViewWidgetNode.DXAERANKINGANIMATIONVIEW_ASPECTRATIO == j) {
            this.aspectRatio = d2;
        } else {
            super.onSetDoubleAttribute(j, d2);
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1357753468")) {
            iSurgeon.surgeon$dispatch("1357753468", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == 7022890534141113682L) {
            this.verticalAlign = i;
        } else if (j == -6490331624039946159L) {
            this.forceOriginal = i != 0;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1152742809")) {
            iSurgeon.surgeon$dispatch("1152742809", new Object[]{this, Long.valueOf(j), str});
            return;
        }
        if (j == AHEAIImageNode.AHE_IMAGEVIEW_SRC) {
            this.src = str;
        } else if (8842287408427345805L == j) {
            this.imageName = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }

    public void setAppendTransY(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2114890237")) {
            iSurgeon.surgeon$dispatch("-2114890237", new Object[]{this, Integer.valueOf(i)});
        } else {
            setAppendTransY(i, false);
        }
    }

    public void setImage(Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1305073034")) {
            iSurgeon.surgeon$dispatch("1305073034", new Object[]{this, bitmap});
            return;
        }
        com.aliexpress.component.ahe.view.ai.multitext.c cVar = this.mCachedSpans;
        if (cVar == null || cVar.c() == null) {
            return;
        }
        for (Object obj : this.mCachedSpans.c()) {
            if (obj instanceof h6.c) {
                ((h6.c) obj).d(bitmap, getCornerRadius());
                return;
            }
        }
    }

    public void setLocalRes(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "515703104")) {
            iSurgeon.surgeon$dispatch("515703104", new Object[]{this, str});
            return;
        }
        d dVar = this.cacheImage;
        if (dVar != null) {
            String str2 = dVar.b;
            Bitmap bitmap = dVar.a;
            if (str.equals(str2) && bitmap != null) {
                loadComplete(bitmap);
                return;
            }
        }
        e eVar = new e();
        eVar.a = str;
        eVar.c = new WeakReference<>(this);
        eVar.b = AHEngine.p();
        if (isAsyncImageLoad()) {
            s5.c.p(eVar, new Void[0]);
        } else {
            loadComplete(drawableToBitmap(eVar.a()));
        }
    }

    public void startLoadImage(boolean z) {
        z zVarG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1363203818")) {
            iSurgeon.surgeon$dispatch("1363203818", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (!TextUtils.isEmpty(this.imageName)) {
            setLocalRes(this.imageName);
            return;
        }
        if (this.cacheImage != null && getSrc() != null) {
            d dVar = this.cacheImage;
            String str = dVar.b;
            Bitmap bitmap = dVar.a;
            if (getSrc().equals(str)) {
                loadComplete(bitmap);
                return;
            }
        }
        w wVarD = j.d(getAHERuntimeContext());
        if (wVarD == null || getAHERuntimeContext() == null || getAHERuntimeContext().q() == null) {
            return;
        }
        String src = getSrc();
        if (!z && !TextUtils.isEmpty(src) && (zVarG = j.g()) != null) {
            String strA = zVarG.a(src, getWidth(), getHeight(), buildSimpleImageOption());
            if (!TextUtils.isEmpty(strA)) {
                src = strA;
            }
        }
        generateSpans();
        wVarD.a(getAHERuntimeContext().q(), src, new a());
    }

    @Override // com.aliexpress.component.ahe.view.ai.multitext.g
    public Spanned toSpanned() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2069798559")) {
            return (Spanned) iSurgeon.surgeon$dispatch("2069798559", new Object[]{this});
        }
        generateSpans();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int marginLeft = getMarginLeft();
        if (marginLeft > 0) {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.setSpan(new h6.e(marginLeft), 0, 1, 33);
        }
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) NO_URL_TEXT);
        com.aliexpress.component.ahe.view.ai.multitext.c cVar = this.mCachedSpans;
        if (cVar != null && cVar.c() != null) {
            for (Object obj : this.mCachedSpans.c()) {
                if (obj instanceof h6.c) {
                    h6.c cVar2 = (h6.c) obj;
                    this.mHeight = cVar2.b();
                    this.mWidth = cVar2.c();
                }
                spannableStringBuilder.setSpan(obj, length, spannableStringBuilder.length(), 33);
            }
        }
        int paddingRight = getPaddingRight() + getMarginRight();
        if (paddingRight > 0) {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.setSpan(new h6.e(paddingRight), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        startLoadImage(isForceOriginal());
        return spannableStringBuilder;
    }

    public void setAppendTransY(int i, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1137042127")) {
            iSurgeon.surgeon$dispatch("-1137042127", new Object[]{this, Integer.valueOf(i), Boolean.valueOf(z)});
            return;
        }
        if (this.mCachedSpans == null) {
            this.mCachedSpans = this.mSpanCreator.a(this);
        }
        if (this.mCachedSpans.c() == null) {
            return;
        }
        for (Object obj : this.mCachedSpans.c()) {
            if (obj instanceof h6.c) {
                h6.c cVar = (h6.c) obj;
                if (z) {
                    i += cVar.a();
                }
                cVar.e(i);
            }
        }
    }
}
