package vs;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.os.Environment;
import androidx.core.graphics.drawable.IconCompat;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.service.utils.l;
import java.io.ByteArrayInputStream;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends android.taobao.windvane.connect.c<android.taobao.windvane.connect.e> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ Ref.ObjectRef a;
    public final /* synthetic */ e b;

    public b(Ref.ObjectRef objectRef, e eVar) {
        this.a = objectRef;
        this.b = eVar;
    }

    public final void onError(int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1801256773")) {
            iSurgeon.surgeon$dispatch("1801256773", new Object[]{this, Integer.valueOf(i), str});
        } else {
            i.f(str, "message");
            this.b.a(null);
        }
    }

    public final void onFinish(Object obj, int i) {
        android.taobao.windvane.connect.e eVar = (android.taobao.windvane.connect.e) obj;
        Ref.ObjectRef objectRef = this.a;
        e eVar2 = this.b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "557440607")) {
            iSurgeon.surgeon$dispatch("557440607", new Object[]{this, eVar, Integer.valueOf(i)});
            return;
        }
        i.f(eVar, AHEWrapperView.DATA);
        try {
            if (!(eVar.a == 200) || !"mounted".equals(Environment.getExternalStorageState())) {
                eVar2.a(null);
                return;
            }
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(new ByteArrayInputStream(eVar.c));
            PorterDuff.Mode mode = IconCompat.k;
            bitmapDecodeStream.getClass();
            IconCompat iconCompat = new IconCompat(1);
            iconCompat.b = bitmapDecodeStream;
            objectRef.element = iconCompat;
            eVar2.b(iconCompat);
        } catch (Exception e) {
            l.b("ShortcutPermission", e.getMessage(), e, new Object[0]);
            eVar2.a(null);
        } catch (OutOfMemoryError e2) {
            l.b("ShortcutPermission", e2.getMessage(), e2, new Object[0]);
            eVar2.a(null);
        }
    }
}
