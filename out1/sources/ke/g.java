package ke;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import android.view.LayoutInflater;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.p002lifecycle.x;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.aliexpress.service.utils.l;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<f> f14424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f14425b;

    public g(@NonNull f fVar) {
        if (fVar == null) {
            return;
        }
        this.f14424a = new WeakReference<>(fVar);
        String[] strArr = new String[4];
        this.f14425b = strArr;
        Arrays.fill(strArr, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static f a(f fVar) {
        x xVar;
        if (fVar != 0 && fVar.needTrack()) {
            return fVar;
        }
        if (fVar instanceof FragmentActivity) {
            HashMap map = i.f14426a;
            List<Fragment> listF = ((FragmentActivity) fVar).getSupportFragmentManager().f2474c.f();
            if (listF == null || listF.isEmpty()) {
                xVar = null;
                break;
            }
            int size = listF.size() - 1;
            while (true) {
                if (size < 0) {
                    xVar = null;
                    break;
                }
                Fragment fragment = listF.get(size);
                if (fragment != 0 && (fragment instanceof f)) {
                    f fVar2 = (f) fragment;
                    if (fVar2.needTrack() && fragment.isVisible() && !TextUtils.isEmpty(fVar2.getPage())) {
                        x xVar2 = listF.get(size);
                        if (xVar2 instanceof Fragment) {
                            xVar = (Fragment) xVar2;
                            break;
                        }
                    }
                }
                size--;
            }
            if (xVar instanceof f) {
                f fVar3 = (f) xVar;
                if (fVar3.needTrack()) {
                    return fVar3;
                }
            }
        } else if (fVar instanceof Fragment) {
            LayoutInflater.Factory activity = ((Fragment) fVar).getActivity();
            if (activity instanceof f) {
                f fVar4 = (f) activity;
                if (fVar4.needTrack()) {
                    return fVar4;
                }
            }
        }
        return null;
    }

    public static String f(f fVar) {
        boolean z10;
        String page;
        boolean z11;
        if (fVar == null || !fVar.needTrack()) {
            return null;
        }
        if (fVar.getSPM_B() != null) {
            return fVar.getSPM_B();
        }
        String page2 = fVar.getPage();
        if (page2 == null) {
            return null;
        }
        try {
            z10 = true;
            if (page2.contains("http://")) {
                try {
                    page2 = page2.substring(page2.indexOf("http://") + 7);
                    z11 = true;
                } catch (Exception e10) {
                    e = e10;
                    l.d(CodeInputView.EMPTY_TEXT, e, new Object[0]);
                    page = fVar.getPage();
                    if (page.length() > 19) {
                        page = page.substring(0, 19);
                    }
                    return page.toLowerCase();
                }
            } else {
                z11 = false;
            }
            try {
                if (page2.contains("https://")) {
                    page2 = page2.substring(page2.indexOf("https://") + 7);
                } else {
                    z10 = z11;
                }
                if (page2.contains(WVUtils.URL_DATA_CHAR)) {
                    page2 = page2.substring(0, page2.indexOf(WVUtils.URL_DATA_CHAR));
                }
                page = page2.replaceAll("\\.", "_").replaceAll("/", "_");
            } catch (Exception e11) {
                e = e11;
                z10 = z11;
                l.d(CodeInputView.EMPTY_TEXT, e, new Object[0]);
                page = fVar.getPage();
            }
        } catch (Exception e12) {
            e = e12;
            z10 = false;
        }
        if (page.length() > 19 && !z10) {
            page = page.substring(0, 19);
        }
        return page.toLowerCase();
    }

    public static void h(f fVar, @Nullable String str, @Nullable String str2) {
        f fVarA = a(fVar);
        if (fVarA == null || !fVarA.needTrack()) {
            return;
        }
        fVarA.getSpmTracker().l(str, str2);
    }

    @NonNull
    public static String i(String str) {
        return TextUtils.isEmpty(str) ? SplashScreen.track.spmD : str;
    }

    @NonNull
    public final String b() {
        StringBuilder sb2 = new StringBuilder(20);
        String[] strArr = this.f14425b;
        if (TextUtils.isEmpty(strArr[0]) || TextUtils.isEmpty(strArr[1])) {
            k();
        }
        String[] strArr2 = this.f14425b;
        sb2.append(i(strArr2[0]));
        sb2.append(".");
        sb2.append(i(strArr2[1]));
        sb2.append(".");
        sb2.append(i(strArr2[2]));
        sb2.append(".");
        sb2.append(i(strArr2[3]));
        return sb2.toString();
    }

    @NonNull
    public final String c() {
        StringBuilder sb2 = new StringBuilder(20);
        String[] strArr = this.f14425b;
        if (TextUtils.isEmpty(strArr[0]) || TextUtils.isEmpty(strArr[1])) {
            k();
        }
        String[] strArr2 = this.f14425b;
        sb2.append(i(strArr2[0]));
        sb2.append(".");
        sb2.append(i(strArr2[1]));
        sb2.append(".");
        sb2.append(i(strArr2[2]));
        sb2.append(".");
        sb2.append(i(strArr2[3]));
        return sb2.toString();
    }

    @NonNull
    public String d(@Nullable String str, @Nullable String str2) {
        return e(str, str2, false);
    }

    @NonNull
    public final String e(@Nullable String str, @Nullable String str2, boolean z10) {
        StringBuilder sb2 = new StringBuilder(20);
        if (z10) {
            h(this.f14424a.get(), str, str2);
        }
        String[] strArr = this.f14425b;
        sb2.append(i(strArr[0]));
        sb2.append(".");
        sb2.append(i(strArr[1]));
        sb2.append(".");
        sb2.append(i(str));
        sb2.append(".");
        sb2.append(i(str2));
        return sb2.toString();
    }

    public void g(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length >= 4) {
            String strI = i(strArrSplit[0]);
            String[] strArr = this.f14425b;
            strArr[0] = strI;
            strArr[1] = i(strArrSplit[1]);
            strArr[2] = i(strArrSplit[2]);
            strArr[3] = i(strArrSplit[3]);
        }
    }

    public final void j() {
        WeakReference<f> weakReference = this.f14424a;
        f fVar = (weakReference == null || weakReference.get() == null) ? null : weakReference.get();
        if (fVar == null) {
            return;
        }
        String strI = i(fVar.getSPM_A());
        String[] strArr = this.f14425b;
        strArr[0] = strI;
        strArr[1] = i(f(fVar));
        strArr[2] = i("Shoppingbag");
    }

    public final void k() {
        String str = null;
        String[] strArr = this.f14425b;
        String str2 = (strArr == null || strArr.length != 4) ? null : strArr[2];
        if (strArr != null && strArr.length == 4) {
            str = strArr[3];
        }
        l(str2, str);
    }

    public final void l(@Nullable String str, @Nullable String str2) {
        WeakReference<f> weakReference = this.f14424a;
        f fVar = (weakReference == null || weakReference.get() == null) ? null : weakReference.get();
        if (fVar == null) {
            return;
        }
        String strI = i(fVar.getSPM_A());
        String[] strArr = this.f14425b;
        strArr[0] = strI;
        strArr[1] = i(f(fVar));
        strArr[2] = i(str);
        strArr[3] = i(str2);
    }
}
