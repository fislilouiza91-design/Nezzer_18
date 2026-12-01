package ub0;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import bc0.o;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.IAHEHardwareInterface;
import com.ahe.android.hybridengine.a1;
import com.ahe.android.hybridengine.model.AHELongSparseArray;
import com.ahe.android.hybridengine.optimize.node.AHEWrapperBuilder;
import com.ahe.android.hybridengine.widget.AHEImageWidgetNode;
import com.ahe.android.hybridengine.widget.AHEOptimizeWrapperWidgetNode;
import com.ahe.android.hybridengine.widget.richtext.AHEImageSpanWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.ahe.android.hybridengine.widget.w;
import com.ahe.android.hybridengine.widget.y;
import com.ahe.android.hybridengine.z0;
import com.ahe.jscore.sdk.AHEConfig;
import com.ahe.jscore.sdk.AHEEnvironment;
import com.ahe.jscore.sdk.module.AHEJSExportManager;
import com.ahe.jscore.sdk.module.ahe.AHE;
import com.ahe.jscore.sdk.module.log.Console;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.image.scale.PainterScaleType;
import com.alibaba.aliexpress.painter.image.shape.PainterShapeType;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.view.ahetool.AHERunCurlEventHandler;
import com.aliexpress.component.ahe.AHEOptimizeAddOnRichTextWidgetNode;
import com.aliexpress.component.ahe.dataparser.AHEDataParserNewIsRtl;
import com.aliexpress.component.ahe.jscore.modules.AHEEventHandlerForJS;
import com.aliexpress.component.ahe.jscore.modules.aheHandler.AHEHandler;
import com.aliexpress.component.ahe.jscore.uniapi.cache.AHEUniAPICache;
import com.aliexpress.component.ahe.jscore.uniapi.device.AHEUniAPIDevice;
import com.aliexpress.component.ahe.jscore.uniapi.event.AHEUniAPIEvent;
import com.aliexpress.component.ahe.jscore.uniapi.media.AHEUniAPIMedia;
import com.aliexpress.component.ahe.jscore.uniapi.navigation.AHEUniAPINavigation;
import com.aliexpress.component.ahe.jscore.uniapi.scroll.AHEUniAPIScroll.AHEUniAPIScroll;
import com.aliexpress.component.ahe.jscore.uniapi.track.AHEUniAPIUserTrack;
import com.aliexpress.component.ahe.jscore.uniapi.ui.AHEUniAPIUI;
import com.aliexpress.component.ahe.jscore.uniapi.user.AHEUniAPIUser;
import com.aliexpress.component.ahe.jscore.uniapi.util.AHEUniAPIUtil;
import com.aliexpress.component.ahe.view.AERemoteImageView;
import com.aliexpress.component.ahe.view.AHEAECombineOrders2024WidgetNode;
import com.aliexpress.component.ahe.view.AHEAENewCountDownViewWidgetNode;
import com.aliexpress.component.ahe.view.AHEAEOptimizeImageWidgetNode;
import com.aliexpress.component.ahe.view.AHEAEOptimizeTextWidgetNode;
import com.aliexpress.component.ahe.view.AHEAEScrollerIndicatorWidgetNode;
import com.aliexpress.component.ahe.view.AHEAESearchRedPacketWidgetNode;
import com.aliexpress.component.ahe.view.AHEOptimizeCategoryPriceLabelWidgetNode;
import com.aliexpress.component.ahe.view.looper.AHELooperWrapperLayoutWidgetNode;
import com.aliexpress.component.performance.DeviceEvaluateManager;
import dh0.v;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f70508a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AHELongSparseArray<a1> f70509b = new AHELongSparseArray<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AHELongSparseArray<u> f70510c = new AHELongSparseArray<>();

    public class a implements w {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: ub0.d$a$a, reason: collision with other inner class name */
        public class C0991a extends te.d<Bitmap> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AHEImageSpanWidgetNode.f f70511b;

            public C0991a(AHEImageSpanWidgetNode.f fVar) {
                this.f70511b = fVar;
            }

            @Override // qe.e
            public final void c(Object obj) {
                Bitmap bitmap = (Bitmap) obj;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "986888179")) {
                    iSurgeon.surgeon$dispatch("986888179", new Object[]{this, bitmap});
                } else {
                    this.f70511b.a(bitmap);
                }
            }
        }

        @Override // com.ahe.android.hybridengine.widget.w
        public final void a(Context context, String str, AHEImageSpanWidgetNode.f fVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1209195966")) {
                iSurgeon.surgeon$dispatch("1209195966", new Object[]{this, context, str, fVar});
            } else {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                RequestParams.p().O0(str);
                te.g.n().q(new C0991a(fVar), RequestParams.p().O0(str).e(true));
            }
        }
    }

    public class b implements y {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public class a implements we.h {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ AHEImageWidgetNode.e f70512a;

            public a(AHEImageWidgetNode.e eVar) {
                this.f70512a = eVar;
            }

            @Override // we.h
            public final boolean a(ImageView imageView, Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1089274632")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-1089274632", new Object[]{this, imageView, obj})).booleanValue();
                }
                AHEImageWidgetNode.e eVar = this.f70512a;
                AHEImageWidgetNode.d dVar = eVar.f7644c;
                if (dVar != null) {
                    if (obj instanceof BitmapDrawable) {
                        AHEImageWidgetNode.f fVar = new AHEImageWidgetNode.f();
                        fVar.f7652a = (BitmapDrawable) obj;
                        dVar.a(fVar);
                    } else if (obj instanceof nf1.c) {
                        AHEImageWidgetNode.f fVar2 = new AHEImageWidgetNode.f();
                        fVar2.f7652a = (nf1.c) obj;
                        dVar.a(fVar2);
                    }
                    eVar.f7644c = null;
                }
                return false;
            }

            @Override // we.h
            public final boolean b(ImageView imageView) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1995364242")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("1995364242", new Object[]{this, imageView})).booleanValue();
                }
                return false;
            }
        }

        /* JADX WARN: Code duplicated, block: B:11:0x002a  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v10, types: [ub0.f] */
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
        @Override // com.ahe.android.hybridengine.widget.y
        public final void a(final ImageView imageView, final String str, final AHEImageWidgetNode.e eVar) {
            boolean zBooleanValue;
            boolean zBooleanValue2;
            boolean zBooleanValue3;
            boolean z12;
            Integer integer;
            Integer integer2;
            boolean z13 = true;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "119389373")) {
                iSurgeon.surgeon$dispatch("119389373", new Object[]{this, imageView, str, eVar});
                return;
            }
            if ((eVar.d() && com.aliexpress.service.utils.u.b()) || eVar.c()) {
                z12 = true;
            } else {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-911706130")) {
                    zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-911706130", new Object[]{this, imageView})).booleanValue();
                } else {
                    zBooleanValue = ar1.e.f5137a && "homepage".equals(imageView.getTag(2131363176));
                }
                if (zBooleanValue) {
                    z12 = true;
                } else {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "1319997495")) {
                        zBooleanValue2 = ((Boolean) iSurgeon3.surgeon$dispatch("1319997495", new Object[]{this, imageView})).booleanValue();
                    } else {
                        zBooleanValue2 = ub0.c.f70506a && "search".equals(imageView.getTag(2131362094));
                    }
                    if (zBooleanValue2) {
                        z12 = true;
                    } else {
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "1402986783")) {
                            zBooleanValue3 = ((Boolean) iSurgeon4.surgeon$dispatch("1402986783", new Object[]{this, imageView})).booleanValue();
                        } else {
                            zBooleanValue3 = ar1.e.f5139c && "myae".equals(imageView.getTag(2131362094));
                        }
                        if (zBooleanValue3) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                    }
                }
            }
            if (z12) {
                if (d.a(str)) {
                    d.b(imageView, str);
                    return;
                }
                if (!(imageView instanceof RemoteImageView)) {
                    RequestParams requestParamsP = RequestParams.p();
                    requestParamsP.O0(str).k0(2131232241).n(2131232267);
                    int[] iArr = eVar.f7642a;
                    if (iArr != null && iArr.length == 4 && (iArr[0] > 0 || iArr[1] > 0 || iArr[2] > 0 || iArr[3] > 0)) {
                        requestParamsP.x0(PainterShapeType.ROUND_CORNER);
                        requestParamsP.k(eVar.f7642a[0]);
                    }
                    try {
                        if (eVar.b() != null && (integer2 = eVar.b().getInteger("performanceStrategy4APM")) != null) {
                            requestParamsP.y0(integer2.intValue());
                        }
                        if (eVar.b() != null && (integer = eVar.b().getInteger("isFadeIn")) != null) {
                            if (integer.intValue() != 1) {
                                z13 = false;
                            }
                            requestParamsP.q0(z13);
                        }
                    } catch (Exception unused) {
                    }
                    te.g.n().q(imageView, requestParamsP);
                    return;
                }
                int[] iArr2 = eVar.f7642a;
                if (iArr2 != null && iArr2.length == 4 && (iArr2[0] > 0 || iArr2[1] > 0 || iArr2[2] > 0 || iArr2[3] > 0)) {
                    RemoteImageView remoteImageView = (RemoteImageView) imageView;
                    remoteImageView.setPainterImageShapeType(PainterShapeType.ROUND_CORNER);
                    remoteImageView.cornerRadius(eVar.f7642a[0]);
                }
                RemoteImageView remoteImageView2 = (RemoteImageView) imageView;
                remoteImageView2.addtrackInfo("floor_spm", String.valueOf(imageView.getTag(2131362125)));
                if (imageView.getScaleType() != null) {
                    remoteImageView2.setPainterImageScaleType(PainterScaleType.covert(imageView.getScaleType()));
                }
                if (eVar.f7644c != null) {
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    if (layoutParams == null || layoutParams.width == 0 || layoutParams.height == 0) {
                        remoteImageView2.setLoadOriginal(true);
                    } else {
                        remoteImageView2.setLoadOriginal(false);
                    }
                    remoteImageView2.setImageLoadListener(new a(eVar));
                }
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "1272864809") ? ((Boolean) iSurgeon5.surgeon$dispatch("1272864809", new Object[]{this, imageView})).booleanValue() : false) {
                    bc0.b.f5778a.a(new Runnable() { // from class: ub0.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f70517a.c(imageView, str, eVar);
                        }
                    });
                } else {
                    c(imageView, str, eVar);
                }
            }
        }

        @Override // com.ahe.android.hybridengine.widget.y
        public final ImageView b(Context context) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "338358740")) {
                return (ImageView) iSurgeon.surgeon$dispatch("338358740", new Object[]{this, context});
            }
            return bc0.f.f5785a.c() ? new AERemoteImageView(context) : new RemoteImageView(context);
        }

        public final void c(ImageView imageView, String str, AHEImageWidgetNode.e eVar) {
            int intValue;
            int intValue2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-877081292")) {
                iSurgeon.surgeon$dispatch("-877081292", new Object[]{this, imageView, str, eVar});
                return;
            }
            if (eVar.b() != null) {
                try {
                    intValue = eVar.b().getIntValue("performanceStrategy4APM");
                    try {
                        intValue2 = eVar.b().getIntValue("isFadeIn");
                    } catch (Exception unused) {
                        intValue2 = 0;
                    }
                } catch (Exception unused2) {
                    intValue = 0;
                }
            } else {
                intValue2 = 0;
                intValue = 0;
            }
            RemoteImageView remoteImageView = (RemoteImageView) imageView;
            remoteImageView.setFadeIn(intValue2 == 1);
            bc0.d dVar = bc0.d.f5780a;
            if (dVar.d()) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (!(InstrumentAPI.support(iSurgeon2, "5765157") ? ((Boolean) iSurgeon2.surgeon$dispatch("5765157", new Object[]{this, imageView})).booleanValue() : false) || !f(imageView, str)) {
                    remoteImageView.load(str, null, false, intValue);
                    return;
                } else {
                    remoteImageView.setAlreadyDecideUrl(true);
                    remoteImageView.load(te.g.n().e(str, d(imageView.getMeasuredWidth()), d(imageView.getMeasuredHeight()), com.alibaba.aliexpress.painter.util.f.a("homepage")), null, false, intValue);
                    return;
                }
            }
            Object tag = imageView.getTag(2131363176);
            if (o.d()) {
                RemoteImageView remoteImageView2 = (RemoteImageView) imageView;
                String str2 = (String) remoteImageView2.getTag(2131362102);
                if (!e(tag, str2)) {
                    remoteImageView2.asBitmap(false);
                    remoteImageView2.load(str, null, false, intValue);
                    return;
                } else {
                    remoteImageView2.asBitmap(true);
                    dVar.b().put(str2, new WeakReference<>(imageView));
                    remoteImageView2.load(str, null, false, intValue);
                    return;
                }
            }
            if (e(tag, str)) {
                if (DeviceEvaluateManager.f26418a.l() || ar1.e.f5138b) {
                    ((RemoteImageView) imageView).asBitmap(true);
                    dVar.b().put(str, new WeakReference<>(imageView));
                } else {
                    ((RemoteImageView) imageView).asBitmap(false);
                }
                dVar.e((RemoteImageView) imageView, str);
                return;
            }
            RemoteImageView remoteImageView3 = (RemoteImageView) imageView;
            remoteImageView3.asBitmap(false);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (!(InstrumentAPI.support(iSurgeon3, "5765157") ? ((Boolean) iSurgeon3.surgeon$dispatch("5765157", new Object[]{this, imageView})).booleanValue() : false) || !f(imageView, str)) {
                remoteImageView3.load(str, null, false, intValue);
            } else {
                remoteImageView3.setAlreadyDecideUrl(true);
                remoteImageView3.load(te.g.n().e(str, d(imageView.getMeasuredWidth()), d(imageView.getMeasuredHeight()), com.alibaba.aliexpress.painter.util.f.a("homepage")), null, false, intValue);
            }
        }

        public final int d(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1524432787")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1524432787", new Object[]{this, Integer.valueOf(i12)})).intValue();
            }
            Integer numA = com.alibaba.aliexpress.painter.util.a.f10079a.a(Integer.valueOf(i12));
            return numA == null ? i12 : numA.intValue();
        }

        public final boolean e(Object obj, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-184032773")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-184032773", new Object[]{this, str, obj})).booleanValue();
            }
            return !com.aliexpress.component.monitor.launch.a.f26396a.c() && d.c(str) && "homepage".equals(obj);
        }

        public final boolean f(ImageView imageView, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-851968706")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-851968706", new Object[]{this, imageView, str})).booleanValue();
            }
            return imageView.getMeasuredWidth() > 0 && imageView.getMeasuredHeight() > 0 && !d.c(str);
        }
    }

    public class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1312362016")) {
                iSurgeon.surgeon$dispatch("-1312362016", new Object[]{this, "Page_AHE_Govern", "AHE", str});
            } else {
                AppMonitor.Alarm.commitSuccess("Page_AHE_Govern", "AHE", str);
            }
        }

        public final void b(String str, double d12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1749318960")) {
                iSurgeon.surgeon$dispatch("-1749318960", new Object[]{this, "Page_AHE_Govern", "AHE", str, Double.valueOf(d12)});
            } else {
                AppMonitor.Counter.commit("Page_AHE_Govern", "AHE", str, d12);
            }
        }
    }

    /* JADX INFO: renamed from: ub0.d$d, reason: collision with other inner class name */
    public class C0992d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-69128424")) {
                iSurgeon.surgeon$dispatch("-69128424", new Object[]{this, Console.TAG, str});
            } else {
                com.aliexpress.service.utils.l.e(Console.TAG, str, new Object[0]);
            }
        }
    }

    public class e implements z0 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.z0
        public final boolean a(Context context) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-30599707")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-30599707", new Object[]{this, context})).booleanValue();
            }
            return true;
        }

        @Override // com.ahe.android.hybridengine.z0
        public final int b(Context context, boolean z12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "17875491") ? ((Integer) iSurgeon.surgeon$dispatch("17875491", new Object[]{this, context, Boolean.valueOf(z12)})).intValue() : com.aliexpress.service.utils.a.i(context);
        }
    }

    public static class f implements IAHEHardwareInterface {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f70513a;

        @Override // com.ahe.android.hybridengine.IAHEHardwareInterface
        public final int getDeviceLevel() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "990539019")) {
                return ((Integer) iSurgeon.surgeon$dispatch("990539019", new Object[]{this})).intValue();
            }
            if (this.f70513a == -1) {
                this.f70513a = v.a();
            }
            return this.f70513a;
        }
    }

    public static class g implements d61.b<Drawable> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<ImageView> f70514a;

        @Override // d61.b
        public final void a(d61.a<Drawable> aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1905771675")) {
                iSurgeon.surgeon$dispatch("1905771675", new Object[]{this, aVar});
            }
        }

        @Override // d61.b
        public final void b(d61.a<Drawable> aVar) {
            Drawable drawable;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1255660410")) {
                iSurgeon.surgeon$dispatch("1255660410", new Object[]{this, aVar});
                return;
            }
            ImageView imageView = this.f70514a.get();
            if (imageView == null || (drawable = aVar.get()) == null) {
                return;
            }
            imageView.setImageDrawable(drawable);
        }
    }

    public static class h implements d61.f.a<Drawable> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f70515a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f70516b;

        @Override // d61.f.a
        public final Drawable run(d61.f.b bVar) {
            int identifier = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "639897276")) {
                return (Drawable) iSurgeon.surgeon$dispatch("639897276", new Object[]{this, bVar});
            }
            Context context = this.f70515a;
            if (context == null) {
                return null;
            }
            String str = this.f70516b;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (str.indexOf("country_") == 0) {
                String strReplaceAll = str.replaceAll("country_", "");
                if (!TextUtils.isEmpty(strReplaceAll)) {
                    identifier = ug0.h.a(context, strReplaceAll);
                }
            } else {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-835870578")) {
                    identifier = ((Integer) iSurgeon2.surgeon$dispatch("-835870578", new Object[]{this, context, ""})).intValue();
                } else if (!TextUtils.isEmpty("")) {
                    try {
                        identifier = context.getResources().getIdentifier("", "drawable", context.getPackageName());
                    } catch (Exception unused) {
                    }
                }
            }
            if (identifier == 0) {
                return null;
            }
            try {
                return context.getDrawable(identifier);
            } catch (Exception unused2) {
                return null;
            }
        }
    }

    public static boolean a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-479522526")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-479522526", new Object[]{str})).booleanValue();
        }
        return !TextUtils.isEmpty(str) && str.indexOf("country_") == 0;
    }

    public static void b(ImageView imageView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "658310078")) {
            iSurgeon.surgeon$dispatch("658310078", new Object[]{imageView, str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            imageView.setImageDrawable(null);
            return;
        }
        d61.d dVarB = d61.e.b();
        Context context = imageView.getContext();
        h hVar = new h();
        hVar.f70515a = context;
        hVar.f70516b = str;
        g gVar = new g();
        gVar.f70514a = new WeakReference<>(imageView);
        dVarB.a(hVar, gVar, true);
    }

    public static boolean c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "821861733")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("821861733", new Object[]{str})).booleanValue();
        }
        return !TextUtils.isEmpty(str) && str.endsWith(".gif");
    }

    public static void d(Application application, boolean z12, boolean z13) {
        AHELongSparseArray aHELongSparseArray;
        int i12 = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-376267530")) {
            iSurgeon.surgeon$dispatch("-376267530", new Object[]{application, Boolean.valueOf(z12), Boolean.valueOf(z13)});
            return;
        }
        if (z12 && f70508a.compareAndSet(false, true)) {
            com.ahe.android.hybridengine.l.a aVar = new com.ahe.android.hybridengine.l.a();
            aVar.n(z13);
            AHELongSparseArray aHELongSparseArray2 = new AHELongSparseArray(11);
            AHELongSparseArray aHELongSparseArray3 = new AHELongSparseArray(11);
            aHELongSparseArray2.put(18043027130931L, new AHEDataParserNewIsRtl());
            aHELongSparseArray3.putAll(f4.a.a());
            aVar.f(aHELongSparseArray2);
            aVar.e(aHELongSparseArray3);
            AHELongSparseArray aHELongSparseArray4 = new AHELongSparseArray(8);
            AHELongSparseArray aHELongSparseArray5 = new AHELongSparseArray(8);
            aHELongSparseArray5.putAll(f4.e.a());
            AHELongSparseArray<u> aHELongSparseArray6 = f70510c;
            if (aHELongSparseArray6.size() > 0) {
                aHELongSparseArray4.putAll((AHELongSparseArray) aHELongSparseArray6);
            }
            aVar.k(aHELongSparseArray4);
            aVar.j(aHELongSparseArray5);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "977926385")) {
                aHELongSparseArray = (AHELongSparseArray) iSurgeon2.surgeon$dispatch("977926385", new Object[0]);
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                g5.c cVar = new g5.c();
                g5.b bVar = new g5.b();
                AHELongSparseArray aHELongSparseArray7 = new AHELongSparseArray(8);
                aHELongSparseArray7.put(-3875347475239391573L, new AHEWrapperBuilder(new AHEOptimizeCategoryPriceLabelWidgetNode.Builder(), cVar));
                aHELongSparseArray7.put(6256647637976761615L, new AHEWrapperBuilder(new AHEAEOptimizeImageWidgetNode.Builder(), cVar));
                aHELongSparseArray7.put(2939492780234449872L, new AHEWrapperBuilder(new AHEAEOptimizeTextWidgetNode.Builder(), cVar));
                aHELongSparseArray7.put(741305028109891027L, new AHELooperWrapperLayoutWidgetNode.Builder(new cc0.a()));
                aHELongSparseArray7.put(6089962812297733630L, new AHEWrapperBuilder(new AHEOptimizeAddOnRichTextWidgetNode.Builder(), cVar));
                aHELongSparseArray7.put(AHEAENewCountDownViewWidgetNode.DXAENEWCOUNTDOWNVIEW_AENEWCOUNTDOWNVIEW, new AHEWrapperBuilder(new AHEAENewCountDownViewWidgetNode.Builder(), bVar));
                aHELongSparseArray7.put(AHEAESearchRedPacketWidgetNode.AHE_WIDGET_AESEARCHREDPACKET, new AHEWrapperBuilder(new AHEAESearchRedPacketWidgetNode.Builder(), bVar));
                aHELongSparseArray7.put(AHEAECombineOrders2024WidgetNode.AHEAECOMBINEORDERS2024_AECOMBINEORDERS2024, new AHEWrapperBuilder(new AHEAECombineOrders2024WidgetNode.Builder(), bVar));
                aHELongSparseArray7.put(AHEAEScrollerIndicatorWidgetNode.DXAESCROLLERINDICATOR_AESCROLLERINDICATOR, new AHEOptimizeWrapperWidgetNode.Builder(new i5.a()));
                u5.f fVar = u5.f.f70365a;
                if (fVar.d()) {
                    fVar.g("AHEOptimizePipeline", "createOptimizeWidgetNodeArray costTime: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                }
                aHELongSparseArray = aHELongSparseArray7;
            }
            aVar.r(aHELongSparseArray);
            AHELongSparseArray aHELongSparseArray8 = new AHELongSparseArray(12);
            AHELongSparseArray aHELongSparseArray9 = new AHELongSparseArray(12);
            aHELongSparseArray9.putAll(f4.c.a());
            aHELongSparseArray9.append(AHERunCurlEventHandler.AHE_EVENT_RUNCURL, "com.aliexpress.android.globalhouyiadapter.view.ahetool.AHERunCurlEventHandler");
            AHELongSparseArray<a1> aHELongSparseArray10 = f70509b;
            if (aHELongSparseArray10.size() > 0) {
                aHELongSparseArray8.putAll((AHELongSparseArray) aHELongSparseArray10);
            }
            aVar.h(aHELongSparseArray8);
            aVar.g(aHELongSparseArray9);
            aVar.u();
            aVar.i(new ub0.b());
            aVar.t(new a());
            aVar.x(new b());
            aVar.l(new c());
            aVar.s(new C0992d());
            if (com.aliexpress.service.utils.k.a()) {
                aVar.q(new e());
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-341060283")) {
                iSurgeon3.surgeon$dispatch("-341060283", new Object[]{aVar});
            } else {
                aVar.d(new j());
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-193362460")) {
                iSurgeon4.surgeon$dispatch("-193362460", new Object[]{aVar});
            } else {
                aVar.c(new k());
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "159667137")) {
                iSurgeon5.surgeon$dispatch("159667137", new Object[]{aVar});
            } else {
                aVar.o();
                aVar.m(new ub0.e());
            }
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-1189502090")) {
                iSurgeon6.surgeon$dispatch("-1189502090", new Object[]{aVar, application});
            } else {
                aVar.v(new ub0.g(application));
            }
            ISurgeon iSurgeon7 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon7, "995715121")) {
                iSurgeon7.surgeon$dispatch("995715121", new Object[]{aVar});
            } else {
                aVar.w(new l());
            }
            ISurgeon iSurgeon8 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon8, "-1897727875")) {
                iSurgeon8.surgeon$dispatch("-1897727875", new Object[]{aVar});
            } else {
                aVar.b(new i());
            }
            ISurgeon iSurgeon9 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon9, "-316467427")) {
                iSurgeon9.surgeon$dispatch("-316467427", new Object[]{aVar});
            } else {
                f fVar2 = new f();
                fVar2.f70513a = -1;
                aVar.p(fVar2);
            }
            ISurgeon iSurgeon10 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon10, "10365274")) {
                iSurgeon10.surgeon$dispatch("10365274", new Object[0]);
            } else {
                ub0.a.b().d("detail", new cf0.d());
            }
            AHEngine.x(com.aidc.immortal.a.f8351a, aVar.a());
            ISurgeon iSurgeon11 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon11, "-627864441")) {
                iSurgeon11.surgeon$dispatch("-627864441", new Object[]{application});
                return;
            }
            AHEJSExportManager aHEJSExportManager = AHEJSExportManager.INSTANCE;
            aHEJSExportManager.setProperty(Console.class);
            aHEJSExportManager.setProperty(AHE.class);
            aHEJSExportManager.setProperty(AHEHandler.class);
            aHEJSExportManager.setProperty(AHEEventHandlerForJS.class);
            aHEJSExportManager.setProperty(AHEUniAPICache.class);
            aHEJSExportManager.setProperty(AHEUniAPIDevice.class);
            aHEJSExportManager.setProperty(AHEUniAPIEvent.class);
            aHEJSExportManager.setProperty(AHEUniAPIMedia.class);
            aHEJSExportManager.setProperty(AHEUniAPINavigation.class);
            aHEJSExportManager.setProperty(AHEUniAPIUserTrack.class);
            aHEJSExportManager.setProperty(AHEUniAPIUI.class);
            aHEJSExportManager.setProperty(AHEUniAPIUser.class);
            aHEJSExportManager.setProperty(AHEUniAPIUtil.class);
            aHEJSExportManager.setProperty(AHEUniAPIScroll.class);
            AHEConfig aHEConfigBuild = new AHEConfig.Builder().setEnvAdapter(new vb0.a()).build();
            AHEEnvironment.setAheConfig(aHEConfigBuild);
            new Handler(Looper.getMainLooper()).postDelayed(new ar0.e(application, aHEConfigBuild, i12), 5000L);
        }
    }
}
