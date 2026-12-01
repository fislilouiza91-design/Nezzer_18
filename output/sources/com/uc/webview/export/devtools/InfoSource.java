package com.uc.webview.export.devtools;

import com.uc.webview.base.IExtender;
import com.uc.webview.base.annotations.Api;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public class InfoSource implements IExtender {
    private Map<String, InfoSource> mChildren;
    private final String mDesc;
    protected Observer mObserver;
    private final String mUUID;

    @Api
    public interface Observer {
        void onMessage(String str, String str2, String str3);
    }

    public InfoSource(String str, String str2) {
        this.mUUID = str;
        this.mDesc = str2;
    }

    public static final String htmlEncode(String str) {
        StringBuilder sb2 = new StringBuilder(str.length() * 2);
        for (int i12 = 0; i12 < str.length(); i12++) {
            char cCharAt = str.charAt(i12);
            String str2 = (String) a.f49294a.get(cCharAt);
            if (str2 != null) {
                sb2.append(str2);
            } else {
                sb2.append(cCharAt);
            }
        }
        return sb2.toString();
    }

    private final Object locker() {
        return this.mUUID;
    }

    public final void addChild(InfoSource infoSource) {
        synchronized (locker()) {
            try {
                if (this.mChildren == null) {
                    this.mChildren = new HashMap();
                }
                this.mChildren.put(infoSource.mUUID, infoSource);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public StringBuilder appendToJson(StringBuilder sb2) {
        String str = this.mUUID;
        sb2.append(b.a("uuid"));
        sb2.append(':');
        sb2.append(b.a(str));
        sb2.append(',');
        String str2 = this.mDesc;
        sb2.append(b.a("desc"));
        sb2.append(':');
        sb2.append(b.a(str2));
        sb2.append(',');
        return sb2;
    }

    public final String desc() {
        return this.mDesc;
    }

    public final Map<String, InfoSource> getChildren() {
        HashMap map;
        synchronized (locker()) {
            try {
                Map<String, InfoSource> map2 = this.mChildren;
                if (map2 == null || map2.isEmpty()) {
                    map = null;
                } else {
                    map = new HashMap(this.mChildren.size());
                    for (String str : this.mChildren.keySet()) {
                        map.put(str, this.mChildren.get(str));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return map;
    }

    public final String getValue(String str) {
        if (!this.mUUID.equals(str)) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{");
        appendToJson(sb2);
        synchronized (locker()) {
            try {
                Map<String, InfoSource> map = this.mChildren;
                if (map != null && !map.isEmpty()) {
                    sb2.setLength(sb2.length() - 1);
                    sb2.append("\"children\": [");
                    Iterator<String> it = this.mChildren.keySet().iterator();
                    while (it.hasNext()) {
                        InfoSource infoSource = this.mChildren.get(it.next());
                        sb2.append(infoSource.getValue(infoSource.mUUID));
                        sb2.append(",");
                    }
                    sb2.setLength(sb2.length() - 1);
                    sb2.append("],");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        sb2.setLength(sb2.length() - 1);
        sb2.append("}");
        return sb2.toString();
    }

    public final int hashCode() {
        return this.mUUID.hashCode();
    }

    @Override // com.uc.webview.base.IExtender
    public Object invoke(int i12, Object[] objArr) {
        return null;
    }

    public final void setObserver(Observer observer) {
        synchronized (locker()) {
            try {
                this.mObserver = observer;
                Map<String, InfoSource> map = this.mChildren;
                if (map != null && !map.isEmpty()) {
                    Iterator<String> it = this.mChildren.keySet().iterator();
                    while (it.hasNext()) {
                        this.mChildren.get(it.next()).setObserver(observer);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean setValue(String str, String str2, String str3) {
        return false;
    }

    public final String uuid() {
        return this.mUUID;
    }

    public static final <T> StringBuilder appendToJson(StringBuilder sb2, T t7) {
        sb2.append(b.a(t7));
        sb2.append(',');
        return sb2;
    }

    public static final <T> StringBuilder appendToJson(StringBuilder sb2, String str, T t7) {
        sb2.append(b.a(str));
        sb2.append(':');
        sb2.append(b.a(t7));
        sb2.append(',');
        return sb2;
    }

    public static final <T> StringBuilder appendToJson(StringBuilder sb2, String str, T[] tArr) {
        sb2.append(b.a(str));
        sb2.append(":[");
        if (tArr != null && tArr.length > 0) {
            for (T t7 : tArr) {
                sb2.append(b.a(t7));
                sb2.append(',');
            }
            sb2.setLength(sb2.length() - 1);
        }
        sb2.append("],");
        return sb2;
    }
}
