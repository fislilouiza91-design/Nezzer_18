package si;

import android.widget.EditText;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SoftReference<EditText> f68297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f68298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f68299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f68300d;

    public static void a(EditText editText) {
        b bVar = new b();
        bVar.f68298b = true;
        bVar.f68299c = false;
        bVar.f68300d = true;
        SoftReference<EditText> softReference = new SoftReference<>(editText);
        bVar.f68297a = softReference;
        EditText editText2 = softReference.get();
        if (editText2 == null) {
            return;
        }
        editText2.addTextChangedListener(new a(bVar));
    }
}
