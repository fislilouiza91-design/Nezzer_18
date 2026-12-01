package ez;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.app.q;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.snapshot.view.AHESnapshotImageView;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.imp.DMComponent;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final FrameLayout a;

    @NotNull
    public final e b;

    @Nullable
    public RcmdTabPageFragment c;

    @Nullable
    public com.aliexpress.android.aesearch.common.floor.product.d d;
    public int e;

    @Nullable
    public AHERootView f;

    @NotNull
    public String g;

    @NotNull
    public final a h;

    @Nullable
    public C0112b i;

    public final class a implements mt.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public boolean a;

        @Nullable
        public AHESnapshotImageView b;

        /* JADX INFO: renamed from: ez.b$a$a, reason: collision with other inner class name */
        public static final class C0111a implements ac0.a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ b a;

            public C0111a(b bVar) {
                this.a = bVar;
            }

            @Override // ac0.a
            public final void a(@Nullable AHESnapshotModel aHESnapshotModel) {
                ac0.a aVarO;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1015540256")) {
                    iSurgeon.surgeon$dispatch("-1015540256", new Object[]{this, aHESnapshotModel});
                    return;
                }
                RcmdTabPageFragment rcmdTabPageFragment = this.a.c;
                if (rcmdTabPageFragment == null || (aVarO = rcmdTabPageFragment.o()) == null) {
                    return;
                }
                aVarO.a(aHESnapshotModel);
            }
        }

        public a() {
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
        public static void a(AHESnapshotImageView aHESnapshotImageView, b bVar, a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1734651360")) {
                iSurgeon.surgeon$dispatch("-1734651360", new Object[]{aHESnapshotImageView, bVar, aVar});
                return;
            }
            i.f(aHESnapshotImageView, "$img");
            i.f(bVar, "this$0");
            i.f(aVar, "this$1");
            if (aHESnapshotImageView.getParent() != null) {
                bVar.a.removeView(aHESnapshotImageView);
            }
            aVar.b = null;
            aVar.a = false;
        }

        @Override // mt.d
        public final boolean g() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1778796548")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1778796548", new Object[]{this})).booleanValue();
            }
            RcmdTabPageFragment rcmdTabPageFragment = b.this.c;
            if (rcmdTabPageFragment != null) {
                return rcmdTabPageFragment.g();
            }
            return false;
        }

        @Override // mt.d
        public final void h(boolean z) {
            AHESnapshotImageView aHESnapshotImageView;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "863412078")) {
                iSurgeon.surgeon$dispatch("863412078", new Object[]{this, Boolean.valueOf(z)});
            } else {
                if (!z || (aHESnapshotImageView = this.b) == null) {
                    return;
                }
                aHESnapshotImageView.onAppear();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v7, types: [android.view.View, com.aliexpress.component.ahe.snapshot.view.AHESnapshotImageView] */
        @Override // mt.d
        public final void i(@NotNull ViewGroup viewGroup, @NotNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1651218485")) {
                iSurgeon.surgeon$dispatch("-1651218485", new Object[]{this, viewGroup, jSONObject});
                return;
            }
            i.f(viewGroup, "root");
            Bitmap bitmap = null;
            if (this.b == null) {
                b bVar = b.this;
                Context context = bVar.a.getContext();
                i.e(context, "itemView.context");
                ?? aHESnapshotImageView = new AHESnapshotImageView(context);
                RcmdTabPageFragment rcmdTabPageFragment = bVar.c;
                aHESnapshotImageView.setActionInterface(rcmdTabPageFragment != null ? rcmdTabPageFragment.l() : null);
                aHESnapshotImageView.setDisplayListener(new C0111a(bVar));
                this.b = aHESnapshotImageView;
                bVar.a.addView(aHESnapshotImageView);
            }
            if (ky.b.a.b()) {
                StringBuilder sb = new StringBuilder();
                StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("ItemAHEFloorHolder", ": ", "onBindSp bitmap : ", sb);
                HashMap<String, SoftReference<Bitmap>> mapA = zb0.c.a.a();
                if (mapA != null) {
                    Object obj = jSONObject.get("filePath");
                    if (obj == null) {
                        obj = InitSecurityBridge.BLANK_STRING;
                    }
                    SoftReference<Bitmap> softReference = mapA.get(obj);
                    if (softReference != null) {
                        bitmap = softReference.get();
                    }
                }
                sbA.append(bitmap);
                sb.append(sbA.toString());
                System.out.println((Object) sb.toString());
            }
            AHESnapshotImageView aHESnapshotImageView2 = this.b;
            i.c(aHESnapshotImageView2);
            aHESnapshotImageView2.setImageModel(jSONObject);
        }

        @Override // mt.d
        public final boolean isSnapShot() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2055531261")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("2055531261", new Object[]{this})).booleanValue();
            }
            return this.a && g();
        }

        @Override // mt.d
        public final void j(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "327200343")) {
                iSurgeon.surgeon$dispatch("327200343", new Object[]{this, Boolean.valueOf(z)});
            } else {
                this.a = z;
            }
        }

        @Override // mt.d
        public final void k() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1293715466")) {
                iSurgeon.surgeon$dispatch("-1293715466", new Object[]{this});
            }
        }

        @Override // mt.d
        public final void l() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1133614396")) {
                iSurgeon.surgeon$dispatch("1133614396", new Object[]{this});
                return;
            }
            AHESnapshotImageView aHESnapshotImageView = this.b;
            if (aHESnapshotImageView != null) {
                aHESnapshotImageView.onAppear();
            }
        }

        @Override // mt.d
        public final void m() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1787349715")) {
                iSurgeon.surgeon$dispatch("-1787349715", new Object[]{this});
                return;
            }
            final AHESnapshotImageView aHESnapshotImageView = this.b;
            if (aHESnapshotImageView == null) {
                return;
            }
            final b bVar = b.this;
            bVar.a.post(new Runnable() { // from class: ez.a
                @Override // java.lang.Runnable
                public final void run() {
                    b.a.a(aHESnapshotImageView, bVar, this);
                }
            });
        }
    }

    /* JADX INFO: renamed from: ez.b$b, reason: collision with other inner class name */
    public final class C0112b implements x4.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final com.aliexpress.android.aesearch.common.floor.product.d a;
        public final /* synthetic */ b b;

        public C0112b(@NotNull b bVar, com.aliexpress.android.aesearch.common.floor.product.d dVar) {
            i.f(dVar, "viewModel");
            this.b = bVar;
            this.a = dVar;
        }

        @NotNull
        public final String a() {
            String string;
            AHETemplateItem aHETemplateItem;
            String str;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "163043455")) {
                return (String) iSurgeon.surgeon$dispatch("163043455", new Object[]{this});
            }
            b bVar = this.b;
            AHERootView aHERootView = bVar.f;
            if (aHERootView == null || (aHETemplateItem = aHERootView.getAHETemplateItem()) == null || (str = aHETemplateItem.name) == null || (string = str.toString()) == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            StringBuilder sbB = q.b(string, '_');
            sbB.append(bVar.e);
            return sbB.toString();
        }

        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "399094720")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("399094720", new Object[]{this})).booleanValue();
            }
            b bVar = this.b;
            RcmdTabPageFragment rcmdTabPageFragment = bVar.c;
            return rcmdTabPageFragment != null && rcmdTabPageFragment.Q1(this.a) && rcmdTabPageFragment.g() && bVar.e < 6;
        }

        public final void c() {
            AHETemplateItem aHETemplateItem;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1553371176")) {
                iSurgeon.surgeon$dispatch("1553371176", new Object[]{this});
                return;
            }
            b bVar = this.b;
            bVar.h.m();
            nt.e eVar = nt.e.a;
            AHERootView aHERootView = bVar.f;
            String str = (aHERootView == null || (aHETemplateItem = aHERootView.getAHETemplateItem()) == null) ? null : aHETemplateItem.name;
            if (str == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            eVar.j(1, str);
        }

        public final void d(@Nullable JSONObject jSONObject, boolean z) {
            String string;
            String string2;
            String str;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-987414425")) {
                iSurgeon.surgeon$dispatch("-987414425", new Object[]{this, jSONObject, Boolean.valueOf(z)});
                return;
            }
            b bVar = this.b;
            AHERootView aHERootView = bVar.f;
            AHETemplateItem aHETemplateItem = aHERootView != null ? aHERootView.getAHETemplateItem() : null;
            String str2 = InitSecurityBridge.BLANK_STRING;
            if (aHETemplateItem == null || (str = aHETemplateItem.name) == null || (string = str.toString()) == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            if (aHETemplateItem != null && (string2 = Long.valueOf(aHETemplateItem.version).toString()) != null) {
                str2 = string2;
            }
            com.aliexpress.android.aesearch.common.floor.product.d dVar = this.a;
            if (jSONObject != null) {
                StringBuilder sbB = q.b(string, '_');
                sbB.append(bVar.e);
                jSONObject.put("id", sbB.toString());
                jSONObject.put("floor_version", str2);
                jSONObject.put("floorName", string);
                jSONObject.put("isAHESP", Boolean.TRUE);
                jSONObject.put("productId", dVar.h1());
                jSONObject.put("tItemType", dVar.getTItemType());
            }
            if (z && jSONObject != null && dVar.h1().length() > 0) {
                bVar.b.d(jSONObject, dVar.h1());
            }
            RcmdTabPageFragment rcmdTabPageFragment = bVar.c;
            if (rcmdTabPageFragment != null) {
                rcmdTabPageFragment.c1(jSONObject, z, bVar.e);
            }
            nt.e.a.j(2, string);
        }

        @NotNull
        public final com.aliexpress.android.aesearch.common.floor.product.d e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "457276794") ? (com.aliexpress.android.aesearch.common.floor.product.d) iSurgeon.surgeon$dispatch("457276794", new Object[]{this}) : this.a;
        }
    }

    public b(@NotNull FrameLayout frameLayout, @NotNull e eVar) {
        i.f(eVar, "snapshotIndex");
        this.a = frameLayout;
        this.b = eVar;
        this.g = InitSecurityBridge.BLANK_STRING;
        this.h = new a();
    }

    public final void a(@Nullable AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1858099786")) {
            iSurgeon.surgeon$dispatch("1858099786", new Object[]{this, aHERootView});
        } else {
            this.f = aHERootView;
        }
    }

    public final boolean b() {
        com.aliexpress.android.aesearch.common.floor.product.d dVar;
        JSONObject jSONObjectB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1141126615")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1141126615", new Object[]{this})).booleanValue();
        }
        RcmdTabPageFragment rcmdTabPageFragment = this.c;
        if (rcmdTabPageFragment != null && (dVar = this.d) != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1974305867")) {
                iSurgeon2.surgeon$dispatch("-1974305867", new Object[]{this, dVar});
            } else if (!(dVar.getData() instanceof IDMComponent)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", dVar.getTItemType() + '_' + this.e);
                dVar.r1(new DMComponent(jSONObject, IGlobalHouyiService.Constant.TYPE_AHE, new JSONObject(), (Map) null));
            }
            if (rcmdTabPageFragment.g() && this.f == null && !i.a(this.g, dVar.h1()) && this.e < 6 && dVar.h1().length() != 0 && (jSONObjectB = this.b.b(dVar.h1())) != null && i.a(jSONObjectB.getBoolean("isAHESP"), Boolean.TRUE)) {
                a aVar = this.h;
                aVar.j(true);
                aVar.i(this.a, jSONObjectB);
                aVar.l();
                this.g = dVar.h1();
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    @Nullable
    public final C0112b c() {
        com.aliexpress.android.aesearch.common.floor.product.d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-649691135")) {
            return (C0112b) iSurgeon.surgeon$dispatch("-649691135", new Object[]{this});
        }
        RcmdTabPageFragment rcmdTabPageFragment = this.c;
        if (rcmdTabPageFragment == null || !rcmdTabPageFragment.g() || this.e >= 6 || (dVar = this.d) == null || !rcmdTabPageFragment.Q1(dVar)) {
            return null;
        }
        C0112b c0112b = this.i;
        if (c0112b == null) {
            this.i = new C0112b(this, dVar);
        } else {
            com.aliexpress.android.aesearch.common.floor.product.d dVarE = c0112b.e();
            if (!i.a(dVarE != null ? dVarE.h1() : null, dVar.h1())) {
                this.i = new C0112b(this, dVar);
            }
        }
        return this.i;
    }

    public final void d(@Nullable RcmdTabPageFragment rcmdTabPageFragment, @NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1847167931")) {
            iSurgeon.surgeon$dispatch("1847167931", new Object[]{this, rcmdTabPageFragment, dVar, Integer.valueOf(i)});
            return;
        }
        i.f(dVar, "vm");
        this.c = rcmdTabPageFragment;
        this.d = dVar;
        this.e = i;
        if (this.g.length() <= 0 || i.a(this.g, dVar.h1())) {
            return;
        }
        this.g = InitSecurityBridge.BLANK_STRING;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1799553675")) {
            iSurgeon.surgeon$dispatch("-1799553675", new Object[]{this});
        } else {
            this.h.m();
        }
    }
}
