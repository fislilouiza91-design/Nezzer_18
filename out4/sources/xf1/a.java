package xf1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public static InterfaceC0141a a = new b();

    /* JADX INFO: renamed from: xf1.a$a, reason: collision with other inner class name */
    public interface InterfaceC0141a {
        String a(String str, String str2);
    }

    public static class b implements InterfaceC0141a {
        @Override // xf1.a.InterfaceC0141a
        public final String a(String str, String str2) {
            return str2.substring(0, str2.lastIndexOf("/") + 1).concat(str).concat("_q50");
        }
    }
}
