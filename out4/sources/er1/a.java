package er1;

import android.text.TextUtils;
import ar1.d;
import com.taobao.accs.base.AccsAbstractDataListener;
import com.taobao.accs.base.TaoBaseService;
import dr1.h;
import dr1.i;
import ir1.b;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends AccsAbstractDataListener {
    public final d b;
    public final ArrayList a = new ArrayList();
    public final ir1.a c = b.d(a.class);

    public a(d dVar) {
        this.b = dVar;
    }

    public final void a(i iVar) {
        synchronized (this.a) {
            this.a.add(iVar);
        }
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public final void onData(String str, String str2, String str3, byte[] bArr, TaoBaseService.ExtraInfo extraInfo) {
        String str4;
        ir1.a aVar = this.c;
        aVar.b("recv accs update");
        if (bArr == null) {
            return;
        }
        try {
            str4 = new String(bArr, "utf-8");
        } catch (UnsupportedEncodingException unused) {
            str4 = null;
        }
        String str5 = str4;
        d dVar = this.b;
        if (dVar != null) {
            dVar.a("update_center_accs", "accs_message_receiver", str3);
        }
        if (TextUtils.isEmpty(str5)) {
            return;
        }
        aVar.b("accs update dispatch");
        String str6 = h.a;
        String[] strArr = {str3};
        Iterator it = new ArrayList(this.a).iterator();
        while (it.hasNext()) {
            ((fr1.a) it.next()).a("accs", null, true, str5, strArr);
        }
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public final void onBind(String str, int i, TaoBaseService.ExtraInfo extraInfo) {
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public final void onUnbind(String str, int i, TaoBaseService.ExtraInfo extraInfo) {
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public final void onSendData(String str, String str2, int i, TaoBaseService.ExtraInfo extraInfo) {
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public final void onResponse(String str, String str2, int i, byte[] bArr, TaoBaseService.ExtraInfo extraInfo) {
    }
}
