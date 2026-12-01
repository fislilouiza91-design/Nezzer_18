package bp1;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.Log;
import androidx.core.app.t;
import androidx.core.app.u;
import androidx.core.app.v;
import androidx.core.app.x;
import androidx.core.graphics.drawable.IconCompat;
import com.alibaba.global.message.ripple.push.AccsMessage;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.util.n;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.intf.event.FailPhenixEvent;
import com.taobao.phenix.intf.event.IPhenixListener;
import com.taobao.phenix.intf.event.PhenixEvent;
import com.taobao.phenix.intf.event.SuccPhenixEvent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: bp1.a$a, reason: collision with other inner class name */
    public class C0002a implements IPhenixListener<FailPhenixEvent> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public C0002a() {
        }

        public final boolean onHappen(PhenixEvent phenixEvent) {
            FailPhenixEvent failPhenixEvent = (FailPhenixEvent) phenixEvent;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1711869699")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1711869699", new Object[]{this, failPhenixEvent})).booleanValue();
            }
            a.this.h();
            return false;
        }
    }

    public class b implements IPhenixListener<SuccPhenixEvent> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final boolean onHappen(PhenixEvent phenixEvent) {
            SuccPhenixEvent succPhenixEvent = (SuccPhenixEvent) phenixEvent;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1988534400")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1988534400", new Object[]{this, succPhenixEvent})).booleanValue();
            }
            BitmapDrawable drawable = succPhenixEvent.getDrawable();
            a aVar = a.this;
            if (drawable == null || succPhenixEvent.isIntermediate()) {
                aVar.h();
            } else {
                a.g(aVar, a.f(aVar, drawable.getBitmap()));
                succPhenixEvent.setDrawable((BitmapDrawable) null);
            }
            return false;
        }
    }

    public static Bitmap f(a aVar, Bitmap bitmap) {
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1172041762")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("-1172041762", new Object[]{aVar, bitmap});
        }
        try {
            int i = com.aliexpress.service.utils.a.i(n.a());
            Bitmap bitmapA = com.lazada.msg.ui.util.c.a(bitmap, i, i / 3);
            bitmapA.getByteCount();
            return bitmapA;
        } catch (Exception e) {
            e.printStackTrace();
            return bitmap;
        }
    }

    public static void g(a aVar, Bitmap bitmap) {
        IconCompat iconCompat;
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1986030433")) {
            iSurgeon.surgeon$dispatch("-1986030433", new Object[]{aVar, bitmap});
            return;
        }
        t tVar = new t();
        AccsMessage accsMessage = aVar.d;
        ((x) tVar).b = v.b(accsMessage.title);
        ((x) tVar).c = v.b(accsMessage.content);
        ((x) tVar).d = true;
        if (bitmap == null) {
            iconCompat = null;
        } else {
            IconCompat iconCompat2 = new IconCompat(1);
            iconCompat2.b = bitmap;
            iconCompat = iconCompat2;
        }
        tVar.e = iconCompat;
        aVar.b.j(tVar);
        super.d(accsMessage);
    }

    @Override // bp1.e, bp1.b
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-24422011")) {
            iSurgeon.surgeon$dispatch("-24422011", new Object[]{this});
            return;
        }
        super.c();
        u uVar = new u();
        uVar.e = v.b(this.d.content);
        this.b.j(uVar);
    }

    @Override // bp1.b
    public final void d(AccsMessage accsMessage) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1097824624")) {
            iSurgeon.surgeon$dispatch("1097824624", new Object[]{this, accsMessage});
            return;
        }
        try {
            i();
        } catch (Throwable th) {
            MessageLog.w("PushClickDelegateNotification", Log.getStackTraceString(th));
        }
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "523689161")) {
            iSurgeon.surgeon$dispatch("523689161", new Object[]{this});
        } else {
            super.d(this.d);
        }
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "943762272")) {
            iSurgeon.surgeon$dispatch("943762272", new Object[]{this});
            return;
        }
        try {
            Phenix.instance().load(this.d.imageUrl).succListener(new b()).failListener(new C0002a()).fetch();
        } catch (Exception e) {
            h();
            e.printStackTrace();
        }
    }
}
