package si;

import android.widget.EditText;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SoftReference<EditText> f15894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f15895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f15897d;

    public static void a(EditText editText) {
        b bVar = new b();
        bVar.f15895b = true;
        bVar.f15896c = false;
        bVar.f15897d = true;
        SoftReference<EditText> softReference = new SoftReference<>(editText);
        bVar.f15894a = softReference;
        EditText editText2 = softReference.get();
        if (editText2 == null) {
            return;
        }
        editText2.addTextChangedListener(new a(bVar));
    }
}
