package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Looper;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.AHEEngineConfig;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.d1;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.widget.richtext.AHERichTextWidgetNode;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.FalcoGlobalTracer;
import com.taobao.analysis.v3.FalcoTracer;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEImageWidgetNode extends AHEWidgetNode implements d1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHEIMAGEWIDGETNODE_TRANSFORM = -5119936666491578651L;
    public static final int AHE_IMAGEVIEW_FILTERTYPE_GRAY = 1;
    public static final int AHE_IMAGEVIEW_FILTERTYPE_NONE = 0;
    public static final String HEIGHT_LIMIT = "heightLimit";
    private static final int IMAGE_VIEW_SCALE_TYPE_CENTER_CROP = 2;
    private static final int IMAGE_VIEW_SCALE_TYPE_FIT_CENTER = 0;
    private static final int IMAGE_VIEW_SCALE_TYPE_FIT_XY = 1;
    public static final int OPT_TYPE_DEFAULT = 0;
    public static final int OPT_TYPE_ORIGINAL = 1;
    public static final int OPT_TYPE_WEBP = 2;
    public static final String TAG = "AHEImageWidgetNode";
    public static final String WIDTH_LIMIT = "widthLimit";
    static LruCache<String, Double> imageRatioCache = new LruCache<>(1024);
    static LruCache<String, Integer> resCache = new LruCache<>(100);
    boolean animated;
    String decidedUrl;
    private boolean enableDecidedUrl;
    boolean hasAspectRatioAttribute;
    private com.ahe.android.hybridengine.widget.a imageNodeProperty;
    private boolean imagePropertyDeepCloneFlag;
    String imageUrl;
    Drawable localImageDrawable;
    int scaleType;
    protected JSONObject transformParams;
    private double aspectRatio = -1.0d;
    private boolean needDecideUrl = false;
    boolean forceOriginal = false;
    private int downloadType = 0;
    int filterType = 0;
    protected boolean hasSnapshotLinked = false;

    @WidgetNode(ids = {7700670404894374791L, 8840950490744612256L})
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-964787030") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-964787030", new Object[]{this, obj}) : new AHEImageWidgetNode();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface DOWNLOAD_TYPE {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface FILTER_TYPE {
    }

    public class a implements d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f5532a;

        public a(String str) {
            this.f5532a = str;
        }

        @Override // com.ahe.android.hybridengine.widget.AHEImageWidgetNode.d
        public final boolean a(f fVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1204747936")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1204747936", new Object[]{this, fVar})).booleanValue();
            }
            Drawable drawable = fVar.f5549a;
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicHeight > 0) {
                AHEImageWidgetNode.imageRatioCache.put(this.f5532a, Double.valueOf(((double) intrinsicWidth) / ((double) intrinsicHeight)));
            }
            AHEImageWidgetNode aHEImageWidgetNode = AHEImageWidgetNode.this;
            AHEWidgetNode aHEWidgetNodeB0 = aHEImageWidgetNode.getAHERuntimeContext().b0();
            if (aHEWidgetNodeB0 != null) {
                aHEWidgetNodeB0.setNeedLayout();
            }
            if (aHEWidgetNodeB0 instanceof AHEImageWidgetNode) {
                ((AHEImageWidgetNode) aHEWidgetNodeB0).postImageLoadCompleteEvent();
            }
            if (aHEImageWidgetNode.hasSnapshotLinked && aHEImageWidgetNode.getAHERuntimeContext() != null && aHEImageWidgetNode.getAHERuntimeContext().W() != null) {
                aHEImageWidgetNode.getAHERuntimeContext().W().a(aHEImageWidgetNode.imageUrl, false);
            }
            return false;
        }
    }

    public class b implements d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AHERuntimeContext f5534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ e f5535b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AHEEngineConfig.c f5536c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ AHEEngineConfig.d f5537d;

        public b(AHERuntimeContext aHERuntimeContext, e eVar, AHEEngineConfig.c cVar, AHEEngineConfig.d dVar) {
            this.f5534a = aHERuntimeContext;
            this.f5535b = eVar;
            this.f5536c = cVar;
            this.f5537d = dVar;
        }

        @Override // com.ahe.android.hybridengine.widget.AHEImageWidgetNode.d
        public final boolean a(f fVar) {
            AHEEngineConfig.c cVar;
            AHEEngineConfig.d dVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1988126911")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1988126911", new Object[]{this, fVar})).booleanValue();
            }
            AHEImageWidgetNode aHEImageWidgetNode = AHEImageWidgetNode.this;
            boolean z10 = aHEImageWidgetNode.hasSnapshotLinked;
            AHERuntimeContext aHERuntimeContext = this.f5534a;
            if (z10 && aHERuntimeContext.W() != null) {
                aHERuntimeContext.W().a(aHEImageWidgetNode.imageUrl, false);
            }
            if (this.f5535b != null && (cVar = this.f5536c) != null && (dVar = this.f5537d) != null) {
                cVar.f4806b = System.currentTimeMillis();
                dVar.a(aHERuntimeContext, cVar);
            }
            AHEWidgetNode aHEWidgetNodeB0 = aHEImageWidgetNode.getAHERuntimeContext().b0();
            if (aHEWidgetNodeB0 instanceof AHEImageWidgetNode) {
                ((AHEImageWidgetNode) aHEWidgetNodeB0).postImageLoadCompleteEvent();
            }
            return false;
        }
    }

    public static class c extends p4.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
    }

    public interface d {
        boolean a(f fVar);
    }

    public static class e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f5539a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f5540b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public d f5541c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f5542d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f5543e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f5544f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ConcurrentHashMap f5545g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Map<String, String> f5546h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f5547i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public JSONObject f5548j;

        public final Map<String, String> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1438896886") ? (Map) iSurgeon.surgeon$dispatch("-1438896886", new Object[]{this}) : this.f5545g;
        }

        public final JSONObject b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-482294813") ? (JSONObject) iSurgeon.surgeon$dispatch("-482294813", new Object[]{this}) : this.f5548j;
        }

        public final boolean c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2114638249") ? ((Boolean) iSurgeon.surgeon$dispatch("-2114638249", new Object[]{this})).booleanValue() : this.f5547i;
        }

        public final boolean d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "379809337") ? ((Boolean) iSurgeon.surgeon$dispatch("379809337", new Object[]{this})).booleanValue() : this.f5544f;
        }

        public final void e(String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1528504880")) {
                iSurgeon.surgeon$dispatch("-1528504880", new Object[]{this, str, str2});
                return;
            }
            if (this.f5545g == null) {
                this.f5545g = new ConcurrentHashMap();
            }
            this.f5545g.put(str, str2);
        }

        public final void f(Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "120254256")) {
                iSurgeon.surgeon$dispatch("120254256", new Object[]{this, map});
            } else {
                this.f5546h = map;
            }
        }

        public final void g(JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "490285569")) {
                iSurgeon.surgeon$dispatch("490285569", new Object[]{this, jSONObject});
            } else {
                this.f5548j = jSONObject;
            }
        }
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Drawable f5549a;
    }

    public static class g extends AsyncTask<Void, Void, Drawable> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f5550a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public WeakReference<ImageView> f5551b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Context f5552c;

        @Nullable
        public final Drawable a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1430740556")) {
                return (Drawable) iSurgeon.surgeon$dispatch("-1430740556", new Object[]{this});
            }
            String str = this.f5550a;
            Context context = this.f5552c;
            int drawableId = AHEImageWidgetNode.getDrawableId(context, str);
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
            return InstrumentAPI.support(iSurgeon, "-92885168") ? (Drawable) iSurgeon.surgeon$dispatch("-92885168", new Object[]{this, voidArr2}) : a();
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Drawable drawable) {
            Drawable drawable2 = drawable;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "307835304")) {
                iSurgeon.surgeon$dispatch("307835304", new Object[]{this, drawable2});
                return;
            }
            ImageView imageView = this.f5551b.get();
            if (imageView == null) {
                return;
            }
            String str = (String) imageView.getTag(2131362081);
            String str2 = this.f5550a;
            if (str2.equals(str)) {
                imageView.setImageDrawable(drawable2);
                imageView.setTag(2131362082, str2);
            }
        }
    }

    public static int getDrawableId(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1590465515")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1590465515", new Object[]{context, str})).intValue();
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
                com.ahe.android.hybridengine.monitor.j.a().d(numValueOf, str);
            } catch (Exception unused) {
                return 0;
            }
        }
        return numValueOf.intValue();
    }

    private String getRealImageUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1416707881")) {
            return (String) iSurgeon.surgeon$dispatch("1416707881", new Object[]{this});
        }
        String str = this.decidedUrl;
        if (str != null) {
            return str;
        }
        if (needHandleDark()) {
            return !TextUtils.isEmpty(getDarkImageUrl()) ? getDarkImageUrl() : this.imageUrl;
        }
        return this.imageUrl;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1312902381") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1312902381", new Object[]{this, obj}) : new AHEImageWidgetNode();
    }

    public e buildSimpleImageOption() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-590807774")) {
            return (e) iSurgeon.surgeon$dispatch("-590807774", new Object[]{this});
        }
        e eVar = new e();
        eVar.f5540b = getAHERuntimeContext().p().h();
        getAHERuntimeContext().p().g();
        return eVar;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public boolean changed(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2080943345")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2080943345", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        if (!(aHEWidgetNode instanceof AHEImageWidgetNode)) {
            return true;
        }
        AHEImageWidgetNode aHEImageWidgetNode = (AHEImageWidgetNode) aHEWidgetNode;
        return (isSameText(getImageUrl(), aHEImageWidgetNode.getImageUrl()) && !basePropertyChanged(aHEWidgetNode) && aHEImageWidgetNode.getExpectedImageWidth() == getExpectedImageWidth() && aHEImageWidgetNode.getExpectedImageHeight() == getExpectedImageHeight() && isSameText(getImageName(), aHEImageWidgetNode.getImageName()) && aHEImageWidgetNode.getAspectRatio() == getAspectRatio()) ? false : true;
    }

    public e decidedUrlWithExpectedSize(boolean z10) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-764075390")) {
            return (e) iSurgeon.surgeon$dispatch("-764075390", new Object[]{this, Boolean.valueOf(z10)});
        }
        long jNanoTime = System.nanoTime();
        e eVarBuildSimpleImageOption = null;
        try {
            z zVarG = com.ahe.android.hybridengine.j.g();
            if (zVarG != null) {
                if (this.animated || this.forceOriginal || this.downloadType == 1) {
                    this.decidedUrl = null;
                } else {
                    String darkImageUrl = (!needHandleDark() || TextUtils.isEmpty(getDarkImageUrl())) ? this.imageUrl : getDarkImageUrl();
                    if (!TextUtils.isEmpty(darkImageUrl)) {
                        eVarBuildSimpleImageOption = buildSimpleImageOption();
                        this.decidedUrl = zVarG.a(darkImageUrl, (!needDecideWithExpectedSize() || getExpectedImageWidth() <= 0) ? getMeasuredWidth() : getExpectedImageWidth(), (!needDecideWithExpectedSize() || getExpectedImageHeight() <= 0) ? getMeasuredHeight() : getExpectedImageHeight(), eVarBuildSimpleImageOption);
                        if (AHEngine.y()) {
                            if (z10) {
                                str = "执行了异步时测量阶段decideUrl";
                            } else {
                                str = "预先decideUrl by expectedSize " + getExpectedImageWidth() + " x " + getExpectedImageHeight();
                            }
                            b5.a.i("PrefetchImageUrl", str);
                            b5.a.i("PrefetchImageUrl", "realImageUrl=" + darkImageUrl + ", \n decidedUrl=" + this.decidedUrl);
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(getAHERuntimeContext().m());
            com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("Engine", "Engine_Render", 233001);
            aVar.f5163e = n4.a.a(th2);
            hVar.f5156c.add(aVar);
            AHEAppMonitor.h(hVar);
        }
        if (AHEngine.y()) {
            b5.a.i("PrefetchImageUrl", "cost " + ((System.nanoTime() - jNanoTime) / 1000000.0f) + "ms");
        }
        return eVarBuildSimpleImageOption;
    }

    public boolean disableDecidedUrlWhenAnimated() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1234724437")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1234724437", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void enableDecidedUrl(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1288402849")) {
            iSurgeon.surgeon$dispatch("-1288402849", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.enableDecidedUrl = z10;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public boolean extraHandleDark() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1911930613")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1911930613", new Object[]{this})).booleanValue();
        }
        return !TextUtils.isEmpty(getDarkImageUrl()) || isNeedDarkModeOverlay();
    }

    public double getAspectRatio() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1693507452") ? ((Double) iSurgeon.surgeon$dispatch("1693507452", new Object[]{this})).doubleValue() : this.aspectRatio;
    }

    public String getDarkImageUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1884430593")) {
            return (String) iSurgeon.surgeon$dispatch("1884430593", new Object[]{this});
        }
        com.ahe.android.hybridengine.widget.a aVar = this.imageNodeProperty;
        if (aVar == null) {
            return null;
        }
        return aVar.f5678e;
    }

    public double getDarkModeOverlayOpacity() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "633152419")) {
            return ((Double) iSurgeon.surgeon$dispatch("633152419", new Object[]{this})).doubleValue();
        }
        com.ahe.android.hybridengine.widget.a aVar = this.imageNodeProperty;
        if (aVar == null) {
            return 0.5d;
        }
        return aVar.f5677d;
    }

    public String getDecideImageUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1072350477") ? (String) iSurgeon.surgeon$dispatch("-1072350477", new Object[]{this}) : this.decidedUrl;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public int getDefaultValueForIntAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-795018955")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-795018955", new Object[]{this, Long.valueOf(j10)})).intValue();
        }
        if (-2989625047271068027L == j10 || -273786109416499313L == j10) {
            return 1;
        }
        if (-699001992808524026L == j10 || -7195088064603432654L == j10) {
            return 0;
        }
        return super.getDefaultValueForIntAttr(j10);
    }

    public int getExpectedImageHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2323926")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2323926", new Object[]{this})).intValue();
        }
        com.ahe.android.hybridengine.widget.a aVar = this.imageNodeProperty;
        if (aVar == null) {
            return 0;
        }
        return aVar.f5674a;
    }

    public int getExpectedImageWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1889362567")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1889362567", new Object[]{this})).intValue();
        }
        com.ahe.android.hybridengine.widget.a aVar = this.imageNodeProperty;
        if (aVar == null) {
            return 0;
        }
        return aVar.f5675b;
    }

    public String getImageName() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "11733061")) {
            return (String) iSurgeon.surgeon$dispatch("11733061", new Object[]{this});
        }
        com.ahe.android.hybridengine.widget.a aVar = this.imageNodeProperty;
        if (aVar == null) {
            return null;
        }
        return aVar.f5679f;
    }

    public String getImageUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1786736747") ? (String) iSurgeon.surgeon$dispatch("1786736747", new Object[]{this}) : this.imageUrl;
    }

    public Drawable getLocalImageDrawable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1450857057") ? (Drawable) iSurgeon.surgeon$dispatch("-1450857057", new Object[]{this}) : this.localImageDrawable;
    }

    public Drawable getPlaceHolder() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1518542444")) {
            return (Drawable) iSurgeon.surgeon$dispatch("1518542444", new Object[]{this});
        }
        com.ahe.android.hybridengine.widget.a aVar = this.imageNodeProperty;
        if (aVar == null) {
            return null;
        }
        return aVar.f5681h;
    }

    public String getPlaceHolderName() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1076207997")) {
            return (String) iSurgeon.surgeon$dispatch("1076207997", new Object[]{this});
        }
        com.ahe.android.hybridengine.widget.a aVar = this.imageNodeProperty;
        if (aVar == null) {
            return null;
        }
        return aVar.f5680g;
    }

    public int getScaleType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "273405904") ? ((Integer) iSurgeon.surgeon$dispatch("273405904", new Object[]{this})).intValue() : this.scaleType;
    }

    public boolean isAnimated() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1928161538") ? ((Boolean) iSurgeon.surgeon$dispatch("1928161538", new Object[]{this})).booleanValue() : this.animated;
    }

    public boolean isAsyncImageLoad() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1658656608")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1658656608", new Object[]{this})).booleanValue();
        }
        com.ahe.android.hybridengine.widget.a aVar = this.imageNodeProperty;
        if (aVar == null) {
            return true;
        }
        return aVar.f5682i;
    }

    public boolean isAutoRelease() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1362459755")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1362459755", new Object[]{this})).booleanValue();
        }
        com.ahe.android.hybridengine.widget.a aVar = this.imageNodeProperty;
        if (aVar == null) {
            return true;
        }
        return aVar.f5683j;
    }

    public boolean isNeedDarkModeOverlay() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1875795436")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1875795436", new Object[]{this})).booleanValue();
        }
        com.ahe.android.hybridengine.widget.a aVar = this.imageNodeProperty;
        if (aVar == null) {
            return false;
        }
        return aVar.f5676c;
    }

    public boolean needDecideWithExpectedSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "36350322")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("36350322", new Object[]{this})).booleanValue();
        }
        return (getExpectedImageWidth() > 0 && getExpectedImageHeight() > 0) || (this.enableDecidedUrl && getMeasuredHeight() > 0 && getMeasuredWidth() > 0);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "832089567")) {
            iSurgeon.surgeon$dispatch("832089567", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        super.onClone(aHEWidgetNode, z10);
        if (aHEWidgetNode instanceof AHEImageWidgetNode) {
            AHEImageWidgetNode aHEImageWidgetNode = (AHEImageWidgetNode) aHEWidgetNode;
            this.aspectRatio = aHEImageWidgetNode.aspectRatio;
            this.imageUrl = aHEImageWidgetNode.imageUrl;
            this.scaleType = aHEImageWidgetNode.scaleType;
            this.localImageDrawable = aHEImageWidgetNode.localImageDrawable;
            this.animated = aHEImageWidgetNode.animated;
            this.forceOriginal = aHEImageWidgetNode.forceOriginal;
            this.downloadType = aHEImageWidgetNode.downloadType;
            this.filterType = aHEImageWidgetNode.filterType;
            this.needDecideUrl = aHEImageWidgetNode.needDecideUrl;
            this.imageNodeProperty = aHEImageWidgetNode.imageNodeProperty;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1051968865")) {
            return (View) iSurgeon.surgeon$dispatch("-1051968865", new Object[]{this, context});
        }
        y yVarF = com.ahe.android.hybridengine.j.f(getAHERuntimeContext());
        ImageView imageView = yVarF == null ? new ImageView(context) : yVarF.b(context);
        imageView.setTag(2131362104, Long.valueOf(System.currentTimeMillis()));
        return imageView;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onMeasure(int i10, int i11) {
        int size;
        int iMax;
        int iB;
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "898159776")) {
            iSurgeon.surgeon$dispatch("898159776", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        int iA = AHEWidgetNode.AHEMeasureSpec.a(i10);
        int iA2 = AHEWidgetNode.AHEMeasureSpec.a(i11);
        boolean z10 = iA != 1073741824;
        boolean z11 = iA2 != 1073741824;
        if (z10 || z11) {
            double dDoubleValue = this.aspectRatio;
            if (dDoubleValue <= 0.0d) {
                if (TextUtils.isEmpty(this.imageUrl)) {
                    Drawable drawable = this.localImageDrawable;
                    if (drawable != null) {
                        int intrinsicWidth = drawable.getIntrinsicWidth();
                        int intrinsicHeight = this.localImageDrawable.getIntrinsicHeight();
                        if (intrinsicHeight > 0) {
                            dDoubleValue = ((double) intrinsicWidth) / ((double) intrinsicHeight);
                        }
                    }
                } else {
                    Double d10 = imageRatioCache.get(getRealImageUrl());
                    if (d10 != null) {
                        dDoubleValue = d10.doubleValue();
                    }
                }
            }
            if (z10 && !z11) {
                size = View.MeasureSpec.getSize(i11);
                if (dDoubleValue > 0.0d) {
                    i12 = (int) (((double) size) * dDoubleValue);
                }
            } else if (z10 || !z11) {
                size = 0;
            } else {
                int size2 = View.MeasureSpec.getSize(i10);
                if (dDoubleValue > 0.0d) {
                    i12 = size2;
                    size = (int) (((double) size2) / dDoubleValue);
                } else {
                    i12 = size2;
                    size = 0;
                }
            }
            int iMax2 = Math.max(i12, getSuggestedMinimumWidth());
            iMax = Math.max(size, getSuggestedMinimumHeight());
            iB = iMax2;
        } else {
            iB = AHEWidgetNode.AHEMeasureSpec.b(i10);
            iMax = AHEWidgetNode.AHEMeasureSpec.b(i11);
        }
        setMeasuredDimension(AHEWidgetNode.resolveSize(iB, i10), AHEWidgetNode.resolveSize(iMax, i11));
    }

    @Override // com.ahe.android.hybridengine.d1
    public void onPrefetchSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-534493230")) {
            iSurgeon.surgeon$dispatch("-534493230", new Object[]{this});
        } else {
            decidedUrlWithExpectedSize(true);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        AHEEngineConfig.d dVarI;
        AHEEngineConfig.c cVar;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-563568837")) {
            iSurgeon.surgeon$dispatch("-563568837", new Object[]{this, context, view});
            return;
        }
        ImageView imageView = (ImageView) view;
        int[] iArr = null;
        e eVarDecidedUrlWithExpectedSize = (needDecideWithExpectedSize() && this.decidedUrl == null) ? decidedUrlWithExpectedSize(false) : null;
        if (eVarDecidedUrlWithExpectedSize == null) {
            eVarDecidedUrlWithExpectedSize = buildSimpleImageOption();
        }
        eVarDecidedUrlWithExpectedSize.g(this.transformParams);
        setImageScaleType(imageView, this.scaleType);
        u5.h.a(imageView, this.filterType);
        String darkImageUrl = this.decidedUrl;
        if (darkImageUrl == null) {
            darkImageUrl = (!needHandleDark() || TextUtils.isEmpty(getDarkImageUrl())) ? this.imageUrl : getDarkImageUrl();
        }
        if (Thread.currentThread() == Looper.getMainLooper().getThread() || getAHERuntimeContext().p().t()) {
            dVarI = getAHERuntimeContext().p().i();
            if (dVarI != null) {
                cVar = new AHEEngineConfig.c();
                cVar.f4805a = System.currentTimeMillis();
                cVar.f4807c = getMeasuredWidth();
                cVar.f4808d = getMeasuredHeight();
                cVar.f4809e = darkImageUrl;
                dVarI.b(getAHERuntimeContext(), cVar);
            } else {
                cVar = null;
            }
        } else {
            dVarI = null;
            cVar = null;
        }
        try {
            FalcoTracer falcoTracer = FalcoGlobalTracer.get();
            if (falcoTracer != null && getAHERuntimeContext().L() != null) {
                eVarDecidedUrlWithExpectedSize.f(falcoTracer.injectContextToMap(getAHERuntimeContext().L().context()));
            }
        } catch (Throwable th2) {
            n4.a.b(th2);
        }
        if (TextUtils.isEmpty(darkImageUrl)) {
            Drawable drawable = this.localImageDrawable;
            if (drawable != null) {
                setLocalImage(imageView, drawable);
            } else if (TextUtils.isEmpty(getImageName())) {
                imageView.setImageDrawable(null);
                eVarDecidedUrlWithExpectedSize.f5544f = true;
            } else {
                setLocalRes(imageView, getImageName());
            }
        } else {
            eVarDecidedUrlWithExpectedSize.f5544f = true;
            if (getMeasuredHeight() == 0 || getMeasuredWidth() == 0) {
                eVarDecidedUrlWithExpectedSize.f5541c = new a(darkImageUrl);
            } else {
                recordImageLoadTime(getAHERuntimeContext(), dVarI, cVar, eVarDecidedUrlWithExpectedSize);
            }
        }
        if (eVarDecidedUrlWithExpectedSize.f5544f && getDrawableId(context, getPlaceHolderName()) == 0) {
            getPlaceHolder();
        }
        if (this.needSetBackground) {
            setBorderColor(tryFetchDarkModeColor("borderColor", 2, getBorderColor()));
            if (getBorderColor() != 0) {
                getBorderColor();
                eVarDecidedUrlWithExpectedSize.f5542d = true;
            }
            if (getBorderWidth() > 0) {
                getBorderWidth();
                eVarDecidedUrlWithExpectedSize.f5543e = true;
            }
            int cornerRadius = getCornerRadius();
            int cornerRadiusLeftTop = getCornerRadiusLeftTop();
            int cornerRadiusRightTop = getCornerRadiusRightTop();
            int cornerRadiusLeftBottom = getCornerRadiusLeftBottom();
            int cornerRadiusRightBottom = getCornerRadiusRightBottom();
            if (cornerRadius > 0) {
                iArr = new int[]{cornerRadius, cornerRadius, cornerRadius, cornerRadius};
            } else if (cornerRadiusLeftTop > 0 || cornerRadiusRightTop > 0 || cornerRadiusLeftBottom > 0 || cornerRadiusRightBottom > 0 || eVarDecidedUrlWithExpectedSize.f5542d || eVarDecidedUrlWithExpectedSize.f5543e) {
                iArr = new int[]{cornerRadiusLeftTop, cornerRadiusRightTop, cornerRadiusRightBottom, cornerRadiusLeftBottom};
            }
            if (iArr != null) {
                eVarDecidedUrlWithExpectedSize.f5539a = iArr;
            }
        }
        if (getAHERuntimeContext().v() == null || getAHERuntimeContext().v().d() == null) {
            isAutoRelease();
        } else if (isAutoRelease()) {
            getAHERuntimeContext().v().d().u();
        }
        getDarkModeOverlayOpacity();
        isNeedDarkModeOverlay();
        y yVarF = com.ahe.android.hybridengine.j.f(getAHERuntimeContext());
        if (yVarF == null) {
            return;
        }
        try {
            setImagePerformanceOption(imageView, eVarDecidedUrlWithExpectedSize);
        } catch (Throwable th3) {
            b5.a.d(TAG, "setImagePerformanceOption", th3);
        }
        if (getAHERuntimeContext() == null || getAHERuntimeContext().W() == null || getHeight() * getWidth() <= x4.a.f16864a.b() || (str = this.imageUrl) == null || str.equals(imageView.getTag(2131362105))) {
            this.hasSnapshotLinked = false;
        } else {
            this.hasSnapshotLinked = true;
            getAHERuntimeContext().W().c(this.imageUrl);
        }
        if (getAHERuntimeContext() != null && getAHERuntimeContext().k() != null) {
            eVarDecidedUrlWithExpectedSize.f5547i = m4.a.o(getAHERuntimeContext().k());
        }
        yVarF.a(imageView, darkImageUrl, eVarDecidedUrlWithExpectedSize);
        imageView.setTag(2131362105, this.imageUrl);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetDoubleAttribute(long j10, double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-82613123")) {
            iSurgeon.surgeon$dispatch("-82613123", new Object[]{this, Long.valueOf(j10), Double.valueOf(d10)});
            return;
        }
        if (7594222789952419722L == j10) {
            this.aspectRatio = d10;
            this.hasAspectRatioAttribute = true;
        } else if (j10 == 1360906811535693304L) {
            setDarkModeOverlayOpacity(d10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "727649038")) {
            iSurgeon.surgeon$dispatch("727649038", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        if (1015096712691932083L == j10) {
            this.scaleType = i10;
            return;
        }
        if (1166125168016292427L == j10) {
            this.animated = i10 == 1;
            return;
        }
        if (-2989625047271068027L == j10) {
            setAutoRelease(i10 == 1);
            return;
        }
        if (-273786109416499313L == j10) {
            setAsyncImageLoad(i10 == 1);
            return;
        }
        if (j10 == AHERichTextWidgetNode.DXRICHTEXT_FORCEORIGINAL) {
            this.forceOriginal = i10 != 0;
            return;
        }
        if (j10 == -699001992808524026L) {
            this.downloadType = i10;
            return;
        }
        if (j10 == 3833148244587386529L) {
            setExpectedImageHeight(i10);
            return;
        }
        if (j10 == -5982835989037571513L) {
            setExpectedImageWidth(i10);
            return;
        }
        if (j10 == -6984348415839913320L) {
            setNeedDarkModeOverlay(i10 != 0);
            return;
        }
        if (j10 == -7195088064603432654L) {
            this.filterType = i10;
        } else if (j10 == -6093742148388913126L) {
            this.needDecideUrl = i10 == 1;
        } else {
            super.onSetIntAttribute(j10, i10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetMapAttribute(long j10, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1524989352")) {
            iSurgeon.surgeon$dispatch("1524989352", new Object[]{this, Long.valueOf(j10), jSONObject});
        } else if (j10 == AHEIMAGEWIDGETNODE_TRANSFORM) {
            this.transformParams = jSONObject;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetObjAttribute(long j10, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1192470231")) {
            iSurgeon.surgeon$dispatch("-1192470231", new Object[]{this, Long.valueOf(j10), obj});
            return;
        }
        if (18039699017736L == j10) {
            if (obj instanceof Drawable) {
                this.localImageDrawable = (Drawable) obj;
            }
        } else if (5980555813819279758L == j10 && (obj instanceof Drawable)) {
            setPlaceHolder((Drawable) obj);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetStringAttribute(long j10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-704129237")) {
            iSurgeon.surgeon$dispatch("-704129237", new Object[]{this, Long.valueOf(j10), str});
            return;
        }
        if (j10 == 6852849553340606541L) {
            setDarkImageUrl(str);
            return;
        }
        if (3520785955321526846L == j10) {
            this.decidedUrl = null;
            this.imageUrl = str;
        } else if (8842287408427345805L == j10) {
            setImageName(str);
        } else if (5362226530917353491L == j10) {
            setPlaceHolderName(str);
        } else {
            super.onSetStringAttribute(j10, str);
        }
    }

    public void postImageLoadCompleteEvent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-974715189")) {
            iSurgeon.surgeon$dispatch("-974715189", new Object[]{this});
            return;
        }
        String str = this.imageUrl;
        String darkImageUrl = getDarkImageUrl();
        c cVar = new c(-7905855993384945268L);
        HashMap map = new HashMap();
        map.put("imageUrl", str == null ? s4.d.H() : s4.d.J(str));
        map.put("darkImageUrl", darkImageUrl == null ? s4.d.H() : s4.d.J(darkImageUrl));
        cVar.d(map);
        postEvent(cVar);
    }

    public void recordImageLoadTime(AHERuntimeContext aHERuntimeContext, AHEEngineConfig.d dVar, AHEEngineConfig.c cVar, e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1952649754")) {
            iSurgeon.surgeon$dispatch("-1952649754", new Object[]{this, aHERuntimeContext, dVar, cVar, eVar});
        } else {
            eVar.f5541c = new b(aHERuntimeContext, eVar, cVar, dVar);
        }
    }

    public void setAnimated(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "853051322")) {
            iSurgeon.surgeon$dispatch("853051322", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.animated = z10;
        }
    }

    public void setAspectRatio(double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1879182308")) {
            iSurgeon.surgeon$dispatch("1879182308", new Object[]{this, Double.valueOf(d10)});
        } else {
            this.aspectRatio = d10;
        }
    }

    public void setAsyncImageLoad(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1218760924")) {
            iSurgeon.surgeon$dispatch("1218760924", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            setImageNodePropertyBeforeCheck();
            this.imageNodeProperty.f5682i = z10;
        }
    }

    public void setAutoRelease(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-652074817")) {
            iSurgeon.surgeon$dispatch("-652074817", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            setImageNodePropertyBeforeCheck();
            this.imageNodeProperty.f5683j = z10;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void setBackground(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "539687811")) {
            iSurgeon.surgeon$dispatch("539687811", new Object[]{this, view});
        } else if (this.needSetBackground) {
            view.setBackgroundColor(tryFetchDarkModeColor("backGroundColor", 1, this.backGroundColor));
        }
    }

    public void setDarkImageUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1314312707")) {
            iSurgeon.surgeon$dispatch("-1314312707", new Object[]{this, str});
        } else {
            setImageNodePropertyBeforeCheck();
            this.imageNodeProperty.f5678e = str;
        }
    }

    public void setDarkModeOverlayOpacity(double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2119800523")) {
            iSurgeon.surgeon$dispatch("-2119800523", new Object[]{this, Double.valueOf(d10)});
        } else {
            setImageNodePropertyBeforeCheck();
            this.imageNodeProperty.f5677d = d10;
        }
    }

    public void setExpectedImageHeight(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "300225824")) {
            iSurgeon.surgeon$dispatch("300225824", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setImageNodePropertyBeforeCheck();
            this.imageNodeProperty.f5674a = i10;
        }
    }

    public void setExpectedImageWidth(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1892343223")) {
            iSurgeon.surgeon$dispatch("-1892343223", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setImageNodePropertyBeforeCheck();
            this.imageNodeProperty.f5675b = i10;
        }
    }

    public void setImageName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1601479983")) {
            iSurgeon.surgeon$dispatch("-1601479983", new Object[]{this, str});
        } else {
            setImageNodePropertyBeforeCheck();
            this.imageNodeProperty.f5679f = str;
        }
    }

    public void setImageNodePropertyBeforeCheck() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-210989818")) {
            iSurgeon.surgeon$dispatch("-210989818", new Object[]{this});
            return;
        }
        if (this.imageNodeProperty == null) {
            this.imageNodeProperty = new com.ahe.android.hybridengine.widget.a();
            this.imagePropertyDeepCloneFlag = true;
        }
        if (this.imagePropertyDeepCloneFlag) {
            return;
        }
        this.imageNodeProperty = this.imageNodeProperty.a();
        this.imagePropertyDeepCloneFlag = true;
    }

    public void setImagePerformanceOption(ImageView imageView, e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1460075180")) {
            iSurgeon.surgeon$dispatch("-1460075180", new Object[]{this, imageView, eVar});
            return;
        }
        if (eVar == null || imageView == null) {
            return;
        }
        boolean z10 = imageView.getTag(2131362106) != null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        imageView.setTag(2131362106, Long.valueOf(jCurrentTimeMillis));
        eVar.e("AHEImageViewOnCreateTimestampKey", String.valueOf(imageView.getTag(2131362104)));
        eVar.e("AHEImageViewOnRenderTimestampKey", String.valueOf(jCurrentTimeMillis));
        eVar.e("AHEImageViewIsReuseKey", String.valueOf(z10));
        eVar.e("AHEImageViewRenderTypeKey", String.valueOf(getAHERuntimeContext().R()));
        eVar.e("AHEImageViewIsMainKey", String.valueOf(Looper.getMainLooper().getThread().getId() == Thread.currentThread().getId()));
        if (AHEngine.y()) {
            b5.a.b("AHEImageOption", JSON.toJSONString(eVar.a()));
        }
    }

    public void setImageScaleType(ImageView imageView, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1601540693")) {
            iSurgeon.surgeon$dispatch("1601540693", new Object[]{this, imageView, Integer.valueOf(i10)});
            return;
        }
        if (i10 == 0) {
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            return;
        }
        if (i10 == 1) {
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        } else if (i10 != 2) {
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
    }

    public void setImageUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-328063533")) {
            iSurgeon.surgeon$dispatch("-328063533", new Object[]{this, str});
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            this.decidedUrl = null;
        }
        this.imageUrl = str;
    }

    public void setLocalImage(ImageView imageView, Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2069480267")) {
            iSurgeon.surgeon$dispatch("2069480267", new Object[]{this, imageView, drawable});
        } else {
            imageView.setImageDrawable(drawable);
        }
    }

    public void setLocalImageDrawable(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-71981997")) {
            iSurgeon.surgeon$dispatch("-71981997", new Object[]{this, drawable});
        } else {
            this.localImageDrawable = drawable;
        }
    }

    public void setLocalRes(ImageView imageView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "157730956")) {
            iSurgeon.surgeon$dispatch("157730956", new Object[]{this, imageView, str});
            return;
        }
        if (str == null) {
            imageView.setImageDrawable(null);
            imageView.setTag(2131362082, null);
            return;
        }
        if (str.equals((String) imageView.getTag(2131362082))) {
            return;
        }
        g gVar = new g();
        gVar.f5551b = new WeakReference<>(imageView);
        gVar.f5550a = str;
        gVar.f5552c = imageView.getContext().getApplicationContext();
        if (isAsyncImageLoad()) {
            imageView.setTag(2131362081, str);
            s5.c.p(gVar, new Void[0]);
        } else {
            imageView.setImageDrawable(gVar.a());
            imageView.setTag(2131362082, str);
        }
    }

    public void setNeedDarkModeOverlay(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1455262392")) {
            iSurgeon.surgeon$dispatch("-1455262392", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            setImageNodePropertyBeforeCheck();
            this.imageNodeProperty.f5676c = z10;
        }
    }

    public void setPlaceHolder(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1057417538")) {
            iSurgeon.surgeon$dispatch("-1057417538", new Object[]{this, drawable});
        } else {
            setImageNodePropertyBeforeCheck();
            this.imageNodeProperty.f5681h = drawable;
        }
    }

    public void setPlaceHolderName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-715477095")) {
            iSurgeon.surgeon$dispatch("-715477095", new Object[]{this, str});
        } else {
            setImageNodePropertyBeforeCheck();
            this.imageNodeProperty.f5680g = str;
        }
    }

    public void setScaleType(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1945764550")) {
            iSurgeon.surgeon$dispatch("-1945764550", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.scaleType = i10;
        }
    }
}
