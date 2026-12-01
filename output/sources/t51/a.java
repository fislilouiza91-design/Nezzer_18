package t51;

import androidx.core.os.l;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.ju.track.impl.TrackImpl;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f68928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f68929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f68930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public char f68931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f68932e;

    public final int a() throws NoSuchElementException {
        int iIntValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "330694890")) {
            return ((Integer) iSurgeon.surgeon$dispatch("330694890", new Object[]{this})).intValue();
        }
        g();
        f();
        int i12 = this.f68930c;
        int i13 = this.f68929b;
        if (i12 <= i13) {
            throw new NoSuchElementException(com.alibaba.fastjson.serializer.b.c(this.f68929b, TrackImpl.PARAM_INTERNAL_SPM_SPLIT, new StringBuilder("Reading past end of input stream at ")));
        }
        byte[] bArr = this.f68928a;
        char c12 = this.f68931d;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon2, "-183471591")) {
            while (true) {
                if (i13 >= i12) {
                    iIntValue = -1;
                    break;
                }
                if (bArr[i13] == c12) {
                    iIntValue = i13;
                    break;
                }
                i13++;
            }
        } else {
            iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("-183471591", new Object[]{bArr, Integer.valueOf(i13), Integer.valueOf(i12), Character.valueOf(c12)})).intValue();
        }
        if (iIntValue != -1) {
            int i14 = iIntValue - this.f68929b;
            this.f68929b = iIntValue + 1;
            return i14;
        }
        int i15 = this.f68930c;
        int i16 = i15 - this.f68929b;
        this.f68929b = i15;
        return i16;
    }

    public final int b() throws NoSuchElementException {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1911786704")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1911786704", new Object[]{this})).intValue();
        }
        g();
        f();
        int i13 = this.f68929b;
        int iA = a();
        byte[] bArr = this.f68928a;
        int i14 = iA + i13;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1151193649")) {
            return ((Integer) iSurgeon2.surgeon$dispatch("-1151193649", new Object[]{bArr, Integer.valueOf(i13), Integer.valueOf(i14)})).intValue();
        }
        while (i13 < i14) {
            int i15 = i13 + 1;
            int i16 = bArr[i13] - 48;
            if (i16 < 0 || i16 > 9) {
                throw new NumberFormatException(l.c(i13, "Invalid int in buffer at ", TrackImpl.PARAM_INTERNAL_SPM_SPLIT));
            }
            i12 = (i12 * 10) + i16;
            i13 = i15;
        }
        return i12;
    }

    public final boolean c() throws NoSuchElementException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "550900828")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("550900828", new Object[]{this, "lo"})).booleanValue();
        }
        int i12 = this.f68929b;
        if (2 == a()) {
            for (int i13 = 0; i13 < 2; i13++) {
                if ("lo".charAt(i13) == this.f68928a[i12]) {
                    i12++;
                }
            }
            return true;
        }
        return false;
    }

    public final void d(int i12, byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-492257984")) {
            return;
        }
        this.f68928a = bArr;
        this.f68929b = 0;
        this.f68930c = i12;
        this.f68932e = false;
    }

    public final void e() throws NoSuchElementException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-792263982")) {
            iSurgeon.surgeon$dispatch("-792263982", new Object[]{this});
            return;
        }
        g();
        f();
        a();
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "52743294")) {
            iSurgeon.surgeon$dispatch("52743294", new Object[]{this});
        } else if (!this.f68932e) {
            throw new IllegalStateException("Must call useDelimiter first");
        }
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1025763930")) {
            iSurgeon.surgeon$dispatch("1025763930", new Object[]{this});
        } else if (this.f68928a == null) {
            throw new IllegalStateException("Must call reset first");
        }
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1503001638")) {
            return;
        }
        g();
        this.f68931d = ' ';
        this.f68932e = true;
    }
}
