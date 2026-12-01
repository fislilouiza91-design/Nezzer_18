package om1;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.lifecycle.LiveData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.ToastUtil;
import kotlin.jvm.internal.i;
import lm1.h;
import lm1.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class a extends androidx.lifecycle.a implements k, c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public h b;

    @Nullable
    public uo1.d c;

    public a(@NonNull Application application) {
        super(application);
    }

    @NonNull
    public final h N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2144311578")) {
            return (h) iSurgeon.surgeon$dispatch("-2144311578", new Object[]{this});
        }
        if (this.b == null) {
            this.b = new h();
        }
        return this.b;
    }

    public final void O0(@StringRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-389744154")) {
            iSurgeon.surgeon$dispatch("-389744154", new Object[]{this, 2131887848});
            return;
        }
        ToastUtil.ToastType toastType = ToastUtil.ToastType.ERROR;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1818377017")) {
            iSurgeon2.surgeon$dispatch("-1818377017", new Object[]{this, 2131887848, toastType});
        } else {
            showToast(2131887848, 0, toastType);
        }
    }

    public final void P0(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1681450311")) {
            iSurgeon.surgeon$dispatch("1681450311", new Object[]{this, str});
            return;
        }
        ToastUtil.ToastType toastType = ToastUtil.ToastType.ERROR;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1620249128")) {
            iSurgeon2.surgeon$dispatch("1620249128", new Object[]{this, str, toastType});
        } else {
            showToast(str, 0, toastType);
        }
    }

    @Override // om1.c
    @NonNull
    public final LiveData<uo1.h> d0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-968157588")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-968157588", new Object[]{this});
        }
        if (this.c == null) {
            this.c = new uo1.d();
        }
        return this.c;
    }

    public final void onCleared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-712669638")) {
            iSurgeon.surgeon$dispatch("-712669638", new Object[]{this});
            return;
        }
        super/*androidx.lifecycle.v0*/.onCleared();
        h hVar = this.b;
        if (hVar != null) {
            hVar.cancel();
        }
    }

    @Override // lm1.k
    public final void showToast(@StringRes int i, int i2, @NonNull ToastUtil.ToastType toastType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1913317698")) {
            iSurgeon.surgeon$dispatch("-1913317698", new Object[]{this, Integer.valueOf(i), 0, toastType});
            return;
        }
        uo1.d dVar = this.c;
        if (dVar != null && dVar.e()) {
            this.c.m(new uo1.h(null, i, true, toastType));
        } else {
            if (i == 0) {
                return;
            }
            Application application = ((androidx.lifecycle.a) this).a;
            i.d(application, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication");
            ToastUtil.f(application, i, toastType);
        }
    }

    @Override // lm1.k
    public final void showToast(@Nullable String str, int i, @NonNull ToastUtil.ToastType toastType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1604877693")) {
            iSurgeon.surgeon$dispatch("1604877693", new Object[]{this, str, 0, toastType});
            return;
        }
        uo1.d dVar = this.c;
        if (dVar != null && dVar.e()) {
            this.c.m(new uo1.h(str, 0, false, toastType));
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Application application = ((androidx.lifecycle.a) this).a;
            i.d(application, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication");
            ToastUtil.g(application, str, toastType);
        }
    }
}
