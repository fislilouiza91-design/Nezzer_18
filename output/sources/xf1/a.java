package xf1;

import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static InterfaceC1060a f72965a = new b();

    /* JADX INFO: renamed from: xf1.a$a, reason: collision with other inner class name */
    public interface InterfaceC1060a {
        String a(String str, String str2);
    }

    public static class b implements InterfaceC1060a {
        @Override // xf1.a.InterfaceC1060a
        public final String a(String str, String str2) {
            return str2.substring(0, str2.lastIndexOf(MMYYInputEditText.Separator) + 1).concat(str).concat("_q50");
        }
    }
}
