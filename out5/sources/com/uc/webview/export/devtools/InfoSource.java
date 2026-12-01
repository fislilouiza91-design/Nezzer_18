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
        StringBuilder sb = new StringBuilder(str.length() * 2);
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            String str2 = (String) a.a.get(cCharAt);
            if (str2 != null) {
                sb.append(str2);
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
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
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public StringBuilder appendToJson(StringBuilder sb) {
        String str = this.mUUID;
        sb.append(b.a("uuid"));
        sb.append(':');
        sb.append(b.a(str));
        sb.append(',');
        String str2 = this.mDesc;
        sb.append(b.a("desc"));
        sb.append(':');
        sb.append(b.a(str2));
        sb.append(',');
        return sb;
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
            } catch (Throwable th) {
                throw th;
            }
        }
        return map;
    }

    public final String getValue(String str) {
        if (!this.mUUID.equals(str)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        appendToJson(sb);
        synchronized (locker()) {
            try {
                Map<String, InfoSource> map = this.mChildren;
                if (map != null && !map.isEmpty()) {
                    sb.setLength(sb.length() - 1);
                    sb.append("\"children\": [");
                    Iterator<String> it = this.mChildren.keySet().iterator();
                    while (it.hasNext()) {
                        InfoSource infoSource = this.mChildren.get(it.next());
                        sb.append(infoSource.getValue(infoSource.mUUID));
                        sb.append(",");
                    }
                    sb.setLength(sb.length() - 1);
                    sb.append("],");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        sb.setLength(sb.length() - 1);
        sb.append("}");
        return sb.toString();
    }

    public final int hashCode() {
        return this.mUUID.hashCode();
    }

    @Override // com.uc.webview.base.IExtender
    public Object invoke(int i, Object[] objArr) {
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
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean setValue(String str, String str2, String str3) {
        return false;
    }

    public final String uuid() {
        return this.mUUID;
    }

    public static final <T> StringBuilder appendToJson(StringBuilder sb, T t) {
        sb.append(b.a(t));
        sb.append(',');
        return sb;
    }

    public static final <T> StringBuilder appendToJson(StringBuilder sb, String str, T t) {
        sb.append(b.a(str));
        sb.append(':');
        sb.append(b.a(t));
        sb.append(',');
        return sb;
    }

    public static final <T> StringBuilder appendToJson(StringBuilder sb, String str, T[] tArr) {
        sb.append(b.a(str));
        sb.append(":[");
        if (tArr != null && tArr.length > 0) {
            for (T t : tArr) {
                sb.append(b.a(t));
                sb.append(',');
            }
            sb.setLength(sb.length() - 1);
        }
        sb.append("],");
        return sb;
    }
}
