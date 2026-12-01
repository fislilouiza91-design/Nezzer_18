package i4;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.b0;
import com.ahe.android.hybridengine.g;
import com.ahe.android.hybridengine.i0;
import com.ahe.android.hybridengine.l0;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.s;
import com.ahe.android.hybridengine.u;
import com.ahe.android.hybridengine.v;
import com.ahe.android.hybridengine.v0;
import com.ahe.android.hybridengine.w0;
import com.ahe.android.hybridengine.widget.AHETemplateWidgetNode;
import com.ahe.android.hybridengine.widget.recycler.f;
import com.alibaba.fastjson.parser.JSONToken;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.home.v4.delegate.ANCHomeUltronAHEAdapterDelegate;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends com.ahe.android.hybridengine.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13882e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HashMap<String, i0> f13883f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f13884g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f13885h;

    public static class a extends Handler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<b> f13886a;

        public a(b bVar, Looper looper) {
            super(looper);
            this.f13886a = new WeakReference<>(bVar);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1221697336")) {
                iSurgeon.surgeon$dispatch("1221697336", new Object[]{this, message});
            }
            if (message == null) {
                return;
            }
            b bVar = this.f13886a.get();
            if (bVar == null) {
                removeCallbacksAndMessages(null);
                return;
            }
            try {
                switch (message.what) {
                    case 1:
                        ((Runnable) message.obj).run();
                        break;
                    case 2:
                        ((Runnable) message.obj).run();
                        break;
                    case 3:
                    default:
                        break;
                    case 4:
                        b.e(bVar);
                        break;
                    case 5:
                        b.d(bVar);
                        break;
                    case 6:
                        b.f(bVar);
                        break;
                    case 7:
                        bVar.l((AHERuntimeContext) message.obj);
                        break;
                    case 8:
                        b.g(bVar);
                        break;
                    case 9:
                        ((Runnable) message.obj).run();
                        break;
                    case 10:
                        ((Runnable) message.obj).run();
                        break;
                    case 11:
                        bVar.m((AHERuntimeContext) message.obj);
                        break;
                    case 12:
                        b.h(bVar);
                        break;
                    case JSONToken.RBRACE /* 13 */:
                        bVar.n();
                        break;
                }
            } catch (Throwable th2) {
                n4.a.b(th2);
            }
        }
    }

    public b(@NonNull g gVar) {
        super(gVar);
        this.f13881d = -1;
        try {
            this.f13885h = new a(this, s5.c.c().getLooper());
        } catch (Throwable th2) {
            this.f13885h = new a(this, Looper.getMainLooper());
            AHEAppMonitor.k(this.f4913b, null, "AsyncRender", "Async_Render_3.0_init_Crash", 120004, n4.a.a(th2));
        }
    }

    public static void d(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "31567738")) {
            iSurgeon.surgeon$dispatch("31567738", new Object[]{bVar});
        }
    }

    public static void e(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1084196461")) {
            iSurgeon.surgeon$dispatch("1084196461", new Object[]{bVar});
        } else {
            bVar.f13884g = true;
            s5.c.b();
        }
    }

    public static void f(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-696131794")) {
            iSurgeon.surgeon$dispatch("-696131794", new Object[]{bVar});
            return;
        }
        if (bVar.f13884g) {
            HashMap<String, i0> map = bVar.f13883f;
            if (map != null) {
                for (i0 i0Var : map.values()) {
                    if (!i0Var.f5166b) {
                        s5.c.k(new o5.g(2, i0Var));
                    }
                }
            }
            bVar.f13884g = false;
        }
    }

    public static void g(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-28116980")) {
            iSurgeon.surgeon$dispatch("-28116980", new Object[]{bVar});
            return;
        }
        int i10 = bVar.f13881d;
        if (i10 == 0) {
            return;
        }
        String str = bVar.f4913b;
        if (i10 > 0) {
            float f10 = i10 / i10;
            HashMap map = new HashMap();
            map.put("totalNum", String.valueOf(bVar.f13881d));
            map.put("cancelNum", String.valueOf(0));
            map.put("fillRate", String.valueOf(f10));
            AHEAppMonitor.g(str, "PreRender_FillRate", map);
            StringBuilder sb2 = new StringBuilder("任务填充率=");
            sb2.append(f10);
            sb2.append("预加载任务创建=");
            b5.a.i("AHEAsyncRenderManager", com.alibaba.fastjson.serializer.b.c(bVar.f13881d, "任务取消=0", sb2));
        }
        int i11 = bVar.f13882e;
        if (i11 > 0) {
            float f11 = 0 / i11;
            HashMap map2 = new HashMap();
            map2.put("totalNum", String.valueOf(bVar.f13882e));
            map2.put("hitNum", String.valueOf(0));
            map2.put("hitRate", String.valueOf(f11));
            AHEAppMonitor.g(str, "PreRender_HitRate", map2);
            StringBuilder sb3 = new StringBuilder("缓存命中率=");
            sb3.append(f11);
            sb3.append("模板渲染调用次数=");
            b5.a.i("AHEAsyncRenderManager", com.alibaba.fastjson.serializer.b.c(bVar.f13882e, "缓存命中的调用次数=0", sb3));
        }
        if (bVar.c().l() > 0) {
            float fL = bVar.f13881d / bVar.c().l();
            HashMap map3 = new HashMap();
            map3.put("maxNum", String.valueOf(bVar.c().l()));
            map3.put("taskNum", String.valueOf(0));
            map3.put("hitRate", String.valueOf(fL));
            AHEAppMonitor.g(str, "PreRender_OccupationRate", map3);
            b5.a.i("AHEAsyncRenderManager", "缓存利用率=" + fL + "缓存最大个数限制=" + bVar.c().l() + "预加载的创建任务=" + bVar.f13881d);
        }
        bVar.f13881d = 0;
        bVar.f13882e = 0;
    }

    public static void h(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1664887052")) {
            iSurgeon.surgeon$dispatch("1664887052", new Object[]{bVar});
            return;
        }
        HashMap<String, i0> map = bVar.f13883f;
        if (map != null) {
            map.clear();
        }
    }

    public final void A(Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1781894287")) {
            iSurgeon.surgeon$dispatch("-1781894287", new Object[]{this, runnable});
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = runnable;
        this.f13885h.sendMessage(messageObtain);
    }

    public final void B() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1779505963")) {
            iSurgeon.surgeon$dispatch("-1779505963", new Object[]{this});
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 8;
        this.f13885h.sendMessage(messageObtain);
    }

    public final void C(@NonNull v0 v0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "464823034")) {
            iSurgeon.surgeon$dispatch("464823034", new Object[]{this, v0Var});
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 10;
        messageObtain.obj = v0Var;
        this.f13885h.sendMessage(messageObtain);
    }

    public final void i(@NonNull u uVar, @NonNull AHERenderOptions aHERenderOptions, @NonNull l0 l0Var, @Nullable j4.a aVar, @NonNull j6.b bVar, @NonNull ArrayList arrayList) {
        j4.d bVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-648793794")) {
            iSurgeon.surgeon$dispatch("-648793794", new Object[]{this, arrayList, aHERenderOptions, l0Var, uVar, bVar, aVar, Boolean.TRUE});
            return;
        }
        if (aHERenderOptions.f() == 1) {
            bVar2 = new j4.c(uVar, aHERenderOptions, l0Var, aVar, bVar, arrayList);
        } else {
            bVar2 = aHERenderOptions.f() == 2 ? new j4.b(uVar, aHERenderOptions, l0Var, aVar, bVar, arrayList) : null;
        }
        if (bVar2 != null) {
            bVar2.h();
        }
    }

    public final void j(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1070200056")) {
            iSurgeon.surgeon$dispatch("1070200056", new Object[]{this, aHERuntimeContext});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1764664678")) {
            iSurgeon2.surgeon$dispatch("-1764664678", new Object[]{this, aHERuntimeContext});
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 7;
        messageObtain.obj = aHERuntimeContext;
        this.f13885h.sendMessage(messageObtain);
    }

    public final void k(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-91656154")) {
            iSurgeon.surgeon$dispatch("-91656154", new Object[]{this, aHERuntimeContext});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1038458643")) {
            iSurgeon2.surgeon$dispatch("-1038458643", new Object[]{this, aHERuntimeContext});
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 11;
        messageObtain.obj = aHERuntimeContext;
        this.f13885h.sendMessage(messageObtain);
    }

    public final void l(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-53222159")) {
            iSurgeon.surgeon$dispatch("-53222159", new Object[]{this, aHERuntimeContext});
        } else {
            this.f13882e++;
        }
    }

    public final void m(AHERuntimeContext aHERuntimeContext) {
        i0 i0VarRemove;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2075212833")) {
            iSurgeon.surgeon$dispatch("-2075212833", new Object[]{this, aHERuntimeContext});
            return;
        }
        HashMap<String, i0> map = this.f13883f;
        if (map == null || (i0VarRemove = map.remove(o(aHERuntimeContext))) == null) {
            return;
        }
        i0VarRemove.c();
    }

    public final void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1766948273")) {
            iSurgeon.surgeon$dispatch("-1766948273", new Object[]{this});
            return;
        }
        if (this.f13883f != null) {
            HashSet hashSet = new HashSet();
            for (Map.Entry<String, i0> entry : this.f13883f.entrySet()) {
                if (entry.getValue().f5166b) {
                    hashSet.add(entry.getKey());
                }
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                this.f13883f.remove((String) it.next());
            }
        }
    }

    public final String o(@NonNull AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1574991092")) {
            return (String) iSurgeon.surgeon$dispatch("1574991092", new Object[]{this, aHERuntimeContext});
        }
        return aHERuntimeContext.b0() instanceof AHETemplateWidgetNode ? aHERuntimeContext.o() : aHERuntimeContext.n();
    }

    public final void p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1534523692")) {
            iSurgeon.surgeon$dispatch("-1534523692", new Object[]{this});
        } else {
            if (this.f13881d == -1) {
                return;
            }
            z();
        }
    }

    public final void q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1547955055")) {
            iSurgeon.surgeon$dispatch("1547955055", new Object[]{this});
            return;
        }
        if (this.f13881d == -1) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "847668375")) {
            iSurgeon2.surgeon$dispatch("847668375", new Object[]{this});
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 6;
        this.f13885h.sendMessage(messageObtain);
    }

    public final void r() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1188149958")) {
            iSurgeon.surgeon$dispatch("-1188149958", new Object[]{this});
        } else {
            if (this.f13881d == -1) {
                return;
            }
            B();
            z();
        }
    }

    public final void s(AHERuntimeContext aHERuntimeContext, AHERenderOptions aHERenderOptions, l0 l0Var, u uVar, j6.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-976782228")) {
            iSurgeon.surgeon$dispatch("-976782228", new Object[]{this, aHERuntimeContext, aHERenderOptions, l0Var, uVar, bVar});
        } else {
            s5.c.i(new o5.g(0, new v(aHERuntimeContext, aHERenderOptions, l0Var, this.f4914c, bVar, null)));
        }
    }

    public final void t(AHERuntimeContext aHERuntimeContext, AHERenderOptions aHERenderOptions) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-94048146")) {
            iSurgeon.surgeon$dispatch("-94048146", new Object[]{this, aHERuntimeContext, aHERenderOptions});
            return;
        }
        s sVar = new s();
        sVar.f5314a = aHERuntimeContext;
        sVar.f5315b = aHERenderOptions;
        s5.c.i(new o5.g(0, sVar));
    }

    public final void u(AHERuntimeContext aHERuntimeContext, AHERenderOptions aHERenderOptions, f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-41970383")) {
            iSurgeon.surgeon$dispatch("-41970383", new Object[]{this, aHERuntimeContext, aHERenderOptions, null, null, bVar});
            return;
        }
        if (this.f13883f == null) {
            this.f13883f = new HashMap<>();
        }
        String strO = o(aHERuntimeContext);
        if (this.f13883f.containsKey(strO)) {
            return;
        }
        g gVar = this.f4914c;
        i0 i0Var = new i0();
        i0Var.f5165a = aHERuntimeContext;
        i0Var.f5169e = aHERenderOptions;
        i0Var.f5167c = gVar.d();
        i0Var.f5168d = gVar;
        i0Var.f5170f = new WeakReference<>(null);
        i0Var.f5172h = bVar;
        s5.c.k(new o5.g(2, i0Var));
        this.f13883f.put(strO, i0Var);
    }

    public final void v(AHERuntimeContext aHERuntimeContext, AHERenderOptions aHERenderOptions, l0 l0Var, u uVar, j6.b bVar, ANCHomeUltronAHEAdapterDelegate.HomeHolder.b bVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-905342316")) {
            iSurgeon.surgeon$dispatch("-905342316", new Object[]{this, aHERuntimeContext, aHERenderOptions, l0Var, uVar, bVar, bVar2});
        } else {
            s5.c.f(new o5.g(0, new b0(aHERuntimeContext, aHERenderOptions, l0Var, this.f4914c, bVar, bVar2)));
        }
    }

    public final void w() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1063785696")) {
            iSurgeon.surgeon$dispatch("-1063785696", new Object[]{this});
            return;
        }
        if (this.f13881d == -1) {
            return;
        }
        B();
        z();
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-511626205");
        a aVar = this.f13885h;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-511626205", new Object[]{this});
        } else {
            Message messageObtain = Message.obtain();
            messageObtain.what = 5;
            aVar.sendMessage(messageObtain);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1915079413")) {
            iSurgeon3.surgeon$dispatch("1915079413", new Object[]{this});
            return;
        }
        Message messageObtain2 = Message.obtain();
        messageObtain2.what = 12;
        aVar.sendMessage(messageObtain2);
    }

    public final void x(w0 w0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "38351098")) {
            iSurgeon.surgeon$dispatch("38351098", new Object[]{this, w0Var});
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 9;
        messageObtain.obj = w0Var;
        this.f13885h.sendMessage(messageObtain);
    }

    public final void y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "165819816")) {
            iSurgeon.surgeon$dispatch("165819816", new Object[]{this});
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 13;
        this.f13885h.sendMessage(messageObtain);
    }

    public final void z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1000886806")) {
            iSurgeon.surgeon$dispatch("1000886806", new Object[]{this});
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 4;
        this.f13885h.sendMessage(messageObtain);
    }
}
