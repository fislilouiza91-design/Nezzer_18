package com.taobao.downloader.request;

import aq0.a0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class Item {
    public String md5;
    public String name;
    public long size;
    public String url;

    public Item() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Item)) {
            return false;
        }
        Item item = (Item) obj;
        String str = this.url;
        if (str == null ? item.url != null : !str.equals(item.url)) {
            return false;
        }
        String str2 = this.name;
        String str3 = item.name;
        return str2 == null ? str3 == null : str2.equals(str3);
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.name;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Item{url='");
        sb.append(this.url);
        sb.append("', size=");
        sb.append(this.size);
        sb.append(", md5='");
        sb.append(this.md5);
        sb.append("', name='");
        return a0.b(sb, this.name, "'}");
    }

    public Item(String str) {
        this.url = str;
    }
}
