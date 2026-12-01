package rd0;

import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.util.SparseArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class b extends Fragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray<a.InterfaceC0889a> f67173a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Random f67174b = new Random();

    public static b a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1675176124") ? (b) iSurgeon.surgeon$dispatch("-1675176124", new Object[0]) : new b();
    }

    public final void b(Intent intent, a.InterfaceC0889a interfaceC0889a) {
        int iNextInt;
        int iIntValue;
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1168974573")) {
            iSurgeon.surgeon$dispatch("-1168974573", new Object[]{this, intent, interfaceC0889a});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "1567231812");
        SparseArray<a.InterfaceC0889a> sparseArray = this.f67173a;
        if (zSupport) {
            iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("1567231812", new Object[]{this})).intValue();
        } else {
            do {
                iNextInt = this.f67174b.nextInt(65535);
                i12++;
                if (sparseArray.indexOfKey(iNextInt) < 0) {
                    break;
                }
            } while (i12 < 10);
            iIntValue = iNextInt;
        }
        sparseArray.put(iIntValue, interfaceC0889a);
        startActivityForResult(intent, iIntValue);
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i12, int i13, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-517061571")) {
            iSurgeon.surgeon$dispatch("-517061571", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), intent});
            return;
        }
        super.onActivityResult(i12, i13, intent);
        SparseArray<a.InterfaceC0889a> sparseArray = this.f67173a;
        a.InterfaceC0889a interfaceC0889a = sparseArray.get(i12);
        sparseArray.remove(i12);
        if (interfaceC0889a != null) {
            interfaceC0889a.a(i13, intent);
        }
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1542337188")) {
            iSurgeon.surgeon$dispatch("1542337188", new Object[]{this, bundle});
        } else {
            super.onCreate(bundle);
            setRetainInstance(true);
        }
    }
}
